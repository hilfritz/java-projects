package com.rtz.server.queue;

import java.util.Date;

public class QueueItem {
    private String id;
    private String queueNumber;
    private Date date;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getQueueNumber() {
        return queueNumber;
    }

    public void setQueueNumber(String queueNumber) {
        this.queueNumber = queueNumber;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public QueueItem(String id, String queueNumber, Date date) {
        this.id = id;
        this.queueNumber = queueNumber;
        this.date = date;
    }
}
