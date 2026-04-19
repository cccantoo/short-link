package com.nageoffer.shortlink.project.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nageoffer.shortlink.project.dao.entity.LinkAccessLogsDO;
import lombok.Data;

/**
 * 短链接监控访问记录请求参数
 */
@Data
public class ShortLinkStatsAccessRecordReqDTO extends Page<LinkAccessLogsDO> { // 会请求多少页
    private String gid; //分组标识
    private String fullShortUrl;  //完整短链接
    private String startDate; // 开始日期
    private String endDate; // 结束日期
}
