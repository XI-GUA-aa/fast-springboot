package com.fast.system.mapper;

import com.fast.system.domain.RoleMenu;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;

/**
 * 角色与菜单关联数据层
 */
@Mapper
public interface RoleMenuMapper {
    /**
     * 根据角色ID产出角色和菜单关联
     * @param roleId
     * @return
     */
    int deleteRoleMenuByRoleId(Long roleId);

    /**
     * 批量新增角色菜单关联
     * @param roleMenuList 角色菜单列表
     * @return
     */
    int batchRoleMenu(ArrayList<RoleMenu> roleMenuList);

    /**
     * 要删除的单个或多个角色id
     * @param roleIds
     * @return
     */
    int deleteRoleMenuByRoleIds(Long[] roleIds);
}
