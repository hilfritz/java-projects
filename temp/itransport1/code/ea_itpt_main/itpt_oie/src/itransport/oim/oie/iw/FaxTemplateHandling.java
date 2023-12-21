package itransport.oim.oie.iw;

import org.apache.log4j.Logger;

import itransport.FaxIrItemStruct;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.db.his.DB_His_Log;
import itransport.oim.oie.db.ope.DB_FaxTemplate;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.logging.LogString;

/**
 * <p>
 * Title: FaxTemplateHandling
 * </p>
 * <p>
 * Description: Handles Fax Template requests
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

public class FaxTemplateHandling {
	private static Logger log = Logger.getLogger(FaxTemplateHandling.class);

	public static FaxIrItemStruct[] getTemplate(String templ_type) {
		log.debug("FaxTemplateHandling.getTemplate() START");
		FaxIrItemStruct[] returnStruct = null;
		try {
			returnStruct = DB_FaxTemplate.retrieveTemplate(templ_type);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("FaxTemplateHandling.getTemplate() END");
		return returnStruct;
	} // end getTemplate()

	public static int updateTemplate(String userID, String templ_type, FaxIrItemStruct[] structList) {
		int count = 0; // records total number of records deleted and inserted.

		log.debug("FaxTemplateHandling.updateTemplate() START");
		try {
			count = DB_FaxTemplate.updateTemplate(templ_type, structList);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}

		if (count > 0) { // if at least an activity was registered
			// Signal other CCMs
			CorbaEventChannel.sendToAllCCM_FaxTemplateUpdate(structList);
			// log user activity
			UserProfile config = UserLogHandling.retrieveUserProfile(userID);
			if (config != null) {
				String logString = "";
				for (int i = 0; i < structList.length; i++) {
					logString += LogString.toString(structList[i]);
				}
				DB_His_Log.logOPECmd(config, "TMPL_CONF", "", logString);
			} else {
				log.debug("Unable to get user configuration.");
			}
		}
		log.debug("FaxTemplateHandling.updateTemplate() END");

		return count;
	} // end updateTemplate()

	public FaxTemplateHandling() {
	}

}
