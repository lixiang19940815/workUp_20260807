package com.meditation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SleepController {

    @GetMapping("/report")
    public Map<String, Object> getReport() {
        Map<String, Object> report = new HashMap<>();
        report.put("score", 87);
        report.put("level", "睡眠质量优秀");
        report.put("description", "比上周平均高 6 分，继续保持");
        report.put("duration", "7h 42m");
        report.put("fallAsleep", "14 min");
        report.put("awake", 2);
        report.put("dateRange", LocalDate.now().minusDays(1).toString() + " — " + LocalDate.now().toString());
        report.put("stages", List.of(
                Map.of("name", "深睡", "minutes", 210, "color", "#4338ca"),
                Map.of("name", "浅睡", "minutes", 180, "color", "#6366f1"),
                Map.of("name", "REM", "minutes", 90, "color", "#a78bfa"),
                Map.of("name", "清醒", "minutes", 12, "color", "#64748b")
        ));
        return report;
    }

    @GetMapping("/plan")
    public Map<String, Object> getPlan() {
        Map<String, Object> plan = new HashMap<>();
        plan.put("start", "23:00");
        plan.put("end", "7:00");
        plan.put("duration", "8h 0m");
        plan.put("reminder", true);
        plan.put("sound", true);
        plan.put("smartAlarm", true);
        return plan;
    }

    @GetMapping("/mix")
    public Map<String, Object> getMix() {
        Map<String, Object> mix = new HashMap<>();
        mix.put("preset", "雨夜");
        mix.put("tracks", List.of(
                Map.of("name", "雨声", "en", "Rain", "value", 65),
                Map.of("name", "海浪", "en", "Waves", "value", 40),
                Map.of("name", "森林", "en", "Forest", "value", 80),
                Map.of("name", "营火", "en", "Campfire", "value", 25)
        ));
        return mix;
    }
}
