package itransport.tem.ruleengine.db;

import java.sql.SQLException;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.TEMPlan;
import itransport.tem.common.glide.CLLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.db.DBConnect;
import itransport.tem.utils.TEMPpty;

public class SimulatingLockPlan {
	private static final Log LOG = LogFactory.getLog(SimulatingLockPlan.class);

	private TEMPlan plan;
	private DBConnect dbconnect;

	// private boolean firstActiveSPPlan;
	private final String jdbcDriver;
	private final String dbURL;
	private final String dbUser;
	private final String dbPassword;

	public SimulatingLockPlan(final TEMPlan plan) {
		this.plan = plan;
		this.jdbcDriver = TEMPpty.jdbcDriver;
		this.dbURL = TEMPpty.dbURLTest;
		this.dbUser = TEMPpty.dbUserTest;
		this.dbPassword = TEMPpty.dbPasswordTest;
	}

	public SimulatingLockPlan() {
		this.jdbcDriver = TEMPpty.jdbcDriver;
		this.dbURL = TEMPpty.dbURLTest;
		this.dbUser = TEMPpty.dbUserTest;
		this.dbPassword = TEMPpty.dbPasswordTest;
	}

	public final void lockPlan() {

		try {

			if (TEMPpty.glideSimuOn) {
				final Vector spLock = this.plan.getSPLocks();
				for (int i = 0; i < spLock.size(); ++i) {
					final String id = ((SPLock) spLock.elementAt(i)).getEqtSiteID();
					final int spPlan = ((SPLock) spLock.elementAt(i)).getSpNo();
					dbProcess(String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET SPLIT_PLAN_NO = '")
							.append(spPlan).append("' WHERE SITE_ID='").append(id).append("'")));
				}

				final Vector clLock = this.plan.getCLLocks();
				for (int i = 0; i < clLock.size(); ++i) {
					final String id = ((CLLock) clLock.elementAt(i)).getEqtSiteID();
					final int clLength = ((CLLock) clLock.elementAt(i)).getClLength();
					dbProcess(String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET CYCLE_TIME = '").append(
							clLength).append("' WHERE SITE_ID='").append(id).append("'")));
				}
			}

		} finally {
			try {
				if (this.dbconnect != null) {
					this.dbconnect.dbClose();
				}
			} catch (final SQLException sqle) {
				LOG.error("SimulatingLockPlan.lockPlan(): Exception caught while closing: " + sqle.getMessage(), sqle);
			}
		}
	}

	public final void setLockStatus(final int siteID, final int status) {
		final String query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET CTL_MODE = '").append(
				status).append("' WHERESITE_ID='").append(siteID).append("'"));

		dbProcess(query);
	}

	public final void setSPValue(final int siteID, final String phase, final int value) {
		String query = "";
		if (phase.equals("A")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_A = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		} else if (phase.equals("B")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_B = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		} else if (phase.equals("C")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_C = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		} else if (phase.equals("D")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_D = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		} else if (phase.equals("E")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_E = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		} else if (phase.equals("F")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_F = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		} else if (phase.equals("G")) {
			query = String.valueOf(new StringBuffer("UPDATE DBO.SITE_PLAN_STATUS SET PT_G = '").append(value).append(
					"' WHERE( SITE_ID='").append(siteID).append("')"));
		}

		dbProcess(query);
	}

	public final void setCurSPis0(final int siteID) {
		final String query1 = String.valueOf(new StringBuffer(
				"UPDATE DBO.SITE_PLAN_STATUS SET SPLIT_PLAN_NO = '0' WHERE SITE_ID='").append(siteID).append("'"));

		dbProcess(query1);
	}

	public final void initialize() {
		try {
			final String query1 = "UPDATE DBO.SITE_PLAN_STATUS SET SPLIT_PLAN_NO = '1',"
					+ "PT_A=-1,PT_B=-1,PT_C=-1,PT_D=-1,PT_E=-1,PT_F=-1,PT_G=-1";

			final String query2 = "UPDATE DBO.SITE_PLAN_STATUS SET CTL_MODE = '0'";

			final String query3 = "UPDATE DBO.SITE_PLAN_STATUS SET LINK_PLAN_NO = '2'";

			final String query4 = "UPDATE DBO.SITE_PLAN_STATUS SET CYCLE_TIME = '103'";

			dbProcess(query1);
			dbProcess(query2);
			dbProcess(query3);
			dbProcess(query4);
		} catch (final Exception e) {
			LOG.error("SimulatingLockPlan.initialize(): Exception caught: " + e.getMessage(), e);
		}
	}

	public final void dbProcess(final String query) {
		try {
			this.dbconnect = new DBConnect(this.jdbcDriver, this.dbURL, this.dbUser, this.dbPassword);
			this.dbconnect.executeUpdate(query);
			this.dbconnect.commit();
		} catch (final SQLException e) {
			LOG.error("SimulatingLockPlan.dbProcess(): Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				if (this.dbconnect != null) {
					this.dbconnect.dbClose();
				}

			} catch (final SQLException sqle) {
				LOG.error("SimulatingLockPlan.dbProcess(): Exception caught while closing: " + sqle.getMessage(), sqle);
			}
		}
	}

}