<template>
  <div class="tab-bar">
    <div class="tab-bar-pill">
      <button
        v-for="tab in tabs"
        :key="tab.key"
        class="tab"
        :class="{ active: modelValue === tab.key }"
        @click="$emit('update:modelValue', tab.key)"
      >
        <div class="tab-icon">
          <svg viewBox="0 0 18 18" fill="none">
            <g v-if="tab.key === 'home'">
              <path d="M9 2l1.8 5.5h5.8l-4.7 3.4 1.8 5.5L9 13l-4.7 3.4 1.8-5.5L1.4 7.5h5.8L9 2z" fill="currentColor" fill-opacity="0.95"/>
            </g>
            <g v-else-if="tab.key === 'breath'">
              <circle cx="9" cy="9" r="6.5" stroke="currentColor" stroke-width="1.4"/>
              <circle cx="9" cy="9" r="3" fill="currentColor" fill-opacity="0.35"/>
              <path d="M2 9h3M13 9h3M9 2v3M9 13v3" stroke="currentColor" stroke-width="1.4" stroke-linecap="round"/>
            </g>
            <g v-else-if="tab.key === 'mix'">
              <path d="M4 14V7M9 14V4M14 14v-4" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
            </g>
            <g v-else-if="tab.key === 'report'">
              <path d="M3 15V9M9 15V5M15 15V7" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
            </g>
          </svg>
        </div>
        <span class="tab-label">{{ tab.label }}</span>
      </button>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  modelValue: { type: String, required: true }
})

const emit = defineEmits(['update:modelValue'])

const tabs = [
  { key: 'home', label: '今夜' },
  { key: 'breath', label: '呼吸' },
  { key: 'mix', label: '混音' },
  { key: 'report', label: '报告' }
]
</script>

<style scoped>
.tab-bar {
  position: absolute;
  left: 0;
  bottom: 0;
  width: 375px;
  height: 95px;
  display: flex;
  align-items: flex-start;
  justify-content: center;
  z-index: 50;
}

.tab-bar-pill {
  width: 335px;
  height: 62px;
  margin-top: 12px;
  border-radius: 36px;
  background: rgba(25, 33, 52, 0.72);
  border: 1px solid rgba(255, 255, 255, 0.12);
  backdrop-filter: blur(18px);
  -webkit-backdrop-filter: blur(18px);
  box-shadow: 0 28px 60px rgba(0, 0, 0, 0.25);
  display: flex;
  padding: 4px;
  gap: 4px;
}

.tab {
  flex: 1;
  height: 54px;
  border-radius: 26px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 4px;
  background: transparent;
  border: none;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all 0.25s ease;
}

.tab.active {
  background: linear-gradient(90deg, var(--primary-indigo) 0%, var(--accent-violet) 100%);
  color: var(--text-primary);
}

.tab-icon {
  width: 18px;
  height: 18px;
}

.tab-icon svg {
  width: 100%;
  height: 100%;
  color: currentColor;
}

.tab-label {
  font-family: var(--font-body);
  font-size: 10px;
  font-weight: 500;
  line-height: 1;
}

.tab.active .tab-label {
  font-weight: 700;
}
</style>
