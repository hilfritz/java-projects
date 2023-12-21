package itransport.sms.staging.client.view.GUI;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.AccountController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.constant.LoginStatus;
import itransport.sms.staging.common.model.response.auth.LoginResponse;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Toolkit;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginDialog extends JDialog {
	private static final Logger logger = LoggerFactory.getLogger(LoginDialog.class);

	private static final long serialVersionUID = -9213502773773157766L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtUserName;
	private JPasswordField txtPassword;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			LoginDialog dialog = new LoginDialog();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			logger.error("Failed to start the login dialog", e);
		}
	}

	/**
	 * Create the dialog.
	 */
	public LoginDialog() {
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage(LoginDialog.class.getResource("/javax/swing/plaf/metal/icons/ocean/maximize-pressed.gif")));
		setTitle("iTransport SMS Staging Client");
		setBounds(100, 100, 330, 139);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblUserName = new JLabel("User Name:");
		lblUserName.setBounds(24, 18, 96, 16);
		contentPanel.add(lblUserName);

		txtUserName = new JTextField();
		txtUserName.setToolTipText("Username for iTransport SMS Staging Client.");
		txtUserName.setBounds(132, 13, 178, 26);
		contentPanel.add(txtUserName);
		txtUserName.setColumns(10);

		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setBounds(24, 46, 96, 16);
		contentPanel.add(lblPassword);

		txtPassword = new JPasswordField();
		txtPassword.setToolTipText("Password of the user account.");
		txtPassword.setBounds(132, 41, 178, 26);
		contentPanel.add(txtPassword);
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton LoginButton = new JButton("Login");
				LoginButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						AccountController.getInstance().login(txtUserName.getText(),
								new String(txtPassword.getPassword()), new IListener() {
									@Override
									public void update(Object updates) {
										LoginResponse status = (LoginResponse) updates;
										if (LoginStatus.SUCCESS.toString().equals(status.getStatus())) {
											JOptionPane.showConfirmDialog(contentPanel, status.getRemark(), "iTransport SMS Client",
													JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE);
											ViewController.getInstance().showInboxWindow(txtUserName.getText());
											dispose();
											
										} else if (LoginStatus.BLOCKED.toString().equals(status.getStatus())) {
											JOptionPane.showConfirmDialog(contentPanel,
													"Password reset required. Please follow the password reset process.",
													"iTransport SMS Client", JOptionPane.OK_CANCEL_OPTION,
													JOptionPane.ERROR_MESSAGE);
//											ViewController.getInstance().popPasswordReset(txtUserName.getText(),
//													new String(txtPassword.getPassword()));
										} else {
											JOptionPane.showConfirmDialog(contentPanel,
													"Incorrect username or password.", "iTransport SMS Client",
													JOptionPane.OK_CANCEL_OPTION, JOptionPane.ERROR_MESSAGE);
										}
									}
								});
					}
				});
				LoginButton.setActionCommand("Login");
				buttonPane.add(LoginButton);
				getRootPane().setDefaultButton(LoginButton);
			}
		}
	}
}
