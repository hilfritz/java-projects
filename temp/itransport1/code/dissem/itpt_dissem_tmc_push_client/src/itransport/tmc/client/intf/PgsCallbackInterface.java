package itransport.tmc.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when pgs push is
 * detected
 * 
 * @author kokkuan.ang
 * 
 */
public interface PgsCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
