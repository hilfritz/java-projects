package itransport.oim.intf.umh;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;

/**
 * <p>Title: UMH Interface - ULogger</p>
 * <p>Description: Handle the logging of events/exceptions, and channel the log messages to the log file in real-time</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.0        20050327  TMY       Added simpleLog() for real-time logging to console
 * 3.1        20050331  TMY       Enable file rollover at 12:00am by adding setCurrentFileTime() & checking current time against ref time for deriving log filename
 * 5.2        20050421  TMY       Added getPrintStream() & exception() for directing exception stack trace to log file
 * 5.2        20050421  TMY       Bypass display of msg description if code mapper is not initialised
 * 5.2        20050421  TMY       Added logging of exception stack trace to file
 * 5.2        20050421  TMY       Added plainLog() for logging entries with no timestamp
 * 5.3        20050428  TMY       Modified writeToFile() to replace loopback call to writeToOutput() with direct writing to output stream writer
 * 5.5        20050516  TMY       Implement control at simpleLog() to enable/disable output of console trace messages
 * 5.5        20050516  TMY       Discard the use of printstream to log exception so that there is only 1 pt of access to log file
 * 5.5        20050516  TMY       Log msgs to be written to file are prefixed with the carriage return & newline characters to ensure that log msgs will always be written on a new line
 * 5.5.1      20050608  TMY       Add carriage return before log msg for file rollover in writeToFile()
 */

public class ULogger {
    private static UCodeMapper _codeMapper = new UCodeMapper();

    private Logger _log = null;

    private static SimpleDateFormat _incidentIDFormatter = null;

    private static int _dayIncidentID = 0;


    private ULogger(Class<?> clazz) {
         _log = Logger.getLogger(clazz);
    }

    public static ULogger getLogger(Class<?> clazz) {
    	return new ULogger(clazz);
    }
    
    private String getIncidentID() {
 
    	if (_incidentIDFormatter == null) {
    		_incidentIDFormatter = new SimpleDateFormat(UConfigs.getLogDateTimeFmtIncidentID());
    	}
    	if (++_dayIncidentID == Integer.MAX_VALUE)
            _dayIncidentID = 0;

        return (_incidentIDFormatter.format(new Date()) + Integer.toString(_dayIncidentID));
    }

     private String encloseErrorCode(String value) {
        return "(" + value + ")  ";
    }

    private String encloseSrcDesc(String value) {
        return "(" + value + ")  ";
    }

     public String formatMsg(int errorCode, String srcDesc, String extraInfo, String sysErrorDesc) {
        String logMsg = encloseErrorCode(Integer.toString(errorCode));

        if (srcDesc.length() > 0) {
            logMsg = logMsg + encloseSrcDesc(srcDesc);
        }

        // [20050421] TMY: bypass display of msg description if code mapper is not initialised
        String appErrorDesc = "";
        if ((_codeMapper != null))
            appErrorDesc = _codeMapper.getMsgDesc(errorCode);
        if (appErrorDesc.length() > 0) {
            logMsg = logMsg + appErrorDesc + ". ";
        }

        if (extraInfo.length() > 0) {
            logMsg = logMsg + extraInfo + ". ";
        }

        logMsg = logMsg + sysErrorDesc;

        return logMsg;
    }

    public  void debug(String sysErrorDesc, String extraInfo, int errorCode) {
        if (_log.isDebugEnabled()) _log.debug(formatMsg(errorCode, sysErrorDesc, extraInfo, sysErrorDesc));
    }

    public  void info(String sysErrorDesc, String extraInfo, int errorCode) {
        if (_log.isInfoEnabled()) _log.info(formatMsg(errorCode, sysErrorDesc, extraInfo, sysErrorDesc));
    }

    public  void warn(String sysErrorDesc, String extraInfo, int errorCode) {
    	_log.warn(formatMsg(errorCode, sysErrorDesc, extraInfo, sysErrorDesc));
    }
    public  void warn(String sysErrorDesc, String extraInfo, int errorCode, Exception ex) {
    	_log.warn(formatMsg(errorCode, sysErrorDesc, extraInfo, sysErrorDesc),ex);
    }

    public  void error(String sysErrorDesc, String extraInfo, int errorCode) {
    	_log.error(formatMsg(errorCode, sysErrorDesc, extraInfo, sysErrorDesc));    
    }
    public  void error(String sysErrorDesc, String extraInfo, int errorCode, Exception ex) {
    	_log.error(formatMsg(errorCode, sysErrorDesc, extraInfo, sysErrorDesc),ex);    
    }

    public  void exception(Exception ex) {
    	_log.error("Error",ex);
    }

    public String getFormattedIncidentID() {
        return "<ID: " + getIncidentID() + ">";
    }

    public  void info(String msg) {
        _log.info(msg);
    }
    
    public void log(Object obj) {
        if (obj instanceof String)
            info((String) obj);
        else if (obj instanceof Exception)
            exception((Exception) obj);
        else
        	info(obj.toString());
    }

}