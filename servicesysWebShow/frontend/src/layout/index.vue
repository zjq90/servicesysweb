<template>
  <div class="app-wrapper">
    <sidebar class="app-sidebar-container" :class="{ 'hide-sidebar': !sidebar.opened }" />
    <div class="main-container">
      <navbar />
      <app-main />
    </div>
  </div>
</template>

<script>
import { mapState } from 'vuex'
import Sidebar from './Sidebar'
import Navbar from './Navbar'
import AppMain from './AppMain'

export default {
  name: 'Layout',
  components: {
    Sidebar,
    Navbar,
    AppMain
  },
  computed: {
    ...mapState({
      sidebar: state => state.app.sidebar
    })
  }
}
</script>

<style lang="scss" scoped>
.app-wrapper {
  display: flex;
  height: 100%;
  width: 100%;
}

.app-sidebar-container {
  transition: width 0.28s;
  width: 210px !important;
  background-color: #304156;
}

.hide-sidebar {
  width: 64px !important;
}

.main-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
</style>
