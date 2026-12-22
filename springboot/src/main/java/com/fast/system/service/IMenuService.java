package com.fast.system.service;

import com.fast.system.domain.Menu;
import com.fast.system.domain.TreeSelect;
import com.fast.system.domain.vo.RouterVo;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 菜单service
 */
public interface IMenuService {

    /**
     * 查询菜单列表
     * @param menu
     * @return
     */
    List<Menu> selectMenuList(Menu menu,Long userId);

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
     * 根据角色ID查询对应菜单树
     * @param roleId
     * @return
     */
    List<Long> selectMenuListByRoleId(Long roleId);

    /**
     * 构建前端需要的下拉树结构
     * @param menus
     * @return
     */
    List<TreeSelect> buildMenuTreeSelect(List<Menu> menus);

    /**
     * 根据用户id查询该用户的菜单树并且构建成前端需要的路由格式
     * @param userId 用户ID
     * @return 路由列表
     */
    List<RouterVo> selectMenuTreeRoutersByUserId(Long userId);
}
