package com.rtz.server.mq;


import com.rabbitmq.client.*;
import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.consumer.RbmConsumerIntf;
import com.rtz.server.mq.publisher.RbmPublisherIntf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CountDownLatch;

@Service
public class RabbitMq {
    private final Logger LOG = LoggerFactory.getLogger(RabbitMq.class);
    @Autowired
    BrokerProperties brokerProperties;

    private Channel channel;

    void RabbitMq(){

    }

    RabbitMq(){

    }

    public void init(List<RbmConsumerIntf> consumerList, List<RbmPublisherIntf> publisherList){
        String host = brokerProperties.getHost();
        String exchange = brokerProperties.getExchangeName();
        String draftQueue = brokerProperties.getQueueItemDraft();
        String waitingQueue = brokerProperties.getQueueItemWaiting();
        String progressQueue = brokerProperties.getQueueItemInProgress();
        String doneQueue = brokerProperties.getQueueItemDone();
        String draftKey = brokerProperties.getKeyItemDraft();
        String waitingKey = brokerProperties.getKeyItemWaiting();
        String progressKey = brokerProperties.getKeyItemInProgress();
        String doneKey = brokerProperties.getKeyItemDone();
        LOG.info("[init] [MQ] START");
        LOG.info("[init] [MQ] host: "+host);
        LOG.info("[init] [MQ] exchange name: "+exchange);
        //LOG.info("[init] [MQ] queue: queueItemDraft "+draftQueue);
        //LOG.info("[init] [MQ] queue: queueItemWaiting "+waitingQueue);
        //LOG.info("[init] [MQ] queue: queueItemInProgress "+progressQueue);
        //LOG.info("[init] [MQ] queue: queueItemDone"+doneQueue);
        //LOG.info("[init] [MQ] key: "+draftKey);
        //LOG.info("[init] [MQ] key: "+waitingKey);
        //LOG.info("[init] [MQ] key: "+progressKey);
        //LOG.info("[init] [MQ] key: "+doneKey);
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        try (Connection connection = factory.newConnection()) {
            LOG.info("[init] [MQ] connection created ");
            try {
                channel = connection.createChannel();
                LOG.info("[init] [MQ] channel created ");
                channel.exchangeDeclare(exchange, BuiltinExchangeType.DIRECT);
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
        //waiting();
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

    public Channel getChannel() {
        return channel;
    }
}
