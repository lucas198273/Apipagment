package apiPagment.aplicationpag.dto;

import java.math.BigDecimal;

public class PaymentRequestDTO {

    private BigDecimal amount;
    private String currency;
    private String method;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }
}
