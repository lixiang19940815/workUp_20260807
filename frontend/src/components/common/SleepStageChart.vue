<template>
  <div class="sleep-chart">
    <div
      v-for="(bar, index) in bars"
      :key="index"
      class="bar"
      :style="barStyle(bar)"
    ></div>
  </div>
</template>

<script setup>
const bars = [
  { height: 24, color: 'var(--stage-light)' },
  { height: 38, color: 'var(--stage-deep)' },
  { height: 60, color: 'var(--stage-deep)' },
  { height: 44, color: 'var(--stage-light)' },
  { height: 78, color: 'var(--stage-deep)' },
  { height: 50, color: 'var(--stage-light)' },
  { height: 86, color: 'var(--stage-deep)' },
  { height: 62, color: 'var(--stage-light)' },
  { height: 34, color: 'var(--stage-rem)' },
  { height: 70, color: 'var(--stage-deep)' },
  { height: 52, color: 'var(--stage-light)' },
  { height: 80, color: 'var(--stage-deep)' },
  { height: 44, color: 'var(--stage-light)' },
  { height: 64, color: 'var(--stage-rem)' },
  { height: 90, color: 'var(--stage-deep)' },
  { height: 56, color: 'var(--stage-light)' },
  { height: 74, color: 'var(--stage-deep)' },
  { height: 40, color: 'var(--stage-awake)' },
  { height: 58, color: 'var(--stage-light)' },
  { height: 28, color: 'var(--stage-awake)' }
]

const barStyle = (bar) => ({
  height: `${bar.height}px`,
  background: bar.color
})
</script>

<style scoped>
.sleep-chart {
  width: 100%;
  height: 116px;
  border-radius: 12px;
  background: rgba(255, 255, 255, 0.04);
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  padding: 10px;
}

.bar {
  width: 12px;
  border-radius: 2px;
  flex-shrink: 0;
}
</style>
