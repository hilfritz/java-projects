package com.rtz.server.queue;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.util.List;

public class QueueTransfer {
    QueueTransferType transferType;
    List<QueueItem> queueItemList;

    public QueueTransfer(QueueTransferType transferType, List<QueueItem> queueItemList) {
        this.transferType = transferType;
        this.queueItemList = queueItemList;
    }

    // Convert to JSON string
    public String toJsonString() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    // Convert to JsonObject
    public JsonObject toJsonObject() {
        Gson gson = new Gson();
        String jsonString = gson.toJson(this);
        return gson.fromJson(jsonString, JsonObject.class);
    }

    public QueueTransferType getTransferType() {
        return transferType;
    }

    public void setTransferType(QueueTransferType transferType) {
        this.transferType = transferType;
    }

    public List<QueueItem> getQueueItemList() {
        return queueItemList;
    }

    public void setQueueItemList(List<QueueItem> queueItemList) {
        this.queueItemList = queueItemList;
    }
}
