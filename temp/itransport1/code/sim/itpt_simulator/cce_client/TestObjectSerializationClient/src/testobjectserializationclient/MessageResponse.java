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
public class MessageResponse implements Serializable{
 
    private String _intf;
    private String _cmd;
    private String _status;
 
    public MessageResponse(String intf, String cmd, String status) {
        this._intf = intf;
        this._cmd = cmd;
        this._status = status;
    }
 
    public String getMessage(){
        return "";
    }
}
