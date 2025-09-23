package org.bughunters.com.workflows;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;
import org.bughunters.com.models.Order;

@WorkflowInterface
public interface OrderWorkflow {

    @WorkflowMethod
    void processOrder(Order order);
}
