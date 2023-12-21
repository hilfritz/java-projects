/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.events;

import system.ui.*;

/**
 *
 * @author tharvylo
 */
public class LogConsole {
    
    public void insertToConsole(String arg0){
        App_Main_Frame.simulatorUI.appendToTextArea(arg0);
    }
}
