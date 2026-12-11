import {request} from "axios";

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