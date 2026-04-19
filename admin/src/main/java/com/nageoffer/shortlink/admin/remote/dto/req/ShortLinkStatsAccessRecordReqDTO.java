package com.nageoffer.shortlink.admin.remote.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

/**
 * 短链接监控访问记录请求参数
 */
@Data
public class ShortLinkStatsAccessRecordReqDTO extends Page { // 会请求多少页
    private String gid; //分组标识
    private String fullShortUrl;  //完整短链接
    private String startDate; // 开始日期
    private String endDate; // 结束日期
}
