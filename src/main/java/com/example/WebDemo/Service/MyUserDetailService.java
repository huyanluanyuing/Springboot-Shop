//package com.example.WebDemo.Service;
//
//import com.example.WebDemo.Model.LoginUser;
//import com.example.WebDemo.Model.UserDetailsPrincipal;
//import com.example.WebDemo.Repository.UserRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class MyUserDetailService implements UserDetailsService {
//    @Autowired
//    private UserRepo userRepo;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        LoginUser loginUser  = userRepo.findByName(username);
//        return new UserDetailsPrincipal(loginUser);
//    }
//}
