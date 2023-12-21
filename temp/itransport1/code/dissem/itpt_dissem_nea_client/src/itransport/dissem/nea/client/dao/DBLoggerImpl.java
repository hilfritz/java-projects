package itransport.dissem.nea.client.dao;

import org.apache.log4j.Logger;

import itransport.dao.util.DBLogger;

public class DBLoggerImpl extends DBLogger {
	
	private Logger log;

	public DBLoggerImpl(Class<?> clazz) {
		super(clazz);
		log = Logger.getLogger(clazz);
	}

	@Override
	public void debug(String msg) {
		log.debug(msg);
	}

	@Override
	public void info(String msg) {
		log.info(msg);
	}

	@Override
	public void warn(String msg) {
		log.warn(msg);
	}

	@Override
	public void warn(String msg, Throwable e) {
		log.warn(msg, e);
	}

	@Override
	public void error(String msg) {
		log.error(msg);
	}

	@Override
	public void error(String msg, Throwable e) {
		log.error(msg, e);
	}

}
