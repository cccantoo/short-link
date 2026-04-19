package com.nageoffer.shortlink.admin.remote.dto.req;

import lombok.Data;

@Data
public class RecycleBinSaveReqDTO {
    private String gid; //分组标识
    private String fullShortUrl;  //完整短链接
}
