package umh.motion.dao.vo;

import java.util.HashMap;
import java.util.Map;

public class FailureClassVO extends DBVO {
	private String columnDescName;
	private String columnDescValue;
	private String siteId;

	private Map childs = new HashMap();

	public String getColumnDescName() {
		return columnDescName;
	}

	public void setColumnDescName(final String columnDescName) {
		this.columnDescName = columnDescName;
	}

	public String getDescValue() {
		return columnDescValue;
	}

	public void setDescValue(final String columnDescValue) {
		this.columnDescValue = columnDescValue;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public final Map getChilds() {
		return childs;
	}

	public void setChilds(final Map childs) {
		this.childs = childs;
	}
}
