package itransport.sysaw.corba;

import itransport.OctetListHolder;
import itransport.StringListHolder;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.utils.TiHubConstant;
import itransport.utils.FileUtil;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.omg.CORBA.ShortHolder;

public class SYS_TIMImpl extends SysawTimInterfacePOA {
	private static final Logger	log								= Logger.getLogger(SYS_TIMImpl.class);

	// Create User
	public static final int		CREATE_USER_SUCCESS				= 0;
	public static final int		CREATE_USER_FAIL_UNKNOWN_ERROR	= 2;

	// Load User
	public static final int		LOAD_USER_SUCCESS				= 0;
	public static final int		LOAD_USER_FAIL_UNKNOWN_ERROR	= 2;

	// Update User
	public static final int		UPDATE_USER_SUCCESS				= 0;
	public static final int		UPDATE_USER_FAIL_UNKNOWN_ERROR	= 2;

	@Override
	public boolean SYSAW_TIM_CORBA_Status_Check() {
		// only return true to ensure the communication works
		return true;
	}

	@Override
	public boolean SYSAW_TIM_AppUpgrade(String moduleName, String dest, byte[] appFile) {
		boolean isOk = false;

		try {
			// OIE
			if (moduleName.equals(TiHubConstant.getOIMModuleName())) {
				// send the appFile and destination folder to OIE
				if (TiHubCommonCorba.getOIEServer() == null) {
					log.warn("OIE Corba server not ready. Operation aborted.");
					isOk = false;
				} else {
					isOk = TiHubCommonCorba.getOIEServer().DO_AppUpgrade(dest, appFile);
				}

				// TIM (internal)
			} else if (moduleName.equals(TiHubConstant.getTIMModuleName())) {
				// save the file into the dest folder
				try {
					FileUtil.saveFileToDisc(dest, appFile);
					isOk = true;
				} catch (IOException exc) {
					isOk = false;
				}

				// TEM
			} else if (moduleName.equals(TiHubConstant.getTEMModuleName())) {
				// send the updated pptyFile to TEM
				if (TiHubCommonCorba.getTEMServer() == null) {
					log.warn("TEM Corba server not ready. Operation aborted.");
					isOk = false;

				} else {
					isOk = TiHubCommonCorba.getTEMServer().DI_AppUpgrade(dest, appFile);

				}

				// SIM
			} else if (moduleName.equals(TiHubConstant.getSIMModuleName())) {
				// send the updated pptyFile to SIM
				if (TiHubCommonCorba.getSIMServer() == null) {
					log.warn("SIM Corba server not ready. Operation aborted.");
					isOk = false;
				} else {
					isOk = TiHubCommonCorba.getSIMServer().DS_AppUpgrade(dest, appFile);
				}

				// Dissem
			} else if (moduleName.equals(TiHubConstant.getDissemModuleName())) {
				if (TiHubCommonCorba.getDISSServer() == null) {
					log.warn("Dissem Corba server not ready. Operation aborted.");
					isOk = false;

				} else {
					isOk = TiHubCommonCorba.getDISSServer().DD_AppUpgrade(dest, appFile);
				}
			}

			return isOk;

		} catch (Exception exc) {

			log.error("Exception in application upgrade.", exc);
		}

		return false;
	}

	@Override
	public boolean SYSAW_TIM_ChangeDissemIRStatus(int irID, boolean newStatus) {
		if (TiHubCommonCorba.getDISSServer() == null) {
			log.warn("Dissem Corba server not ready for SYSAW_TIM_ChangeDissemIRStatus. The operation couldn't be done. IRID="
						+ irID);

		} else {
			return TiHubCommonCorba.getDISSServer().DD_ChangeDissemIRStatus(irID, newStatus);
		}
		return false;
	}

	@Override
	public boolean SYSAW_TIM_ChangeDissemTechAlarmsStatus(String alrmID, boolean newStatus) {
		if (TiHubCommonCorba.getDISSServer() == null) {
			log.warn("Dissem Corba server not ready for SYSAW_TIM_ChangeDissemTechAlarmsStatus. The operation couldn't be done. AlarmId="
						+ alrmID);

		} else {
			return TiHubCommonCorba.getDISSServer().DD_ChangeDissemTechAlarmsStatus(alrmID, newStatus);
		}
		return false;
	}

	@Override
	public int SYSAW_TIM_CreateDissemUser(String service, DissemUser newUser) {
		int result = CREATE_USER_FAIL_UNKNOWN_ERROR;

		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_CreateDissemUser(service, newUser);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_CreateDissemUser Operation aborted.");
			}
		} catch (Exception ex) {
			log.error("Error in SYSAW_TIM_CreateDissemUser", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = CREATE_USER_FAIL_UNKNOWN_ERROR;
		}

		return result;
	}

	@Override
	public boolean SYSAW_TIM_GetAllDissemAlarm(DissemAlarmSeqHolder dissemAlarmList) {
		if (TiHubCommonCorba.getDISSServer() == null) {
			log.warn("Dissem Corba server not ready for SYSAW_TIM_GetAllDissemAlarm.");

		} else {
			return TiHubCommonCorba.getDISSServer().DD_GetAllDissemAlarm(dissemAlarmList);
		}
		return false;
	}

	@Override
	public boolean SYSAW_TIM_GetAllDissemIRs(DissemIRSeqHolder dissemIRList) {
		if (TiHubCommonCorba.getDISSServer() == null) {
			log.warn("Dissem Corba server not ready for SYSAW_TIM_GetAllDissemIRs.");

		} else {
			return TiHubCommonCorba.getDISSServer().DD_GetAllDissemIRs(dissemIRList);
		}
		return false;
	}

	@Override
	public int SYSAW_TIM_GetDissemUserAccountInfo(String userName, String service, DissemUserHolder user) {
		int result = LOAD_USER_FAIL_UNKNOWN_ERROR;

		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_GetDissemUserAccountInfo(userName, service, user);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_GetDissemUserAccountInfo Operation aborted.");
			}
		} catch (Exception ex) {
			log.error("Error in SYSAW_TIM_GetDissemUserAccountInfo", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = UPDATE_USER_FAIL_UNKNOWN_ERROR;
		}

		if (result != LOAD_USER_SUCCESS) {
			user.value = new DissemUser();
			user.value.cameraIDs = new String[0];
			user.value.dataTypes = new String[0];
			user.value.staticFiles = new String[0];
		}

		return result;
	}

	@Override
	public boolean SYSAW_TIM_PropertiesFile_Get(String moduleName, String pptyFileName, OctetListHolder pptyFile) {

		byte[] ppty;
		OctetListHolder pptyFileOct = new OctetListHolder();
		boolean isOk = false;

		try {
			// OIE
			if (moduleName.equals(TiHubConstant.getOIMModuleName())) {
				if (TiHubCommonCorba.getOIEServer() == null) {
					log.warn("OIE Corba server not ready. Couldn't get the property file " + pptyFileName);
				} else {
					isOk = TiHubCommonCorba.getOIEServer().DO_Get_PptyFile(pptyFileName, pptyFileOct);
				}

				// TIM
			} else if (moduleName.equals(TiHubConstant.getTIMModuleName())) {
				ppty = FileUtil.getFile(TiHubConstant.getPptyFilePath() + pptyFileName);
				pptyFileOct.value = ppty;
				isOk = true;

				// TEM
			} else if (moduleName.equals(TiHubConstant.getTEMModuleName())) {
				if (TiHubCommonCorba.getTEMServer() == null) {
					log.warn("TEM Corba server not ready. Couldn't get the property file " + pptyFileName);

				} else {
					isOk = TiHubCommonCorba.getTEMServer().DI_Get_PptyFile(pptyFileName, pptyFileOct);
				}

				// SIM
			} else if (moduleName.equals(TiHubConstant.getSIMModuleName())) {
				if (TiHubCommonCorba.getSIMServer() == null) {
					log.warn("SIM Corba server not ready. Couldn't get the property file " + pptyFileName);

				} else {
					isOk = TiHubCommonCorba.getSIMServer().DS_Get_PptyFile(pptyFileName, pptyFileOct);
				}

				// Dissem
			} else if (moduleName.equals(TiHubConstant.getDissemModuleName())) {
				if (TiHubCommonCorba.getDISSServer() == null) {
					log.warn("Diss Corba server not ready. Couldn't get the property file " + pptyFileName);
				} else {
					isOk = TiHubCommonCorba.getDISSServer().DD_Get_PptyFile(pptyFileName, pptyFileOct);
				}
			} else {
				log.warn("The property file couldn't be retrieved. Unknow module " + moduleName);
			}

			if (isOk) {
				pptyFile.value = pptyFileOct.value;
			}

		} catch (Exception exc) {
			log.error("Exception in getting property file " + pptyFileName + " of module " + moduleName, exc);
		}

		if (!isOk) {
			pptyFile.value = new byte[0];
		}
		return isOk;
	}

	@Override
	public boolean SYSAW_TIM_Properties_Reload(String moduleName, String fileName, byte[] pptyFile, ShortHolder status) {

		boolean isOk = false;
		final short STATUS_FAIL = 4;
		final short STATUS_OK = 0;
		final short STATUS_CANT_SAVE = 3;

		try {
			// OIE
			if (moduleName.equals(TiHubConstant.getOIMModuleName())) {
				// send the updated pptyFile to OIE
				if (TiHubCommonCorba.getOIEServer() == null) {
					status.value = STATUS_FAIL;
					log.warn("OIE Corba server not ready. The properties file " + fileName + " couldn't be reloaded.");
				} else {
					isOk = TiHubCommonCorba.getOIEServer().DO_Reload_PptyFile(fileName, pptyFile);
				}

				// TIM (internal)
			} else if (moduleName.equals(TiHubConstant.getTIMModuleName())) {
				// get the updated ppty file
				try {
					//FileUtil.saveFileToDisc(TiHubConstant.getPptyFilePath() + fileName, pptyFile);

					// reload properties
					TiHubConstant.readProperties();
					isOk = true;
				} catch (Exception exc) {
					log.error("Exception in SYSAW_TIM_Properties_Reload for TIM properties file." + "moduleName="
								+ moduleName + ", fileName=" + fileName, exc);
					isOk = false;
				}

				// TEM
			} else if (moduleName.equals(TiHubConstant.getTEMModuleName())) {
				// send the updated pptyFile to TEM
				if (TiHubCommonCorba.getTEMServer() == null) {
					status.value = STATUS_FAIL;
					log.warn("TEM Corba server not ready. The properties file " + fileName + " couldn't be reloaded.");

				} else {
					isOk = TiHubCommonCorba.getTEMServer().DI_Reload_Property_File(fileName, pptyFile);

				}

				// SIM
			} else if (moduleName.equals(TiHubConstant.getSIMModuleName())) {
				// send the updated pptyFile to SIM
				if (TiHubCommonCorba.getSIMServer() == null) {
					status.value = STATUS_FAIL;
					log.warn("SIM Corba server not ready. The properties file " + fileName + " couldn't be reloaded.");
				} else {
					isOk = TiHubCommonCorba.getSIMServer().DS_Reload_Property_File(fileName, pptyFile);
				}

				// Dissem
			} else if (moduleName.equals(TiHubConstant.getDissemModuleName())) {
				if (TiHubCommonCorba.getDISSServer() == null) {
					status.value = STATUS_FAIL;
					log.warn("Dissem Corba server not ready. The properties file " + fileName
								+ " couldn't be reloaded.");

				} else {
					isOk = TiHubCommonCorba.getDISSServer().DD_Reload_Property_File(fileName, pptyFile);
				}
			}

			if (isOk) {
				status.value = STATUS_OK;
			} else {
				status.value = STATUS_CANT_SAVE;
			}
			return isOk;

		} catch (Exception exc) {
			status.value = STATUS_FAIL;
			log.error("Exception in saving and reloading property file " + fileName + " of module " + moduleName, exc);
		}

		return false;
	}

	@Override
	public int SYSAW_TIM_UpdateDissemUser(String service, DissemUser updatedUser) {
		int result = UPDATE_USER_FAIL_UNKNOWN_ERROR;

		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_UpdateDissemUser(service, updatedUser);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_UpdateDissemUser Operation aborted.");
			}
		} catch (Exception ex) {
			log.error("Error in SYSAW_TIM_UpdateDissemUser", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = UPDATE_USER_FAIL_UNKNOWN_ERROR;
		}

		return result;
	}

	@Override
	public boolean SYSAW_TIM_GetDissemPullUserConfigs(StringListHolder dataType, StringListHolder cameraIds,
														StringListHolder staticFiles) {
		boolean result = false;
		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_GetDissemPullUserConfigs(dataType, cameraIds, staticFiles);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_GetDissemPullUserConfigs Operation aborted.");
			}
		} catch (Exception ex) {
			log.error("Error in SYSAW_TIM_GetDissemPullUserConfigs", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = false;
		}

		if (!result) {
			dataType.value = new String[0];
			cameraIds.value = new String[0];
			staticFiles.value = new String[0];
		}
		return result;
	}

	@Override
	public boolean SYSAW_TIM_GetDissemPushUserConfigs(StringListHolder dataType, StringListHolder cameraIds,
														StringListHolder staticFiles) {
		boolean result = false;
		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_GetDissemPushUserConfigs(dataType, cameraIds, staticFiles);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_GetDissemPushUserConfigs Operation aborted.");
			}
		} catch (Exception ex) {
			log.error("Error in SYSAW_TIM_GetDissemPushUserConfigs", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = false;
		}

		if (!result) {
			dataType.value = new String[0];
			cameraIds.value = new String[0];
			staticFiles.value = new String[0];
		}
		return result;
	}

	@Override
	public boolean SYSAW_TIM_GetDissemTpegUserConfigs(StringListHolder dataType) {
		boolean result = false;
		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_GetDissemTpegUserConfigs(dataType);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_GetDissemTpegUserConfigs Operation aborted.");
			}
		} catch (Exception ex) {
			log.error("Error in SYSAW_TIM_GetDissemTpegUserConfigs", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = false;
		}

		if (!result) {
			dataType.value = new String[0];
		}
		return result;
	}

	@Override
	public boolean SYSAW_TIM_GetDissemTmcUserConfigs(StringListHolder dataType) {
		boolean result = false;
		try {
			if (TiHubCommonCorba.getDISSServer() != null) {
				result = TiHubCommonCorba.getDISSServer().DD_GetDissemTmcUserConfigs(dataType);
			} else {
				log.warn("Dissem Corba server not ready. SYSAW_TIM_GetDissemTpegUserConfigs Operation aborted.");
			}
		} catch (Exception ex) {
			log.info("Error in SYSAW_TIM_GetDissemTmcUserConfigs", ex);
			TiHubCommonCorba.setDISSServer(null);
			result = false;
		}

		if (!result) {
			dataType.value = new String[0];
		}
		return result;
	}

}
