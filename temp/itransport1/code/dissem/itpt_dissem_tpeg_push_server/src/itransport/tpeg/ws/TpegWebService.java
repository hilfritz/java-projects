package itransport.tpeg.ws;

import itransport.tpeg.dataobject.FileWrapper;
import itransport.tpeg.dataobject.TpegUserDO;
import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.logging.LogPushFailures;
import itransport.tpeg.logging.LogPushServices;
import itransport.tpeg.logic.TpegXmlHandler;
import itransport.tpeg.logic.TriggerTpegPushHandler;
import itransport.tpeg.utils.StartupUtil;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegPushConfigs;
import itransport.tpeg.utils.TpegUtil;

import java.util.List;

import org.apache.log4j.Logger;

public class TpegWebService {
	private static final Logger	log	= Logger.getLogger(TpegWebService.class);

	/**
	 * Initialization during startup
	 */
	static {
		if (TpegPushConfigs.getCurrentPushMode().equals("EXTERNAL")){
			try {
				StartupUtil.startSocketListener();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else if (TpegPushConfigs.getCurrentPushMode().equals("INTERNAL")) {
			StartupUtil.initAll();
		}
		else
		{
			log.error("Invalid Mode");
		}
	}

	/**
	 * Helper method to handle the retrieval of TPEG xml file
	 * 
	 * @param username
	 * @param password
	 * @param tpegType
	 * @return
	 */
	private FileWrapper handleGetTpegXml(String username, String password, String tpegType) {
		FileWrapper xmlFile = null;

		try {
			String ipAddress = TpegUtil.getClientIpAddress();
			LogPushServices.logAccessToWebService(ipAddress, username, tpegType);

			// If user is allowed to access this web service, return TPEG
			// message
			if (TpegUtil.isAllowedToAccessWebService(ipAddress, username, password, tpegType)) {
				if (TpegConstants.TPEG_TYPE_INCIDENT.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getIncidentTpegXml();
				} else if (TpegConstants.TPEG_TYPE_TECH_ALARM.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getTechAlarmTpegXml();
				} else if (TpegConstants.TPEG_TYPE_TRAFFIC_SPEED.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getTrafficSpeedTpegXml();
				} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getTravelTimeTpegXml();
				} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getEATravelTimeTpegXml();
				} else if (TpegConstants.TPEG_TYPE_ROADWORK.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getRoadworkTpegXml();
				} else if (TpegConstants.TPEG_TYPE_PLANNED_ROADWORK.equals(tpegType)) {
					xmlFile = TpegXmlHandler.getPlannedRoadworkTpegXml();
				}

				// If file is ready to be send back, log the filename
				if (xmlFile != null) {
					LogPushServices.logXmlToClient(ipAddress, username, tpegType, xmlFile.getFilename());
				}
			}
		} catch (Exception ex) {
			if (TpegConstants.TPEG_TYPE_INCIDENT.equals(tpegType)) {
				log.error("Error in getIncidentTpegXml: username=" + username + ", password=" + password, ex);
			} else if (TpegConstants.TPEG_TYPE_TECH_ALARM.equals(tpegType)) {
				log.error("Error in getTechAlarmTpegXml: username=" + username + ", password=" + password, ex);
			} else if (TpegConstants.TPEG_TYPE_TRAFFIC_SPEED.equals(tpegType)) {
				log.error("Error in getTrafficSpeedTpegXml: username=" + username + ", password=" + password, ex);
			} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME.equals(tpegType)) {
				log.error("Error in getTravelTimeTpegXml: username=" + username + ", password=" + password, ex);
			} else if (TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA.equals(tpegType)) {
				log.error("Error in getEATravelTimeTpegXml: username=" + username + ", password=" + password, ex);
			} else if (TpegConstants.TPEG_TYPE_ROADWORK.equals(tpegType)) {
				log.error("Error in getRoadworkTpegXml: username=" + username + ", password=" + password, ex);
			} else if (TpegConstants.TPEG_TYPE_PLANNED_ROADWORK.equals(tpegType)) {
				log.error("Error in getPlannedRoadworkTpegXml: username=" + username + ", password=" + password, ex);
			} else {
				log.error("Error in handleGetTpegXml: tpegType=" + tpegType + " username=" + username + ", password="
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
			String ipAddress = TpegUtil.getClientIpAddress();
			LogPushServices.logAccessForClientLogin(ipAddress, username);

			TpegUserDO user = TpegDAO.tpegUserLogin(username, password, ipAddress);

			// Login success
			if (user != null) {

				// If user account is not active
				if (!user.isActive()) {
					LogPushFailures.logLoginFailedDueToDeactivated(username, ipAddress);
					return null;
				} else {

					// Get subscribed services and send back to client
					List<String> result = TpegDAO.getUserSubscribedServices(user.getUserId());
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
			String ipAddress = TpegUtil.getClientIpAddress();
			LogPushServices.logAccessForClientKeepAlive(ipAddress, username);

			TpegUserDO user = TpegDAO.tpegUserLogin(username, password, ipAddress);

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
	 * Get the current copy of Incident in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getIncidentTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_INCIDENT;
		return handleGetTpegXml(username, password, tpegType);
	}

	/**
	 * Get the current copy of Technical Alarm in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getTechAlarmTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_TECH_ALARM;
		return handleGetTpegXml(username, password, tpegType);
	}

	/**
	 * Get the current copy of Traffic Speed in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getTrafficSpeedTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_TRAFFIC_SPEED;
		return handleGetTpegXml(username, password, tpegType);
	}

	/**
	 * Get the current copy of Travel Time in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getTravelTimeTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_TRAVEL_TIME;
		return handleGetTpegXml(username, password, tpegType);
	}
	
	/**
	 * Get the current copy of EA Travel Time in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getEATravelTimeTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_TRAVEL_TIME_EA;
		return handleGetTpegXml(username, password, tpegType);
	}

	/**
	 * Get the current copy of Roadwork in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getRoadworkTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_ROADWORK;
		return handleGetTpegXml(username, password, tpegType);
	}

	/**
	 * Get the current copy of Planned Roadwork in TPEG message format.
	 * 
	 * File is in GZip format.
	 * 
	 * @param username
	 * @param password
	 * @return
	 */
	public FileWrapper getPlannedRoadworkTpeg(String username, String password) {
		String tpegType = TpegConstants.TPEG_TYPE_PLANNED_ROADWORK;
		return handleGetTpegXml(username, password, tpegType);
	}

	/**
	 * Call this method to trigger generation of TPEG message and push to
	 * subscribed users
	 * 
	 * @param username
	 * @param password
	 * @param tpegType
	 */
	public void triggerTpegPush(String username, String password, String tpegType) {
		try {
			String ipAddress = TpegUtil.getClientIpAddress();
			LogPushServices.logAccessToTriggerPush(ipAddress, username, tpegType);

			// If allowed to trigger TPEG Push
			if (TpegUtil.isAllowedToTriggerTpegPush(ipAddress, username, password, tpegType)) {
				// Handle the triggering of TPEG Push
				TriggerTpegPushHandler.handleTriggerTpegPush(tpegType);
			}
		} catch (Exception ex) {
			log.error("Error in triggerTpegPush: username=" + username + ", password=" + password + ", tpegType="
						+ tpegType, ex);
		}
	}
}
