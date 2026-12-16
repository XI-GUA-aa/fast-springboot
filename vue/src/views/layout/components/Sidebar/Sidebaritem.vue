<template>
<!--第一步：检查这个菜单项是都应该显示-->
  <div v-if = "!item.hidden">
    <!--情况1 当这个菜单项没有子菜单的时候-->
    <template v-if = "shouldShowSingleItem">
      <app-link :to="singleItemPath">
        <el-menu-item :index="singleItemPath">
          <svg-icon :icon-class="onlyOneChild.meta.icon || (item.meta && item.meta.icon)" style="margin-right: 10px"/>
          <template #title>
            <span style="margin-left: 2px">
              {{onlyOneChild.meta.title}}
            </span>
          </template>
        </el-menu-item>
      </app-link>
    </template>
    <!--情况2 折叠菜单的时候-->
    <el-sub-menu v-else :index = "resolvePath(item.path)" teleported>
      <template v-if="item.meta" #title>
        <svg-icon :icon-class="item.meta.icon" style="margin-right:10px"/>
        <span style="margin-left: 2px">
              {{item.meta.title}}
        </span>
      </template>
      <!--递归渲染子菜单项-->
      <Sidebaritem :item="child" v-for="child in item.children" :key="child.path" :base-path="resolvePath(item.path)" is-next/>
    </el-sub-menu>
  </div>
</template>

<script setup>
import {computed} from "vue";
import AppLink from "@/views/layout/components/Sidebar/appLink.vue";
import SvgIcon from "@/components/SvgIcon/index.vue";

const props = defineProps({
  //菜单项的数据对象，必须传入
  item:{
    type:Object,
    required:true
  },
  //标记是否嵌套调用
  isNext:{
    type:Boolean,
    default:false
  },
  //基础路径，用户拼接完整的路由路径
  basePath:{
    type:String,
    default:''
  }
})

//计算当前菜单项的唯一显示子项
const onlyOneChild = computed(() => {
  const children = props.item.children || []
  const showingChildren = children.filter(child => !child.hidden)

  if (showingChildren.length === 1) {
    return showingChildren[0]
  }

  if (showingChildren.length === 0) {
    return {
      ...props.item,
      path: '',
      noShowingChildren: true,
    }
  }

  return null
})

const shouldShowSingleItem = computed(() => {
  const child = onlyOneChild.value
  return Boolean(child)
    && (!child.children || child.noShowingChildren)
    && !props.item.alwaysShow
})

const singleItemPath = computed(() => {
  const childPath = onlyOneChild.value.path
  return resolvePath(childPath || props.item.path)
})

//解析并拼接路由路径，处理特殊情况
const resolvePath = (routePath) =>{
  //拼接基础路径和相对路径
  if (!routePath) return props.basePath || '/'
  if (routePath.startsWith('/')) return routePath
  return `${props.basePath}/${routePath}`.replace(/\/+/g, '/')
}
</script>

<style scoped>

</style>
