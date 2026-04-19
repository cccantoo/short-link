package com.nageoffer.shortlink.admin.dto.req;

import lombok.Data;

/**
 * 短链接分组 的修改参数
 */
@Data
public class ShortLinkGroupUpdateReqDTO {
    private String gid; // 分组标识
    private String name;
}
