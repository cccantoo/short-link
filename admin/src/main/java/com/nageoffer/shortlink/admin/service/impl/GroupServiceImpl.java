package com.nageoffer.shortlink.admin.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nageoffer.shortlink.admin.common.biz.user.UserContext;
import com.nageoffer.shortlink.admin.common.convention.exception.ClientException;
import com.nageoffer.shortlink.admin.common.convention.result.Result;
import com.nageoffer.shortlink.admin.dao.entity.GroupDO;
import com.nageoffer.shortlink.admin.dao.mapper.GroupMapper;
import com.nageoffer.shortlink.admin.dto.req.ShortLinkGroupSortReqDTO;
import com.nageoffer.shortlink.admin.dto.req.ShortLinkGroupUpdateReqDTO;
import com.nageoffer.shortlink.admin.dto.resp.ShortLinkGroupRespDTO;
import com.nageoffer.shortlink.admin.remote.ShortLinkActualRemoteService;
import com.nageoffer.shortlink.admin.remote.dto.resp.ShortLinkGroupCountQueryRespDTO;
import com.nageoffer.shortlink.admin.service.GroupService;
import com.nageoffer.shortlink.admin.toolkit.RandomCodeUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.nageoffer.shortlink.admin.common.constant.RedisCacheConstant.LOCK_GROUP_CREATE_KEY;

/**
 * 短链接分组接口实现层
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class GroupServiceImpl extends ServiceImpl<GroupMapper, GroupDO> implements GroupService {
    private final ShortLinkActualRemoteService shortLinkActualRemoteService;
    private final RedissonClient redissonClient;
    @Value("${short-link.group.max-num}")
    private Integer groupMaxNum;
    @Override
    public void saveGroup(String groupName) {
        saveGroup(UserContext.getUsername(),groupName);
    }

    /**
     * 保证用户注册时创建默认分组的时候由用户注册端提供username 而普通的saveGroup是默认用户登录了 从UserContext中获取的
     * @param username
     * @param groupName
     */
    @Override
    public void saveGroup(String username, String groupName) {
        // 只允许用户创建最多20个分组
        RLock lock = redissonClient.getLock(String.format(LOCK_GROUP_CREATE_KEY, username));
        lock.lock(); // 创建分组前获取分布式锁
//        防止同一用户在不同线程（可能同一用户在多个设备）同时新增分组，而超出最大分组数吧。
        try{
            // 要保证
            LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class)
                    .eq(GroupDO::getUsername, username)
                    .eq(GroupDO::getDelFlag, 0);
            List<GroupDO> groupDOList = baseMapper.selectList(queryWrapper);
            if(CollUtil.isNotEmpty(groupDOList) && groupDOList.size()==groupMaxNum){
                throw new ClientException(String.format("分组已超出最大分组数：%d",groupMaxNum));
            }
            //保证不重复
            String gid ;
            do {
                gid = RandomCodeUtil.generateCode();
            } while (hasGid(username,gid)); // 若存在就一直重新生成新的gid避免重复
            GroupDO groupDO = GroupDO.builder()
                    .gid(gid)
                    .sortOrder(0)
                    .username(username)
                    .name(groupName)
                    .build();
            baseMapper.insert(groupDO);
        }finally {
            lock.unlock();
        }

    }

    @Override
/**
 * 查询当前登录用户的短链接分组列表
 * 并为每个分组补充分组下的短链接数量
 *
 * @return 分组列表（包含短链接数量）
 */
    public List<ShortLinkGroupRespDTO> listGroup() {
        // 1. 构造查询条件：
        //    - 仅查询未删除的分组（del_flag = 0）
        //    - 仅查询当前登录用户所属的分组（用户隔离）
        //    - 按分组排序号、更新时间倒序排列
        LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class)
                .eq(GroupDO::getDelFlag, 0)
                .eq(GroupDO::getUsername, UserContext.getUsername())
                .orderByDesc(GroupDO::getSortOrder, GroupDO::getUpdateTime);

        // 2. 查询当前用户下的所有分组信息（数据库实体）
        List<GroupDO> groupDOs = baseMapper.selectList(queryWrapper);

        // 3. 提取所有分组的 gid，作为参数调用远程短链接服务
        //    批量查询每个分组下的短链接数量(gids)
        Result<List<ShortLinkGroupCountQueryRespDTO>> listResult =
                shortLinkActualRemoteService.listGroupShortLinkCount(
                        groupDOs.stream()
                                .map(GroupDO::getGid)
                                .toList()
                );

        // 4. 将数据库实体 GroupDO 转换为返回给前端的响应 DTO
        List<ShortLinkGroupRespDTO> groupRespDTOList =
                BeanUtil.copyToList(groupDOs, ShortLinkGroupRespDTO.class);

        // 5. 将远程服务返回的“分组短链接数量”补充到每个分组 DTO 中
        groupRespDTOList.forEach(each -> {
            // 当前分组的 gid
            String gid = each.getGid();

            // 在远程返回结果中查找与当前 gid 对应的统计信息
            Optional<ShortLinkGroupCountQueryRespDTO> first =
                    listResult.getData()
                            .stream()
                            .filter(item -> Objects.equals(item.getGid(), gid))
                            .findFirst();

            // 如果找到了对应的统计结果，则设置短链接数量
            first.ifPresent(item ->
                    each.setShortLinkCount(item.getShortLinkCount())
            );
        });

        // 6. 返回最终结果
        return groupRespDTOList;
    }

    @Override
    public void updateGroup(ShortLinkGroupUpdateReqDTO requestParam) {
        LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class).eq(GroupDO::getUsername, UserContext.getUsername())
                .eq(GroupDO::getGid, requestParam.getGid())
                .eq(GroupDO::getDelFlag, 0);
        GroupDO groupDO = new GroupDO();
        groupDO.setName(requestParam.getName()); // 创建修改的参数对象
        baseMapper.update(groupDO,queryWrapper);
    }

    /**
     * 通常都是软删除
     * @param gid  短链接分组标识
     */
    @Override
    public void deleteGroup(String gid) {
        LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class)
                .eq(GroupDO::getUsername, UserContext.getUsername()) // 根据登录的用户上下文判断是哪个用户
                .eq(GroupDO::getGid, gid)
                .eq(GroupDO::getDelFlag,0);
        GroupDO groupDO = new GroupDO();
        groupDO.setDelFlag(1);
        baseMapper.update(groupDO,queryWrapper);
    }

    @Override
    public void sortGroup(List<ShortLinkGroupSortReqDTO> requestParam) {
        requestParam.forEach(each->{
            GroupDO groupDO = GroupDO.builder()
                    .gid(each.getGid())
                    .sortOrder(each.getSortOrder())
                    .build();
            LambdaUpdateWrapper<GroupDO> updateWrapper = Wrappers.lambdaUpdate(GroupDO.class)
                    .eq(GroupDO::getUsername, UserContext.getUsername())
                    .eq(GroupDO::getGid, each.getGid())
                    .eq(GroupDO::getDelFlag, 0);
            baseMapper.update(groupDO,updateWrapper);
        });
    }

    private boolean hasGid(String username,String gid){
        LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class)
                .eq(GroupDO::getGid, gid)
                // todo 设置用户名
                .eq(GroupDO::getUsername, Optional.ofNullable(username).orElse(UserContext.getUsername()));
        GroupDO hasGroupFlag = baseMapper.selectOne(queryWrapper);
        if(hasGroupFlag==null){
            return false;
        }
        return true;
    }
}
