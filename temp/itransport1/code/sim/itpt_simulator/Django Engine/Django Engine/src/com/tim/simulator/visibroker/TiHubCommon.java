package com.tim.simulator.visibroker;

import com.tim.simulator.utils.TiHubObjectQueue;
import com.tim.simulator.utils.TiHubSocketQueue;
import com.tim.simulator.db.DataConfig;

import java.util.Hashtable;
import java.util.Vector;

public class TiHubCommon {

	private static String propertyFile = null;
	private static int dataFusionPeriod = 0;
	private static int DBDataLifeSpan = 0;
	private static int dataLifeSpan = 0;
	private static boolean sendWebFlag = true;
	// protected static boolean _sendTelecomFlag = true;
	private static boolean sendInferenceFlag = true;
	private static boolean sendSimulationFlag = true;
	private static boolean sendDisseminationFlag = true;
	private static boolean sendDissIR = true;

	// added by Wang Dongyun on 20090527 for MJR#134, disseminate incident in real-time
	private static TiHubObjectQueue _DISSDispatchIncidentList = null;

	private static TiHubObjectQueue _IPList = new TiHubObjectQueue();

	private static TiHubObjectQueue _ActivatedIPList = new TiHubObjectQueue();
	private static TiHubObjectQueue _ERPDataList = new TiHubObjectQueue();
	private static TiHubObjectQueue _GLIDEDetectorDataList = new TiHubObjectQueue();
	private static TiHubObjectQueue _TSDataList = new TiHubObjectQueue();
	private static TiHubObjectQueue _SendIncidentList = new TiHubObjectQueue();
	// modified by Wang Dongyun on 20050929
	private static TiHubObjectQueue _SIMObjectList = new TiHubObjectQueue();
	private static Hashtable _IR_ID_Table = new Hashtable();
	private static TiHubSocketQueue _socketMsg = new TiHubSocketQueue();

	// ST 17/08/2010: added for RP147
	private static Vector _SendIncidentJctList = new Vector();
	private static Hashtable pgsAreas = new Hashtable();
	
	private static TiHubObjectQueue tsTrafficMeasureList = new TiHubObjectQueue();

	public static void setIrIdTable(final Hashtable newIrIdTable) {
		_IR_ID_Table = newIrIdTable;
	}

	public static Hashtable getIrIdTable() {
		return _IR_ID_Table;
	}

	public static TiHubSocketQueue getSocketMsg() {
		return _socketMsg;
	}

	public static void setSocketMsg(final TiHubSocketQueue socketMsg) {
		_socketMsg = socketMsg;
	}

	public static TiHubObjectQueue getDissDispatchIncidentList() {
		return _DISSDispatchIncidentList;
	}

	public static void setDissDispatchIncidentList(final TiHubObjectQueue dissDispatchIncidentList) {
		_DISSDispatchIncidentList = dissDispatchIncidentList;
	}

	public static TiHubObjectQueue getIPList() {
		return _IPList;
	}

	public static void setIPList(final TiHubObjectQueue ipList) {
		_IPList = ipList;
	}

	public static TiHubObjectQueue getActivatedIPList() {
		return _ActivatedIPList;
	}

	public static TiHubObjectQueue getERPDataList() {
		return _ERPDataList;
	}

	public static TiHubObjectQueue getGLIDEDetectorDataList() {
		return _GLIDEDetectorDataList;
	}

	public static TiHubObjectQueue getTSDataList() {
		return _TSDataList;
	}

	public static TiHubObjectQueue getSendIncidentList() {
		return _SendIncidentList;
	}

	public static TiHubObjectQueue getSIMObjectList() {
		return _SIMObjectList;
	}

	public static void setActivatedIPList(final TiHubObjectQueue activatedIPList) {
		_ActivatedIPList = activatedIPList;
	}

	public static void setERPDataList(final TiHubObjectQueue erpDataList) {
		_ERPDataList = erpDataList;
	}

	public static void setGLIDEDetectorDataList(final TiHubObjectQueue glideDetectorDataList) {
		_GLIDEDetectorDataList = glideDetectorDataList;
	}

	public static void setTSDataList(final TiHubObjectQueue tsDataList) {
		_TSDataList = tsDataList;
	}

	public static void setSendIncidentList(final TiHubObjectQueue sendIncidentList) {
		_SendIncidentList = sendIncidentList;
	}

	public static void setSIMObjectList(final TiHubObjectQueue simObjectList) {
		_SIMObjectList = simObjectList;
	}

	public static String getPropertyFile() {
		return propertyFile;
	}

	public static void setPropertyFile(final String newPropertyFile) {
		propertyFile = newPropertyFile;
	}

	public static int getDBDataLifeSpan() {
		return DBDataLifeSpan;
	}

	public static int getDataLifeSpan() {
		return dataLifeSpan;
	}

	public static void setDataFusionPeriod(final int newDataFusionPeriod) {
		dataFusionPeriod = newDataFusionPeriod;
	}

	public static int getDataFusionPeriod() {
		return dataFusionPeriod;
	}

	public static boolean isSendWebFlag() {
		return sendWebFlag;
	}

	public static boolean isSendInferenceFlag() {
		return sendInferenceFlag;
	}

	/** get the flag of sending traffic information to SIM */
	synchronized public static boolean isSendSimulationFlag() {
		return sendSimulationFlag;
	}

	public static boolean isSendDisseminationFlag() {
		return sendDisseminationFlag;
	}

	public static boolean isSendDissIR() {
		return sendDissIR;
	}

	public static void setDataLifeSpan(final int dataLifeSpan) {
		TiHubCommon.dataLifeSpan = dataLifeSpan;
	}

	public static void setSendWebFlag(final boolean sendWebFlag) {
		TiHubCommon.sendWebFlag = sendWebFlag;
	}

	public static void setSendInferenceFlag(final boolean sendInferenceFlag) {
		TiHubCommon.sendInferenceFlag = sendInferenceFlag;
	}

	public static void setSendSimulationFlag(final boolean sendSimulationFlag) {
		TiHubCommon.sendSimulationFlag = sendSimulationFlag;
	}

	public static void setSendDisseminationFlag(final boolean sendDisseminationFlag) {
		TiHubCommon.sendDisseminationFlag = sendDisseminationFlag;
	}

	public static void setSendDissIR(final boolean sendDissIR) {
		TiHubCommon.sendDissIR = sendDissIR;
	}

	public static void setDBDataLifeSpan(final int newDBDataLifeSpan) {
		DBDataLifeSpan = newDBDataLifeSpan;
	}

	// ST 17/08/2010: added for RP147
	public static Vector getSendIncidentJctList() {
		return _SendIncidentJctList;
	}

	// ST: init pgs area
	public static void initPgsAreas() {
		if (pgsAreas.isEmpty()) {
			pgsAreas = DataConfig.retrievePgsAreasValues();
		}
	}

	public static Hashtable getPgsArea() {
		return pgsAreas;
	}

	public static void setTsTrafficMeasureList(TiHubObjectQueue tsTrafficMeasureList) {
		TiHubCommon.tsTrafficMeasureList = tsTrafficMeasureList;
	}

	public static TiHubObjectQueue getTsTrafficMeasureList() {
		return tsTrafficMeasureList;
	}

}
