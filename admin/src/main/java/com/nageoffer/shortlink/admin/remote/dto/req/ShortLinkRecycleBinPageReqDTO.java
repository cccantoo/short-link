package com.nageoffer.shortlink.admin.remote.dto.req;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

/**
 * 短链接分页请求参数
 */
@Data
public class ShortLinkRecycleBinPageReqDTO extends Page {
    private List<String> gidList; // 分组标识
}
