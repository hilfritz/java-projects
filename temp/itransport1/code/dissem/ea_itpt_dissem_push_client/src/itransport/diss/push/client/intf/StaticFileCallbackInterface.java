package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when static file push is detected
 */
public interface StaticFileCallbackInterface {

	public void onPush(InputStream inputStream, String filename, String username);

}
