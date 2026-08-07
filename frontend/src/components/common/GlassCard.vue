<template>
  <div
    class="glass-card"
    :class="{ 'with-border-accent': accentBorder }"
    :style="cardStyle"
  >
    <slot />
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  radius: { type: Number, default: 24 },
  blur: { type: Number, default: 24 },
  fillOpacity: { type: Number, default: 0.08 },
  strokeOpacity: { type: Number, default: 0.12 },
  accentBorder: { type: Boolean, default: false },
  accentColor: { type: String, default: 'var(--accent-violet)' },
  shadowOpacity: { type: Number, default: 0.22 }
})

const cardStyle = computed(() => ({
  borderRadius: `${props.radius}px`,
  background: `rgba(255, 255, 255, ${props.fillOpacity})`,
  borderColor: props.accentBorder
    ? `color-mix(in srgb, ${props.accentColor} 55%, transparent)`
    : `rgba(255, 255, 255, ${props.strokeOpacity})`,
  backdropFilter: `blur(${props.blur}px)`,
  WebkitBackdropFilter: `blur(${props.blur}px)`,
  boxShadow: `0 28px 60px rgba(0, 0, 0, ${props.shadowOpacity})`
}))
</script>

<style scoped>
.glass-card {
  border: 1px solid;
}
</style>
