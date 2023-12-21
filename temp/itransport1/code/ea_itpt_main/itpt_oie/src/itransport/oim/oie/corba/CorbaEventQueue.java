package itransport.oim.oie.corba;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Sched;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: OIE uses VisiNotify to broadcast events to all IWs, but
 * VisiNotify is still unstable (sometimes becomes very slow and stops working
 * after 2 weeks usually), so we added a event queue to buffer all events before
 * sending them to VisiNotify, so the intermittent slowing down would have
 * little affect on operation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 * @see CorbaEventChannel
 */

public class CorbaEventQueue extends SchedJob {

	private static Logger log = Logger.getLogger(CorbaEventQueue.class);

	private final List<itransport.OIEventObject> _q = Collections
			.synchronizedList(new LinkedList<itransport.OIEventObject>());

	private CorbaPushSupplier_VN _supplier = null;

	public boolean isReady() {
		return (_supplier != null && _supplier.isReady());
	}

	public void disconn() {
		_supplier.disconnect();
	}

	public void setSupplier(CorbaPushSupplier_VN supplier) {
		if (_supplier != null) {
			synchronized (_supplier) {
				_supplier.disconnect();
			}
		}
		_supplier = supplier;
	}

	public synchronized void put(itransport.OIEventObject msg) {
		_q.add(msg);
		log.debug("CorbaEvent queue length=" + _q.size());
	}

	@Override
	public void exec() {
		while (!_q.isEmpty()) {
			itransport.OIEventObject msg = _q.remove(0);
			org.omg.CORBA.Any any = GlobalVars.getOrb().create_any();
			itransport.OIEventObjectHelper.insert(any, msg);
			if (_supplier != null && _supplier.isReady()) {
				synchronized (_supplier) {
					try {
						log.debug("Pushing Event=" + any);
						_supplier.push(any);
					} catch (Exception e) {
						log.warn("CorbaEventChannel Exception Caught For Event=" + any);
						ErrorHandling.CorbaEventError(e);
					}
				}
			} else {
				try {
					log.warn("CorbaEventChannel Not Ready, Event Discarded = " + any);
				} catch (Exception ex1) {
				}
			}
		}
	}

	public CorbaEventQueue() {
		Sched.getInstance().scheduleAtFixedRate(this, 300, 300);
	}
}
