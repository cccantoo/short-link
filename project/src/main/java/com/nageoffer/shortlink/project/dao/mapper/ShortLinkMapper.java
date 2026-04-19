package com.nageoffer.shortlink.project.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.nageoffer.shortlink.project.dao.entity.ShortLinkDO;
import com.nageoffer.shortlink.project.dto.req.ShortLinkPageReqDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 短链接持久层
 */
@Mapper
public interface ShortLinkMapper extends BaseMapper<ShortLinkDO> {
    /**
    短链接访问自增
     */
    @Update({
            "<script>",
            "UPDATE t_link ",
            "SET ",
            "total_pv = total_pv + COALESCE(#{totalPv}, 1), ",
            "total_uv = total_uv + COALESCE(#{totalUv}, 0), ",
            "total_uip = total_uip + COALESCE(#{totalUip}, 0)",
            "WHERE gid = #{gid} ",
            "AND full_short_url = #{fullShortUrl} ",
            "AND del_flag = 0",
            "</script>"
    })
     void incrementStats(@Param("gid") String gid,@Param("fullShortUrl") String fullShortUrl,
                         @Param("totalPv") Integer totalPv,
                         @Param("totalUv") Integer totalUv,
                         @Param("totalUip") Integer totalUip);

    /**
     * 分页统计短链接
     * @param requestParam
     * xml文档中写
     * @return
     */
     IPage<ShortLinkDO> pageLink(ShortLinkPageReqDTO requestParam);
}
