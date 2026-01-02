package apiPagment.aplicationpag.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import apiPagment.aplicationpag.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
