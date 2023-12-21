package umh.motion.xml;

public class XMLTableStructure {
	private String name;
	private String type;
	private String format;
	private String overridesql;
	private String sql;
	private String sqlhint;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}

	public String getOverridesql() {
		return overridesql;
	}

	public void setOverridesql(String overridesql) {
		this.overridesql = overridesql;
	}

	public String getSql() {
		return sql;
	}

	public void setSql(String sql) {
		this.sql = sql;
	}

	public String getSqlhint() {
		return sqlhint;
	}

	public void setSqlhint(String sqlhint) {
		this.sqlhint = sqlhint;
	}
}
