/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package system.app;

import system.properties.Global_Vars;
import system.ui.App_Main_Frame;

public class ITransportRP147Simulator {

    public static InitApplication initApp = new InitApplication();
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        
//        String[] setTempFile = {"C:\\Workspace\\Simulator\\Codes\\itransport_rpt147_simulator.properties"};
        String[] setTempFile = {"/usr/local/itransport/OIM/data/itransport_rpt147_simulator.properties"};
        
        Global_Vars.GETARGS = setTempFile;
        
        App_Main_Frame.init_config();
    }
}
