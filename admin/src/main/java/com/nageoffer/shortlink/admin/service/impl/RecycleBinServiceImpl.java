package com.nageoffer.shortlink.admin.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nageoffer.shortlink.admin.common.biz.user.UserContext;
import com.nageoffer.shortlink.admin.common.convention.exception.ServiceException;
import com.nageoffer.shortlink.admin.common.convention.result.Result;
import com.nageoffer.shortlink.admin.dao.entity.GroupDO;
import com.nageoffer.shortlink.admin.dao.mapper.GroupMapper;
import com.nageoffer.shortlink.admin.remote.ShortLinkActualRemoteService;
import com.nageoffer.shortlink.admin.remote.dto.req.ShortLinkRecycleBinPageReqDTO;
import com.nageoffer.shortlink.admin.remote.dto.resp.ShortLinkPageRespDTO;
import com.nageoffer.shortlink.admin.service.RecycleBinService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * URL回收站 接口实现层
 */
@Service(value = "recycleBinServiceImplByAdmin")
@RequiredArgsConstructor
public class RecycleBinServiceImpl implements RecycleBinService {
    private final GroupMapper groupMapper;
    private final ShortLinkActualRemoteService shortLinkActualRemoteService;

    /**
     * 由于remoteService是接口层 无法注入Bean（需要注入GroupMapper去查
     * 所以必须增加一层service 在实现层查询出用户的所有分组 gidList 然后再去调用RemoteService即可。
     * 虽然在这个操作中RemoteService中剩下的内容可以直接放到本类中  但是为了保持远程调用的代码都放到一块
     * @param requestParam 请求参数
     * @return
     */
    @Override
    public Result<Page<ShortLinkPageRespDTO>> pageRecycleShortLink(ShortLinkRecycleBinPageReqDTO requestParam) {
        LambdaQueryWrapper<GroupDO> queryWrapper = Wrappers.lambdaQuery(GroupDO.class)
                .eq(GroupDO::getUsername, UserContext.getUsername())
                .eq(GroupDO::getDelFlag, 0);
        List<GroupDO> groupDOList = groupMapper.selectList(queryWrapper);
        if(CollUtil.isEmpty(groupDOList)){
            throw new ServiceException("用户无分组信息");
        }
        List<String> gidList = groupDOList.stream().map(GroupDO::getGid).toList();
        requestParam.setGidList(gidList); // 注意这里把gidlist注入了。
        // 并不意味着调用本service层的pageRecycleShortLink无需传入ShortLinkRecycleBinPageReqDTO
        // 但是Page对象必须要求前端给出current 分页等内容
        return shortLinkActualRemoteService.pageRecycleShortLink(requestParam.getGidList(),requestParam.getCurrent(),requestParam.getSize());
    }
}
