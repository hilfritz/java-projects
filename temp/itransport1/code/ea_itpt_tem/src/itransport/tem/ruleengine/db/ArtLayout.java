package itransport.tem.ruleengine.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import ilog.rules.dbms.IlrDbDataSource;
import ilog.rules.dbms.IlrDbObject;
import ilog.rules.dbms.IlrDbReference;
import itransport.tem.ime.TEMException;

/**
 * Arterial Road Layout (to be confirmed).
 */
public class ArtLayout extends TEMDbObject {
	private static final Log LOG = LogFactory.getLog(ArtLayout.class);
	private String roadName;
	private String routeList;
	private static String tableName = "DBO.ART_LAYOUT";
	private static String[] keyColumnNames = { "E_NODE", "INC_LOC_ID", "S_NODE" };

	private static String[] columnNames = { "E_NODE", "INC_LOC_ID", "S_NODE", "ROAD_NAME", "ROUTE_LIST" };

	protected ArtLayout(final IlrDbDataSource dataSource, final ResultSet result, final boolean withRefSetting)
			throws SQLException {
		super(dataSource);
		if (withRefSetting) {
			setReference(formatReference(result.getInt("E_NODE"), result.getInt("INC_LOC_ID"), result.getInt("S_NODE")));
		}

		if (result != null) {
			this.roadName = result.getString("ROAD_NAME");
			this.routeList = result.getString("ROUTE_LIST");
		}
	}

	public ArtLayout(final IlrDbDataSource dataSource, final int endNode, final int incidentLocID, final int startNode,
			final String roadName, final String routeList) throws SQLException {
		super(dataSource);
		if (roadName == null) {
			throw new SQLException("The roadName value must be different from null");
		}
		if (routeList == null) {
			throw new SQLException("The routeList value must be different from null");
		}
		setReference(formatReference(endNode, incidentLocID, startNode));

		this.roadName = roadName;
		this.routeList = routeList;
	}

	public final void setRoadName(final String newValue) throws TEMException {
		if (newValue == null) {
			throw new TEMException("The parameter value must be different from null");
		}
		this.roadName = newValue;
		notifyUpdateIlr(3, true, true);
	}

	public final void setRouteList(final String newValue) throws TEMException {
		if (newValue == null) {
			throw new TEMException("The parameter value must be different from null");
		}
		this.routeList = newValue;
		notifyUpdateIlr(4, true, true);
	}

	protected void set(final IlrDbObject object) {
		final ArtLayout obj2 = (ArtLayout) object;
		this.roadName = obj2.roadName;
		setModification(3);
		this.routeList = obj2.routeList;
		setModification(4);
	}

	public final String getRoadName() {
		return this.roadName;
	}

	public final String getRouteList() {
		return this.routeList;
	}

	public final int getEndNode() {
		final Object key = getReference().getKeys()[0];
		return ((Number) key).intValue();
	}

	public final int getIncidentLocID() {
		final Object key = getReference().getKeys()[1];
		return ((Number) key).intValue();
	}

	public final int getStartNode() {
		final Object key = getReference().getKeys()[2];
		return ((Number) key).intValue();
	}

	public static ArtLayout loadObject(final IlrDbDataSource dataSource, final IlrDbReference reference,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		ArtLayout instance = null;
		try {
			final ArtLayoutSelection selection = new ArtLayoutSelection();
			selection.setReference(reference);
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			if (result.next()) {
				instance = new ArtLayout(dataSource, result, true);
				instance = (ArtLayout) instance.synchronize(false, withContextNotif);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}

		}

		return instance;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final ArtLayoutSelection selection,
			final boolean withContextNotif) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = IlrDbObject.formatSelectQuery(tableName, columnNames, selection, dataSource
					.isColumnQuoted());
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final ArtLayout instance = new ArtLayout(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final ArtLayoutSelection selection,
			final boolean withContextNotif, final int startNode, final int endNode) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" Where (\"S_NODE\"='").append(startNode).append(
					"' and \"E_NODE\"='").append(endNode).append("')"));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final ArtLayout instance = new ArtLayout(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}

	public static Vector synchronizeObjects(final IlrDbDataSource dataSource, final ArtLayoutSelection selection,
			final boolean withContextNotif) throws SQLException {
		final Vector oldObjects = dataSource.getObjects("ArtLayout");
		final Vector loadedObjects = loadObjects(dataSource, selection, withContextNotif);

		for (int i = 0; i < oldObjects.size(); ++i) {
			final IlrDbObject object = (IlrDbObject) oldObjects.elementAt(i);
			if (!(loadedObjects.contains(object))) {
				object.notifyDeletion(false, withContextNotif);
			}
		}
		return loadedObjects;
	}

	public static ArtLayout insertObject(final IlrDbDataSource dataSource, final boolean withContextNotif,
			final int endNode, final int incidentLocID, final int startNode, final String roadName,
			final String routeList) throws SQLException {
		final ArtLayout instance = new ArtLayout(dataSource, endNode, incidentLocID, startNode, roadName, routeList);

		instance.notifyCreation(true, withContextNotif);
		return instance;
	}

	public void deleteObject(final boolean withDBNotification) throws SQLException {
		notifyDeletion(withDBNotification, true);
	}

	public static void deleteObjects(final IlrDbDataSource dataSource, final ArtLayoutSelection selection,
			final boolean withDBNotification) throws SQLException {
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final ArtLayout instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				instance.deleteObject(withDBNotification);
			}
		}
	}

	public static ArtLayout getObject(final IlrDbDataSource dataSource, final IlrDbReference reference)
			throws SQLException {
		return ((ArtLayout) dataSource.getObject(reference));
	}

	public static Vector getObjects(final IlrDbDataSource dataSource, final ArtLayoutSelection selection)
			throws SQLException {
		final Vector objects = new Vector();
		final String sqlQuery = IlrDbObject.formatSelectQuery(tableName, keyColumnNames, selection, dataSource
				.isColumnQuoted());
		final Vector references = readReferences(dataSource, sqlQuery, keyColumnNames);
		final Enumeration ite = references.elements();
		while (ite.hasMoreElements()) {
			final Object instance = getObject(dataSource, (IlrDbReference) ite.nextElement());

			if (instance != null) {
				objects.addElement(instance);
			}
		}

		return objects;
	}

	public static IlrDbReference formatReference(final int endNode, final int incidentLocID, final int startNode) {
		final Object[] keys = { new Integer(endNode), new Integer(incidentLocID), new Integer(startNode) };

		return new IlrDbReference(keys, ArtLayout.class);
	}

	public static Vector readReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String[] keyColumnNames) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector references = new Vector();
		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				references.addElement(formatReference(result.getInt("E_NODE"), result.getInt("INC_LOC_ID"), result
						.getInt("S_NODE")));
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return references;
	}

	public static Vector readAndResolveReferences(final IlrDbDataSource dataSource, final String sqlQuery,
			final String[] keyColumnNames) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector objects = new Vector();
		try {
			stmt = dataSource.getStatement();
			result = stmt.executeQuery(sqlQuery);
			while (result.next()) {
				final IlrDbReference ref = formatReference(result.getInt(keyColumnNames[0]), result
						.getInt(keyColumnNames[1]), result.getInt(keyColumnNames[2]));

				if (result.wasNull()) {
					continue;
				}
				Object obj = getObject(dataSource, ref);
				if (obj == null) {
					obj = loadObject(dataSource, ref, false);
				}
				if (obj != null) {
					objects.addElement(obj);
				}
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return objects;
	}

	public String getUpdateQuery() throws SQLException {
		final ArtLayoutSelection newValues = new ArtLayoutSelection();
		if (this.isModified(3)) {
			newValues.setRoadName(getRoadName());
		}
		if (this.isModified(4)) {
			newValues.setRouteList(getRouteList());
		}
		final ArtLayoutSelection whereClause = new ArtLayoutSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatUpdateQuery(tableName, newValues, whereClause);
	}

	public String getDeleteQuery() throws SQLException {
		final ArtLayoutSelection whereClause = new ArtLayoutSelection();
		whereClause.setReference(getReference());
		return IlrDbObject.formatDeleteQuery(tableName, whereClause);
	}

	public String getInsertQuery() throws SQLException {
		final ArtLayoutSelection attribValues = new ArtLayoutSelection();
		attribValues.setReference(getReference());
		attribValues.setRoadName(getRoadName());
		attribValues.setRouteList(getRouteList());
		return IlrDbObject.formatInsertQuery(tableName, attribValues);
	}

	public String toString() {
		Object value = null;

		final StringBuffer str = new StringBuffer(50);
		str.append(super.toString());
		str.append(" ( ");
		str.append("endNode=").append(getEndNode());
		str.append(" , incidentLocID=").append(getIncidentLocID());
		str.append(" , startNode=").append(getStartNode());
		value = getRoadName();
		str.append(" , roadName=").append((value == null) ? "null" : value);
		value = getRouteList();
		str.append(" , routeList=").append((value == null) ? "null" : value);
		str.append(" ) ");

		return str.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((this.roadName == null) ? 0 : this.roadName.hashCode());
		result = prime * result + ((this.routeList == null) ? 0 : this.routeList.hashCode());
		return result;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	public boolean equals(final Object object) {
		if (this == object) {
			return true;
		}
		if ((object instanceof ArtLayout) == false) {
			return false;
		}

		final ArtLayout obj2 = (ArtLayout) object;
		boolean areEquals = true;
		// areEquals &= super.equals(obj2);
		areEquals &= getRoadName().equals(obj2.getRoadName());
		areEquals &= getRouteList().equals(obj2.getRouteList());
		return areEquals;
	}

	public void resetRelations() throws SQLException {
	}

	public final void setIncidentLocID(final int incidentLocID) throws SQLException {
		setReference(formatReference(getEndNode(), incidentLocID, getStartNode()));

		notifyUpdate(5, true, true);
	}

	public final void setStartNode(final int startNode) throws SQLException {
		setReference(formatReference(getEndNode(), getIncidentLocID(), startNode));

		notifyUpdate(6, true, true);
	}

	public final void setEndNode(final int endNode) throws SQLException {
		setReference(formatReference(endNode, getIncidentLocID(), getStartNode()));

		notifyUpdate(7, true, true);
	}

	public static Vector loadObjects(final IlrDbDataSource dataSource, final ArtLayoutSelection selection,
			final boolean withContextNotif, final String multipleRoadNameString) throws SQLException {
		Statement stmt = null;
		ResultSet result = null;
		final Vector loadedObjects = new Vector();
		try {
			final StringTokenizer st = new StringTokenizer(multipleRoadNameString.toUpperCase(), ";");
			String temp = "";
			int count = 1;
			while (st.hasMoreTokens()) {
				if (count == 1) {
					temp = String.valueOf(new StringBuffer(" LOC_DESC like '%").append(st.nextToken()).append("%'"));
				} else {
					temp = String.valueOf(new StringBuffer(temp).append(" and LOC_DESC like '%").append(st.nextToken())
							.append("%'"));
				}
				++count;
			}
			final String query = String.valueOf(new StringBuffer(IlrDbObject.formatSelectQuery(tableName, columnNames,
					selection, dataSource.isColumnQuoted())).append(" where").append(temp));

			stmt = dataSource.getStatement();
			result = stmt.executeQuery(query);

			while (result.next()) {
				final ArtLayout instance = new ArtLayout(dataSource, result, true);
				final Object syncObject = instance.synchronize(false, withContextNotif);
				loadedObjects.addElement(syncObject);
			}

		} catch (final Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		} finally {
			try {
				result.close();
				stmt.close();
			} catch (final Exception e) {
				LOG.error("Exception caught: " + e.getMessage(), e);
			}
		}

		return loadedObjects;
	}
}