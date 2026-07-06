package org.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController//@RestController 是由两个标签组成的，表明我们这是一个controller类
public class Hello {
    @RequestMapping(value = "/hello",method = RequestMethod.GET )//定义前端通过什么方法访问（get、post、put)
    public String hello(){//编写方法去返回前端响应
        return "hello SpringBoot";
    }
}
