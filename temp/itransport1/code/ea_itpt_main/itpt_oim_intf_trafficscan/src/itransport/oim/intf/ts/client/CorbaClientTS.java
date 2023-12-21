package itransport.oim.intf.ts.client;

import itransport.library.common.exception.ServiceLocatorException;
import itransport.oim.intf.ts.LinkManager;
import itransport.oim.intf.ts.common.ServiceLocator;
import itransport.oim.intf.ts.common.exception.LinkManagerException;
import itransport.oim.intf.ts.common.link.Link;
import itransport.oim.intf.ts.util.Constant;
import itransport.oim.intf.ts.util.LogAdapter;

import org.apache.log4j.Logger;
import org.omg.CORBA.OBJECT_NOT_EXIST;

import IT2TS.T_Avalanche;
import IT2TS.sendTSObject;
import TS2IT.T_FilterStatus;

/**
 * <p>Title: CorbaClientTS</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * CorbaClientTS: Corba client object for invoking methods provided by TS</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050913  TMY       Renamed ITTSClient to CorbaClientTS
 * 1.1        20050913  TMY       Added description to class
 * 1.1        20050913  TMY       Throw ServiceLocatorException if exception is encountered when executing ServiceLocator.getSendTSObject()
 */

public class CorbaClientTS {
    private static Logger log = Logger.getLogger(CorbaClientTS.class);

    private ServiceLocator _locator = null;
    private final static String METHOD_DIR_IT_TS = "IT->TS: ";
    private Link _link = null;

    public CorbaClientTS() {
        _locator = ServiceLocator.getInstance();
    }

    /**
     * push filter status to TrafficScan side, invoke the sendTSObject's method <p>
     * boolean setAvalanche (in IT2TS.T_Avalanche avalanche);
     *
     * @param filter T_FilterStatus
     * @return boolean
     * @exception Exception
     */
    public boolean push(T_FilterStatus filter) throws Exception {
        log.debug("Convert T_FilterStatus to T_Avalanche Start." + LogAdapter.obj2Str(filter, false));
        sendTSObject clientTS = _locator.getSendTSObject();
        T_Avalanche avalanche = new T_Avalanche(filter.sendingDate, filter.classID,
                                                filter.instanceID,
                                                filter.attributeCode,
                                                filter.filterValue);
        log.debug("Convert T_FilterStatus to T_Avalanche End." + LogAdapter.obj2Str(avalanche, false));

        try {
            log.info(METHOD_DIR_IT_TS + "setAvalanche() Start." + LogAdapter.obj2Str(avalanche, false));
            boolean result = clientTS.setAvalanche(avalanche);
            log.info(METHOD_DIR_IT_TS + "setAvalanche() End. RET=" + result);
            return result;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_IT_TS + "setAvalanche() Error.", ex);
            this.errorHandler();
            throw new OBJECT_NOT_EXIST();
        }
    }

    /**
     * ping TrafficScan Corba Server, invoke the sendTSObject's method <P>
     * boolean sendPing();
     *
     * @return boolean
     * @exception Exception
     */
    public boolean ping() throws Exception {
        try {
            log.info(METHOD_DIR_IT_TS + "sendPing() Start.");
            sendTSObject clientTS = _locator.getSendTSObject();
            boolean result = clientTS.sendPing();
            log.info(METHOD_DIR_IT_TS + "sendPing() End. RET=" + result);
            return result;
        }
        catch (Exception ex) {
            log.error(METHOD_DIR_IT_TS + "sendPing() Error", ex);

            // [20050913] TMY: throw ServiceLocatorException if exception is encountered when executing ServiceLocator.getSendTSObject()
            if (ex instanceof ServiceLocatorException)
                throw ex;

            this.errorHandler();
            throw new OBJECT_NOT_EXIST();
        }
    }

    /**
     * when a corba exception is catched, this method will be invoked to <p>
     * set the IT_TS_Link down and restart the link
     * */
    public void errorHandler() {
        try {
            _link = LinkManager.getInstance().getLink(Constant.IT_TS_LINK);
            _link.setLinkStatus(false);
        }
        catch (LinkManagerException ex) {
        }
    }
}