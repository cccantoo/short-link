package com.nageoffer.shortlink.admin.remote.dto.req;

import lombok.Data;

/**
 * 回收站恢复短链接请求对象
 */
@Data
public class RecycleBinRecoverReqDTO {
    private String gid; //分组标识
    private String fullShortUrl;  //完整短链接
}
