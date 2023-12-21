package itransport.tpeg.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when travel time push is
 * detected
 * 
 * @author WangDa
 * 
 */
public interface EATravelTimeCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
