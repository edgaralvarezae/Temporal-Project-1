package org.bughunters.com.exceptions;

public class InventoryException extends RuntimeException{
    public InventoryException(String orderId) {
        super("No hay inventario para la orden: " + orderId);
    }

}
