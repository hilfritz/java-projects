package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when Road Opening push is detected
 */
public interface RoadOpeningCallbackInterface {
	
	public void onPush(InputStream inputStream, String filename, String username);
	
}
