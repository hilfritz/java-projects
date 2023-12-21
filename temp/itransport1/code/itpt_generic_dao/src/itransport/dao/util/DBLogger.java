package itransport.dao.util;

public abstract class DBLogger {
	@SuppressWarnings("unused")
	private String appenderName;
	public DBLogger(String appenderName){
		this.appenderName = appenderName;
	}
	public DBLogger(Class<?> clazz){
		this(clazz.toString());
	}
	public abstract void debug(String msg);
	public abstract void info(String msg);
	public abstract void warn(String msg);
	public abstract void warn(String msg, Throwable e);
	public abstract void error(String msg);
	public abstract void error(String msg, Throwable e);
}
