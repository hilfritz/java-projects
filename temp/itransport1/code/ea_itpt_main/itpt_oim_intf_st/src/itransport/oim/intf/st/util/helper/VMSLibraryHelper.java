package itransport.oim.intf.st.util.helper;

import itransport.ST_VMS_Type;
import itransport.T_ST_VMS;
import itransport.oim.intf.st.util.Constant;
import itransport.oim.intf.st.util.CorbaUtil;
import itransport.utils.StringUtil;
import itransportITPMS.AVMSMsgPageData;
import itransportITPMS.AVMSMsgPageDataSeqHelper;
import itransportITPMS.EVMSMsgPageData;
import itransportITPMS.EVMSMsgPageDataSeqHelper;
import itransportITPMS.TMDMsgPageData;
import itransportITPMS.TMDMsgPageDataSeqHelper;
import itransportITPMS.VMSMsgData;

import java.util.ArrayList;
import java.util.List;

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
 * Company:
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */

public class VMSLibraryHelper {
	private static Logger log = Logger.getLogger(VMSLibraryHelper.class);

	public VMSLibraryHelper() {
	}

	/**
	 * Convert T_VMS data to VMSMsgData type, T_VMS(OIE <--> Interface) VMSMsgData (Interface <--> ST )
	 * 
	 * @param vmsType
	 *            VMS type : AVMS, TMD ....
	 * @param categoryID
	 *            VMS message category ID
	 * @param equipType
	 *            equipment type
	 * @param ewayCode
	 *            expressway code
	 * @param vmsSeq
	 * @return
	 */
	public static VMSMsgData[] convertToVMSMsgData(final ST_VMS_Type vmsType, final short categoryID,
			final short ewayCode, final T_ST_VMS[] vmsSeq) {

		final VMSMsgData[] vms = new VMSMsgData[vmsSeq.length];
		try {
			for (int i = 0; i < vmsSeq.length; i++) {
				final VMSMsgData vData = new VMSMsgData();
				final org.omg.CORBA.Any any = CorbaUtil.create_any();
				vData.categoryID = categoryID + "";
				vData.equipType = Constant.getVMSPreffix(vmsType);
				vData.expresswayCode = ewayCode + "";

				if (vmsSeq[i].Inhibition == 0) {
					vData.inhibition = false;
				} else {
					vData.inhibition = true;
				}

				List<IDLEntity> msgData = getVMSMsgPageData(vmsType, vmsSeq[i].Page_Flag, vmsSeq[i].Page_Msg,
						vmsSeq[i].Flash_Mode);
				if (ST_VMS_Type.ST_AVMS.equals(vmsType)) {
					AVMSMsgPageDataSeqHelper.insert(any, msgData.toArray(new AVMSMsgPageData[0]));

				} else if (ST_VMS_Type.ST_EVMS.equals(vmsType)) {
					EVMSMsgPageDataSeqHelper.insert(any, msgData.toArray(new EVMSMsgPageData[0]));

				} else if (ST_VMS_Type.ST_TMD.equals(vmsType)) {
					TMDMsgPageDataSeqHelper.insert(any, msgData.toArray(new TMDMsgPageData[0]));
				}
				vData.pages = any;
				vms[i] = vData;
			}
		} catch (final Exception e) {
			log.debug("[VMSLibraryHelper] convert(T_VMS[]) Failed!", e);
		}
		return vms;
	}

	private static List<IDLEntity> getVMSMsgPageData(final ST_VMS_Type vmsType, final String msgTypeSeq,
			final String msgSeq, final String flashSeq) {
		final String[] msgType = StringUtil.split(msgTypeSeq, Constant.MESSAGE_PAGE_SEPERATOR);
		final String[] msg = StringUtil.split(msgSeq, Constant.MESSAGE_PAGE_SEPERATOR);
		final String[] flash = StringUtil.split(flashSeq, Constant.MESSAGE_PAGE_SEPERATOR);

		if ((msgType.length == msg.length) && (msg.length == flash.length)) {
			final List<IDLEntity> msgPages = new ArrayList<IDLEntity>();

			for (int i = 0; i < msgType.length; i++) {
				boolean flashMode;
				try {
					flashMode = Integer.parseInt(flash[i].trim()) > 0;

				} catch (final NumberFormatException ex) {
					flashMode = false; // default not flashing
				}

				if (ST_VMS_Type.ST_AVMS.equals(vmsType))
					msgPages.add(new AVMSMsgPageData(msgType[i], msg[i], flashMode,
							(short) Constant.DEFAULT_VMS_DURATION));

				else if (ST_VMS_Type.ST_EVMS.equals(vmsType))
					msgPages.add(new EVMSMsgPageData(msgType[i], msg[i], flashMode,
							(short) Constant.DEFAULT_VMS_DURATION));

				else if (ST_VMS_Type.ST_TMD.equals(vmsType))
					msgPages.add(new TMDMsgPageData(msgType[i], msg[i], flashMode,
							(short) Constant.DEFAULT_VMS_DURATION));

			}
			return msgPages;
		} else {
			log.error("[VMSLibraryHelper] getAVMSMsgPageData() Page number mismatch", new Exception(
					"Page number mismatch :\n\tvmsType=" + vmsType + "\n\tmsgTypeSeq=" + msgTypeSeq + "\n\tmsgSeq="
							+ msgSeq + "\n\tflashSeq=" + flashSeq));
			return new ArrayList<IDLEntity>();
		}
	}

	/**
	 * convert VMSMsgData[] to T_VMS[]
	 * 
	 * @param vmslist
	 *            VMSMsgData[]
	 * @return T_VMS[]
	 */
	public static T_ST_VMS[] convertFromVMSMsgData(final ST_VMS_Type vmstype, final VMSMsgData[] vmslist) {
		final T_ST_VMS[] vms = new T_ST_VMS[vmslist.length];

		for (int i = 0; i < vmslist.length; i++) {
			final T_ST_VMS tData = new T_ST_VMS();
			tData.VMS_Type = vmstype;
			tData.Expway_Code = Integer.parseInt(vmslist[i].expresswayCode);
			tData.Category_Label = Integer.parseInt(vmslist[i].categoryID);
			if (vmslist[i].inhibition) {
				tData.Inhibition = 1;
			} else {
				tData.Inhibition = 0;
			}
			tData.Page_Flag = mergeVMS(vmstype, vmslist[i])[0];
			tData.Page_Msg = mergeVMS(vmstype, vmslist[i])[1];
			tData.Flash_Mode = mergeVMS(vmstype, vmslist[i])[2];
			tData.Seq_No = -1;
			vms[i] = tData;
		}
		return vms;
	}

	/**
	 * to convert VMSMsgData to a String array, return a String[] String[0] : page_flag (message type) String[1] :
	 * message String[2] : flash mode
	 * 
	 * @param type
	 *            true: AVMS, false: TMD
	 * @param vms
	 * @return
	 */
	private static String[] mergeVMS(final ST_VMS_Type vmsType, final VMSMsgData vms) {
		final String[] vmsMsg = new String[3];
		final StringBuffer pageFlag = new StringBuffer();
		final StringBuffer msg = new StringBuffer();
		final StringBuffer flash = new StringBuffer();

		if (ST_VMS_Type.ST_AVMS.equals(vmsType)) {
			final AVMSMsgPageData[] pageData = AVMSMsgPageDataSeqHelper.extract(vms.pages);
			for (int i = 0; i < pageData.length; i++) {
				if (i == 0) {
					pageFlag.append(pageData[i].msgType);
					msg.append(pageData[i].msg);
					if (pageData[i].flashing) {
						flash.append("1");
					} else {
						flash.append("0");
					}
				} else {
					pageFlag.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msgType);
					msg.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msg);
					if (pageData[i].flashing) {
						flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
					} else {
						flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
					}
				}
			}
		} else if (ST_VMS_Type.ST_EVMS.equals(vmsType)) {
			final EVMSMsgPageData[] pageData = EVMSMsgPageDataSeqHelper.extract(vms.pages);
			for (int i = 0; i < pageData.length; i++) {
				if (i == 0) {
					pageFlag.append(pageData[i].msgType);
					msg.append(pageData[i].msg);
					if (pageData[i].flashing) {
						flash.append("1");
					} else {
						flash.append("0");
					}
				} else {
					pageFlag.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msgType);
					msg.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msg);
					if (pageData[i].flashing) {
						flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
					} else {
						flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
					}
				}
			}
		} else if (ST_VMS_Type.ST_TMD.equals(vmsType)) {
			final TMDMsgPageData[] pageData = TMDMsgPageDataSeqHelper.extract(vms.pages);
			for (int i = 0; i < pageData.length; i++) {
				if (i == 0) {
					pageFlag.append(pageData[i].msgType);
					msg.append(pageData[i].msg);
					if (pageData[i].flashing) {
						flash.append("1");
					} else {
						flash.append("0");
					}
				} else {
					pageFlag.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msgType);
					msg.append(Constant.MESSAGE_PAGE_SEPERATOR + pageData[i].msg);
					if (pageData[i].flashing) {
						flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "1");
					} else {
						flash.append(Constant.MESSAGE_PAGE_SEPERATOR + "0");
					}
				}
			}
		}
		vmsMsg[0] = pageFlag.toString();
		vmsMsg[1] = msg.toString();
		vmsMsg[2] = flash.toString();

		return vmsMsg;
	}
}