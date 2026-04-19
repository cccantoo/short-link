package com.nageoffer.shortlink.admin.remote.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 短链接创建返回对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShortLinkCreateRespDTO {
    private String gid; // **分组信息

    /**
     * 原始链接
     */
    private String originUrl;


    /**
     * 生成的短链接
     */
    private String fullShortUrl;


}
