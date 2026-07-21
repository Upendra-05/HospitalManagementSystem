package mypackage.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mypackage.entity.Appointment;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.AppointmentRepo;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepo appointmentRepo;

    public Appointment saveAppointment(Appointment appointment) 
    {
        return appointmentRepo.save(appointment);
    }

    public List<Appointment> getAllAppointments() 
    {
        return appointmentRepo.findAll();
    }

    public Appointment getAppointmentById(Long id) 
    {
    	return appointmentRepo.findById(id)
    	        .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id : " + id));
    }

    public Appointment updateAppointment(Long id, Appointment appointment) 
    {
        appointment.setAppointmentId(id);
        return appointmentRepo.save(appointment);
    }

    public void deleteAppointment(Long id) 
    {
        appointmentRepo.deleteById(id);
    }
}