package itransport.sms.staging.client.request.handler;

import itransport.sms.staging.client.util.Constant;

public class MainCommandHandler {

	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("No args provided");
			return;
		}
		
		String[] smsArgs = new String[args.length - 1];

		for (int i = 0; i < args.length - 1; i++) {
			smsArgs[i] = args[i + 1];
		}

		switch (args[0]) {
		case Constant.CONST_SMS_KEYWORD:
			System.out.println("SMS Sending command");
			SMSCommandHandler.getInstance().handleSMSCommand(smsArgs);
			break;
		case Constant.CONST_LINK_KEYWORD:
			System.out.println("Link Checking command");
			LinkCheckHandler.getInstance().checkLinkStatus();
			break;
		case Constant.CONST_PW_KEYWORD:
			System.out.println("Change password command");
			ChangePasswordHandler.getInstance().changePW();
			break;
		default:
			System.out.println("Not recognized command: " + args[0]);
		}

	}

}
