package itransport.tim;

import itransport.structDisseIncident;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.misc.IncidentObject;
import itransport.tim.misc.IncidentSyncObject;

public class TimIncidentSync {
	public void sendSyncData(structDisseIncident ir) {
		if (TiHubCommonCorba.sendToDissem(ir)) {
			TiHubCurrTrafficInfo._Diss_IncidentListSync.put("" + ir.id,
					new IncidentSyncObject(ir));
		}
	}
}
