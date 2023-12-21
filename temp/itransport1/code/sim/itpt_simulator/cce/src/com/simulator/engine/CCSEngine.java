/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.simulator.engine;

import system.properties.GlobalVariable;

public class CCSEngine {

    public static InitApplication initApp = new InitApplication();

    /**
     * @param args the command line arguments
     * @throws java.lang.Exception
     */
    public static void main(String[] args) throws Exception {

        GlobalVariable.GETARGS = args;

        InitApplication.initApplicationConfig(GlobalVariable.GETARGS);

    }
}
