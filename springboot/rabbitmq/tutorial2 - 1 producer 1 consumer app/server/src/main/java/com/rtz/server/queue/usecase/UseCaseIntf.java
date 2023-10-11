package com.rtz.server.queue.usecase;

import com.rtz.server.queue.QueueItem;
import com.rtz.server.queue.QueueTransfer;

import java.util.List;

public interface UseCaseIntf {

    public void init(List<QueueItem> list);
    public void run();
}
