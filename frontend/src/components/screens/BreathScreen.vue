<template>
  <div class="page">
    <img src="/aurora-bg.png" alt="" class="aurora-bg" />
    <div class="overlay-gradient-breath"></div>
    <StatusBar />

    <div class="content-area breath-content">
      <div class="top-title">
        <div class="page-name">呼吸引导</div>
        <div class="page-desc">4-7-8 呼吸 · 平静神经系统</div>
      </div>

      <BreathOrb :size="300" />

      <div class="guide-text">
        <div class="guide-main">缓缓吸气，感受腹部像气球一样扩张</div>
        <div class="guide-next">下一环节：屏息 7 秒</div>
      </div>

      <div class="progress-area">
        <div class="progress-bar">
          <div class="progress-fill"></div>
        </div>
        <div class="progress-time">02:34 / 05:00</div>
      </div>

      <div class="controls">
        <button class="control-btn">
          <svg viewBox="0 0 16 16" fill="none">
            <path d="M5 4v8M11 4v8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
            <path d="M2 4v8M8 4v8" stroke="currentColor" stroke-width="2" stroke-linecap="round" opacity="0.4"/>
          </svg>
        </button>
        <button class="control-play gradient-btn">
          <svg viewBox="0 0 10 12" fill="currentColor">
            <rect x="1" y="0" width="2.5" height="12" rx="1" />
            <rect x="6.5" y="0" width="2.5" height="12" rx="1" />
          </svg>
        </button>
        <button class="control-btn">
          <svg viewBox="0 0 16 16" fill="none">
            <path d="M5 4v8M11 4v8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
            <path d="M14 4v8M8 4v8" stroke="currentColor" stroke-width="2" stroke-linecap="round" opacity="0.4"/>
          </svg>
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import StatusBar from '../common/StatusBar.vue'
import BreathOrb from '../common/BreathOrb.vue'
</script>

<style scoped>
.breath-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 38px;
  padding-top: 18.5px;
}

.top-title {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
  height: 42px;
}

.page-name {
  font-family: var(--font-body);
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
}

.page-desc {
  font-family: var(--font-body);
  font-size: 13px;
  color: var(--text-secondary);
}

.guide-text {
  width: 100%;
  height: 41px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.guide-main {
  font-family: var(--font-body);
  font-size: 15px;
  font-weight: 500;
  color: var(--text-primary);
  text-align: center;
}

.guide-next {
  font-family: var(--font-body);
  font-size: 13px;
  color: var(--text-secondary);
  text-align: center;
}

.progress-area {
  width: 100%;
  height: 31px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}

.progress-bar {
  width: 100%;
  height: 6px;
  border-radius: 3px;
  background: rgba(255, 255, 255, 0.12);
  overflow: hidden;
}

.progress-fill {
  width: 47.8%;
  height: 100%;
  border-radius: 3px;
  background: linear-gradient(90deg, var(--primary-indigo) 0%, var(--accent-violet) 100%);
}

.progress-time {
  font-family: var(--font-body);
  font-size: 13px;
  font-weight: 500;
  color: var(--text-secondary);
}

.controls {
  width: 100%;
  height: 72px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 40px;
}

.control-btn {
  width: 48px;
  height: 48px;
  border-radius: 24px;
  background: rgba(255, 255, 255, 0.08);
  border: none;
  color: rgba(255, 255, 255, 0.85);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}

.control-btn svg {
  width: 16px;
  height: 16px;
}

.control-play {
  width: 72px;
  height: 72px;
  border-radius: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-primary);
  border: none;
  cursor: pointer;
  padding-left: 2px;
}

.control-play svg {
  width: 24px;
  height: 24px;
}
</style>
