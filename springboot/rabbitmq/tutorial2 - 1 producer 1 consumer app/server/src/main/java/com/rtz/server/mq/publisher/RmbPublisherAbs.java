package com.rtz.server.mq.publisher;

import com.rabbitmq.client.Channel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class RmbPublisherAbs implements RbmPublisherIntf {
    protected Channel channel;
    protected String key;
}
