import { createApp } from 'vue'
import store from './stores'
import '@/assets/styles/all.css'

import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
//导入ElementPlus的中文语言包
import zhCn from 'element-plus/es/locale/lang/zh-cn'

import App from './App.vue'
import router from './router'
//引入路由守卫
import './permission'

import Pagination from '@/components/Pagination'

import VxeUIBase from 'vxe-pc-ui'
import  'vxe-pc-ui/es/style.css'

import SvgIcon from '@/components/SvgIcon'
import 'virtual:svg-icons-register'
import IconSelect from '@/components/IconSelect'


const app = createApp(App)
app.use(store)
app.use(router)
app.use(VxeUIBase)
app.component('IconSelect', IconSelect)

//遍历ElementPlus的所有图标, 并且全部注册
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}

app.component('svg-icon', SvgIcon)

app.use(ElementPlus, {
    //本地化配置: 设置为中文
    locale: zhCn,
})
app.component('Pagination', Pagination)

app.mount('#app')
