//导入路由实例
import router from './router'
//白名单定义不需要登录就可以访问的路由
const whiteList = ['/login', '/register']

//判断路径是否在白名单中
const isWhiteList = (psth)=>{
    //在白名单直接放行
    return whiteList.includes(psth)
}
//全局路由守卫，每次路由跳转前都会执行这个函数
router.beforeEach((to, from, next)=>{
    //判断当前路由是否在白名单中
    if(isWhiteList(to.path)){
        //在白名单直接放行
        next()
    }else{
        //不在白名单，判断是否登录
        const token = localStorage.getItem('token')
        if(token){
            //已登录，放行
            next()
        }else{
            //未登录，跳转到登录页
            next('/login')
        }
    }
})