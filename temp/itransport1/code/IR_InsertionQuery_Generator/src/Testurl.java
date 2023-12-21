import java.io.IOException;
import java.io.InputStream;
import java.net.*;
import java.security.cert.Certificate;

import javax.net.ssl.*;

public class Testurl {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String URL = getURL();
		int timeout = 30000;
		int failureRetryInterval = 60000;
		URL obj;
		try {
			obj = new URL(URL);

			System.setProperty("https.protocols", "TLSv1.2");
			HttpsURLConnection con = (HttpsURLConnection) obj.openConnection();
			
			con.setReadTimeout(timeout);
			con.setConnectTimeout(timeout);

			con.setRequestMethod(getRequestMethod());
			int respondCode = con.getResponseCode();
			
			boolean invalidResponse = respondCode != 200;
			if (invalidResponse) {
				
			} else {
				// Handling Valid Respond...
				String respond = null;
				InputStream respondStream = null;
				try {
					respondStream = con.getInputStream();
					respond = readStream(respondStream);
				} finally {
					try {
						respondStream.close();
					} catch (Exception e) {
						System.out.println("Failed to close Respond InputStream..."+
								e);
					} finally {
						respondStream = null;
					}
				}
				//log.info("Respond = " + respond);
			//	processRespond(respond);
				System.out.println(getAccessorName() + " processRespond() done!");
			}
			System.out.println(respondCode);
		} catch (ProtocolException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	private String processPUBXML(String str) {
		String result = null;
		String shortStr = null;
		String replaceLT = null;

		if (str != null) {
			shortStr = str.substring(0, str.length() - 9).substring(74);
			replaceLT = shortStr.replace("&lt;", "<");
			result = replaceLT.replace("&gt;", ">");

			return result;
		}

		return result;
	}
	
	protected void processRespond(String respond) throws Exception {
		String proStr = processPUBXML(respond);

		XMLConverter<CCTVS> converter = new XMLConverter<CCTVS>(CCTVS.class,
				"C:\\Users\\hzlim\\Desktop\\Project_Code\\itransport1_code\\itpt_dissem_pub_client\\resource\\cctv_info.xsd");
		CCTVS object = converter.convertObjectFromXML(proStr);
		
		// Read properties for dynamic changes
		System.out.println(object.getCCTV().size());
	}
	
	private static String readStream(InputStream respondStream) {
		// TODO Auto-generated method stub
		return null;
	}

	protected static String getAccessorName() {
		return "CCTV Info";
	}

	private static String getURL() {
		String URL = "https://app.pub.gov.sg/ShareCCTVDetails/cctvinfo.asmx/GetCCTVInfo?strAuthToken=TLzx90A2DLdhqXPg8XtpDA==";
		return URL;
	}

	protected static String getRequestMethod() {
		return "GET";
	}
}
