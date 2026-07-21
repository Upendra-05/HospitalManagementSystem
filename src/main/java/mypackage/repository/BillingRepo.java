package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Billing;

public interface BillingRepo extends JpaRepository<Billing, Long> 
{

}
