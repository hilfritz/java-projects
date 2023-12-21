package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when ERP Rate push is detected
 */
public interface ERPRateCallbackInterface {

	public void onPush(InputStream inputStream, String filename, String username);
	
}
