//package com.example.WebDemo.Service;
//
//import com.example.WebDemo.Model.LoginUser;
//import com.example.WebDemo.Repository.UserRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserService {
//    @Autowired
//    private JWTService jwtService;
//    @Autowired
//    private UserRepo userRepo;
//    @Autowired
//    private AuthenticationManager manager;
//    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
//
//    public LoginUser register(LoginUser user){
//        user.setPsw(encoder.encode(user.getPsw()));
//        return userRepo.save(user);
//    }
//
//    public String verify(LoginUser user) {
//        Authentication authentication = manager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(),user.getPsw()));
//        if(authentication.isAuthenticated()) return jwtService.generateJWT(user.getName());
//        else return "failed to login";
//    }
//}
