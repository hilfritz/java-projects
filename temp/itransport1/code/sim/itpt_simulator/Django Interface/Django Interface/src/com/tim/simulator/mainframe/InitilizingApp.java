/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.mainframe;

import com.simulator.global.Console;
import com.tim.simulator.frame.TiHubPanel;

/**
 *
 * @author harvy
 */
public class InitilizingApp {
    public static void main(String[] args) throws Exception {
        Console.init_console();
        TiHubPanel.panelUi.init_config();
    }
}
