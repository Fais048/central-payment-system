//package com.notification.config;
//
//import org.apache.kafka.common.TopicPartition;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
//import org.springframework.kafka.core.ConsumerFactory;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
//import org.springframework.kafka.listener.DefaultErrorHandler;
//import org.springframework.util.backoff.FixedBackOff;
//
//@Configuration
//public class KafkaConfig {
//
//    @Bean
//    public DefaultErrorHandler errorHandler(KafkaTemplate<String, Object> kafkaTemplate) {
//
//        FixedBackOff backOff = new FixedBackOff(2000L, 3);
//
//        DeadLetterPublishingRecoverer recoverer =
//                new DeadLetterPublishingRecoverer(kafkaTemplate,
//                        (record, ex) -> new TopicPartition("payment-events-dlq", record.partition()));
//
//        return new DefaultErrorHandler(recoverer, backOff);
//    }
//
//    @Bean
//    public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory(
//            ConsumerFactory<String, Object> consumerFactory,
//            KafkaTemplate<String, Object> kafkaTemplate) {
//
//        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
//                new ConcurrentKafkaListenerContainerFactory<>();
//
//        factory.setConsumerFactory(consumerFactory);
//
//        // 🔥 THIS IS THE KEY LINE
//        factory.setCommonErrorHandler(errorHandler(kafkaTemplate));
//
//        return factory;
//    }
//}


// This is required for default error handler.