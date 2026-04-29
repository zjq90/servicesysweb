<template>
  <span class="menu-wrapper">
    <i v-if="icon && !isExternal(icon)" :class="fixIconClass(icon)" />
    <span v-if="title" slot="title">{{ title }}</span>
  </span>
</template>

<script>
export default {
  name: 'MenuItem',
  props: {
    icon: {
      type: String,
      default: ''
    },
    title: {
      type: String,
      default: ''
    }
  },
  methods: {
    isExternal(path) {
      return /^(https?:|mailto:|tel:)/.test(path)
    },
    fixIconClass(name) {
      if (!name) {
        return ''
      }
      if (name.startsWith('el-icon')) {
        return name
      }
      return 'el-icon-' + name
    }
  }
}
</script>

<style scoped>
.menu-wrapper {
  display: flex;
  align-items: center;
}
</style>
