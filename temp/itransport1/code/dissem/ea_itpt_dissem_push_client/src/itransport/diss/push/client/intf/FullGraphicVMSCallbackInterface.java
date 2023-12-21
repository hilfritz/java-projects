package itransport.diss.push.client.intf;

import java.io.InputStream;

/*
 * This interface will have its onPush method triggered when Full Graphic VMS push is detected
 */
public interface FullGraphicVMSCallbackInterface {
	
	public void onPush(InputStream inputStream, String filename, String username);
	
}
