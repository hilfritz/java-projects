package com.rtz.server.mq;
import com.rabbitmq.client.*;
import com.rtz.server.mq.consumer.RbmConsumerIntf;
import com.rtz.server.mq.publisher.RbmPublisherIntf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CountDownLatch;

@Service
public class RabbitMq {
    private final Logger LOG = LoggerFactory.getLogger(RabbitMq.class);
    private Channel channel;
    RabbitMq(){}
    public void init(String host, String exchange, BuiltinExchangeType exchangeType, List<RbmConsumerIntf> consumerList, List<RbmPublisherIntf> publisherList){
        LOG.info("[init] [MQ] START");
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
}
