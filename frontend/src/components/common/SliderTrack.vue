<template>
  <div class="slider-track">
    <div class="slider-rail"></div>
    <div class="slider-fill" :style="fillStyle"></div>
    <div class="slider-knob" :style="knobStyle"></div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  value: { type: Number, default: 0 }
})

const clamped = computed(() => Math.min(100, Math.max(0, props.value)))

const fillStyle = computed(() => ({
  width: `${clamped.value}%`
}))

const knobStyle = computed(() => ({
  left: `calc(${clamped.value}% - 8px)`
}))
</script>

<style scoped>
.slider-track {
  position: relative;
  width: 100%;
  height: 16px;
  display: flex;
  align-items: center;
}

.slider-rail {
  width: 100%;
  height: 4px;
  border-radius: 2px;
  background: rgba(255, 255, 255, 0.12);
}

.slider-fill {
  position: absolute;
  left: 0;
  height: 4px;
  border-radius: 2px;
  background: linear-gradient(90deg, var(--primary-indigo) 0%, var(--accent-violet) 100%);
}

.slider-knob {
  position: absolute;
  top: 0;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background: var(--text-primary);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.3);
}
</style>
