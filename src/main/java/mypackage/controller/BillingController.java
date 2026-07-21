package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mypackage.entity.Billing;
import mypackage.service.BillingService;

@RestController
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @PostMapping
    public Billing saveBilling(@RequestBody Billing billing) 
    {
        return billingService.saveBilling(billing);
    }

    @GetMapping
    public List<Billing> getAllBills() 
    {
        return billingService.getAllBills();
    }

    @GetMapping("/{id}")
    public Billing getBillById(@PathVariable Long id) 
    {
        return billingService.getBillById(id);
    }

    @PutMapping("/{id}")
    public Billing updateBill(@PathVariable Long id, @RequestBody Billing billing) 
    {
        return billingService.updateBill(id, billing);
    }

    @DeleteMapping("/{id}")
    public String deleteBill(@PathVariable Long id) 
    {
        billingService.deleteBill(id);
        return "Bill deleted successfully";
    }
}