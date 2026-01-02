package apiPagment.aplicationpag.service;

import org.springframework.stereotype.Service;

import apiPagment.aplicationpag.dto.PaymentRequestDTO;
import apiPagment.aplicationpag.entity.Payment;
import apiPagment.aplicationpag.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }
    public Payment createPayment(PaymentRequestDTO dto) {
    Payment payment = new Payment();
    payment.setAmount(dto.getAmount());
    payment.setCurrency(dto.getCurrency());
    payment.setMethod(dto.getMethod());
    payment.setStatus("CREATED");

    return repository.save(payment);
    
}

}
