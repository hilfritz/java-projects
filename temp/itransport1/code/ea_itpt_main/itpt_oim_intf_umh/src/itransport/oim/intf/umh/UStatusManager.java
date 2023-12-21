package itransport.oim.intf.umh;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * <p>Title: UMH Interface - UStatusManager</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.3
 */

public class UStatusManager {
    private static final UStatusContainer_Eqpt _statusContainerEqpt = new UStatusContainer_Eqpt();
    private static final UStatusContainer_Link _statusContainerLink = new UStatusContainer_Link();
    private static UStatusManager _instance = null;

    private UStatusManager() {
    }

    public synchronized static UStatusManager getInstance() {
        if (_instance == null)
            _instance = new UStatusManager();
        return _instance;
    }

    public synchronized void initEqptCode() {
        Properties props = new Properties();
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASINTLINK, UConfigs.getEqpStatusCodeEMASIntLink());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASEXTLINK, UConfigs.getEqpStatusCodeEMASExtLink());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDEINTLINK, UConfigs.getEqpStatusCodeGLIDEIntLink());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDEEXTLINK, UConfigs.getEqpStatusCodeGLIDEExtLink());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_EMASLINK, UConfigs.getEqpStatusCodeEMASLink());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_GLIDELINK, UConfigs.getEqpStatusCodeGLIDELink());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_SMSSERVICE, UConfigs.getEqpStatusCodeSMSService());
        props.setProperty(UConsts.PROPKEY_EQPSTATUS_CODE_STAGING, UConfigs.getEqpStatusCodeStaging());
        _statusContainerEqpt.initEqptCode(props);
    }

    public synchronized void setLastSentStatus(String[] eqptCodes, boolean[] status) {
        HashMap map = new HashMap();
        for (int i = 0; i < eqptCodes.length; i++) {
            map.put(eqptCodes[i], Boolean.valueOf(status[i]));
        }
        _statusContainerEqpt.updateLastSentStatus(map);
    }

    public synchronized void setLastSentStatus(Map map) {
        _statusContainerEqpt.updateLastSentStatus(map);
    }

    public synchronized void setEqptStatus(String[] eqptCodes, boolean[] status) {
        HashMap map = new HashMap();
        for (int i = 0; i < eqptCodes.length; i++) {
            map.put(eqptCodes[i], Boolean.valueOf(status[i]));
        }
        _statusContainerEqpt.updateStatus(map);
    }

    public synchronized void setEqptStatus(Map map) {
        _statusContainerEqpt.updateStatus(map);
    }

    public synchronized TriState getEqptStatus(String eqpCode) {
        return _statusContainerEqpt.getStatus(eqpCode);
    }

    public synchronized void setLinkStatusInt(boolean status) {
        _statusContainerLink.setLinkStatusInt(status);
    }

    public synchronized void setLinkStatusExt(boolean status) {
        _statusContainerLink.setLinkStatusExt(status);
    }

    public synchronized void setLoginStatusUMH(boolean status) {
        _statusContainerLink.setLoginStatusUMH(status);
    }

    public synchronized void setLoginStatusITPT(boolean status) {
        _statusContainerLink.setLoginStatusITPT(status);
    }

    public synchronized boolean getLinkStatusInt() {
        return _statusContainerLink.getLinkStatusInt();
    }

    public synchronized boolean getLinkStatusExt() {
        return _statusContainerLink.getLinkStatusExt();
    }

    public synchronized boolean getLoginStatusUMH() {
        return _statusContainerLink.getLoginStatusUMH();
    }

    public synchronized boolean getLoginStatusITPT() {
        return _statusContainerLink.getLoginStatusITPT();
    }

    public synchronized void resetInitEqptStatusSending() {
        _statusContainerEqpt.resetInitStatusSending();
    }

    public synchronized void startThreadSendStgSvrDownStatus() {
        _statusContainerEqpt.startThreadSendStgSvrStatus();
    }
}