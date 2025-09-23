package org.bughunters.com.activities;

import org.bughunters.com.exceptions.InventoryException;
import org.bughunters.com.exceptions.PaymentException;
import org.bughunters.com.models.Order;

public class OrderActivitiesImpl implements OrderActivities{

    @Override
    public boolean checkInventory(Order order) {
        System.out.println("Checking inventory for order " + order.getId());
        if (order.getAmount().doubleValue() <= 0) {
            throw new InventoryException(order.getId());
        }
        return true;
    }

    @Override
    public void chargeCard(Order order) {
        System.out.println("Charging card for order " + order.getId());
        if ("FAIL_PAYMENT".equals(order.getId())) {
            throw new PaymentException(order.getId());
        }
    }

    @Override
    public void sendConfirmation(Order order) {
        System.out.println("Sending confirmation for order " + order.getId());
    }
}

