package itransport.oim.intf.emas;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.EMAS_VMS_Msg;
import itransport.oim.intf.emas.xml.EmasXmlHandling;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: About 13k RT Attribute and PMCS msgs will come when the
 * connection between OI and EMAS Interface established. It will take a long
 * time for OI to handle. so here we put these msgs to a buffer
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
 * 
 *          History:
 * 
 *          Ref# Date Modified By Description 0001 20/12/2013 HLT Change equip
 *          type from upper case to lower case
 */

public class RTAttributeBuffer {
	private static Logger log = Logger.getLogger(RTAttributeBuffer.class);

	private static LinkedList<String> msgRT = new LinkedList<String>();
	private static int batchSizeRT = Configs.getRT_ATTRIBUTE_BATCH_SIZE();

	private static boolean _init_end = false;
	private static GuardedQueue _buffer = new GuardedQueue(Configs.getRT_ATTRIBUTE_BUFFER_SIZE());

	public static void reset() {
		_buffer.clear();
		_init_end = false;
		GlobalVars.resetNumRT();
	}

	public static void put(String msg) {
		_buffer.put(msg);
		GlobalVars.incNumRT();
	}

	public static void start() {
		Thread d = new Thread("RTAttibuteBuffer") {
			@Override
			public void run() {
				log.info("RTAttributeBuffer starts");
				while (!GlobalVars.exit) {
					String msg = (String) _buffer.get(); // block untill msg got
					GlobalVars.decNumRT();

					if (msg == null) {
						log.info("RTAttibuteBuffer, msg=null");
						continue;// a null msg gives a chance to exit block and check GlobalVars.exit
					}
					try {
						int type = MsgParser.getType(msg);
						if (type == MsgParser.RT_Attribute_Value) {
							log.info("RTAttibuteBuffer, RT attr, msg=" + msg);
							if (!_init_end) {
								RT_Attribute_Batch(msg);
							} else {
								RT_Attribute_One(msg);
							}
						} else if (type == MsgParser.End_of_RT_attribute_Value_Initialization) {
							log.info("RTAttibuteBuffer, End of RT attr init, msg=" + msg);
							_init_end = true;
							RT_Attribute_End();
						} else {
							log.warn("RTAttibuteBuffer, Unknown msg, msg=" + msg);
						}
					} catch (org.omg.CORBA.DATA_CONVERSION e) {
						log.error(e);
					} catch (Exception e) {
						log.error("RTAttributeBuffer, Exception Caught, msg=" + msg, e);
						// SocketWrapper.setReady(false);
					}
				} // while(true)
				log.info("RTAttributeBuffer ends");
			} // run()
		};
		d.start();
	}

	// when end of attribute msg got
	private static void RT_Attribute_End() throws Exception {
		if (msgRT.size() > 0) {
			try {
				sendRTAttribute(msgRT);
			} catch (org.omg.CORBA.DATA_CONVERSION e) {
				log.error("Data conversion error, try to remove invalid msg", e);

				// to pass msg one by one, so any invlaid msg will be discarded
				while (msgRT.size() > 0) {
					String msg = msgRT.removeFirst();
					RT_Attribute_One(msg);
				}
			} // try
		} // if

		// tell OI that rt attribute end
		try {
			CorbaClientOI.EO_RT_Attribute_End();
		} catch (Exception e) {
			throw e;
		} // try
	}

	// handle rt attribute after initialising, send to OIE one by one
	private static void RT_Attribute_One(String msg) throws Exception {
		try {
			sendRTAttribute(msg);
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			log.error(e);
			reportInvalidRTAttrMsg(msg);
		}
	}

	// handle rt attribute when initialising, send them in batch
	private static void RT_Attribute_Batch(String s) throws Exception {
		msgRT.add(s);
		if (msgRT.size() >= batchSizeRT) {
			try {
				sendRTAttribute(msgRT);
			} catch (org.omg.CORBA.DATA_CONVERSION e) {
				log.error("Data conversion error, try to remove invalid msg", e);

				while (msgRT.size() > 0) {
					String msg = msgRT.removeFirst();
					RT_Attribute_One(msg);
				}

			} // try
		}
	}

	private static void sendRTAttribute(String msg) throws org.omg.CORBA.DATA_CONVERSION, Exception {
		String[] cmd = null;
		String equipID = null;
		String ctype = null;
		String cvalue = null;
		long datetime;

		try {
			cmd = MsgParser.parseMsg(msg);
			int strlen = cmd[4].length();
			equipID = cmd[4].substring(0, strlen - 4);
			ctype = cmd[4].substring(strlen - 3);
			cvalue = cmd[5];
			datetime = System.currentTimeMillis();

			if (isXmlRTAttribute(equipID, ctype)) {
				EMAS_VMS_Msg data = EmasXmlHandling.extractFromXmlDocument(cvalue);
				CorbaClientOI.EO_Vms_Update(new long[] { datetime }, new String[] { equipID }, new String[] { ctype },
						new EMAS_VMS_Msg[] { data });
			} else {
				CorbaClientOI.EO_RT_Attribute(new String[] { equipID }, new String[] { ctype }, new String[] { cvalue },
						new long[] { datetime });
			}
		} catch (org.omg.CORBA.DATA_CONVERSION e) {
			throw e;
		} catch (Exception e) {
			throw e;
		}
	}

	private static void sendRTAttribute(List<String> data) throws org.omg.CORBA.DATA_CONVERSION, Exception {
		ArrayList<String> equipIDs = new ArrayList<String>();
		ArrayList<String> ctypes = new ArrayList<String>();
		ArrayList<String> cvalues = new ArrayList<String>();
		ArrayList<Long> datetimes = new ArrayList<Long>();

		ArrayList<String> fgEquipIDs = new ArrayList<String>();
		ArrayList<String> fgCtypes = new ArrayList<String>();
		ArrayList<EMAS_VMS_Msg> vmsMessages = new ArrayList<EMAS_VMS_Msg>();
		ArrayList<Long> fgDatetimes = new ArrayList<Long>();

		try {
			for (int i = 0; i < data.size(); i++) {
				String msg = data.remove(0);

				String[] cmd = null;
				try {
					cmd = MsgParser.parseMsg(msg);
					int strlen = cmd[4].length();
					String equipID = cmd[4].substring(0, strlen - 4);
					String ctype = cmd[4].substring(strlen - 3);
					String cvalue = cmd[5];
					long datetime = System.currentTimeMillis();

					if (isXmlRTAttribute(equipID, ctype)) {
						EMAS_VMS_Msg fgMsg = EmasXmlHandling.extractFromXmlDocument(cvalue);
						fgEquipIDs.add(equipID);
						fgCtypes.add(ctype);
						vmsMessages.add(fgMsg);
						fgDatetimes.add(datetime);
					} else {
						equipIDs.add(equipID);
						ctypes.add(ctype);
						cvalues.add(cvalue);
						datetimes.add(datetime);
					}
				} catch (Exception e) {
					log.error("ERROR: The following message has issue: " + msg, e);
					throw e;
				}
			}
		} catch (Exception e) {
			throw e;
		} finally {
			try {
				if (equipIDs.size() > 0) {
					CorbaClientOI.EO_RT_Attribute(equipIDs.toArray(new String[0]), ctypes.toArray(new String[0]),
							cvalues.toArray(new String[0]), convertToLongArray(datetimes));
				}
				if (fgEquipIDs.size() > 0) {
					CorbaClientOI.EO_Vms_Update(convertToLongArray(fgDatetimes), fgEquipIDs.toArray(new String[0]),
							fgCtypes.toArray(new String[0]), vmsMessages.toArray(new EMAS_VMS_Msg[0]));
				}
			} catch (org.omg.CORBA.DATA_CONVERSION e) {
				throw e;
			} catch (Exception e) {
				throw e;
			}
		}
	}

	private static void reportInvalidRTAttrMsg(String msg) {
		log.error("Invalid RT attr found and discarded: " + msg);
	}

	/**
	 * 0001: Change the equipID from Upper Case to Lower Case.
	 */
	private static boolean isXmlRTAttribute(String equipID, String attributeType) {
		if ((equipID.contains("ttp_") || equipID.contains("tep_") || equipID.contains("tip_")
				|| equipID.contains("tsp_") || equipID.contains("tic_")) && attributeType.equalsIgnoreCase("sst")) {

			return true;
		} else {
			return false;
		}
	}

	private static long[] convertToLongArray(ArrayList<Long> values) {
		long[] result = new long[values.size()];
		for (int i = 0; i < result.length; i++) {
			result[i] = values.get(i);
		}
		return result;
	}
}
