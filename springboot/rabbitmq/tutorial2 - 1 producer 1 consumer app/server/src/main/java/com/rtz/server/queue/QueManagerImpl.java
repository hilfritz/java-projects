package com.rtz.server.queue;

import com.rabbitmq.client.DeliverCallback;
import com.rtz.server.config.BrokerProperties;
import com.rtz.server.listener.DoneQueueListener;
import com.rtz.server.listener.DraftQueueListener;
import com.rtz.server.listener.ProgressQueueListener;
import com.rtz.server.listener.WaitingQueueListener;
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

    private List<QueueListener> listQueueListener = new ArrayList<>();

    @Autowired
    BrokerProperties brokerProperties;
    @Autowired
    DoneQueueListener doneQueueListener;
    @Autowired
    DraftQueueListener draftQueueListener;
    @Autowired
    ProgressQueueListener progressQueueListener;
    @Autowired
    WaitingQueueListener waitingQueueListener;


    QueManagerImpl(){
        runTime = new Date();
    }

    @Override
    public void init() {
        initListeners();
    }

    @Override
    public void initListeners() {
        //get the Queuenames

    }

    @Override
    public List<QueueListener> getConsumers() {
        List<QueueListener> list = new ArrayList<>();

        String draftQueue = brokerProperties.getQueueItemDraft();
        String waitingQueue = brokerProperties.getQueueItemWaiting();
        String progressQueue = brokerProperties.getQueueItemInProgress();
        String doneQueue = brokerProperties.getQueueItemDone();
        String draftKey = brokerProperties.getKeyItemDraft();
        String waitingKey = brokerProperties.getKeyItemWaiting();
        String progressKey = brokerProperties.getKeyItemInProgress();
        String doneKey = brokerProperties.getKeyItemDone();

        QueueListener draft = new QueueListener(draftQueue,draftKey, draftQueueListener);
        QueueListener waiting = new QueueListener(waitingQueue,waitingKey, waitingQueueListener);
        QueueListener inprogress = new QueueListener(progressQueue,progressKey, progressQueueListener);
        QueueListener done = new QueueListener(doneQueue,doneKey, doneQueueListener);
        list.add(0,draft);
        list.add(1,waiting);
        list.add(2,inprogress);
        list.add(3,done);
        return list;
    }

    @Override
    public void getProducers() {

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
        LOG.info(brokerProperties.toString());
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
