<template>
  <div class="page">
    <img src="/aurora-bg.png" alt="" class="aurora-bg" />
    <div class="overlay-gradient-mix"></div>
    <StatusBar />

    <div class="content-area mix-content">
      <div class="header">
        <h1 class="page-title">混音实验室</h1>
        <p class="page-subtitle">调配属于你的自然音景</p>
      </div>

      <div class="presets">
        <button
          v-for="preset in presets"
          :key="preset"
          class="preset"
          :class="{ active: activePreset === preset }"
          @click="activePreset = preset"
        >
          {{ preset }}
        </button>
      </div>

      <div class="tracks">
        <GlassCard
          v-for="track in tracks"
          :key="track.name"
          class="track-card"
          :radius="20"
          :blur="18"
          :accent-border="track.name === '雨声'"
          :shadow-opacity="0.2"
        >
          <div class="track-header">
            <div class="track-left">
              <div class="track-icon" :class="track.gradient">
                <svg viewBox="0 0 24 24" fill="none" v-html="track.icon"></svg>
              </div>
              <div class="track-names">
                <div class="track-name">{{ track.name }}</div>
                <div class="track-en">{{ track.en }}</div>
              </div>
            </div>
            <div class="track-percent">{{ track.value }}%</div>
          </div>
          <SliderTrack :value="track.value" />
        </GlassCard>
      </div>

      <button class="save-btn gradient-btn">
        <svg viewBox="0 0 18 18" fill="none">
          <path d="M9 3v12M3 9h12" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <span>保存音景</span>
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { fetchMix } from '../../api/data.js'
import StatusBar from '../common/StatusBar.vue'
import GlassCard from '../common/GlassCard.vue'
import SliderTrack from '../common/SliderTrack.vue'

const activePreset = ref('雨夜')
const presets = ['雨夜', '森林', '营火']

const trackMeta = {
  '雨声': { gradient: 'grad-indigo', icon: '<path d="M6 12c0-3 3-5 6-5s6 2 6 5a6 6 0 1 1-12 0z" stroke="currentColor" stroke-width="1.5" stroke-linejoin="round"/><path d="M8 16h8M10 19h4" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>' },
  '海浪': { gradient: 'grad-indigo-light', icon: '<path d="M4 10c2-2 6-2 8 0s6 2 8 0" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/><path d="M4 14c2-2 6-2 8 0s6 2 8 0" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>' },
  '森林': { gradient: 'grad-violet', icon: '<path d="M12 4v12" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/><circle cx="12" cy="9" r="4" stroke="currentColor" stroke-width="1.5"/><path d="M7 20h10" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>' },
  '营火': { gradient: 'grad-violet-indigo', icon: '<path d="M12 5c-3 3-3 7-1 9-2-1-3-3-3-5 0 4 3 7 6 7s6-3 6-7c0 2-1 4-3 5 2-2 2-6-1-9z" stroke="currentColor" stroke-width="1.5" stroke-linejoin="round"/><path d="M9 18h6" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>' }
}

const tracks = ref(
  ['雨声', '海浪', '森林', '营火'].map((n) => ({
    name: n,
    en: { '雨声': 'Rain', '海浪': 'Waves', '森林': 'Forest', '营火': 'Campfire' }[n],
    value: { '雨声': 65, '海浪': 40, '森林': 80, '营火': 25 }[n],
    ...trackMeta[n]
  }))
)

onMounted(async () => {
  const mix = await fetchMix()
  if (mix.preset) activePreset.value = mix.preset
  if (Array.isArray(mix.tracks)) {
    tracks.value = mix.tracks.map((t) => ({ ...t, ...(trackMeta[t.name] || {}) }))
  }
})
</script>

<style scoped>
.mix-content {
  display: flex;
  flex-direction: column;
  gap: 16px;
  padding-top: 18px;
}

.header {
  display: flex;
  flex-direction: column;
  gap: 6px;
  height: 58px;
}

.page-title {
  font-family: var(--font-title);
  font-size: 28px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
  line-height: 36px;
}

.page-subtitle {
  font-family: var(--font-body);
  font-size: 14px;
  color: var(--text-secondary);
  margin: 0;
}

.presets {
  display: flex;
  gap: 8px;
  height: 32px;
}

.preset {
  height: 32px;
  border-radius: 16px;
  padding: 0 14px;
  background: rgba(255, 255, 255, 0.08);
  border: 1px solid rgba(255, 255, 255, 0.12);
  color: var(--text-secondary);
  font-family: var(--font-body);
  font-size: 12px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.preset.active {
  background: linear-gradient(90deg, var(--primary-indigo) 0%, var(--accent-violet) 100%);
  border-color: transparent;
  color: var(--text-primary);
  font-weight: 600;
}

.tracks {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.track-card {
  width: 100%;
  height: 96px;
  padding: 16px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.track-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 40px;
}

.track-left {
  display: flex;
  align-items: center;
  gap: 12px;
}

.track-icon {
  width: 40px;
  height: 40px;
  border-radius: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-primary);
}

.track-icon svg {
  width: 22px;
  height: 22px;
}

.grad-indigo {
  background: linear-gradient(135deg, var(--primary-indigo) 0%, var(--accent-violet) 100%);
}

.grad-indigo-light {
  background: linear-gradient(135deg, var(--secondary-indigo) 0%, var(--accent-violet-light) 100%);
}

.grad-violet {
  background: linear-gradient(135deg, var(--accent-violet-light) 0%, var(--secondary-indigo) 100%);
}

.grad-violet-indigo {
  background: linear-gradient(135deg, var(--accent-violet) 0%, var(--primary-indigo) 100%);
}

.track-names {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.track-name {
  font-family: var(--font-body);
  font-size: 15px;
  font-weight: 600;
  color: var(--text-primary);
}

.track-en {
  font-family: var(--font-body);
  font-size: 11px;
  font-weight: 500;
  color: var(--text-secondary);
}

.track-percent {
  font-family: var(--font-body);
  font-size: 16px;
  font-weight: 700;
  color: var(--accent-violet-light);
}

.save-btn {
  width: 100%;
  height: 54px;
  border-radius: 27px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  font-family: var(--font-body);
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  border: none;
  margin-top: 4px;
}

.save-btn svg {
  width: 18px;
  height: 18px;
}
</style>
