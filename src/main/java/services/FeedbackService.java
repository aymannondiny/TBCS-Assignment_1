package services;

import enums.OrderStatus;
import interfaces.FeedbackHandler;
import models.Order;
import models.BaseEntity;
import java.util.ArrayList;
import java.util.List;

public class FeedbackService implements FeedbackHandler {

    private static class Feedback extends BaseEntity{
        private Order order;
        private int rating;
        private String comments;
        private static int feedbackCounter;

        public Feedback(Order order, int rating, String comments){
            super("Feedback", feedbackCounter++);
            this.order = order;
            this.rating = rating;
            this.comments = comments;
        }
    }

    private List<Feedback> feedbacks = new ArrayList<Feedback>();

    @Override
    public void submitFeedback(Order order, int rating, String comments){
        if (order.getStatus() != OrderStatus.DELIVERED){
            throw new IllegalStateException("Cannot give feedback for undelivered order");
        }

        if (rating < 1 || rating > 5){
            throw new IllegalArgumentException("Rating must be between 1-5");
        }

        Feedback feedback = new Feedback(order, rating, comments);
        feedbacks.add(feedback);

        System.out.println("\n=== Customer Feedback ===");
        System.out.println("Feedback submitted for order #" +order.getQueueNumber());
        System.out.println("Rating: " + rating+"/5 stars");
        if (comments != null && !comments.trim().isEmpty()){
            System.out.println("Comments: " + comments);
        }
    }

    public double getAverageRating(){
        return feedbacks.stream().mapToInt(f -> f.rating).average().orElse(0.0);
    }
}
