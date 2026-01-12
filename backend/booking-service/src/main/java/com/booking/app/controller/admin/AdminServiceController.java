package com.booking.app.controller.admin;

import com.booking.app.dto.admin.ServiceRequest;
import com.booking.app.entity.ServiceEntity;
import com.booking.app.service.admin.AdminServiceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/services")
@RequiredArgsConstructor
public class AdminServiceController {

    private final AdminServiceService service;

    // ================= CREATE =================
    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody ServiceRequest r
    ) {
        ServiceEntity s = new ServiceEntity();
        s.setServiceName(r.getServiceName());
        s.setPrice(r.getPrice());
        s.setDuration(r.getDuration());

        service.create(s);

        return ResponseEntity.status(201).body(
                Map.of(
                        "status", "success",
                        "message", "Service created successfully"
                )
        );
    }

    // ================= GET ALL =================
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Services retrieved successfully",
                        "data", service.getAll()
                )
        );
    }

    // ================= UPDATE =================
    @PatchMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody ServiceRequest r
    ) {
        service.update(id, r);

        return ResponseEntity.ok(
                Map.of(
                    "status", "success",
                    "message", "Service updated successfully"
                )
        );
    }


    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);

        return ResponseEntity.ok(
                Map.of(
                        "status", "success",
                        "message", "Service deleted successfully"
                )
        );
    }
}
