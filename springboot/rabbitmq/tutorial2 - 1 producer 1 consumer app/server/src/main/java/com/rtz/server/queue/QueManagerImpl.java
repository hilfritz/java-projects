package com.rtz.server.queue;

import com.rtz.server.config.BrokerProperties;
import com.rtz.server.mq.listener.RabbitMqConsumer;
import com.rtz.server.mq.publisher.RabbitMqPublisher;
import com.rtz.server.util.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;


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

    private final List<RabbitMqConsumer> listConsumers = new ArrayList<>();
    private final List<RabbitMqPublisher> listPublishers = new ArrayList<>();

    @Autowired BrokerProperties brokerProperties;
    @Autowired RabbitMqPublisher draftQueuePublisher;
    @Autowired RabbitMqPublisher waitingQueuePublisher;
    @Autowired RabbitMqPublisher progressQueuePublisher;
    @Autowired RabbitMqPublisher doneQueuePublisher;

    @Autowired RabbitMqConsumer draftQueueConsumer;
    @Autowired RabbitMqConsumer waitingQueueConsumer;
    @Autowired RabbitMqConsumer progressQueueConsumer;
    @Autowired RabbitMqConsumer doneQueueConsumer;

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

        //RabbitMQConsumer rmcDraft = new RabbitMQConsumer(exchangeName,draftQueue,draftKey, message -> {LOG.info("[queue] [draft] message received: "+message); });
        //RabbitMQConsumer rmcWaiting = new RabbitMQConsumer(exchangeName,waitingQueue,waitingKey, message -> {LOG.info("[queue] [waiting] message received: "+message);});
        //RabbitMQConsumer rmcInProgress = new RabbitMQConsumer(exchangeName,progressQueue, progressKey, message -> {LOG.info("[queue] [progress] message received: "+message);});
        //RabbitMQConsumer rmcDone = new RabbitMQConsumer(exchangeName,doneQueue, doneKey,message -> { LOG.info("[queue] [done] message received: "+message);});
        //listConsumers.add(rmcDraft);
        //listConsumers.add(rmcWaiting);
        //listConsumers.add(rmcInProgress);
        //listConsumers.add(rmcDone);


        ArrayList<Timer> timerList = new ArrayList<>();
        final int[] counter = {0};

        draftQueueConsumer.init(exchangeName,draftQueue,draftKey, message -> {
            LOG.info("[received] [queue] [draft] message "+message);
            //draftQueuePublisher.publish(exchangeName, draftKey, "server-reply= "+message);

            //waitingQueuePublisher.publish(exchangeName, waitingKey, "server-reply= "+message);
            //progressQueuePublisher.publish(exchangeName, draftKey, "server-reply= "+message);
            //progressQueuePublisher.publish(exchangeName, progressKey, "server-reply= "+message);

            if (timerList.isEmpty()) {
                    Timer timer = new Timer();
                    TimerTask task = new TimerTask() {
                        @Override
                        public void run() {
                            LOG.info("[timer] count"+ counter[0]);
                            // Code to be executed periodically
                            draftQueuePublisher.publish(exchangeName, waitingKey, String.format("[%s] server-reply= %s", counter[0], message));
                            draftQueuePublisher.publish(exchangeName, progressKey, String.format("[%s] server-reply= %s", counter[0], message));
                            counter[0]++;
                        }
                    };
                    timer.schedule(task, 5000, 5000);
                    timerList.add(timer);
            }




            // Schedule the task to run every 2 seconds (2000 milliseconds)


        });
        waitingQueueConsumer.init(exchangeName,waitingQueue,waitingKey, message -> {
            LOG.info("[received] [queue] [waiting] message received: "+message);
        });
        progressQueueConsumer.init(exchangeName,progressQueue, progressKey, message -> {
            LOG.info("[received] [queue] [progress] message received: "+message);
        });
        doneQueueConsumer.init(exchangeName,doneQueue, doneKey,message -> {
            LOG.info("[received] [queue] [done] message received: "+message);
        });
        listConsumers.add(draftQueueConsumer);
        //listConsumers.add(waitingQueueConsumer);
        //listConsumers.add(progressQueueConsumer);
        listConsumers.add(doneQueueConsumer);
        listPublishers.add(draftQueuePublisher);
        listPublishers.add(waitingQueuePublisher);
        listPublishers.add(progressQueuePublisher);
        listPublishers.add(doneQueuePublisher);

    }

    @Override
    public List<RabbitMqConsumer> getConsumers() {
        return listConsumers;
    }

    @Override
    public List<RabbitMqPublisher> getPublishers() {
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

    public void processRequesNewQueueItem(){
        QueueItem queueItem = requestNewQueueItem();

    }

    public void addDraftItemToWaitingQueue(){

    }
}
