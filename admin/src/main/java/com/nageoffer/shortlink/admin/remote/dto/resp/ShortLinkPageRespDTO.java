package com.nageoffer.shortlink.admin.remote.dto.resp;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 短链接分页返回参数
 */
@Data
public class ShortLinkPageRespDTO {
    /**
     * 域名
     */
    private String domain;

    /**
     * 短链接
     */
    private String shortUri;

    /**
     * 完整短链接
     */
    private String fullShortUrl;

    /**
     * 原始链接
     */
    private String originUrl;
//
//    /**
//     * 点击量
//     */
//    private Integer clickNum;

    /**
     * gid
     */
    private String gid;

    /**
     * 原始网站图标
     */
    private String favicon;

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
    @TableField("`describe`") // 可能和mysql的关键字冲突
    private String describe;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8")
    private Date createTime;

    /**
     * 历史Pv
     */
    private Integer totalPv;

    /**
     * 今日Pv
     */
    private Integer todayPv;
    /**
     * 历史Uv
     */
    private Integer totalUv;

    /**
     * 今日Uv
     */
    private Integer todayUv;
    /**
     * 历史Uip
     */
    private Integer totalUip;

    /**
     * 今日Uip
     */
    private Integer todayUip;
}
