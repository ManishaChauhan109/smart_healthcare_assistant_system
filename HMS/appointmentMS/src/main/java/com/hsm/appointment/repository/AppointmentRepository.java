package com.hsm.appointment.repository;

import org.springframework.data.repository.CrudRepository;
import com.hsm.appointment.entity.Appointment;


public interface AppointmentRepository extends CrudRepository<Appointment,Long>{

}
