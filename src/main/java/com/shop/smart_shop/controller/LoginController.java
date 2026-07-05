package com.shop.smart_shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    // 增加一个映射来处理 /logout 退出请求，直接重定向到登录页
    @GetMapping("/logout")
    public String logout() {
        // 这里的 "redirect:" 是重定向指令，让页面跳转到 /login
        return "redirect:/login?logout";
    }
}