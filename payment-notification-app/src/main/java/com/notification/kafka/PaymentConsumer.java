package com.notification.kafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

import com.notification.dto.PaymentEvent;

@Component
public class PaymentConsumer {

//	@KafkaListener(topics = "payment-events", groupId = "notification-group")
//	public void consume(PaymentEvent event) {
//
//		try {
//			System.out.println("Received Payment Event: " + event);
//
//			// Simulate notification
//			if (event.getAmount() > 5000) {
//				throw new RuntimeException("Simulated failure");
//			}
//
//			System.out.println("Notification sent successfully" + event.getUserId());
//
//		} catch (Exception e) {
//			throw e; // Let retry handle it
//		}

//	}
	
	// commented line used common error handler for retry and dlq.
	
	@RetryableTopic(
		    attempts = "3",
		    backoff = @Backoff(delay = 5000, multiplier = 2),
		    dltTopicSuffix = "-dlq"
		)
		@KafkaListener(topics = "payment-events", groupId = "notification-group")
		public void consume(PaymentEvent event) {

		    System.out.println("Received: " + event);

		    if (event.getAmount() > 8000) {
		        throw new RuntimeException("Simulated failure");
		    }
		}
	
	@KafkaListener(topics = "payment-events-dlq", groupId = "notification-group")
	public void consumeDLQ(PaymentEvent event) {
	    System.out.println("FAILED EVENT: " + event);
	}

}
