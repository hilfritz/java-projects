package umh.motion.dao.jdbc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.dao.jdbc.GenericJDBCDao;
import umh.motion.common.util.StringUtil;
import umh.motion.constants.Constants;
import umh.motion.xml.XMLConfigSingleton;

public class LaborDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(LaborDao.class);

	public ArrayList getLabor(final String siteid) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List laborList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(laborList);
		strbuff.append("FROM " + getSchemaAndTableName() + " ");
		strbuff.append("WHERE 1=1 ");

		// not empty site id
		if (!StringUtil.isEmptyString(siteid)) {
			strbuff.append("AND SITEID='" + siteid.toUpperCase() + "' ");
		} else {
			strbuff.append("AND SITEID IN (").append(getDefaultSitesInSQL()).append(") ");
		}

		logger.info("getLabor() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), laborList);

		return returnList;
	}

	public String getTableName() {
		return Constants.LABOR_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBSchema() + getTableName();
	}
}
