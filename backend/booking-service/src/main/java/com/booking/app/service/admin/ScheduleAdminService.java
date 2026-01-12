package com.booking.app.service.admin;

import com.booking.app.dto.admin.ScheduleOverrideResponse;
import com.booking.app.dto.admin.ScheduleTemplateResponse;
import com.booking.app.entity.ScheduleOverride;
import com.booking.app.entity.ScheduleTemplate;
import com.booking.app.exception.ResourceNotFoundException;
import com.booking.app.repository.ScheduleOverrideRepository;
import com.booking.app.repository.ScheduleTemplateRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleAdminService {

    private final ScheduleTemplateRepository templateRepo;
    private final ScheduleOverrideRepository overrideRepo;

    // ================= TEMPLATE =================

    public void createTemplate(ScheduleTemplate t) {
        templateRepo.save(t);
    }

    // 🔑 INI KUNCI UTAMA
    @Transactional(readOnly = true)
    public List<ScheduleTemplateResponse> getTemplates() {

        return templateRepo.findAll().stream()
                .map(t -> new ScheduleTemplateResponse(
                        t.getId(),
                        t.getActiveDays(), // sekarang AMAN
                        t.getStartTime().toString(),
                        t.getEndTime().toString(),
                        t.getQuotaPerHour(),
                        t.getGracePeriodMinutes()
                ))
                .toList();
    }

    public void updateTemplate(Long id, Integer quota) {

        ScheduleTemplate t = templateRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule template not found")
                );

        t.setQuotaPerHour(quota);
        templateRepo.save(t);
    }

    public void deleteTemplate(Long id) {

        ScheduleTemplate t = templateRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule template not found")
                );

        templateRepo.delete(t);
    }

    // ================= OVERRIDE =================

    public ScheduleOverride createOverride(ScheduleOverride o) {

        overrideRepo.findByDate(o.getDate())
                .ifPresent(x -> {
                    throw new RuntimeException("Schedule override already exists");
                });

        return overrideRepo.save(o);
    }

    // (Disarankan juga)
    @Transactional(readOnly = true)
    public List<ScheduleOverrideResponse> getOverrides() {

        return overrideRepo.findAll().stream()
                .map(o -> new ScheduleOverrideResponse(
                        o.getId(),
                        o.getDate().toString(),
                        o.getStartTime().toString(),
                        o.getEndTime().toString(),
                        o.getQuotaPerHour(),
                        o.getIsClosed()
                ))
                .toList();
    }

    public void updateOverride(Long id, Integer quota) {

        ScheduleOverride o = overrideRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule override not found")
                );

        o.setQuotaPerHour(quota);
        overrideRepo.save(o);
    }

    public void deleteOverride(Long id) {

        ScheduleOverride o = overrideRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule override not found")
                );

        overrideRepo.delete(o);
    }
}
