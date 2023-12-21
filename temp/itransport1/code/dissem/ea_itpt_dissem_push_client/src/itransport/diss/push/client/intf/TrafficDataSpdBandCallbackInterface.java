package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when traffic data Spd Band push is detected
 */
public interface TrafficDataSpdBandCallbackInterface {

	public void onPush(InputStream inputStream, String filename, String username);

}
