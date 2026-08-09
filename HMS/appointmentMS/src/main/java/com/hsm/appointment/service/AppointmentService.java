package com.hsm.appointment.service;

import com.hsm.appointment.dto.AppointmentDTO;
import com.hsm.appointment.exception.HmsException;

public interface AppointmentService {
     Long scheduleAppointment(AppointmentDTO appointmnetDTO);
     void cancelAppointment(Long appointmentId) throws HmsException;
     void completeAppointment(Long appointmentId);
     void rescheduleAppointment(Long appointmentId,String newDateTime);
     AppointmentDTO getAppointmentDetails(Long appointmentId) throws HmsException ;
}
