package interfaces;

import models.Order;

public interface FeedbackHandler {
    void submitFeedback(Order order, int rating, String comments);
}
