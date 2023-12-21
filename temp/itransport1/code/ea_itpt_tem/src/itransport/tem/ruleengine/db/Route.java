package itransport.tem.ruleengine.db;

import java.sql.SQLException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import itransport.tem.db.DBConnect;
import itransport.tem.ruleengine.Site;
import itransport.tem.utils.TEMPpty;

public class Route {
	private static final Log LOG = LogFactory.getLog(Route.class);
	private int routeID;
	private final Vector siteList;
	private int travelTime;
	public static String tableName = "DBO.ROUTE";
	private static DBConnect dbConnect;
	public static String[] columnNames = { "ROUTE_ID", "SEQ_ID", "REGION_NAME", "SS_ID", "SITE_ID", "CI_FLAG", "SA_ID",
			"PHASE_ID", "TRAVEL_TIME" };

	public Route() {
		this.siteList = new Vector();
	}

	public int getRouteID() {
		return this.routeID;
	}

	public Vector getSiteList() {
		sortSiteListBySeq(this.siteList);
		return this.siteList;
	}

	public int getTravelTime() {
		return this.travelTime;
	}

	public void setRouteID(final int _routeID) {
		this.routeID = _routeID;
	}

	public void setTravelTime(final int _travelTime) {
		this.travelTime = _travelTime;
	}

	public void addSite(final Site _site) {
		this.siteList.add(_site);
	}

	public void addSite(final Site _site, final int index) {
		if (this.siteList.size() > 0) {
			this.siteList.setElementAt(_site, index);
		} else {
			this.siteList.addElement(_site);
		}
	}

	public static void insertRecord(final int routeID, final Site site, final int travelTime) {

		try {
			dbConnect = DBConnect.getLiveConnection();

			final String query = String.valueOf(new StringBuffer("INSERT INTO ").append(tableName).append(" values (")
					.append(routeID).append(",").append(site.getSeqID()).append(",'").append(site.getRegionName())
					.append("',").append(site.getSSID()).append(",").append(site.getSiteID()).append(",").append(
							site.getCIflag()).append(",").append(site.getSAID()).append(",'").append(site.getPhaseID())
					.append("',").append(travelTime).append(")"));

			dbConnect.executeUpdate(query);

			dbConnect.commit();
		} catch (final SQLException sqle) {
			LOG.error("Exception caught: " + sqle.getMessage(), sqle);
		} finally {
			try {
				if (dbConnect != null) {
					dbConnect.dbClose();
				}
			} catch (final SQLException sqle) {
				LOG.error("Exception caught: " + sqle.getMessage(), sqle);
			}
		}
	}

	public static Route loadRouteFromDatabase(final int routeID) {
		final IlrDbDataSource dataSource = new DbSource().getDbSource();
		Vector tempVec = new Vector();
		// final Vector siteVec = new Vector();
		final Route r = new Route();
		try {
			tempVec = ARObject.loadObjects(dataSource, new ARObjectSelection(), true, routeID);

			r.setRouteID(routeID);
			for (int i = 0; i < tempVec.size(); ++i) {
				final Site s = new Site(((ARObject) tempVec.elementAt(i)).getSeqID(), ((ARObject) tempVec.elementAt(i))
						.getRegionName(), ((ARObject) tempVec.elementAt(i)).getSsID(),
						((ARObject) tempVec.elementAt(i)).getSiteID(), ((ARObject) tempVec.elementAt(i)).getCiFlag(),
						((ARObject) tempVec.elementAt(i)).getSaID(), ((ARObject) tempVec.elementAt(i)).getPhaseID()
								.charAt(0));

				r.addSite(s);
			}
		} catch (final SQLException ex) {
			LOG.error("Exception caught: " + ex.getMessage(), ex);
		} finally {
			try {
				dataSource.disconnect();

			} catch (final SQLException ex) {
				LOG.error("Exception caught: " + ex.getMessage(), ex);
			}

		}

		return r;
	}

	public static void sortSiteListBySeq(final Vector v) {
		Collections.sort(v, new Comparator() {
			int value = 0;

			public int compare(final Object o1, final Object o2) {
				final int s1 = ((Site) o1).getSeqID();
				final int s2 = ((Site) o2).getSeqID();
				if (s1 < s2) {
					this.value = -1;
				} else if (s1 > s2) {
					this.value = 1;
				} else if (s1 == s2) {
					this.value = 0;
				}
				return this.value;
			}
		});
	}

	public static Vector loadRoutesFromDatabase() {
		IlrDbDataSource dataSource = (new DbSource()).getDbSource();
		Vector vector = null;
		try {
			try {
				vector = ARObject.loadObjects(dataSource, new ARObjectSelection(), true);
				return vector;
			} catch (SQLException ex) {
				LOG.error("SQL Exception " + ex.getMessage(), ex);
			}

			return vector;
		} finally {
			try {
				dataSource.disconnect();
				if (TEMPpty.logLevel <= 2)
					DbSource.dbClosedCount2++;
				LOG.trace("DbSource Closed count:" + DbSource.dbClosedCount2);
			} catch (SQLException ex) {
				LOG.error("SQL Exception " + ex.getMessage(), ex);
			}
		}

	}
}