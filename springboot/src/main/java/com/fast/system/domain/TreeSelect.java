package com.fast.system.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 树结构实体类
 *
 */
@Data
public class TreeSelect {

    //节点IF
    //对应菜单的menuId
    private Long id;

    //节点名称
    private String label;

    //子节点列表
    //这个注解 控制JSON序列化时的行为，标识：当只有children不为空的时候，才包含这个字段道JSON中
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<TreeSelect> children;

    /**
     * 构造函数的作用
     * 将Menu对象转化为TreeSelect对象
     * 这个方法 的核心作用就是进行数据转化和树形菜单构建
     *
     * @param menu
     */
    public TreeSelect(Menu menu) {
        this.id = menu.getMenuId();

        this.label = menu.getMenuName();

        this.children = menu.getChildren().stream().map(TreeSelect::new).collect(Collectors.toList());


    }


}
