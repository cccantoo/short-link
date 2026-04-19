package com.nageoffer.shortlink.project.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.nageoffer.shortlink.project.common.database.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
/**
 * 基础访问统计实体
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("t_link_access_stats")
public class LinkAccessStatsDO extends BaseDO {
    private long id;
    /**
     * 完整短链接
     */
    private String fullShortUrl;
    /**
     * 分组标识
     */
    private String gid;
    /**
     * 日期
     */
    private Date date;

    /**
     * 访问量
     */
    private Integer pv;
    /**
     * 独立访客数
     */
    private Integer uv;
    /**
     * 独立ip数
     */
    private Integer uip;
    /**
     * 小时
     */
    private Integer hour;
    /**
     * 星期
     */
    private Integer weekday;
}
