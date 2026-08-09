package com.hsm.appointment.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hsm.appointment.dto.AppointmentDTO;
import com.hsm.appointment.exception.HmsException;
import com.hsm.appointment.service.AppointmentService;

@RestController
@CrossOrigin
@RequestMapping("/appointment")
@Validated
public class AppointmentAPI {
	@Autowired
	private AppointmentService appointmentService;

	@PostMapping("/schedule")
	public ResponseEntity<Long> scheduleAppointment(@RequestBody AppointmentDTO appointmentDTO) {
		return new ResponseEntity<>(appointmentService.scheduleAppointment(appointmentDTO), HttpStatus.CREATED);
	}

	@PutMapping("/cancel/{appointmentId}")
	public ResponseEntity<String> cancelAppointment(@PathVariable Long appointmentId) throws Exception {
		appointmentService.cancelAppointment(appointmentId);
		return new ResponseEntity<>("Appointment Cancelled", HttpStatus.OK);
	}

	@GetMapping("/get/{appointmentId}")
	public ResponseEntity<AppointmentDTO> getAppointmentDetails(@PathVariable Long appointmentId) throws HmsException {
		return new ResponseEntity<>(appointmentService.getAppointmentDetails(appointmentId), HttpStatus.OK);
	}
}
