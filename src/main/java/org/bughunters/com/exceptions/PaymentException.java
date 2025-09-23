package org.bughunters.com.exceptions;

public class PaymentException extends RuntimeException{
    public PaymentException(String orderId) {
        super("Fallo al procesar el pago para la orden: " + orderId);
    }
}
