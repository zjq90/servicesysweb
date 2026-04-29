package com.server.manager.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.manager.entity.SysDept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysDeptMapper extends BaseMapper<SysDept> {

    List<SysDept> selectDeptList(SysDept dept);

    List<SysDept> selectChildrenDeptById(@Param("deptId") Long deptId);

    int selectDeptCountByParentId(@Param("parentId") Long parentId);

    int checkDeptExistUser(@Param("deptId") Long deptId);
}
