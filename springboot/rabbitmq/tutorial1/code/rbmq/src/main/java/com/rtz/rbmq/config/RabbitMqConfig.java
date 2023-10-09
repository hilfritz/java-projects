package com.rtz.rbmq.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    //PROPERTY FILE properties START
    @Value("${rabbitmq.queue.name}") private String queueName;
    @Value("${rabbitmq.exchange.name}") private String exchangeName;
    @Value("${rabbitmq.routing.key}") private String routingKey;

    //《CUSTOM JSON#1》《QUEUE》
    @Value("${rabbitmq.queue.json.name}") private String jsonQueueName;
    //《CUSTOM JSON#1》《ROUTING KEY》
    @Value("${rabbitmq.routing.json.key}") private String routingJsonKey;

    //PROPERTY FILE properties END

    //【IMPORTANT】【RabbitMQ】【Required-code】 QUEUE - spring bean for rabbitmq 『QUEUE✴️』
    @Bean
    public Queue que(){
        return new Queue(queueName);
    }

    /**
     * Custom Queue
     * Soring bean to store json queue
     */

    @Bean
    public Queue jsonQueue(){
        return new Queue(jsonQueueName);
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

    /**
     * Custom Binding for json Queue
     * @return
     */
    @Bean
    public Binding jsonBinding(){
        return BindingBuilder
                .bind(jsonQueue())
                .to(exchange())
                .with(routingJsonKey);
    }

    //【IMPORTANT】【RabbitMQ】【Required-code】Connection factory rabbitmq
    //【IMPORTANT】【RabbitMQ】【Required-code】Rabbit template
    //【IMPORTANT】【RabbitMQ】【Required-code】 RabbitAdmin
    //Above are automatically configured by Springboot
    //no need to manually create configration

    /**
     *《CUSTOM JSON#1》《JSONCONVERTER》
     * Custom Converter to json exchange,json queye
     * @return
     */
    @Bean
    public MessageConverter jsonConverter(){
        return new Jackson2JsonMessageConverter();
    }


    /**
     *《CUSTOM JSON#1》《RABBITTEMPLATE》
     * Custom Rabbit Template
     * @param cf
     * @return
     */
    @Bean
    public AmqpTemplate jsonAmqpTemplate(ConnectionFactory cf){
        RabbitTemplate rt = new RabbitTemplate(cf);
        rt.setMessageConverter(jsonConverter());
        return rt;
    }
}
