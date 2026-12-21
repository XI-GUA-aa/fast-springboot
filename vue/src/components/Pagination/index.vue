<template>
  <div class="pagination-container">
    <el-pagination
      v-show="total > 0"
      :total="total"
      :current-page="page"
      :page-size="limit"
      :page-sizes="[10, 20, 30, 50]"
      layout="total, sizes, prev, pager, next, jumper"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script setup>
const props = defineProps({
  total: {
    type: Number,
    default: 0,
  },
  page: {
    type: Number,
    default: 1,
  },
  limit: {
    type: Number,
    default: 10,
  },
})

const emit = defineEmits(['update:page', 'update:limit', 'pagination'])

const handleSizeChange = (size) => {
  emit('update:limit', size)
  emit('update:page', 1)
  emit('pagination')
}

const handleCurrentChange = (page) => {
  emit('update:page', page)
  emit('pagination')
}
</script>

<style scoped>
.pagination-container {
  padding: 16px 0;
}
</style>
