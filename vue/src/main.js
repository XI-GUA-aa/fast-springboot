import { createApp } from 'vue'
import {ElementPlus} from "@element-plus/icons-vue";
import 'element-plus/dist/index.css'
import { createPinia } from 'pinia'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
//导入中文语言包
import zhCn from "element-plus/es/locale/lang/zh-cn";
import './permission.js'
import App from './App.vue'
import router from './router'
import store from './stores'



const app = createApp(App)

app.use(createPinia())
app.use(router)

app.use(ElementPlus)

app.use(store)

app.use(ElementPlus,{
    //本地化哦欸之
    locale:zhCn
})

//遍历所有图表 全部注册
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
app.mount('#app')
