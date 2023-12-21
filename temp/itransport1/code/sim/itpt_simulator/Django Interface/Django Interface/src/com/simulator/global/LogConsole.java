
package com.simulator.global;

import com.tim.simulator.frame.TiHubPanel;
import javax.swing.SwingWorker;


public class LogConsole extends SwingWorker<Void,Void>{
    
    
    @Override
    protected Void doInBackground() throws Exception {
        try
        {			
          while (true)
          {
            if (GlobalVariable.PIPE_INPUT.available()!=0)
            {
              String input = Console.readLine(GlobalVariable.PIPE_INPUT);
              
              TiHubPanel.panelUi.appendSystemLog(input);

            }
            if (GlobalVariable.quit) {
                  return null;
            }
          }

        } 
        catch (Exception e)
        {
          TiHubPanel.panelUi.appendSystemLog("\nConsole reports an Internal error."+e);
        }
        return null;
    }
    

}
