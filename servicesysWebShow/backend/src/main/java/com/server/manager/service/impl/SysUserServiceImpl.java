package com.server.manager.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.manager.common.Constants;
import com.server.manager.common.PageResult;
import com.server.manager.dto.UserInfoDTO;
import com.server.manager.entity.*;
import com.server.manager.exception.ServiceException;
import com.server.manager.mapper.*;
import com.server.manager.service.*;
import com.server.manager.util.JwtUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysMenuMapper menuMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private SysDeptMapper deptMapper;

    @Override
    public PageResult<SysUser> selectUserPage(SysUser user, int pageNum, int pageSize) {
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(user.getUsername())) {
            wrapper.like(SysUser::getUsername, user.getUsername());
        }
        if (StringUtils.hasText(user.getPhone())) {
            wrapper.like(SysUser::getPhone, user.getPhone());
        }
        if (user.getStatus() != null) {
            wrapper.eq(SysUser::getStatus, user.getStatus());
        }
        if (user.getDeptId() != null) {
            wrapper.eq(SysUser::getDeptId, user.getDeptId());
        }
        wrapper.orderByDesc(SysUser::getCreateTime);
        Page<SysUser> result = this.page(page, wrapper);
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<SysUser> selectUserList(SysUser user) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(user.getUsername())) {
            wrapper.like(SysUser::getUsername, user.getUsername());
        }
        if (user.getStatus() != null) {
            wrapper.eq(SysUser::getStatus, user.getStatus());
        }
        wrapper.orderByDesc(SysUser::getCreateTime);
        return this.list(wrapper);
    }

    @Override
    public SysUser selectUserByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }

    @Override
    public boolean checkUsernameUnique(SysUser user) {
        Long userId = user.getId() == null ? -1L : user.getId();
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, user.getUsername());
        SysUser existUser = this.getOne(wrapper);
        return existUser == null || existUser.getId().equals(userId);
    }

    @Override
    public boolean checkPhoneUnique(SysUser user) {
        if (!StringUtils.hasText(user.getPhone())) {
            return true;
        }
        Long userId = user.getId() == null ? -1L : user.getId();
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getPhone, user.getPhone());
        SysUser existUser = this.getOne(wrapper);
        return existUser == null || existUser.getId().equals(userId);
    }

    @Override
    public boolean checkEmailUnique(SysUser user) {
        if (!StringUtils.hasText(user.getEmail())) {
            return true;
        }
        Long userId = user.getId() == null ? -1L : user.getId();
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getEmail, user.getEmail());
        SysUser existUser = this.getOne(wrapper);
        return existUser == null || existUser.getId().equals(userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertUser(SysUser user) {
        if (!checkUsernameUnique(user)) {
            throw new ServiceException(Constants.USERNAME_EXISTS);
        }
        if (!checkPhoneUnique(user)) {
            throw new ServiceException(Constants.PHONE_EXISTS);
        }
        if (!checkEmailUnique(user)) {
            throw new ServiceException(Constants.EMAIL_EXISTS);
        }
        user.setPassword(BCrypt.hashpw(user.getPassword()));
        boolean success = this.save(user);
        if (success && user.getRoleIds() != null && user.getRoleIds().length > 0) {
            insertUserRole(user.getId(), user.getRoleIds());
        }
        return success ? 1 : 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateUser(SysUser user) {
        if (!checkUsernameUnique(user)) {
            throw new ServiceException(Constants.USERNAME_EXISTS);
        }
        if (!checkPhoneUnique(user)) {
            throw new ServiceException(Constants.PHONE_EXISTS);
        }
        if (!checkEmailUnique(user)) {
            throw new ServiceException(Constants.EMAIL_EXISTS);
        }
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(BCrypt.hashpw(user.getPassword()));
        }
        boolean success = this.updateById(user);
        if (success && user.getRoleIds() != null) {
            userRoleMapper.deleteUserRoleByUserId(user.getId());
            if (user.getRoleIds().length > 0) {
                insertUserRole(user.getId(), user.getRoleIds());
            }
        }
        return success ? 1 : 0;
    }

    private void insertUserRole(Long userId, Long[] roleIds) {
        List<SysUserRole> list = new ArrayList<>();
        for (Long roleId : roleIds) {
            SysUserRole ur = new SysUserRole();
            ur.setUserId(userId);
            ur.setRoleId(roleId);
            list.add(ur);
        }
        if (!CollectionUtils.isEmpty(list)) {
            for (SysUserRole ur : list) {
                userRoleMapper.insert(ur);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteUserByIds(Long[] userIds) {
        for (Long userId : userIds) {
            userRoleMapper.deleteUserRoleByUserId(userId);
        }
        return baseMapper.deleteUserByIds(userIds);
    }

    @Override
    public int resetPwd(Long userId, String password) {
        return baseMapper.resetPwd(userId, BCrypt.hashpw(password));
    }

    @Override
    public int updateUserStatus(Long userId, Integer status) {
        return baseMapper.updateUserStatus(userId, status);
    }

    @Override
    public String login(String username, String password) {
        SysUser user = selectUserByUsername(username);
        if (user == null) {
            throw new ServiceException(Constants.LOGIN_FAIL);
        }
        if (user.getDeleted() != null && user.getDeleted() == 1) {
            throw new ServiceException(Constants.USER_DELETED);
        }
        if (user.getStatus() == 0) {
            throw new ServiceException(Constants.USER_DISABLED);
        }
        if (!BCrypt.checkpw(password, user.getPassword())) {
            throw new ServiceException(Constants.LOGIN_FAIL);
        }
        return jwtUtil.generateToken(user.getId(), user.getUsername());
    }

    @Override
    public UserInfoDTO getUserInfo(Long userId) {
        SysUser user = this.getById(userId);
        if (user == null) {
            throw new ServiceException("用户不存在");
        }
        UserInfoDTO dto = new UserInfoDTO();
        BeanUtils.copyProperties(user, dto);
        dto.setUserId(user.getId());

        List<SysRole> roles = roleMapper.selectRolesByUserId(userId);
        dto.setRoles(roles);

        boolean isAdmin = roles.stream()
                .anyMatch(r -> Constants.ADMIN_ROLE_KEY.equals(r.getRoleKey()));
        
        List<SysMenu> menus;
        Set<String> permissions;
        if (isAdmin) {
            menus = menuMapper.selectMenuTreeAll();
            permissions = menuMapper.selectList(null).stream()
                    .map(SysMenu::getPerms)
                    .filter(StringUtils::hasText)
                    .collect(Collectors.toSet());
        } else {
            menus = menuMapper.selectMenuTreeByUserId(userId);
            permissions = new HashSet<>(menuMapper.selectMenuPermsByUserId(userId));
        }
        
        dto.setMenus(buildMenuTree(menus));
        dto.setPermissions(permissions);

        if (user.getDeptId() != null) {
            SysDept dept = deptMapper.selectById(user.getDeptId());
            if (dept != null) {
                dto.setDeptName(dept.getDeptName());
            }
        }

        return dto;
    }

    private List<SysMenu> buildMenuTree(List<SysMenu> menus) {
        Map<Long, List<SysMenu>> parentMap = menus.stream()
                .collect(Collectors.groupingBy(SysMenu::getParentId));
        
        List<SysMenu> rootMenus = parentMap.getOrDefault(0L, new ArrayList<>());
        
        for (SysMenu menu : menus) {
            List<SysMenu> children = parentMap.get(menu.getId());
            if (children != null) {
                menu.setChildren(children);
            }
        }
        
        return rootMenus.stream()
                .sorted(Comparator.comparing(SysMenu::getSort, Comparator.nullsFirst(Comparator.naturalOrder())))
                .collect(Collectors.toList());
    }

    @Override
    public boolean changePwd(Long userId, String oldPassword, String newPassword) {
        SysUser user = this.getById(userId);
        if (user == null) {
            throw new ServiceException("用户不存在");
        }
        if (!BCrypt.checkpw(oldPassword, user.getPassword())) {
            throw new ServiceException(Constants.PASSWORD_NOT_MATCH);
        }
        LambdaUpdateWrapper<SysUser> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(SysUser::getId, userId)
                .set(SysUser::getPassword, BCrypt.hashpw(newPassword));
        return this.update(wrapper);
    }
}
