package com.fast.system.service.impl;

import com.fast.system.constans.RoleIdConstants;
import com.fast.system.domain.Menu;
import com.fast.system.domain.TreeSelect;
import com.fast.system.mapper.MenuMapper;
import com.fast.system.mapper.UserRoleMapper;
import com.fast.system.service.IMenuService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 菜单业务层
 */
@Service
public class MenuServiceImpl implements IMenuService {

    @Resource
    private MenuMapper menuMapper;
    @Resource
    private UserRoleMapper userRoleMapper;

    @Override
    public List<Menu> selectMenuList(Menu menu,Long userId) {
        //根据用户ID查询用户角色
        Long roleId = userRoleMapper.selectRoleIdByUserId(userId);

        //管理员显示所有菜单那信息
        if(roleId.equals(RoleIdConstants.ADMIN_ROLE_ID)){
            return menuMapper.selectMenuListByUserId(menu);
        }
            menu.setUserId(userId);
            return menuMapper.selectMenuListByUserId(menu);

    }

    /**
     * 新增菜单
     * @param menu
     * @return
     */
    @Override
    public int insertMenu(Menu menu) {
        return menuMapper.insertMenu(menu);
    }

    /**
     * 根据菜单ID查询菜单信息
     * @param menuId 菜单ID
     * @return 菜单信息
     */
    @Override
    public Menu selectMenuByMenuId(Long menuId) {
        return menuMapper.selectMenuByMenuId(menuId);
    }

    /**
     * 修改菜单
     * @param menu 表单参数
     * @return 是否修改成功
     */
    @Override
    public int updateMenu(Menu menu) {
        return menuMapper.updateMenu(menu);
    }

    /**
     * 删除菜单
     * @param menuId 菜单ID
     * @return 是否删除成功
     */
    @Override
    public int deleteMenuByMenuId(Long menuId) {
        return menuMapper.deleteMenuByMenuId(menuId);
    }

    /**
     * 根据角色ID查询对应菜单树
     * @param roleId
     * @return
     */
    @Override
    public List<Long> selectMenuListByRoleId(Long roleId) {
        return menuMapper.selectMenuListByRoleId(roleId);
    }

    /**
     * 构建前端所需要的下拉树结构
     * @param menus
     * @return
     */
    @Override
    public List<TreeSelect> buildMenuTreeSelect(List<Menu> menus) {
        //平铺的菜单列表转化为树形的
        List<Menu> menuTrees = buildMenuTree(menus);

        List<TreeSelect> list = menuTrees.stream().map(TreeSelect::new).collect(Collectors.toList());

        return list;
    }

    /**
     * 构建前端需要的树结构
     */
    public List<Menu> buildMenuTree(List<Menu> menus){
        //除去重复的菜单项，以menuId为键
        LinkedHashMap<Long,Menu> uniqueMenusMap = new LinkedHashMap<>();
        for(Menu menu:menus){
            //如果菜单id已经存在，则跳过,只保留第一次出现的
            if(!uniqueMenusMap.containsKey(menu.getMenuId())){
                uniqueMenusMap.put(menu.getMenuId(),menu);
            }
        }
        //转化为去重后的列表
        ArrayList<Menu> uniqueMenus = new ArrayList<>(uniqueMenusMap.values());
        ArrayList<Menu> returnMenus = new ArrayList<>();

        //将菜单列表转化为map，快速查找
        HashMap<Long,Menu> menuMap = new HashMap<>();

        for(Menu menu:uniqueMenus){
            menuMap.put(menu.getMenuId(),menu);
            if(menu.getChildren() == null){
                menu.setChildren(new ArrayList<>());
            }else{
                //清空现有的children列表
                menu.getChildren().clear();
            }
        }
        //查找顶级菜单 父ID为0或者null
        HashSet<Long> addedTopMenuIds = new HashSet<>();
        for(Menu menu:uniqueMenus){
            if (menu.getParentId() == 0 || menu.getParentId() == null){
                if (!addedTopMenuIds.contains(menu.getMenuId())){
                    returnMenus.add(menu);
                    addedTopMenuIds.add(menu.getMenuId());
                }
            }else{
                Menu parentMenu = menuMap.get(menu.getParentId());
                if(parentMenu != null){
                    parentMenu.getChildren().add(menu);
                }else{
                    if(!addedTopMenuIds.contains(menu.getMenuId())){
                        returnMenus.add(menu);
                        addedTopMenuIds.add(menu.getMenuId());
                    }
                }
            }
        }
        return returnMenus;
    }
}
