package itransport.oim.intf.simints.corba.servant;

import IT2TS.T_Avalanche;
import IT2TS.sendTSObjectPOA;

public class CorbaServantTS extends sendTSObjectPOA {

	@Override
	public boolean sendPing() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean setAvalanche(T_Avalanche avalanche) {
		// TODO Auto-generated method stub
		return true;
	}

}
