package itransport.oim.intf.umh;

import java.util.Map;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.2
 */

public class UStatusContainer_Link extends UStatusContainer {
    private static final String linkStatusCode_int = "int";
    private static final String linkStatusCode_ext = "ext";
    private static final String loginStatusUMH     = "loginUMH"; // flag for indicating whether UMH has logged in to itpt
    private static final String loginStatusITPT    = "loginITPT"; // flag for indicating whether itpt has logged in to UMH

    public UStatusContainer_Link() {
    }

    protected synchronized TriState getLinkStatus(String statusCode) {
        Object value = null;
        try {
            value = super.getValue(statusCode);
        }
        catch (KeyNotFoundException ex) {
            // expected exception when key is not found in hashtable, i.e. when the status has not been updated prior to this
        }
        catch (Exception ex) {
            _log.warn( "", ex.toString(), 0);
            _log.exception(ex);
        }
        return (value != null) ? (((Boolean) value).booleanValue() ? TriState.TRUE : TriState.FALSE) : TriState.UNDEFINED;
    }

    public synchronized boolean getLinkStatusInt() {
        TriState state = getLinkStatus(linkStatusCode_int);
        return TriState.isTrue(state) ? true : false;
    }

    public synchronized boolean getLinkStatusExt() {
        TriState state = getLinkStatus(linkStatusCode_ext);
        return TriState.isTrue(state) ? true : false;
    }

    public synchronized boolean getLoginStatusUMH() {
        TriState state = getLinkStatus(loginStatusUMH);
        return TriState.isTrue(state) ? true : false;
    }

    public synchronized boolean getLoginStatusITPT() {
        TriState state = getLinkStatus(loginStatusITPT);
        return TriState.isTrue(state) ? true : false;
    }

    protected synchronized void updateStatus(String key, boolean status) {
        _hashtable.put(key, Boolean.valueOf(status));
    }

    protected synchronized void updateStatus(Map map) {
        _hashtable.putAll(map);
    }

    public synchronized void setLinkStatusInt(boolean status) {
        updateStatus(linkStatusCode_int, status);
    }

    public synchronized void setLinkStatusExt(boolean status) {
        updateStatus(linkStatusCode_ext, status);
    }

    public synchronized void setLoginStatusUMH(boolean status) {
        updateStatus(loginStatusUMH, status);
    }

    public synchronized void setLoginStatusITPT(boolean status) {
        updateStatus(loginStatusITPT, status);
    }

    protected void handleStatus(StatusHolder[] statusHolders) {
    }

//    public static void main(String[] args) {
//    }
}