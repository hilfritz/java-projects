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

public class EquipmentTypeDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(EquipmentTypeDao.class);

	public ArrayList getEquipmentType(final String siteid) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List dynaList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(dynaList);
		strbuff.append("FROM " + getSchemaAndTableName() + " ");
		strbuff.append("WHERE LIST_NAME = 'EQtype' ");

		// not empty site id
		if (!StringUtil.isEmptyString(siteid)) {
			strbuff.append("AND SITEID='" + siteid.toUpperCase() + "' ");
		} else {
			strbuff.append("AND SITEID IN (").append(getDefaultSitesInSQL()).append(") ");
		}

		logger.info("getEquipmentType() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), dynaList);

		return returnList;
	}

	public String getTableName() {
		return Constants.DYNALIST_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBSchema() + getTableName();
	}
}