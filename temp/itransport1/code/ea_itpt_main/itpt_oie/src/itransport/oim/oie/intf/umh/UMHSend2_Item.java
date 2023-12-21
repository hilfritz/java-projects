package itransport.oim.oie.intf.umh;

import itransport.ITPT_UMH_ITSAlarmOpen;

public class UMHSend2_Item extends UMHSend_Base2 {

	@Override
	public void send() {
		log.debug("UMHSend2_Item.sends(), Alarm ID=" + getAlarmID() + ", Unique ID=" + getUniqueID());
		UMHSendHandling.addToBuffer_UMH2(this);

	}

	public UMHSend2_Item(ITPT_UMH_ITSAlarmOpen data) {
		_data = data;
	}

}
