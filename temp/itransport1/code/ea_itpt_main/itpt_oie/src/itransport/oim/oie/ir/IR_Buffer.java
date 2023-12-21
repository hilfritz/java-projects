package itransport.oim.oie.ir;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.IRKeyStruct;
import itransport.Itpt_IR;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.util.Configs;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: The buffer holds all current IR
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */

public class IR_Buffer {
	private static Logger log = Logger.getLogger(IR_Buffer.class);
	private final Map<Integer, IR_Item> _map = new HashMap<Integer, IR_Item>();
	public synchronized void add(IR_Item item) {
		_map.put(item.getIR_IDAsInteger(), item);
	}
	
	public synchronized void add(IR_Item[] items) {
		log.debug("IR_Buffer.add(IR_Item[]) Start");
		for (int i = 0; i < items.length; i++) {
			log.debug("IR_Buffer.add(IR_Item[], IR Item[" + i + "]=" + items[i].toString());
			_map.put(items[i].getIR_IDAsInteger(), items[i]);
		}
		log.debug("IR_Buffer.add(IR_Item[]) End");
	}

	public synchronized void delete(IR_Item item) {
		_map.remove(item.getIR_IDAsInteger());
	}

	public synchronized void delete(int irId) {
		_map.remove(irId);
	}

	public synchronized IR_Item get(int ir_id) {
		return _map.get(new Integer(ir_id));
	}
	
	/**
	 * set els ids of the ir in buffer, of which ir id==ir_id
	 * 
	 * @param ir_id   int
	 * @param els_id1 int
	 * @param els_id2 int
	 */
	public synchronized void setELSIDs(int ir_id, int els_id1, int els_id2) {
		IR_Item ir_item = _map.get(new Integer(ir_id));
		if (ir_item != null) {
			ir_item.setELSID1(els_id1);
			ir_item.setELSID2(els_id2);
		}
	}

	/**
	 * copy els ids of old ir item (with same ir id) to the passed in ir item
	 * 
	 * @param ir_item IR_Item
	 */
	public synchronized void copyELSIDs(IR_Item target_ir_item) {
		IR_Item in_buffer_item = _map.get(new Integer(target_ir_item.getIR_ID()));
		if (in_buffer_item != null) {
			target_ir_item.setELSID1(in_buffer_item.getELSID1());
			target_ir_item.setELSID2(in_buffer_item.getELSID2());
		}
	}

	public synchronized IR_Item getFromELSID1(int elsID1) {
		Iterator<IR_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			if (item.getELSID1() == elsID1) {
				return item;
			}
		}
		return null;
	}

	public synchronized Itpt_IR[] getJunctionSubIR(int irId) {
		List<Itpt_IR> list = new LinkedList<Itpt_IR>();
		Iterator<IR_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			if (item.getDisplayIRID() == irId)
				list.add(item.getItptIR());
		}
		Collections.sort(list, new Itpt_IRComparator());
		return list.toArray(new Itpt_IR[0]);
	}

	public synchronized Itpt_IR[] getAllIR() {
		// get all current ir from buffer.
		List<Itpt_IR> list = new LinkedList<Itpt_IR>();
		Iterator<IR_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			list.add(item.getItptIR()); // IR_Item need to change to IR and
										// return to IW
		}
		return list.toArray(new Itpt_IR[0]);
	}

	public synchronized IR_Item[] getAllIR_Items() {
		// get all current ir items from buffer.
		List<IR_Item> list = new LinkedList<IR_Item>();
		Iterator<IR_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			list.add(item);
		}
		return list.toArray(new IR_Item[0]);
	}

	public synchronized List<IR_Item> checkAnticipatedIR() {
		int notify_time = Configs.getAnticipated_IR_Notify_Time();
		Iterator<IR_Item> it = _map.values().iterator();
		List<IR_Item> al = new LinkedList<IR_Item>();
		while (it.hasNext()) {
			IR_Item item = it.next();
			if (!item._hasNotifiedIW && item.isAnticipated()) {
				long term = item.getStartTime() - System.currentTimeMillis();
				if (term < 1000 * notify_time) {
					al.add(item);
				}
			}
		}
		return al;
	}

	public void informAnticipatedIRToCCMs(List<IR_Item> al) {
		Iterator<IR_Item> it = al.iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			IRKeyStruct data = item.getIRKeyStruct();
//			if (GlobalVars.isFallbackMode()) {
//				data.IR_ID = data.els_id1; // in fallback mode, iw need els id
//			}
			CorbaEventChannel.informAnticipatedIRToAllCCM(data);
			item._hasNotifiedIW = true;
		}
		// al.clear();
	}

	private static IR_Buffer instance = null;

	private IR_Buffer() {
	}

	public synchronized static IR_Buffer getInstance() {
		if (instance == null) {
			instance = new IR_Buffer();
		}
		return instance;
	}

	/**
	 * getFromELSID1_KPE
	 * 
	 * @param els_id int
	 * @return IR_Item
	 */
	public IR_Item getFromELSID1_KPE_MCE(int els_id) {
		Iterator<IR_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			if (item.getELSID1() == els_id && (item.isKPEIR() || item.isMCEIR())) {
				return item;
			}
		}
		return null;
	}

	/**
	 * getFromELSID1_ST
	 * 
	 * @param els_id int
	 * @return IR_Item
	 */
	public IR_Item getFromELSID1_ST(int els_id) {
		Iterator<IR_Item> it = _map.values().iterator();
		while (it.hasNext()) {
			IR_Item item = it.next();
			if (item.getELSID1() == els_id && item.isSTIR()) {
				return item;
			}
		}
		return null;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			List<IR_Item> al = getInstance().checkAnticipatedIR();
			getInstance().informAnticipatedIRToCCMs(al);
		}
	}

}
