
package system.events;

import javax.swing.SwingWorker;
import system.properties.Global_Vars;
import system.ui.*;


public class LogConsole extends SwingWorker<Void,Void>{
    
    
    @Override
    protected Void doInBackground() throws Exception {
        try
        {			
          while (true)
          {
            if (Global_Vars.PIPE_INPUT.available()!=0)
            {
              String input = Console.readLine(Global_Vars.PIPE_INPUT);
              
              if (input.contains("EA SRV") || input.contains("EA CLNT")){
                  App_Main_Frame.simulatorUI.appendToTextArea(input,1);
              }else if (input.contains("ST SRV") || input.contains("ST CLNT")){
                  App_Main_Frame.simulatorUI.appendToTextArea(input,2);
              }else if (input.contains("KPE") || input.contains("MCE CLNT")){
                  App_Main_Frame.simulatorUI.appendToTextArea(input,3);
              }else if (input.contains("TCS")){
                  App_Main_Frame.simulatorUI.appendToTextArea(input,4);
              }

            }
            if (Global_Vars.QUIT) {
                  return null;
              }
          }

        } 
        catch (Exception e)
        {
          App_Main_Frame.simulatorUI.appendToTextArea("\nConsole reports an Internal error."+e,5);
        }
        return null;
    }
    

}
