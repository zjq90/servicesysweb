package com.server.manager.dto;

import com.server.manager.entity.SysMenu;
import com.server.manager.entity.SysRole;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class UserInfoDTO {
    private Long userId;
    private String username;
    private String nickname;
    private String avatar;
    private String email;
    private String phone;
    private Long deptId;
    private String deptName;
    private List<SysRole> roles;
    private List<SysMenu> menus;
    private Set<String> permissions;
}
