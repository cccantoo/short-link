package com.nageoffer.shortlink.admin.dto.resp;

import lombok.Data;

/**
 * 短链接分组返回实体
 */
@Data
public class ShortLinkGroupRespDTO {
    /**
     * 分组标识
     */
    private String gid;

    /**
     * 分组名称
     */
    private String name;

//    /**
//     * 创建分组用户名  本用户创建的自然username就是自己啊
//     */
//    private String username;

    /**
     * 分组排序
     */
    private Integer sortOrder;

    /**
     * 该分组下的短链接
     */
    private Integer shortLinkCount;
}
