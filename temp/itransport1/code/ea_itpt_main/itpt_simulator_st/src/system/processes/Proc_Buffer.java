package system.processes;

import javax.swing.SwingWorker;

import org.omg.CORBA.portable.IDLEntity;

import system.globals.Globals;
import system.events.Sequencer;

public class Proc_Buffer  extends SwingWorker<Void,Void>{

	protected Void doInBackground() throws Exception {
		
		if (Globals.SHOW_DATA_STRUCT){
			
			IDLEntity getEntity = Globals.IDL_ENTITY; 
			Sequencer.seq_system_display_data_structure(getEntity);
			
		}
		
		return null;
	}

}
