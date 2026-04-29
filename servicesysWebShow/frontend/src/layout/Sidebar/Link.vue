<template>
  <a v-if="isExternal" :href="to" target="_blank" class="no-underline">
    <slot />
  </a>
  <router-link v-else :to="to" class="no-underline">
    <slot />
  </router-link>
</template>

<script>
export default {
  name: 'AppLink',
  props: {
    to: {
      type: String,
      required: true
    }
  },
  computed: {
    isExternal() {
      return /^(https?:|mailto:|tel:)/.test(this.to)
    }
  }
}
</script>

<style scoped>
.no-underline {
  text-decoration: none;
}
</style>
