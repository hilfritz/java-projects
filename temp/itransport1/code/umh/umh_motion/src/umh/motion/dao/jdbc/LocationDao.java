package umh.motion.dao.jdbc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.dao.jdbc.GenericJDBCDao;
import umh.motion.common.util.DateUtil;
import umh.motion.common.util.StringUtil;
import umh.motion.constants.Constants;
import umh.motion.xml.XMLConfigSingleton;

public class LocationDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(LocationDao.class);

	public ArrayList getLocation(final String date, final String siteid) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List locationList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(locationList);
		strbuff.append("FROM " + getSchemaAndTableName() + " ");
		strbuff.append("WHERE 1=1 ");

		// not empty date
		if (!StringUtil.isEmptyString(date)) {
			strbuff.append("AND CHANGEDATE >= TO_DATE('" + date + "','" + DateUtil.HR24_DATE_FORMAT + "') ");
		}

		// not empty site id
		if (!StringUtil.isEmptyString(siteid)) {
			strbuff.append("AND SITEID='" + siteid.toUpperCase() + "' ");
		} else {
			strbuff.append("AND SITEID IN (").append(getDefaultSitesInSQL()).append(") ");
		}

		logger.info("getLocation() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), locationList);

		return returnList;
	}

	public String getTableName() {
		return Constants.LOCATIONS_TABLE;
	}

	private String getTempTableName() {
		return getTableName() + Constants.MOTION_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBSchema() + getTempTableName();
	}
}