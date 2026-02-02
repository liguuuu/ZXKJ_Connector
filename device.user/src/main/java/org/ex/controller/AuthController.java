package org.ex.controller;

import org.ex.domain.user.User;
import org.ex.model.ApiResult;
import org.ex.model.LoginDTO;
import org.ex.model.RegisterDTO;
import org.ex.service.user.UserService;
import org.ex.utils.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证相关接口
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ApiResult<String> login(@RequestBody LoginDTO loginDTO) {
        try {
            logger.info("收到登录请求，用户名: {}", loginDTO != null ? loginDTO.getUsername() : "null");
            if (loginDTO == null || !StringUtils.hasText(loginDTO.getUsername())
                    || !StringUtils.hasText(loginDTO.getPassword())) {
                return ApiResult.error("用户名和密码不能为空");
            }
            User user = userService.findByUsername(loginDTO.getUsername());
            if (user == null) {
                logger.warn("登录失败：用户不存在，用户名: {}", loginDTO.getUsername());
                return ApiResult.error("用户名或密码错误");
            }
            if (!user.getPassword().equals(loginDTO.getPassword())) {
                logger.warn("登录失败：密码错误，用户名: {}", loginDTO.getUsername());
                return ApiResult.error("用户名或密码错误");
            }
            String token = JwtUtils.generateToken(user.getUsername());
            ApiResult<String> result = ApiResult.success("登录成功");
            result.setToken(token);
            logger.info("登录成功，用户名: {}", loginDTO.getUsername());
            return result;
        } catch (Exception e) {
            logger.error("登录异常", e);
            return ApiResult.error("登录失败：" + e.getMessage());
        }
    }

    @PostMapping("/register")
    public ApiResult<String> register(@RequestBody RegisterDTO registerDTO) {
        try {
            logger.info("收到注册请求，用户名: {}", registerDTO != null ? registerDTO.getUsername() : "null");
            if (registerDTO == null || !StringUtils.hasText(registerDTO.getUsername())
                    || !StringUtils.hasText(registerDTO.getPassword())) {
                return ApiResult.error("用户名和密码不能为空");
            }
            if (registerDTO.getUsername().length() < 3 || registerDTO.getUsername().length() > 20) {
                return ApiResult.error("用户名长度需在3-20字符之间");
            }
            if (registerDTO.getPassword().length() < 6) {
                return ApiResult.error("密码长度不能少于6个字符");
            }
            User user = new User();
            user.setUsername(registerDTO.getUsername());
            user.setPassword(registerDTO.getPassword());
            userService.register(user);
            logger.info("注册成功，用户名: {}", registerDTO.getUsername());
            return ApiResult.success("注册成功");
        } catch (RuntimeException e) {
            logger.error("注册失败：{}", e.getMessage());
            return ApiResult.error(e.getMessage());
        } catch (Exception e) {
            logger.error("注册异常", e);
            return ApiResult.error("注册失败：" + e.getMessage());
        }
    }
}









