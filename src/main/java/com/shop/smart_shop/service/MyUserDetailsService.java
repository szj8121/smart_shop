package com.shop.smart_shop.service;

import com.shop.smart_shop.entity.User;
import com.shop.smart_shop.mapper.UserMapper;
import com.shop.smart_shop.mapper.UserRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("========== 开始认证: " + username + " ==========");

        // 1. 根据用户名查询用户
        User user = userMapper.findByUsername(username);
        if (user == null) {
            System.out.println("用户不存在: " + username);
            throw new UsernameNotFoundException("用户不存在: " + username);
        }

        System.out.println("查询到的用户: " + user.getUsername() + ", 密码: " + user.getPassword());

        // 2. 查询该用户的角色列表
        List<String> roles = userRoleMapper.findRolesByUserId(user.getId());
        System.out.println("用户角色: " + roles);

        // 3. 将角色转换为 GrantedAuthority 列表
        List<SimpleGrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role))
                .collect(Collectors.toList());

        // 4. 返回 UserDetails 对象
        UserDetails result = org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(authorities)
                .build();

        System.out.println("构建的 UserDetails: " + result.getUsername() + ", 密码: " + result.getPassword());
        System.out.println("======================================");
        return result;
    }
}