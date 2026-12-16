package com.fast.system.controller;

import com.fast.system.domain.AjaxResult;
import com.fast.system.domain.TableDataInfo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;

/**
 * 所有控制层的基类，其他控制器可以继承他，把常用方法写在这里，其他的可以继承他
 */
public class BaseController {
    /**
     * 返回成功（无数据）
     */
    public AjaxResult success(){
        return AjaxResult.success();
    }
    /**
     * 返回错误（无数据）
     */
    public AjaxResult error(){
        return AjaxResult.error();
    }
    /**
     * 返回成功（带消息）
     */
    public AjaxResult success(String msg){
        return AjaxResult.success(msg);
    }
    /**
     * 返回成功（带数据）
     */
    public AjaxResult success(Object data){
        return AjaxResult.success(data);
    }
    /**
     * 返回错误（带消息）
     */
    public AjaxResult error(String msg){
        return AjaxResult.error(msg);
    }
    /**
     * 根据收到影响的行数判断操作是否成功
     */
    protected AjaxResult toAjax(int rows){
        return rows > 0 ? AjaxResult.success() : AjaxResult.error();
    }

    /**
     * 设置请求分页数据，启动分页功能
     * 使用场景，再查询列表数据的方法开头调用
     */
    protected void startPage(){
        //获取当前HTTP请求
        HttpServletRequest req =  ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();

        //获取并且转换分页参数
        int pageNum = Integer.parseInt(req.getParameter("pageNum"));
        int pageSize = Integer.parseInt(req.getParameter("pageSize"));

        PageHelper.startPage(pageNum, pageSize).setReasonable(true);

    }
    /**
     * 插入分页 数据
     *
     */

    protected <T> TableDataInfo getDataTable(List<T> list){
        TableDataInfo dataInfo = new TableDataInfo();
        dataInfo.setCode(200);
        dataInfo.setMsg("查询列表成功");
        dataInfo.setRows(list);
        dataInfo.setTotal(new PageInfo<>(list).getTotal());
        return dataInfo;
    }

}
