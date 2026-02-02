package org.ex.service.user;

import org.ex.domain.user.User;
import org.ex.mapper.user.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * 用户服务
 */
@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Resource
    private UserMapper userMapper;

    public User findByUsername(String username) {
        try {
            logger.debug("查询用户，用户名: {}", username);
            return userMapper.selectByUsername(username);
        } catch (Exception e) {
            logger.error("查询用户异常，用户名: {}", username, e);
            throw e;
        }
    }

    public User findById(Integer id) {
        return userMapper.selectById(id);
    }

    public void register(User user) {
        try {
            logger.info("开始注册用户，用户名: {}", user.getUsername());
            User existed = userMapper.selectByUsername(user.getUsername());
            if (existed != null) {
                logger.warn("注册失败：用户名已存在，用户名: {}", user.getUsername());
                throw new RuntimeException("用户名已存在");
            }
            Date now = new Date();
            user.setCreateTime(now);
            user.setUpdateTime(now);
            int result = userMapper.insert(user);
            logger.info("注册成功，用户名: {}, 插入结果: {}", user.getUsername(), result);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            logger.error("注册用户异常，用户名: {}", user.getUsername(), e);
            throw new RuntimeException("注册失败：" + e.getMessage(), e);
        }
    }
}









