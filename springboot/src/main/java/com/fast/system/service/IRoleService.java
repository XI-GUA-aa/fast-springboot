package com.fast.system.service;

import com.fast.system.domain.Role;

import java.util.List;

/**
 * 角色service接口
 */
public interface IRoleService {
    /**
     * 查询角色列表
     * @return
     */
    List<Role> selectRoleList(Role role);

    /**
     * 根据id查询角色信息
     * @param roleId
     * @return
     */
    Role selectRoleByRoleId(Long roleId);

    /**
     * 新增角色
     * @param role 表单参数
     * @return 是否新增成功
     */
    int insertRole(Role role);

    /**
     * 修改角色
     * @param role
     * @return
     */
    int updateRole(Role role);

    /**
     * 删除角色
     * @param roleIds
     * @return
     */
    int deleteRoleByRoleIds(Long[] roleIds);
}
