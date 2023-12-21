/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the processing of the message response  
 *              structure for the simulator client.
 * 
 * DEVELOPER:   Harvy Torres
 * CREATED:     24 August 2014
 *
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization 
 * 
 ***************************************************************************/

package com.simulator.message.api;

import java.io.Serializable;

/**
 *
 * @author ubuntu
 */
public class MessageResponse implements Serializable{
 
    private final String _intf;
    private final String _cmd;
    private final String _status;
 
    public MessageResponse(String intf, String cmd, String status) {
        this._intf = intf;
        this._cmd = cmd;
        this._status = status;
    }
 
    public String getMessage(){
        return "";
    }
}
