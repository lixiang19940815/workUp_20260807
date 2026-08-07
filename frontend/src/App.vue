<template>
  <div class="app-shell">
    <div class="phone-stage">
      <div class="screen">
        <component :is="currentScreen" />
      </div>
      <TabBar v-model="activeTab" />
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import HomeScreen from './components/screens/HomeScreen.vue'
import BreathScreen from './components/screens/BreathScreen.vue'
import MixScreen from './components/screens/MixScreen.vue'
import ReportScreen from './components/screens/ReportScreen.vue'
import TabBar from './components/common/TabBar.vue'

const screens = {
  home: HomeScreen,
  breath: BreathScreen,
  mix: MixScreen,
  report: ReportScreen
}

const activeTab = ref('home')
const currentScreen = computed(() => screens[activeTab.value] || HomeScreen)
</script>

<style scoped>
.app-shell {
  width: 100vw;
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #0b0f1c;
}

.phone-stage {
  position: relative;
  width: 375px;
  height: 812px;
  transform-origin: center center;
  overflow: hidden;
  border-radius: 40px;
  box-shadow: 0 40px 100px rgba(0, 0, 0, 0.6);
}

.screen {
  position: absolute;
  inset: 0;
  overflow: hidden;
}

@media (max-width: 400px) {
  .phone-stage {
    width: 100vw;
    height: 100vh;
    border-radius: 0;
    box-shadow: none;
  }
}
</style>
