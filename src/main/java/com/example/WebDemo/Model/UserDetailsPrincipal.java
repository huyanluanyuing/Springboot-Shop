//package com.example.WebDemo.Model;
//
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//import java.util.Collections;
//
//public class UserDetailsPrincipal implements UserDetails {
//    private LoginUser loginUser;
//
//    public void getLoginUser(LoginUser user) {
//        this.loginUser = user;
//    }
//
//    public void setLoginUser(LoginUser loginUser) {
//        this.loginUser = loginUser;
//    }
//
//    public UserDetailsPrincipal(LoginUser loginUser) {
//        this.loginUser = loginUser;
//    }
//
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return Collections.singleton(new SimpleGrantedAuthority("USER"));
//    }
//
//    @Override
//    public String getPassword() {
//        return loginUser.getPsw();
//    }
//
//    @Override
//    public String getUsername() {
//        return loginUser.getName();
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return true;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return true;
//    }
//}
