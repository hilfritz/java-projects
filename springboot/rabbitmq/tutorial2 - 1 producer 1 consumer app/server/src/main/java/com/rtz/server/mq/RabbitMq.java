package com.rtz.server.mq;


import com.rabbitmq.client.*;
import com.rtz.server.config.BrokerProperties;
import com.rtz.server.listener.DoneQueueListener;
import com.rtz.server.listener.DraftQueueListener;
import com.rtz.server.listener.ProgressQueueListener;
import com.rtz.server.listener.WaitingQueueListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CountDownLatch;

@Service
public class RabbitMq {
    private final Logger LOG = LoggerFactory.getLogger(RabbitMq.class);
    @Autowired
    BrokerProperties brokerProperties;
    @Autowired
    DraftQueueListener draftQueueListener;
    @Autowired
    DoneQueueListener doneQueueListener;
    @Autowired
    ProgressQueueListener progressQueueListener;
    @Autowired
    WaitingQueueListener waitingQueueListener;

    private Channel channel;

    void RabbitMq(){

    }

    public void bind(Channel channel, String exchangeName, String queueName, String key) throws Exception{
        boolean durable = false; // Set to true for a durable queue
        boolean exclusive = false; // Set to true for an exclusive queue
        boolean autoDelete = false; // Set to true for auto-deletion when no longer in use
        // Declare a queue
        channel.queueDeclare(queueName, true, false, false, null);
        // Bind the queue to the exchange with a routing key
        channel.queueBind(queueName, exchangeName, key);

    }

    RabbitMq(){

    }

    public void init(){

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
        LOG.info("[init] [MQ] queue: queueItemDraft "+draftQueue);
        LOG.info("[init] [MQ] queue: queueItemWaiting "+waitingQueue);
        LOG.info("[init] [MQ] queue: queueItemInProgress "+progressQueue);
        LOG.info("[init] [MQ] queue: queueItemDone"+doneQueue);
        LOG.info("[init] [MQ] key: "+draftKey);
        LOG.info("[init] [MQ] key: "+waitingKey);
        LOG.info("[init] [MQ] key: "+progressKey);
        LOG.info("[init] [MQ] key: "+doneKey);
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        try (Connection connection = factory.newConnection()) {
            LOG.info("[init] [MQ] connection created ");
            try {
                channel = connection.createChannel();
                LOG.info("[init] [MQ] channel created ");
                // 1st: Declare an exchange
                channel.exchangeDeclare(exchange, BuiltinExchangeType.DIRECT);
                LOG.info("[init] [MQ] exchange declared ");
                //2nd: Declare Queues
                bind(channel, exchange,draftQueue, draftKey);
                bind(channel, exchange,waitingQueue, waitingKey);
                bind(channel, exchange,progressQueue, progressKey);
                bind(channel, exchange,doneQueue, doneKey);
                LOG.info("[init] [MQ] queues declared ");

                //3rd: add Listeners
                channel.basicConsume(draftQueue, true, draftQueueListener, consumerTag -> {
                    LOG.info("mytag: "+consumerTag);
                });
                channel.basicConsume(waitingQueue, true, waitingQueueListener, consumerTag -> {
                    LOG.info(consumerTag);
                });
                channel.basicConsume(progressQueue, true, progressQueueListener, consumerTag -> {
                    LOG.info(consumerTag);
                });
                channel.basicConsume(doneQueue, true, doneQueueListener, consumerTag -> {
                    LOG.info(consumerTag);
                });
                LOG.info("[init] [MQ] listeners declared ");

                CountDownLatch latch = new CountDownLatch(1);
                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                    LOG.info ("Shutting down...");
                    latch.countDown();
                }));
                latch.await();
            }catch (Exception e){
                //e.printStackTrace();
                LOG.error("[init] [MQ] error 1", e);
            }
        }catch (Exception e){
            //e.printStackTrace();
            LOG.error("[init] [MQ] error 2", e);
        }
        LOG.info("[init] [MQ] END");
    }

    public Channel getChannel(){
        if (channel==null){
            init();
        }
        return channel;
    }
}
