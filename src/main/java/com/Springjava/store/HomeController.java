package com.Springjava.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.annotation.PostConstruct;

@Controller
public class HomeController {
    @Value("${spring.application.name}")
    private String appname;

    @PostConstruct
    

    @GetMapping("/")
    // @RequestMapping("/")
    public String index() {
        System.out.println("App Name " + appname);
        return getIndexPath();
    }
    private String getIndexPath() {
        return "forward:/index.html";
    }
}
