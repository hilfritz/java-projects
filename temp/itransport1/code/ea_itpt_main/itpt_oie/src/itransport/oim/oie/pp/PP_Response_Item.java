package itransport.oim.oie.pp;

import itransport.ResponsePrdPlanStruct;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_Predefined_Plan;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: Predefined_Plan_Response_Item
 * </p>
 * <p>
 * Description: Class representation for predefined response plan
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class PP_Response_Item {

	private ResponsePrdPlanStruct _data;
	private UserProfile _user_profile;

	public int saveToDB() throws Exception {
		return DB_Predefined_Plan.saveResponsePlan(_data);
	}

	public int updateDB() throws Exception {
		return DB_Predefined_Plan.modifyResponsePlan(_data);
	}

	public int deleteFromDB() throws Exception {
		return DB_Predefined_Plan.deleteResponsePlan(_data);
	}

	public void log(String desc) {
		String logString = LogString.toString(_data);
		DB_His_Log.logOPECmd(_user_profile, desc, "" + _data.PP_ID, logString);
	}

	public PP_Response_Item(UserProfile user_profile, ResponsePrdPlanStruct data) {
		_data = data;
		_user_profile = user_profile;
	}

}
