package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when traffic data Vol push is detected
 */
public interface TrafficDataVolCallbackInterface {
	
	public void onPush(InputStream inputStream, String filename, String username);
	
}
