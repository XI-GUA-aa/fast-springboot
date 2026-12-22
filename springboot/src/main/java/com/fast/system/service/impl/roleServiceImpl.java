package com.fast.system.service.impl;

import com.fast.system.domain.Role;
import com.fast.system.domain.RoleMenu;
import com.fast.system.mapper.RoleMapper;
import com.fast.system.mapper.RoleMenuMapper;
import com.fast.system.service.IRoleService;
import com.fast.system.service.IUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 角色 业务处理类
 */
@Service
public class RoleServiceImpl implements IRoleService {
    @Resource
    private RoleMapper roleMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    /**
     * 查询角色列表
     * @return
     */
    @Override
    public List<Role> selectRoleList(Role role) {
        return roleMapper.selectRoleList(role);
    }

    @Override
    public Role selectRoleByRoleId(Long roleId) {
        return roleMapper.selectRoleByRoleId(roleId);
    }

    @Override
    @Transactional
    public int insertRole(Role role) {
        roleMapper.insertRole(role);
        return insertRoleMenu(role);
    }

    @Override
    @Transactional
    public int updateRole(Role role) {
        //修改角色
        roleMapper.updateRole(role);
        //根据角色ID查询角色信息
        roleMenuMapper.deleteRoleMenuByRoleId(role.getRoleId());

        //批量新增角色
        return insertRoleMenu(role);
    }


    public int insertRoleMenu(Role role){
        int rows = 1;
        //新增用户与角色关联的数据
        ArrayList<RoleMenu> list = new ArrayList<>();
        for(Long menuId : role.getMenuIds()){
            RoleMenu rm= new RoleMenu();
            rm.setRoleId(role.getRoleId());
            rm.setMenuId(menuId);
            list.add(rm);
        }
        if (list.size()>0){
            rows = roleMenuMapper.batchRoleMenu(list);
        }
        return rows;
    }

    /**
     * 新增角色菜单信息
     * @param roleIds
     * @return
     */

    @Override
    @Transactional
    public int deleteRoleByRoleIds(Long[] roleIds) {
        //批量删除角色菜单关联信息
        roleMenuMapper.deleteRoleMenuByRoleIds(roleIds);
        return roleMapper.deleteRoleByRoleIds(roleIds);
    }
}
