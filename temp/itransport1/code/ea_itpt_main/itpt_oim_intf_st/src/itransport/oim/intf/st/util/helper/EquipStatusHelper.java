package itransport.oim.intf.st.util.helper;

import itransport.oim.intf.st.util.Constant;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.EquipStatusData;
import itransportITPMS.TMDMsgPageData;
import itransportITPMS.TMDMsgPageDataSeqHelper;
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

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import javax.management.InvalidAttributeValueException;

import org.apache.log4j.Logger;
import org.omg.CORBA.portable.IDLEntity;

/**
 * <p>Title: EquipDataHelper</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2006</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Huang Bo
 * @version 1.0
 */

/*********************************
 * Code Change History **************************** 04-DEC: formatVMS2OIE() introduce new method function, it will
 * convert AVMS and TMD message to the prefer format (String) for OIE IF msgType = "G" igore it 11-DEC: change class
 * name from "EquipDataHelper" to "EquipStatusHelper"
 **********************************************************************************/

public class EquipStatusHelper {
	private static Logger log = Logger.getLogger(EquipStatusHelper.class);

	/**
	 * Extract Equip Type from equipment ID, Equipment ID follows the format <Equip_Type>_<Tunnel ID>_<Unique
	 * Identifier>
	 * 
	 * @param equipID
	 *            Equipment ID
	 * @return Equipment Type
	 */
	public static String getEquipIDPrefix(String equipID) {
		return equipID.split(Constant.EQUIP_ID_SEPERATOR)[0];
	}

	public static String[] formatVMSMsgPageDataForGIS(final IDLEntity[] sData) {
		String[] msgTypes = new String[sData.length];
		String[] msgs = new String[sData.length];
		boolean[] flashModes = new boolean[sData.length];
		short[] durations = new short[sData.length];

		for (int i = 0; i < sData.length; i++) {
			if (sData[i] instanceof AVMSMsgPageData) {
				AVMSMsgPageData data = (AVMSMsgPageData) sData[i];
				msgTypes[i] = data.msgType;
				msgs[i] = data.msg;
				flashModes[i] = data.flashing;
				durations[i] = data.duration;
			} else if (sData[i] instanceof EVMSMsgPageData) {
				EVMSMsgPageData data = (EVMSMsgPageData) sData[i];
				msgTypes[i] = data.msgType;
				msgs[i] = data.msg;
				flashModes[i] = data.flashing;
				durations[i] = data.duration;
			} else if (sData[i] instanceof TMDMsgPageData) {
				TMDMsgPageData data = (TMDMsgPageData) sData[i];
				msgTypes[i] = data.msgType;
				msgs[i] = data.msg;
				flashModes[i] = data.flashing;
				durations[i] = data.duration;
			}
		}

		final StringBuffer msgType = new StringBuffer();
		final StringBuffer msg = new StringBuffer();
		final StringBuffer flashMode = new StringBuffer();
		final StringBuffer duration = new StringBuffer();

		msgType.append(msgTypes[0]);
		msg.append(msgs[0]);
		if (flashModes[0]) {
			flashMode.append("1");
		} else {
			flashMode.append("0");
		}
		duration.append(durations[0]);

		if (msgTypes.length >= Constant.MESSAGE_PAGE_MAX) {
			for (int i = 1; i < Constant.MESSAGE_PAGE_MAX; i++) {
				msgType.append(Constant.MESSAGE_PAGE_SEPERATOR + msgTypes[i]);
				msg.append(Constant.MESSAGE_PAGE_SEPERATOR + msgs[i]);
				if (flashModes[i]) {
					flashMode.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
				} else {
					flashMode.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
				}
				duration.append(Constant.MESSAGE_PAGE_SEPERATOR + durations[i]);
			}
		} else {
			for (int i = 1; i < msgTypes.length; i++) { // data with value
				msgType.append(Constant.MESSAGE_PAGE_SEPERATOR + msgTypes[i]);
				msg.append(Constant.MESSAGE_PAGE_SEPERATOR + msgs[i]);
				if (flashModes[i]) {
					flashMode.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
				} else {
					flashMode.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
				}
				duration.append(Constant.MESSAGE_PAGE_SEPERATOR + durations[i]);
			}
		}
		return new String[] { msgType.toString(), msg.toString(), flashMode.toString(), duration.toString() };
	}

	public static String formatVMSMsgPageDataForGISToString(final IDLEntity[] sData) {

		String[] data = formatVMSMsgPageDataForGIS(sData);

		StringBuffer ret = new StringBuffer();
		ret.append(data[0]).append(Constant.EQUIP_MSG_SEPERATOR);
		ret.append(data[1]).append(Constant.EQUIP_MSG_SEPERATOR);
		ret.append(data[2]).append(Constant.EQUIP_MSG_SEPERATOR);
		ret.append(data[3]);

		return ret.toString();

	}

	/**
	 * Get Equipment status value from EquipStatusData, which is for store into History database All EquipStatusData
	 * value is an Any type object, extract this Any object to prefer type of data.
	 * 
	 * @param eData
	 *            EquipStatusData
	 * @return equipment status value
	 */
	public static String formatEquipValueHIS(final EquipStatusData eData) throws InvalidAttributeValueException{

		if (Constant.PREFIX_AVMS.equals(eData.equipType)) {

			if (Constant.STATUS_GET_DISP_MSG.equals(eData.statusCode)) {
				return formatVMSMsgPageDataForGISToString(AVMSMsgPageDataSeqHelper.extract(eData.statusValue));

			} else if (Constant.STATUS_GET_DIM_LVL.equals(eData.statusCode)) {
				final stAVMS_CurrDimLvl sData = stAVMS_CurrDimLvlHelper.extract(eData.statusValue);
				return sData.dimMode + Constant.EQUIP_MSG_SEPERATOR + sData.dimLevel;
			}

		} else if (Constant.PREFIX_EVMS.equals(eData.equipType)) {

			if (Constant.STATUS_GET_DISP_MSG.equals(eData.statusCode)) {
				return formatVMSMsgPageDataForGISToString(EVMSMsgPageDataSeqHelper.extract(eData.statusValue));

			} else if (Constant.STATUS_GET_DIM_LVL.equals(eData.statusCode)) {
				final stEVMS_CurrDimLvl sData = stEVMS_CurrDimLvlHelper.extract(eData.statusValue);
				return sData.dimMode + Constant.EQUIP_MSG_SEPERATOR + sData.dimLevel;
			}

		} else if (Constant.PREFIX_TMD.equals(eData.equipType)) {

			if (Constant.STATUS_GET_DISP_MSG.equals(eData.statusCode)) {
				return formatVMSMsgPageDataForGISToString(TMDMsgPageDataSeqHelper.extract(eData.statusValue));

			} else if (Constant.STATUS_GET_DIM_LVL.equals(eData.statusCode)) {
				final stTMD_CurrDimLvl sData = stTMD_CurrDimLvlHelper.extract(eData.statusValue);
				return sData.dimMode + Constant.EQUIP_MSG_SEPERATOR + sData.dimLevel;
			}

		} else if (Constant.PREFIX_LUS.equals(eData.equipType)) {

			if (Constant.STATUS_GET_DIM_LVL.equals(eData.statusCode)) {
				final stLUS_CurrDimLvl sData = stLUS_CurrDimLvlHelper.extract(eData.statusValue);
				return sData.dimMode + Constant.EQUIP_MSG_SEPERATOR + sData.dimLevel;

			} else if (Constant.STATUS_DISP_ASP.equals(eData.statusCode)) {
				return Short.toString(eData.statusValue.extract_short());
			}

		} 
		else if ((Constant.PREFIX_TSS.equals(eData.equipType))&&(Constant.getTunnelID(eData.equipID)).equals(Constant.Tunnel.SGT.getID())) {//Zhenbiao added for SGT TS

			if (Constant.STATUS_GET_DIM_LVL.equals(eData.statusCode)) {
				final stTSS_CurrDimLvl sData = stTSS_CurrDimLvlHelper.extract(eData.statusValue);
				return sData.dimMode + Constant.EQUIP_MSG_SEPERATOR + sData.dimLevel;

			} else if (Constant.STATUS_DISP_ASP.equals(eData.statusCode)) {
				return Short.toString(eData.statusValue.extract_short());
			}

		}		
		else if ((Constant.PREFIX_ETS.equals(eData.equipType))&&(Constant.getTunnelID(eData.equipID)).equals(Constant.Tunnel.SGT.getID())) {//Zhenbiao added for SGT TS

			if (Constant.STATUS_GET_HOOK_STAT.equals(eData.statusCode)) {
				return Short.toString(eData.statusValue.extract_short());
			}

		}
		else if ((Constant.PREFIX_IASC.equals(eData.equipType))&&(Constant.getTunnelID(eData.equipID)).equals(Constant.Tunnel.SGT.getID())) {//Zhenbiao added for SGT TS

			if (Constant.STATUS_GET_DIS_ALM.equals(eData.statusCode)) {
				return Short.toString(eData.statusValue.extract_short());
			}

		}
		else if (Constant.PREFIX_RBBI.equals(eData.equipType) || Constant.PREFIX_RBIW.equals(eData.equipType) ) {
			boolean isFCT = (Constant.getTunnelID(eData.equipID)).equals(Constant.Tunnel.FCT.getID());
			boolean isWVT = (Constant.getTunnelID(eData.equipID)).equals(Constant.Tunnel.WVT.getID());
			boolean isSGT = (Constant.getTunnelID(eData.equipID)).equals(Constant.Tunnel.SGT.getID());
			if(isFCT){
				final stRBBI_CurrMsg[] rbbiData = stRBBI_CurrMsgSeqHelper.extract(eData.statusValue);
				return rbbiData.toString();
			}else if(isWVT){
				final stRBIW_CurrMsg[] rbiwData = stRBIW_CurrMsgSeqHelper.extract(eData.statusValue);
				return rbiwData.toString();
			}else if(isSGT){
				final stRBIS_CurrMsg[] rbisData = stRBIS_CurrMsgSeqHelper.extract(eData.statusValue);
				return rbisData.toString();
			}else{
				log.error("EquipStatusHelper.formatEquipValueHIS(): Unknown ST zone for RBBI/RBIW received. Please update new ST zone in code.");
				return "Unknown RBBI/RBIS ST zone received.";
			}
		}
		else { // PLC
			final String msg = eData.statusValue.extract_string();
			try {
				return Integer.toString(Integer.parseInt(msg, 2));
			} catch (final NumberFormatException e) {
				log.debug("<" + eData.equipType + "," + eData.statusCode + "=" + eData.statusValue
						+ "> is not a bitpattern", e);
				try{
					return Integer.toString(Integer.parseInt(msg));

				} catch (final NumberFormatException e2) {

					log.debug("<" + eData.equipType + "," + eData.statusCode + "=" + eData.statusValue
							+ "> is not a number.", e2);
					return msg;
				}
			}
		}
		log.warn("Failed! <" + eData.equipType + "," + eData.statusCode + "=" + eData.statusValue + ">");
		return null;
	}

	public static String formatVMSMsgPageDataForOIE(final IDLEntity[] sData) {

		String msgs[] = new String[sData.length];
		String msgTypes[] = new String[sData.length];

		for (int i = 0; i < sData.length; i++) {
			if (sData[i] instanceof AVMSMsgPageData) {
				AVMSMsgPageData data = (AVMSMsgPageData) sData[i];
				msgTypes[i] = data.msgType;
				msgs[i] = data.msg;
			} else if (sData[i] instanceof EVMSMsgPageData) {
				EVMSMsgPageData data = (EVMSMsgPageData) sData[i];
				msgTypes[i] = data.msgType;
				msgs[i] = data.msg;
			} else if (sData[i] instanceof TMDMsgPageData) {
				TMDMsgPageData data = (TMDMsgPageData) sData[i];
				msgTypes[i] = data.msgType;
				msgs[i] = data.msg;
			}
		}

		final StringBuffer msg = new StringBuffer();

		for (int i = 0; i < msgs.length; i++) {
			final String vmsMsg = msgs[i];
			final String msgType = msgTypes[i];

			if (msg.toString().equalsIgnoreCase("")) { // first msg
				if (msgType.equalsIgnoreCase("T")) {
					msg.append(vmsMsg);
				} else if (msgType.equalsIgnoreCase("C")) {
					final StringTokenizer st = new StringTokenizer(vmsMsg, Constant.MESSAGE_LINE_SEPERATOR);
					final List<String> list = new ArrayList<String>();
					final StringBuffer temp = new StringBuffer();
					boolean first = true;

					while (st.hasMoreTokens()) {
						final String msgString = st.nextToken();
						if (first == false) {
							list.add(msgString);
						}
						first = false;
					}

					for (int index = 0; index < list.size(); index++) {
						final String string = list.get(index);
						if (index == list.size() - 1) {
							temp.append(string);
						} else {
							temp.append(string + "|");
						}
					}

					msg.append(temp.toString());
				}
			} else {
				if (msgType.equalsIgnoreCase("T")) {
					msg.append(Constant.MESSAGE_PAGE_SEPERATOR + vmsMsg);
				} else if (msgType.equalsIgnoreCase("C")) {
					final StringTokenizer st = new StringTokenizer(vmsMsg, Constant.MESSAGE_LINE_SEPERATOR);
					final List<String> list = new ArrayList<String>();
					final StringBuffer temp = new StringBuffer();
					boolean first = true;

					while (st.hasMoreTokens()) {
						final String msgString = st.nextToken();
						if (first == false) {
							list.add(msgString);
						}
						first = false;
					}

					for (int index = 0; index < list.size(); index++) {
						final String string = list.get(index);
						if (index == list.size() - 1) {
							temp.append(string);
						} else {
							temp.append(string + "|");
						}
					}

					msg.append(Constant.MESSAGE_PAGE_SEPERATOR + temp.toString());
				}
			}
		}
		return msg.toString();
	}
}
