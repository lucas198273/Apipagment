package apiPagment.aplicationpag.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apiPagment.aplicationpag.dto.PaymentRequestDTO;
import apiPagment.aplicationpag.dto.PaymentResponseDTO;
import apiPagment.aplicationpag.entity.Payment;
import apiPagment.aplicationpag.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public PaymentResponseDTO createPayment(@RequestBody PaymentRequestDTO dto) {

        Payment payment = service.createPayment(dto);

        return new PaymentResponseDTO(
                payment.getId(),
                payment.getStatus(),
                "Pagamento criado com sucesso"
        );
    }
}
