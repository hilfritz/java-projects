package itransport.oim.intf.umh;

import java.io.IOException;

/**
 * <p>Title: UMH Interface - USocketManager</p>
 * <p>Description: Control operation of listening sockets within UMH Interface</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.5
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 3.3        20050411  TMY       Ignore socket message (FTPDone, StgSvrStatus, PowerMode) if OIE is not connected
 * 3.3        20050411  TMY       Added logging for handleSocketMsg()
 * 5.2        20050426  TMY       Log exception stack trace to file
 * 5.3        20050428  TMY       Replace _log.info() with log() to centralise the control of console logging
 * 5.3        20050428  TMY       Log ignoring of socket message to file if OIE is not connected
 * 5.5        20050511  TMY       Added startManager() & stopManager()
 * 5.5        20050511  TMY       Ensure log messages contain the event ID & socket message, as well as their field names
 */

public class USocketManager {
    private ULocator _locator = null;
    private UServerSocketWrapper _serverSocketWrapper = null;

    private ULogger _log = ULogger.getLogger(USocketManager.class);
    
    public USocketManager(ULocator locator) {
        _locator = locator;
    }

    // [20050511] TMY: added method for performing initialisation
    public void startManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_SOCKETMGR_START_START);
        try {
            _log.info( "", "", UConsts.ERRCODE_SOCKETMGR_START_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_SOCKETMGR_START_FAIL);
            throw ex;
        }
    }

    // [20050511] TMY: added method for performing shutdown preparation
    public void stopManager() throws Exception {
        _log.info( "", "", UConsts.ERRCODE_SOCKETMGR_STOP_START);
        try {
            _log.info( "", "", UConsts.ERRCODE_SOCKETMGR_STOP_DONE);
        }
        catch (Exception ex) {
            _log.error( ex.toString(), "", UConsts.ERRCODE_SOCKETMGR_STOP_FAIL);
            throw ex;
        }
    }


    private UServerSocketWrapper getServerSocketWrapper() {
        if (_serverSocketWrapper == null)
            _serverSocketWrapper = new UServerSocketWrapper(_locator);
        return _serverSocketWrapper;
    }

    // [20050511] TMY: display field names of values in log message
    public void writeClientSocket(String incidentID, String host, int port, String msg) throws IOException {
        String extraInfo = incidentID + " RemoteHost=" + host + " Port=" + Integer.toString(port) + " SocketMsg=\"" + msg + "\"";
        _log.debug( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_CLNTSCKTSEND_START);
        try {
            //UClientSocketWrapper clientSocketWrapper = new UClientSocketWrapper(_locator, host, port);
            //clientSocketWrapper.sendMessage(msg);
            SendText sender = new SendText(_locator, host, port);
            sender.send(msg);
            _log.debug( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_CLNTSCKTSEND_DONE);
        }
        catch (IOException e) {
            _log.warn( e.toString(), extraInfo, UConsts.ERRCODE_SOCKETMGR_CLNTSCKTSEND_FAIL);
            throw e;
        }
    }

    public synchronized void startServerSocket() {
        startServerSocket(UConfigs.getSocketPortServer());
    }

    public synchronized void startServerSocket(int port) {
        String extraInfo = "port=" + Integer.toString(port);
        _log.info( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKTOPEN_START);
        try {
            if ((port > UConsts.PORT_MIN) && (port <= UConsts.PORT_MAX)) {
                getServerSocketWrapper().openServerSocket(port);
            }
            else {
                // use default from property file
                getServerSocketWrapper().openServerSocket(UConfigs.getSocketPortServer());
            }
            _log.info( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKTOPEN_DONE);
        }
        catch (Exception e) {
            _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKTOPEN_FAIL);

            // [20050426] TMY: log exception stack trace
            _log.exception(e);
        }
    }

    public synchronized void stopServerSocket() {
        String extraInfo = "";
        if (_serverSocketWrapper != null)
            extraInfo = "port=" + Integer.toString(_serverSocketWrapper.getServerPort());
        _log.info( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKTCLOSE_START);
        if (_serverSocketWrapper != null) {
            try {
                getServerSocketWrapper().closeServerSocket();
                _log.info( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKTCLOSE_DONE);
            }
            catch (Exception e) {
                _log.error( e.toString(), extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKTCLOSE_FAIL);

                // [20050426] TMY: log exception stack trace
                _log.exception(e);
            }
        }
        else {
            // server socket wrapper does not exist
            _log.warn( "", extraInfo, UConsts.ERRCODE_SOCKETMGR_SVRSCKT_ALREADY_CLOSE);
        }
    }

    // [20050411] TMY: added logging for handleSocketMsg()
    // [20050428] TMY: replace call to _log.info() with log()
    // [20050428] TMY: log ignoring of socket message if OIE is not connected
    // [20050511] TMY: ensure log msg contain event ID & socket msg
    // [20060129] TMY: get status info from UStatusManager instead of UEventManager
    public void handleSocketMsg(String id, String msg) {
        _log.info( "", id + " SocketMsg=\"" + msg + "\"", UConsts.ERRCODE_SOCKETMGR_HANDLERECVMSG_START);
        log("SocketManager.handleSocketMsg() start: " + msg);
        String delim = "";
        String msgType = "";
        String payload = "";
        String[] payloadSubSegs = new String[0];

        delim = USocketProtocol.getDelim(msg);
        msgType = USocketProtocol.getMsgType(msg, delim);
        payload = USocketProtocol.getPayload(msg, delim);
        payloadSubSegs = USocketProtocol.getPayloadSubSegments(payload);

        log("Delim: " + delim);
        log("MsgType: " + msgType);
        log("Payload: " + payload);
        log("Segment count: " + Integer.toString(payloadSubSegs.length));
        for(int i=0; i<payloadSubSegs.length; i++)
            log("Subseg: " + payloadSubSegs[i]);

        if (msgType.compareToIgnoreCase(USocketProtocol.MSGTYPE_FTPFILE) == 0) {
            // this should only be called by FTPRequestListener, not UMHinterface
            log("FTPFile message received");
            if (_locator.ftpRequestListener != null)
                _locator.ftpRequestListener.handleSocketMsg(id, msg);
        }
        else if (msgType.compareToIgnoreCase(USocketProtocol.MSGTYPE_FTPDONE) == 0) {
            // [20050411] TMY: ignore socket message if OIE is not connected
            //if (!_locator.eventManager.getOIEConnected()) {
            if (!UStatusManager.getInstance().getLinkStatusInt()) {
                log("OIE not connected. Message '" + msg + "' received but not handled");
                _log.warn( "", id + " OIE not connected. SocketMsg=\"" + msg + "\"", UConsts.ERRCODE_SOCKETMGR_HANDLERECVMSG_IGNORE);
            }
            else
                ULocator.getInstance().eventDrivenTaskManager.handleFTPDone(id, payload);
        }
        else if (msgType.compareToIgnoreCase(USocketProtocol.MSGTYPE_POWERMODE) == 0) {
            // [20050411] TMY: ignore socket message if OIE is not connected
            //if (!_locator.eventManager.getOIEConnected()) {
            if (!UStatusManager.getInstance().getLinkStatusInt()) {
                log("OIE not connected. Message \"" + msg + "\" received but not handled");
                _log.warn( "", id + " OIE not connected. SocketMsg=\"" + msg + "\"", UConsts.ERRCODE_SOCKETMGR_HANDLERECVMSG_IGNORE);
            }
            else {
                int pwrMode = 0;
                if (payload.compareTo(USocketProtocol.PWRMODE_ACMODE) == 0)
                    pwrMode = UConsts.POWERMODE_AC;
                else if (payload.compareTo(USocketProtocol.PWRMODE_UPSMODE) == 0)
                    pwrMode = UConsts.POWERMODE_UPS;
                else if (payload.compareTo(USocketProtocol.PWRMODE_SHUTDOWN) == 0)
                    pwrMode = UConsts.POWERMODE_SHUTDOWN;
                ULocator.getInstance().eventDrivenTaskManager.handlePowerMode(id, pwrMode);
            }
        }
//        else if (msgType.compareToIgnoreCase(USocketProtocol.MSGTYPE_SMSREPLY) == 0) {
//            // extract payload using a different method due to the presence of ":" in the timestamp
//            payload = msg.substring(USocketProtocol.MSGTYPE_SMSREPLY.length() + 1);
//            ULocator.getInstance().eventDrivenTaskManager.handleSMSReply(id, payload);
//        }
        else if (msgType.compareToIgnoreCase(USocketProtocol.MSGTYPE_STGSVR) == 0) {
            // [20050411] TMY: ignore socket message if OIE is not connected
            //if (!_locator.eventManager.getOIEConnected()) {
            if (!UStatusManager.getInstance().getLinkStatusInt()) {
                log("OIE not connected. Message \"" + msg + "\" received but not handled");
                _log.warn( "", id + " OIE not connected. SocketMsg=\"" + msg + "\"", UConsts.ERRCODE_SOCKETMGR_HANDLERECVMSG_IGNORE);
            }
            else {
                boolean status = (payload.compareTo(USocketProtocol.STGSVR_STATUS_UP) == 0) ? true : false;
                ULocator.getInstance().eventDrivenTaskManager.handleStgSvrStatus(id, status);
            }
        }
        else {
            // [20050411] TMY: modified log message to indicate unrecognized message structure
            log("Unrecognized message structure. Message \"" + msg + "\" received but not handled");
            _log.warn( "", id + "Unrecognized message structure. SocketMsg=\"" + msg + "\"", UConsts.ERRCODE_SOCKETMGR_HANDLERECVMSG_IGNORE);
        }
        log("SocketManager.handleSocketMsg() end");
        _log.info( "", id + " SocketMsg=\"" + msg + "\"", UConsts.ERRCODE_SOCKETMGR_HANDLERECVMSG_DONE);
    }

    private void log(String msg) {
        _log.info(msg);
    }

/*
    public void handleSocketMsg(String msg) {
        try {
            int msgType = USocketProtocol.getMsgType(msg);
            switch (msgType) {
                case USocketProtocol.MSGTYPE_CODE_EQPSTATUS:
                    handleSocketMsgEqpStatus(USocketProtocol.extractBody(msg));
                    break;
                case USocketProtocol.MSGTYPE_CODE_FTPDONE:
                    handleSocketMsgFTPDone(USocketProtocol.extractBody(msg));
                    break;
                case USocketProtocol.MSGTYPE_CODE_FTPRETRY:

                    //handleSocketMsgFTPRetry(USocketProtocol.extractBody(msg));
                    break;
                case USocketProtocol.MSGTYPE_CODE_SMSRECV:
                    handleSocketMsgSMSRecv(USocketProtocol.extractBody(msg));
                    break;
                default:
                    break;
            }
        }
        catch (ClassNotFoundException ex) {
        }
        catch (SQLException ex) {
        }
    }

    private void handleSocketMsgEqpStatus(String msgBody) throws ClassNotFoundException, SQLException {
        // put Eqpt status into send buffer
        Vector eqpStatusVector = new Vector();
        umhinterface.UMH.EqptStatus eqpStatus = new umhinterface.UMH.EqptStatus();
        eqpStatus.DetDateTime = System.currentTimeMillis();

        // currently only the eqp status of staging server will be sent via socket
        eqpStatus.EqptCode = UConfigs.getEqpStatusCodeStaging();
        StringTokenizer tokens = new StringTokenizer(msgBody, UConfigs.getEqpStatusScktMsgKeyStaging() + "=");
        if (tokens.countTokens() > 0) {
            String status = tokens.nextToken();
            if (status.compareTo(UConfigs.getEqpStatusScktMsgValueUp()) == 0) {
                eqpStatus.Status = true;
                _locator.bufferManager.getDBBufferOutEqpStatus().put(eqpStatusVector);
                // TODO: To inform OIE???
                //_locator.corbaManager.corbaClientOIE.UO_Stagging_Server_Status(true);
            }
            else if (status.compareTo(UConfigs.getEqpStatusScktMsgValueDown()) == 0) {
                eqpStatus.Status = false;
                _locator.bufferManager.getDBBufferOutEqpStatus().put(eqpStatusVector);
                // TODO: to inform OIE???
                //_locator.corbaManager.corbaClientOIE.UO_Stagging_Server_Status(false);
            }
        }
    }

    private void handleSocketMsgFTPDone(String msgBody) {
    }

    private void handleSocketMsgFTPRetry(String msgBody) {
    }

    private void handleSocketMsgSMSRecv(String msgBody) {
    }
*/
}