import request from '@/utils/request'

//修改个人信息

export function updateProfile(){
    return request({
        url:'/system/user/profile',
        method:'put',
        data:data

    })
}

export function updatePwd() {
    return request({
        url: '/system/user/profile/updatePwd',
        method: 'put',
        data: data

    })
}