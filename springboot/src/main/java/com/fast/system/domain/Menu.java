package com.fast.system.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class Menu {
    private Long menuId;
    private String menuName;
    private Long parentId;
    private Integer menuSort;
    private String path;
    private String component;
    private String menuType;
    private String icon;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    //子菜单
    private List<Menu> children =  new ArrayList<Menu>();
    //用户ID
    private Long userId;

}
