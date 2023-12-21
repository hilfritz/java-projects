package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when static image push is detected
 */
public interface StaticImageCallbackInterface {

	public void onPush(InputStream inputStream, String filename, String username);

}
