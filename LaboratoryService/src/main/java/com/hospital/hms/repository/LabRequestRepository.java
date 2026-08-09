package com.hospital.hms.repository;

import com.hospital.hms.entity.LabRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LabRequestRepository extends JpaRepository<LabRequest, String> {
    List<LabRequest> findByPatientId(String patientId);
    List<LabRequest> findByStatus(String status);
    List<LabRequest> findByTechnicianId(String technicianId);
    List<LabRequest> findByPriority(String priority);
}
