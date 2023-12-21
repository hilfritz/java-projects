package itransport.tem.utils;

import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import oracle.jdbc.OracleResultSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.EMASTemplate;
import itransport.tem.db.DBConnect;

public class VMSTemplateConfig {

	private static final Log LOG = LogFactory.getLog(VMSTemplateConfig.class);

	private static VMSTemplateConfig vmsTemplateConfig;
	private Map emasTemplatesMap = new HashMap();

	private VMSTemplateConfig() {
		if (TEMPpty.DB_ACTIVATED) {
			retrieveTableValues();
		}
	}

	public static synchronized VMSTemplateConfig getVmsTemplateConfig() {
		if (vmsTemplateConfig == null) {
			vmsTemplateConfig = new VMSTemplateConfig();
		}
		return vmsTemplateConfig;
	}

	private void retrieveTableValues() {
		OracleResultSet resultSet = null;
		StringBuffer sqlStr = new StringBuffer();
		DBConnect dbconnLive = null;

		try {
			LOG.debug("VMSTemplateConfig: Retrieving configuration data...");

			dbconnLive = establishLiveConnection();

			sqlStr = new StringBuffer(
					"SELECT TEMPLATE_ID, VMS_TYPE, NO_OF_TEXT_LINE, LINE1_LENGTH, LINE2_LENGTH, LINE3_LENGTH, LINE4_LENGTH, LINE5_LENGTH, LINE6_LENGTH, LINES_PADDING FROM DBO.VMS_TEMPLATE_CONFIG ");
			sqlStr.append("WHERE VMS_TYPE IN ('TIP', 'TTP', 'TSP', 'TEP') AND DISPLAY = 1 ");

			resultSet = dbconnLive.executeQuery(sqlStr.toString());

			HashMap emasTemplates = new HashMap();
			while (resultSet.next()) {
				EMASTemplate emasTemplate = new EMASTemplate();
				emasTemplate.setTemplateId(resultSet.getInt(1));
				emasTemplate.setVmsType(resultSet.getString(2));
				emasTemplate.setNoOfTextLine(resultSet.getInt(3));
				emasTemplate.setLine1Length(resultSet.getInt(4));
				emasTemplate.setLine2Length(resultSet.getInt(5));
				emasTemplate.setLine3Length(resultSet.getInt(6));
				emasTemplate.setLine4Length(resultSet.getInt(7));
				emasTemplate.setLine5Length(resultSet.getInt(8));
				emasTemplate.setLine6Length(resultSet.getInt(9));
				emasTemplate.setLinesPadding(resultSet.getString(10));

				emasTemplates.put(String.valueOf(emasTemplate.getTemplateId()) + "_" + emasTemplate.getVmsType(),
						emasTemplate);
			}

			emasTemplatesMap = Collections.synchronizedMap(emasTemplates);

		} catch (final Exception e) {
			LOG.error("Exception in VMSTemplateConfig.retrieveTableValues(): sqlStr = " + sqlStr);
			LOG.error("Exception in VMSTemplateConfig.retrieveTableValues(): " + e.getMessage(), e);

		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
				endLiveConnection(dbconnLive);
			} catch (final SQLException sqle) {
				LOG.error("Error closing connection:" + sqle.getMessage());
			}
		}

	}

	public synchronized Map getEMASTemplatesObj() {
		return this.emasTemplatesMap;
	}

	private DBConnect establishLiveConnection() throws SQLException {
		DBConnect dbconnectLive = null;
		try {
			LOG.trace("Establishing Live Connection");
			dbconnectLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
		} catch (final SQLException e) {
			LOG.error("Exception in VMSTemplateConfig.establishLiveConnection(): " + e.getMessage(), e);
			throw e;
		}
		return dbconnectLive;
	}

	private void endLiveConnection(final DBConnect dbconnectLive) throws SQLException {
		try {
			LOG.trace("Ending Live Connection");
			if (dbconnectLive == null) {
				return;
			}
			dbconnectLive.dbClose();
		} catch (final SQLException e) {
			LOG.error("Exception in VMSTemplateConfig.endLiveConnection(): " + e.getMessage(), e);
			throw e;
		}
	}
}
