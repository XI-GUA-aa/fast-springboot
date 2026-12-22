package com.fast.system.mapper;

import com.fast.system.domain.Menu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单Mapper
 */
@Mapper
public interface MenuMapper {

    /**
     * 根据用户ID查询用户列表
     * @param menu
     * @return
     */
    List<Menu> selectMenuListByUserId(Menu menu);

    /** 查询全部菜单（管理员使用） */
    List<Menu> selectAllMenuList(Menu menu);

    /**
     * 新增菜单
     * @param menu
     * @return
     */
    int insertMenu(Menu menu);
    /**
     * 根据菜单ID查询菜单信息
     * @param menuId 菜单ID
     * @return 菜单信息
     */
    Menu selectMenuByMenuId(Long menuId);

    /**
     * 修改菜单
     * @param menu 表单参数
     * @return 是否修改成功
     */
    int updateMenu(Menu menu);

    /**
     * 删除菜单
     * @param menuId 菜单ID
     * @return 是否删除成功
     */
    int deleteMenuByMenuId(Long menuId);

    /**
     * 根据角色ID查询已关联的菜单ID
     * @param roleId 角色ID
     * @return 菜单ID列表
     */
    List<Long> selectMenuListByRoleId(@Param("roleId") Long roleId);
}
