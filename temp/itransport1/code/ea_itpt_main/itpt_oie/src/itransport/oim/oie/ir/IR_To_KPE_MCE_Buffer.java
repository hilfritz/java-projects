package itransport.oim.oie.ir;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientKPE;
import itransport.oim.oie.db.ope.DB_IRTO_KPE_MCE;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a new IR created, we need to check if this IR shoud be sent
 * to KPE. This buffer runs in a seperate thread to call CorbaClientKPE.
 * 
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Wang Dongyun
 * @version 1.0, 04 March 2005 modified by Chen Gang, Sep. 07, 2005. add DB
 *          persistancy
 */

public class IR_To_KPE_MCE_Buffer implements Runnable {
	private static Logger log = Logger.getLogger(IR_To_KPE_MCE_Buffer.class);
	private Map<Integer, IR_Item> _ir_map = new HashMap<Integer, IR_Item>();// to
																			// hold
																			// IR
																			// Item
	private Set<Integer> _ir_id_buffer = new HashSet<Integer>(); // to remember
																	// all IR ID
																	// which is
																	// sent to
																	// KPE

	public synchronized boolean contains(Integer ir_id) {
		return _ir_id_buffer.contains(ir_id);
	}

	public synchronized void add(IR_Item item) {
		boolean needSave = false;

		_ir_map.put(item.getIR_IDAsInteger(), item);
		needSave = _ir_id_buffer.add(item.getIR_IDAsInteger());

		if (needSave) {
			DB_IRTO_KPE_MCE.save(item.getIR_ID());
		}

		notify(); // ver 6.26

	}

	public synchronized void finish(IR_Item item) {
		boolean needDelete = false;
		needDelete = _ir_id_buffer.remove(item.getIR_IDAsInteger());

		if (needDelete) {
			DB_IRTO_KPE_MCE.delete(item.getIR_ID());
		}

	}

	@Override
	public void run() {
		while (true) {
			if (SystemStatusHandling.isKPEStatusGood()) {
				try {
					checkAndSend();
				} catch (InterruptedException ex) {
				}
			} else {
				log.debug("IR_ToKPE_Buffer.run(), KPE Status Not Good, Wait And Retry");
				try {
					Thread.sleep(10 * 1000);
				} catch (InterruptedException ex) {
				}
			}
		} // while
	} // run

	// ver 6.26 - add synchronized
	private synchronized void checkAndSend() throws InterruptedException {
		// ver 6.26 - to let thread go to sleep when buffer empty
		while (_ir_map.isEmpty())
			wait();
		// //////////////////////////////////////////

		IR_Item[] items = _ir_map.values().toArray(new IR_Item[0]);

		for (int i = 0; i < items.length; i++) {

			// ///////// version 6.31
			if (GlobalVars.RETURN_SUCCESS == CorbaClientKPE.OK_IR(items[i].getIR())) {

				synchronized (this) {
					_ir_map.remove(items[i].getIR_IDAsInteger());
				}

			}

		}

		// ver 6.26 - to wake up thread
		notify();
		// //////////////////////////////

	}

	public void init(IR_Buffer ir_buffer) {
		// restore ir id buffer which remembers to KPE ir id
		Integer[] ids = DB_IRTO_KPE_MCE.getAll();

		// then restore all ir item in ir map
		synchronized (this) {
			for (int i = 0; i < ids.length; i++) {
				_ir_id_buffer.add(ids[i]);

				// look up the ir item from current ir buffer
				IR_Item item = ir_buffer.get(ids[i].intValue());
				if (item == null) {
					// not in current buffer, try in historial db
					item = InitIR.getHisIR_ItemFromDB(ids[i].intValue());

					if (item != null) {
						item.setVeriStateOver();
						DB_IRTO_KPE_MCE.delete(item.getIR_ID());
					}

				}

				if (item != null) {
					_ir_map.put(item.getIR_IDAsInteger(), item);
				} else {
					log.error("IR_ToKPE_Buffer.init(), No IR Found For IR ID=" + ids[i]);
				}
			}
		} // synchronized

		Thread d = new Thread(this, "IR_ToKPE_Buffer");
		d.start();
	}

	public IR_To_KPE_MCE_Buffer() {
	}
}
