<template>
  <div>后台首页</div>

</template>

<script setup>
import {onMounted, ref} from "vue";
import {selectUserList} from "@/api/system/user.js";

const query = ref({
  pageNum :1,
  pageSize:10,
  userName:"张三"
})
onMounted(()=>{
  selectUserList(query.value).then(res=>{

  })
})
</script>



<style scoped>

</style>