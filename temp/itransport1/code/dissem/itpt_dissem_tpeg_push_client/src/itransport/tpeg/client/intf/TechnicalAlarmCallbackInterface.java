package itransport.tpeg.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when technical alarm
 * push is detected
 * 
 * @author kokkuan.ang
 * 
 */
public interface TechnicalAlarmCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
