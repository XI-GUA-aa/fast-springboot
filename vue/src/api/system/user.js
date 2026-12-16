import request from '@/utils/request'

//修改个人信息

export function updateProfile(data){
    return request({
        url:'/system/user/profile',
        method:'put',
        data:data

    })
}

export function updatePwd(data) {
    return request({
        url: '/system/user/profile/updatePwd',
        method: 'put',
        data: data

    })
}

//查询用户列表
export function selectUserList(query){
    return request({
        url: '/system/user/selectUserList',
        method: 'get',
        params: query
    })
}
