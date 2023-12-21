package itransport.tem.ruleengine.emas;

import java.util.Hashtable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.constants.EventType;
import itransport.tem.ruleengine.db.DangerType;
import itransport.tem.ruleengine.db.DangerTypeSelection;
import itransport.tem.ruleengine.db.DbSource;
import itransport.tem.ruleengine.db.IRType;
import itransport.tem.ruleengine.db.IRTypeSelection;
import itransport.tem.ruleengine.db.ObstacleType;
import itransport.tem.ruleengine.db.ObstacleTypeSelection;
import itransport.tem.ruleengine.db.RoadworkType;
import itransport.tem.ruleengine.db.RoadworkTypeSelection;
import itransport.tem.utils.TEMPpty;

public class VMSMsgProcessor {
	private static final Log LOG = LogFactory.getLog(VMSMsgProcessor.class);

	private IlrDbDataSource dbSource;
	private Hashtable irTypeTable = new Hashtable();
	private Hashtable roadworkSubtypeTable = new Hashtable();
	private Hashtable obstacleSubtypeTable = new Hashtable();
	private Hashtable dangerSubtypeTable = new Hashtable();

	public VMSMsgProcessor() {
		initialize();
	}

	public final void initialize() {
		this.dbSource = new DbSource().getDbSource();
		try {

			final IRTypeSelection is = new IRTypeSelection();

			this.irTypeTable = IRType.loadObjectTable(this.dbSource, is, true);

			this.roadworkSubtypeTable = RoadworkType.loadObjectTable(this.dbSource, new RoadworkTypeSelection(), true);

			this.obstacleSubtypeTable = ObstacleType.loadObjectTable(this.dbSource, new ObstacleTypeSelection(), true);

			this.dangerSubtypeTable = DangerType.loadObjectTable(this.dbSource, new DangerTypeSelection(), true);

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				this.dbSource.disconnect();

				if (TEMPpty.logLevel <= 2) {
					DbSource.dbClosedCount2 += 1;
				}
				// LOG.trace("DbSource Closed count:" + DbSource.dbClosedCount2);
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}
		// LOG.trace("Exit initialize");
	}

	public final String getEventType(final int k) {
		String result = null;
		try {
			result = this.irTypeTable.get(new Integer(k)).toString().toUpperCase();
		} catch (final Exception e) {
			LOG.error("getEventType(): " + e.getMessage(), e);
		}
		return result;
	}

	public final String getEventTypeDetail(final int k, final int m) {
		String type = "";

		if (k == EventType.ROADWORK) {
			if (m < 0) {
				type = "";
			} else if (this.roadworkSubtypeTable.containsKey(new Integer(m))) {
				type = this.roadworkSubtypeTable.get(new Integer(m)).toString().toUpperCase();
			}
		} else if (k == EventType.OBSTACLE) {
			if (m < 0) {
				type = "";
			} else if (this.obstacleSubtypeTable.containsKey(new Integer(m))) {
				type = this.obstacleSubtypeTable.get(new Integer(m)).toString().toUpperCase();
			}
		}

		if ("".equals(type)) {
			type = getEventType(k);
		}

		return getTypeForVMSDisplay(k, type);
	}

	public final String getTypeForVMSDisplay(final int k, final String rawType) {
		String result = rawType;

		if (k == EventType.ROADWORK) {
			if (rawType.equals("LANE MARKING")) {
				result = "ROAD WORKS";
			} else if (rawType.equals("MAINTENANCE WORK")) {
				result = "WORKS";
			} else if (rawType.equals("OTHERS")) {
				result = "ROAD WORKS";
			} else if (rawType.equals("REPAIR WORKS")) {
				result = "WORKS";
			} else if (rawType.equals("EXCAVATION")) {
				result = "ROAD WORKS";
			} else if (rawType.equals("MILLING & PATCHING")) {
				result = "ROAD WORKS";
			} else if (rawType.equals("CABLE/PIPE LAYING")) {
				result = "ROAD WORKS";
			} else if (rawType.equals("ROAD PROJECTS")) {
				result = "ROAD WORKS";
			} else if (rawType.equals("LOADING/UNLOADING")) {
				result = "ROAD WORKS";
			} else if (rawType.trim().equals("")) {
				result = "ROAD WORKS";
			}

		} else if (k == EventType.OBSTACLE) {
			if (rawType.equals("OTHERS")) {
				result = "OBSTACLE";
			} else if (rawType.trim().equals("OBJECT")) {
				result = "OBSTACLE";
			} else if (rawType.trim().equals("")) {
				result = "OBSTACLE";
			}
		}

		return result;
	}
}