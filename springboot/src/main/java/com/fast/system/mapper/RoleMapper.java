package com.fast.system.mapper;

import com.fast.system.domain.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色Mapper
 */
@Mapper
public interface RoleMapper {
    /**
     * 查询角色
     * @return
     */
    List<Role> selectRoleList(Role role);

    /**
     * 根据角色ID查询角色信息
     * @param roleId
     * @return
     */
    Role selectRoleByRoleId(Long roleId);

    int insertRole(Role role);

    int updateRole(Role role);

    int deleteRoleByRoleIds(@Param("roleIds") Long[] roleIds);
}
