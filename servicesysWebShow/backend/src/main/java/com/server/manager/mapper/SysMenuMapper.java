package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SysMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    List<SysMenu> selectMenuList(SysMenu menu);

    List<SysMenu> selectMenuTreeAll();

    List<SysMenu> selectMenuTreeByUserId(@Param("userId") Long userId);

    List<String> selectMenuPermsByUserId(@Param("userId") Long userId);

    int deleteMenuById(@Param("menuId") Long menuId);

    int hasChildByMenuId(@Param("menuId") Long menuId);

    int checkMenuExistRole(@Param("menuId") Long menuId);
}
