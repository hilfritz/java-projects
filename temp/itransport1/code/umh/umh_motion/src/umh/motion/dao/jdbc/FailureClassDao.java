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

public class FailureClassDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(FailureClassDao.class);

	public ArrayList getFailureClass(final String date, final String siteid) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List failureList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createCustomSelectQuery(failureList);

		// not empty site id
		if (!StringUtil.isEmptyString(siteid)) {
			strbuff.replace(0, strbuff.length(), StringUtil.replace(strbuff.toString(), "{siteid}", " AND a.SITEID = '"
					+ siteid.toUpperCase() + "' "));
		} else {
			strbuff.replace(0, strbuff.length(), StringUtil.replace(strbuff.toString(), "{siteid}",
					" AND a.SITEID IN (" + getDefaultSitesInSQL() + ") "));
		}

		// not empty date
		if (!StringUtil.isEmptyString(date)) {
			final StringBuffer sbDates = new StringBuffer();
			sbDates.append("AND (b.MODIFIED_DT >= TO_DATE('" + date + "','" + DateUtil.HR24_DATE_FORMAT + "') OR ");
			sbDates.append("     c.MODIFIED_DT >= TO_DATE('" + date + "','" + DateUtil.HR24_DATE_FORMAT + "') OR ");
			sbDates.append("     d.MODIFIED_DT >= TO_DATE('" + date + "','" + DateUtil.HR24_DATE_FORMAT + "') OR ");
			sbDates.append("     e.MODIFIED_DT >= TO_DATE('" + date + "','" + DateUtil.HR24_DATE_FORMAT + "')) ");

			strbuff.replace(0, strbuff.length(), StringUtil.replace(strbuff.toString(), "{changedate}", sbDates
					.toString()));

		} else {
			strbuff.replace(0, strbuff.length(), StringUtil.replace(strbuff.toString(), "{changedate}", "AND 1=1 "));
		}

		logger.info("getFailureClass() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), failureList);

		return returnList;
	}

	public String getTableName() {
		return Constants.FAILURECLASS_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBSchema() + getTableName();
	}
}