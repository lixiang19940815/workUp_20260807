// 数据层：优先请求后端 /api/*，失败（如纯静态部署无后端）时回退到内置 mock，
// 保证部署链接在“无后端”情况下也能正常展示。

const MOCK = {
  plan: {
    start: '23:00',
    end: '7:00',
    duration: '8h 0m',
    reminder: true,
    sound: true,
    smartAlarm: true
  },
  report: {
    score: 87,
    level: '睡眠质量优秀',
    description: '比上周平均高 6 分，继续保持',
    duration: '7h 42m',
    fallAsleep: '14 min',
    awake: 2,
    dateRange: '8月5日 — 8月6日'
  },
  mix: {
    preset: '雨夜',
    tracks: [
      { name: '雨声', en: 'Rain', value: 65 },
      { name: '海浪', en: 'Waves', value: 40 },
      { name: '森林', en: 'Forest', value: 80 },
      { name: '营火', en: 'Campfire', value: 25 }
    ]
  }
}

async function getJSON(url, fallback, timeout = 3000) {
  try {
    const controller = new AbortController()
    const timer = setTimeout(() => controller.abort(), timeout)
    const res = await fetch(url, { signal: controller.signal })
    clearTimeout(timer)
    if (!res.ok) throw new Error('HTTP ' + res.status)
    return await res.json()
  } catch (e) {
    // 后端不可达（静态部署场景）→ 使用内置兜底数据
    return fallback
  }
}

export function fetchPlan() {
  return getJSON('/api/plan', MOCK.plan)
}

export function fetchReport() {
  return getJSON('/api/report', MOCK.report)
}

export function fetchMix() {
  return getJSON('/api/mix', MOCK.mix)
}
