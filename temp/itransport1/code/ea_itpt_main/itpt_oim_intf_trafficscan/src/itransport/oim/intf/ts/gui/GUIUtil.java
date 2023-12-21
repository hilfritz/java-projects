package itransport.oim.intf.ts.gui;

import itransport.library.util.StringUtil;
import itransport.oim.intf.ts.sql.operation.entity.FilterStatus;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.PropertiesTSIntf;
import itransport.utils.NamingService;

import org.apache.log4j.Logger;
import org.omg.CORBA.ORB;

import IT2TS.T_Avalanche;
import IT2TS.sendTSObject;
import IT2TS.sendTSObjectHelper;
import TS2IT.T_FilterStatus;
import TS2IT.sendITObject;
import TS2IT.sendITObjectHelper;

/**
 * <p>
 * Title: GUIUtil
 * </p>
 * <p>
 * Description: Itransport and TrafficScan 3 Interface
 * </p>
 * <p>
 * GUIUtil: Class for holding constants and utility objects for TS Intf user interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2005
 * </p>
 * <p>
 * Company: CET Singapore Technologies
 * </p>
 * 
 * @author Tao Xuesong
 * @version 1.1
 * 
 *          Version Date Author Remarks -------------------------------------- 1.1 20050920 TMY Added description to
 *          class 1.1 20050920 TMY Added method getImageFilenameWarn() for retrieving image filename for warning dialog
 *          box
 */

public class GUIUtil {
	private final static String DOMAIN = "ITRANSPORT GUI";
	private final static GUIBAO _bao = new GUIBAO();
	private final static java.lang.Object _lock = new java.lang.Object();
	private final static Logger _logger = Logger.getLogger(DOMAIN);

	public final static short CORBA_ERR_CODE = 0;
	public final static short SQL_ERR_CODE = 1;
	public final static short COMMON_ERR_CODE = 2;
	public final static short SUCCESS_CODE = 3;
	public final static short FAIL_CODE = 4;
	public final static short INVALID_VALUE_CODE = 5;

	// [20050920] TMY: use attribute codes (including simulated) defined in Constant class instead of local definition
	// public final static short ATTRIBUTE_CODE_NONFILTER = 0;
	// public final static short ATTRIBUTE_CODE_FILTER = 1;
	// public final static short SIMULATE_NONFILTER = 1000;
	// public final static short SIMULATE_FILTER = 1001;
	public final static short ATTRIBUTE_CODE_NONFILTER = Constant.NONFILTERD_ALARM;
	public final static short ATTRIBUTE_CODE_FILTER = Constant.FILTERED_ALARM;
	public final static short SIMULATE_NONFILTER = Constant.SIMULATE_NONFILTER;
	public final static short SIMULATE_FILTER = Constant.SIMULATE_FILTER;

	// private static Logger logger = null;
	private static ORB _orb = null;
	private static NamingService _remote = null;

	/**
	 * get logger object
	 * 
	 * @return Logger
	 * */
	public static Logger getLogger() {
		return _logger;
	}

	/**
	 * get GUIBAO Object
	 * 
	 * @return GUIBAO
	 * */
	public static GUIBAO getGUIBAO() {
		return _bao;
	}

	/**
	 * convert filter passed in to T_FilterStatus
	 * 
	 * @param filter
	 *            FilterStatus
	 * @return T_FilterStatus
	 * */
	public static T_FilterStatus convertToITTS(FilterStatus filter) {
		String paramID = filter.getParamID();
		String[] ids = StringUtil.split(paramID, "_", true);
		String classID = ids[1];
		String instanceID = ids[2];
		String attibuteCode = ids[3];
		return (new T_FilterStatus(filter.getDateTime(), classID, instanceID, attibuteCode,
				(short) filter.getParamValue()));
	}

	/**
	 * convert filter passed in to T_Avalanche
	 * 
	 * @param filter
	 *            FilterStatus
	 * @return T_Avalanche
	 * */
	public static T_Avalanche convertToTSIT(FilterStatus filter) {
		T_FilterStatus status = convertToITTS(filter);
		return (new T_Avalanche(status.sendingDate, status.classID, status.instanceID, status.attributeCode,
				status.filterValue));
	}

	/**
	 * convert status passed in to T_Avalanche
	 * 
	 * @param status
	 *            T_FilterStatus
	 * @return T_Avalanche
	 * */
	public static T_Avalanche convertToTSIT(T_FilterStatus status) {
		return (new T_Avalanche(status.sendingDate, status.classID, status.instanceID, status.attributeCode,
				status.filterValue));
	}

	/**
	 * get sendTSObject
	 * 
	 * @return sendTSObject
	 * @exception Exception
	 * */
	public static sendTSObject getCorbaClientTS() throws Exception {
		NamingService service = BeanFactory.getNamingServiceTS();
		String naming = PropertiesTSIntf.getNameContextITTS();
		return sendTSObjectHelper.narrow(service.lookup(naming));
	}

	/**
	 * get sendITObject
	 * 
	 * @return sendITObject
	 * @exception Exception
	 * */
	public static sendITObject getCorbaClientTSIntf() throws Exception {
		NamingService service = BeanFactory.getNamingServiceTS();
		String naming = PropertiesTSIntf.getNameContextTSIT();
		return sendITObjectHelper.narrow(service.lookup(naming));
	}

	public static String getFilenameImageWarn() {
		return PropertiesTSIntf.getGUIImageFileWarn();
	}
}