package com.fast.system.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户和用户角色关联mapper
 */
@Mapper
public interface UserRoleMapper {
    /**
     * 用户和角色关联
     * @param userId
     * @param roleId
     * @return 是否新增成功
     */
    int insertUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    /**
     * 根据用户id删除用户和角色关联
     * @param userId
     * @return 是否删除成功
     */
    int deleteUserRoleByUserId(Long userId);

    /**
     * 批量删除用户与角色关联
     * @param userIds
     */
    int deleteUserRoles(Long[] userIds);

    /**
     * 根据用户ID查询角色ID
     * @param userId
     * @return
     */
    Long selectRoleIdByUserId(Long userId);
}
