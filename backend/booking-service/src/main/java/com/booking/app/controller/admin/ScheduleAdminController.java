package com.booking.app.controller.admin;

import com.booking.app.dto.admin.*;
import com.booking.app.entity.ScheduleOverride;
import com.booking.app.entity.ScheduleTemplate;
import com.booking.app.service.admin.ScheduleAdminService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/schedules")
@RequiredArgsConstructor
public class ScheduleAdminController {

    private final ScheduleAdminService service;

    // ================= TEMPLATE =================

    @PostMapping("/templates")
    public ResponseEntity<?> createTemplate(
            @Valid @RequestBody ScheduleTemplateRequest r
    ) {
        ScheduleTemplate t = new ScheduleTemplate();
        t.setActiveDays(r.getActiveDays());
        t.setStartTime(LocalTime.parse(r.getStartTime()));
        t.setEndTime(LocalTime.parse(r.getEndTime()));
        t.setQuotaPerHour(r.getQuotaPerHour());
        t.setGracePeriodMinutes(r.getGracePeriodMinutes());

        service.createTemplate(t);

        return ResponseEntity.status(201).body(
                Map.of(
                        "status", "success",
                        "message", "Schedule template created successfully",
                        "data", new ScheduleTemplateResponse(
                                t.getId(),
                                t.getActiveDays(),
                                t.getStartTime().toString(),
                                t.getEndTime().toString(),
                                t.getQuotaPerHour(),
                                t.getGracePeriodMinutes()
                        )
                )
        );
    }

    @GetMapping("/templates")
    public ResponseEntity<?> getTemplates() {
        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Schedule templates retrieved successfully",
                        "data", service.getTemplates()
                )
        );
    }

    @PatchMapping("/templates/{id}")
    public ResponseEntity<?> updateTemplate(
            @PathVariable Long id,
            @RequestBody ScheduleTemplateRequest r
    ) {
        service.updateTemplate(id, r.getQuotaPerHour());

        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Schedule template updated successfully"
                )
        );
    }

    @DeleteMapping("/templates/{id}")
    public ResponseEntity<?> deleteTemplate(@PathVariable Long id) {
        service.deleteTemplate(id);

        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Schedule template deleted successfully"
                )
        );
    }

    // ================= OVERRIDE =================

    @PostMapping("/overrides")
    public ResponseEntity<?> createOverride(
            @Valid @RequestBody ScheduleOverrideRequest r
    ) {
        ScheduleOverride o = new ScheduleOverride();
        o.setDate(LocalDate.parse(r.getDate()));
        o.setStartTime(LocalTime.parse(r.getStartTime()));
        o.setEndTime(LocalTime.parse(r.getEndTime()));
        o.setQuotaPerHour(r.getQuotaPerHour());
        o.setIsClosed(r.getIsClosed());

        ScheduleOverride saved = service.createOverride(o);

        return ResponseEntity.status(201).body(
                Map.of(
                        "status", "success",
                        "message", "Schedule override created successfully",
                        "data", new ScheduleOverrideResponse(
                                saved.getId(),
                                saved.getDate().toString(),
                                saved.getStartTime().toString(),
                                saved.getEndTime().toString(),
                                saved.getQuotaPerHour(),
                                saved.getIsClosed()
                        )
                )
        );
    }

    @GetMapping("/overrides")
    public ResponseEntity<?> getOverrides() {
        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Schedule overrides retrieved successfully",
                        "data", service.getOverrides()
                )
        );
    }

    @PatchMapping("/overrides/{id}")
    public ResponseEntity<?> updateOverride(
            @PathVariable Long id,
            @RequestBody ScheduleOverrideRequest r
    ) {
        service.updateOverride(id, r.getQuotaPerHour());

        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Schedule override updated successfully"
                )
        );
    }

    @DeleteMapping("/overrides/{id}")
    public ResponseEntity<?> deleteOverride(@PathVariable Long id) {
        service.deleteOverride(id);

        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Schedule override deleted successfully"
                )
        );
    }
}
