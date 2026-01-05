package services;

import models.Order;

public class NormalDeliveryService extends DeliveryService{
    @Override
    protected void scheduleVehicle(Order order)
    {
        System.out.println("Normal order: Vehicle assigned based on availability");
    }
    @Override
    protected void notifyDriver(Order order)
    {
        System.out.println("Driver notified when available");
    }
}
