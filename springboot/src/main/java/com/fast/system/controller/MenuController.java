package com.fast.system.controller;

import com.fast.system.domain.AjaxResult;
import com.fast.system.domain.Menu;
import com.fast.system.service.IMenuService;
import com.fast.system.utils.SecurityUtils;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.security.Security;
import java.util.List;

/**
 * 菜单信息
 */
@RestController
@RequestMapping("/system/menu")
public class MenuController extends BaseController {
    @Resource
    private IMenuService menuService;

    /*
    查询菜单接口
     */
    @GetMapping("/selectMenuList")
    public AjaxResult selectMenuList(Menu menu) {
        List<Menu> list =  menuService.selectMenuList(menu, SecurityUtils.getUserId());
                return success(list);


    }
    /**
     *新增菜单
     */
    @PostMapping("/insertMenu")
    public AjaxResult insertMenu(@RequestBody Menu menu) {
        return toAjax(menuService.insertMenu(menu));
    }

    /**
     * 根据菜单ID查询菜单信息
     */
    @GetMapping("/selectMenuByMenuId/{menuId}")
    public AjaxResult selectMenuByMenuId(@PathVariable Long menuId) {
        return success(menuService.selectMenuByMenuId(menuId));
    }

    /**
     * 修改菜单
     */
    @PutMapping("/updateMenu")
    public AjaxResult updateMenu(@RequestBody Menu menu) {
        //上级菜单不能选择自己, 例如: 将用户管理的上级菜单选择为用户管理
        if (menu.getMenuId().equals(menu.getParentId())) {
            return error("上级菜单不能选择自己");
        }

        return toAjax(menuService.updateMenu(menu));
    }

    /**
     * 删除菜单
     */
    @DeleteMapping("/deleteMenuByMenuId/{menuId}")
    public AjaxResult deleteMenuByMenuId(@PathVariable Long menuId) {
        return toAjax(menuService.deleteMenuByMenuId(menuId));
    }

    /**
     * 根据角色id查询对应的菜单树
     */
    @GetMapping("/selectRoleMenuTree/{roleId}")
    public AjaxResult selectRoleMenuTree(@PathVariable Long roleId){
        //根据角色ID查询菜单树
        List<Menu> menus = menuService.selectMenuList(new Menu(), SecurityUtils.getUserId());

        AjaxResult ajax = new AjaxResult();

        //根据角色ID查询菜单ID

        ajax.put("checkedKeys", menuService.selectMenuListByRoleId(roleId));

        //构建前端需要的下拉树结构


        ajax.put("menus", menuService.buildMenuTreeSelect(menus));

        return ajax;
    }


}

