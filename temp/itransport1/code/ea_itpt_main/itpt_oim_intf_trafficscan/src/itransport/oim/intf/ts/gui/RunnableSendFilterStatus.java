package itransport.oim.intf.ts.gui;

import itransport.library.util.AbstractRunnable;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.LogAdapter;
import TS2IT.T_FilterStatus;

/**
 * <p>Title: RunnableSendFilterStatus</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * RunnableSendFilterStatus: Runnable interface for sending filter status to TS Intf <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class RunnableSendFilterStatus
    extends AbstractRunnable {
    private static final String CLASSNAME = "[RunnableSendFilterStatus] ";
    private long _sleepTime = 30000L;
    private T_FilterStatus _filterStatus = null;
    private final static String METHOD_DIR_GUI_IT = "GUI->IT : ";

    public RunnableSendFilterStatus(T_FilterStatus status) {
        this._filterStatus = status;

        if (_filterStatus.filterValue == GUIUtil.ATTRIBUTE_CODE_FILTER) {
            _filterStatus.filterValue = GUIUtil.SIMULATE_FILTER;
        } else if (_filterStatus.filterValue == GUIUtil.ATTRIBUTE_CODE_NONFILTER) {
            _filterStatus.filterValue = GUIUtil.SIMULATE_NONFILTER;
        }
    }

    public void run() {
        GUIUtil.getLogger().info(CLASSNAME + "Thread Start.");

        boolean sendFilterStatusRes = false;
        String filterStatusContent = LogAdapter.obj2Str(_filterStatus, false);

        mainLoop:
        while (true) {
            try {
                GUIUtil.getLogger().info(CLASSNAME + METHOD_DIR_GUI_IT + "sendFilterStatus() Start. " + filterStatusContent);
                sendFilterStatusRes = GUIUtil.getCorbaClientTSIntf().sendFilterStatus(_filterStatus);
                GUIUtil.getLogger().info(CLASSNAME + METHOD_DIR_GUI_IT + "sendFilterStatus() End. RET=" + sendFilterStatusRes);

                if (sendFilterStatusRes) {
                    break mainLoop;
                }
                else {
                    GUIUtil.getLogger().info(CLASSNAME + "To retry sendFilterStatus() later.");
                }
            }
            catch (Exception ex) {
                GUIUtil.getLogger().error(CLASSNAME + METHOD_DIR_GUI_IT + "sendFilterStatus() Error. ", ex);
                BeanFactory.destroyNamingServiceTS(); //destroy TS Naming Service
            }

            try {
                Thread.sleep(_sleepTime);
            }
            catch (InterruptedException interrupted) {
                GUIUtil.getLogger().warn(CLASSNAME + "Sleep interrupted.");
            }
        }
        GUIUtil.getLogger().info(CLASSNAME + "Thread End.");
    }
}