package mypackage.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mypackage.entity.Prescription;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.PrescriptionRepo;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepo prescriptionRepo;

    public Prescription savePrescription(Prescription prescription) 
    {
        return prescriptionRepo.save(prescription);
    }

    public List<Prescription> getAllPrescriptions() 
    {
        return prescriptionRepo.findAll();
    }

    public Prescription getPrescriptionById(Long id) 
    {
    	return prescriptionRepo.findById(id)
    	        .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with id : " + id));
    }

    public Prescription updatePrescription(Long id, Prescription prescription) 
    {
        prescription.setPrescriptionId(id);
        return prescriptionRepo.save(prescription);
    }

    public void deletePrescription(Long id) 
    {
        prescriptionRepo.deleteById(id);
    }
}