package interfaces;

import models.Customer;
import models.Order;
import java.util.List;

public interface OrderProcessor {
    Order placeOrder(Customer customer, List<String> items, double amount);
}
