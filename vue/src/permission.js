//导入路由实例
import router from './router'
import useUserStore from "@/stores/modules/userStore.js";
import {isReLogin} from "@/utils/request.js";
import {getToken} from "@/utils/auth.js";
import {ElMessage} from "element-plus";
//白名单定义不需要登录就可以访问的路由
const whiteList = ['/login', '/register']

//判断路径是否在白名单中
const isWhiteList = (psth)=>{
    //在白名单直接放行
    return whiteList.includes(psth)
}
//全局路由守卫，每次路由跳转前都会执行这个函数
router.beforeEach((to, from, next)=>{

    //先检查用户是否有token
    if(getToken()){
        //说明已经登录
        if(to.path === '/login' || to.path === '/register'){
            //已经登陆还要登录，直接跳转首页
            next({path:'/'})
        }
        //访问白名单页面
        else if(isWhiteList(to.path)){
            //已经登录还要访问白名单页面，直接跳转首页
            next()

        }else{
            //检查store是否有用户信息
            if(useUserStore().name === ''){
                //用户信息为空，先获取用户信息
                isReLogin.show = true

                //调用获取信息的方法
                useUserStore().getInfo().then(res=>{
                    //清除标志
                    isReLogin.show = false
                    //调转到首页
                    next({path:to.path})
                }).catch(err=>{
                    //调用退出登录
                    useUserStore().logout().then(()=>{
                        ElMessage.error(err)
                        next({path: '/login'})
                    })
                })
            }else{
                //有用户信息
                next()
            }
        }
    }else{
        if(isWhiteList(to.path)){
            next()
        }else{
            next({path: '/login'})
        }
    }
})
