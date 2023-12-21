/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package testobjectserializationclient;

import java.io.Serializable;

/**
 *
 * @author ubuntu
 */
public class Message implements Serializable{
 
    private final String _intf;
    private final String _cmd;
    private final String[] _value;
 
    public Message(String intf, String cmd, String[] value) {
        this._intf = intf;
        this._cmd = cmd;
        this._value = value;
    }
 
    public String getIntfMessage(){
        return this._intf;
    }
    
    public String getCmdMessage(){
        return this._cmd;
    }
    
    public String[] getValueMessage(){
        return this._value;
    }
}
