package itransport.diss.logic;

import itransport.diss.data.User;
import itransport.diss.intf.db.MySqlDAO;
import itransport.diss.intf.ea.EAInvoker;

import java.util.List;

public class PushData {

	private static final String		ONE_MINS_TD			= "XML_TD_1";
	private static final String		ONE_MINS_TD_Spd		= "XML_TD_Spd_1";
	private static final String		ONE_MINS_TD_Vol		= "XML_TD_Vol_1";
	private static final String		ONE_MINS_TD_Time	= "XML_TD_Time_1";

	public static void pushData(String trafficData) {

		boolean is1MinsTD = is1MinsTD(trafficData);
		if (is1MinsTD) {
			trafficData = cleanupTrafficData(trafficData);
		}
		
		String fgTrafficDataString = null;
		if (trafficData.startsWith("FG_VM_")){
			fgTrafficDataString = trafficData;
			trafficData = "FG_VM";
		}
		List<User> userList = MySqlDAO.getAllActiveAuthenticatedUsers(trafficData, is1MinsTD);

		if(fgTrafficDataString != null) {
			trafficData = fgTrafficDataString;
		}
		
		if (userList != null && userList.size() > 0) {
			for (int i = 0; i < userList.size(); i++) {
				final User user = userList.get(i);
				final String userIp = user.getUserIp();
				final int portNo = user.getPortNo();
				final String userName = user.getUserName();
				PushAllUsers pushAllUsers = new PushAllUsers(userIp, portNo, userName, trafficData);
				(new Thread(pushAllUsers)).start();
			}
		}
	}

	private static class PushAllUsers implements Runnable {

		private String	userIp		= null;
		private int		portNo		= 0;
		private String	userName	= null;
		private String	trafficData	= null;

		public PushAllUsers(String userIp, int portNo, String userName, String trafficData) {
			if (userIp != null) {
				this.userIp = userIp.trim();
				this.portNo = portNo;
				this.userName = userName.trim();
				this.trafficData = trafficData;
			}
		}

		public void run() {
			if (MySqlDAO.isOkToConnect(userName)) {
				LogPushServices.logPushEventToClient(userIp, portNo, userName, trafficData);
				EAInvoker.executeFunction(trafficData, userName, userIp, portNo);
			}
		}
	}
	
	//Determine whether trafficData is 1mins Traffic Data
	private static boolean is1MinsTD(String trafficData) {
		if (ONE_MINS_TD.equals(trafficData) ||
			ONE_MINS_TD_Spd.equals(trafficData)	||
			ONE_MINS_TD_Time.equals(trafficData) ||
			ONE_MINS_TD_Vol.equals(trafficData)) {
			return true;
		} else {
			return false;
		}
	}
	
	// Remove the ending "_1" for 1mins Traffic Data
	private static String cleanupTrafficData(String trafficData) {
		return trafficData.replace("_1", "");
	}
}
