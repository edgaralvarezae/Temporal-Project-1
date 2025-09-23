package org.bughunters.com.activities;

import io.temporal.activity.ActivityInterface;
import org.bughunters.com.models.Order;

@ActivityInterface
public interface OrderActivities {
    boolean checkInventory(Order order);
    void chargeCard(Order order);
    void sendConfirmation(Order order);
}
