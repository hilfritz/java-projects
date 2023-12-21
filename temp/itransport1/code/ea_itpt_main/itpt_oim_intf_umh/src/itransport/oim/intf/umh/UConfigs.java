package itransport.oim.intf.umh;

import itransport.utils.PropertiesUtil;

import java.io.IOException;
import java.util.Properties;

/**
 * <p>
 * Title: UMH Interface - UConfigs
 * </p>
 * <p>
 * Description: Class for loading property settings from property file
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author Tok Meng Yong
 * @version 6.1.1
 * 
 *          Version Date Author Remarks -------------------------------------- 3.3 20050411 TMY Change severity level of
 *          IO exception in init() & reloadProperties() to ERROR 3.3 20050411 TMY Change severity level of non-exception
 *          msg in reloadProperties() to INFO 5.4 20050505 TMY Added methods getDB_FbURL(), getDB_FbUser() &
 *          getDB_FbPwd() for getting fallback db settings 6.1.1 20051125 TMY Added methods getDB_OpMaxConn(),
 *          getDB_StgMaxConn() & getDB_FbMaxConn() for getting max connection for each pool 6.1.1 20051125 TMY Added
 *          method getDBDriverNames() to get list of database drivers to load
 */

public class UConfigs {

	private static Properties _props = null;
	private final ULogger _log = ULogger.getLogger(UConfigs.class);

	public UConfigs() {
		_props = new Properties();
	}

	public synchronized boolean init(String propFilename) throws IOException {

		try {
			PropertiesUtil.initApplicationProperties(propFilename, _props);
			_log.info("", "", UConsts.ERRCODE_CONFIGS_INIT_DONE);
			return true;
		} catch (IOException ex) {
			// [20050411] TMY: change severity level of IO exception to ERROR
			_log.error(ex.toString(), "", UConsts.ERRCODE_CONFIGS_INIT_FAIL);
			throw ex;
		}
	}

	// FTPRequestListener settings
	public static String getFTPReqListenerCmdShell() {
		return _props.getProperty(UConsts.PROPKEY_FTPREQLISTENER_CMD_SHELL);
	}

	public static String getFTPReqListenerScriptNameFTP() {
		return _props.getProperty(UConsts.PROPKEY_FTPREQLISTENER_SCRIPT_FTP);
	}

	// FTP settings
	public static long getFTPDoneTHSSTimeout() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_FTPDONE_THSS_TIMEOUT));
	}

	public static long getFTPDoneGISAdminTimeout() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_FTPDONE_GISADMIN_TIMEOUT));
	}

	public static String getFTPDestFullFolderPathName() {
		return _props.getProperty(UConsts.PROPKEY_FTP_DEST_FULLFOLDERPATHNAME);
	}

	public static String getFTPSrcFullFolderPathName() {
		return _props.getProperty(UConsts.PROPKEY_FTP_SRC_FULLFOLDERPATHNAME);
	}

	// Static data read/write settings
	public static int getStaticDataReadSchDayOfWk() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_READ_SCH_DAYOFWK));
	}

	public static int getStaticDataReadSchHrOfDay() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_READ_SCH_HROFDAY));
	}

	public static int getStaticDataReadSchMin() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_READ_SCH_MIN));
	}

	public static int getStaticDataReadSchSec() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_READ_SCH_SEC));
	}

	public static long getStaticDataReadSchPeriod() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_STATICDATA_READ_SCH_PERIOD));
	}

	public static long getStaticDataReadSchDelay() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_STATICDATA_READ_SCH_DELAY));
	}

	public static int getStaticDataWriteSchDayOfWk() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_WRITE_SCH_DAYOFWK));
	}

	public static int getStaticDataWriteSchHrOfDay() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_WRITE_SCH_HROFDAY));
	}

	public static int getStaticDataWriteSchMin() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_WRITE_SCH_MIN));
	}

	public static int getStaticDataWriteSchSec() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_STATICDATA_WRITE_SCH_SEC));
	}

	public static long getStaticDataWriteSchPeriod() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_STATICDATA_WRITE_SCH_PERIOD));
	}

	public static int getFTPFileSCMSSchDayOfWk() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_SCMS_SCH_DAYOFWK));
	}

	public static int getFTPFileSCMSSchHrOfDay() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_SCMS_SCH_HROFDAY));
	}

	public static int getFTPFileSCMSSchMin() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_SCMS_SCH_MIN));
	}

	public static int getFTPFileSCMSSchSec() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_SCMS_SCH_SEC));
	}

	public static long getFTPFileSCMSSchPeriod() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_SCMS_SCH_PERIOD));
	}

	public static int getFTPFileDAPBSchDayOfWk() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_DAPB_SCH_DAYOFWK));
	}

	public static int getFTPFileDAPBSchHrOfDay() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_DAPB_SCH_HROFDAY));
	}

	public static int getFTPFileDAPBSchMin() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_DAPB_SCH_MIN));
	}

	public static int getFTPFileDAPBSchSec() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_DAPB_SCH_SEC));
	}

	public static long getFTPFileDAPBSchPeriod() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_FTPFILE_GLIDE_DAPB_SCH_PERIOD));
	}

	// i-Transport sub-systems host/port settings
	public static String getITPTHostGISAdmin() {
		return _props.getProperty(UConsts.PROPKEY_ITPT_HOST_GISADMIN);
	}

	public static int getITPTPortGISAdmin() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_ITPT_PORT_GISADMIN));
	}

	public static String getITPTHostTHSS() {
		return _props.getProperty(UConsts.PROPKEY_ITPT_HOST_THSS);
	}

	public static int getITPTPortTHSS() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_ITPT_PORT_THSS));
	}

	public static String getLogDateTimeFmtIncidentID() {
		return _props.getProperty(UConsts.PROPKEY_LOG_DATETIME_FMT_INCIDENTID);
	}

	// Locale settings
	public static String getLocaleCountry() {
		return _props.getProperty(UConsts.PROPKEY_LOCALE_COUNTRY);
	}

	public static String getLocaleLanguage() {
		return _props.getProperty(UConsts.PROPKEY_LOCALE_LANGUAGE);
	}

	// Message description file settings
	public static String getMsgDescFilePath() {
		return _props.getProperty(UConsts.PROPKEY_MSGDESC_FILEPATH);
	}

	public static String getMsgDescFilePrefix() {
		return _props.getProperty(UConsts.PROPKEY_MSGDESC_FILEPREFIX);
	}

	public static String getMsgDescFileExt() {
		return _props.getProperty(UConsts.PROPKEY_MGSDESC_FILEEXT);
	}

	// Event manager period settings
	public static int getEventMgrPeriodConnectToUMH() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_EVENTMGR_PERIOD_CONN_UMH));
	}

	public static int getEventMgrPeriodConnectToOIE() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_EVENTMGR_PERIOD_CONN_OIE));
	}

	// Equipment status settings
	public static String getEqpStatusCodeSMSService() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_SMSSERVICE);
	}

	public static String getEqpStatusCodeStaging() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_STAGING);
	}

	public static String getEqpStatusCodeEMASLink() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASLINK);
	}

	public static String getEqpStatusCodeGLIDELink() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDELINK);
	}

	public static String getEqpStatusCodeEMASIntLink() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASINTLINK);
	}

	public static String getEqpStatusCodeEMASExtLink() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASEXTLINK);
	}

	public static String getEqpStatusCodeGLIDEIntLink() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDEINTLINK);
	}

	public static String getEqpStatusCodeGLIDEExtLink() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDEEXTLINK);
	}

	public static int getEqpStatusDown() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_EQPSTATUS_DOWN));
	}

	public static int getEqpStatusUp() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_EQPSTATUS_UP));
	}

	// Equipment status socket message body setting
	public static String getEqpStatusScktMsgKeyStaging() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_SCKTMSG_KEY_STAGING);
	}

	public static String getEqpStatusScktMsgValueUp() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_SCKTMSG_VALUE_UP);
	}

	public static String getEqpStatusScktMsgValueDown() {
		return _props.getProperty(UConsts.PROPKEY_EQPSTATUS_SCKTMSG_VALUE_DOWN);
	}

	// Socket settings
	public static int getSocketPortServer() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_SOCKET_PORT_SERVER));
	}

	public static String getSocketAddressGISAdmin() {
		return _props.getProperty(UConsts.PROPKEY_SOCKET_ADDR_GISADMIN);
	}

	// UMH authentication settings
	public static int getAuthUIIterationCnt() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_AUTH_UI_ITERATION_CNT));
	}

	public static String getAuthUIInitString() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_UI_INIT_STR);
	}

	public static String getAuthUIEncSalt() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_UI_ENC_SALT);
	}

	public static String getAuthUIUserID() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_UI_USERID);
	}

	public static String getAuthUIEncPwd() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_UI_ENCPWD);
	}

	public static int getAuthIUIterationCnt() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_AUTH_IU_ITERATION_CNT));
	}

	public static String getAuthIUInitString() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_IU_INIT_STR);
	}

	public static String getAuthIUEncSalt() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_IU_ENC_SALT);
	}

	public static String getAuthIUUserID() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_IU_USERID);
	}

	public static String getAuthIUEncPwd() {
		return _props.getProperty(UConsts.PROPKEY_AUTH_IU_ENCPWD);
	}

	public static int getAuthIUMaxConAtt() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_AUTH_IU_MAXCONATT));
	}

	// Ping settings
	public static int getPingUOInterval() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_PING_UO_INTERVAL));
	}

	public static int getPingIUInterval() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_PING_IU_INTERVAL));
	}

	public static int getPingSelfInterval() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_PING_SELF_INTERVAL));
	}

	public static int getPingUOFailAttempt() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_PING_UO_FAIL_ATTEMPT));
	}

	public static int getPingIUFailAttempt() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_PING_IU_FAIL_ATTEMPT));
	}

	public static int getPingSelfFailAttempt() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_PING_SELF_FAIL_ATTEMPT));
	}

	// SMS settings
	public static long getSMSCheckStatusInterval() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_SMS_CHK_STATUS_INTERVAL));
	}

	public static long getSMSDispatchInterval() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_SMS_DISPATCH_INTERVAL));
	}

	// Fault reporting server settings
	public static long getStgSvrStatusInterval() {
		return Long.parseLong(_props.getProperty(UConsts.PROPKEY_STGSVR_CHK_STATUS_INTERVAL));
	}

	// Buffer operation settings
	public static int getBufferMaxBatchSize() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_BUF_MAX_BATCH_SIZE));
	}

	public static int getBufferMinCheckInterval() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_BUF_MIN_CHECK_INT));
	}

	// Buffer names
	public static String getBufName_SendGLAlarmOpen() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_SEND_GLALARM_OPEN);
	}

	public static String getBufName_SendGLAlarmClose() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_SEND_GLALARM_CLOSE);
	}

	public static String getBufName_SendEMAlarmOpen() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_SEND_EMALARM_OPEN);
	}

	public static String getBufName_SendFTPDone() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_SEND_FTPDONE);
	}

	public static String getBufName_SendSMS() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_SEND_SMS);
	}

	public static String getBufName_SendEqpStatus() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_SEND_EQPSTATUS);
	}

	public static String getBufName_RecvDupAlarm() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_RECV_DUPALARM);
	}

	public static String getBufName_RecvDupAlarmWO() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_RECV_DUPALARM_WO);
	}

	public static String getBufName_RecvWO() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_RECV_WO);
	}

	public static String getBufName_RecvSMS() {
		return _props.getProperty(UConsts.PROPKEY_BUFNAME_RECV_SMS);
	}

	// DB access settings
	public static String getDB_OpURL() {
		return _props.getProperty(UConsts.PROPKEY_DB_OPURL);
	}

	public static String getDB_OpUser() {
		return _props.getProperty(UConsts.PROPKEY_DB_OPUSER);
	}

	public static String getDB_OpPwd() {
		return _props.getProperty(UConsts.PROPKEY_DB_OPPWD);
	}

	public static String getDB_StgURL() {
		return _props.getProperty(UConsts.PROPKEY_DB_STGURL);
	}

	public static String getDB_StgUser() {
		return _props.getProperty(UConsts.PROPKEY_DB_STGUSER);
	}

	public static String getDB_StgPwd() {
		return _props.getProperty(UConsts.PROPKEY_DB_STGPWD);
	}
	
//	public static String getDB_FbURL() {
//		return _props.getProperty(UConsts.PROPKEY_DB_FBURL);
//	}
	
//	public static String getDB_FbUser() {
//		return _props.getProperty(UConsts.PROPKEY_DB_FBUSER);
//	}
	
//	public static String getDB_FbPwd() {
//		return _props.getProperty(UConsts.PROPKEY_DB_FBPWD);
//	}

	public static int getDB_OpMaxConn() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_DB_OPMAXCONN, "0"));
	}

	public static int getDB_StgMaxConn() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_DB_STGMAXCONN, "0"));
	}
	
//	public static int getDB_FbMaxConn() {
//		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_DB_FBMAXCONN, "0"));
//	}

	// Oracle settings
	public static String getOracle_SeqNextVal() {
		return _props.getProperty(UConsts.PROPKEY_ORACLE_SEQ_NEXTVAL);
	}

	public static String getOracle_SeqTableName() {
		return _props.getProperty(UConsts.PROPKEY_ORACLE_SEQ_TBLNAME);
	}

	// CORBA settings
	public static String getCORBA_ITPT_AgentEnableLocator() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_AGENT_ENABLE_LOCATOR);
	}

	public static String getCORBA_ITPT_NameServerAddress() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_NAME_SERVER_ADDRESS);
	}

	public static int getCORBA_ITPT_NameServerPort() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_CORBA_ITPT_NAME_SERVER_PORT));
	}

	public static String getCORBA_ITPT_NameService() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_NAMESERVICE);
	}

	public static String getCORBA_ITPT_EnableBiDir() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_ENABLE_BIDIR);
	}

	public static String getCORBA_ITPT_LicenseDir() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_LICENSEDIR);
	}

	public static String getCORBA_ITPT_ORBInitRef() {
		return "NameService=corbaloc:iiop:" + getCORBA_ITPT_NameServerAddress() + ":"
				+ _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_NAME_SERVER_PORT) + "/NameService";
	}

	public static String getCORBA_ITPT_IIOPTPHost() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_ITPT_IIOPTPHOST);
	}

	public static String getCORBA_UMH_AgentEnableLocator() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_UMH_AGENT_ENABLE_LOCATOR);
	}

	public static String getCORBA_UMH_NameServerAddress() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_UMH_NAME_SERVER_ADDRESS);
	}

	public static int getCORBA_UMH_NameServerPort() {
		return Integer.parseInt(_props.getProperty(UConsts.PROPKEY_CORBA_UMH_NAME_SERVER_PORT));
	}

	public static String getCORBA_UMH_NameService() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_UMH_NAMESERVICE);
	}

	public static String getCORBA_UMH_EnableBiDir() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_UMH_ENABLE_BIDIR);
	}

	public static String getCORBA_UMH_LicenseDir() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_UMH_LICENSEDIR);
	}

	public static String getCORBA_UMH_ORBInitRef() {
		return "NameService=corbaloc:iiop:" + getCORBA_UMH_NameServerAddress() + ":"
				+ _props.getProperty(UConsts.PROPKEY_CORBA_UMH_NAME_SERVER_PORT) + "/NameService";
	}

	public static String getCORBA_UMH_IIOPTPHost() {
		return _props.getProperty(UConsts.PROPKEY_CORBA_UMH_IIOPTPHOST);
	}

	public static String getContextNameProject() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_PROJECT);
	}

	public static String getContextNameContextOIE() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_CONTEXT_OIE);
	}

	public static String getContextNameContextUMHIntf() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_CONTEXT_UMHINTF);
	}

	public static String getContextNameContextITPT() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_CONTEXT_ITPT);
	}

	public static String getContextNameContextUMH() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_CONTEXT_UMH);
	}

	public static String getContextNameIntf_OIE_UMHIntf() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_INTF_OIE_UMHINTF);
	}

	public static String getContextNameIntf_UMHIntf_OIE() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_INTF_UMHINTF_OIE);
	}

	public static String getContextNameIntf_UMHIntf_UMH() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_INTF_UMHINTF_UMH);
	}

	public static String getContextNameIntf_UMH_UMHIntf() {
		return _props.getProperty(UConsts.PROPKEY_CONTEXTNAME_INTF_UMH_UMHINTF);
	}

	// SMS
	public static String getSendQuick_sendSmsUrl() {
		return _props.getProperty(UConsts.PROPKEY_SENDQUICK_SEND_SMS_URL);
	}

	public static String getSendQuick_testConnectionUrl() {
		return _props.getProperty(UConsts.PROPKEY_SENDQUICK_TEST_CONNECTION_URL);
	}

	public static String getWinstone_HttpListeningPort() {
		return _props.getProperty(UConsts.PROPKEY_WINSTONE_HTTP_LISTENING_PORT);
	}

	public static String getWinstone_Webroot() {
		return _props.getProperty(UConsts.PROPKEY_WINSTONE_WEBROOT);
	}
	
	//MoobiCast
	public static boolean isSendQuickDisabled() {
		if (_props.getProperty(UConsts.PROPKEY_SENDQUICK_SEND_SMS_DISABLE).compareToIgnoreCase("yes") == 0)
			return true;
		else
			return false;
	}
	
	public static boolean isITPTNumber(String number) {
		if (_props.getProperty(UConsts.PROPKEY_MOOBICAST_SEND_SMS_ITPT_NUMBER).compareToIgnoreCase(
				number) == 0)
			return true;
		else
			return false;
	}
	
	public static String getMoobiCastSMSPrefix() {
		return _props.getProperty(UConsts.PROKEY_MOOBICAST_SMS_PREFIX, "UMH");
	}

}