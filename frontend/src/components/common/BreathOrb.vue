<template>
  <div class="breath-orb" :style="orbSize">
    <div class="outer-glow"></div>
    <div class="mid-ring"></div>
    <div class="inner-ring"></div>
    <div class="center-ball">
      <div class="highlight"></div>
    </div>
    <div class="ball-text">
      <div class="action">吸气</div>
      <div class="seconds">4s</div>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  size: { type: Number, default: 300 }
})
</script>

<style scoped>
.breath-orb {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
}

.outer-glow {
  position: absolute;
  inset: 0;
  border-radius: 50%;
  background: radial-gradient(circle, rgba(124, 58, 237, 0.22) 0%, rgba(124, 58, 237, 0) 70%);
}

.mid-ring {
  position: absolute;
  width: 76.67%;
  height: 76.67%;
  border-radius: 50%;
  border: 1.5px solid rgba(167, 139, 250, 0.35);
}

.inner-ring {
  position: absolute;
  width: 53.33%;
  height: 53.33%;
  border-radius: 50%;
  border: 1.5px solid rgba(167, 139, 250, 0.5);
}

.center-ball {
  position: absolute;
  width: 36.67%;
  height: 36.67%;
  border-radius: 50%;
  background: radial-gradient(circle at 30% 25%, var(--accent-violet-light) 0%, var(--accent-violet) 62%, var(--primary-indigo) 100%);
  box-shadow: 0 0 32px rgba(124, 58, 237, 0.45);
  display: flex;
  align-items: flex-start;
  justify-content: center;
  padding-top: 18%;
}

.highlight {
  width: 30%;
  height: 18%;
  border-radius: 9px;
  background: rgba(255, 255, 255, 0.35);
}

.ball-text {
  position: absolute;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: var(--text-primary);
  z-index: 5;
}

.action {
  font-family: var(--font-title);
  font-size: 20px;
  font-weight: 700;
}

.seconds {
  font-family: var(--font-body);
  font-size: 14px;
  font-weight: 500;
  opacity: 0.8;
}
</style>
