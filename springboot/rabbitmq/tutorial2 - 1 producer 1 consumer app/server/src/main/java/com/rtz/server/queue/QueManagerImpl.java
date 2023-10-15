package com.rtz.server.queue;

import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.consumer.RbmConsumerIntf;
import com.rtz.server.mq.publisher.RbmPublisherIntf;
import com.rtz.server.util.DateUtil;
import com.rtz.server.util.MyCounter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;


@Service
public class QueManagerImpl implements  QueueManager{
    private final Logger LOG = LoggerFactory.getLogger(QueManagerImpl.class);

    private Date runTime = null;
    private final long queuestartingNumber = 100;
    private long latestQueueNumber = queuestartingNumber;

    public static final long QUEUE_MANAGER_RUN_FREQUENCY = 10000;
    public  List<QueueItem> draftQueueItems = new  ArrayList<QueueItem>();
    public  List<QueueItem> waitingQueueItems = new  ArrayList<QueueItem>();
    public  List<QueueItem> progressQueueItems = new  ArrayList<QueueItem>();
    public List<QueueItem> doneQueueItems = new  ArrayList<QueueItem>();

    private final List<RbmConsumerIntf> listConsumers = new ArrayList<>();
    private final List<RbmPublisherIntf> listPublishers = new ArrayList<>();

    @Autowired BrokerProperties brokerProperties;
    @Autowired
    RbmPublisherIntf draftQueuePublisher;
    @Autowired
    RbmPublisherIntf waitingQueuePublisher;
    @Autowired
    RbmPublisherIntf progressQueuePublisher;
    @Autowired
    RbmPublisherIntf doneQueuePublisher;

    @Autowired
    RbmConsumerIntf draftQueueConsumer;
    @Autowired
    RbmConsumerIntf waitingQueueConsumer;
    @Autowired
    RbmConsumerIntf progressQueueConsumer;
    @Autowired
    RbmConsumerIntf doneQueueConsumer;

    QueManagerImpl(){
        runTime = new Date();
    }

    @Override
    public void init() {
        initListeners();
    }

    @Override
    public void initListeners() {
        String exchangeName = brokerProperties.getExchangeName();
        String draftQueue = brokerProperties.getQueueItemDraft();
        String waitingQueue = brokerProperties.getQueueItemWaiting();
        String progressQueue = brokerProperties.getQueueItemInProgress();
        String doneQueue = brokerProperties.getQueueItemDone();
        String draftKey = brokerProperties.getKeyItemDraft();
        String waitingKey = brokerProperties.getKeyItemWaiting();
        String progressKey = brokerProperties.getKeyItemInProgress();
        String doneKey = brokerProperties.getKeyItemDone();
        ArrayList<Timer> timerList = new ArrayList<>();

        AtomicInteger counter = MyCounter.getCounter();
        draftQueueConsumer.init(exchangeName,draftQueue,draftKey, message -> {
            LOG.info("[queue][received][draft] : "+message);
            if (timerList.isEmpty()) {
                    Timer timer = new Timer();
                    TimerTask task = new TimerTask() {
                        @Override
                        public void run() {
                            int count = counter.getAndIncrement();
                            //FANOUT PUBLISH BELOW
                            //waitingQueuePublisher.setKey("");
                            //waitingQueuePublisher.publish(exchangeName, waitingQueuePublisher.getKey(), String.format("Hi Portal [%s] [SER_POR]", counter));
                            //DIRECT PUBLISH BELOW
                            waitingQueuePublisher.setKey(waitingQueueConsumer.getKey());
                            waitingQueuePublisher.publish(exchangeName, waitingQueuePublisher.getKey(), String.format("Hi Portal [%s] [SER_POR]", counter));
                            LOG.info("[timer] count"+ count);
                        }
                    };
                    timer.schedule(task, 5000, 5000);
                    timerList.add(timer);
            }
        });
        waitingQueueConsumer.init(exchangeName,waitingQueue,waitingKey, true, message -> {
            LOG.info("[received] [POR_SER][queue][waiting] : "+message);
        });
        progressQueueConsumer.init(exchangeName,progressQueue, progressKey, true, message -> {
            LOG.info("[received] [POR_SER][queue][progress] : "+message);
        });
        doneQueueConsumer.init(exchangeName,doneQueue, doneKey,true, message ->
            LOG.info("[received] [POR_SER][queue][done] : "+message)
        );
        listConsumers.add(draftQueueConsumer);
        listConsumers.add(waitingQueueConsumer);
        listConsumers.add(progressQueueConsumer);
        listConsumers.add(doneQueueConsumer);
        listPublishers.add(draftQueuePublisher);
        listPublishers.add(waitingQueuePublisher);
        listPublishers.add(progressQueuePublisher);
        listPublishers.add(doneQueuePublisher);


    }

    @Override
    public List<RbmConsumerIntf> getConsumers() {
        return listConsumers;
    }

    @Override
    public List<RbmPublisherIntf> getPublishers() {
        return listPublishers;
    }

    public void run(){
        //Timer timer = new Timer();
        final StringBuilder sb = new StringBuilder();

        sb.append("[scheduled-run] runTime=").append(DateUtil.dateToString(runTime)).
                append(",latestQueue=").append(latestQueueNumber).
                append(",draftQueueItems.size=:").append(draftQueueItems.size()).
                        append(", waitingQueueItems.size=").append(waitingQueueItems.size()).
                                append(",progressQueueItems.size=").append(progressQueueItems.size()).
                                        append(",doneQueueItems.size=").append(doneQueueItems.size());
        //LOG.info(sb.toString());
        //LOG.info(brokerProperties.toString());
        //LOG.info("[QM] []");
    }


    public void clear(){
        draftQueueItems.clear();
        waitingQueueItems.clear();
        progressQueueItems.clear();
        doneQueueItems.clear();
    }

    public String generateId(){
        return UUID.randomUUID().toString();
    }

    public boolean isInside(QueueItem queueItem, List<QueueItem> list){
        if (list==null)
            return false;
        if (list.isEmpty())
            return false;
        for (QueueItem item : list) {
            if (item.getId().equals(queueItem.getId()) &&
                    item.getQueueNumber().equals(queueItem.getQueueNumber()) &&
                    item.getDate().equals(queueItem.getDate())) {
                return true; // Item with matching id, queueNumber, and date found
            }
        }
        return false; // Item not found
    }

    public Date getRunTime() {
        return runTime;
    }

    public void setRunTime(Date runTime) {
        this.runTime = runTime;
    }

    public QueueItem requestNewQueueItem(){
        return new QueueItem(generateId(), String.valueOf(latestQueueNumber++), new Date());
    }
}
