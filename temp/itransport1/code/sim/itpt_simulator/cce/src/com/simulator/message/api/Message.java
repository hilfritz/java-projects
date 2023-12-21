/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011
 *
 * DESCRIPTION: This class contains the message structure for the simulator
 *              client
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
public class Message implements Serializable{
 
    private final String _intf;
    private final String _cmd;
    private final String _value;
     
    public Message(String intf, String cmd, String value) {
        this._intf = intf;
        this._cmd = cmd;
        this._value = value;
    }
 
    public String getMessage(){
        return this._intf + "|" + this._intf + "|" + this._value;
    }
    
    public String getIntf(){
        return this._intf;
    }
        
    public String getCmd(){
        return this._cmd;
    }
    
    public String getValue(){
        return this._value;
    }
}
