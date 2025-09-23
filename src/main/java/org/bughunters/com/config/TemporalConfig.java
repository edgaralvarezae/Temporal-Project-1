package org.bughunters.com.config;

import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import org.bughunters.com.activities.OrderActivitiesImpl;
import org.bughunters.com.workflows.OrderWorkflowImpl;

public class TemporalConfig
{
    public static final String TASK_QUEUE = "ORDER_TASK_QUEUE";

    public static void startWorkers() {
        WorkflowServiceStubs service = WorkflowServiceStubs.newInstance();
        WorkflowClient client = WorkflowClient.newInstance(service);

        WorkerFactory factory = WorkerFactory.newInstance(client);
        Worker worker = factory.newWorker(TASK_QUEUE);

        worker.registerWorkflowImplementationTypes(OrderWorkflowImpl.class);
        worker.registerActivitiesImplementations(new OrderActivitiesImpl());

        factory.start();
    }

}
