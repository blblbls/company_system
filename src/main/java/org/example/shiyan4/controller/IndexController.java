package org.example.shiyan4.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // 注意：这里用 @Controller 而不是 @RestController，因为要返回页面
public class IndexController {

    /**
     * 访问根路径 http://localhost:8084/ 时触发
     */
    @GetMapping("/")
    public String index() {
        // 返回 templates/index.html
        return "index";
    }
}