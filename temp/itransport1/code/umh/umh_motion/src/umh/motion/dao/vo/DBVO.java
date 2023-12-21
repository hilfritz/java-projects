package umh.motion.dao.vo;

public class DBVO {
	private String columnName;
	private String columnValue;

	public DBVO() {
	}

	public DBVO(String columnName, String columnValue) {
		setColumnName(columnName);
		setValue(columnValue);
	}

	public final String getColumnName() {
		return columnName;
	}

	public void setColumnName(final String columnName) {
		this.columnName = columnName;
	}

	public final String getValue() {
		return columnValue;
	}

	public void setValue(final String value) {
		this.columnValue = value;
	}
}
