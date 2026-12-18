package com.fast.system.service.impl;

import com.fast.system.mapper.MenuMapper;
import com.fast.system.service.IMenuService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 菜单业务层
 */
@Service
public class MenuServiceImpl implements IMenuService {

    @Resource
    private MenuMapper menuMapper;

}
