package itransport.oim.oie.ir;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.db.ope.DB_KPE_MCE_Finish_IR;
import itransport.oim.oie.intf.kpe.KPE_MCE_Finished_Info;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;

public class IR_KPE_MCE_Finished_Buffer {
	private static Logger log = Logger.getLogger(IR_KPE_MCE_Finished_Buffer.class);
	private final Map<Integer, KPE_MCE_Finished_Info> _map = new HashMap<Integer, KPE_MCE_Finished_Info>();

	public synchronized void add(int kpe_els_id, int ir_id) {
		KPE_MCE_Finished_Info info = new KPE_MCE_Finished_Info();
		info.els_id = kpe_els_id;
		info.ir_id = ir_id;
		info.finished_time = System.currentTimeMillis();
		_map.put(new Integer(kpe_els_id), info);

		// then save to db
		DB_KPE_MCE_Finish_IR.save(info);
	}

	public synchronized KPE_MCE_Finished_Info get(int kpe_els_id) {
		return _map.get(new Integer(kpe_els_id));
	}

	public synchronized void removeTimeoutItem() {
		long currTime = System.currentTimeMillis();
		Iterator<KPE_MCE_Finished_Info> it = _map.values().iterator();
		while (it.hasNext()) {
			KPE_MCE_Finished_Info info = it.next();
			if (currTime > info.finished_time + 1000L * Configs.getKPE_IR_Finished_ReserveTime()) {
				log.debug("IR_KPE_MCE_Finished_Buffer, To Remove Timeout KPE/MCE IR Finished Info, ELS ID="
						+ info.els_id + ", IR ID=" + info.ir_id);
				it.remove();
				// then remove from db
				DB_KPE_MCE_Finish_IR.remove(info);
			}
		}
	}

	public IR_KPE_MCE_Finished_Buffer() {
		if (GlobalVars.isPlatformMode()) {
			KPE_MCE_Finished_Info[] infos = DB_KPE_MCE_Finish_IR.getAll();
			for (int i = 0; i < infos.length; i++)
				_map.put(new Integer(infos[i].els_id), infos[i]);
		}
	}
}
