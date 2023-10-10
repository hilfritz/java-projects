package com.rtz.server.mq;


import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mqcallback.DoneItemListener;
import com.rtz.server.mqcallback.DraftItemListener;
import com.rtz.server.mqcallback.ProgressItemListener;
import com.rtz.server.mqcallback.WaitingItemListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMq {
    private final Logger LOG = LoggerFactory.getLogger(RabbitMq.class);
    @Autowired
    BrokerProperties brokerProperties;
    @Autowired
    DraftItemListener draftItemListener;
    @Autowired
    DoneItemListener doneItemListener;
    @Autowired
    ProgressItemListener progressItemListener;
    @Autowired
    WaitingItemListener waitingItemListener;



    public void bind(Channel channel, String exchangeName, String queueName, String key) throws Exception{
        boolean durable = false; // Set to true for a durable queue
        boolean exclusive = false; // Set to true for an exclusive queue
        boolean autoDelete = false; // Set to true for auto-deletion when no longer in use
        // Declare a queue
        channel.queueDeclare(queueName, false, false, false, null);
        // Bind the queue to the exchange with a routing key
        channel.queueBind(queueName, exchangeName, key);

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
        //if (1==1){
        //    return;
        //}
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(host);
        try (Connection connection = factory.newConnection()) {
            LOG.info("[init] [MQ] connection created ");
            try {
                Channel channel = connection.createChannel();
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
                channel.basicConsume(draftQueue, true, draftItemListener, consumerTag -> {
                    LOG.info(consumerTag);
                });
                channel.basicConsume(waitingQueue, true, waitingItemListener, consumerTag -> { });
                channel.basicConsume(progressQueue, true, progressItemListener, consumerTag -> { });
                channel.basicConsume(doneQueue, true, doneItemListener, consumerTag -> { });

                LOG.info("[init] [MQ] listeners declared ");
                // Close the channel and connection when done
                channel.close();
            }catch (Exception e){
                e.printStackTrace();
                LOG.error("[init] [MQ] error 1", e);
            }
        }catch (Exception e){
            e.printStackTrace();
            LOG.error("[init] [MQ] error 2", e);
        }
        LOG.info("[init] [MQ] END");

    }
}
