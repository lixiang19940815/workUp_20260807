<template>
  <div class="status-bar">
    <div class="time">9:41</div>
    <div class="icons">
      <svg class="icon" viewBox="0 0 16 12" fill="none">
        <path d="M1 8.5c1.5-1.5 4.5-1.5 6 0M3 6c1-1 3-1 4 0M5 3.5a1 1 0 1 0 0-2 1 1 0 0 0 0 2" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"/>
      </svg>
      <svg class="icon" viewBox="0 0 16 12" fill="none">
        <path d="M1 11h14M3 8h10M5 5h6M7 2h2" stroke="currentColor" stroke-width="1.5" stroke-linecap="round"/>
      </svg>
      <div class="battery">
        <div class="battery-body">
          <div class="battery-level"></div>
        </div>
        <div class="battery-cap"></div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.status-bar {
  position: absolute;
  top: 0;
  left: 0;
  width: 375px;
  height: 62px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 26px;
  color: var(--text-primary);
  z-index: 50;
}

.time {
  font-family: var(--font-status);
  font-size: 15px;
  font-weight: 500;
  margin-top: 10px;
}

.icons {
  display: flex;
  align-items: center;
  gap: 6px;
  margin-top: 8px;
}

.icon {
  width: 16px;
  height: 12px;
  color: currentColor;
}

.battery {
  display: flex;
  align-items: center;
  gap: 1px;
}

.battery-body {
  width: 22px;
  height: 11px;
  border: 1px solid rgba(255, 255, 255, 0.55);
  border-radius: 2px;
  padding: 1px;
  display: flex;
  align-items: center;
}

.battery-level {
  width: 14px;
  height: 7px;
  background: rgba(255, 255, 255, 0.9);
  border-radius: 1px;
}

.battery-cap {
  width: 1.5px;
  height: 4px;
  background: rgba(255, 255, 255, 0.55);
  border-radius: 0 1px 1px 0;
}
</style>
