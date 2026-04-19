package com.nageoffer.shortlink.admin.remote.dto.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 短链接创建请求对象
 */
@Data
public class ShortLinkCreateReqDTO {
    /**
     * 域名
     */
    private String domain;

    /**
     * 原始链接
     */
    private String originUrl;

    /**
     * gid
     */
    private String gid;

    /**
     * 创建类型接口创建：0  控制台创建1
     */
    private Integer createType;

    /**
     * 有效期类型：0永久有效 1自定义
     */
    private Integer validDateType;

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
