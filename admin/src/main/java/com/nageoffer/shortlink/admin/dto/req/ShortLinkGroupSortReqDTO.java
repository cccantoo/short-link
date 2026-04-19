package com.nageoffer.shortlink.admin.dto.req;

import lombok.Data;

/**
 * 短链接分组 的排序参数
 */
@Data
public class ShortLinkGroupSortReqDTO {
    private String gid; // 分组id
    private Integer sortOrder; // 排序
}
