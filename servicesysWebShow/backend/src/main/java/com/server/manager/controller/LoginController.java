package com.server.manager.controller;

import com.server.manager.common.Constants;
import com.server.manager.common.Result;
import com.server.manager.dto.LoginDTO;
import com.server.manager.dto.UserInfoDTO;
import com.server.manager.service.SysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@Api(tags = "登录认证")
@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private SysUserService userService;

    @ApiOperation("登录")
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Valid @RequestBody LoginDTO loginDTO) {
        String token = userService.login(loginDTO.getUsername(), loginDTO.getPassword());
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        return Result.ok(result, Constants.LOGIN_SUCCESS);
    }

    @ApiOperation("获取用户信息")
    @GetMapping("/user/info")
    public Result<UserInfoDTO> getUserInfo(@RequestHeader(Constants.HEADER_AUTHORIZATION) String authHeader) {
        if (authHeader != null && authHeader.startsWith(Constants.TOKEN_PREFIX)) {
            String token = authHeader.substring(Constants.TOKEN_PREFIX.length());
            Long userId = 1L; 
            UserInfoDTO userInfo = userService.getUserInfo(userId);
            return Result.ok(userInfo);
        }
        return Result.fail("未登录");
    }

    @ApiOperation("退出登录")
    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.ok(null, Constants.LOGOUT_SUCCESS);
    }
}
