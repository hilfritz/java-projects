package itransport.oim.intf.emas;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: EMAS Interface
 * </p>
 * <p>
 * Description: The class read message from EMAS (via socket) and put these msg
 * into buffer. It has its own thread for reading from socket
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.5
 */

public class MsgDispatcher {
	private static Logger log = Logger.getLogger(MsgDispatcher.class);

	private static long _prtTime = System.currentTimeMillis();
	private static int _prtIntervel = Configs.getAlivePrintIntervel();

	private static boolean _bStarted = false;
	private static boolean _bEstablished = false;

	public static boolean establishConn() {
		_bEstablished = false;
		// LinkedList al = new LinkedList();
		log.info("MsgDispatcher.establishConn(), To Connection With EMAS");
		// first get time msg from server
		try {
			String temp = SocketWrapper.readln();
			log.debug("EM=>IT : " + temp);

			if (!MsgParser.isTimeMsg(temp)) {
				log.error("MsgDispatcher.establishConn(), Wrong msg received (time msg expected)");
				return false;
			}

			dispatch(temp, MsgParser.Time); // first we will get a time msg, send to oi

			// first, time msg from server, we reply by sending RT attribute
			// initialisation request msg
			temp = MsgComposer.getRTAttributeInitRequestMsg(Configs.getMyMachineCode(), Configs.getEMASMachineCode());

			SocketWrapper.writeln(temp); // send to emas rt attribute init request msg
			log.debug("IT=>EM : " + temp);

			// letting CorbaClientOI to call Linkup(), wo OI will call EMAS interface2 to
			// get init data
			// this call used to be called after connection established, but we put here to
			// give OI
			// a chance to call emas interface2
			emasLinkUp();

			// EMAS server will response with RT attribute value msg and PMCS measure msg
			while (true) {
				temp = SocketWrapper.readln();
				if (MsgParser.isRTAttributeValueMsg(temp)) {
					dispatch(temp, MsgParser.RT_Attribute_Value);
				} else if (MsgParser.isPMCSMeasureMsg(temp)) {
					dispatch(temp, MsgParser.PMCS_Measure);
				} else if (MsgParser.isEndofRTAttributeValueInitMsg(temp)) {
					log.info("MsgDispatcher.establishConn(), End of RT attr: " + temp);
					GlobalVars.lastMsgArriveTime = System.currentTimeMillis();

					RTAttributeBuffer.put(temp);
					PMCSBuffer.put(temp);

					// set socket ready, so timer can begin ping with emas while send all data with
					// oi
					SocketWrapper.setReady(true);

					_bEstablished = true;
					return true;
				} else { // wrong msg
					log.error(
							"MsgDispatcher.establishConn(), Wrong msg got (only PMCS, RT attr expected), msg=" + temp);
				}
			} // while
		} catch (Exception e) {
			log.error(e);
			return false;
		}
	}

	public static void start() {
		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				log.info("MsgDispatcher Starts");
				while (!GlobalVars.exit) {
					if (MsgDispatcher.isEstablished()) {
						// to read socket, may be blocked
						try {
							String msg = SocketWrapper.readln();
							if (msg != null) {
								// log the msg comes from EMAS to OI Engine
								log.info("MsgDispatcher, msg=" + msg);
								dispatch(msg);
							} else { // when peer socket is closed, we get a null
								log.info("MsgDispatcher, msg=null, close socket");
								SocketWrapper.setReady(false);
								waitaWhile();
							}
						} catch (Exception e) {
							log.error("MsgDispatcher, exception caught, close socket", e);
							SocketWrapper.setReady(false);
							waitaWhile();
						}
					} // if isEstablished
					else // socket not established
						waitaWhile();
				} // while
				log.info("MsgDispatcher Ends");
			}; // run
		}, "MsgDispatcher");
		_bStarted = true;
		d.start();
	}

	/**
	 * Yang xiaobo A
	 *
	 * 01/05/2006 1000 -> 100
	 */
	private static void waitaWhile() {
		try {
			// main thread should check more frequently than other threads
			Thread.sleep(Configs.getC_PERIO_CONNECT() * 1000 / 10);

		} catch (InterruptedException e) {
		}
	}

	public static boolean isStarted() {
		return _bStarted;
	}

	public static boolean isEstablished() {
		return _bEstablished;
	}

	public static void setEstablished(boolean value) {
		_bEstablished = value;
	}

	private static void emasLinkUp() {
		try {
			if (CorbaClientOI.isReady()) {
				CorbaClientOI.linkUp();
			}
		} catch (Exception e) {
			log.error(e);
		}
	}

	private static void dispatch(String s, int type) throws Exception, WrongMsgTypeException {
		// any msg, we set time
		GlobalVars.lastMsgArriveTime = System.currentTimeMillis();
		switch (type) {
		case MsgParser.RT_Attribute_Value:
			log.info("EM=>IT: RT attr " + GlobalVars.getNumRT());
			RTAttributeBuffer.put(s);
			break;
		case MsgParser.End_of_RT_attribute_Value_Initialization:
			log.info("EM=>IT: End of RT attr " + GlobalVars.getNumRT());
			RTAttributeBuffer.put(s);
			PMCSBuffer.put(s);
			break;
		case MsgParser.PMCS_Measure:
			log.info("EM=>IT: PMCS " + GlobalVars.getNumPMCS());
			PMCSBuffer.put(s);
			break;
		case MsgParser.Travel_Time:
			log.info("EM=>IT: Travel time, send to OIE");
			MsgBuffer.put(s);
			break;
		case MsgParser.Traffic_Level:// 17
			log.info("EM=>IT: Traffic level, do nothing");
			// Traffic_Level(s);
			break;
		case MsgParser.Time: // to modify system time--Changed to ignore, May 11, 2005
			log.info("EM=>IT: Time msg, ignored");
			// Time_Msg(s);
			break;

		default:// all other msg
			MsgBuffer.put(s);
		}

		if (GlobalVars.lastMsgArriveTime - _prtTime > _prtIntervel * 1000) {
			log.debug("Recv thread alive ............");
			_prtTime = GlobalVars.lastMsgArriveTime;
		}
	}

	/**
	 * put the msg got from EMAS into 3 buffers for RT attribute, PMCS and all other
	 * msgs respectively
	 * 
	 * @param s String
	 * @throws Exception
	 * @throws WrongMsgTypeException
	 */
	public static void dispatch(String s) throws Exception, WrongMsgTypeException {
		int type = MsgParser.getType(s);
		dispatch(s, type);
	}

//	public static void main(String args[]) {
	// Configs.loadProperties(args[0]);
	//
	// GlobalVars.initORB();
	//
	// try {
	// CorbaClientOI.init();
	// System.out.println("Corba Client Init Successed");
	// }
	// catch (Exception e) {
	// System.out.println("Corba Client Init failed");
	// System.exit(0);
	// return;
	// }
	//
	// //MsgItem was removed from product version, but still in backup version
	// MsgItem[] mi = MsgItem.allItems();
	// for (int i = 0; i < mi.length; i++) {
	// String desc = mi[i]._desc;
	// String value = mi[i]._value;
	// int type = mi[i]._type;
	// //for testing, parse every msg
	// try {
	// MsgHandling.msgToOI(value);
	// }
	// catch (Exception ex2) {
	// System.out.println("Wrong Msg Format:" + type + "," + desc);
	// }
	// } //for
//	}

}
