package com.booking.app.service.admin;

import com.booking.app.dto.admin.ServiceRequest;
import com.booking.app.entity.ServiceEntity;
import com.booking.app.exception.ResourceNotFoundException;
import com.booking.app.repository.ServiceRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceService {

    private final ServiceRepository serviceRepo;

    // ================= CREATE =================
    public void create(ServiceEntity s) {
        serviceRepo.save(s);
    }

    // ================= GET ALL =================
    public List<ServiceEntity> getAll() {
        return serviceRepo.findAll();
    }

    // ================= UPDATE (PATCH) =================
    public void update(Long id, ServiceRequest r) {

        ServiceEntity s = serviceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));

        // PATCH behavior (update only provided fields)
        if (r.getServiceName() != null && !r.getServiceName().isBlank()) {
            s.setServiceName(r.getServiceName());
        }

        if (r.getPrice() != null) {
            s.setPrice(r.getPrice());
        }

        if (r.getDuration() != null) {
            s.setDuration(r.getDuration());
        }

        serviceRepo.save(s);
    }

    // ================= DELETE =================
    public void delete(Long id) {

        ServiceEntity service = serviceRepo.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Service not found")
                );

        serviceRepo.delete(service);
    }


}
