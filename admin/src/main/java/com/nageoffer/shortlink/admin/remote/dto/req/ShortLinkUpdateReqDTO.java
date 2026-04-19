package com.nageoffer.shortlink.admin.remote.dto.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 短链接修改请求对象
 */
@Data
public class ShortLinkUpdateReqDTO {
    /**
     * 原始链接
     */
    private String originUrl;

    /**
     * gid
     */
    private String gid;

    /**
     * 原始分组标识
     */
    private String originGid;

    /**
     * 有效期类型：0永久有效 1自定义
     */
    private Integer validDateType;
    /**
     * 完整短链接
     */
    private String fullShortUrl;

    /**
     * 有效期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8")
    private Date validDate;

    /**
     * 描述
     */
    private String describe;


    /**
     * 原始网站图标
     */
    private String favicon;
}
