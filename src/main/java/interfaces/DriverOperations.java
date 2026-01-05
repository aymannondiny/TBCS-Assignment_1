package interfaces;

import models.Order;

public interface DriverOperations {
    void checkoutDelivery(Order order, String licenseNumber);
}
