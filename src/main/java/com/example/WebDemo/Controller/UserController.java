//package com.example.WebDemo.Controller;
//
//import com.example.WebDemo.Model.LoginUser;
//import com.example.WebDemo.Service.UserService;
//import com.mysql.cj.log.Log;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class UserController {
//    @Autowired
//    private UserService userService;
//    @PostMapping("/register")
//    public LoginUser register(@RequestBody LoginUser user){
//        userService.register(user);
//        return user;
//    }
//    @PostMapping("/login")
//    public String login(@RequestBody LoginUser user){
//        return userService.verify(user);
//    }
//}
