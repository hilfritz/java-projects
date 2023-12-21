package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when incident push is detected
 */
public interface IncidentCallbackInterface {
	
	public void onPush(InputStream inputStream, String filename, String username);
	
}
