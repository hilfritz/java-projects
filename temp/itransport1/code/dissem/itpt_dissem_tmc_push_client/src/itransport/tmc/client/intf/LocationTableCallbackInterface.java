package itransport.tmc.client.intf;

import java.io.InputStream;

/**
 * This interface will have its onPush method triggered when location table push
 * is detected
 * 
 * @author kokkuan.ang
 * 
 */
public interface LocationTableCallbackInterface {

	public void onPush(InputStream inputStream, String filename);

}
