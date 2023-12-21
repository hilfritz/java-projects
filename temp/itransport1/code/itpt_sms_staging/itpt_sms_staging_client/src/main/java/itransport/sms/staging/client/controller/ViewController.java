package itransport.sms.staging.client.controller;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Toolkit;
import java.awt.Window;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.List;

import javax.swing.JDialog;
import javax.swing.JFrame;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.client.view.GUI.ConfigWindow;
import itransport.sms.staging.client.view.GUI.InboxWindow;
import itransport.sms.staging.client.view.GUI.LoginDialog;
import itransport.sms.staging.client.view.GUI.NewSMSWindow;
import itransport.sms.staging.client.view.GUI.ManageAcctWindow;
import itransport.sms.staging.client.view.GUI.PasswordResetWindow;
import itransport.sms.staging.common.model.data.User;

public class ViewController {
	private static final Logger logger = LoggerFactory.getLogger(ViewController.class);
	private static final ViewController instance = new ViewController();

	private ViewController() {

	}

	public static ViewController getInstance() {
		return instance;
	}

	public void popLoginDialog() {

		try {

			LoginDialog dialog = new LoginDialog();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void popPasswordReset(final String username, final String password, final boolean shutdown, final IListener source) {
		logger.info("popPasswordReset start.");
		new Thread() {
			@Override
			public void run() {
				try {
					PasswordResetWindow window;
					window = new PasswordResetWindow(username, password,
							ConfigurationController.getInstance().getClientConfigFilePath(),shutdown, source);
					relocateFrame(window.getFrame());
					window.setVisibility(true);
					
					logger.info("popPasswordReset end.");
				} catch (NoSuchAlgorithmException | NoSuchProviderException e) {
					logger.error("PasswordResetWindow failed to open. ", e);

				}
			}
		}.start();
	}


	public void showInboxWindow(final String username) {
		new Thread() {
			@Override
			public void run() {

				try {

					AccountController.getInstance().lookupUsername(username, new IListener<User>() {
						@Override
						public void update(User updates) {
							InboxWindow inbox = new InboxWindow(updates);
							inbox.setVisible(true);
						}

					});

				} catch (Exception e) {
					logger.error("Inbox Window failed to open. ", e);
				}
			}
		}.start();
	}

	public void showLoginWindow() {
//TODO remove login window
		try {

			LoginDialog dialog = new LoginDialog();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
			logger.info("Login Window opened.");
		} catch (Exception e) {
			logger.error("Login Window failed to open.", e);
		}

	}

	public void showSendSMSWindow(final String username, final String phoneNumber) {

		try {
			NewSMSWindow window = new NewSMSWindow(username, phoneNumber);

			relocateFrame(window.getFrame());

			window.setVisible(true);
			logger.info("Send SMS Window opened.");
		} catch (Exception e) {
			logger.error("Send SMS Window failed to open. ", e);
		}

	}

	public void showManageAcctWindow() {
		new Thread() {
			@Override
			public void run() {
				try {

					ManageAcctWindow window = new ManageAcctWindow();
					relocateFrame(window.getFrame());
					window.setVisible(true);
					logger.info("Manage User Window opened.");
				} catch (Exception e) {
					logger.error("Manage User Window failed to open. ", e);
				}
				
			}
		}.start();

	}



	public void showConfigViewer() {
		new Thread() {
			@Override
			public void run() {
	
				ConfigWindow window;
	
				window = new ConfigWindow();
				relocateFrame(window.getFrame());
				window.setVisibility(true);
				logger.info("showChangeConfigWindow opened");
			}
		}.start();
	}

	public void toggleComponents(Container container, boolean enable) {
		Component[] components = container.getComponents();
		for (Component component : components) {
			component.setEnabled(enable);
			if (component instanceof Container) {
				toggleComponents((Container) component, enable);
			}
		}
	}
	


	public void relocateFrame(JFrame frame) {
		int offset = 30;
		int x = 0;
		int y = 0;

		Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
		int maxX = dim.width - frame.getWidth();
		int maxY = dim.height - frame.getHeight();
		for (Window w : Window.getWindows()) {
			if (w.isShowing() && w.getClass() == JFrame.class) {

				// treat inbox separately to avoid covering the inbox or initialization window
				if (w.getX() > x) {
					if (((JFrame) w).getTitle().matches(".*Inbox.*") | ((JFrame) w).getTitle().matches(".*Initialization.*")) {
						x = w.getX() + ((JFrame) w).getWidth(); 
					} else {
						x = w.getX();
					}
				}

				if (w.getY() > y) {
					y = w.getY();
				}
			}

		}
		x += offset;
		y += offset;

		if (x > maxX || y > maxY) {
			// If frame runs off the screen, revert to default OS placement.
			frame.setLocationByPlatform(true);
		} else {
			frame.setLocation(x, y);
		}

	}


}
