package itransport.oim.intf.emas;

import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: The buffer to hold all PMCS
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */
public class PMCSBuffer {
	private static Logger log = Logger.getLogger(PMCSBuffer.class);

	private static LinkedList<String> msgPMCS = new LinkedList<String>();
	private static int batchSizePMCS = Configs.getPMCS_BATCH_SIZE();

	private static boolean _init_end = false;
	private static GuardedQueue _buffer = new GuardedQueue(Configs.getRT_ATTRIBUTE_BUFFER_SIZE());

	public static void reset() {
		_buffer.clear();
		_init_end = false;
		GlobalVars.resetNumPMCS();
	}

	public static void put(String msg) {
		_buffer.put(msg);
		GlobalVars.incNumPMCS();
	}

	public static void start() {
		Thread d = new Thread("PMCSBuffer") {
			@Override
			public void run() {
				log.info("PMCSBuffer starts");
				while (!GlobalVars.exit) {
					String msg = (String) _buffer.get(); // block untill msg got
					GlobalVars.decNumPMCS();

					if (msg == null) {
						log.info("PMCSBuffer, msg=null");
						continue;// a null msg gives a chance to exit block and check GlobalVars.exit
					}
					try {
						int type = MsgParser.getType(msg);
						if (type == MsgParser.PMCS_Measure) {
							log.info("PMCSBuffer, PMCS measure, msg=" + msg);
							if (!_init_end) {
								PMCS_Measure_Batch(msg);
							} else {
								PMCS_Measure_One(msg);
							}
						} else if (type == MsgParser.End_of_RT_attribute_Value_Initialization) {
							log.info("PMCSBuffer, End of RT attr, msg=" + msg);
							_init_end = true;
							PMCS_Measure_End();
						} else {
							log.warn("PMCSBuffer, Unknown msg, msg=" + msg);
						}
					} catch (org.omg.CORBA.DATA_CONVERSION e) {
						log.error(e);
					} catch (Exception e) {
						log.error("PMCSBuffer, Exception caught, close socket", e);
						SocketWrapper.setReady(false);
					}
				} // while(true)
				log.info("PMCSBuffer ends");
			} // run()
		};
		d.start();
	}

	private static void PMCS_Measure_End() throws Exception {
		try {
			sendPMCS(msgPMCS);
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			log.error("Data conversion error, try to remove invalid msg", e);

			// invalid msg found, send msg one by one
			while (msgPMCS.size() > 0) {
				String msg = msgPMCS.removeFirst();
				PMCS_Measure_One(msg);
			}
		} // try
	}

	private static void PMCS_Measure_One(String msg) throws Exception {
		try {
			sendPMCS(msg);
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			log.error(e);
			reportInvalidPMCSMsg(msg);
		}
	}

	private static void PMCS_Measure_Batch(String s) throws Exception {
		msgPMCS.add(s);
		if (msgPMCS.size() >= batchSizePMCS) {
			try {
				sendPMCS(msgPMCS);
			} catch (org.omg.CORBA.DATA_CONVERSION e) {
				log.error("Data conversion error, try to remove invalid msg", e);

				// invalid msg found, send msg one by one
				while (msgPMCS.size() > 0) {
					String msg = msgPMCS.removeFirst();
					PMCS_Measure_One(msg);
				}
			} // try
		}
	}

	private static void sendPMCS(List<String> data) throws org.omg.CORBA.DATA_CONVERSION, Exception {
		int size = data.size();

		String[] equipID = new String[size];
		long[] typeCode = new long[size];
		float[] measure = new float[size];
		long[] datetime = new long[size];

		int i = 0;
		while (data.size() > 0) {
			String msg = data.remove(0);

			try {
				String[] cmd = MsgParser.parseMsg(msg);
				equipID[i] = cmd[6];
				typeCode[i] = MsgParser.parseShort(cmd[7]);
				measure[i] = Float.parseFloat(cmd[8]);
				datetime[i] = MsgParser.parseDate(cmd[4], cmd[5]);
				i++;
			} catch (Exception e) {
				throw e;
			}
		} // while

		try {
			CorbaClientOI.EO_PMCS_Measure(datetime, equipID, typeCode, measure, false);
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			throw e;
		} catch (Exception e) {
			throw e;
		}
	}

	private static void sendPMCS(String msg) throws org.omg.CORBA.DATA_CONVERSION, Exception {
		String[] cmd = null;
		String equipID = null;
		long typeCode;
		float measure;
		long datetime;

		try {
			cmd = MsgParser.parseMsg(msg);
			equipID = cmd[6];
			typeCode = MsgParser.parseShort(cmd[7]);
			measure = Float.parseFloat(cmd[8]);
			datetime = MsgParser.parseDate(cmd[4], cmd[5]);

			int ret = PMCSThreshold.passThreshold(equipID, typeCode, measure);
			if (ret != 0)
				CorbaClientOI.EO_PMCS_Measure(new long[] { datetime }, new String[] { equipID },
						new long[] { typeCode }, new float[] { measure }, ret == 2);
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			throw e;
		} catch (Exception e) {
			throw e;
		}
	}

	private static void reportInvalidPMCSMsg(String msg) {
		log.error("Invalid PMCS found and discarded: " + msg);
	}

}
