package com.nageoffer.shortlink.project.service;

import java.io.IOException;

// 当没有对应的实体类的时候 并且也不会对实体进行操作的时候 就根本无需继承Iservice  只要保持接口层次即可
public interface UrlTitleService {
    /**
     *     根据url获取标题  url:目标网站路径
     */
    String getTitleByUrl(String url) throws IOException;
}
