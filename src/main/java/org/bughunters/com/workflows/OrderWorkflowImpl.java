package org.bughunters.com.workflows;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;
import org.bughunters.com.activities.OrderActivities;
import org.bughunters.com.models.Order;

import java.time.Duration;

public class OrderWorkflowImpl implements OrderWorkflow{
    private final OrderActivities activities;

    public OrderWorkflowImpl() {

        RetryOptions retryOptions = RetryOptions.newBuilder()
                .setInitialInterval(Duration.ofSeconds(5))    // tiempo antes del primer reintento
                .setBackoffCoefficient(2.0)                  // factor multiplicador de espera
                .setMaximumAttempts(3)                       // máx de intentos
                .build();

        ActivityOptions options = ActivityOptions.newBuilder()
                .setStartToCloseTimeout(Duration.ofSeconds(30))  // cada ejecución de la Activity
                .setScheduleToCloseTimeout(Duration.ofMinutes(2)) // tiempo total con reintentos
                .setRetryOptions(retryOptions)                   // reintentos configurados
                .build();

        this.activities = Workflow.newActivityStub(OrderActivities.class, options);
    }


    @Override
    public void processOrder(Order order) {
        boolean inventoryOk = activities.checkInventory(order);
        if (!inventoryOk) {
            throw new RuntimeException("No inventory for order: " + order.getId());
        }

        activities.chargeCard(order);
        activities.sendConfirmation(order);
    }
}
