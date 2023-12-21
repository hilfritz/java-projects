package itransport.oim.intf.ts.gui;

import itransport.library.util.DateUtil;
import itransport.oim.intf.ts.sql.operation.entity.FilterStatus;

import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.table.AbstractTableModel;

/**
 * <p>Title: GUITableModelFilterStatus</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>GUITableModelFilterStatus: User-defined table model for filter status<p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.3
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed MyDataTableModel to GUITableModelFilterStatus
 * 1.1        20050920  TMY       Added description to class
 * 1.2        20051111  TMY       Temporarily disable the validation of the attribute value set by the user (to allow the sending of invalid attribute value to TrafficScan during ISAT)
 * 1.3        20051124  TMY       Re-enable the validation of the attribute value set by the user
 */

public class GUITableModelFilterStatus
    extends AbstractTableModel {
    private final static String COLUMN_PARAM_ID = "Param ID";
    private final static String COLUMN_PARAM_VALUE = "Param Value";
    private final static String COLUMN_DATE_TIME = "Date";
    private final static String COLUMN_UPDATED_BY = "Updated By";
    private final static String DATE_FORMAT = "dd/MM/yyyy HH:mm:ss";
    private final Map changed = new Hashtable();
    private final Map copy = new Hashtable();
    private JButton button;
    private GUIMainFrame frame;

    private final String[] columnNames = {
        COLUMN_PARAM_ID, COLUMN_PARAM_VALUE,
        COLUMN_DATE_TIME, COLUMN_UPDATED_BY};

    private List list = null;
    private Object[][] data;

    public GUITableModelFilterStatus(List list, JButton button, GUIMainFrame frame) {
        this.list = list;
        fillInData(list);
        this.button = button;
        this.frame = frame;
    }

    /**
     * get changed records
     *
     * @return Map
     * */
    public Map getChanged() {
        return changed;
    }

    /**
     * fill data into Object[][] and Map
     *
     * @param list List
     * */
    private void fillInData(List list) {
        data = new Object[list.size()][4];
        int i = 0;
        FilterStatus filter = null;
        for (Iterator it = list.iterator(); it.hasNext(); ) {
            filter = (FilterStatus) it.next();
            //fill in data to array
            data[i][0] = filter.getParamID();
            data[i][1] = new Integer(filter.getParamValue());
            data[i][2] = DateUtil.format(new Date(filter.getDateTime()), DATE_FORMAT);
            data[i][3] = filter.getUpdateBy();

            //fill in data to map
            copy.put(filter.getParamID(), filter);
            i++;
        }
    }

    /**
     * check whether it is not changed
     *
     * @param paramID String
     * @param paramValue int
     * @return boolean
     * */
    private boolean isParamValueModified(String paramID, int paramValue) {
        FilterStatus filter = (FilterStatus) copy.get(paramID);
        return (paramValue != filter.getParamValue());
    }

    public int getColumnCount() {
        return columnNames.length;
    }

    public int getRowCount() {
        return data.length;
    }

    public Object getValueAt(int row, int col) {
        return data[row][col];
    }

    public String getColumnName(int column) {
        return columnNames[column];
    }

    public Class getColumnClass(int col) {
        return getValueAt(0, col).getClass();
    }

    public boolean isCellEditable(int row, int col) {
        return (col == 1);
    }

    /**
     * any changes happened then will put the changed row into vector
     *
     * @param newValue Object
     * @param row int
     * @param column int
     * */
    // [20051111] TMY: Temporarily disable the validation of the atribute value set by the user (to allow the sending of invalid attribute value to TrafficScan during ISAT)
    // [20051124] TMY: Re-enable the validation of the attribute value set by the user
    public void setValueAt(Object newValue, int row, int column) {
        /* get previous filter configuration */
        String paramID = data[row][0].toString();
        FilterStatus oldFilter = (FilterStatus) copy.get(paramID);

        String oldValue = (data[row][column]).toString();
        GUIUtil.getLogger().debug("New filter configuration for " + paramID + ". Row=" + row + ", Column=" + column + ", Old value=" + oldValue + ", New value=" + newValue);

        data[row][column] = newValue;
        //this.fireTableCellUpdated(row, column);

        /*check whether the changed paramValue is 0 or 1,
          if not, popup a warning message, restore old paramValue and return*/
        int paramValue = Integer.parseInt(data[row][1].toString());
        if ( (paramValue != GUIUtil.ATTRIBUTE_CODE_FILTER) &&
            (paramValue != GUIUtil.ATTRIBUTE_CODE_NONFILTER)) {
           GUIUtil.getLogger().debug("Invalid filter paramValue. paramValue=" + paramValue);
           frame.popup(GUIUtil.INVALID_VALUE_CODE);
           data[row][1] = new Integer(oldFilter.getParamValue());
           return;
        }

        /*check whether the paramValue has been changed, if yes then put the whole object
          into hashtable changed*/
        if (this.isParamValueModified(paramID, paramValue)) {
            FilterStatus status = new FilterStatus();
            status.setParamID(data[row][0].toString());
            status.setParamValue(Integer.parseInt(data[row][1].toString()));
            //status.setDateTime(filter.getDateTime());
            status.setDateTime(System.currentTimeMillis());
            status.setUpdatedBy(data[row][3].toString());
            changed.put(paramID, status);
            GUIUtil.getLogger().info("Filter configuration for " + paramID + " modified. " + status.toString());
        }
        else {
            changed.remove(paramID); // if not changed then remove the object from map

            /* only changed records is bigger than 0, the button will be enabled */
        }
        if (changed.size() > 0) {
            button.setEnabled(true);
        }
        else {
            button.setEnabled(false);
        }
    }
}