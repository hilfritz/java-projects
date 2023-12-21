package itransport.oim.oie.util.sys;

public class SystemSettings {
	@Override
	public String toString() {
		return "SystemSettings [paramName=" + paramName + ", paramDesc=" + paramDesc + ", system=" + system
				+ ", paramValue=" + paramValue + "]";
	}

	public String paramName;
	public String paramDesc;
	public String system;
	public String paramValue;

	public SystemSettings(String paramName, String paramDesc, String system, String paramValue) {
		super();
		this.paramName = paramName;
		this.paramDesc = paramDesc;
		this.system = system;
		this.paramValue = paramValue;
	}

}
