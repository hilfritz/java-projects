package itransport.oim.oie.intf.ea;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.ope.DB_Glide_Site_Arm_Det_EA;
import itransport.oim.oie.util.GlobalVars;

public class EA_GLIDE_DetCountHandler {

	private static Logger log = Logger.getLogger(EA_GLIDE_DetCountHandler.class);

	public static int process(long time, int siteId, itransport.DetectorCountStruct[] detCounts) {

		try {

			log.debug("Execute for SiteId=" + siteId + ", detList=" + detCounts.length + ", time=" + new Date(time));

			List<itransportEA.GLIDEDetVolumeData> toSend = new ArrayList<itransportEA.GLIDEDetVolumeData>();

			for (itransport.DetectorCountStruct detCount : detCounts) {

				int armNo = DB_Glide_Site_Arm_Det_EA.getArmNo(siteId, String.valueOf(detCount.detId));

				if (armNo != DB_Glide_Site_Arm_Det_EA.INVALID_ARM_ID) {
					log.debug("ArmNo=" + armNo + ", siteId =" + siteId + ", detId=" + detCount.detId + ", volume="
							+ detCount.detCount);

					itransportEA.GLIDEDetVolumeData volData = new itransportEA.GLIDEDetVolumeData(siteId, (short) armNo,
							detCount.detId, detCount.detCount, time);

					toSend.add(volData);
				} else {
					log.debug("Not a EA arm ID");
				}
			}

			if (!toSend.isEmpty()) {

				if (log.isDebugEnabled()) {
					for (itransportEA.GLIDEDetVolumeData data : toSend) {
						log.debug("To send to EA:" + data);
					}
				}
				int result = CorbaClientEA
						.OI_EA_GLIDEDet_Volume_Set(toSend.toArray(new itransportEA.GLIDEDetVolumeData[0]));
				log.debug("Send to EA GLIDE result=" + result);
				return result;

			} else {
				log.debug("Nothing to send to EA");
			}
			return GlobalVars.RETURN_SUCCESS;

		} catch (Exception e) {
			log.warn(e);
			return GlobalVars.RETURN_FAILED;
		}
	}
}
