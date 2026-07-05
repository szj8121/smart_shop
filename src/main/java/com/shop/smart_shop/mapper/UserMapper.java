package com.shop.smart_shop.mapper;

import com.shop.smart_shop.entity.User;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {

    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User findByUsername(String username);
}