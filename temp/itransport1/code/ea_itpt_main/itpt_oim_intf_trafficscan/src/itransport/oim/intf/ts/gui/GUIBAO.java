package itransport.oim.intf.ts.gui;

import itransport.oim.intf.ts.sql.operation.DAOTSIFilterConfig;
import itransport.oim.intf.ts.sql.operation.IDAOTSIFilterConfig;
import itransport.oim.intf.ts.sql.operation.entity.FilterConfig;
import itransport.oim.intf.ts.sql.operation.entity.FilterStatus;
import itransport.oim.intf.ts.util.BeanFactory;
import itransport.oim.intf.ts.util.LogAdapter;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JTable;

import IT2TS.T_Avalanche;
import IT2TS.sendTSObject;
import TS2IT.T_FilterStatus;

/**
 * <p>Title: GUIBAO</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>GUIBAO: TS Intf user interface business logic object</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Added description to class
 */

public class GUIBAO {
    private static final String CLASSNAME = "[GUIBAO] ";
    private final static String METHOD_DIRECTION = "IT->TS: ";
    private final static String UPD_BY_ITPT = "itransport";
    private final static IDAOTSIFilterConfig _daoTSIFilterConfig = new DAOTSIFilterConfig();

    /**
     * refresh data table based on the criteria passed in <p>
     * put refreshed data into JTable passed in <p>
     *
     * @param criteria String
     * @param table JTable
     * @param button JButton
     * @param frame ITTSMainFrame
     * */
    public void refresh(String criteria, JTable table, JButton button, GUIMainFrame frame) {
        if ((criteria == null) || (criteria.length() == 0))
            GUIUtil.getLogger().info(CLASSNAME + "Refresh GUI Start. Display all filter status.");
        else
            GUIUtil.getLogger().info(CLASSNAME + "Refresh GUI Start. Search criteria: " + criteria);

        try {
            this.doSearch(criteria, table, button, frame);
            GUIUtil.getLogger().info(CLASSNAME + "Refresh GUI End.");
        }
        catch (Exception ex) {
            GUIUtil.getLogger().error(CLASSNAME + "Refresh GUI Error.", ex);
        }
    }

    /**
     * push Filter Status to TrafficScan Side
     *
     * @param table JTable
     * @return boolean
     * @exception Exception
     * */
    public boolean update(JTable table) throws Exception {
        boolean setAvalancheRes = false;
        GUITableModelFilterStatus model = (GUITableModelFilterStatus) table.getModel();
        Map map = model.getChanged();
        Iterator iterator = map.values().iterator();
        if (map.size() == 0) {
            return true;
        }

        GUIUtil.getLogger().info(CLASSNAME + "Update filter status Start. " + map.toString());
        sendTSObject corbaClientTS = null;
        try {
            corbaClientTS = GUIUtil.getCorbaClientTS();
        }
        catch (Exception ex) {
            GUIUtil.getLogger().error(CLASSNAME + "Update filter status Error. Error getting CorbaClientTS.", ex);
            BeanFactory.destroyNamingServiceTS(); //destroy TS naming service
            map.clear();
            throw new org.omg.CORBA.OBJECT_NOT_EXIST();
        }

        while (iterator.hasNext()) {
            FilterStatus filter = (FilterStatus) iterator.next();
            T_Avalanche avalanche = GUIUtil.convertToTSIT(filter);

            GUIUtil.getLogger().info(CLASSNAME + METHOD_DIRECTION + "setAvalanche() Start. " + LogAdapter.obj2Str(avalanche, false));
            try {
                setAvalancheRes = corbaClientTS.setAvalanche(avalanche);
                GUIUtil.getLogger().info(CLASSNAME + METHOD_DIRECTION + "setAvalanche() End. RET=" + setAvalancheRes);

                /* update database if setAvalanche() is successful */
                if (setAvalancheRes) {
                    T_FilterStatus status = GUIUtil.convertToITTS(filter);

                    //update database
                    FilterConfig config = new FilterConfig();
                    config.setFilterStatus(status);
                    config.setUpdatedBy(UPD_BY_ITPT);
                    _daoTSIFilterConfig.update(config, filter.getParamID());
                    GUIUtil.getLogger().info(CLASSNAME + "Filter status saved to database. " + LogAdapter.obj2Str(status, false));

                    //raise a thread to send updated filter status to TS Interface
                    new Thread(new RunnableSendFilterStatus(status)).start();
                }
                else {
                    map.clear();
                    return false;
                }
            }
            catch (Exception ex) {
                BeanFactory.destroyNamingServiceTS(); //destroy TS Naming Service
                map.clear();
                GUIUtil.getLogger().error(CLASSNAME + METHOD_DIRECTION + "setAvalanche() Error.", ex);
                throw new org.omg.CORBA.OBJECT_NOT_EXIST();
            }
        }

        GUIUtil.getLogger().info(CLASSNAME + "Update filter status End.");
        map.clear();
        return true;
    }

    /**
     * retrieve data from database and generate a new table model for JTable passed in
     *
     * @param criteria String
     * @param table JTable
     * @param button JButton
     * @param frame ITTSMainFrame
     * */
    public void search(String criteria, JTable table,
                       JButton button, GUIMainFrame frame) {
        GUIUtil.getLogger().info(CLASSNAME + "Search filter status Start. Search criteria: " + criteria);
        try {
            doSearch(criteria, table, button, frame);
            GUIUtil.getLogger().info(CLASSNAME + "Search filter status End.");
        }
        catch (Exception ex) {
            GUIUtil.getLogger().error(CLASSNAME + "Search filter status Error.", ex);
        }
    }


    /**
     * generic method for refreshing the GUI (retrieve filter status setting from database & set new JTable model).
     * filtered results will be displayed if search criteria is specified.
     * all filter status setting in database will be displayed if no search criteria is specified.
     *
     * @param criteria
     * @param table
     * @param button
     * @param frame
     * @throws Exception
     */
    private void doSearch(String criteria, JTable table,
                       JButton button, GUIMainFrame frame) throws Exception {
        List list = null;

        /* query database based on the specified search criteria */
        try {
            list = _daoTSIFilterConfig.query(criteria);
        }
        catch (Exception ex) {
            GUIUtil.getLogger().warn(CLASSNAME + "Query database Error.");
            throw ex;
        }

        /* update the GUI based on the query results */
        try {
            GUITableModelFilterStatus model = new GUITableModelFilterStatus(list, button, frame);
            model.getChanged().clear(); // clear changed map
            table.setModel(model);
            button.setEnabled(false); // disable button
            /*if(list.size() > 0)
              button.setEnabled(true);
                   else
              button.setEnabled(false);*/
        }
        catch (Exception ex) {
            GUIUtil.getLogger().warn(CLASSNAME + "Set JTable model Error.");
            throw ex;
        }
    }
}

/*
class Message2TSInterface
    extends AbstractRunnable {
    public void run() {}
}
*/