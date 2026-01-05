package interfaces;

import models.Order;
import java.time.LocalDateTime;

public interface KitchenHandler {
    void prepareOrder(Order order);
    LocalDateTime estimatePreparationTime(Order order);
}
