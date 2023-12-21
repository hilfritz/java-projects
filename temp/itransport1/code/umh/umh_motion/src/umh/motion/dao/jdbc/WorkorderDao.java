package umh.motion.dao.jdbc;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.mbo.WFMboRemote;
import psdi.util.MXException;
import psdi.util.MXSession;
import psdi.workflow.WFActionRemote;
import psdi.workflow.WFActionSetRemote;
import psdi.workflow.WFAssignmentRemote;
import psdi.workflow.WFAssignmentSetRemote;
import psdi.workflow.WFInstanceRemote;
import psdi.workflow.WFNodeRemote;
import psdi.workflow.WFNodeSetRemote;
import umh.motion.common.dao.jdbc.GenericJDBCDao;
import umh.motion.common.util.AESCrypt;
import umh.motion.common.util.DateUtil;
import umh.motion.common.util.StringUtil;
import umh.motion.constants.Constants;
import umh.motion.constants.WeatherCondition;
import umh.motion.constants.WorkflowAction;
import umh.motion.constants.WorkorderStatus;
import umh.motion.dao.vo.DBVO;
import umh.motion.dao.vo.WorkorderVO;
import umh.motion.exceptions.DateFormatException;
import umh.motion.exceptions.UpdateWorkorderException;
import umh.motion.exceptions.WorkflowStatusNotMatchException;
import umh.motion.xml.WorkflowStatus;
import umh.motion.xml.XMLConfigSingleton;
import umh.motion.xml.WorkflowStatus.NextStatus;
import weblogic.jdbc.rowset.CachedRowSet;
import weblogic.utils.StringUtils;

public class WorkorderDao extends GenericJDBCDao {
	private static Log logger = LogFactory.getLog(WorkorderDao.class);

	private String dbUsername;
	private String dbPassword;
	private String appServerName;
	private int rowsLimit;

	private String saltKey;

	public WorkorderDao setConnection(final Connection c, final String saltKey) {
		super.setConnection(c);

		setSaltKey(saltKey);

		return (WorkorderDao) this;
	}

	public ArrayList getWorkorder(final String date, final String siteid) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List workorderList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(workorderList);
		strbuff.append("FROM " + getSchemaAndTableName() + " WORKORDER ");
		strbuff.append("WHERE 1=1 ");

		// replace USERASSIGNEE with custom SQL
		final StringBuffer strbuff2 = createCustomSelectQuery(workorderList);
		logger.info("strbuff2=" + strbuff2.toString());

		strbuff.replace(0, strbuff.length(), StringUtil
				.replace(strbuff.toString(), "USERASSIGNEE", strbuff2.toString()));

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

		logger.info("getWorkorder() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), workorderList);

		return returnList;
	}

	public ArrayList getWorkorderId(final String wonum) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List workorderList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(workorderList);
		strbuff.append("FROM " + getSchemaAndTableName() + " WORKORDER ");
		strbuff.append("WHERE 1=1 ");

		// replace USERASSIGNEE with custom SQL
		final StringBuffer strbuff2 = createCustomSelectQuery(workorderList);
		logger.info("strbuff2=" + strbuff2.toString());

		strbuff.replace(0, strbuff.length(), StringUtil
				.replace(strbuff.toString(), "USERASSIGNEE", strbuff2.toString()));

		// not empty wonum
		strbuff.append("AND WONUM = '" + wonum + "' ");

		logger.info("getWorkorderId() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), workorderList);

		return returnList;
	}

	/**
	 * // select * from (
	 * // select * from WORKORDER_MOTION_TEMP
	 * // where changedate >= to_date('14/11/2012 00:00:00', 'dd/mm/yyyy hh24:mi:ss')
	 * // and rowstamp > 75963820
	 * // order by changedate
	 * // )
	 * // where rownum <= 10;
	 * 
	 * @return
	 */
	public ArrayList getWorkorderRowstamp(final String date, final String rowstamp, final String siteid) {
		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();

		// -------------------------------------------------------
		final List workorderList = (List) map.get(getTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(workorderList, false);
		strbuff.append("FROM " + getSchemaAndTableName() + " WORKORDER ");
		strbuff.append("WHERE 1=1 ");

		// replace USERASSIGNEE with custom SQL
		final StringBuffer strbuff2 = createCustomSelectQuery(workorderList);
		logger.info("strbuff2=" + strbuff2.toString());

		strbuff.replace(0, strbuff.length(), StringUtil
				.replace(strbuff.toString(), "USERASSIGNEE", strbuff2.toString()));

		// not empty date
		if (!StringUtil.isEmptyString(date)) {
			strbuff.append("AND CHANGEDATE >= TO_DATE('" + date + "','" + DateUtil.HR24_DATE_FORMAT + "') ");
		}

		if (!StringUtil.isEmptyString(rowstamp)) {
			strbuff.append("AND ROWSTAMP > " + rowstamp + " ");
		} else {
			strbuff.append("AND ROWSTAMP > 0 ");
		}

		// not empty site id
		if (!StringUtil.isEmptyString(siteid)) {
			strbuff.append("AND SITEID='" + siteid.toUpperCase() + "' ");
		} else {
			strbuff.append("AND SITEID IN (").append(getDefaultSitesInSQL()).append(") ");
		}

		strbuff.append("ORDER BY CHANGEDATE ");

		final StringBuffer strbuffLimit = createSelectQuery(workorderList);
		strbuffLimit.append(" FROM ( ");
		strbuffLimit.append(strbuff.toString());
		strbuffLimit.append(") ");

		if (!StringUtil.isEmptyString(rowstamp)) {
			strbuffLimit.append("WHERE ROWNUM <= " + getRowsLimit());
		}

		logger.info("getWorkorderRowstamp() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuffLimit.toString(), workorderList);

		return returnList;
	}

	/**
	 * 
	 * Update workorder status where status = 'ACK' or 'INPRG'
	 * 
	 * @param wonumArr
	 * @param woStatusArr
	 * @param statusDateTimeArr
	 * @param username
	 * @param password
	 * @return
	 */
	public ArrayList updateWOStatus(final String[] wonumArr, final String[] woStatusArr,
			final String[] statusDateTimeArr, final String[] workTypeArr, final String username, final String password) {

		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final ArrayList returnList = new ArrayList();

		String exceptionMsg = "";
		String wonum = "";

		// Get Maximo Session
		MXSession mxsession = MXSession.getSession();

		for (int i = 0; wonumArr != null && i < wonumArr.length; i++) {
			wonum = "";
			exceptionMsg = "";

			synchronized (mxsession) {
				try {
					wonum = wonumArr[i];
					String woStatus = woStatusArr[i];
					String woStatusDateTime = statusDateTimeArr[i];

					// #########################
					// General validation checks
					// ###########################
					if (StringUtil.isEmptyString(username)) {
						throw new UpdateWorkorderException("Username is empty.");
					}
					if (StringUtil.isEmptyString(password)) {
						throw new UpdateWorkorderException("Password is empty.");
					}
					if (StringUtil.isEmptyString(wonum)) {
						throw new UpdateWorkorderException("Work Order No is empty.");
					}
					if (StringUtil.isEmptyString(woStatus)) {
						throw new UpdateWorkorderException("Work Order Status is empty.");
					}
					if (StringUtil.isEmptyString(woStatusDateTime)) {
						throw new UpdateWorkorderException("Work Order Status date and time is empty.");
					}
					// #########################

					logger.info("Updating Wonum[" + wonum + "] Status[" + woStatus + "] StatusDateTime["
							+ woStatusDateTime + "] WorkType[" + workTypeArr[i] + "] username[" + username + "] on "
							+ new Date());

					if (wonum != null) {
						wonum = wonum.trim();

						// Uppercase the username
						final String loginID = username.toUpperCase();

						// Get site id
						final String siteid = getSiteID(wonum);

						// Find a correct labor from the username
						final String laborCode = findLabor(loginID, siteid);

						// Find a parent workorder
						String parentWO = findParent(wonum, siteid);

						if (StringUtil.isEmptyString(parentWO)) {
							logger.info("Parent of wonum[" + wonum + "] is null, thus set the wonum as parent.");
							// if empty means is a parent
							parentWO = wonum;
						}

						String decryptedPass = "";
						try {
							decryptedPass = AESCrypt.decrypt(password, getSaltKey());
						} catch (Exception e) {
							logger.error("Error on AESCrypt.decrypt for password=" + password, e);
							e.printStackTrace();
						}

						logger.info("Retrieve MXSession for username[" + loginID + "].");
						mxsession.setHost(getAppServerName());
						mxsession.setUserName(loginID);
						mxsession.setPassword(decryptedPass);
						mxsession.setSite(siteid);
						mxsession.connect();

						logger.info("Find workorder wonum[" + parentWO + "].");

						final WOSetRemote wosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");

						final StringBuffer sqlWhere = new StringBuffer("(WONUM='" + parentWO + "'");
						if (Constants.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(workTypeArr[i])) {
							sqlWhere.append("or PARENT='" + parentWO + "'");
						}
						sqlWhere.append(") ");
						sqlWhere.append("AND WORKTYPE='" + workTypeArr[i] + "' ");
						sqlWhere.append("AND STATUS IN ('APPR', 'ACK', 'REJECT') ");

						wosetremote.setWhere(sqlWhere.toString());

						if (Constants.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(workTypeArr[i])) {
							wosetremote.setOrderBy("PARENT ASC");
						}

						logger.info("Total records retrieved=" + wosetremote.count());
						if (wosetremote.count() <= 0) {
							throw new UpdateWorkorderException("No workorder[" + wonum + "] could not be retrieved.");
						}

						WORemote woremote = null;
						if (Constants.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(workTypeArr[i])) {

							for (int j = 0; (woremote = (WORemote) wosetremote.getMbo(j)) != null; j++) {
								final String wfid = woremote.getString("WFID");
								final String existingStatus = woremote.getString("STATUS");
								final String newStatus = (woStatusArr[i] != null) ? woStatusArr[i].trim() : "";

								// perform validation checks
								if (!existingStatus.equalsIgnoreCase(newStatus)
										&& !isMatchWorkflowStatus(xmlConfig.getWorkflowStatus(), siteid,
												existingStatus, newStatus)) {
									throw new WorkflowStatusNotMatchException(
											"Next available workflow status is not match.");
								}

								Date statusDateTime = null;
								try {
									statusDateTime = DateUtil.toDate(statusDateTimeArr[i], DateUtil.JAVA_DATE_FORMAT);
								} catch (DateFormatException de) {
									logger.error("updateWOStatus() Encounter DateFormatException upon parsing ", de);
									de.printStackTrace();
								}

								// need to acknowledge
								if (WorkorderStatus.ACK.equalsIgnoreCase(newStatus)) {
									woremote.setValue("MAN_ACK_TM", statusDateTime, 11L);
									woremote.setValue("MOTION_ACK_TM", statusDateTime, 11L);
								}
								// need to inprg
								else if (WorkorderStatus.INPRG.equalsIgnoreCase(newStatus)) {
									woremote.setValue("MAN_INPRG_TM", statusDateTime, 11L);
									woremote.setValue("MOTION_INPRG_TM", statusDateTime, 11L);
								}

								// Compute response duration
								final Date man_inprg_tm = statusDateTime;
								final Date notify_dt = woremote.getDate("NOTIFY_DT");
								logger.info("NOTIFY_DT = " + notify_dt);

								if (man_inprg_tm != null && notify_dt != null) {
									final long totalhours = man_inprg_tm.getTime() - notify_dt.getTime();
									final double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
									woremote.setValue("RESPONSE_DUR", response_dur);
								}

								// Save only if workflow id is not empty or status is not changed
								if (!StringUtil.isEmptyString(wfid) || existingStatus != null
										&& existingStatus.equalsIgnoreCase(newStatus)) {
									logger.info("Save workorder..");
									wosetremote.save();
								}

								// route workflow
								if (existingStatus != null && !existingStatus.equalsIgnoreCase(newStatus)) {
									routeWorkflow(woremote, mxsession, newStatus, laborCode);
								}
							}
						}
						// end of CM

					}
				} catch (WorkflowStatusNotMatchException wsnme) {
					exceptionMsg = wsnme.getMessage();
					logger.error("updateWOStatus() Encountered WorkflowStatusNotMatchException = ", wsnme);
					wsnme.printStackTrace();
				} catch (UpdateWorkorderException uwe) {
					exceptionMsg = uwe.getMessage();
					logger.error("updateWOStatus() Encountered UpdateWorkorderException = ", uwe);
					uwe.printStackTrace();
				} catch (SQLException sqle) {
					exceptionMsg = sqle.getMessage();
					logger.error("updateWOStatus() Encountered SQLException = ", sqle);
					sqle.printStackTrace();
				} catch (RemoteException e) {
					exceptionMsg = e.getMessage();
					logger.error("updateWOStatus() Encountered RemoteException = ", e);
					e.printStackTrace();
				} catch (MXException e) {
					// String stacktrace = UMHUtil.getStackTrace(e);
					exceptionMsg = e.getMessage();
					logger.error("updateWOStatus() Encountered MXException = ", e);
					e.printStackTrace();
				} catch (Throwable e) {
					exceptionMsg = e.getMessage();
					logger.error("updateWOStatus() Encountered Throwable = ", e);
					e.printStackTrace();
				} finally {
					if (mxsession != null && mxsession.isConnected()) {
						mxsession.disconnect();
					}

					final WorkorderVO workorderVO = new WorkorderVO();
					final List wonumList = workorderVO.getWonumList();
					wonumList.add(new DBVO("Result", (StringUtil.isEmptyString(exceptionMsg)) ? "1" : "0"));
					wonumList.add(new DBVO("ErrorCode", (!StringUtil.isEmptyString(exceptionMsg)) ? "ERR" : ""));
					wonumList.add(new DBVO("ErrorMsg", (StringUtil.isEmptyString(exceptionMsg)) ? ""
							: translateSTEErrorMsg(xmlConfig.getErrorMsgProp(), exceptionMsg, wonum)));
					wonumList.add(new DBVO("WONo", wonum));

					returnList.add(workorderVO);

				}
			}
		}

		return returnList;
	}

	public ArrayList updateWorkOrder(final String[] wonumArr, final String[] woStatusArr, String[] acknowledgeTimeArr,
			final String[] arrivalTimeArr, final String[] secondArrivalTimeArr, final String[] completeTimeArr,
			final String[] secondCompleteTimeArr, final String[] actualFailureClassArr,
			final String[] actualProblemCodeArr, final String[] actualCauseCodeArr, final String[] actualRemedyCodeArr,
			final String[] ctRemarkArr, final String[] weatherArr, final String[] contractorArr,
			final String[] itscStaffNameArr, final String[] itscVerifyDateArr, final String[] workTypeArr,
			final String[] defectFoundArr, final String[] defectFoundRmkArr, final String username,
			final String password) {

		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final Map map = xmlConfig.getMap();
		final ArrayList returnList = new ArrayList();

		String exceptionMsg = "";
		String wonum = "";

		// Get Maximo Session
		MXSession mxsession = MXSession.getSession();

		for (int i = 0; wonumArr != null && i < wonumArr.length; i++) {
			wonum = "";
			exceptionMsg = "";

			synchronized (mxsession) {
				try {
					wonum = wonumArr[i];
					final String woStatus = !StringUtil.isEmptyString(woStatusArr[i]) ? woStatusArr[i].trim() : "";
					final String acknowledgeDateTime = acknowledgeTimeArr[i];
					final String arrivalDateTime = arrivalTimeArr[i];
					final String secondArrivalDateTime = secondArrivalTimeArr[i];
					final String completeDateTime = completeTimeArr[i];
					final String secondCompleteDateTime = secondCompleteTimeArr[i];
					final String actualFailureCode = !StringUtil.isEmptyString(actualFailureClassArr[i]) ? actualFailureClassArr[i]
							.trim()
							: "";
					final String actualProblemCode = !StringUtil.isEmptyString(actualProblemCodeArr[i]) ? actualProblemCodeArr[i]
							.trim()
							: "";
					final String actualCauseCode = !StringUtil.isEmptyString(actualCauseCodeArr[i]) ? actualCauseCodeArr[i]
							.trim()
							: "";
					final String actualRemedyCode = !StringUtil.isEmptyString(actualRemedyCodeArr[i]) ? actualRemedyCodeArr[i]
							.trim()
							: "";
					final String ctRemark = !StringUtil.isEmptyString(ctRemarkArr[i]) ? ctRemarkArr[i].trim() : "";
					final String weather = !StringUtil.isEmptyString(weatherArr[i]) ? weatherArr[i].trim() : "";
					final String contractor = !StringUtil.isEmptyString(contractorArr[i]) ? contractorArr[i].trim()
							: "";
					final String itscStaffName = !StringUtil.isEmptyString(itscStaffNameArr[i]) ? itscStaffNameArr[i]
							.trim() : "";
					final String itscVerifyDateTime = itscVerifyDateArr[i];
					final String worktype = !StringUtil.isEmptyString(workTypeArr[i]) ? workTypeArr[i].trim() : "";
					final String defectFound = !StringUtil.isEmptyString(defectFoundArr[i]) ? defectFoundArr[i].trim()
							: "";
					final String defectFoundRmk = !StringUtil.isEmptyString(defectFoundRmkArr[i]) ? defectFoundRmkArr[i]
							.trim()
							: "";

					// #########################
					// General validation checks
					// ###########################
					if (StringUtil.isEmptyString(username)) {
						throw new UpdateWorkorderException("Username is empty.");
					}
					if (StringUtil.isEmptyString(password)) {
						throw new UpdateWorkorderException("Password is empty.");
					}
					if (StringUtil.isEmptyString(wonum)) {
						throw new UpdateWorkorderException("Work Order No is empty.");
					}
					if (StringUtil.isEmptyString(woStatus)) {
						throw new UpdateWorkorderException("Work Order Status is empty.");
					}

					// #########################

					logger.info("Updating Wonum[" + wonum + "] Status[" + woStatus + "] AcknowledgeDateTime["
							+ acknowledgeDateTime + "] ArrivalDateTime[" + arrivalDateTime + "] SecondArrivalDateTime["
							+ secondArrivalDateTime + "] CompleteDateTime[" + completeDateTime
							+ "] SecondCompleteDateTime[" + secondCompleteDateTime + "] actualFailureCode["
							+ actualFailureCode + "] ActualProblemCode[" + actualProblemCode + "] ActualCauseCode["
							+ actualCauseCode + "] ActualRemedyCode[" + actualRemedyCode + "] Weather[" + weather
							+ "] WorkType[" + workTypeArr[i] + "] ContractorRemark[" + ctRemark + "] Contractor["
							+ contractor + "] ITSCStaffName[" + itscStaffName + "] ITSCVerifyDateTime["
							+ itscVerifyDateTime + "] username[" + username + "] on " + new Date());

					if (wonum != null) {
						wonum = wonum.trim();

						// Uppercase the username
						final String loginID = username.toUpperCase();

						// Get site id
						final String siteid = getSiteID(wonum);

						// Find a correct Environment Condition for sites other than TLS
						final ArrayList weatherCondList = findEnvCond(map, siteid);

						// Find a correct labor from the username
						final String laborCode = findLabor(loginID, siteid);

						// Find a parent workorder
						boolean isParent = false;
						String parentWO = findParent(wonum, siteid);

						if (StringUtil.isEmptyString(parentWO)) {
							isParent = true;
							logger.info("Parent of wonum[" + wonum + "] is null, thus set the wonum as parent.");
							// if empty means is a parent
							parentWO = wonum;
						}

						String decryptedPass = "";
						try {
							decryptedPass = AESCrypt.decrypt(password, getSaltKey());
						} catch (Exception e) {
							logger.error("Error on AESCrypt.decrypt for password=" + password, e);
							e.printStackTrace();
						}

						logger.info("Retrieve MXSession for username[" + loginID + "].");
						mxsession.setHost(getAppServerName());
						mxsession.setUserName(loginID);
						mxsession.setPassword(decryptedPass);
						mxsession.setSite(siteid);
						mxsession.connect();

						logger.info("Find parent workorder wonum[" + parentWO + "].");

						final WOSetRemote wosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");

						final StringBuffer sqlWhere = new StringBuffer("(WONUM='" + parentWO + "'");
						if (Constants.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(worktype)) {
							sqlWhere.append(" or PARENT='" + parentWO + "' ");
						}
						sqlWhere.append(") ");
						sqlWhere.append("AND WORKTYPE='" + worktype + "' ");

						wosetremote.setWhere(sqlWhere.toString());
						logger.info("wosetremote.setWhere=" + wosetremote.getCompleteWhere());

						if (Constants.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(worktype)) {
							wosetremote.setOrderBy("PARENT ASC");
						}

						logger.info("Total records retrieved=" + wosetremote.count());
						if (wosetremote.count() <= 0) {
							throw new UpdateWorkorderException("No workorder[" + wonum + "] could not be retrieved.");
						}

						WORemote woremote = null;
						if (Constants.CORRECTIVE_MAINTENANCE.equalsIgnoreCase(worktype)) {

							for (int j = 0; (woremote = (WORemote) wosetremote.getMbo(j)) != null; j++) {
								final String wfid = woremote.getString("WFID");
								final String existingStatus = woremote.getString("STATUS");

								logger.info("existingStatus = " + existingStatus);
								// perform validation checks
								if (!existingStatus.equalsIgnoreCase(woStatus)
										&& !isMatchWorkflowStatus(xmlConfig.getWorkflowStatus(), siteid,
												existingStatus, woStatus)) {
									throw new WorkflowStatusNotMatchException(
											"Next available workflow status is not match.");
								}

								Date motion_ack_tm = null;
								Date motion_inprg_tm = null;
								Date second_motion_inprg_tm = null;
								Date motion_jobdone_tm = null;
								Date second_motion_jobdone_tm = null;
								Date itscVerifyTm = null;
								try {
									motion_ack_tm = DateUtil.toDate(acknowledgeDateTime, DateUtil.JAVA_DATE_FORMAT);
								} catch (DateFormatException de) {
									logger.error(
											"updateWOStatus() Encounter DateFormatException on acknowledgeDateTime["
													+ acknowledgeDateTime + "] upon parsing ", de);
									de.printStackTrace();
								}

								try {
									motion_inprg_tm = DateUtil.toDate(arrivalDateTime, DateUtil.JAVA_DATE_FORMAT);
								} catch (DateFormatException de) {
									logger.error("updateWOStatus() Encounter DateFormatException on arrivalDateTime["
											+ arrivalDateTime + "] upon parsing ", de);
									de.printStackTrace();
								}

								try {
									if (!StringUtil.isEmptyString(secondArrivalDateTime)) {
										second_motion_inprg_tm = DateUtil.toDate(secondArrivalDateTime,
												DateUtil.JAVA_DATE_FORMAT);
									}
								} catch (DateFormatException de) {
									logger.error(
											"updateWOStatus() Encounter DateFormatException on secondArrivalDateTime["
													+ secondArrivalDateTime + "] upon parsing ", de);
									de.printStackTrace();
								}

								try {
									motion_jobdone_tm = DateUtil.toDate(completeDateTime, DateUtil.JAVA_DATE_FORMAT);
								} catch (DateFormatException de) {
									logger.error("updateWOStatus() Encounter DateFormatException on completeDateTime["
											+ completeDateTime + "] upon parsing ", de);
									de.printStackTrace();
								}

								try {
									if (!StringUtil.isEmptyString(secondCompleteDateTime)) {
										second_motion_jobdone_tm = DateUtil.toDate(secondCompleteDateTime,
												DateUtil.JAVA_DATE_FORMAT);
									}
								} catch (DateFormatException de) {
									logger.error(
											"updateWOStatus() Encounter DateFormatException on secondCompleteDateTime["
													+ secondCompleteDateTime + "] upon parsing ", de);
									de.printStackTrace();
								}

								try {
									itscVerifyTm = DateUtil.toDate(itscVerifyDateTime, DateUtil.JAVA_DATE_FORMAT);
								} catch (DateFormatException de) {
									logger.error(
											"updateWOStatus() Encounter DateFormatException on itscVerifyDateTime["
													+ itscVerifyDateTime + "] upon parsing ", de);
									de.printStackTrace();
								}

								// Acknowledged time
								woremote.setValue("MAN_ACK_TM", motion_ack_tm, 11L);
								woremote.setValue("MOTION_ACK_TM", motion_ack_tm, 11L);

								// Arrival date/time
								woremote.setValue("MOTION_INPRG_TM", motion_inprg_tm, 11L);
								woremote.setValue("MAN_INPRG_TM", motion_inprg_tm, 11L);

								// Compute response duration
								final Date notify_dt = woremote.getDate("NOTIFY_DT");

								if (motion_inprg_tm != null && notify_dt != null) {
									long totalhours = motion_inprg_tm.getTime() - notify_dt.getTime();
									double response_dur = (double) totalhours / 1000.00 / 60.00 / 60.00;
									woremote.setValue("RESPONSE_DUR", response_dur);
								}

								// TLS - 2nd arrival date/time
								if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
									woremote.setValue("MOTION_INPRGSCD_TM", second_motion_inprg_tm, 11L);
									woremote.setValue("MAN_FINAL_TM", second_motion_inprg_tm, 11L);
								}

								// Actual Failure Class
								if (!StringUtil.isEmptyString(actualFailureCode)) {
									woremote.setValue("FAILURECODE", actualFailureCode, 11L);
								}

								// Actual Problem Code
								if (!StringUtil.isEmptyString(actualProblemCode)) {
									woremote.setValue("PROBLEMCODE", actualProblemCode, 11L);
								}

								// Actual Cause Code
								if (!StringUtil.isEmptyString(actualCauseCode)) {
									woremote.setValue("TSK_CAUSECODE", actualCauseCode, 11L);
								}

								// Actual Remedy Code
								if (!StringUtil.isEmptyString(actualRemedyCode)) {
									woremote.setValue("TSK_REMEDYCODE", actualRemedyCode, 11L);
								}

								// Weather Conditions
								String[] weathersArr = StringUtil.split(weather, ',');
								if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
									for (int k = 0; k < weathersArr.length; k++) {
										if (WeatherCondition.WEATHER_COND_DRIZZ.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_DRIZZ", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_DRIZZ", "N", 11L);
										}
										if (WeatherCondition.WEATHER_COND_HRAIN.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_HRAIN", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_HRAIN", "N", 11L);
										}
										if (WeatherCondition.WEATHER_COND_LIGHT.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_LIGHT", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_LIGHT", "N", 11L);
										}
										if (WeatherCondition.WEATHER_COND_RAIN.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_RAIN", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_RAIN", "N", 11L);
										}
										if (WeatherCondition.WEATHER_COND_SUNNY.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_SUNNY", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_SUNNY", "N", 11L);
										}
										if (WeatherCondition.WEATHER_COND_THUND.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_THUND", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_THUND", "N", 11L);
										}
										if (WeatherCondition.WEATHER_COND_CLOUDY.equalsIgnoreCase(weathersArr[k])) {
											woremote.setValue("WEATHER_COND_CLOUD", "Y", 11L);
										} else {
											woremote.setValue("WEATHER_COND_CLOUD", "N", 11L);
										}
									}
								} else {
									for (int k = 0; k < weathersArr.length; k++) {
										logger.info("weathers[" + k + "]=" + weathersArr[k]);

										for (final Iterator itr = weatherCondList.iterator(); itr.hasNext();) {
											final ArrayList tmplist = (ArrayList) itr.next();

											final Iterator itr1 = tmplist.iterator();
											if (itr1.hasNext()) {
												final DBVO dbVO = (DBVO) itr1.next();
												logger.info("dbVO.value=" + dbVO.getValue());
												if (weathersArr[k].equalsIgnoreCase(dbVO.getValue())
														|| !StringUtils.isEmptyString(dbVO.getValue())
														&& !StringUtils.isEmptyString(weathersArr[k])
														&& dbVO.getValue().toUpperCase().startsWith(
																weathersArr[k].toUpperCase())) {
													woremote.setValue("ENV_COND", dbVO.getValue(), 11L);
												}
											}
										}
									}
								}

								// Actual Job Completion Date/Time
								woremote.setValue("MOTION_JOBDONE_TM", motion_jobdone_tm, 11L);
								woremote.setValue("MAN_JOBDONE_TM", motion_jobdone_tm, 11L);

								// Compute downtime duration
								if (motion_jobdone_tm != null && notify_dt != null) {
									long totaldays = motion_jobdone_tm.getTime() - notify_dt.getTime(); // miliseconds
									double total_down_tm = (double) totaldays / 1000.00 / 60.00 / 60.00;
									woremote.setValue("DOWN_DUR", total_down_tm);
								}

								// Final Job Completion Date/Time for 2nd Contractor
								if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
									woremote.setValue("MOTION_JBDONSCD_TM", second_motion_jobdone_tm, 11L);
									woremote.setValue("MAN_JBDONE_FNL_TM", second_motion_jobdone_tm, 11L);
								}

								// ITSC staff name
								woremote.setValue("MT_VERIFY_NAME", itscStaffName, 11L);

								// ITSC verification Date/Time
								woremote.setValue("VER_DT", itscVerifyTm, 11L);

								// Contractor Remarks
								if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
									woremote.setValue("RMK_REMEDY", ctRemark, 11L);
								} else {
									woremote.setValue("RMK_CT", ctRemark, 11L);
								}

								// Contractor Name
								woremote.setValue("ENGINEER", contractor, 11L);

								// If status changed to JOBDONE or FAULTFOUND then need route to maintenace team
								if (WorkorderStatus.JOBDONE.equalsIgnoreCase(woStatus)
										|| WorkorderStatus.FAULTFOUND.equalsIgnoreCase(woStatus)) {
									woremote.setValue("ROUTE_TO_MTEAM", "Y", 11L);
								}

								// Save only if workflow id is not empty or status is not changed
								if (!StringUtil.isEmptyString(wfid) || existingStatus != null
										&& existingStatus.equalsIgnoreCase(woStatus)) {
									logger.info("Save workorder..");
									wosetremote.save();
								}

								// route workflow
								if (existingStatus != null && !existingStatus.equalsIgnoreCase(woStatus)) {
									routeWorkflow(woremote, mxsession, woStatus, laborCode);
								}
							}
						}
						// end of CM
						else if (Constants.PREVENTIVE_MAINTENANCE.equalsIgnoreCase(worktype)) {
							// get parent
							woremote = (WORemote) wosetremote.getMbo(0);

							if (!isParent) {
								WORemote child = null;
								final WOSetRemote childrenset = (WOSetRemote) woremote.getChildren();
								if (childrenset != null && childrenset.count() > 0) {
									for (int l = 0; l < childrenset.count(); l++) {
										child = (WORemote) childrenset.getMbo(l);

										if (wonum.equalsIgnoreCase(child.getString("WONUM"))) {
											woremote = child;
											break;
										}
									}
								}
							}

							final String existingStatus = woremote.getString("STATUS");
							logger.info("wonum = " + woremote.getString("WONUM"));

							Date motion_inprg_tm = null;
							Date motion_jobdone_tm = null;
							try {
								motion_inprg_tm = DateUtil.toDate(arrivalDateTime, DateUtil.JAVA_DATE_FORMAT);
							} catch (DateFormatException de) {
								logger.error("updateWOStatus() Encounter DateFormatException on arrivalDateTime["
										+ arrivalDateTime + "] upon parsing ", de);
								de.printStackTrace();
							}

							try {
								motion_jobdone_tm = DateUtil.toDate(completeDateTime, DateUtil.JAVA_DATE_FORMAT);
							} catch (DateFormatException de) {
								logger.error("updateWOStatus() Encounter DateFormatException on completeDateTime["
										+ completeDateTime + "] upon parsing ", de);
								de.printStackTrace();
							}

							if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
								if (motion_inprg_tm != null && motion_jobdone_tm != null
										&& motion_inprg_tm.compareTo(motion_jobdone_tm) <= 0) {
									// Actual Service Date/Time
									woremote.setValue("ACT_PM_DT", motion_inprg_tm, 11L);
								}

								// Actual Completion Date/Time
								woremote.setValue("ACT_COMP_DT", motion_jobdone_tm, 11L);
							} else {
								if (motion_inprg_tm != null && motion_jobdone_tm != null
										&& motion_inprg_tm.compareTo(motion_jobdone_tm) <= 0) {
									// Actual Service Date/Time
									woremote.setValue("ACT_STRT_PM_DT", motion_inprg_tm, 11L);
								}

								// Actual Completion Date/Time
								woremote.setValue("ACT_COMP_PM_DT", motion_jobdone_tm, 11L);
							}

							// Defect Found Check
							woremote.setValue("DEFECT_FOUND", defectFound, 11L);

							// Contractor Remark
							woremote.setValue("RMK_CT",
									!StringUtil.isEmptyString(ctRemark) ? ctRemark : defectFoundRmk, 11L);

							// Reported failure class
							if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
								woremote.setValue("REPT_FAILURECODE", actualFailureCode, 11L);
							} else {
								woremote.setValue("FAILURECODE", actualFailureCode, 11L);
							}

							// Reported problem code
							if (Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
								woremote.setValue("REPT_PROBLEMCODE", actualProblemCode, 11L);
							} else {
								woremote.setValue("PROBLEMCODE", actualProblemCode, 11L);
							}

							// Actual Cause Code
							if (!StringUtil.isEmptyString(actualCauseCode)) {
								woremote.setValue("TSK_CAUSECODE", actualCauseCode, 11L);
							}

							// Actual Remedy Code
							if (!StringUtil.isEmptyString(actualRemedyCode)) {
								woremote.setValue("TSK_REMEDYCODE", actualRemedyCode, 11L);
							}

							// Remarks
							// woremote.setValue("RMK", pdaWoChangesVO.getRmk(), 11L);

							// Contractor Name
							woremote.setValue("ENGINEER", contractor, 11L);

							// Save
							logger.info("Save pm workorder..");
							wosetremote.save();

							logger.info("PM existingStatus=" + existingStatus);
							if (existingStatus != null && !existingStatus.equalsIgnoreCase(woStatus)) {

								final WOSetRemote wosetremoteParent = (WOSetRemote) mxsession.getMboSet("WORKORDER");
								final StringBuffer sqlWhereParent = new StringBuffer("wonum='" + parentWO + "'");
								wosetremoteParent.setWhere(sqlWhereParent.toString());
								final WORemote woremoteParent = (WORemote) wosetremoteParent.getMbo(0);

								if (woremoteParent != null) {
									routeWorkflowForPM(woremoteParent, mxsession, woStatus, laborCode);
								}
							}
						}
					}
				} catch (WorkflowStatusNotMatchException wsnme) {
					exceptionMsg = wsnme.getMessage();
					logger.error("updateWorkorder() Encountered WorkflowStatusNotMatchException = ", wsnme);
					wsnme.printStackTrace();
				} catch (UpdateWorkorderException uwe) {
					exceptionMsg = uwe.getMessage();
					logger.error("updateWorkorder() Encountered UpdateWorkorderException = ", uwe);
					uwe.printStackTrace();
				} catch (SQLException sqle) {
					exceptionMsg = sqle.getMessage();
					logger.error("updateWorkorder() Encountered SQLException = ", sqle);
					sqle.printStackTrace();
				} catch (RemoteException e) {
					exceptionMsg = e.getMessage();
					logger.error("updateWorkorder() Encountered RemoteException = ", e);
					e.printStackTrace();
				} catch (MXException e) {
					// String stacktrace = UMHUtil.getStackTrace(e);
					exceptionMsg = e.getMessage();
					logger.error("updateWorkorder() Encountered MXException = ", e);
					e.printStackTrace();
				} catch (Throwable e) {
					// String stacktrace = UMHUtil.getStackTrace(e);
					exceptionMsg = e.getMessage();
					logger.error("updateWorkorder() Encountered Throwable = ", e);
					e.printStackTrace();
				} finally {
					if (mxsession != null && mxsession.isConnected()) {
						mxsession.disconnect();
					}

					final WorkorderVO workorderVO = new WorkorderVO();
					final List wonumList = workorderVO.getWonumList();
					wonumList.add(new DBVO("Result", (StringUtil.isEmptyString(exceptionMsg)) ? "1" : "0"));
					wonumList.add(new DBVO("ErrorCode", (!StringUtil.isEmptyString(exceptionMsg)) ? "ERR" : ""));
					wonumList.add(new DBVO("ErrorMsg", (StringUtil.isEmptyString(exceptionMsg)) ? ""
							: translateSTEErrorMsg(xmlConfig.getErrorMsgProp(), exceptionMsg, wonum)));
					wonumList.add(new DBVO("WONo", wonum));

					returnList.add(workorderVO);

				}
			}
		}

		return returnList;
	}

	public ArrayList createWO(final String siteid, final String eqnum, final String failureclass,
			final String problemcode, final String priority, final String notifydt, final String woremark,
			final String username, final String password) {

		final XMLConfigSingleton xmlConfig = XMLConfigSingleton.getInstance();
		final ArrayList returnList = new ArrayList();

		String exceptionMsg = "";
		String wonum = "";
		String childwonum = "";
		Date wonotifydate = null;

		// Get Maximo Session
		MXSession mxsession = MXSession.getSession();

		synchronized (mxsession) {
			try {

				// #########################
				// General validation checks
				// ###########################
				if (StringUtil.isEmptyString(siteid)) {
					throw new UpdateWorkorderException("Siteid is empty.");
				}
				if (StringUtil.isEmptyString(eqnum)) {
					throw new UpdateWorkorderException("Equipment is empty.");
				}
				if (StringUtil.isEmptyString(failureclass)) {
					throw new UpdateWorkorderException("Failure Code is empty.");
				}
				if (StringUtil.isEmptyString(problemcode)) {
					throw new UpdateWorkorderException("Problem Code is empty.");
				}
				if (StringUtil.isEmptyString(priority)) {
					throw new UpdateWorkorderException("Priority is empty.");
				}
				if (StringUtil.isEmptyString(notifydt)) {
					throw new UpdateWorkorderException("Fault Notification Time is empty.");
				}

				Date notifydate = null;
				try {
					notifydate = DateUtil.toDate(notifydt, DateUtil.JAVA_DATE_FORMAT);
				} catch (DateFormatException de) {
					logger.error("createWO() Encounter DateFormatException on FaultNotificationTime[" + notifydt
							+ "] upon parsing ", de);
					de.printStackTrace();
				}

				logger.info("Updating Siteid[" + siteid + "] Eqnum[" + eqnum + "] Failureclass[" + failureclass
						+ "] Problemcode[" + problemcode + "] Priority[" + priority + "] NotifyDate[" + notifydt
						+ "] on " + new Date());

				// Uppercase the username
				final String loginID = username.toUpperCase();

				String decryptedPass = "";
				try {
					decryptedPass = AESCrypt.decrypt(password, getSaltKey());
				} catch (Exception e) {
					logger.error("createWO() Error on AESCrypt.decrypt for password=" + password, e);
					e.printStackTrace();
				}

				logger.info("Retrieve MXSession for username[" + loginID + "].");
				mxsession.setHost(getAppServerName());
				mxsession.setUserName(loginID);
				mxsession.setPassword(decryptedPass);
				mxsession.setSite(siteid);
				mxsession.connect();

				// create parent workorder
				WOSetRemote mbosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");
				WORemote mboremote = (WORemote) mbosetremote.addAtEnd();

				if ("TLS".equalsIgnoreCase(siteid) || failureclass != null && failureclass.indexOf("GMP") != -1) {
					mboremote.setValue("WO9", "TSTWO", 11L);
					mboremote.setValue("WOJP1", "TSTWO", 11L);
					mboremote.setValue("LOC_TYP", "JUNCTION", 11L);
					// mboremote.setValue("LOCATION", location);
					mboremote.setValue("FAILURECODE", failureclass);
				}

				final String wo2 = LookUpVar("WO2", siteid);

				mboremote.setValue("wo2", wo2, 11L);
				// mboremote.setValue("EQPT_TYP", eqptTyp);

				if ("TLS".equalsIgnoreCase(siteid)) {
					mboremote.setValue("LOCATION", eqnum, 11L);
					
					final String intersecnum = findIntersection(eqnum, siteid);
					mboremote.setValue("INTERSEC_NUM", intersecnum, 11L);
			    } else {
				   mboremote.setValue("EQNUM", eqnum);
				}
				logger.debug("Priority " + priority);

				int wopriority = Integer.parseInt(priority);
				if (wopriority != 0) {
					mboremote.setValue("WOPRIORITY", wopriority);
					logger.debug("Priority mboremote.setValue(WOPRIORITY,Priority);" + wopriority);
				}

				mboremote.setValue("REPORTEDBY", loginID);
				mboremote.setValue("REPT_FAILURECODE", failureclass);
				mboremote.setValue("REPT_PROBLEMCODE", problemcode);
				mboremote.setValue("DESCRIPTION", woremark);
				mboremote.setValue("REPORTDATE", notifydate);
				// mboremote.setValue("TASKID_LONGDESCRIPTION", woremark);
				mboremote.setValue("FAULT_DETECT_DT", notifydate);
				// mboremote.setValue("ALARM_ID", Alarm_ID);
				// mboremote.setValue("REPT_NAM", Caller_Name);
				// mboremote.setValue("REPT_DT", CallerTimeD);
				// mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
				// logger.debug("REPT_TYPE " + ReptType);
				// mboremote.setValue("REPT_TYPE", ReptType);
				// logger.debug("CSO_NAME " + CSO_Name);
				// mboremote.setValue("CSO_NAME", CSO_Name);
				mboremote.setValue("WORKTYPE", "CM");
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("IS_CHARGEABLE", "N");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				wonum = mboremote.getString("WONUM");

				mbosetremote.save();

				/*
				 * Create Task Work Order
				 */
				logger.info("(createWO) Start Task ; WO Creation ; " + new java.util.Date());
				int taskid = 10;
				mboremote = (WORemote) mbosetremote.addAtEnd();

				if ("TLS".equalsIgnoreCase(siteid) || failureclass != null && failureclass.indexOf("GMP") != -1) {
					mboremote.setValue("WO9", "TSTWO", 11L);
					mboremote.setValue("WOJP1", "TSTWO", 11L);
					mboremote.setValue("LOC_TYP", "JUNCTION", 11L);
					// mboremote.setValue("LOCATION", location);
					mboremote.setValue("FAILURECODE", failureclass);
				}

				mboremote.setValue("wo2", wo2, 11L);
				mboremote.setValue("ISTASK", true, 11L);
				mboremote.setValue("TASKID", taskid, 11L);
				mboremote.setValue("PARENT", wonum, 11L);
				// mboremote.setValue("EQPT_TYP", eqptTyp);
				
				if ("TLS".equalsIgnoreCase(siteid)) {
					mboremote.setValue("LOCATION", eqnum, 11L);
					
					final String intersecnum = findIntersection(eqnum, siteid);
					mboremote.setValue("INTERSEC_NUM", intersecnum, 11L);
			    } else {
				   mboremote.setValue("EQNUM", eqnum);
				}
				mboremote.setValue("REPT_FAILURECODE", failureclass);
				mboremote.setValue("REPT_PROBLEMCODE", problemcode);
				if (wopriority != 0) {
					mboremote.setValue("WOPRIORITY", wopriority);
					logger.debug("Priority mboremote.setValue(WOPRIORITY,Priority);" + wopriority);
				}
				logger.debug("TASK Priority " + wopriority);

				mboremote.setValue("REPORTEDBY", loginID);
				mboremote.setValue("DESCRIPTION", woremark);
				mboremote.setValue("REPORTDATE", notifydate);
				// mboremote.setValue("TASKID_LONGDESCRIPTION", woremark);
				mboremote.setValue("FAULT_DETECT_DT", notifydate);
				// mboremote.setValue("ALARM_ID", Alarm_ID);
				// mboremote.setValue("REPT_NAM", Caller_Name);
				// mboremote.setValue("REPT_DT", CallerTimeD);
				// mboremote.setValue("REPT_CNTCT_NUM", Caller_Contact_No);
				// mboremote.setValue("REPT_TYPE", ReptType);
				// mboremote.setValue("CSO_NAME", CSO_Name);
				mboremote.setValue("WORKTYPE", "CM");
				mboremote.setValue("RECTIFY_STATUS", "N");
				mboremote.setValue("IS_CHARGEABLE", "N");
				mboremote.setValue("IS_VERIFIED_PM", "N", 11L);
				mboremote.setValue("HAS_FW_WO", "N", 11L);
				// mboremote.setValue("STATUS", "APPR", 11L);
				logger.debug("Before Save Set ");
				childwonum = mboremote.getString("WONUM");
				// wonotifydate = mboremote.getDate("NOTIFY_DT");
				mbosetremote.save();

				mbosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");
				mbosetremote.setWhere("wonum='" + wonum + "'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.setValue("WOJP1", "N", 11L);
				mbosetremote.save();

				mbosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");
				mbosetremote.setWhere("wonum='" + wonum + "'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.changeStatus("APPR", mxsession.getDate(), "AUTO APPR");
				mbosetremote.save();

				/*
				 * Initiate Workflow
				 */
				logger.debug("(createWO) End Task ; WO Creation ; " + new java.util.Date());
				logger.debug("(createWO) Start route ; WO Routing ; " + new java.util.Date());
				mbosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");
				mbosetremote.setWhere("wonum='" + wonum + "'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				mboremote.initiateWorkflow("AUTO ROUTE");
				mbosetremote.save();
				logger.debug("(createWO) End route ; WO Routing ; " + new java.util.Date());

				// get notify dt
				mbosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");
				mbosetremote.setWhere("wonum='" + wonum + "'");
				mboremote = (WORemote) mbosetremote.getMbo(0);
				wonotifydate = mboremote.getDate("NOTIFY_DT");

				logger.info("Date/Time Creation :" + new java.util.Date());
				logger.info("Work Order ID:" + wonum);

			} catch (UpdateWorkorderException uwe) {
				exceptionMsg = uwe.getMessage();
				logger.error("createWO() Encountered UpdateWorkorderException = ", uwe);
				uwe.printStackTrace();
			} catch (RemoteException e) {
				exceptionMsg = e.getMessage();
				logger.error("createWO() Encountered RemoteException = ", e);
				e.printStackTrace();
			} catch (MXException e) {
				// String stacktrace = UMHUtil.getStackTrace(e);
				exceptionMsg = e.getMessage();
				logger.error("createWO() Encountered MXException = ", e);
				e.printStackTrace();
			} catch (Throwable e) {
				exceptionMsg = e.getMessage();
				logger.error("createWO() Encountered Throwable = ", e);
				e.printStackTrace();
			} finally {
				if (mxsession != null && mxsession.isConnected()) {
					mxsession.disconnect();
				}

				System.out.println("wonotifydate =" + wonotifydate);
				String wonotifydateStr = "";
				if (wonotifydate != null) {
					try {
						wonotifydateStr = DateUtil.toString(DateUtil.toDate(DateUtil.toString(wonotifydate,
								DateUtil.ORACLE_DB_MBO_DATE_FORMAT), DateUtil.JAVA_DATE_FORMAT),
								DateUtil.JAVA_DATE_FORMAT);
					} catch (DateFormatException e) {
						logger.error("createWO() Encounter DateFormatException on FaultNotificationTime["
								+ wonotifydate + "] upon parsing ", e);
						e.printStackTrace();
					}
				}
				System.out.println("wonotifydateStr =" + wonotifydateStr);
				System.out.println("childwonum =" + childwonum);
				System.out.println("exceptionMsg =" + exceptionMsg);

				final WorkorderVO workorderVO = new WorkorderVO();
				final List wonumList = workorderVO.getWonumList();
				wonumList.add(new DBVO("Wonum", (StringUtil.isEmptyString(childwonum)) ? "" : childwonum));
				wonumList
						.add(new DBVO("Timestamp", (StringUtil.isEmptyString(wonotifydateStr)) ? "" : wonotifydateStr));
				wonumList.add(new DBVO("ErrorMsg", (StringUtil.isEmptyString(exceptionMsg)) ? ""
						: translateSTEErrorMsg(xmlConfig.getErrorMsgProp(), exceptionMsg, wonum)));

				returnList.add(workorderVO);
				System.out.println("size =" + wonumList.size());
				for (Iterator itr = wonumList.iterator(); itr.hasNext();) {
					DBVO dbvo = (DBVO) itr.next();
					System.out.println(dbvo.getColumnName() + " - " + dbvo.getValue());
				}
			}
		}

		logger.info("createWO() end.");

		return returnList;
	}

	private static final String LookUpVar(final String vartype, final String siteid) throws Exception {
		String varumhname = new String();

		if ("EMAS".equalsIgnoreCase(siteid)) {
			varumhname = "EMWO";
		} else if ("EA".equalsIgnoreCase(siteid)) {
			varumhname = "EARTWCON";
		} else if ("TLS".equalsIgnoreCase(siteid)) {
			varumhname = "TSTWO";
		} else if ("WVT".equalsIgnoreCase(siteid)) {
			varumhname = "WVTWOCM";
		}

		return varumhname;
	}

	/**
	 * Checks status change and match with the workflow status.
	 * 
	 * 
	 */
	private final boolean isMatchWorkflowStatus(final WorkflowStatus workflowStatus, final String siteId,
			final String currentStatus, final String updateStatus) {

		if (workflowStatus != null && workflowStatus.sites != null) {
			WorkflowStatus.Site site = null;
			try {
				site = (WorkflowStatus.Site) workflowStatus.sites.get(siteId);
			} catch (NullPointerException e) {
			}

			if (site != null && site.getStatus() != null) {
				for (final Iterator itr1 = site.getStatus().iterator(); itr1.hasNext();) {
					final WorkflowStatus.Status status = (WorkflowStatus.Status) itr1.next();
					if (status != null && status.getId() != null && status.getId().equalsIgnoreCase(currentStatus)
							&& status.getNextStatus() != null) {
						for (final Iterator itr2 = status.getNextStatus().iterator(); itr2.hasNext();) {
							final NextStatus nextStatus = (NextStatus) itr2.next();
							final String value = nextStatus.getStatus();

							if (value != null && value.equalsIgnoreCase(updateStatus)) {
								return true;
							}
						}
					}
				}
			}
		}

		return false;
	}

	public void routeWorkflow(final WORemote woremote, final MXSession mxsession, final String newStatus,
			final String laborCode) throws MXException, RemoteException {
		logger.info("Routing workflow..");

		final String contractorId = StringUtil.isEmptyString(laborCode) ? "" : laborCode;

		String wfid = woremote.getString("WFID");
		final String wonum = woremote.getString("WONUM");
		final String siteid = woremote.getString("SITEID");
		final String status = woremote.getString("STATUS");

		wfid = StringUtil.replace(wfid, ",", "");

		// only interested with parents only
		if (!StringUtil.isEmptyString(wfid)) {
			final String sql = "WFID = " + wfid + " AND RECORDKEY = '" + wonum
					+ "' AND ASSIGNSTATUS='ACTIVE' AND SITEID = '" + siteid + "' AND ASSIGNCODE='" + contractorId + "'";
			logger.debug("routeWorkflow() status => " + status);
			logger.debug("routeWorkflow() sql => " + sql);

			final WFAssignmentSetRemote wfAssignmentSetRemote = (WFAssignmentSetRemote) mxsession
					.getMboSet("WFASSIGNMENT");
			wfAssignmentSetRemote.setWhere(sql);

			final WFAssignmentRemote wfAssignmentRemote = (WFAssignmentRemote) wfAssignmentSetRemote.getMbo(0);
			if (wfAssignmentRemote != null) {
				final WFInstanceRemote wfinstanceremote = wfAssignmentRemote.getWFInstance();

				String assignID = wfAssignmentRemote.getString("ASSIGNID");
				assignID = StringUtil.replace(assignID, ",", "");
				logger.debug("routeWorkflow() assignID => " + assignID);

				final int processID = wfAssignmentRemote.getInt("PROCESSID");
				final String processrev = wfAssignmentRemote.getString("PROCESSREV");
				final String nodeid = wfAssignmentRemote.getString("NODEID");

				final StringBuffer sql1 = new StringBuffer("ProcessId = " + processID + "");
				sql1.append(" AND ProcessRev = '" + processrev + "'");
				sql1.append(" AND ActionValue = 'ACCEPT'");
				sql1.append(" AND OwnerNodeId = '" + nodeid + "'");
				logger.debug("routeWorkflow() sql1 => " + sql1);

				final WFActionSetRemote wfactionsetremote = (WFActionSetRemote) mxsession.getMboSet("WFACTION");
				wfactionsetremote.setWhere(sql1.toString());

				WFActionRemote wfactionremote = (WFActionRemote) wfactionsetremote.getMbo(0);
				if (wfactionremote != null) {
					String actionID = wfactionremote.getString("ACTIONID");
					final String memberNodeID = wfactionremote.getString("MEMBERNODEID");
					final String OwnerNodeId = wfactionremote.getString("OWNERNODEID");

					logger.debug("routeWorkflow() actionID[" + actionID + "], memberNodeID[" + memberNodeID
							+ "], ownerNodeId[" + OwnerNodeId + "]");

					final WFMboRemote wfmboremote = wfinstanceremote.getWFMbo();

					final String sql2 = "NodeId = " + OwnerNodeId + " AND ProcessId = " + processID
							+ " AND ProcessRev = '" + processrev + "'";
					logger.debug("sql2 => " + sql2);

					final WFNodeSetRemote wfnodesetremote = (WFNodeSetRemote) mxsession.getMboSet("WFNODE");
					wfnodesetremote.setWhere(sql2);

					final WFNodeRemote wfnoderemote = (WFNodeRemote) wfnodesetremote.getMbo(0);
					String title = (wfnoderemote != null) ? wfnoderemote.getString("TITLE") : "";
					logger.debug("routeWorkflow() title => " + title);

					// CHGSTAT is defined in the workflow
					if ("CHGSTAT".equalsIgnoreCase(title)) {
						// wfmboremote.addWorkflowNotification(null, userid, "test "+ wonum, "test "+ wonum);

						wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote
								.getString("ACTIONID"), "");

						final String sql3 = "ProcessId = " + processID + " AND OwnerNodeId = " + memberNodeID
								+ " AND ProcessRev = '" + processrev + "'";
						logger.debug("routeWorkflow() sql3 => " + sql3);

						final WFActionSetRemote wfactionsetremote2 = (WFActionSetRemote) mxsession
								.getMboSet("WFACTION");
						wfactionsetremote2.setWhere(sql3);

						WFActionRemote wfactionremote2 = null;
						for (int j = 0; (wfactionremote2 = (WFActionRemote) wfactionsetremote2.getMbo(j)) != null; j++) {
							final String action = wfactionremote2.getString("ACTION");

							// retrieve the correct action id based on the new status
							if ((WorkorderStatus.JOBDONE.equalsIgnoreCase(newStatus) && WorkflowAction.WF_JOBDONE
									.equalsIgnoreCase(action))
									|| (WorkorderStatus.PENDING.equalsIgnoreCase(newStatus) && WorkflowAction.WF_PENDING
											.equalsIgnoreCase(action))
									|| (WorkorderStatus.FAULTFOUND.equalsIgnoreCase(newStatus) && WorkflowAction.WF_FAULTFOUND
											.equalsIgnoreCase(action))
									|| (WorkorderStatus.WEOT.equalsIgnoreCase(newStatus) && WorkflowAction.WF_WEOT
											.equalsIgnoreCase(action))) {
								actionID = wfactionremote2.getString("ACTIONID");
								logger.info("routeWorkflow() " + newStatus + " actionID => " + actionID);

								wfactionremote = wfactionremote2;
							}
						}
					}

					wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote
							.getString("ACTIONID"), "");
				}
				wfAssignmentSetRemote.save();
			}
		} else {
			logger.info("routeWorkflow() WFID is empty.");
		}
	}

	public void routeWorkflowForPM(final WORemote woremote, final MXSession mxsession, final String newStatus,
			final String laborCode) throws MXException, RemoteException {
		logger.info("Routing PM workflow..");

		final String contractorId = StringUtil.isEmptyString(laborCode) ? "" : laborCode;

		String wfid = woremote.getString("WFID");
		final String wonum = woremote.getString("WONUM");
		final String siteid = woremote.getString("SITEID");
		final String status = woremote.getString("STATUS");

		wfid = StringUtil.replace(wfid, ",", "");

		// only interested with parents only
		if (!StringUtil.isEmptyString(wfid)) {
			final String sql = "WFID = " + wfid + " AND RECORDKEY = '" + wonum
					+ "' AND ASSIGNSTATUS='ACTIVE' AND SITEID = '" + siteid + "' AND ASSIGNCODE='" + contractorId + "'";
			logger.debug("routeWorkflowForPM() status => " + status);
			logger.debug("routeWorkflowForPM() sql => " + sql);

			final WFAssignmentSetRemote wfAssignmentSetRemote = (WFAssignmentSetRemote) mxsession
					.getMboSet("WFASSIGNMENT");
			wfAssignmentSetRemote.setWhere(sql);

			final WFAssignmentRemote wfAssignmentRemote = (WFAssignmentRemote) wfAssignmentSetRemote.getMbo(0);
			if (wfAssignmentRemote != null) {
				final WFInstanceRemote wfinstanceremote = wfAssignmentRemote.getWFInstance();

				String assignID = wfAssignmentRemote.getString("ASSIGNID");
				assignID = StringUtil.replace(assignID, ",", "");
				logger.debug("routeWorkflowForPM() assignID => " + assignID);

				final int processID = wfAssignmentRemote.getInt("PROCESSID");
				final String processrev = wfAssignmentRemote.getString("PROCESSREV");
				final String nodeid = wfAssignmentRemote.getString("NODEID");

				final StringBuffer sql1 = new StringBuffer("ProcessId = " + processID + "");
				sql1.append(" AND ProcessRev = '" + processrev + "'");

				// For PM action value is abit tricky
				if (Constants.EMAS_SITEID.equalsIgnoreCase(siteid)) {
					if (WorkorderStatus.FAULTFOUND.equalsIgnoreCase(newStatus)) {
						sql1.append(" AND ActionValue = 'ACCEPT'");
					} else if (WorkorderStatus.JOBDONE.equalsIgnoreCase(newStatus)) {
						sql1.append(" AND ActionValue = 'REJECT'");
					}
				} else if (Constants.EMASARTERIAL_SITEID.equalsIgnoreCase(siteid)
						|| Constants.WOODSVILLE_SITEID.equalsIgnoreCase(siteid)
						|| Constants.TRAFFICLIGHT_SITEID.equalsIgnoreCase(siteid)) {
					if (WorkorderStatus.FAULTFOUND.equalsIgnoreCase(newStatus)) {
						sql1.append(" AND ActionValue = 'ACCEPT'");
					} else if (WorkorderStatus.JOBDONE.equalsIgnoreCase(newStatus)) {
						sql1.append(" AND ActionValue = 'REJECT'");
					} else if (WorkorderStatus.INPRG.equalsIgnoreCase(newStatus)) {
						sql1.append(" AND ActionValue = 'ACCEPT'");
					}
				}

				sql1.append(" AND OwnerNodeId = '" + nodeid + "'");
				logger.debug("routeWorkflowForPM() sql1 => " + sql1);

				final WFActionSetRemote wfactionsetremote = (WFActionSetRemote) mxsession.getMboSet("WFACTION");
				wfactionsetremote.setWhere(sql1.toString());

				WFActionRemote wfactionremote = (WFActionRemote) wfactionsetremote.getMbo(0);
				if (wfactionremote != null) {
					String actionID = wfactionremote.getString("ACTIONID");
					final String memberNodeID = wfactionremote.getString("MEMBERNODEID");
					final String OwnerNodeId = wfactionremote.getString("OWNERNODEID");

					logger.debug("routeWorkflowForPM() actionID[" + actionID + "], memberNodeID[" + memberNodeID
							+ "], ownerNodeId[" + OwnerNodeId + "]");

					final WFMboRemote wfmboremote = wfinstanceremote.getWFMbo();

					final String sql2 = "NodeId = " + OwnerNodeId + " AND ProcessId = " + processID
							+ " AND ProcessRev = '" + processrev + "'";
					logger.debug("sql2 => " + sql2);

					final WFNodeSetRemote wfnodesetremote = (WFNodeSetRemote) mxsession.getMboSet("WFNODE");
					wfnodesetremote.setWhere(sql2);

					final WFNodeRemote wfnoderemote = (WFNodeRemote) wfnodesetremote.getMbo(0);
					String title = (wfnoderemote != null) ? wfnoderemote.getString("TITLE") : "";
					logger.debug("routeWorkflowForPM() title => " + title);

					// FAULTFOUND is defined in the workflow
					// if ("FAULTFOUND".equalsIgnoreCase(title)) {
					// // wfmboremote.addWorkflowNotification(null, userid, "test "+ wonum, "test "+ wonum);
					//
					// wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote
					// .getString("ACTIONID"), "");
					//
					// final String sql3 = "ProcessId = " + processID + " AND OwnerNodeId = " + OwnerNodeId
					// + " AND ProcessRev = '" + processrev + "'";
					// logger.debug("routeWorkflowForPM() sql3 => " + sql3);
					//
					// final WFActionSetRemote wfactionsetremote2 = (WFActionSetRemote) mxsession
					// .getMboSet("WFACTION");
					// wfactionsetremote2.setWhere(sql3);
					//
					// WFActionRemote wfactionremote2 = null;
					// for (int j = 0; (wfactionremote2 = (WFActionRemote) wfactionsetremote2.getMbo(j)) != null; j++) {
					// final String action = wfactionremote2.getString("ACTION");
					//
					// // retrieve the correct action id based on the new status
					// if ((WorkorderStatus.JOBDONE.equalsIgnoreCase(newStatus) && WorkflowAction.WF_JOBDONE
					// .equalsIgnoreCase(action))
					// || (WorkorderStatus.PENDING.equalsIgnoreCase(newStatus) && WorkflowAction.WF_PENDING
					// .equalsIgnoreCase(action))
					// || (WorkorderStatus.FAULTFOUND.equalsIgnoreCase(newStatus) && WorkflowAction.WF_FAULTFOUND
					// .equalsIgnoreCase(action))
					// || (WorkorderStatus.WEOT.equalsIgnoreCase(newStatus) && WorkflowAction.WF_WEOT
					// .equalsIgnoreCase(action))) {
					// actionID = wfactionremote2.getString("ACTIONID");
					// logger.info("routeWorkflowForPM" + newStatus + " actionID => " + actionID);
					//
					// wfactionremote = wfactionremote2;
					// }
					// }
					// }
					wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote
							.getString("ACTIONID"), "");

				}
				wfAssignmentSetRemote.save();
			}
		} else {
			logger.info("routeWorkflowForPM() WFID is empty.");
		}
	}

	private String translateSTEErrorMsg(final Properties errorMsgProp, final String errorMsg, final String wonum) {
		String returnMsg = errorMsg;

		if (errorMsg != null) {
			final int pos = returnMsg.indexOf("steworkorder#");
			if (pos != -1 && errorMsgProp != null
					&& errorMsgProp.containsKey(errorMsg.substring(pos + "steworkorder#".length()))) {
				returnMsg = (String) errorMsgProp.getProperty(errorMsg.substring(pos + "steworkorder#".length()));
				returnMsg = MessageFormat.format(returnMsg, new String[] { wonum });
				logger.info("Translated message for " + errorMsg + ": " + returnMsg);
			}
		}

		return returnMsg;
	}

	private final ArrayList findEnvCond(final Map map, final String siteid) {
		// -------------------------------------------------------
		final List dynaList = (List) map.get(getDynaListTableName() + ".xml");
		// -------------------------------------------------------

		final StringBuffer strbuff = createSelectQuery(dynaList);
		strbuff.append("FROM " + getSchemaDynaListTableName() + " ");
		strbuff.append("WHERE LIST_NAME = 'EnvCondWO' ");
		strbuff.append("AND DISABLED='N' ");

		// not empty site id
		if (!StringUtil.isEmptyString(siteid)) {
			strbuff.append("AND SITEID='" + siteid.toUpperCase() + "' ");
		}

		logger.info("findEnvCond() SQL execution..");

		final ArrayList returnList = super.executeQuery(strbuff.toString(), dynaList);

		return returnList;

	}

	private final String findLabor(final String loginID, final String siteid) throws UpdateWorkorderException,
			SQLException {
		final String findLaborSQL = "SELECT LABORCODE FROM " + getDBSchema() + "MAXUSERGROUPS WHERE USRNAME='"
				+ loginID + "' AND STATUS='ACTIVE' AND SITEID='" + siteid + "' AND EXPIRATION >= SYSDATE ";
		logger.info("Find labor for " + loginID);

		final CachedRowSet crs = super.executeQuery(findLaborSQL);

		String laborCode = null;
		if (crs != null && crs.next()) {
			laborCode = crs.getString(1);
		}

		if (crs == null || laborCode == null) {
			throw new UpdateWorkorderException("Unable to find a correct labor for the username[" + loginID + "].");
		}

		return laborCode;
	}

	private final String findParent(final String wonum, final String siteid) throws UpdateWorkorderException,
			SQLException {
		final String wonumSeqSQL = "SELECT PARENT FROM " + getDBSchema() + "WORKORDER WHERE WONUM='" + wonum
				+ "' AND SITEID='" + siteid + "' ";
		final CachedRowSet crs = super.executeQuery(wonumSeqSQL);

		String parentWO = null;
		if (crs != null && crs.next()) {
			parentWO = crs.getString(1);
		}

		// if (crs == null || parentWO == null) {
		// throw new UpdateWorkorderException("Unable to find a correct parent workorder from [" + wonum + "].");
		// }

		return parentWO;
	}
	
	private final String findIntersection(final String location, final String siteid) throws UpdateWorkorderException, SQLException {
		final String wonumSeqSQL = "SELECT INTERSEC_NUM FROM " + getDBSchema() + "LOCATIONS WHERE LOCATION='" + location
			+ "' AND SITEID='" + siteid + "' ";
		final CachedRowSet crs = super.executeQuery(wonumSeqSQL);
		
		String intersection = null;
		if (crs != null && crs.next()) {
			intersection = crs.getString(1);
		}
		
		return intersection;
	}
	
	private final String getSiteID(final String wonum) {
		String siteid = "";
		if (wonum.startsWith("EM")) {
			siteid = Constants.EMAS_SITEID;
		} else if (wonum.startsWith("TL")) {
			siteid = Constants.TRAFFICLIGHT_SITEID;
		} else if (wonum.startsWith(Constants.WOODSVILLE_SITEID)) {
			siteid = Constants.WOODSVILLE_SITEID;
		} else if (wonum.startsWith(Constants.EMASARTERIAL_SITEID)) {
			siteid = Constants.EMASARTERIAL_SITEID;
		}

		return siteid;
	}

	public String getTableName() {
		return Constants.WORKORDER_TABLE;
	}

	private String getDynaListTableName() {
		return Constants.DYNALIST_TABLE;
	}

	private String getSchemaDynaListTableName() {
		return getDBSchema() + Constants.DYNALIST_TABLE;
	}

	private String getTempTableName() {
		return getTableName() + Constants.MOTION_TABLE;
	}

	public String getSchemaAndTableName() {
		return getDBSchema() + getTempTableName();
	}

	private String getDbUsername() {
		return dbUsername;
	}

	public void setDbUsername(final String dbUsername) {
		this.dbUsername = dbUsername;
	}

	private String getDbPassword() {
		return dbPassword;
	}

	public void setDbPassword(final String dbPassword) {
		this.dbPassword = dbPassword;
	}

	private String getAppServerName() {
		return appServerName;
	}

	public void setAppServerName(final String appServerName) {
		this.appServerName = appServerName;
	}

	private int getRowsLimit() {
		return rowsLimit;
	}

	public void setRowsLimit(int rowsLimit) {
		this.rowsLimit = rowsLimit;
	}

	private String getSaltKey() {
		return saltKey;
	}

	public void setSaltKey(String saltKey) {
		this.saltKey = saltKey;
	}
}
