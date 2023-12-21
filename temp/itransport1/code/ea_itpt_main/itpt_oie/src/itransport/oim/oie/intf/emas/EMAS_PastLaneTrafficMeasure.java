package itransport.oim.oie.intf.emas;

import java.sql.SQLException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.EMASLaneTrafficMeasure;
import itransport.EMASLaneTrafficMeasureSeqHolder;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.db.his.DB_His_Traffic_Measure;
import itransport.oim.oie.db.ope.DB_LinkID_EMASEquip;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.run.Runn;
import itransport.utils.run.Sched.SchedJob;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Update Past Lane by Lane Traffic Meature read from EMAS and save
 * into I-Transport database (fill the data gap). This class implements the
 * logic of reading traffic measure from EMAS interface2.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: STEE
 * </p>
 * 
 * @author Yang xiaobo
 * @version 6.11
 * 
 *          Version 6.13
 */

public class EMAS_PastLaneTrafficMeasure {
	private static Logger log = Logger.getLogger(EMAS_PastLaneTrafficMeasure.class);

	private static EMAS_PastLaneTrafficMeasure instance = null;

	private static final int MEASURE_TYPE_1_MIN = 1;
	private static final int MEASURE_TYPE_5_MIN = 2;

	private EMAS_PastLaneTrafficMeasure() {
	}

	public synchronized static EMAS_PastLaneTrafficMeasure getInstance() {
		if (instance == null) {
			instance = new EMAS_PastLaneTrafficMeasure();
		}
		return instance;
	}

	private static long getLatestTrafficMeasureDate(int measureType) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.HOUR_OF_DAY, -3);
		long startDate = cal.getTime().getTime(); // at most get data of 3 hours

		try {
			long latestTrafficMeasureDate = DB_His_Traffic_Measure.getLastestEmasLaneDate(measureType); // get latest
																										// date of our
																										// data
			if (latestTrafficMeasureDate > startDate) {
				startDate = latestTrafficMeasureDate; // only need to read the
				// missed data
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
		return startDate;
	}

	public int readTrafficMeasureFromEMAS2(int measureType) {
		long longStartDate = getLatestTrafficMeasureDate(measureType);
		java.sql.Timestamp startDate = new java.sql.Timestamp(longStartDate);
		long endDate = System.currentTimeMillis();

		// /////////////////version 6.16 one hour ago ////////
		long m = 60 * 60 * 1000;
		java.sql.Timestamp newEndDate = new java.sql.Timestamp(endDate - m);
		long longEndDate = newEndDate.getTime();
		log.info("readTrafficMeasureFromEMAS2() Start, startDate=" + startDate.toString() + ", endDate="
				+ newEndDate.toString());
		if (longEndDate < longStartDate) {
			log.warn("LaneTrafficMeasure.readTrafficMeasureFromEMAS2() Time range is invalid, cancel action");
			return GlobalVars.RETURN_FAILED;
		}
		// ///////////////////////////////////////////////////

		EMASLaneTrafficMeasureSeqHolder tm = new EMASLaneTrafficMeasureSeqHolder();

		int ret;
		if (measureType == MEASURE_TYPE_1_MIN) {
			ret = CorbaClientEMAS2.OE_Get1MinPastLaneTrafficMeasures(longStartDate, longEndDate, tm);
		} else {
			ret = CorbaClientEMAS2.OE_Get5MinPastLaneTrafficMeasures(longStartDate, longEndDate, tm);
		}

		if (ret == GlobalVars.RETURN_SUCCESS) {
			log.info("readTrafficMeasureFromEMAS2() End, Data Len=" + tm.value.length);
			saveToHisDB(tm.value, measureType);
		} else {
			log.error("readTrafficMeasureFromEMAS2() Failed, ret=" + ret);
		}
		return ret;
	}

	private static void saveToHisDB(final EMASLaneTrafficMeasure[] data, final int measureType) {
		log.debug("saveToHisDBBatch() Start, Data Len=" + data.length);
		Runn.run(new Runnable() {
			@Override
			public void run() {
				log.info("saveToHisDBBatch() Thread Start, data.length=" + data.length);
				List<EMASLaneTrafficMeasure> list = new LinkedList<EMASLaneTrafficMeasure>();
				for (int i = 0; i < data.length; i++) {
					// Bug fix, Dec. 15, 2004. Mapping equipment ID to linkID,
					// same as CorbaServerEMAS.EO_Traffic_Measure() Chen Gang
					data[i].AverageOccupancyRate /= 10;
					data[i].LinkId = DB_LinkID_EMASEquip.getLinkID(data[i].countingStation);
					// End Dec. 15, 2004
					list.add(data[i]);
					if (list.size() > 199) { // batch save for every 200 items
						saveToHisDB_Internal(list, measureType);
						list.clear();
					}
				} // for
				saveToHisDB_Internal(list, measureType); // save the left items
				log.info("saveToHisDBBatch() Thread End");
			}
		});
		log.debug("saveToHisDBBatch() End");
	}

	private static void saveToHisDB_Internal(List<EMASLaneTrafficMeasure> list, int measureType) {
		if (list.size() == 0) {
			return;
		}

		try {
			DB_His_Traffic_Measure.saveBatch(list, measureType);
		} catch (SQLException e) {
			ErrorHandling.DBError("Batch Save Failed, To Save Data One By One", e);
			// if any error, save the data one by one
			saveToHisDBOneByOne(list, measureType);
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
		}
	}

	private static void saveToHisDBOneByOne(List<EMASLaneTrafficMeasure> list, int measureType) {
		log.info("saveToHisDBOneByOne() Start, data.length=" + list.size());
		Iterator<EMASLaneTrafficMeasure> it = list.iterator();
		while (it.hasNext()) {
			EMASLaneTrafficMeasure data = it.next();
			try {
				DB_His_Traffic_Measure.save(data, measureType);
			} catch (SQLException e) {
				ErrorHandling.DBError("Save Failed For Data=" + data.toString(), e);
			}
		} // while
		log.info("saveToHisDBOneByOne() End");
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			log.info("SchedJob Start");
			int i;
			for (i = 0; (!CorbaClientEMAS2.isReady()) && i < 20; i++) { // Try 20 times
				log.warn("CorbaClientEMAS2 is not ready for reading 1-min data. Wait for 1 minute. i=" + i);
				try {
					Thread.sleep(1000 * 60);
				} catch (InterruptedException e) {
					log.error(e);
				}
			}
			if (CorbaClientEMAS2.isReady()) {
				getInstance().readTrafficMeasureFromEMAS2(MEASURE_TYPE_1_MIN);
			} else {
				log.warn("CorbaClientEMAS2 is not ready for reading 1-min data. Skip.");
			}

			for (i = 0; (!CorbaClientEMAS2.isReady()) && i < 20; i++) { // Try 20 times
				log.warn("CorbaClientEMAS2 is not ready for reading 5-min data. Wait for 1 minute. i=" + i);
				try {
					Thread.sleep(1000 * 60);
				} catch (InterruptedException e) {
					log.error(e);
				}
			}
			if (CorbaClientEMAS2.isReady()) {
				getInstance().readTrafficMeasureFromEMAS2(MEASURE_TYPE_5_MIN);
			} else {
				log.warn("CorbaClientEMAS2 is not ready for reading 5-min data. Skip.");
			}
			log.info("SchedJob End");
		}

	}
}
