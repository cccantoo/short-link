package com.nageoffer.shortlink.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 短链接不存在跳转控制器
 *@RestController和@Controller的区别:
 * 被@Controller标识的类中的方法返回值会经过SpringMVC中的视图解析器解析并渲染，最终将生成的 HTML 等格式的页面返回给客户端。
 * 而被@RestController标识的类中的方法会默认将返回值直接写入http请求的响应体中而不是返回视图名称。
 * 举个例子：如果某个方法返回字符串"hello", 如果该方法存在于被@Controller标识的类中，那么会返回一个名为hello的视图。这个视图可能是一个 Thymeleaf 模板文件（hello.html）或者 JSP 文件等，具体由视图解析器的配置决定
 */
@Controller
public class ShortLinkNotFountController {
    /**
     * 短链接不存在跳转页面
     */
    @RequestMapping("/page/notfound")
    public String notfound() {
        return "notfound";
    }
}
