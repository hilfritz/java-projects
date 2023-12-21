package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when VMS push is detected
 */
public interface VMSCallbackInterface {
	
	public void onPush(InputStream inputStream, String filename, String username);
	
}
