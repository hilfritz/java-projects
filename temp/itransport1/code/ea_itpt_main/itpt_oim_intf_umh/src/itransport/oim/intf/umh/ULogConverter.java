package itransport.oim.intf.umh;

import itransport.oim.intf.umh.corba.DupAlarmWOList;
import itransport.oim.intf.umh.corba.EqptStatus;
import itransport.oim.intf.umh.corba.FTPDone;
import itransport.oim.intf.umh.corba.FTPRetry;
import itransport.oim.intf.umh.corba.GenericAlarmClose;
import itransport.oim.intf.umh.corba.GenericAlarmOpen;
import itransport.oim.intf.umh.corba.SMSRecv;
import itransport.oim.intf.umh.corba.SMSSend;
import itransport.oim.intf.umh.corba.ShutdownSignal;
import itransport.oim.intf.umh.corba.WO;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

/**
 * <p>Title: UMH Interface - ULogConverter</p>
 * <p>Description: Handle conversion of values stored within CORBA data structures to text</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 5.5        20050516  TMY       Added field names to field values when logging parameters of CORBA method invocation
 * 6.3.1      20060129  TMY       use StringBuffer instead of String concatenation to improve efficiency
 */

public class ULogConverter {
    private static final SimpleDateFormat _dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

    public static final int MSGSEG_POS_DIR    = 0;
    public static final int MSGSEG_POS_CMDNAME= 1;
    public static final int MSGSEG_POS_PARAMS = 2;

    public static final String ITPT_UMH_EMALARMOPEN  = "ITPT_UMH_EMALARMOPEN";
    public static final String ITPT_UMH_GLALARMOPEN  = "ITPT_UMH_GLALARMOPEN";
    public static final String ITPT_UMH_GLALARMCLOSE = "ITPT_UMH_GLALARMCLOSE";
    public static final String ITPT_UMH_ALARMOPEN    = "ITPT_UMH_ALARMOPEN";
    public static final String ITPT_UMH_ALARMCLOSE   = "ITPT_UMH_ALARMCLOSE";
    public static final String ITPT_UMH_FTPDONE      = "ITPT_UMH_FTPDONE";
    public static final String ITPT_UMH_SMS          = "ITPT_UMH_SMS";
    public static final String ITPT_UMH_SHUTDOWN     = "ITPT_UMH_SHUTDOWN";
    public static final String ITPT_UMH_PING         = "ITPT_UMH_PING";
    public static final String ITPT_UMH_EQPSTATUS    = "ITPT_UMH_EQPSTATUS";
    public static final String ITPT_UMH_LOGIN        = "ITPT_UMH_LOGIN";

    public static final String UMH_ITPT_DUP_ALARM_LIST = "UMH_ITPT_DUP_ALARM_LIST";
    public static final String UMH_ITPT_WO             = "UMH_ITPT_WO";
    public static final String UMH_ITPT_FTPRETRY       = "UMH_ITPT_FTPRETRY";
    public static final String UMH_ITPT_SMS            = "UMH_ITPT_SMS";
    public static final String UMH_ITPT_PING           = "UMH_ITPT_PING";
    public static final String UMH_ITPT_LOGIN          = "UMH_ITPT_LOGIN";

    public static final String UMH_OIE_DUPALARM           = "UO_Duplicate_Alarm";
    public static final String UMH_OIE_MSGSENT            = "UO_Message_Sent";
    public static final String UMH_OIE_PING               = "UO_Ping";
    public static final String UMH_OIE_POWERSTATUS        = "UO_Power_Status";
    public static final String UMH_OIE_REQMSG_ALARMCLOSE  = "UO_Request_Message_AlarmClosed";
    public static final String UMH_OIE_REQMSG_ALARMOPEN   = "UO_Request_Message_AlarmOpen";
    public static final String UMH_OIE_SMSSVRSTATUS       = "UO_SMS_Server_Status";
    public static final String UMH_OIE_STGSVRSTATUS       = "UO_Stagging_Server_Status";
    public static final String UMH_OIE_UMHLINKSTATUS      = "UO_UMH_Link_Status";
    public static final String UMH_OIE_WO                 = "UO_Work_Order";
    public static final String UMH_OIE_STATICDATA_CHANGED = "UO_Static_Data_Changed";

    public static final String OIE_UMH_PING         = "OU_Ping";
    public static final String OIE_UMH_SHUTDOWN     = "OU_Shutdown";
    public static final String OIE_UMH_SHUTDOWN_UMH = "OU_Shutdown_UMH";
    public static final String OIE_UMH_SYSTEMSTATUS = "OU_System_Status";

    public static final String MSGDIR_CMD   = "CMD ---->"; // to invoke the Corba method using the specified parameters
    public static final String MSGDIR_TRUE  = "TRUE <---"; // return value of the Corba method invoked using the specified parameters
    public static final String MSGDIR_FALSE = "FALSE <--"; // return value of the Corba method invoked using the specified parameters

    public static final String MSGSEG_DELIM   = "|";  // delimiter for the Params
    public static final String PARAMSEG_DELIM = "; "; // delimiter for segments within each param

    // [20060129] TMY: use StringBuffer instead of String concatenation to improve efficiency
    public static String composeMsg(String direction, String[] params) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append((direction != null) ? direction : "");
        if ((params != null) && (params.length > 0)) {
            for (int i=0; i<params.length; i++) {
                strBuf.append(params[i]);
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String composeMsg(String direction, String params) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append((direction != null) ? direction : "");
        strBuf.append(((params != null) && (params.length() > 0)) ? params : "");
        return strBuf.toString();
    }

    private static String getMsgSeg(String msg, int segIndex) {
        StringTokenizer tokens = new StringTokenizer(msg, MSGSEG_DELIM);
        if (tokens.countTokens() > 0) {
            int i = 0;
            findSegmentLoop:
            while (tokens.hasMoreTokens()) {
                if (i == segIndex) {
                    return tokens.nextToken();
                }
                else {
                    tokens.nextToken();
                    i++;
                }
            }
        }
        return null;
    }

    public static String getMsgDirection(String msg) {
        return getMsgSeg(msg, MSGSEG_POS_DIR);
    }

    public static int getMsgParamCount(String msg) {
        int res = 0;
        StringTokenizer tokens = new StringTokenizer(msg, MSGSEG_DELIM);
        if (tokens.countTokens() > 0) {
            for (int segIndex = 0; segIndex < tokens.countTokens(); segIndex++) {
                if (segIndex == MSGSEG_POS_PARAMS) {
                    res = tokens.countTokens() - segIndex;
                    break;
                }
            }
        }
        return res;
    }

    public static String getMsgParam(String msg, int index) {
        return getMsgSeg(msg, MSGSEG_POS_PARAMS + index);
    }

    public static String setMsgRetValue(String msg, boolean value) {
        String res = "";
        String msgDirRetValue = value ? MSGDIR_TRUE : MSGDIR_FALSE;

        StringTokenizer tokens = new StringTokenizer(msg, MSGSEG_DELIM);
        if (tokens.countTokens() > 0) {
            int index = 0;
            while (tokens.hasMoreTokens()) {
                if (index != MSGSEG_POS_DIR) {
                    if (index == 0)
                        res = tokens.nextToken();
                    else
                        res = res + MSGSEG_DELIM + tokens.nextToken();
                }
                else {
                    tokens.nextToken();
                    if (index == 0)
                        res = msgDirRetValue;
                    else
                        res = res + MSGSEG_DELIM + msgDirRetValue;
                }
                index++;
            }
            res = res + MSGSEG_DELIM;
        }
        return res;
    }

    private static String long2Date(long value) {
        String longValue = Long.toString(value);
        try {
            StringBuffer strBuf = new StringBuffer();
            strBuf.append(_dateFormat.format(new Date(value)));
            strBuf.append(" (");
            strBuf.append(longValue);
            strBuf.append(")");
            return strBuf.toString();
        }
        catch (Exception ex) {
            // error in converting long to date format
             return longValue;
        }
    }


// Structure-to-text conversion
    // [20050516] TMY: added field names to field values
    // [20060129] TMY: use StringBuffer instead of String concatenation to improve efficiency
    public static String dupAlarmWOListToText(DupAlarmWOList dupAlarmWOList) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("AlarmID=" + dupAlarmWOList.AlarmObj.AlarmID + PARAMSEG_DELIM);
        strBuf.append("AlarmStartTime=" + long2Date(dupAlarmWOList.AlarmObj.AlarmStartTime) + PARAMSEG_DELIM);
        strBuf.append("AssetCode=" + dupAlarmWOList.AlarmObj.AssetCode + PARAMSEG_DELIM);
        strBuf.append("CallerContactNo=" + dupAlarmWOList.AlarmObj.CallerContactNo + PARAMSEG_DELIM);
        strBuf.append("CallerName=" + dupAlarmWOList.AlarmObj.CallerName + PARAMSEG_DELIM);
        strBuf.append("CallerTime=" + long2Date(dupAlarmWOList.AlarmObj.CallerTime) + PARAMSEG_DELIM);
        strBuf.append(((dupAlarmWOList.AlarmObj.ConfirmFlag) ? "ConfirmFlag=TRUE" : "ConfirmFlag=FALSE") + PARAMSEG_DELIM);
        strBuf.append("CSOName=" + dupAlarmWOList.AlarmObj.CSOName + PARAMSEG_DELIM);
        strBuf.append("Origin=" + dupAlarmWOList.AlarmObj.Origin + PARAMSEG_DELIM);
        strBuf.append("Remarks=" + dupAlarmWOList.AlarmObj.Remarks + PARAMSEG_DELIM);
        strBuf.append("RptBy=" + dupAlarmWOList.AlarmObj.RptBy + PARAMSEG_DELIM);
        strBuf.append("RptFailureClass=" + dupAlarmWOList.AlarmObj.RptFailureClass + PARAMSEG_DELIM);
        strBuf.append("RptProblemCode=" + dupAlarmWOList.AlarmObj.RptProblemCode + PARAMSEG_DELIM);
        strBuf.append("RptTime=" + long2Date(dupAlarmWOList.AlarmObj.RptTime) + PARAMSEG_DELIM);
        strBuf.append("WODesc=" + dupAlarmWOList.AlarmObj.WODesc + PARAMSEG_DELIM);
        strBuf.append("WOPriority=" + dupAlarmWOList.AlarmObj.WOPriority + PARAMSEG_DELIM);

        if ((dupAlarmWOList.WOIDs != null) && (dupAlarmWOList.WOIDs.length > 0)) {
            strBuf.append("WOIDs=" + dupAlarmWOList.WOIDs[0]);
            for (int i = 1; i < dupAlarmWOList.WOIDs.length; i++) {
                strBuf.append(PARAMSEG_DELIM + dupAlarmWOList.WOIDs[i]);
            }
        }
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String woToText(WO wo) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("AlarmCloseTime=" + long2Date(wo.AlarmCloseTime) + PARAMSEG_DELIM);
        strBuf.append("AlarmID=" + wo.AlarmID + PARAMSEG_DELIM);
        strBuf.append("CallerContactNo=" + wo.CallerContactNo + PARAMSEG_DELIM);
        strBuf.append("CallerName=" + wo.CallerName + PARAMSEG_DELIM);
        strBuf.append("CallerTime=" + long2Date(wo.CallerTime) + PARAMSEG_DELIM);
        strBuf.append("ContractorID=" + wo.ContractorID + PARAMSEG_DELIM);
        strBuf.append("CSOName=" + wo.CSOName + PARAMSEG_DELIM);
        strBuf.append("EqptCode=" + wo.EqptCode + PARAMSEG_DELIM);
        strBuf.append("FailureClass=" + wo.FailureClass + PARAMSEG_DELIM);
        strBuf.append("FaultOnSiteIndicator=" + wo.FaultOnsiteIndicator + PARAMSEG_DELIM);
        strBuf.append("LocationCode=" + wo.LocCode + PARAMSEG_DELIM);
        strBuf.append("ParentWOID=" + wo.ParentWOID + PARAMSEG_DELIM);
        strBuf.append("ProblemCode" + wo.ProblemCode + PARAMSEG_DELIM);
        strBuf.append("ProblemOccurredTime=" + long2Date(wo.ProblemOccurredTime) + PARAMSEG_DELIM);
        strBuf.append("Remarks=" + wo.Remarks + PARAMSEG_DELIM);
        strBuf.append("RptFailureClass=" + wo.RptFailureClass + PARAMSEG_DELIM);
        strBuf.append("RptProblemCode=" + wo.RptProblemCode + PARAMSEG_DELIM);
        strBuf.append("Status=" + wo.Status + PARAMSEG_DELIM);
        strBuf.append("StatusTime=" + long2Date(wo.StatusTime) + PARAMSEG_DELIM);
        strBuf.append("WODesc=" + wo.WODesc + PARAMSEG_DELIM);
        strBuf.append("WOHierarchy=" + wo.WOHierarchy + PARAMSEG_DELIM);
        strBuf.append("WOID=" + wo.WOID + PARAMSEG_DELIM);
        strBuf.append("WOPriority=" + wo.WOPriority);
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String ftpRetryToText(FTPRetry ftpRetry) {
        final StringBuffer strBuf = new StringBuffer();
        if ((ftpRetry != null) && (ftpRetry.Filenames.length > 0)) {
            strBuf.append("Filenames=" + ftpRetry.Filenames[0]);
            for (int i = 1; i < ftpRetry.Filenames.length; i++)
                strBuf.append(PARAMSEG_DELIM + ftpRetry.Filenames[i]);
        }
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String smsSendToText(SMSSend smsSend) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("Msg=" + smsSend.Msg);
        if ((smsSend.PhoneNos != null) && (smsSend.PhoneNos.length > 0)) {
            strBuf.append(PARAMSEG_DELIM + "PhoneNos=" + smsSend.PhoneNos[0]);
            for (int i = 1; i < smsSend.PhoneNos.length; i++)
                strBuf.append(PARAMSEG_DELIM + smsSend.PhoneNos[i]);
        }
        return strBuf.toString();
    }

    public static String iuPingToText() {
        return MSGSEG_DELIM + ITPT_UMH_PING + MSGSEG_DELIM;
    }

    public static String uiPingToText() {
        return MSGSEG_DELIM + UMH_ITPT_PING + MSGSEG_DELIM;
    }

    // [20050516] TMY: added field names to field values
    public static String iuLoginToText(String UserID, String EncPwd) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_LOGIN + MSGSEG_DELIM);
        strBuf.append("UserID=" + UserID + PARAMSEG_DELIM);
        strBuf.append("EncPwd=" + EncPwd + MSGSEG_DELIM);
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String uiLoginToText(String UserID, String EncPwd) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_ITPT_LOGIN + MSGSEG_DELIM);
        strBuf.append("UserID=" + UserID + PARAMSEG_DELIM);
        strBuf.append("EncPwd=" + EncPwd + MSGSEG_DELIM);
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String genericAlarmOpenToText(GenericAlarmOpen alarm) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("AlarmID=" + alarm.AlarmID + PARAMSEG_DELIM);
        strBuf.append("AlarmStartTime=" + long2Date(alarm.AlarmStartTime) + PARAMSEG_DELIM);
        strBuf.append("AssetCode=" + alarm.AssetCode + PARAMSEG_DELIM);
        strBuf.append("CallerContactNo=" + alarm.CallerContactNo + PARAMSEG_DELIM);
        strBuf.append("CallerName=" + alarm.CallerName + PARAMSEG_DELIM);
        strBuf.append("CallerTime=" + long2Date(alarm.CallerTime) + PARAMSEG_DELIM);
        strBuf.append(((alarm.ConfirmFlag) ? "ConfirmFlag=TRUE" : "ConfirmFlag=FALSE") + PARAMSEG_DELIM);
        strBuf.append("CSOName=" + alarm.CSOName + PARAMSEG_DELIM);
        strBuf.append("Origin=" + alarm.Origin + PARAMSEG_DELIM);
        strBuf.append("Remarks=" + alarm.Remarks + PARAMSEG_DELIM);
        strBuf.append("RptBy=" + alarm.RptBy + PARAMSEG_DELIM);
        strBuf.append("RptFailureClass=" + alarm.RptFailureClass + PARAMSEG_DELIM);
        strBuf.append("RptProblemCode=" + alarm.RptProblemCode + PARAMSEG_DELIM);
        strBuf.append("RptTime=" + long2Date(alarm.RptTime) + PARAMSEG_DELIM);
        strBuf.append("WODesc=" + alarm.WODesc + PARAMSEG_DELIM);
        strBuf.append("WOPriority=" + alarm.WOPriority);
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String genericAlarmCloseToText(GenericAlarmClose alarm) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("AlarmCloseTime=" + long2Date(alarm.AlarmCloseTime));
        if ((alarm.WOIDs != null) && (alarm.WOIDs.length > 0)) {
            strBuf.append(PARAMSEG_DELIM + "WOIDs=" + alarm.WOIDs[0]);
            for (int i = 1; i < alarm.WOIDs.length; i++)
                strBuf.append(PARAMSEG_DELIM + alarm.WOIDs[i]);
        }
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String ftpDoneToText(FTPDone ftpDone) {
        final StringBuffer strBuf = new StringBuffer();
        if ((ftpDone.Filenames != null) && (ftpDone.Filenames.length > 0)) {
            strBuf.append("Filenames=");
            for (int i = 0; i < ftpDone.Filenames.length; i++)
                strBuf.append(ftpDone.Filenames[i] + PARAMSEG_DELIM);
        }
        strBuf.append("MsgSentDateTime=" + long2Date(ftpDone.MsgSentDateTime));
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String smsRecvToText(SMSRecv smsRecv) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("Msg=" + smsRecv.Msg + PARAMSEG_DELIM);
        strBuf.append("RecvDateTime=" + long2Date(smsRecv.RecvDateTime));
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String shutdownToText(ShutdownSignal shutdown) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("ShutdownDateTime=" + long2Date(shutdown.ShutdownDateTime) + PARAMSEG_DELIM);
        strBuf.append("Status=" + shutdown.Status);
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String eqpStatusToText(EqptStatus eqpStatus) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append("DetectedDateTime=" + Long.toString(eqpStatus.DetDateTime) + PARAMSEG_DELIM);
        strBuf.append("EqptCode=" + eqpStatus.EqptCode + PARAMSEG_DELIM);
        strBuf.append((eqpStatus.Status) ? "Status=TRUE" : "Status=FALSE");
        return strBuf.toString();
    }

    public static String dupAlarmWOListArrayToText(DupAlarmWOList[] dupAlarmWOListArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_ITPT_DUP_ALARM_LIST + MSGSEG_DELIM);
        if ((dupAlarmWOListArray != null) && (dupAlarmWOListArray.length > 0)) {
            for (int i = 0; i < dupAlarmWOListArray.length; i++) {
                strBuf.append(dupAlarmWOListToText(dupAlarmWOListArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String woArrayToText(WO[] woArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_ITPT_WO + MSGSEG_DELIM);
        if ((woArray != null) && (woArray.length > 0)) {
            for (int i = 0; i < woArray.length; i++) {
                strBuf.append(woToText(woArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String ftpRetryArrayToText(FTPRetry[] ftpRetryArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_ITPT_FTPRETRY + MSGSEG_DELIM);
        if ((ftpRetryArray != null) && (ftpRetryArray.length > 0)) {
            for (int i = 0; i < ftpRetryArray.length; i++) {
                strBuf.append(ftpRetryToText(ftpRetryArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String smsSendArrayToText(SMSSend[] smsSendArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_ITPT_SMS + MSGSEG_DELIM);
        if ((smsSendArray != null) && (smsSendArray.length > 0)) {
            for (int i = 0; i < smsSendArray.length; i++) {
                strBuf.append(smsSendToText(smsSendArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String emAlarmOpenArrayToText(GenericAlarmOpen[] alarmArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_EMALARMOPEN + MSGSEG_DELIM);
        if ((alarmArray != null) && (alarmArray.length > 0)) {
            for (int i = 0; i < alarmArray.length; i++) {
                strBuf.append(genericAlarmOpenToText(alarmArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String glAlarmOpenArrayToText(GenericAlarmOpen[] alarmArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_GLALARMOPEN + MSGSEG_DELIM);
        if ((alarmArray != null) && (alarmArray.length > 0)) {
            for (int i = 0; i < alarmArray.length; i++) {
                strBuf.append(genericAlarmOpenToText(alarmArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String othersAlarmOpenArrayToText(GenericAlarmOpen[] alarmArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_ALARMOPEN + MSGSEG_DELIM);
        if ((alarmArray != null) && (alarmArray.length > 0)) {
            for (int i = 0; i < alarmArray.length; i++) {
                strBuf.append(genericAlarmOpenToText(alarmArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String glAlarmCloseArrayToText(GenericAlarmClose[] alarmArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_GLALARMCLOSE + MSGSEG_DELIM);
        if ((alarmArray != null) && (alarmArray.length > 0)) {
            for (int i = 0; i < alarmArray.length; i++) {
                strBuf.append(genericAlarmCloseToText(alarmArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String othersAlarmCloseArrayToText(GenericAlarmClose[] alarmArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_ALARMCLOSE + MSGSEG_DELIM);
        if ((alarmArray != null) && (alarmArray.length > 0)) {
            for (int i = 0; i < alarmArray.length; i++) {
                strBuf.append(genericAlarmCloseToText(alarmArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String ftpDoneArrayToText(FTPDone[] ftpDoneArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_FTPDONE + MSGSEG_DELIM);
        if ((ftpDoneArray != null) && (ftpDoneArray.length > 0)) {
            for (int i = 0; i < ftpDoneArray.length; i++) {
                strBuf.append(ftpDoneToText(ftpDoneArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String smsRecvArrayToText(SMSRecv[] smsRecvArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_SMS + MSGSEG_DELIM);
        if ((smsRecvArray != null) && (smsRecvArray.length > 0)) {
            for (int i = 0; i < smsRecvArray.length; i++) {
                strBuf.append(smsRecvToText(smsRecvArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String shutdownArrayToText(ShutdownSignal[] shutdownArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_SHUTDOWN + MSGSEG_DELIM);
        if ((shutdownArray != null) && (shutdownArray.length > 0)) {
            for (int i = 0; i < shutdownArray.length; i++) {
                strBuf.append(shutdownToText(shutdownArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String eqpStatusArrayToText(EqptStatus[] eqpStatusArray) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + ITPT_UMH_EQPSTATUS + MSGSEG_DELIM);
        if ((eqpStatusArray != null) && (eqpStatusArray.length > 0)) {
            for (int i = 0; i < eqpStatusArray.length; i++) {
                strBuf.append(eqpStatusToText(eqpStatusArray[i]));
                strBuf.append(MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

//------------------------------------------------------------------------------
    // [20050516] TMY: added field names to field values
    public static String uoDupAlarmToText(itransport.ITPT_UMH_ITSAlarmOpen alarm, String[] woIDs) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_DUPALARM + MSGSEG_DELIM);

        if ((alarm != null) && (woIDs != null) && (woIDs.length > 0)) {
            strBuf.append("AlarmID=" + alarm.Alarm_ID + PARAMSEG_DELIM);
            strBuf.append("AlarmStartTime=" + long2Date(alarm.Alarm_Start_Time) + PARAMSEG_DELIM);
            strBuf.append("AssetCode=" + alarm.Asset_Code + PARAMSEG_DELIM);
            strBuf.append("CallerContactNo=" + alarm.Caller_Contact_No + PARAMSEG_DELIM);
            strBuf.append("CallerName=" + alarm.Caller_Name + PARAMSEG_DELIM);
            strBuf.append("CallerTime=" + long2Date(alarm.Caller_Time) + PARAMSEG_DELIM);
            strBuf.append(((alarm.Confirm_Flag) ? "ConfirmFlag=TRUE" : "ConfirmFlag=FALSE") + PARAMSEG_DELIM);
            strBuf.append("CSOName=" + alarm.CSO_Name + PARAMSEG_DELIM);
            strBuf.append("Origin=" + alarm.Origin + PARAMSEG_DELIM);
            strBuf.append("Remarks=" + alarm.Remarks + PARAMSEG_DELIM);
            strBuf.append("RptBy=" + alarm.Reported_By + PARAMSEG_DELIM);
            strBuf.append("RptFailureClass=" + alarm.Reported_Failure_Class + PARAMSEG_DELIM);
            strBuf.append("RptProblemCode=" + alarm.Reported_Problem_Code + PARAMSEG_DELIM);
            strBuf.append("RptTime=" + long2Date(alarm.Report_time) + PARAMSEG_DELIM);
            strBuf.append("UniqueID=" + alarm.unique_id + PARAMSEG_DELIM);
            strBuf.append("WOPriority=" + alarm.Work_Order_Priority + PARAMSEG_DELIM);
            strBuf.append("WODesc=" + alarm.WO_Desc + MSGSEG_DELIM);

            strBuf.append("WOIDs=");
            for (int i = 0; i < woIDs.length - 1; i++) {
                strBuf.append(woIDs[i]);
                strBuf.append(PARAMSEG_DELIM);
            }
            strBuf.append(woIDs[woIDs.length - 1] + MSGSEG_DELIM);
        }
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String uoMessageSentToText(int bufferType, int[] msgIDs) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_MSGSENT + MSGSEG_DELIM);
        switch (bufferType) {
            case UConsts.BUFTYPE_MSGSENT_EMAS:
                strBuf.append("BufferType=EMAS" + PARAMSEG_DELIM);
                break;
            case UConsts.BUFTYPE_MSGSENT_GLIDE:
                strBuf.append("BufferType=GLIDE" + PARAMSEG_DELIM);
                break;
            case UConsts.BUFTYPE_MSGSENT_GLIDE_CLOSE:
                strBuf.append("BufferType=GLIDE_CLOSE" + PARAMSEG_DELIM);
                break;
            case UConsts.BUFTYPE_MSGSENT_OTHERS:
                strBuf.append("BufferType=OTHERS" + PARAMSEG_DELIM);
                break;
            case UConsts.BUFTYPE_MSGSENT_OTHERS_CLOSE:
                strBuf.append("BufferType=OTHERS_CLOSE" + PARAMSEG_DELIM);
                break;
            default:
                return strBuf.toString();
        }

        if ((msgIDs != null) && (msgIDs.length > 0)) {
            strBuf.append("MsgIDs=");
            for (int i = 0; i < msgIDs.length - 1; i++) {
                strBuf.append(msgIDs[i]);
                strBuf.append(PARAMSEG_DELIM);
            }
            strBuf.append(msgIDs[msgIDs.length - 1] + MSGSEG_DELIM);
        }

        return strBuf.toString();
    }

    public static String uoPingToText() {
        return MSGSEG_DELIM + UMH_OIE_PING + MSGSEG_DELIM;
    }

    public static String uoStaticDataChanged() {
        return MSGSEG_DELIM + UMH_OIE_STATICDATA_CHANGED + MSGSEG_DELIM;
    }

    public static String uoPowerStatusToText(long statusTime, int status) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_POWERSTATUS + MSGSEG_DELIM);
        strBuf.append("StatusTime=" + long2Date(statusTime) + PARAMSEG_DELIM);
        switch (status) {
            case UConsts.POWERMODE_AC:
                strBuf.append("Status=AC" + MSGSEG_DELIM);
                break;
            case UConsts.POWERMODE_SHUTDOWN:
                strBuf.append("Status=SHUTDOWN" + MSGSEG_DELIM);
                break;
            case UConsts.POWERMODE_UPS:
                strBuf.append("Status=UPS" + MSGSEG_DELIM);
                break;
        }
        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String uoReqMsgAlarmOpenToText(int bufferType, int maxBatchSize, itransport.ITPT_UMH_ITSAlarmOpen_ListHolder alarms) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_REQMSG_ALARMOPEN + MSGSEG_DELIM);
        if (maxBatchSize > 0) {
            switch (bufferType) {
                case UConsts.BUFTYPE_REQOPEN_EMAS:
                    strBuf.append("BufferType=EMAS" + PARAMSEG_DELIM);
                    break;
                case UConsts.BUFTYPE_REQOPEN_GLIDE:
                    strBuf.append("BufferType=GLIDE" + PARAMSEG_DELIM);
                    break;
                case UConsts.BUFTYPE_REQOPEN_OTHERS:
                    strBuf.append("BufferType=OTHERS" + PARAMSEG_DELIM);
                    break;
                default:
                    return strBuf.toString();
            }

            strBuf.append("MaxBatchSize=" + maxBatchSize);
            if ((alarms != null) && (alarms.value != null) && (alarms.value.length > 0)) {
                strBuf.append(PARAMSEG_DELIM);
                for (int i = 0; i < alarms.value.length; i++) {
                    strBuf.append("AlarmID=" + alarms.value[i].Alarm_ID + PARAMSEG_DELIM);
                    strBuf.append("AlarmStartTime=" + long2Date(alarms.value[i].Alarm_Start_Time) + PARAMSEG_DELIM);
                    strBuf.append("AssetCode=" + alarms.value[i].Asset_Code + PARAMSEG_DELIM);
                    strBuf.append("CallerContactNo=" + alarms.value[i].Caller_Contact_No + PARAMSEG_DELIM);
                    strBuf.append("CallerName=" + alarms.value[i].Caller_Name + PARAMSEG_DELIM);
                    strBuf.append("CallerTime=" + long2Date(alarms.value[i].Caller_Time) + PARAMSEG_DELIM);
                    strBuf.append(((alarms.value[i].Confirm_Flag) ? "ConfirmFlag=TRUE" : "ConfirmFlag=FALSE") + PARAMSEG_DELIM);
                    strBuf.append("CSOName=" + alarms.value[i].CSO_Name + PARAMSEG_DELIM);
                    strBuf.append("Origin=" + alarms.value[i].Origin + PARAMSEG_DELIM);
                    strBuf.append("Remarks=" + alarms.value[i].Remarks + PARAMSEG_DELIM);
                    strBuf.append("RptBy=" + alarms.value[i].Reported_By + PARAMSEG_DELIM);
                    strBuf.append("RptFailureClass=" + alarms.value[i].Reported_Failure_Class + PARAMSEG_DELIM);
                    strBuf.append("RptProblemCode=" + alarms.value[i].Reported_Problem_Code + PARAMSEG_DELIM);
                    strBuf.append("RptTime=" + long2Date(alarms.value[i].Report_time) + PARAMSEG_DELIM);
                    strBuf.append("UniqueID=" + alarms.value[i].unique_id + PARAMSEG_DELIM);
                    strBuf.append("WOPriority=" + Short.toString(alarms.value[i].Work_Order_Priority) + PARAMSEG_DELIM);
                    strBuf.append("WODesc=" + alarms.value[i].WO_Desc + MSGSEG_DELIM);
                }
            }
            else
                strBuf.append(MSGSEG_DELIM);
        }

        return strBuf.toString();
    }

    public static String uoReqMsgAlarmCloseToText(int bufferType, int maxBatchSize, itransport.ITPT_UMH_GLAlarmClose_ListHolder alarms) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_REQMSG_ALARMCLOSE + MSGSEG_DELIM);
        if (maxBatchSize > 0) {
            switch (bufferType) {
                case UConsts.BUFTYPE_REQCLOSE_GLIDE:
                    strBuf.append("BufferType=GLIDE" + PARAMSEG_DELIM);
                    break;
                case UConsts.BUFTYPE_REQCLOSE_OTHERS:
                    strBuf.append("BufferType=OTHERS" + PARAMSEG_DELIM);
                    break;
            }

            strBuf.append("MaxBatchSize=" + maxBatchSize);
            if ( (alarms != null) && (alarms.value != null) && (alarms.value.length > 0)) {
                strBuf.append(PARAMSEG_DELIM);
                for (int i = 0; i < alarms.value.length; i++) {
                    strBuf.append("AlarmCloseTime=" + long2Date(alarms.value[i].Alarm_Cose_Time) + PARAMSEG_DELIM);
                    strBuf.append("UniqueID=" + alarms.value[i].unique_id + PARAMSEG_DELIM);
                    if (alarms.value[i].Work_Order_ID != null) {
                        strBuf.append("WOIDs=");
                        int j = 0;
                        while (j < alarms.value[i].Work_Order_ID.length - 1) {
                            strBuf.append(alarms.value[i].Work_Order_ID[j] + PARAMSEG_DELIM);
                            j++;
                        }
                        strBuf.append(alarms.value[i].Work_Order_ID[alarms.value[i].Work_Order_ID.length - 1] + MSGSEG_DELIM);
                    }
                }
            }
            else
                strBuf.append(MSGSEG_DELIM);
        }

        return strBuf.toString();
    }

    // [20050516] TMY: added field names to field values
    public static String uoSMSServerStatusToText(boolean status) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_SMSSVRSTATUS + MSGSEG_DELIM);
        strBuf.append((status ? "Status=TRUE" : "Status=FALSE") + MSGSEG_DELIM);
        return strBuf.toString();
    }

    public static String uoStagingServerStatusToText(boolean status) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_STGSVRSTATUS + MSGSEG_DELIM);
        strBuf.append((status ? "Status=TRUE" : "Status=FALSE") + MSGSEG_DELIM);
        return strBuf.toString();
    }

    public static String uoUMHLinkStatusToText(boolean status) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_UMHLINKSTATUS + MSGSEG_DELIM);
        strBuf.append((status ? "Status=TRUE" : "Status=FALSE") + MSGSEG_DELIM);
        return strBuf.toString();
    }

    public static String uoWOToText(itransport.UMH_ITPT_WO[] wos) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + UMH_OIE_WO + MSGSEG_DELIM);
        if ((wos != null) && (wos.length > 0)) {
            for (int i = 0; i < wos.length; i++) {
                strBuf.append("AlarmCloseTime=" + long2Date(wos[i].Alarm_Close_Time) + PARAMSEG_DELIM);
                strBuf.append("AlarmID=" + wos[i].Alarm_ID + PARAMSEG_DELIM);
                strBuf.append("CallerContactNo=" + wos[i].Caller_Contact_No + PARAMSEG_DELIM);
                strBuf.append("CallerName=" + wos[i].Caller_Name + PARAMSEG_DELIM);
                strBuf.append("CallerTime=" + long2Date(wos[i].Caller_Time) + PARAMSEG_DELIM);
                strBuf.append("ContractorID=" + wos[i].Contractor_ID + PARAMSEG_DELIM);
                strBuf.append("CSOName=" + wos[i].CSO_Name + PARAMSEG_DELIM);
                strBuf.append("EqptCode=" + wos[i].Equipment_Code + PARAMSEG_DELIM);
                strBuf.append("FailureClass=" + wos[i].Failure_Class + PARAMSEG_DELIM);
                strBuf.append("FaultOnSiteIndicator=" + wos[i].Fault_Onsite_Indicator + PARAMSEG_DELIM);
                strBuf.append("LocationCode=" + wos[i].Location_Code + PARAMSEG_DELIM);
                strBuf.append("ParentWOID=" + wos[i].Parent_Work_Order_ID + PARAMSEG_DELIM);
                strBuf.append("ProblemCode=" + wos[i].Problem_Code + PARAMSEG_DELIM);
                strBuf.append("ProblemOccurredTime=" + long2Date(wos[i].Problem_Occurred_Time) + PARAMSEG_DELIM);
                strBuf.append("Remarks=" + wos[i].Remarks + PARAMSEG_DELIM);
                strBuf.append("RptFailureClass=" + wos[i].Reported_Failure_Class + PARAMSEG_DELIM);
                strBuf.append("RptProblemCode=" + wos[i].Reported_Problem_Code + PARAMSEG_DELIM);
                strBuf.append("Status=" + wos[i].Status + PARAMSEG_DELIM);
                strBuf.append("StatusTime=" + long2Date(wos[i].Status_Time) + PARAMSEG_DELIM);
                strBuf.append("WOHierarchy=" + wos[i].Work_Order_Hierarchy + PARAMSEG_DELIM);
                strBuf.append("WOID=" + wos[i].Work_Order_ID + PARAMSEG_DELIM);
                strBuf.append("WOPriority=" + wos[i].Work_Order_Priority + PARAMSEG_DELIM);
                strBuf.append("WODesc=" + wos[i].WO_Description + MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

    public static String ouPingToText() {
        return MSGSEG_DELIM + OIE_UMH_PING + MSGSEG_DELIM;
    }

    public static String ouShutdownToText() {
        return MSGSEG_DELIM + OIE_UMH_SHUTDOWN + MSGSEG_DELIM;
    }

    public static String ouSystemStatusToText(String[] systemIDs, boolean[] status) {
        final StringBuffer strBuf = new StringBuffer();
        strBuf.append(MSGSEG_DELIM + OIE_UMH_SYSTEMSTATUS + MSGSEG_DELIM);
        if ((systemIDs != null) && (status != null)) {
            for (int i = 0; i < systemIDs.length; i++) {
                strBuf.append("SystemID=" + systemIDs[i] + PARAMSEG_DELIM);
                strBuf.append((status[i] ? "Status=TRUE" : "Status=FALSE") + MSGSEG_DELIM);
            }
        }
        return strBuf.toString();
    }

	public static String ouShutDownUMHSignalToText() {
        return MSGSEG_DELIM + OIE_UMH_SHUTDOWN_UMH + MSGSEG_DELIM;
	}

/*
// Text-to-structure conversion
    public static DupAlarmWOList[] textToDupAlarmWOListArray(String[] params) {
        int cnt = params.length;
        DupAlarmWOList[] res = new DupAlarmWOList[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new DupAlarmWOList();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].AlarmObj.AlarmID = tokens.nextToken();
                res[i].AlarmObj.AlarmStartTime = Long.parseLong(tokens.nextToken());
                res[i].AlarmObj.AssetCode = tokens.nextToken();
                res[i].AlarmObj.CallerContactNo = tokens.nextToken();
                res[i].AlarmObj.CallerName = tokens.nextToken();
                res[i].AlarmObj.CallerTime = Long.parseLong(tokens.nextToken());
                String confirmFlag = tokens.nextToken();
                if (confirmFlag.compareTo("TRUE") == 0)
                    res[i].AlarmObj.ConfirmFlag = true;
                else
                    res[i].AlarmObj.ConfirmFlag = false;
                res[i].AlarmObj.CSOName = tokens.nextToken();
                res[i].AlarmObj.Origin = Short.parseShort(tokens.nextToken());
                res[i].AlarmObj.Remarks = tokens.nextToken();
                res[i].AlarmObj.RptBy = tokens.nextToken();
                res[i].AlarmObj.RptFailureClass = tokens.nextToken();
                res[i].AlarmObj.RptProblemCode = tokens.nextToken();
                res[i].AlarmObj.RptTime = Long.parseLong(tokens.nextToken());
                res[i].AlarmObj.WODesc = tokens.nextToken();
                res[i].AlarmObj.WOPriority = Short.parseShort(tokens.nextToken());

                Vector woIDs = new Vector();
                while (tokens.hasMoreTokens())
                    woIDs.addElement(tokens.nextToken());

                res[i].WOIDs = new String[woIDs.size()];
                res[i].WOIDs = (String[]) woIDs.toArray();
            }
        }
        return res;
    }

    public static WO[] textToWOArray(String[] params) {
        int cnt = params.length;
        WO[] res = new WO[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new WO();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].AlarmCloseTime = Long.parseLong(tokens.nextToken());
                res[i].AlarmID = tokens.nextToken();
                res[i].CallerContactNo = tokens.nextToken();
                res[i].CallerName = tokens.nextToken();
                res[i].CallerTime = Long.parseLong(tokens.nextToken());
                res[i].ContractorID = tokens.nextToken();
                res[i].CSOName = tokens.nextToken();
                res[i].EqptCode = tokens.nextToken();
                res[i].FailureClass = tokens.nextToken();
                res[i].FaultOnsiteIndicator = Integer.parseInt(tokens.nextToken());
                res[i].LocCode = tokens.nextToken();
                res[i].ParentWOID = tokens.nextToken();
                res[i].ProblemCode = tokens.nextToken();
                res[i].ProblemOccurredTime = Long.parseLong(tokens.nextToken());
                res[i].Remarks = tokens.nextToken();
                res[i].RptFailureClass = tokens.nextToken();
                res[i].RptProblemCode = tokens.nextToken();
                res[i].Status = tokens.nextToken();
                res[i].StatusTime = Long.parseLong(tokens.nextToken());
                res[i].WODesc = tokens.nextToken();
                res[i].WOHierarchy = Short.parseShort(tokens.nextToken());
                res[i].WOID = tokens.nextToken();
                res[i].WOPriority = Short.parseShort(tokens.nextToken());
            }
        }
        return res;
    }

    public static FTPRetry[] textToFTPRetryArray(String[] params) {
        int cnt = params.length;
        FTPRetry[] res = new FTPRetry[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new FTPRetry();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                Vector filenames = new Vector();
                while (tokens.hasMoreTokens())
                    filenames.addElement(tokens.nextToken());

                res[i].Filenames = new String[filenames.size()];
                res[i].Filenames = (String[]) filenames.toArray();
            }
        }
        return res;
    }

    public static SMSSend[] textToSMSSendArray(String[] params) {
        int cnt = params.length;
        SMSSend[] res = new SMSSend[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new SMSSend();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].Msg = tokens.nextToken();

                Vector phoneNums = new Vector();
                while (tokens.hasMoreTokens())
                    phoneNums.addElement(tokens.nextToken());

                res[i].PhoneNos = new String[phoneNums.size()];
                res[i].PhoneNos = (String[]) phoneNums.toArray();
            }
        }
        return res;
    }

    public static GenericAlarmOpen[] textToGenericAlarmOpenArray(String[] params) {
        int cnt = params.length;
        GenericAlarmOpen[] res = new GenericAlarmOpen[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new GenericAlarmOpen();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].AlarmID = tokens.nextToken();
                res[i].AlarmStartTime = Long.parseLong(tokens.nextToken());
                res[i].AssetCode = tokens.nextToken();
                res[i].CallerContactNo = tokens.nextToken();
                res[i].CallerName = tokens.nextToken();
                res[i].CallerTime = Long.parseLong(tokens.nextToken());
                String confirmFlag = tokens.nextToken();
                if (confirmFlag.compareTo("TRUE") == 0)
                    res[i].ConfirmFlag = true;
                else
                    res[i].ConfirmFlag = false;
                res[i].CSOName = tokens.nextToken();
                res[i].Origin = Short.parseShort(tokens.nextToken());
                res[i].Remarks = tokens.nextToken();
                res[i].RptBy = tokens.nextToken();
                res[i].RptFailureClass = tokens.nextToken();
                res[i].RptProblemCode = tokens.nextToken();
                res[i].RptTime = Long.parseLong(tokens.nextToken());
                res[i].WODesc = tokens.nextToken();
                res[i].WOPriority = Short.parseShort(tokens.nextToken());
            }
        }
        return res;
    }

    public static GenericAlarmClose[] textToGenericAlarmCloseArray(String[] params) {
        int cnt = params.length;
        GenericAlarmClose[] res = new GenericAlarmClose[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new GenericAlarmClose();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].AlarmCloseTime = Long.parseLong(tokens.nextToken());

                Vector woIDs = new Vector();
                while (tokens.hasMoreTokens())
                    woIDs.addElement(tokens.nextToken());

                res[i].WOIDs = new String[woIDs.size()];
                res[i].WOIDs = (String[]) woIDs.toArray();
            }
        }
        return res;
    }

    public static FTPDone[] textToFTPDoneArray(String[] params) {
        int cnt = params.length;
        FTPDone[] res = new FTPDone[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new FTPDone();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                Vector filenames = new Vector();
                while (tokens.hasMoreTokens())
                    filenames.addElement(tokens.nextToken());

                res[i].Filenames = new String[filenames.size()];
                res[i].Filenames = (String[]) filenames.toArray();

                res[i].MsgSentDateTime = Long.parseLong(tokens.nextToken());
            }
        }
        return res;
    }

    public static SMSRecv[] textToSMSRecvArray(String[] params) {
        int cnt = params.length;
        SMSRecv[] res = new SMSRecv[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new SMSRecv();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].Msg = tokens.nextToken();
                res[i].RecvDateTime = Long.parseLong(tokens.nextToken());
            }
        }
        return res;
    }

    public static ShutdownSignal[] textToShutdownSignalArray(String[] params) {
        int cnt = params.length;
        ShutdownSignal[] res = new ShutdownSignal[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new ShutdownSignal();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].ShutdownDateTime = Long.parseLong(tokens.nextToken());
                res[i].Status = Short.parseShort(tokens.nextToken());
            }
        }
        return res;
    }

    public static EqptStatus[] textToEqpStatusArray(String[] params) {
        int cnt = params.length;
        EqptStatus[] res = new EqptStatus[cnt];

        for (int i = 0; i < cnt; i++) {
            res[i] = new EqptStatus();
            StringTokenizer tokens = new StringTokenizer(params[i], PARAMSEG_DELIM);
            if (tokens.countTokens() > 0) {
                res[i].DetDateTime = Long.parseLong(tokens.nextToken());
                res[i].EqptCode = tokens.nextToken();
                String status = tokens.nextToken();
                if (status.compareTo("TRUE") == 0)
                    res[i].Status = true;
                else
                    res[i].Status = false;
            }
        }
        return res;
    }
*/
}