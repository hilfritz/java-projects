package itransport.tpeg.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when traffic speed push
 * is detected
 * 
 * @author kokkuan.ang
 * 
 */
public interface TrafficSpeedCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
