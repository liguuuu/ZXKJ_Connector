package org.ex.mapper.user;

import org.apache.ibatis.annotations.Mapper;
import org.ex.domain.user.User;

/**
 * 用户Mapper
 */
@Mapper
public interface UserMapper {

    User selectByUsername(String username);

    User selectById(Integer id);

    int insert(User user);
}









