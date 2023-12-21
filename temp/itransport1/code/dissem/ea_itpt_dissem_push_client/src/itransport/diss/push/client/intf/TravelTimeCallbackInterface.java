package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when Travel Time push is detected
 */
public interface TravelTimeCallbackInterface {
	
	public void onPush(InputStream inputStream, String filename, String username);

}
