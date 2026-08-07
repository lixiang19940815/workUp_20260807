<template>
  <div class="page">
    <img src="/aurora-bg.png" alt="" class="aurora-bg" />
    <div class="overlay-gradient-home"></div>
    <StatusBar />

    <div class="content-area home-content">
      <!-- 问候区 -->
      <div class="greeting">
        <div class="date">8月6日 周四 · 22:14</div>
        <h1 class="greeting-title">晚安，林夕</h1>
        <p class="greeting-sub">让极光带你潜入今夜的深眠</p>
      </div>

      <!-- 今夜睡眠计划卡 -->
      <GlassCard class="plan-card" :radius="24" :blur="24">
        <div class="plan-header">
          <span class="plan-title">今夜睡眠计划</span>
          <svg class="edit-icon" viewBox="0 0 18 18" fill="none">
            <path d="M3 15l2.5-6.5L11.5 2.5l2 2L7.5 10.5 3 15z" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
        </div>
        <div class="time-row">
          <span class="time-main">{{ plan.start }}</span>
          <span class="time-dash">—</span>
          <span class="time-main">{{ plan.end }}</span>
          <span class="time-duration">{{ plan.duration }}</span>
        </div>
        <div class="timeline">
          <div class="dot start"></div>
          <div class="line"></div>
          <div class="dot end"></div>
        </div>
        <div class="chips">
          <div class="chip">
            <div class="chip-icon">
              <svg viewBox="0 0 14 14" fill="none">
                <circle cx="7" cy="7" r="5" stroke="currentColor" stroke-width="1.2"/>
                <path d="M7 4v3l2 1" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
            <span>睡前提醒</span>
          </div>
          <div class="chip">
            <div class="chip-icon">
              <svg viewBox="0 0 14 14" fill="none">
                <path d="M2 5c0-2 2.5-3 5-3s5 1 5 3-2.5 4-5 4S2 7 2 5z" stroke="currentColor" stroke-width="1.5"/>
                <path d="M2 9c1 1.5 3 2 5 2s4-.5 5-2" stroke="currentColor" stroke-width="1.5"/>
              </svg>
            </div>
            <span>助眠音</span>
          </div>
          <div class="chip">
            <div class="chip-icon">
              <svg viewBox="0 0 14 14" fill="none">
                <circle cx="7" cy="7" r="5" stroke="currentColor" stroke-width="1.2"/>
                <path d="M7 4.5v2.5l1.5 1" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"/>
              </svg>
            </div>
            <span>智能闹钟</span>
          </div>
        </div>
      </GlassCard>

      <!-- 推荐区 -->
      <div class="recommend-section">
        <div class="recommend-header">
          <span class="section-title">为你推荐</span>
          <span class="section-all">全部</span>
        </div>
        <GlassCard class="recommend-card" :radius="18" :blur="20">
          <div class="recommend-icon primary-gradient">
            <svg viewBox="0 0 24 24" fill="none">
              <circle cx="12" cy="12" r="7" stroke="currentColor" stroke-width="1.8"/>
              <circle cx="12" cy="12" r="3" fill="currentColor" fill-opacity="0.25"/>
              <path d="M4 12h4M16 12h4M12 4v4M12 16v4" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
            </svg>
          </div>
          <div class="recommend-info">
            <div class="recommend-name">4-7-8 呼吸引导</div>
            <div class="recommend-desc">缓解焦虑 · 助眠专注</div>
          </div>
          <div class="recommend-right">
            <span class="recommend-time">5 min</span>
            <div class="play-btn">
              <svg viewBox="0 0 8 9" fill="currentColor"><path d="M0 0v9l7-4.5z"/></svg>
            </div>
          </div>
        </GlassCard>
        <GlassCard class="recommend-card" :radius="18" :blur="20">
          <div class="recommend-icon violet-gradient">
            <svg viewBox="0 0 24 24" fill="none">
              <circle cx="12" cy="10" r="6" stroke="currentColor" stroke-width="1.5"/>
              <circle cx="12" cy="16" r="3" fill="currentColor" fill-opacity="0.4"/>
              <path d="M12 4v12" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>
            </svg>
          </div>
          <div class="recommend-info">
            <div class="recommend-name">身体扫描冥想</div>
            <div class="recommend-desc">渐进放松 · 释放疲惫</div>
          </div>
          <div class="recommend-right">
            <span class="recommend-time">15 min</span>
            <div class="play-btn">
              <svg viewBox="0 0 8 9" fill="currentColor"><path d="M0 0v9l7-4.5z"/></svg>
            </div>
          </div>
        </GlassCard>
        <GlassCard class="recommend-card" :radius="18" :blur="20">
          <div class="recommend-icon light-gradient">
            <svg viewBox="0 0 24 24" fill="none">
              <path d="M6 16c0-4 3.5-7 6-9 2.5 2 6 5 6 9a6 6 0 1 1-12 0z" stroke="currentColor" stroke-width="1.5" stroke-linejoin="round"/>
              <path d="M9 18h6M10 14h4" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>
            </svg>
          </div>
          <div class="recommend-info">
            <div class="recommend-name">雨夜白噪音</div>
            <div class="recommend-desc">混合海浪 · 自然疗愈</div>
          </div>
          <div class="recommend-right">
            <span class="recommend-time">∞</span>
            <div class="play-btn">
              <svg viewBox="0 0 8 9" fill="currentColor"><path d="M0 0v9l7-4.5z"/></svg>
            </div>
          </div>
        </GlassCard>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import StatusBar from '../common/StatusBar.vue'
import GlassCard from '../common/GlassCard.vue'
import { fetchPlan } from '../../api/data.js'

const plan = ref({ start: '23:00', end: '7:00', duration: '8h 0m' })

onMounted(async () => {
  plan.value = await fetchPlan()
})
</script>

<style scoped>
.home-content {
  display: flex;
  flex-direction: column;
  gap: 22px;
  padding-top: 10px;
}

.greeting {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.date {
  font-family: var(--font-body);
  font-size: 12px;
  font-weight: 500;
  color: var(--text-secondary);
}

.greeting-title {
  font-family: var(--font-title);
  font-size: 34px;
  font-weight: 600;
  line-height: 44px;
  margin: 0;
}

.greeting-sub {
  font-family: var(--font-body);
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 20px;
  margin: 0;
}

.plan-card {
  width: 100%;
  height: 197px;
  padding: 18px;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.plan-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.plan-title {
  font-family: var(--font-body);
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
}

.edit-icon {
  width: 18px;
  height: 18px;
  color: var(--accent-violet-light);
}

.time-row {
  display: flex;
  align-items: center;
  gap: 12px;
}

.time-main {
  font-family: var(--font-title);
  font-size: 42px;
  font-weight: 700;
  line-height: 44px;
  color: var(--text-primary);
}

.time-dash {
  font-family: var(--font-body);
  font-size: 18px;
  color: var(--text-secondary);
}

.time-duration {
  margin-left: auto;
  font-family: var(--font-body);
  font-size: 13px;
  font-weight: 500;
  color: var(--text-secondary);
}

.timeline {
  display: flex;
  align-items: center;
  width: 100%;
  height: 28px;
}

.dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  flex-shrink: 0;
}

.dot.start {
  background: var(--accent-violet);
}

.dot.end {
  background: var(--accent-violet-light);
}

.line {
  flex: 1;
  height: 2px;
  background: var(--secondary-indigo);
  margin: 0;
}

.chips {
  display: flex;
  gap: 8px;
}

.chip {
  height: 34px;
  border-radius: 17px;
  background: rgba(255, 255, 255, 0.1);
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 0 12px 0 10px;
  font-family: var(--font-body);
  font-size: 11px;
  font-weight: 500;
  color: var(--text-primary);
}

.chip-icon {
  width: 14px;
  height: 14px;
  color: var(--accent-violet-light);
}

.chip-icon svg {
  width: 100%;
  height: 100%;
}

.recommend-section {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.recommend-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.section-title {
  font-family: var(--font-title);
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
}

.section-all {
  font-family: var(--font-body);
  font-size: 12px;
  font-weight: 500;
  color: var(--accent-violet-light);
}

.recommend-card {
  width: 100%;
  height: 72px;
  padding: 14px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.recommend-icon {
  width: 44px;
  height: 44px;
  border-radius: 22px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-primary);
}

.recommend-icon svg {
  width: 24px;
  height: 24px;
}

.primary-gradient {
  background: linear-gradient(135deg, var(--primary-indigo) 0%, var(--accent-violet) 100%);
}

.violet-gradient {
  background: linear-gradient(135deg, var(--accent-violet) 0%, var(--accent-violet-light) 100%);
}

.light-gradient {
  background: linear-gradient(135deg, var(--accent-violet-light) 0%, var(--secondary-indigo) 100%);
}

.recommend-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 3px;
}

.recommend-name {
  font-family: var(--font-body);
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
}

.recommend-desc {
  font-family: var(--font-body);
  font-size: 12px;
  color: var(--text-secondary);
}

.recommend-right {
  display: flex;
  align-items: center;
  gap: 8px;
}

.recommend-time {
  font-family: var(--font-body);
  font-size: 12px;
  font-weight: 500;
  color: var(--text-secondary);
}

.play-btn {
  width: 24px;
  height: 24px;
  border-radius: 12px;
  background: rgba(255, 255, 255, 0.12);
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-primary);
}

.play-btn svg {
  width: 7px;
  height: 8.5px;
  margin-left: 1px;
}
</style>
