<template>
  <router-link :to="to" >
    <!--slot插槽：用来显示包裹在组件标签内的内容-->
    <slot/>
  </router-link>
</template>

<script setup>
defineProps({
  //to属性用来标识连接目标地址
  to:{
    type:String,
    required:true
  }
})
</script>
