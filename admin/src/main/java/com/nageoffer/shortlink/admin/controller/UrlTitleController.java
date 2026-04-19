package com.nageoffer.shortlink.admin.controller;

import com.nageoffer.shortlink.admin.common.convention.result.Result;
import com.nageoffer.shortlink.admin.remote.ShortLinkActualRemoteService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Url标题控制层
 */
@RestController(value = "urlTitleControllerByAdmin")
@RequiredArgsConstructor  //构造器注入
public class UrlTitleController {
    private final ShortLinkActualRemoteService shortLinkActualRemoteService;
    /**
     * 根据url获取对应网站的标题
     */
    @SneakyThrows
    @GetMapping("api/short-link/v1/admin/title")
    public Result<String> getTitleByUrl(@RequestParam("url") String url){
        return shortLinkActualRemoteService.getTitleByUrl(url);
    }
}
