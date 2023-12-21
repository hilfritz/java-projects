package itransport.sms.staging.client.view.GUI;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JScrollBar;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.border.SoftBevelBorder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.AccountController;
import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.response.auth.LoginResponse;

import javax.swing.border.BevelBorder;
import javax.swing.ScrollPaneConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.Toolkit;

public class InitializeWindow implements IShutDownListener{
	private static final Logger logger = LoggerFactory.getLogger(InitializeWindow.class);

	private JFrame frmInitWindow;
	private JTextArea txtLog;
	private JScrollPane scrollPane;
	private JProgressBar progressBar;

	private static boolean loadedOnce = false;

	/**
	 * Launch the application.
	 * 
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws InterruptedException {

		InitializeWindow window = new InitializeWindow();
		window.frmInitWindow.setVisible(true);
		window.checkInitSettings();
		int count = 0;
		while (true) {
			Thread.sleep(1000);
		}
	}
	
	public void start() {
		new Thread() {
			@Override
			public void run() {
				checkInitSettings();
			}
		}.start();
	}

	/**
	 * Create the application.
	 */
	public InitializeWindow() {
		ShutDownController.getInstance().registerShutDownListener(this);
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmInitWindow = new JFrame();
		//frmInitWindow.setIconImage(Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("../data/icon.png")));

		frmInitWindow.setResizable(false);
		frmInitWindow.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				if (loadedOnce == false) {
					logger.info(
							"Never successfully loaded once then closing. Not safe to continue application because Authentication information may not be loaded.");
					ShutDownController.getInstance().shutdown();
				}
			}
		});
		frmInitWindow.setTitle("iTransport SMS Staging Client - Initialization");
		frmInitWindow.setBounds(100, 220, 435, 287);

		frmInitWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmInitWindow.getContentPane().setLayout(null);

		JLabel lblProgress = new JLabel("Progress:");
		lblProgress.setBounds(6, 6, 61, 16);
		frmInitWindow.getContentPane().add(lblProgress);

		progressBar = new JProgressBar();
		progressBar.setBackground(Color.WHITE);
		progressBar.setMaximum(5);
		progressBar.setFont(new Font("Lucida Grande", Font.PLAIN, 12));
		progressBar.setBounds(79, 6, 345, 20);
		frmInitWindow.getContentPane().add(progressBar);

		txtLog = new JTextArea();
		txtLog.setForeground(Color.WHITE);
		txtLog.setBackground(Color.BLACK);
		txtLog.setFont(new Font("Times New Roman", Font.PLAIN, 9));
		txtLog.setEditable(false);
		txtLog.setBounds(2, 2, 434, 270);
		frmInitWindow.getContentPane().add(txtLog);

		scrollPane = new JScrollPane(txtLog);
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setViewportBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		scrollPane.setBounds(6, 62, 418, 189);
		frmInitWindow.getContentPane().add(scrollPane);

		JLabel lblDetailStatus = new JLabel("Detail Status:");
		lblDetailStatus.setBounds(6, 34, 94, 16);
		frmInitWindow.getContentPane().add(lblDetailStatus);
	}

	public void setVisible(boolean status) {
		this.frmInitWindow.setVisible(status);
	}

	public void info(String message) {
		txtLog.append("INFO : " + message);
		txtLog.append("\n");
		JScrollBar vertical = scrollPane.getVerticalScrollBar();
		vertical.setValue(vertical.getMaximum());
		frmInitWindow.validate();
	}

	public void error(String message) {
		txtLog.append("ERROR: " + message);
		txtLog.append("\n");
		JScrollBar vertical = scrollPane.getVerticalScrollBar();
		vertical.setValue(vertical.getMaximum());
		frmInitWindow.validate();
	}

	public void debug(String message) {
		txtLog.append("DEBUG: " + message);
		txtLog.append("\n");
		JScrollBar vertical = scrollPane.getVerticalScrollBar();
		vertical.setValue(vertical.getMaximum());
		frmInitWindow.validate();
	}

	public void checkInitSettings() {
		info("Started <iTransport SMS Client>");
		info("Loading iTransport SMS Client Configuration...");
		ConfigurationController.getInstance();
		progressBar.setValue(progressBar.getValue() + 1);
		
		final IListener successPWReset = new IListener() {
			@Override
			public void update(Object updates) {
				info("Login details updated successfully.");
				checkInitSettings();
			}
		};

		if (ConfigurationController.getInstance().isAuthConfigExist()) {
			final String userName = ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME);
			String password = ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD);
			info("Authentication Details is detected.");
			AccountController.getInstance().login(userName, password, new IListener() {

				@Override
				public void update(Object updates) {
					LoginResponse response = (LoginResponse) updates;
					if (RequestResult.SUCCESS.toString().equals(response.getStatus())) {
						info("Login Successful.");
						ViewController.getInstance().showInboxWindow(userName);					
						progressBar.setValue(progressBar.getValue() + 1);
						
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
						frmInitWindow.dispose();
					} else {
						info("Login Failed. Password reset is required to open SMS Inbox on this computer..  ");
						info("Open Password Reset Window.");
						info("Please configure SMS login details with the account provided by administrator...");
						ViewController.getInstance().popPasswordReset("","",true,successPWReset);
						frmInitWindow.dispose();
					}
				}

			});
			
		} else {
			info("iTransport SMS Client Authentication Details is NOT detected.");
			info("Open Password Reset Window.");
			info("Please configure SMS login details with the account provided by administrator...");
			ViewController.getInstance().popPasswordReset("","",true,successPWReset);
		}
		loadedOnce = true;
	}

	@Override
	public void shutdown() {
		frmInitWindow.dispose();
	}
}
