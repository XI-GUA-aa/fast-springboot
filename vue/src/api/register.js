import request from '@/utils/request'

export function register(data){
    return request({
        url:'/register',
        headers:{
            isToken:false
        },
        method:'post',
        data:data
    })
}
