package itransport.tem.ruleengine.db;

import java.sql.SQLException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;

public abstract class TEMDbObject extends IlrDbObject {
	private static final Log LOG = LogFactory.getLog(TEMDbObject.class);

	protected static final int HASHCODE_PRIME = 31;
	protected static final int HASHCODE_SALT1 = 1231;
	protected static final int HASHCODE_SALT2 = 1237;

	private static boolean isDatabaseActivated = true;

	/**
	 * FOR TEST ONLY
	 * 
	 * @param isDatabaseActivated
	 *            the isDatabaseActivated to set
	 */
	protected static final void setDatabaseActivated(final boolean isDatabaseActivated) {
		TEMDbObject.isDatabaseActivated = isDatabaseActivated;
	}

	protected TEMDbObject(final IlrDbDataSource arg0) {
		super(arg0);
	}

	public final void notifyUpdateIlr(final int column, final boolean arg1, final boolean arg2) {
		if (!isDatabaseActivated) {
			LOG.debug("No notification of update to ILog. Database is deactivated");
			return;
		}
		try {
			super.notifyUpdate(column, arg1, arg2);
		} catch (final SQLException sqle) {
			LOG.error("Error while notifying update to ILog", sqle);
		}
	}

	/**
	 * Be default do nothing.
	 */
	public void resetRelations() throws SQLException {
		// empty by default
	}

}
