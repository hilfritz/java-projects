package itransport.tpeg.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when roadwork push is
 * detected
 * 
 * @author kokkuan.ang
 * 
 */
public interface RoadworkCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
