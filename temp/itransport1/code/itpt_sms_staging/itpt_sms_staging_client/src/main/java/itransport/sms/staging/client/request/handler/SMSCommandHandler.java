package itransport.sms.staging.client.request.handler;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

import itransport.sms.staging.client.util.Constant;

public class SMSCommandHandler {
	private static SMSCommandHandler instance = null;
	private static String[] allPhoneNumbers;
	private static String msg = "";
	
	public SMSCommandHandler() {
		
	}
	
	public static SMSCommandHandler getInstance() {
		if (instance == null) {
			instance = new SMSCommandHandler();
		}
		return instance;
	}
	
	public void handleSMSCommand(String[] args) {
		if (validateInput(args)) {
			System.out.println("sending to num: " + Arrays.toString(allPhoneNumbers));
			System.out.println("sending with msg: " + msg);
			RequestSender.getInstance().sendMsgToServer(allPhoneNumbers, msg);

		} else {
			System.out.println(
					"Invalid parameters found.\n -num      phone numbers (delimiter +)\n -msg    SMS mssage content\n");
			return;
		}
	}

	public static void main(String[] args) {
		String[] test = new String[6];
		test[0] = "-num";
		test[1] = "6582016781,81618671";
		test[2] = "-msg";
		test[3] = "testing,";
		test[4] = " abc!";
		test[5] = "do;";
		
		SMSCommandHandler.getInstance().handleSMSCommand(test);
	}

	private static boolean validateInput(String[] args) {
		boolean numFound = false;
		boolean msgFound = false;

		String argStr = arrayToString(args, "::");		
		StringTokenizer st = new StringTokenizer(argStr, "-");
		while (st.hasMoreTokens()) {
			String tmpStr = st.nextToken();
			StringTokenizer tmpStrTkn = new StringTokenizer(tmpStr, "::");
			String tmpKey = tmpStrTkn.nextToken();
			if (tmpKey.equalsIgnoreCase("num")) {
				while (tmpStrTkn.hasMoreTokens()) {
					String numberStr = tmpStrTkn.nextToken();
					allPhoneNumbers = numberStr.split(Constant.CONST_SENDING_NUMBER_DELIMITER);
				}
				numFound = true;
			} else if (tmpKey.equalsIgnoreCase("msg")) {
				String msgStr = "";
				while (tmpStrTkn.hasMoreTokens()) {
					msgStr += tmpStrTkn.nextToken();
					msgStr += " ";
				}
				
				System.out.println("Raw message: " + msgStr.trim());
				msg = msgStr.trim();
						
//				try {
//					msg = URLEncoder.encode(msgStr.trim(), "UTF-8");
//				} catch (UnsupportedEncodingException e) {
//					System.out.println("UnsupportedEncodingException");
//				}
				msgFound = true;
			}
		}
		return numFound && msgFound;
	}

	private static String arrayToString(String[] a, String separator) {
		StringBuffer result = new StringBuffer();
		if (a.length > 0) {
			result.append(a[0]);
			for (int i = 1; i < a.length; i++) {
				result.append(separator);
				result.append(a[i]);
			}
		}
		return result.toString();
	}

}
