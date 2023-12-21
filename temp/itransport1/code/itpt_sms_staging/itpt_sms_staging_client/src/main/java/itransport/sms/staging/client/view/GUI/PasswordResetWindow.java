package itransport.sms.staging.client.view.GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.AccountController;
import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.util.PrivateKeyProvider;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.response.GeneralResponse;
import itransport.sms.staging.common.security.KeyGenerator;
import itransport.sms.staging.common.util.BinaryHelper;

import javax.swing.JPasswordField;
import javax.swing.JProgressBar;

import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JTextArea;
import java.awt.SystemColor;
import java.awt.Toolkit;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class PasswordResetWindow implements IListener,IShutDownListener {
	private static final Logger logger = LoggerFactory.getLogger(PasswordResetWindow.class);

	private String newPrivateKey;
	private String newPublicKey;
	private String origConfigFile;
	private String pwErrors;

	private PasswordResetWindow window;
	private IListener listener;
	private WindowAdapter closeToShutdown;
	private JFrame frmResetPW;
	private JTextField txtUserName;
	private JLabel lblNewLabel;
	private JLabel lblPassword;
	private JLabel lblNewPassword;
	private JLabel lblRetypeNewPassword;
	private JPasswordField pwdOrigPassword;
	private JPasswordField pwdNewPassword;
	private JPasswordField pwdRetypeNewPassword;
	private JPanel inputPanel;
	private JPanel buttonPanel;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PasswordResetWindow window = new PasswordResetWindow("", "",
							ConfigurationController.getInstance().getClientConfigFilePath(), false, 
							new IListener() {@Override
								public void update(Object updates) {}});
					window.frmResetPW.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void setVisibility(boolean status) {
		this.frmResetPW.setVisible(status);
	}
	
	public JFrame getFrame() {
		return this.frmResetPW;
	}
	
	/**
	 * Create the application.
	 * 
	 */
	public PasswordResetWindow(String username, String password, String configFile, boolean toShutdown, IListener source)
			throws NoSuchAlgorithmException, NoSuchProviderException {
		ShutDownController.getInstance().registerShutDownListener(this);
		
		initialize(username, password, configFile,toShutdown);
		
		window = this;
		listener = source;
		origConfigFile = configFile;
		KeyGenerator gen = new KeyGenerator();
		gen.createKeys();
		newPrivateKey = BinaryHelper.binaryToBase64Encode(gen.getPrivateKey().getEncoded());
		newPublicKey = BinaryHelper.binaryToBase64Encode(gen.getPublicKey().getEncoded());
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize(String username, String password, String configFile, final boolean toShutdown) {
		frmResetPW = new JFrame();
		frmResetPW.setResizable(false);
		frmResetPW.setTitle("iTransport SMS Staging Client - Reset Password");
		//frmResetPW.setIconImage(Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icon.png")));
		frmResetPW.setBounds(100, 100, 450, 274);
		frmResetPW.setLocationRelativeTo(null); 
		frmResetPW.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frmResetPW.getContentPane().setLayout(null);
		
		closeToShutdown = new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				if (toShutdown) {
					logger.info("Shutting down..");
					ShutDownController.getInstance().shutdown();
				}
			}
		};
		
		frmResetPW.addWindowListener(closeToShutdown);
		
		inputPanel = new JPanel();
		inputPanel.setBounds(0, 0, 444, 208);
		frmResetPW.getContentPane().add(inputPanel);
		inputPanel.setLayout(null);

		lblNewLabel = new JLabel("Username:");
		lblNewLabel.setBounds(18, 16, 155, 16);
		inputPanel.add(lblNewLabel);

		lblPassword = new JLabel("Original Password:");
		lblPassword.setBounds(18, 46, 155, 16);
		inputPanel.add(lblPassword);

		txtUserName = new JTextField();
		txtUserName.setBounds(185, 11, 249, 24);
		inputPanel.add(txtUserName);
		txtUserName.setColumns(10);
		txtUserName.setText(username);

		pwdOrigPassword = new JPasswordField();
		pwdOrigPassword.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (pwdOrigPassword.getPassword().length > 0) {
					lblPassword.setForeground(Color.BLACK);
				} else {
					lblPassword.setForeground(Color.RED);
				}
			}
		});
		pwdOrigPassword.setBounds(185, 41, 249, 26);
		inputPanel.add(pwdOrigPassword);
		pwdOrigPassword.setText(password);

		lblNewPassword = new JLabel("New Password:");
		lblNewPassword.setBounds(18, 78, 155, 16);
		inputPanel.add(lblNewPassword);

		lblRetypeNewPassword = new JLabel("Retype New Password:");
		lblRetypeNewPassword.setBounds(18, 110, 155, 16);
		inputPanel.add(lblRetypeNewPassword);

		pwdNewPassword = new JPasswordField();
		pwdNewPassword.setBounds(185, 73, 249, 26);
		inputPanel.add(pwdNewPassword);

		pwdRetypeNewPassword = new JPasswordField();
		pwdRetypeNewPassword.setBounds(185, 106, 249, 26);
		inputPanel.add(pwdRetypeNewPassword);

		JTextArea txtrPleaseBe = new JTextArea();
		txtrPleaseBe.setBounds(18, 145, 416, 58);
		inputPanel.add(txtrPleaseBe);
		txtrPleaseBe.setForeground(Color.RED);
		txtrPleaseBe.setFont(new Font("Lucida Grande", Font.PLAIN, 10));
		txtrPleaseBe.setLineWrap(true);
		txtrPleaseBe.setBackground(SystemColor.window);
		txtrPleaseBe.setWrapStyleWord(true);
		txtrPleaseBe.setText(
				"* Please be advised that the client account secret key will also be regenerated automatically.\r\n* New account secret keys can be viewed from \" User > View/Edit Configuration\" after logging in. ");

		final String initConfigFile = configFile;
		System.out.println("Initial Config file saved as : " + initConfigFile);

		buttonPanel = new JPanel();
		buttonPanel.setBounds(0, 205, 444, 50);
		frmResetPW.getContentPane().add(buttonPanel);


		JButton btnChangePassword = new JButton("Change Password");
		btnChangePassword.setBounds(273, 7, 161, 23);
		btnChangePassword.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				inputPanel.setEnabled(false);
				buttonPanel.setEnabled(false);
				String userName = txtUserName.getText();
				String oldPassword = new String(pwdOrigPassword.getPassword());
				String newPassword = new String(pwdNewPassword.getPassword());

				if (isValidInput()) {
					logger.info("Password Reset Input valid. Username: " + userName + " old password: " + oldPassword);
				AccountController.getInstance().changePassword(userName, oldPassword, newPassword, newPublicKey, newPrivateKey,
						window);
				}
				else {
					JOptionPane.showMessageDialog(null, "There are one or more errors preventing password reset: " + pwErrors);
				}
				
			}
		});
		buttonPanel.setLayout(null);
		buttonPanel.add(btnChangePassword);
	}

	@Override
	public void update(Object updates) {
		try {
			GeneralResponse response = (GeneralResponse) updates;
			String userName = txtUserName.getText();
			String newPassword = new String(pwdNewPassword.getPassword());
			logger.info(response.toString());
			
			if (RequestResult.SUCCESS.toString().equals(response.getResult())) {
				JOptionPane.showMessageDialog(frmResetPW, "Password successfully changed.");
				
				ConfigurationController.getInstance().addProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME, userName);
				ConfigurationController.getInstance().addProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD, newPassword);
				ConfigurationController.getInstance().addProperties(Constant.CONST_KEY_PRIVATE_KEY_value, newPrivateKey);
				ConfigurationController.getInstance().writeConfigFile();
				
				ViewController.getInstance().toggleComponents(frmResetPW,false);
				
				logger.info("Re-set private key");
				PrivateKeyProvider.resetPrivateKey();
				
				listener.update(response);
				Thread.sleep(1000);
				frmResetPW.removeWindowListener(closeToShutdown);
				frmResetPW.dispose();
				//ShutDownController.getInstance().shutdown();
				//System.exit(0);
			} else {
				String[] options = new String[] { "Retry", "Close Application" };
				
				String msg = "Unable to reset login details. " + response.getRemark();
				int dialogResult = JOptionPane.showOptionDialog(null, msg, "Password Reset - Failed", JOptionPane.DEFAULT_OPTION,
						JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

				int answer = dialogResult;

				switch (dialogResult) {
				case JOptionPane.YES_OPTION:
					pwdOrigPassword.setText("");
					pwdNewPassword.setText("");
					pwdRetypeNewPassword.setText("");
					ViewController.getInstance().toggleComponents(frmResetPW,true);

					break;
				case JOptionPane.NO_OPTION:
					ShutDownController.getInstance().shutdown();
					break;
				}

				throw new Exception("Change Password is not successful. " + response.getRemark());
			}
		} catch (Exception e) {
			logger.error("Error to process Response", e);
		}
	}
	
	public boolean isValidInput() {
		String userName = txtUserName.getText();
		String oldPassword = new String(pwdOrigPassword.getPassword());
		String newPassword = new String(pwdNewPassword.getPassword());
		String newPwRetype = new String(pwdRetypeNewPassword.getPassword());
		
		String newline = System.getProperty("line.separator");
		
		boolean valid = true;
		pwErrors = "";

		if (userName.length()==0) {
			valid = false;
			pwErrors = pwErrors + newline + ">> Invalid Username.  ";
		}
		if (oldPassword.length()==0) {
			pwErrors = pwErrors + newline + ">> Invalid Old Password.  ";
			valid = false;
		}
		if (newPassword.length()==0) {
			pwErrors = pwErrors + newline + ">> Invalid New Password.  ";
			valid = false;
		}
		if (!newPassword.equals(newPwRetype) ) {
			pwErrors = pwErrors + newline + ">> New passwords do not match.  ";
			valid = false;
		}
		return valid;
	}

	@Override
	public void shutdown() {

		frmResetPW.dispose();
	}


}
