package com.rtz.server.queue.usecase;

import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.RabbitMq;
import com.rtz.server.queue.QueueItem;
import com.rtz.server.queue.QueueTransfer;
import com.rtz.server.queue.QueueTransferType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AddToWaitingUseCase implements  UseCaseIntf{
    List<QueueItem> list = new ArrayList<>();

    //@Autowired
    //RabbitMq rabbitMq;
    //public AddToWaitingUseCase(RabbitMq rabbitMq){
    //    this.rabbitMq = rabbitMq;
    //}

    //@Autowired
    //BrokerProperties brokerProperties;
    //public AddToWaitingUseCase(BrokerProperties brokerProperties){
    //    this.brokerProperties = brokerProperties;
    //}

    AddToWaitingUseCase(){

    }

    @Override
    public void init(List<QueueItem> list) {
        list.addAll(list);
    }

    @Override
    public void run() {
        QueueTransfer removeFromDraft = new QueueTransfer(QueueTransferType.REMOVE_FROM_DRAFT, list);
        QueueTransfer addToWaiting = new QueueTransfer(QueueTransferType.ADD_TO_WAITING, list);
        try {
            //rabbitMq.getChannel().basicPublish(brokerProperties.getExchangeName(), brokerProperties.getQueueItemDraft(), null, removeFromDraft.toJsonString().getBytes());
            //rabbitMq.getChannel().basicPublish(brokerProperties.getExchangeName(), brokerProperties.getQueueItemWaiting(), null, addToWaiting.toJsonString().getBytes());
        }catch (Exception e){

        }

    }
}
