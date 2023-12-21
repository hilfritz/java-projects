package itransport.oim.oie.intf.rims;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.structroadworkreal;
import itransport.oim.oie.db.his.DB_His_RoadWorkRealTime;
import itransport.oim.oie.db.ope.DB_RoadWorkRealTime;
import itransport.oim.oie.util.GlobalVars;

/**
 * This class consist of the handling logic for Real Time Road Works Information
 * from RIMBS
 * 
 * @author tphang
 * @since 10/06/2015
 */
public class RoadWorksRealTimeHandling {
	private static Logger log = Logger.getLogger(RoadWorksRealTimeHandling.class);

	/**
	 * Get all of the current ongoing Road Works information from the operation DB.
	 * In RoadWorksRealTime class.
	 * 
	 * @return
	 */
	public static List<RoadWorksRealTime> getCurrentOnGoingRoadWorks() {
		List<RoadWorksRealTime> result = new LinkedList<RoadWorksRealTime>();
		try {
			result = DB_RoadWorkRealTime.getAllRecordedRoadWorks();
			result = DB_RoadWorkRealTime.retrieveDescriptiveDirection(result);
			result = DB_RoadWorkRealTime.translateLaneClosureToReadableFormat(result);
		} catch (Exception e) {
			log.error("Error when Retrieving Road Works Real Time Information", e);
		}
		return result;
	}

	/**
	 * Get all of the current ongoing Road Works information from the operation DB.
	 * In structroadworkreal class (CORBA Communicating Object).
	 * 
	 * @return
	 */
	public static structroadworkreal[] getCurrentOnGoingRoadWorksCorbaObjects() {
		List<RoadWorksRealTime> allRoadWorks = getCurrentOnGoingRoadWorks();
		structroadworkreal[] results = new structroadworkreal[allRoadWorks.size()];
		Iterator<RoadWorksRealTime> iter = allRoadWorks.iterator();
		int currIndex = 0;
		while (iter.hasNext()) {
			RoadWorksRealTime currRecord = iter.next();
			results[currIndex++] = currRecord.getRaw();
		}
		return results;
	}

	/**
	 * This function will update the OPE DB and HIST DB based on the received Road
	 * Works Information.
	 * 
	 * @param receivedRoadWorksRealTime
	 * @return
	 */
	public static int processReceivedRealTimeRoadWorks(structroadworkreal[] receivedRoadWorksRealTime) {
		int operationStatus = GlobalVars.RETURN_SUCCESS;

		// Differentiate between in-progress and over road works
		List<RoadWorksRealTime> inProgressRoadWorks = new LinkedList<RoadWorksRealTime>();
		List<RoadWorksRealTime> OverRoadWorks = new LinkedList<RoadWorksRealTime>();
		classifyingReceivedRealTimeRoadWorks(receivedRoadWorksRealTime, inProgressRoadWorks, OverRoadWorks);

		operationStatus = processInProgressRoadWorksRealTime(operationStatus, inProgressRoadWorks);

		operationStatus = processOverRoadWorksRealTime(operationStatus, OverRoadWorks);

		return operationStatus;
	}

	/**
	 * Update all the Over Road Works into Historical DB.
	 * 
	 * @param operationStatus
	 * @param OverRoadWorks
	 * @return Operation Status, input operationStatus or GlobalVars.RETURN_FAILED.
	 */
	private static int processOverRoadWorksRealTime(int operationStatus, List<RoadWorksRealTime> OverRoadWorks) {
		// Handling Over Road Works
		// 1.) If it is existing in Historical DB, do not insert.
		// 2.) else, should insert.
		Iterator<RoadWorksRealTime> iter = OverRoadWorks.iterator();
		while (iter.hasNext()) {
			RoadWorksRealTime currRoadWorksRecord = iter.next();
			try {
				boolean exist = DB_His_RoadWorkRealTime.isExist(currRoadWorksRecord);
				if (!exist) {
					DB_His_RoadWorkRealTime.insertRoadWorksRealTime(currRoadWorksRecord);
				}
			} catch (Exception e) {
				log.error("Error when Over Road Works Real Time Information: Fail to update Historical DB.", e);
				operationStatus = GlobalVars.RETURN_FAILED;
			}
		}
		return operationStatus;
	}

	/**
	 * Update all the On Going Road Works into OPE DB.
	 * 
	 * @param operationStatus
	 * @param OverRoadWorks
	 * @return Operation Status, input operationStatus or GlobalVars.RETURN_FAILED.
	 */
	private static int processInProgressRoadWorksRealTime(int operationStatus,
			List<RoadWorksRealTime> inProgressRoadWorks) {
		try {
			// Remove all Operational DB Road Works Real Time Records
			DB_RoadWorkRealTime.truncateRoadWorksRealTimeRecords();
			// Re-insert all received in-progress Road Works into DB
			DB_RoadWorkRealTime.insertAllRoadWorksRealTime(inProgressRoadWorks);
		} catch (Exception e) {
			log.error(
					"Error when processing Received Road Works Real Time Information: UNABLE TO CLEAR AND INSERT THE EXISTING OPE DB RECORDS.",
					e);
			operationStatus = GlobalVars.RETURN_FAILED;
		}
		return operationStatus;
	}

	/**
	 * To differentiate <b>receivedRoadWorksRealTime</b> and put them into
	 * <b>InProgressRoadWorks</b> or <b>OverRoadWorks</b> based on corresponding
	 * Status (In Progress(Notified)/Over)
	 * 
	 * @param receivedRoadWorksRealTime
	 * @param inProgressRoadWorks
	 * @param OverRoadWorks
	 */
	private static void classifyingReceivedRealTimeRoadWorks(structroadworkreal[] receivedRoadWorksRealTime,
			List<RoadWorksRealTime> inProgressRoadWorks, List<RoadWorksRealTime> OverRoadWorks) {
		for (int i = 0; i < receivedRoadWorksRealTime.length; i++) {
			RoadWorksRealTime currRoadWorks = new RoadWorksRealTime(receivedRoadWorksRealTime[i]);
			switch (currRoadWorks.getOperationStatus()) {
			case NOTIFIED:
				inProgressRoadWorks.add(currRoadWorks);
				break;
			case OVER:
				OverRoadWorks.add(currRoadWorks);
				break;
			default:
				log.warn("WARNING: Real Time Road Works with invalid operational status detected: "
						+ currRoadWorks.toString());
			}
		}
	}
}
