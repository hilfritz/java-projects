package umh.motion.dao.jdbc;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import umh.motion.common.dao.jdbc.GenericJDBCDao;
import umh.motion.common.util.DateUtil;
import umh.motion.common.util.StringUtil;
import umh.motion.constants.Constants;
import umh.motion.dao.vo.DBVO;
import umh.motion.exceptions.RequestWorkorderException;
import umh.motion.xml.XMLConfigSingleton;
import weblogic.jdbc.rowset.CachedRowSet;

public class RequestWorkorderIDDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(RequestWorkorderIDDao.class);

	private String siteId;
	private String woSeed;

	public ArrayList requestWorkorderID(final String assetcode, final String reptproblemcode,
			final String reptfailureclass, final String description, final String reportedby,
			final String reportedtime, final String priority, final String remarks, final String group,
			final String username) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();
		final String WONUM_SEPARATOR = "/";
		String exceptionMsg = "";
		boolean error = false;

		// -------------------------------------------------------
		final List motionAutoKeyList = (List) map.get(getAutoKeyTableName() + ".xml");
		// -------------------------------------------------------
		final StringBuffer strbuff = createSelectQuery(motionAutoKeyList);
		strbuff.append("FROM " + getIntfSchemaAndTableName() + " ");
		strbuff.append("WHERE 1=1 ");
		final StringBuffer wonum = new StringBuffer();

		try {
			if (StringUtil.isEmptyString(group)) {
				throw new RequestWorkorderException("Group cannot be empty.");
			} else {
				strbuff.append("AND SITEID='" + group.toUpperCase() + "' ");
			}

			// ########################################################
			// Retrieve WONUM prefix
			// #########################################################
			logger.info("requestWorkorderID() retrieve WONUM prefix SQL execution..");

			final ArrayList returnAutoKeyList = super.executeQuery(strbuff.toString(), motionAutoKeyList);

			// if no data
			if (returnAutoKeyList.size() <= 0) {
				throw new RequestWorkorderException("No WONUM prefix could be found.");
			}

			Iterator itr = returnAutoKeyList.iterator();
			if (itr.hasNext()) {
				final ArrayList list = (ArrayList) itr.next();

				for (Iterator itr2 = list.iterator(); itr2.hasNext();) {
					final DBVO dbVO = (DBVO) itr2.next();
					if ("PREFIX".equalsIgnoreCase(dbVO.getColumnName())) {
						wonum.append(dbVO.getValue());
						if (!dbVO.getValue().endsWith("/")) {
							wonum.append(WONUM_SEPARATOR);
						}
					}
				}
			}

			final SimpleDateFormat sdFormat = new SimpleDateFormat("yy");
			final String year = sdFormat.format(new Date());
			wonum.append(year).append(WONUM_SEPARATOR);

			// ########################################################
			// Retrieve workorder seed
			// #########################################################
			int defaultSeed = Constants.DEFAULT_WONUM_SEED;
			if (!StringUtil.isEmptyString(getWOSeed())) {
				defaultSeed = Integer.parseInt(getWOSeed());
			}

			logger.info("requestWorkorderID() retrieve MOTION_AUTOKEY_" + group.toUpperCase() + "_SEQ SQL execution..");

			final String wonumSeqSQL = "SELECT " + getDBIntfSchema() + "MOTION_AUTOKEY_" + group.toUpperCase()
					+ "_SEQ.NEXTVAL FROM DUAL";
			final CachedRowSet crs = super.executeQuery(wonumSeqSQL);

			if (crs == null) {
				throw new RequestWorkorderException("Unable to get MOTION_AUTOKEY_" + group.toUpperCase() + "_SEQ.");
			}

			crs.next();
			final long autoKeySeq = crs.getLong(1);
			final int seed = defaultSeed + new Long(autoKeySeq).intValue();
			final String seedStr = StringUtil.strPadding(String.valueOf(seed), ((getWOSeed() == null) ? String.valueOf(
					Constants.DEFAULT_WONUM_SEED).length() : getWOSeed().length()), "0", true);

			// update seed to MOTION_AUTOKEY table
			final StringBuffer updateSeedSQL = new StringBuffer("UPDATE " + getIntfSchemaAndTableName()
					+ " SET SEED = '" + seedStr + "' ");
			updateSeedSQL.append("WHERE 1=1 ");
			updateSeedSQL.append("AND SITEID='" + group.toUpperCase() + "' ");

			exceptionMsg = super.executeUpdate(updateSeedSQL.toString());
			if (exceptionMsg != null) {
				throw new RequestWorkorderException(exceptionMsg);
			}

			wonum.append(seedStr);

			// ########################################################
			// Insert record to workorder interface table
			// #########################################################
			// -------------------------------------------------------
			final List motionWOList = (List) map.get(getTableName() + ".xml");
			// -------------------------------------------------------

			final SimpleDateFormat sdf = new SimpleDateFormat(DateUtil.JAVA_DATE_FORMAT);
			final List valueList = new ArrayList();
			// dummy date as is already updated by oracle trigger
			valueList.add(sdf.format(new Date()));
			valueList.add(assetcode);
			valueList.add(reptproblemcode);
			valueList.add(reptfailureclass);
			valueList.add(description);
			valueList.add(reportedby);
			valueList.add(reportedtime);
			valueList.add(priority);
			valueList.add(wonum.toString());
			valueList.add(remarks);
			valueList.add(username);

			final StringBuffer strbuffIns = createInsertQuery(getSchemaAndTableName(), motionWOList, valueList);

			logger.info("requestForWorkorderID() insert WORKORDER request SQL execution..");

			exceptionMsg = super.executeUpdate(strbuffIns.toString());
			if (exceptionMsg != null) {
				throw new RequestWorkorderException(exceptionMsg);
			}
		} catch (RequestWorkorderException rwe) {
			error = true;
			logger.error("RequestWorkorderID() Encountered RequestWorkorderException: ", rwe);
			rwe.printStackTrace();
			exceptionMsg = rwe.getMessage();
		} catch (SQLException sqle) {
			error = true;
			logger.error("RequestWorkorderID() Encountered SQLException: ", sqle);
			sqle.printStackTrace();
			exceptionMsg = sqle.getMessage();
		} catch (Throwable te) {
			error = true;
			logger.error("RequestWorkorderID() Encountered Throwable: ", te);
			te.printStackTrace();
			exceptionMsg = te.getMessage();
		} finally {
			if (error) {
				// clear the wonum
				wonum.delete(0, wonum.length());
			}
		}

		logger.info("WONUM = " + wonum);

		final ArrayList returnList = new ArrayList();
		returnList.add(new DBVO("Result", (exceptionMsg == null) ? "1" : "0"));
		returnList.add(new DBVO("ErrorCode", (exceptionMsg != null) ? "ERR" : ""));
		returnList.add(new DBVO("ErrorMsg", (exceptionMsg == null) ? "" : exceptionMsg));
		returnList.add(new DBVO("WONo", wonum.toString()));

		return returnList;
	}

	public String getTableName() {
		return Constants.MOTION_WORKORDER_REQ_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBIntfSchema() + getTableName();
	}

	public String getAutoKeyTableName() {
		return Constants.MOTION_AUTOKEY_TABLE;
	}

	public String getIntfSchemaAndTableName() {
		return getDBIntfSchema() + getAutoKeyTableName();
	}

	private String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	private String getWOSeed() {
		return woSeed;
	}

	public void setWOSeed(String woSeed) {
		this.woSeed = woSeed;
	}
}
