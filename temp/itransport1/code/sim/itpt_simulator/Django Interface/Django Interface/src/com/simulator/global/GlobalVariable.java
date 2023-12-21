/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.simulator.global;

import java.io.PipedInputStream;
import java.util.HashMap;

/**
 *
 * @author harvy
 */
public class GlobalVariable {
    
    public static boolean quit = false;
    
    public static String messages = "";
    
    public static String allEaEquipments = "";
    
    public static HashMap<String,String> setSendStatus = new HashMap<String,String>();
    
    public final static PipedInputStream PIPE_INPUT = new PipedInputStream();
    
    /* Global System Status */
    public static HashMap<String,String> mapSystemStatus = new HashMap<String,String>();
        
}
