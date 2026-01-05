package services;

import models.Order;

public class PriorityDeliveryService extends DeliveryService {
    @Override
    protected void scheduleVehicle(Order order){
        System.out.println("Priority order: Vehicle assigned within 10 minutes");
    }
    @Override
    protected void notifyDriver(Order order){
        System.out.println("Priority order notified driver immediately");
    }
}
