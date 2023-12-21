package itransport.tpeg.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when incident push is
 * detected
 * 
 * @author kokkuan.ang
 * 
 */
public interface IncidentCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
