package com.yashdemo.demo.Controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    public String homepage(){
        return "YASHWANTH";
    }
    @RequestMapping("/about")
    public String about(){
        return "this is a web page";
    }


}
