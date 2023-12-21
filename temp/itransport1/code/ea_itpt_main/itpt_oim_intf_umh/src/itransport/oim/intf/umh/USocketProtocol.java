package itransport.oim.intf.umh;

import java.util.StringTokenizer;

/**
 * <p>Title: UMH Interface - USocketProtocol</p>
 * <p>Description: Handle packaging and parsing of messages sent via socket connection</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 5.0
 *
 * Version    Date      Author   Remarks
 * -------------------------------------
 * 5.0        20050418  TMY      Concatenate payload segments in getPayload() if msgtype-payload delimiter also appear in payload
 */

public class USocketProtocol {
    // Segment structure of msg:  MsgType|Payload
    private static final int MSGSEG_POS_MSGTYPE = 0;
    private static final int MSGSEG_POS_PAYLOAD = 1;

    // Message types
    public static final String MSGTYPE_STGSVR    = "STAGINGSVR";
//    public static final String MSGTYPE_SMSREPLY  = "SMSREPLY";
    public static final String MSGTYPE_FTPFILE   = "FTPFILE";
    public static final String MSGTYPE_FTPDONE   = "FTPDONE";
    public static final String MSGTYPE_POWERMODE = "POWERMODE";

    public static final String PWRMODE_ACMODE   = "ACMODE";
    public static final String PWRMODE_UPSMODE  = "UPSMODE";
    public static final String PWRMODE_SHUTDOWN = "SHUTDOWN";

    public static final String STGSVR_STATUS_UP   = "UP";
    public static final String STGSVR_STATUS_DOWN = "DOWN";

    public static final String MSGSEG_DELIMITER1   = ":";  // delimiter for SMSREPLY, FTPFILE, FTPDONE
    public static final String MSGSEG_DELIMITER2   = "=";  // delimiter for STAGINGSVR, POWERMODE
    public static final String MSGSUBSEG_DELIMITER = "|";

    private static ULocator _locator = null;

    public USocketProtocol(ULocator locator) {
        _locator = locator;
    }

    private static String[] extractSegments(String msg, String delim) {
        StringTokenizer tokens = new StringTokenizer(msg, delim);
        int cnt = tokens.countTokens();
        String segs[] = new String[cnt];
        if (cnt > 0) {
            for (int i = 0; i < cnt; i++) {
                segs[i] = tokens.nextToken();
            }
        }
        return segs;
    }

    public static String getDelim(String msg) {
        boolean delimFound = false;
        String delim = "";
        String[] segs = extractSegments(msg, MSGSEG_DELIMITER1);
        if ((segs != null) && (segs.length > MSGSEG_POS_MSGTYPE) && validateMsgType(segs[MSGSEG_POS_MSGTYPE])) {
            delimFound = true;
            delim = MSGSEG_DELIMITER1;
        }

        if (!delimFound) {
            segs = extractSegments(msg, MSGSEG_DELIMITER2);
            if ((segs != null) && (segs.length > MSGSEG_POS_MSGTYPE) && validateMsgType(segs[MSGSEG_POS_MSGTYPE])) {
                delimFound = true;
                delim = MSGSEG_DELIMITER2;
            }
        }

        return delim;
    }

    public static String getMsgType(String msg, String delim) {
        String[] segs = extractSegments(msg, delim);
        if ((segs != null) && (segs.length > MSGSEG_POS_MSGTYPE) && (validateMsgType(segs[MSGSEG_POS_MSGTYPE])))
            return segs[MSGSEG_POS_MSGTYPE];
        else
            return "";
    }

    public static String getPayload(String msg, String delim) {
        String[] segs = extractSegments(msg, delim);
        if ((segs != null) && (segs.length > MSGSEG_POS_PAYLOAD) && (validateMsgType(segs[MSGSEG_POS_MSGTYPE]))) {
            // return segs[MSGSEG_POS_PAYLOAD];
            // [20050418] TMY: concatenate payload segments if msgtype-payload delimiter also appear in payload
            if (segs.length > MSGSEG_POS_PAYLOAD + 1) {
                // delimiter character is also used in payload, concatenate affected segments
                String payload = segs[MSGSEG_POS_PAYLOAD];
                for (int i = MSGSEG_POS_PAYLOAD + 1; i < segs.length; i++)
                    payload = payload + delim + segs[i];
                return payload;
            }
            else
                return segs[MSGSEG_POS_PAYLOAD];
        }
        else
            return "";
    }

    public static String[] getPayloadSubSegments(String msg, String delim) {
        String[] segs = extractSegments(msg, delim);
        String[] subSegs = new String[0];
        if ((segs != null) && (segs.length > MSGSEG_POS_PAYLOAD) && (validateMsgType(segs[MSGSEG_POS_MSGTYPE]))) {
            String payload = segs[MSGSEG_POS_PAYLOAD];
            subSegs = getPayloadSubSegments(payload);
        }
        return subSegs;
    }

    public static String[] getPayloadSubSegments(String payload) {
        String[] subSegs = new String[0];
        StringTokenizer tokens = new StringTokenizer(payload, MSGSUBSEG_DELIMITER);
        int subSegCnt = tokens.countTokens();
        if (subSegCnt > 0) {
            subSegs = new String[subSegCnt];
            int i = 0;
            while (tokens.hasMoreTokens() && (i < subSegCnt)) {
                //subSegs[MSGSEG_POS_PAYLOAD + i] = tokens.nextToken();
                subSegs[i] = tokens.nextToken();
                i++;
            }
        }
        return subSegs;
    }

    private static boolean validateMsgType(String msgType) {
        boolean res = false;
        if (msgType.compareToIgnoreCase(MSGTYPE_STGSVR) == 0)
            res = true;
//        else if (msgType.compareToIgnoreCase(MSGTYPE_SMSREPLY) == 0)
//            res = true;
        else if (msgType.compareToIgnoreCase(MSGTYPE_FTPFILE) == 0)
            res = true;
        else if (msgType.compareToIgnoreCase(MSGTYPE_FTPDONE) == 0)
            res = true;
        else if (msgType.compareToIgnoreCase(MSGTYPE_POWERMODE) == 0)
            res = true;
        return res;
    }

/*
    private static String getMsgType(String msgType) {
        if (msgType.compareTo(MSGTYPE_STGSVR) == 0) {
            return MSGTYPE_STGSVR;
        }
        else if (msgType.compareTo(MSGTYPE_SMSREPLY) == 0) {
            return MSGTYPE_SMSREPLY;
        }
        else if (msgType.compareTo(MSGTYPE_FTPFILE) == 0) {
            return MSGTYPE_FTPRETRY;
        }
        else if (msgType.compareTo(MSGTYPE_FTPDONE) == 0) {
            return MSGTYPE_FTPDONE;
        }
        else if (msgType.compareTo(MSGTYPE_POWERMODE) == 0) {
            return MSGTYPE_POWERMODE;
        }
        else
            return "";
    }


    public static void parseMsg(String msg) {
        boolean msgTypeFound = false;
        String[] segs = null;
        String delim = "";
        String payload = "";
        segs = extractSegments(msg, MSGSEG_DELIMITER1, MSGSEG_POS_MSGTYPE);
        if ((segs != null) && (segs.length > 0)) {
            // match message type indicator
            if (getMsgType(segs[MSGSEG_POS_MSGTYPE]).length() > 0) {
                msgTypeFound = true;
                delim = MSGSEG_DELIMITER1;
            }
        }

        if (!msgTypeFound) {
            segs = extractSegments(msg, MSGSEG_DELIMITER2, MSGSEG_POS_MSGTYPE);
            if ((segs != null) && (segs.length > 0)) {
                // match message type indicator
                if (getMsgType(segs[MSGSEG_POS_MSGTYPE]).length() > 0) {
                    msgTypeFound = true;
                    delim = MSGSEG_DELIMITER2;
                }
            }
        }

        if (msgTypeFound) {
            // reconstruct payload if it was accidentally tokenized
            payload = segs[MSGSEG_POS_PAYLOAD];
            int payloadSegCnt = segs.length - MSGSEG_POS_PAYLOAD;
            int i = 1;
            while (i < payloadSegCnt) {
                payload = payload + delim + segs[MSGSEG_POS_PAYLOAD + i];
                i++;
            }

            if (segs[MSGSEG_POS_MSGTYPE].compareTo(MSGTYPE_STGSVR) == 0) {
                if (payload.compareToIgnoreCase(STGSVR_STATUS_UP) == 0)
                    _locator.eventDrivenTaskManager.handleStgSvrStatus(true);
                else if (payload.compareToIgnoreCase(STGSVR_STATUS_DOWN) == 0)
                    _locator.eventDrivenTaskManager.handleStgSvrStatus(false);
            }
            else if (segs[MSGSEG_POS_MSGTYPE].compareTo(MSGTYPE_SMSREPLY) == 0) {
                _locator.eventDrivenTaskManager.handleSMSReply(payload);
            }
            else if (segs[MSGSEG_POS_MSGTYPE].compareTo(MSGTYPE_FTPFILE) == 0) {
                // usused by UMHIntf
            }
            else if (segs[MSGSEG_POS_MSGTYPE].compareTo(MSGTYPE_FTPDONE) == 0) {
                _locator.eventDrivenTaskManager.handleFTPDone(payload);
            }
            else if (segs[MSGSEG_POS_MSGTYPE].compareTo(MSGTYPE_POWERMODE) == 0) {
                if (payload.compareToIgnoreCase(PWRMODE_ACMODE) == 0)
                    _locator.eventDrivenTaskManager.handlePowerMode(UConsts.POWERMODE_AC);
                else if (payload.compareToIgnoreCase(PWRMODE_UPSMODE) == 0)
                    _locator.eventDrivenTaskManager.handlePowerMode(UConsts.POWERMODE_UPS);
                else if (payload.compareToIgnoreCase(PWRMODE_SHUTDOWN) == 0)
                    _locator.eventDrivenTaskManager.handlePowerMode(UConsts.POWERMODE_SHUTDOWN);
            }
        }
    }
*/
}