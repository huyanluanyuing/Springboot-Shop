//package com.example.WebDemo.Config;
//
//import com.example.WebDemo.Service.JWTService;
//import com.example.WebDemo.Service.MyUserDetailService;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.net.SecureCacheResponse;
//
//@Component
//public class JwtFilter extends OncePerRequestFilter {
//    @Autowired
//    private JWTService jwtService;
//    @Autowired
//    private ApplicationContext context;
//    //获得token
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String authHeader = request.getHeader("Authorization");
//        System.out.println("Authorization Header: " + authHeader);
//        String token = null;
//        String username = null;
//        //要把客户端返回的数据，去掉开头的 Bearer
//        if(authHeader!=null && authHeader.startsWith("Bearer ")){
//            token = authHeader.substring(7);
//            username=jwtService.extractUserName(token);
//        }
//        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
//            //通过容器找到userdetails
//            UserDetails userDetails = context.getBean(MyUserDetailService.class).loadUserByUsername(username);
//            if(jwtService.validateToken(token,userDetails)){
//                //下一层filter就是用户密码
//                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
//                        new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
//                //把request的信息给token
//                usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                //因为ecurityContextHolder.getContext().getAuthentication()==null，设置token给chain
//                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
//            }
//        }
//        //处理下一层filter
//        filterChain.doFilter(request,response);
//    }
//}
