package com.rtz.portal.config;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("file:${broker.config.file}")
@Getter
public class BrokerProperties {
    @Value("${broker.spring.rabbitmq.host}") String host;
    @Value("${broker.spring.rabbitmq.port}") String port;
    @Value("${broker.spring.rabbitmq.username}") String username;
    @Value("${broker.spring.rabbitmq.password}") String password;
    @Value("${broker.exchange.name}") String exchangeName;
    @Value("${broker.queue.name.item.draft}") String queueItemDraft;
    @Value("${broker.queue.name.item.waiting}") String queueItemWaiting;
    @Value("${broker.queue.name.item.inprogress}") String queueItemInProgress;
    @Value("${broker.queue.name.item.done}") String queueItemDone;
    @Value("${broker.routing.key.json.item.draft}") String keyItemDraft;
    @Value("${broker.routing.key.json.item.waiting}") String keyItemWaiting;
    @Value("${broker.routing.key.json.item.inprogress}") String keyItemInProgress;
    @Value("${broker.routing.key.json.item.done}") String keyItemDone;

    public BrokerProperties() {
    }

    @Override
    public String toString() {
        return new StringBuilder().append("BrokerConfig{")
                .append("host=").append(host).append(',')
                .append("port=").append(port).append(',')
                .append("username=").append(username).append(',')
                .append("password=").append(password).append(',')
                .append("exhangeName=").append(exchangeName).append(',')
                .append("queueItemDraft=").append(queueItemDraft).append(',')
                .append("queueItemWaiting=").append(queueItemWaiting).append(',')
                .append("queueItemInProgress=").append(queueItemInProgress).append(',')
                .append("queueItemDone=").append(queueItemDone).append(',')
                .append("keyItemJson=").append(keyItemDraft).append(',')
                .append("keyItemWaiting=").append(keyItemWaiting).append(',')
                .append("keyItemInProgress=").append(keyItemInProgress).append(',')
                .append("keyItemDone=").append(keyItemDone)
                .append('}').toString();
    }

    public String getHost() {
        return host;
    }

    public String getPort() {
        return port;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getExchangeName() {
        return exchangeName;
    }

    public String getQueueItemDraft() {
        return queueItemDraft;
    }

    public String getQueueItemWaiting() {
        return queueItemWaiting;
    }

    public String getQueueItemInProgress() {
        return queueItemInProgress;
    }

    public String getQueueItemDone() {
        return queueItemDone;
    }

    public String getKeyItemDraft() {
        return keyItemDraft;
    }

    public String getKeyItemWaiting() {
        return keyItemWaiting;
    }

    public String getKeyItemInProgress() {
        return keyItemInProgress;
    }

    public String getKeyItemDone() {
        return keyItemDone;
    }
}