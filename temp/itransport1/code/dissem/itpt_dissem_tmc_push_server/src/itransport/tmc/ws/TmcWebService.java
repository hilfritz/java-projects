package itransport.tmc.ws;

import itransport.tmc.dataobject.FileWrapper;
import itransport.tmc.dataobject.TmcUserDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.logging.LogPushFailures;
import itransport.tmc.logging.LogPushServices;
import itransport.tmc.logic.TmcLocationTableHandler;
import itransport.tmc.logic.TmcXmlHandler;
import itransport.tmc.logic.TriggerTmcPushHandler;
import itransport.tmc.utils.StartupUtil;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.util.List;

import org.apache.log4j.Logger;

public class TmcWebService {
	private static final Logger	log	= Logger.getLogger(TmcWebService.class);

	/**
	 * Initialization during startup
	 */
	static {
		if (TmcPushConfigs.getCurrentPushMode().equals("EXTERNAL")){
			try {
				StartupUtil.startSocketListener();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else if (TmcPushConfigs.getCurrentPushMode().equals("INTERNAL")){
			StartupUtil.initAll();
		}
		else {
			log.error("Invalid Mode");
		}
	}

	/**
	 * Helper method to handle the retrieval of TMC xml file
	 * 
	 * @param username
	 * @param password
	 * @param tmcType
	 * @return
	 */
	private FileWrapper handleGetTmcXml(String username, String password, String tmcType) {
		FileWrapper xmlFile = null;

		try {
			String ipAddress = TmcUtil.getClientIpAddress();
			LogPushServices.logAccessToWebService(ipAddress, username, tmcType);

			// If user is allowed to access this web service, return TMC message
			if (TmcUtil.isAllowedToAccessWebService(ipAddress, username, password, tmcType)) {
				if (TmcConstants.TMC_TYPE_INCIDENT.equals(tmcType)) {
					xmlFile = TmcXmlHandler.getIncidentTmcXml();
				} else if (TmcConstants.TMC_TYPE_PGS.equals(tmcType)) {
					xmlFile = TmcXmlHandler.getPgsTmcXml();
				} else if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)) {
					xmlFile = TmcXmlHandler.getTechAlarmTmcXml();
				} else if (TmcConstants.TMC_TYPE_TRAFFIC_SPEED.equals(tmcType)) {
					xmlFile = TmcXmlHandler.getTrafficSpeedTmcXml();
				} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME.equals(tmcType)) {
					xmlFile = TmcXmlHandler.getTravelTimeTmcXml();
				} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME_EA.equals(tmcType)) {
					xmlFile = TmcXmlHandler.getEATravelTimeTmcXml();
				}

				// If file is ready to be send back, log the filename
				if (xmlFile != null) {
					LogPushServices.logXmlToClient(ipAddress, username, tmcType, xmlFile.getFilename());
				}
			}
		} catch (Exception ex) {
			if (TmcConstants.TMC_TYPE_INCIDENT.equals(tmcType)) {
				log.error("Error in getIncidentTmc: username=" + username + ", password=" + password, ex);
			} else if (TmcConstants.TMC_TYPE_PGS.equals(tmcType)) {
				log.error("Error in getPgsTmc: username=" + username + ", password=" + password, ex);
			} else if (TmcConstants.TMC_TYPE_TECH_ALARM.equals(tmcType)) {
				log.error("Error in getTechAlarmTmc: username=" + username + ", password=" + password, ex);
			} else if (TmcConstants.TMC_TYPE_TRAFFIC_SPEED.equals(tmcType)) {
				log.error("Error in getTrafficSpeedTmc: username=" + username + ", password=" + password, ex);
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME.equals(tmcType)) {
				log.error("Error in getTravelTimeTmc: username=" + username + ", password=" + password, ex);
			} else if (TmcConstants.TMC_TYPE_TRAVEL_TIME_EA.equals(tmcType)) {
				log.error("Error in getEATravelTimeTmc: username=" + username + ", password=" + password, ex);
			}else {
				log.error("Error in handleGetTmcXml: tmcType=" + tmcType + " username=" + username + ", password="
							+ password, ex);
			}
			xmlFile = null;
		}

		return xmlFile;
	}

	/**
	 * Client login, will return list of subscribed services if login success
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public String[] clientLogin(String username, String password) {
		try {
			String ipAddress = TmcUtil.getClientIpAddress();
			LogPushServices.logAccessForClientLogin(ipAddress, username);

			TmcUserDO user = TmcDAO.tmcUserLogin(username, password, ipAddress);

			// Login success
			if (user != null) {

				// If user account is not active
				if (!user.isActive()) {
					LogPushFailures.logLoginFailedDueToDeactivated(username, ipAddress);
					return null;
				} else {

					// Get subscribed services and send back to client
					List<String> result = TmcDAO.getUserSubscribedServices(user.getUserId());
					return result.toArray(new String[0]);
				}
			} else {
				LogPushFailures.logLoginFailed(username, ipAddress);
				return null;
			}
		} catch (Exception ex) {
			log.error("Error in clientLogin: username=" + username + ", password=" + password, ex);
			return null;
		}
	}

	/**
	 * Client will call this method to indicate that the client is still running
	 * 
	 * @param username
	 * @param password
	 */
	public void keepAlive(String username, String password) {
		try {
			String ipAddress = TmcUtil.getClientIpAddress();
			LogPushServices.logAccessForClientKeepAlive(ipAddress, username);

			TmcUserDO user = TmcDAO.tmcUserLogin(username, password, ipAddress);

			// Login success
			if (user != null) {

				// If user account is not active
				if (!user.isActive()) {
					LogPushFailures.logAccessDeniedForKeepAlive(ipAddress, username);
				}
			} else {
				LogPushFailures.logAccessDeniedForKeepAlive(ipAddress, username);
			}
		} catch (Exception ex) {
			log.error("Error in keepAlive: username=" + username + ", password=" + password, ex);
		}
	}

	/**
	 * Get the current copy of Incident in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getIncidentTmc(String username, String password) {
		String tmcType = TmcConstants.TMC_TYPE_INCIDENT;
		return handleGetTmcXml(username, password, tmcType);
	}

	/**
	 * Get the current copy of PGS in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getPgsTmc(String username, String password) {
		String tmcType = TmcConstants.TMC_TYPE_PGS;
		return handleGetTmcXml(username, password, tmcType);
	}

	/**
	 * Get the current copy of Technical Alarm in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getTechAlarmTmc(String username, String password) {
		String tmcType = TmcConstants.TMC_TYPE_TECH_ALARM;
		return handleGetTmcXml(username, password, tmcType);
	}

	/**
	 * Get the current copy of Traffic Speed in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getTrafficSpeedTmc(String username, String password) {
		String tmcType = TmcConstants.TMC_TYPE_TRAFFIC_SPEED;
		return handleGetTmcXml(username, password, tmcType);
	}

	/**
	 * Get the current copy of Travel Time in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getTravelTimeTmc(String username, String password) {
		String tmcType = TmcConstants.TMC_TYPE_TRAVEL_TIME;
		return handleGetTmcXml(username, password, tmcType);
	}
	
	/**
	 * Get the current copy of EA Travel Time in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getEATravelTimeTmc(String username, String password) {
		String tmcType = TmcConstants.TMC_TYPE_TRAVEL_TIME_EA;
		return handleGetTmcXml(username, password, tmcType);
	}

	/**
	 * Get the current copy of Travel Time in TMC message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getLocationTableTmc(String username, String password) {
		FileWrapper locationTableFile = null;

		try {
			String ipAddress = TmcUtil.getClientIpAddress();
			LogPushServices.logAccessToWebService(ipAddress, username, TmcConstants.TMC_TYPE_LOCATION_TABLE);

			// If user is allowed to access this web service, return Location
			// Table
			if (TmcUtil.isAllowedToAccessWebService(ipAddress, username, password, TmcConstants.TMC_TYPE_LOCATION_TABLE)) {
				locationTableFile = TmcLocationTableHandler.getLocationTableZipFile();

				// If file is ready to be send back, log the filename
				if (locationTableFile != null) {
					LogPushServices.logLocationTableToClient(ipAddress, username, locationTableFile.getFilename());
				}
			}
		} catch (Exception ex) {
			log.error("Error in getLocationTableTmc: username=" + username + ", password=" + password, ex);
		}
		return locationTableFile;
	}

	/**
	 * Call this method to trigger generation of TMC message and push to
	 * subscribed users
	 * 
	 * @param username
	 * @param password
	 * @param tmcType
	 */
	public void triggerTmcPush(String username, String password, String tmcType) {
		try {
			String ipAddress = TmcUtil.getClientIpAddress();
			LogPushServices.logAccessToTriggerPush(ipAddress, username, tmcType);

			// If allowed to trigger TMC Push
			if (TmcUtil.isAllowedToTriggerTmcPush(ipAddress, username, password, tmcType)) {
				// Handle the triggering of TMC Push
				TriggerTmcPushHandler.handleTriggerTmcPush(tmcType);
			}
		} catch (Exception ex) {
			log.error("Error in triggerTmcPush: username=" + username + ", password=" + password + ", tmcType="
						+ tmcType, ex);
		}
	}

	/**
	 * Call this method to trigger pushing of TMC Location Table to subscribed
	 * users
	 * 
	 * @param username
	 * @param password
	 */
	public void triggerTmcLocationTablePush(String username, String password) {
		try {

			String ipAddress = TmcUtil.getClientIpAddress();
			LogPushServices.logAccessToTriggerLocationTablePush(ipAddress, username);

			// If allowed to trigger Location Table Push
			if (TmcUtil.isAllowedToTriggerLocationTablePush(ipAddress, username, password)) {
				// Handle the triggering of Location Table Push
				TriggerTmcPushHandler.handleTmcLocationTable(TmcConstants.TMC_TYPE_LOCATION_TABLE);
			}
		} catch (Exception ex) {
			log.error("Error in triggerTmcLocationTablePush: username=" + username + ", password=" + password, ex);
		}
	}
}
