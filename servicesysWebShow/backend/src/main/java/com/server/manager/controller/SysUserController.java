package com.server.manager.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.server.manager.common.Constants;
import com.server.manager.common.PageResult;
import com.server.manager.common.Result;
import com.server.manager.entity.SysUser;
import com.server.manager.service.SysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "用户管理")
@RestController
@RequestMapping("/api/system/user")
public class SysUserController {

    @Autowired
    private SysUserService userService;

    @ApiOperation("分页查询用户列表")
    @GetMapping("/list")
    public Result<PageResult<SysUser>> list(
            SysUser user,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<SysUser> page = userService.selectUserPage(user, pageNum, pageSize);
        return Result.ok(page);
    }

    @ApiOperation("查询所有用户")
    @GetMapping("/all")
    public Result<List<SysUser>> all() {
        List<SysUser> list = userService.list();
        return Result.ok(list);
    }

    @ApiOperation("根据ID获取用户详情")
    @GetMapping("/{id}")
    public Result<SysUser> getInfo(@PathVariable Long id) {
        SysUser user = userService.getById(id);
        if (user != null) {
            user.setPassword(null);
        }
        return Result.ok(user);
    }

    @ApiOperation("新增用户")
    @PostMapping
    public Result<Void> add(@RequestBody SysUser user) {
        if (!userService.checkUsernameUnique(user)) {
            return Result.fail(Constants.USERNAME_EXISTS);
        }
        if (user.getPassword() == null) {
            user.setPassword(Constants.DEFAULT_PASSWORD);
        }
        userService.insertUser(user);
        return Result.ok();
    }

    @ApiOperation("修改用户")
    @PutMapping
    public Result<Void> edit(@RequestBody SysUser user) {
        userService.updateUser(user);
        return Result.ok();
    }

    @ApiOperation("删除用户")
    @DeleteMapping("/{userIds}")
    public Result<Void> remove(@PathVariable Long[] userIds) {
        userService.deleteUserByIds(userIds);
        return Result.ok();
    }

    @ApiOperation("重置密码")
    @PutMapping("/resetPwd")
    public Result<Void> resetPwd(@RequestBody SysUser user) {
        userService.resetPwd(user.getId(), user.getPassword());
        return Result.ok();
    }

    @ApiOperation("修改用户状态")
    @PutMapping("/changeStatus")
    public Result<Void> changeStatus(@RequestBody SysUser user) {
        userService.updateUserStatus(user.getId(), user.getStatus());
        return Result.ok();
    }
}
