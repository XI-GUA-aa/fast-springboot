package com.fast.system.domain.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *路由显示信息
 * 存储前端路由导航项的显示配置
 */
@Data
@NoArgsConstructor
public class MetaVo {
    //导航菜单项显示的标题文字
    private String title;
    private String icon;
    private String path;

    //目录构造函数 标题+图表
    public MetaVo(String title, String icon) {
        this.title = title;
        this.icon = icon;
    }
    //菜单构造函数 标题+图表+访问地址
    public MetaVo(String title, String icon, String path) {
        this.title = title;
        this.icon = icon;
        this.path = path;
    }





}
