<template>
  <div class="page">
    <img src="/aurora-bg.png" alt="" class="aurora-bg" />
    <div class="overlay-gradient-report"></div>
    <StatusBar />

    <div class="content-area report-content">
      <div class="header">
        <h1 class="page-title">睡眠报告</h1>
        <p class="page-date">{{ report.dateRange }}</p>
      </div>

      <GlassCard class="score-card" :radius="24" :blur="22" :shadow-opacity="0.22">
        <div class="score-ring">
          <svg viewBox="0 0 116 116" class="score-svg">
            <circle cx="58" cy="58" r="50" stroke="rgba(255,255,255,0.12)" stroke-width="8" fill="none" />
            <circle
              cx="58"
              cy="58"
              r="50"
              stroke="url(#scoreGradient)"
              stroke-width="8"
              fill="none"
              stroke-linecap="round"
              transform="rotate(-90 58 58)"
              stroke-dasharray="314"
              stroke-dashoffset="47"
            />
            <defs>
              <linearGradient id="scoreGradient" x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stop-color="#6366f1" />
                <stop offset="100%" stop-color="#a78bfa" />
              </linearGradient>
            </defs>
          </svg>
        </div>
        <div class="score-info">
          <div class="score-value">{{ report.score }}</div>
          <div class="score-level">{{ report.level }}</div>
          <div class="score-desc">{{ report.description }}</div>
        </div>
      </GlassCard>

      <GlassCard class="stage-card" :radius="24" :blur="22" :shadow-opacity="0.2">
        <div class="stage-header">
          <span class="stage-title">睡眠阶段</span>
          <div class="legend">
            <div class="legend-item"><span class="dot" style="background: var(--stage-deep)"></span>深睡</div>
            <div class="legend-item"><span class="dot" style="background: var(--stage-light)"></span>浅睡</div>
            <div class="legend-item"><span class="dot" style="background: var(--stage-rem)"></span>REM</div>
            <div class="legend-item"><span class="dot" style="background: var(--stage-awake)"></span>清醒</div>
          </div>
        </div>
        <SleepStageChart />
      </GlassCard>

      <div class="metrics">
        <GlassCard class="metric-card" :radius="18" :blur="20">
          <div class="metric-value">{{ report.duration }}</div>
          <div class="metric-label">睡眠时长</div>
        </GlassCard>
        <GlassCard class="metric-card" :radius="18" :blur="20">
          <div class="metric-value">{{ report.fallAsleep }}</div>
          <div class="metric-label">入睡用时</div>
        </GlassCard>
        <GlassCard class="metric-card" :radius="18" :blur="20">
          <div class="metric-value">{{ report.awake }} 次</div>
          <div class="metric-label">觉醒次数</div>
        </GlassCard>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import StatusBar from '../common/StatusBar.vue'
import GlassCard from '../common/GlassCard.vue'
import SleepStageChart from '../common/SleepStageChart.vue'
import { fetchReport } from '../../api/data.js'

const report = ref({
  score: 87,
  level: '睡眠质量优秀',
  description: '比上周平均高 6 分，继续保持',
  duration: '7h 42m',
  fallAsleep: '14 min',
  awake: 2,
  dateRange: '8月5日 — 8月6日'
})

onMounted(async () => {
  report.value = await fetchReport()
})
</script>

<style scoped>
.report-content {
  display: flex;
  flex-direction: column;
  gap: 18px;
  padding-top: 16px;
}

.header {
  display: flex;
  flex-direction: column;
  gap: 4px;
  height: 56px;
}

.page-title {
  font-family: var(--font-title);
  font-size: 28px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
  line-height: 36px;
}

.page-date {
  font-family: var(--font-body);
  font-size: 14px;
  color: var(--text-secondary);
  margin: 0;
}

.score-card {
  width: 100%;
  height: 148px;
  padding: 16px 20px;
  display: flex;
  align-items: center;
  gap: 18px;
}

.score-ring {
  width: 116px;
  height: 116px;
  flex-shrink: 0;
}

.score-svg {
  width: 100%;
  height: 100%;
}

.score-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.score-value {
  font-family: var(--font-title);
  font-size: 48px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 52px;
}

.score-level {
  font-family: var(--font-body);
  font-size: 15px;
  font-weight: 600;
  color: var(--accent-violet-light);
}

.score-desc {
  font-family: var(--font-body);
  font-size: 12px;
  color: var(--text-secondary);
}

.stage-card {
  width: 100%;
  height: 196px;
  padding: 18px;
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.stage-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 19px;
}

.stage-title {
  font-family: var(--font-body);
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
}

.legend {
  display: flex;
  gap: 10px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 4px;
  font-family: var(--font-body);
  font-size: 10px;
  font-weight: 500;
  color: var(--text-secondary);
}

.dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
}

.metrics {
  display: flex;
  gap: 10px;
  height: 92px;
}

.metric-card {
  flex: 1;
  height: 92px;
  border-radius: 18px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 6px;
  padding: 0 4px;
}

.metric-value {
  font-family: var(--font-title);
  font-size: 22px;
  font-weight: 700;
  color: var(--text-primary);
}

.metric-label {
  font-family: var(--font-body);
  font-size: 12px;
  font-weight: 500;
  color: var(--text-secondary);
}
</style>
