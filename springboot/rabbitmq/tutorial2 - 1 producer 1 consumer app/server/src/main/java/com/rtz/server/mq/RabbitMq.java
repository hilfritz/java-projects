package com.rtz.server.mq;
import com.rabbitmq.client.*;
import com.rtz.server.mq.consumer.RbmConsumerIntf;
import com.rtz.server.mq.publisher.RbmPublisherIntf;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;

@Getter
@Setter
@Service
public class RabbitMq {
    private final Logger LOG = LoggerFactory.getLogger(RabbitMq.class);
    private Channel channel;
    List<RbmConsumerIntf> consumerList = Collections.emptyList();
    List<RbmPublisherIntf> publisherList = Collections.emptyList();
    String host;
    String exchange;
    BuiltinExchangeType exchangeType;
    boolean isDeleteAll = false;

    RabbitMq(){}
    public void run(){
        run(host, exchange, exchangeType);
    }
    public void run(String host, String exchange, BuiltinExchangeType exchangeType){
        run(host, exchange, exchangeType, this.consumerList, this.publisherList);
    }
    public void run(String host, String exchange, BuiltinExchangeType exchangeType, List<RbmConsumerIntf> consumerList, List<RbmPublisherIntf> publisherList){
        LOG.info("[init] [MQ] START");
        this.host = host;
        this.exchange = exchange;
        this.exchangeType = exchangeType;
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        LOG.info("[init] [MQ] host: "+host);
        try (Connection connection = factory.newConnection()) {
            LOG.info("[init] [MQ] connection created ");
            try {
                channel = connection.createChannel();
                LOG.info("[init] [MQ] channel created ");
                channel.exchangeDeclare(exchange, exchangeType);
                LOG.info("[init] [MQ] exchange declared ");
                consumerList.forEach(rbmConsumerIntt -> {
                            rbmConsumerIntt.setChannel(channel);
                            rbmConsumerIntt.consumeMessages();
                        }
                );
                publisherList.forEach(rmp->rmp.setChannel(channel));
                LOG.info("[init] [MQ] queues declared ");
                LOG.info("[init] [MQ] listeners declared ");
                closeWhenAppClose();
            }catch (Exception e){
                LOG.error("[init] [MQ] error 1", e);
            }
        }catch (Exception e){
            LOG.error("[init] [MQ] error 2", e);
        }
        LOG.info("[init] [MQ] END");
    }
    public void closeWhenAppClose(){
        try {
            CountDownLatch latch = new CountDownLatch(1);
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                LOG.info("Shutting down...");
                latch.countDown();
            }));
            latch.await();
        }catch (Exception e){
            LOG.info("",e);
        }
    }

    public void waiting() {
        try {
            CountDownLatch latch = new CountDownLatch(1);
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                LOG.info ("Shutting down...");
                latch.countDown();
            }));
            latch.await();
        }catch (Exception e){
            LOG.info("",e);
        }
    }

    public void deleteAll(){
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        try (Connection connection = factory.newConnection()) {
            LOG.info("[deleteAll] [MQ] connection created ");
            try {
                channel = connection.createChannel();
                LOG.info("[deleteAll] [MQ] channel created ");
                channel.exchangeDelete(exchange);
                LOG.info("[deleteAll] [MQ] exchange deleted ");
                consumerList.forEach(rbmConsumerIntt -> {
                            try {
                                channel.queueDelete(rbmConsumerIntt.getQueueName());
                                LOG.info("[deleteAll] [MQ] queue deleted:"+rbmConsumerIntt.getQueueName());
                            } catch (IOException e) {
                                LOG.error("",e);
                            }
                        }
                );
                LOG.info("[deleteAll] [MQ] queues deleted ");
                //closeWhenAppClose();
            }catch (Exception e){
                LOG.error("[deleteAll] [MQ] error 1", e);
            }
        }catch (Exception e){
            LOG.error("[deleteAll] [MQ] error 2", e);
        }
    }
}
