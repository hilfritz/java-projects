package com.rtz.rbmq.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    //PROPERTY FILE properties START
    @Value("${rabbitmq.queue.name}")
    private String queueName;
    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;
    @Value("${rabbitmq.routing.key")
    private String routingKey;

    //PROPERTY FILE properties END

    //【IMPORTANT】【RabbitMQ】【Required-code】 QUEUE - spring bean for rabbitmq 『QUEUE✴️』
    @Bean
    public Queue que(){
        return new Queue(queueName);
    }
    //【IMPORTANT】【RabbitMQ】【Required-code】EXCHANGE -  spring bean for rabbitmq 『EXCHANGE✴️』
    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(exchangeName);
    }



    //【IMPORTANT】【RabbitMQ】【Required-code】BINDING -  binding between queue with exchange using routing key『BINDING✴️』
    @Bean
    public Binding binding(){
        return BindingBuilder
                .bind(que())
                .to(exchange())
                .with(routingKey);
    }


    //【IMPORTANT】【RabbitMQ】【Required-code】Connection factory rabbitmq
    //【IMPORTANT】【RabbitMQ】【Required-code】Rabbit template
    //【IMPORTANT】【RabbitMQ】【Required-code】 RabbitAdmin
    //Above are automatically configured by Springboot
    //no need to manually create configration
}
