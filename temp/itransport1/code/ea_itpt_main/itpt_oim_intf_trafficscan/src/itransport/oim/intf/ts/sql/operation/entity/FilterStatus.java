package itransport.oim.intf.ts.sql.operation.entity;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * object relationship mapping <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class FilterStatus {
    private String _paramID;
    private int _paramValue;
    private long _dateTime;
    private String _updatedBy;

    public void setParamID(String id) {
        this._paramID = id;
    }

    public String getParamID() {
        return this._paramID;
    }

    public void setParamValue(int value) {
        this._paramValue = value;
    }

    public int getParamValue() {
        return this._paramValue;
    }

    public void setDateTime(long time) {
        this._dateTime = time;
    }

    public long getDateTime() {
        return this._dateTime;
    }

    public void setUpdatedBy(String updated) {
        this._updatedBy = updated;
    }

    public String getUpdateBy() {
        return this._updatedBy;
    }

    public String toString() {
        String result = null;
        result = "PARAM_ID = " + _paramID + ", PARAM_VALUE = " + _paramValue +
            ", DATE_TIME = " + _dateTime + ", UPDATED_BY = " + _updatedBy;
        return result;
    }
}