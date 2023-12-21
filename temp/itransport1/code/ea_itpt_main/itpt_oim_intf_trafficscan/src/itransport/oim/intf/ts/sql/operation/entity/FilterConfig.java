package itransport.oim.intf.ts.sql.operation.entity;

import TS2IT.T_FilterStatus;

/**
 * <p>Title: </p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * entity object <p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class FilterConfig {
    private T_FilterStatus _filterStatus = null;
    private String _updatedBy = "TrafficScan";

    public void setFilterStatus(T_FilterStatus filter) {
        this._filterStatus = filter;
    }

    public T_FilterStatus getFilterStatus() {
        return this._filterStatus;
    }

    public void setUpdatedBy(String updatedBy) {
        this._updatedBy = updatedBy;
    }

    public String getUpdatedBy() {
        return this._updatedBy;
    }
}