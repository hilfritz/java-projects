package itransport.sms.staging.client.request.handler;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Scanner;

import itransport.sms.staging.client.controller.AccountController;
import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.response.GeneralResponse;
import itransport.sms.staging.common.security.KeyGenerator;
import itransport.sms.staging.common.util.BinaryHelper;

public class ChangePasswordHandler implements IListener {
	private static String userName;
	private static String oldPW, newPW, newRePW;
	private static String newPrivateKey, newPublicKey;

	private static ChangePasswordHandler instance = null;

	public ChangePasswordHandler() {
	}

	public static ChangePasswordHandler getInstance() {
		if (instance == null) {
			instance = new ChangePasswordHandler();
		}
		return instance;
	}

	public void changePW() {
		try {
			userName = ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD);

			KeyGenerator gen = new KeyGenerator();
			gen.createKeys();
			newPrivateKey = BinaryHelper.binaryToBase64Encode(gen.getPrivateKey().getEncoded());
			newPublicKey = BinaryHelper.binaryToBase64Encode(gen.getPublicKey().getEncoded());

			Scanner scanner = new Scanner(System.in);
			System.out.println("Enter 'q' to exit at anytime...");

			System.out.println("Enter your user name: ");
			userName = scanner.nextLine();
			if (userName.compareToIgnoreCase("q") == 0) {
				scanner.close();
				return;
			}

			System.out.println("Enter your current password: ");
			oldPW = scanner.nextLine();
			if (oldPW.compareToIgnoreCase("q") == 0) {
				scanner.close();
				return;
			}

			while (true) {
				while (true) {
					System.out.println("Enter your new password: ");
					newPW = scanner.nextLine();

					if (newPW.compareToIgnoreCase("q") == 0) {
						scanner.close();
						return;
					}

					System.out.println("Re-Enter your new password: ");
					newRePW = scanner.nextLine();

					if (newRePW.compareToIgnoreCase("q") == 0) {
						scanner.close();
						return;
					}

					if (newRePW.compareTo(newPW) == 0) {
						break;
					} else {
						System.out.println("You two inputs do not match, please try again!");
					}
				}

				System.out.println("Confirm to change your password? (N/Y)");
				String confirmToChange = scanner.nextLine();

				if (confirmToChange.compareToIgnoreCase("q") == 0) {
					scanner.close();
					return;
				}

				if (confirmToChange.compareToIgnoreCase("Y") == 0) {
					System.out.println("Changing your password");
					AccountController.getInstance().changePassword(userName, oldPW, newPW, newPublicKey, newPrivateKey,
							instance);
					break;
				}
			}

			scanner.close();
		} catch (Exception e) {
			System.out.println("Exception when change password: " + e);
		}
	}

	public static void main(String[] args) throws NoSuchAlgorithmException, NoSuchProviderException {
		ChangePasswordHandler.getInstance().changePW();
	}

	@Override
	public void update(Object updates) {
		try {
			GeneralResponse response = (GeneralResponse) updates;

			if (RequestResult.SUCCESS.toString().equals(response.getResult())) {
				ConfigurationController.getInstance().addProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME, userName);
				ConfigurationController.getInstance().addProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD, newPW);
				ConfigurationController.getInstance().addProperties(Constant.CONST_KEY_PRIVATE_KEY_value,
						newPrivateKey);
				ConfigurationController.getInstance().writeConfigFile();

				System.out.println("Your password has been changed successfully");
			} else {
				System.out.println("Your password has NOT been changed successfully");
			}
		} catch (Exception e) {
			System.out.println("Error to process Response: " + e);
		}
	}
}
