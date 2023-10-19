package com.rtz.server.queue;

public enum QueueTransferType {
    ADD_TO_DRAFT("ADD_TO_DRAFT"),
    ADD_TO_WAITING("ADD_TO_WAITING"),
    ADD_TO_INPROGRESS("ADD_TO_INPROGRESS"),
    ADD_TO_DONE("ADD_TO_DONE"),
    REMOVE_FROM_DRAFT("REMOVE_FROM_DRAFT"),
    REMOVE_FROM_WAITING("REMOVE_FROM_WAITING"),
    REMOVE_FROM_INPROGRESS("REMOVE_FROM_INPROGRESS"),
    REMOVE_FROM_DONE("REMOVE_FROM_DONE")
    ;

    String name;
    QueueTransferType(String name){
        this.name = name;
    }

}
