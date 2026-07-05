package com.shop.smart_shop.mapper;

import org.apache.ibatis.annotations.Select;
import java.util.List;

public interface UserRoleMapper {

    @Select("SELECT r.role FROM t_user_role ur LEFT JOIN t_role r ON ur.role_id = r.id WHERE ur.user_id = #{userId}")
    List<String> findRolesByUserId(Integer userId);
}