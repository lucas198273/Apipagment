package apiPagment.aplicationpag.dto;

public class PaymentResponseDTO {

    private final Long paymentId;
    private final String status;
    private final String message;

    public PaymentResponseDTO(Long paymentId, String status, String message) {
        this.paymentId = paymentId;
        this.status = status;
        this.message = message;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
