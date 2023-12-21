package itransport.oim.intf.st.persistent;

import itransport.oim.intf.st.persistent.gis.DAOGIS;
import itransport.oim.intf.st.persistent.history.DAOHistory;
import itransport.oim.intf.st.persistent.operation.DAOOperation;
import itransport.oim.intf.st.util.BeanFactory;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.Constant.Tunnel;
import itransport.oim.intf.st.util.CorbaUtil;
import itransport.oim.intf.st.util.STProperties;
import itransport.utils.StringUtil;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.EquipStatusData;
import itransportITPMS.PlantReadingData;
import itransportITPMS.TMDMsgPageData;
import itransportITPMS.TMDMsgPageDataSeqHelper;
import itransportITPMS.TrafficMeasureData;
import itransportITPMS.VMSMsgData;
import itransportITPMS.cvRBBI_RecMsg;
import itransportITPMS.stAVMS_CurrDimLvl;
import itransportITPMS.stAVMS_CurrDimLvlHelper;
import itransportITPMS.stEVMS_CurrDimLvl;
import itransportITPMS.stEVMS_CurrDimLvlHelper;
import itransportITPMS.stLUS_CurrDimLvl;
import itransportITPMS.stLUS_CurrDimLvlHelper;
import itransportITPMS.stRBBI_CurrMsg;
import itransportITPMS.stRBBI_CurrMsgSeqHelper;
import itransportITPMS.stRBIS_CurrMsg;
import itransportITPMS.stRBIS_CurrMsgSeqHelper;
import itransportITPMS.stRBIW_CurrMsg;
import itransportITPMS.stRBIW_CurrMsgSeqHelper;
import itransportITPMS.stTSS_CurrDimLvl;
import itransportITPMS.stTSS_CurrDimLvlHelper;
import itransportITPMS.stTMD_CurrDimLvl;
import itransportITPMS.stTMD_CurrDimLvlHelper;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public class DBProcesser {
	private static Logger log = Logger.getLogger(DBProcesser.class);

	public int updateEquipStatusDataGIS(final EquipStatusData statusData) throws SQLException, InvalidAttributeValueException{
		log.info("updateGIS(EquipStatusData) starting... " + statusData.equipID);

		if (statusData.statusValue == null) {
			log.debug("updateGIS(EquipStatusData) failed! StatusValue is null - " + statusData.equipID);
			return Constant.FAILURE_DATA_FORMAT;
		}

		final DAOGIS UAdpter = BeanFactory.getDAOGIS();

		if (Constant.PREFIX_AVMS.equals(statusData.equipType)) {
			if (Constant.STATUS_GET_DIM_LVL.equals(statusData.statusCode)) {
				final stAVMS_CurrDimLvl sData = stAVMS_CurrDimLvlHelper.extract(statusData.statusValue);
				return UAdpter.updateVMSCurrDimLvl(statusData.equipID, sData.dimLevel, sData.dimMode);
			} else if (Constant.STATUS_GET_DISP_MSG.equals(statusData.statusCode)) {
				final AVMSMsgPageData[] sData = AVMSMsgPageDataSeqHelper.extract(statusData.statusValue);
				return UAdpter.updateVMSMsgPageData(statusData.equipID, sData);
			}

		} else if (Constant.PREFIX_EVMS.equals(statusData.equipType)) {
			if (Constant.STATUS_GET_DIM_LVL.equals(statusData.statusCode)) {
				final stEVMS_CurrDimLvl sData = stEVMS_CurrDimLvlHelper.extract(statusData.statusValue);
				return UAdpter.updateVMSCurrDimLvl(statusData.equipID, sData.dimLevel, sData.dimMode);
			} else if (Constant.STATUS_GET_DISP_MSG.equals(statusData.statusCode)) {
				final EVMSMsgPageData[] sData = EVMSMsgPageDataSeqHelper.extract(statusData.statusValue);
				return UAdpter.updateVMSMsgPageData(statusData.equipID, sData);
			}

		} else if (Constant.PREFIX_TMD.equals(statusData.equipType)) {
			if (Constant.STATUS_GET_DIM_LVL.equals(statusData.statusCode)) {
				final stTMD_CurrDimLvl sData = stTMD_CurrDimLvlHelper.extract(statusData.statusValue);
				return UAdpter.updateVMSCurrDimLvl(statusData.equipID, sData.dimLevel, sData.dimMode);
			} else if (Constant.STATUS_GET_DISP_MSG.equals(statusData.statusCode)) {
				final TMDMsgPageData[] sData = TMDMsgPageDataSeqHelper.extract(statusData.statusValue);
				return UAdpter.updateVMSMsgPageData(statusData.equipID, sData);
			}

		} else if (Constant.PREFIX_LUS.equals(statusData.equipType)) {
			if (Constant.STATUS_GET_DIM_LVL.equals(statusData.statusCode)) {
				final stLUS_CurrDimLvl sData = stLUS_CurrDimLvlHelper.extract(statusData.statusValue);
				return UAdpter.updatLUSCurrDimLvl(statusData.equipID, sData.dimLevel, sData.dimMode);
			} else if (Constant.STATUS_DISP_ASP.equals(statusData.statusCode)) {
				final short lusData = statusData.statusValue.extract_short();
				if ((lusData != 0) && (lusData != 1) && (lusData != 5) && (lusData != 6)) {
					log.error("process_Equip_Status_Update_GIS(LUS) LUS value not included in ST " + lusData);
					return Constant.FAILURE_DATA_FORMAT;
				}
				return UAdpter.updateLUSStatus(statusData.equipID, lusData);
			}
		}
		else if ((Constant.PREFIX_TSS.equals(statusData.equipType))&&(Constant.getTunnelID(statusData.equipID)).equals(Constant.Tunnel.SGT.getID())) { //Zhenbiao added for SGT
			if (Constant.STATUS_GET_DIM_LVL.equals(statusData.statusCode)) {
				final stTSS_CurrDimLvl sData = stTSS_CurrDimLvlHelper.extract(statusData.statusValue);
				return UAdpter.updatTSSCurrDimLvl(statusData.equipID, sData.dimLevel, sData.dimMode);
			} else if (Constant.STATUS_DISP_ASP.equals(statusData.statusCode)) {
				final short tsData = statusData.statusValue.extract_short();
				if ((tsData != 0) && (tsData != 1) && (tsData != 3) && (tsData != 6)) {
					log.error("process_Equip_Status_Update_GIS(TS) TS value not included in ST " + tsData);
					return Constant.FAILURE_DATA_FORMAT;
				}
				return UAdpter.updateTSSStatus(statusData.equipID, tsData);
			}

		}
		else if ((Constant.PREFIX_ETS.equals(statusData.equipType))&&(Constant.getTunnelID(statusData.equipID)).equals(Constant.Tunnel.SGT.getID())) { //Zhenbiao added for SGT
			if (Constant.STATUS_GET_HOOK_STAT.equals(statusData.statusCode)) {
				final short etsData = statusData.statusValue.extract_short();
				return UAdpter.updateETSStatus(statusData.equipID, etsData);
			}

		}
		else if ((Constant.PREFIX_IASC.equals(statusData.equipType))&&(Constant.getTunnelID(statusData.equipID)).equals(Constant.Tunnel.SGT.getID())) { //Zhenbiao added for SGT
			if (Constant.STATUS_GET_DIS_ALM.equals(statusData.statusCode)) {
				final short iascData = statusData.statusValue.extract_short();
				return UAdpter.updateIASCStatus(statusData.equipID, iascData);
			}

		}
		else if (Constant.PREFIX_RBBI.equals(statusData.equipType)
				|| Constant.PREFIX_RBIW.equals(statusData.equipType)) {
			if(Constant.STATUS_MSG_LIST.equals(statusData.statusCode)) {
				boolean isFCT = statusData.equipID.contains("RBBI_00_");
				boolean isWVT = statusData.equipID.contains("RBIW_01_");
				boolean isSGT = statusData.equipID.contains("RBBI_02_");
				if(isFCT){
					final stRBBI_CurrMsg[] rbbiData = stRBBI_CurrMsgSeqHelper.extract(statusData.statusValue);
					int newRBBIStatus = retrieveRBBIStatusForFCT(rbbiData);
					return UAdpter.updateRBBI_DBStatus(statusData.equipID, newRBBIStatus);
				}else if(isWVT){
					final stRBIW_CurrMsg[] rbbiData = stRBIW_CurrMsgSeqHelper.extract(statusData.statusValue);
					int newRBBIStatus = retrieveRBBIStatusForWVT(rbbiData);
					return UAdpter.updateRBBI_DBStatus(statusData.equipID, newRBBIStatus);
				}else if(isSGT){
					final stRBIS_CurrMsg[] rbbiData = stRBIS_CurrMsgSeqHelper.extract(statusData.statusValue);
					int newRBBIStatus = retrieveRBBIStatusForSGT(rbbiData);
					return UAdpter.updateRBBI_DBStatus(statusData.equipID, newRBBIStatus);
				}else{
					log.error("updateRBBI_Status cannot determine which tunnel is triggered.");
					return Constant.FAILURE;
				}
			} else {
				log.error("process_Equip_Status_Update_GIS(RBBI), status value not included in ST " + statusData.statusCode);
				return Constant.FAILURE_DATA_FORMAT;
			}
		}
		else {
			// PLC Equipment
			return UAdpter.updatePLCStatus(statusData);
		}
		log.info("updateGIS(EquipStatusData) done. " + statusData.equipID);
		return Constant.FAILURE_DATA_FORMAT;
	}
	


	private int retrieveRBBIStatusForSGT(stRBIS_CurrMsg[] rbbiData) {
		int newStatus = Constant.RBBI_NO_PLAYING_STATUS;
		int numRecord = rbbiData.length;
		for( int i=0; i<numRecord; i++){
			final stRBIS_CurrMsg currMsg = rbbiData[i];
			if(currMsg.msgID!=Constant.RBBI_SGT_EMPTY_MSG_ID){
				newStatus = Constant.RBBI_PLAYING_STATUS;
				break;
			}
		}
		return newStatus;
	}

	private int retrieveRBBIStatusForWVT(stRBIW_CurrMsg[] rbbiData) {
		int newStatus = Constant.RBBI_NO_PLAYING_STATUS;
		int numRecord = rbbiData.length;
		for( int i=0; i<numRecord; i++){
			final stRBIW_CurrMsg currMsg = rbbiData[i];
			if(currMsg.msgID!=Constant.RBBI_WVT_EMPTY_MSG_ID){
				newStatus = Constant.RBBI_PLAYING_STATUS;
				break;
			}
		}
		return newStatus;
	}

	private int retrieveRBBIStatusForFCT(stRBBI_CurrMsg[] rbbiData) {
		int newStatus = Constant.RBBI_NO_PLAYING_STATUS;
		int numRecord = rbbiData.length;
		for( int i=0; i<numRecord; i++){
			final stRBBI_CurrMsg currMsg = rbbiData[i];
			if(currMsg.msgID!=Constant.RBBI_FCT_EMPTY_MSG_ID){
				newStatus = Constant.RBBI_PLAYING_STATUS;
				break;
			}
		}
		return newStatus;
	}

	public int updatePlantReadingDataGIS(final PlantReadingData reading) throws SQLException {
		try {
			log.info("updateGIS(PlantReadingData) starting for " + reading.equipID + " - " + reading.readingCode + "="
					+ reading.readingValue);

			PlantReadingData readingToSave = reading;

			// convert the reading value to percentage if max values are defined
			Float maxValue = STProperties.getReadingMaxValue(reading.equipType, reading.readingCode);
            boolean isSGT_AMS = reading.equipID.contains("AMS_02_");
            if(isSGT_AMS)
            {
                // SGT's AMS have different Max value.
                maxValue = STProperties.getReadingMaxValue("AMSS", reading.readingCode);
            }

			if (maxValue != null) {
				float minValue = STProperties.getReadingMinValue(reading.equipType, reading.readingCode);
				float value = reading.readingValue.extract_float();

				if (value >= minValue) {
					// build percentage value
					value = (value + Math.abs(minValue)) * 100 / (maxValue + Math.abs(minValue));

					// round 0%, 10%, 20%, etc....
					value = Math.round(value / 10) * 10;

				}

				// Create a new reading to save to database
				readingToSave = new PlantReadingData(reading.equipType, reading.equipID, reading.detTime,
						reading.readingCode, CorbaUtil.create_any());
				readingToSave.readingValue.insert_float(value);
			}

			// Update the reading value
			int result = BeanFactory.getDAOGIS().updateReadingValue(readingToSave);
			log.info("updateGIS(PlantReadingData) done. " + reading.equipID + " " + readingToSave.readingCode + "="
					+ readingToSave.readingValue + ", result=" + result);
			return result;
		} catch (final Exception e) {
			log.debug("updateGIS(PlantReadingData) error. " + reading.equipID, e);
			return Constant.FAILURE;
		}
	}

	/**
	 * to update RBBI GIS table
	 * 
	 * @param list
	 * @return
	 * @throws SQLException
	 */
	public int updateRBBI_RecMsgGIS(final IDLEntity[] list, final String equipid) throws SQLException, InvalidAttributeValueException {
		try {
			log.info("updateGIS(cvRBBI_RecMsg) starting... ");
			final DAOGIS UAdpter = BeanFactory.getDAOGIS();

			for (cvRBBI_RecMsg rbbi : (cvRBBI_RecMsg[]) list) {
				if(Constant.getTunnelID(equipid).equals("0"))
					UAdpter.updateRBBI_RecMsg(Tunnel.FCT, rbbi.title, rbbi.descText, rbbi.zone, rbbi.filename,
							rbbi.msgID);
				else if(Constant.getTunnelID(equipid).equals("1"))
					UAdpter.updateRBBI_RecMsg(Tunnel.WVT, rbbi.title, rbbi.descText, rbbi.zone, rbbi.filename,
							rbbi.msgID);
				else if(Constant.getTunnelID(equipid).equals("2"))
					UAdpter.updateRBBI_RecMsg(Tunnel.SGT, rbbi.title, rbbi.descText, rbbi.zone, rbbi.filename,
							rbbi.msgID);
			}

			return Constant.SUCCESS;
		} catch (final SQLException ex) {
			log.info("updateGIS(cvRBBI_RecMsg) done. ", ex);
			return Constant.FAILURE;
		}
	}

	public void saveHIST(final TrafficMeasureData[] tmList, final int interval) throws SQLException {
		log.info("saveHIST(TrafficMeasureData) starting... Data Len=" + tmList.length);
		final DAOHistory IAdpter = BeanFactory.getHistDAOHistory();
		IAdpter.insert(tmList, interval);
		log.info("saveHIST(TrafficMeasureData) done!");
	}

	public void saveHIST(final EquipStatusData eData) throws SQLException {
		log.info("saveHIST(EquipStatusData) starting... " + eData);
		final DAOHistory IAdpter = BeanFactory.getHistDAOHistory();
		IAdpter.insert(eData);
		log.info("saveHIST(EquipStatusData) done!");
	}

	public void saveHIST(final EquipStatusData[] eqList) throws SQLException {
		log.info("saveHIST(EquipStatusData) Start, Data Len=" + eqList.length);
		final DAOHistory IAdpter = BeanFactory.getHistDAOHistory();
		IAdpter.insert(eqList);
		log.info("saveHIST(EquipStatusData) End");
	}

	public void saveHIST(final PlantReadingData reading) throws SQLException {
		log.info("saveHIST(PlantReadingData) starting... " + reading.equipID);
		final DAOHistory IAdpter = BeanFactory.getHistDAOHistory();
		IAdpter.insert(reading);
		log.info("saveHIST(PlantReadingData) done!");
	}

	public void saveHIST(final PlantReadingData[] readingList) throws SQLException {
		log.info("saveHIST(PlantReadingData[]) starting... Len=" + readingList.length);
		final DAOHistory IAdpter = BeanFactory.getHistDAOHistory();
		IAdpter.insert(readingList);
		log.info("saveHIST(PlantReadingData[]) done!");
	}

	public long getLatestDate(final int action, Tunnel tunnel, Date date) throws SQLException {
		final DAOHistory IAdpter = BeanFactory.getHistDAOHistory();
		return IAdpter.getUpdatedDate(action, tunnel, date);
	}

	public Integer getExpressWayCode(final String roadName) throws SQLException {
		final DAOOperation SAdaper = BeanFactory.getOpeDAOOperation();
		return SAdaper.getExpressWayCode(roadName);
	}

	public String getRoadName(final long exCode) {
		final DAOOperation SAdaper = BeanFactory.getOpeDAOOperation();
		return SAdaper.getRoadName(exCode);
	}

	public int updateVMSLibrary(final VMSMsgData[] data) throws SQLException {
		final Map<String, List<VMSMsgData>> buffer = new HashMap<String, List<VMSMsgData>>();

		for (int i = 0; i < data.length; i++) {
			final String key = data[i].equipType + "_" + data[i].categoryID + "_" + data[i].expresswayCode;
			List<VMSMsgData> list;
			if (buffer.containsKey(key)) {
				list = buffer.get(key);
			} else {
				list = new ArrayList<VMSMsgData>();
			}
			list.add(data[i]);
			buffer.put(key, list);
		}

		for (String key : buffer.keySet()) {

			final List<VMSMsgData> list = buffer.get(key);
			final String[] keyValue = StringUtil.split(key, "_");

			final DAOOperation SAdaper = BeanFactory.getOpeDAOOperation();
			SAdaper.deleteVMSLibrary(keyValue[2], keyValue[1], keyValue[0]);
			try {
				SAdaper.insert_VMS_Library(list);

			} catch (final Exception ex) {
				log.info("updateVMSLibrary() failed!");
			}
		}
		return Constant.SUCCESS;
	}
}