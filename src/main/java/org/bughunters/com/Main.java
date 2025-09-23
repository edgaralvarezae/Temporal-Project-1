package org.bughunters.com;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.testing.TestWorkflowEnvironment;
import io.temporal.worker.Worker;
import org.bughunters.com.activities.OrderActivitiesImpl;
import org.bughunters.com.config.TemporalConfig;
import org.bughunters.com.models.Order;
import org.bughunters.com.workflows.OrderWorkflow;
import org.bughunters.com.workflows.OrderWorkflowImpl;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1️⃣ Crear entorno de prueba
        TestWorkflowEnvironment env = TestWorkflowEnvironment.newInstance();

        // 2️⃣ Crear worker y registrar workflow + activities
        Worker worker = env.newWorker("ORDER_TASK_QUEUE");
        worker.registerWorkflowImplementationTypes(OrderWorkflowImpl.class);
        worker.registerActivitiesImplementations(new OrderActivitiesImpl());

        // 3️⃣ Iniciar entorno
        env.start();

        // 4️⃣ Crear client y workflow stub
        WorkflowClient client = env.getWorkflowClient();
        OrderWorkflow workflow = client.newWorkflowStub(
                OrderWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setTaskQueue("ORDER_TASK_QUEUE")
                        .build()
        );

        // 5️⃣ Ejecutar workflow
        workflow.processOrder(new Order("1234",new BigDecimal(10.00)));

        System.out.println("Workflow ejecutado exitosamente!");

        // 6️⃣ Cerrar entorno
        env.close();
    }
}
