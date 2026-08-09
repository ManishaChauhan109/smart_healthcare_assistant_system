package com.hsm.appointment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hsm.appointment.dto.AppointmentDTO;
import com.hsm.appointment.dto.Status;
import com.hsm.appointment.entity.Appointment;
import com.hsm.appointment.exception.HmsException;
import com.hsm.appointment.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService {
	@Autowired
	private AppointmentRepository appointmentRepository;

	public Long scheduleAppointment(AppointmentDTO appointmentDTO) {
		appointmentDTO.setStatus(Status.SCHEDULED);
		return appointmentRepository.save(appointmentDTO.toEntity()).getId();
	}

	public void cancelAppointment(Long appointmentId) throws HmsException {
		Appointment appointment = appointmentRepository.findById(appointmentId)
				.orElseThrow(() -> new HmsException("APPOINTMENT_NOT_FOUND"));
		if (appointment.getStatus().equals(Status.CANCELLED)) {
			throw new HmsException("APPOINTMENT_ALREADY_CANCELLED");
		}
		appointment.setStatus(Status.CANCELLED);
		appointmentRepository.save(appointment);
	}

	public AppointmentDTO getAppointmentDetails(Long appointmentId) throws HmsException {
		return appointmentRepository.findById(appointmentId)
				.orElseThrow(() -> new HmsException("APPOINTMENT_NOT_FOUND")).toDTO();
	}

	@Override
	public void completeAppointment(Long appointmentId) {
		// TODO Auto-generated method stub

	}

	@Override
	public void rescheduleAppointment(Long appointmentId, String newDateTime) {
		// TODO Auto-generated method stub

	}

}
