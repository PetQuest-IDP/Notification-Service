package org.acs.idp.notificationservice.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    @Value("${notifications.exchange}")
    private String exchangeName;

    @Value("${notifications.queue}")
    private String queueName;

    @Bean
    public TopicExchange notificationsExchange() {
        return new TopicExchange(exchangeName, true, false);
    }

    @Bean
    public Queue commentsQueue() {
        return new Queue(queueName, true);
    }

    @Bean
    public Binding commentsBinding(Queue commentsQueue, TopicExchange notificationsExchange) {
        return BindingBuilder.bind(commentsQueue)
                .to(notificationsExchange)
                .with("comment.created");
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
