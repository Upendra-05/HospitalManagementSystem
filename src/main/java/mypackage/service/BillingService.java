package mypackage.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mypackage.entity.Billing;
import mypackage.exception.ResourceNotFoundException;
import mypackage.repository.BillingRepo;

@Service
public class BillingService {

    @Autowired
    private BillingRepo billingRepo;

    public Billing saveBilling(Billing billing) 
    {
        return billingRepo.save(billing);
    }

    public List<Billing> getAllBills() 
    {
        return billingRepo.findAll();
    }

    public Billing getBillById(Long id) 
    {
    	return billingRepo.findById(id)
    	        .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id : " + id));
    }

    public Billing updateBill(Long id, Billing billing) 
    {
        billing.setBillingId(id);
        return billingRepo.save(billing);
    }

    public void deleteBill(Long id) 
    {
        billingRepo.deleteById(id);
    }
}