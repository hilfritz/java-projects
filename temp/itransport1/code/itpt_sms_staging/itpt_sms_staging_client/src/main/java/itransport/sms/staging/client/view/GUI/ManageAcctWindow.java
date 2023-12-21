package itransport.sms.staging.client.view.GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.AccountController;
import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.model.data.UserProfile;

import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.UIManager;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;

//public class NewUserWindow extends JFrame {
public class ManageAcctWindow implements IShutDownListener {
	private static final Logger logger = LoggerFactory.getLogger(ManageAcctWindow.class);

	private JTabbedPane tabbedPane;
	private JFrame frmAcctManager;
	private NewUserPanel newuserPane; 
	private EditUserPanel edituserPane; 

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManageAcctWindow frame = new ManageAcctWindow();
					frame.frmAcctManager.setVisible(true);
					logger.info("Manage Accounts window launched.");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public JFrame getFrame() {
		return frmAcctManager;
	}

	public void setVisible(boolean status) {
		frmAcctManager.setVisible(true);
	}

	/**
	 * Create the frame.
	 */
	public ManageAcctWindow() {
		ShutDownController.getInstance().registerShutDownListener(this);

		frmAcctManager = new JFrame();
		frmAcctManager.setResizable(false);
		frmAcctManager.setTitle("iTransport SMS Staging Client - Manage User Accounts");
		//frmAcctManager.setIconImage(Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icon.png")));
		frmAcctManager.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frmAcctManager.setBounds(200, 100, 486, 341);
		frmAcctManager.setLocationByPlatform(true);

		JPanel contentPanel = new JPanel();
		contentPanel.setLayout(null);

		tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(10, 5, 460, 297);
		
		newuserPane = new NewUserPanel();
		edituserPane = new EditUserPanel();
		tabbedPane.addTab("Edit/Delete Users", edituserPane );
		tabbedPane.addTab("Create New User", newuserPane);
		
		contentPanel.add(tabbedPane);
		
	    ChangeListener changeListener = new ChangeListener() {
	        public void stateChanged(ChangeEvent changeEvent) {
	          JTabbedPane sourceTabbedPane = (JTabbedPane) changeEvent.getSource();
	          int index = sourceTabbedPane.getSelectedIndex();
	          if(sourceTabbedPane.getTitleAt(index).compareToIgnoreCase("Edit/Delete Users") == 0) {
	        	  edituserPane.listUsers();
	          }
	        }
	      };
	    tabbedPane.addChangeListener(changeListener);

		frmAcctManager.getContentPane().add(contentPanel);

	}

	@Override
	public void shutdown() {
		frmAcctManager.dispose();
	}
}

class NewUserPanel extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1674552171562569113L;
	private JTextField UsernameTxt;
	private JPasswordField PasswordTxt;
	private JPasswordField RePasswordTxt;
	private JTextField IPTxt;
	private JComboBox profileComboBox;
	private String accountErrors;

	public NewUserPanel() {
		final NewUserPanel newuserpanel = this; 

		setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(null);

		UsernameTxt = new JTextField();
		UsernameTxt.setBounds(175, 20, 252, 24);
		add(UsernameTxt);
		UsernameTxt.setColumns(10);

		JLabel lblNewUsername = new JLabel("New Username:");
		lblNewUsername.setBounds(26, 25, 139, 14);
		add(lblNewUsername);

		JButton btnCreateNewAccount = new JButton("Create New Account");

		btnCreateNewAccount.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent arg0) {
				ViewController.getInstance().toggleComponents(newuserpanel, false);
				final String newuser = UsernameTxt.getText();
				String password = String.valueOf(PasswordTxt.getPassword());
				String userIP = IPTxt.getText();
				UserProfile profile = (UserProfile) profileComboBox.getModel().getSelectedItem();
				int profileID = profile.getProfile_ID();

				if (isValidInput()) {

					AccountController.getInstance().createNewAccount(newuser, password, userIP, profileID, new IListener<String>() {
						@Override
						public void update(String username) {
							JOptionPane.showMessageDialog(null,
									"New user account for " + username + " created successfully! ");
							
							UsernameTxt.setText("");
							PasswordTxt.setText("");
							RePasswordTxt.setText("");
							ViewController.getInstance().toggleComponents(newuserpanel, true);
						}
					});

				} else {
					JOptionPane.showMessageDialog(null,
							"There are one or more errors preventing account creation: " + accountErrors);

				}
			}
		});

		btnCreateNewAccount.setBounds(252, 238, 175, 23);
		add(btnCreateNewAccount);

		JTextArea txtrThePassword = new JTextArea();
		txtrThePassword.setWrapStyleWord(true);
		txtrThePassword.setText("*The user will be required to reset this password upon logging in for the first time");
		txtrThePassword.setLineWrap(true);
		txtrThePassword.setForeground(Color.RED);
		txtrThePassword.setFont(new Font("Dialog", Font.PLAIN, 10));
		txtrThePassword.setBackground(Color.WHITE);
		txtrThePassword.setBounds(31, 203, 396, 24);
		add(txtrThePassword);

		JButton btnCancel = new JButton("Clear");

		btnCancel.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseReleased(MouseEvent e) {
				UsernameTxt.setText("");
				PasswordTxt.setText("");
				RePasswordTxt.setText("");
				IPTxt.setText("");
			}
		});

		btnCancel.setBounds(161, 238, 89, 23);
		add(btnCancel);

		PasswordTxt = new JPasswordField();
		PasswordTxt.setColumns(10);
		PasswordTxt.setBounds(175, 57, 252, 24);
		add(PasswordTxt);

		JLabel lblInitialPassword = new JLabel("Password*:");
		lblInitialPassword.setBounds(26, 62, 139, 14);
		add(lblInitialPassword);

		RePasswordTxt = new JPasswordField();
		RePasswordTxt.setColumns(10);
		RePasswordTxt.setBounds(175, 92, 252, 24);
		add(RePasswordTxt);

		JLabel lblRetypeNewPassword = new JLabel("Retype Password:");
		lblRetypeNewPassword.setBounds(26, 97, 139, 14);
		add(lblRetypeNewPassword);
		
		IPTxt = new JTextField();
		IPTxt.setColumns(10);
		IPTxt.setBounds(175, 127, 252, 24);
		add(IPTxt);

		JLabel lblIP = new JLabel("Receiving IP:");
		lblIP.setBounds(26, 127, 139, 14);
		add(lblIP);
		
		profileComboBox = new JComboBox<UserProfile>();
		profileComboBox.setToolTipText("Select new user profile from dropdown menu");
		profileComboBox.setBounds(175, 162, 252, 24);
		add(profileComboBox);
		
		JLabel lblProfile = new JLabel("User Profile:");
		lblProfile.setBounds(26, 162, 139, 14);
		add(lblProfile);
		
		initProfileComboBox();
	}
	
	private void initProfileComboBox() {
		List<UserProfile> userProfiles = AccountController.getInstance().getProfiles();
		
		profileComboBox.setModel(new ProfileComboBoxModel(userProfiles));
		profileComboBox.setRenderer(new ProfileListCellRenderer());
		profileComboBox.setSelectedIndex(0);
	}

	public boolean isValidInput() {
		// TODO Rules for allowed new user passwords
		boolean valid = true;
		accountErrors = "";
		String newline = System.getProperty("line.separator");

		if (UsernameTxt.getText().length() == 0) {
			valid = false;
			accountErrors = accountErrors + newline + ">> Invalid Username.  ";
		}

		if (!Arrays.equals(PasswordTxt.getPassword(), RePasswordTxt.getPassword())) {
			accountErrors = accountErrors + newline + ">> Passwords do not match.  ";
			valid = false;
		}
		if (PasswordTxt.getPassword().length == 0) {
			accountErrors = accountErrors + newline + ">> Invalid Password.  ";
			valid = false;
		}
		return valid;

	}
}

class EditUserPanel extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = -5375856272121245283L;

	private static final Logger logger = LoggerFactory.getLogger(EditUserPanel.class);

	private JTable usersTable;
	private JPanel userDetailPanel;
	private ListSelectionListener userTSelectListener;
	private ItemListener profileCBSelectListener;
	private JLabel lblthisLoginTime;
	private JLabel lblthisRight;

	private JComboBox profileComboBox;
	private JButton btnChangeProfile;
	private JButton btnDeleteUser;

	private User userOnDisplay;
	private JTextField userIPTxt;
	
	private List<UserProfile> usrProfiles = null;
	private int profileID = -1;
	private String userIP = "";

	public EditUserPanel() {

		setBounds(0, 0, 455, 203);

		setLayout(null);

		usersTable = new JTable();
		usersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		usersTable.setTableHeader(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 15, 185, 181);
		add(scrollPane);
		scrollPane.setViewportView(usersTable);

		userDetailPanel = new JPanel();
		userDetailPanel.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		userDetailPanel.setBounds(206, 11, 239, 242);
		add(userDetailPanel);
		userDetailPanel.setLayout(null);

		JLabel lblUserProfile = new JLabel("PROFILE:");
		lblUserProfile.setBounds(25, 24, 63, 14);
		userDetailPanel.add(lblUserProfile);
		
		JLabel lblUserIP = new JLabel("IP:");
		lblUserIP.setBounds(25, 59, 63, 14);
		userDetailPanel.add(lblUserIP);

		JLabel lblLastLogin = new JLabel("LAST LOGIN:");
		lblLastLogin.setBounds(25, 83, 72, 14);
		userDetailPanel.add(lblLastLogin);

		JLabel lbAdminRights = new JLabel("RIGHTS:");
		lbAdminRights.setBounds(25, 107, 81, 14);
		userDetailPanel.add(lbAdminRights);

		profileComboBox = new JComboBox<UserProfile>();
		profileComboBox.setToolTipText("Select new user profile from dropdown menu");
		profileComboBox.setBounds(100, 20, 135, 20);
		userDetailPanel.add(profileComboBox);
		
		userIPTxt = new JTextField();
		userIPTxt.setColumns(10);
		userIPTxt.setBounds(100, 55, 135, 20);
		userDetailPanel.add(userIPTxt);

		lblthisLoginTime = new JLabel(); 
		lblthisLoginTime.setBounds(116, 83, 100, 14);
		userDetailPanel.add(lblthisLoginTime);

		lblthisRight = new JLabel();
		lblthisRight.setBounds(116, 107, 100, 45);
		userDetailPanel.add(lblthisRight);
		lblthisRight.setVerticalAlignment(JLabel.TOP);

		btnChangeProfile = new JButton("Change User Profile");
		btnChangeProfile.setBounds(25, 167, 191, 23);
		userDetailPanel.add(btnChangeProfile);

		btnDeleteUser = new JButton("Delete User Account");
		btnDeleteUser.setBounds(25, 202, 191, 23);
		userDetailPanel.add(btnDeleteUser);

		btnChangeProfile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				handleChangeProfile();
			}

		});

		btnDeleteUser.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				handleDeleteUser();
			}

		});

		userTSelectListener = new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					handleSelectUser();
				}
			}

		};

		profileCBSelectListener = new ItemListener() {
			@Override
			public void itemStateChanged(ItemEvent event) {
				if (event.getStateChange() == ItemEvent.SELECTED) {
					handleSelectProfile();
				}
			}

		};

		listUsers();

	}

	public void listUsers() {
		// Function to refresh or populate User list (1) get all users (2) fill table
		ListSelectionModel selectionModel = usersTable.getSelectionModel();
		selectionModel.removeListSelectionListener(userTSelectListener);
		
		
		AccountController.getInstance().getAllUsers(new IListener<List<User>>() {
			@Override
			public void update(final List<User> updates) {
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						UserTableModel userModel = new UserTableModel(updates);
						usersTable.setModel(userModel);

						ListSelectionModel selectionModel = usersTable.getSelectionModel();
						selectionModel.addListSelectionListener(userTSelectListener);

						DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
						centerRenderer.setHorizontalAlignment(JLabel.CENTER);
						usersTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
						logger.info("User table has been refreshed.");
					}
				});
			}
		});
	}

	private void listProfiles(final int currProfile, final List<UserProfile> profiles) {
		int selectIndex = 0;

		for (int i = 0; i < profiles.size(); i++) {
			if (profiles.get(i).getProfile_ID() == currProfile) {
				selectIndex = i;
			}
		}
		profileComboBox.setModel(new ProfileComboBoxModel(profiles));
		profileComboBox.setRenderer(new ProfileListCellRenderer());
		profileComboBox.setSelectedIndex(selectIndex);
		profileComboBox.addItemListener(profileCBSelectListener);
	}

	private void handleChangeProfile() {	
		UserProfile profile = (UserProfile) profileComboBox.getModel().getSelectedItem();
		int newProfileID = profile.getProfile_ID();
		String newIP = userIPTxt.getText();

		if (newProfileID == profileID && newIP.equals(userIP)) {
			JOptionPane.showMessageDialog(null, "Nothing to update, plese make a change for the user");
		} else {
			AccountController.getInstance().updateProfile(userOnDisplay, newProfileID, newIP, new IListener<User>() {
				@Override
				public void update(final User changedUser) {
					JOptionPane.showMessageDialog(null,
							changedUser.getUser_Name() + "'s account profile has been updated.");
					listUsers();
					displayUserDetails(changedUser);

				}
			});
		}
	}

	private void handleDeleteUser() {
		AccountController.getInstance().deleteUser(userOnDisplay, new IListener<String>() {
			@Override
			public void update(String deletedUsername) {
				JOptionPane.showMessageDialog(null, deletedUsername + "'s account has been deleted.");
				clearUserDetails();
				listUsers();
			}
		});

	}

	private void handleSelectUser() {
		int idx = usersTable.getSelectedRow();
		int idxmodel = usersTable.convertRowIndexToModel(idx);
		UserTableModel userModel = (UserTableModel) usersTable.getModel();

		if (idxmodel != -1) {
			User selectedUser = userModel.getUserAt(idxmodel);
			displayUserDetails(selectedUser);
		}

	}

	private void displayUserDetails(final User user) {
		profileComboBox.removeItemListener(profileCBSelectListener);

		SimpleDateFormat f = new SimpleDateFormat("MMM dd YYYY");
		String logintime = f.format(user.getLast_Login_Time());
		String username = user.getUser_Name();
		userIP = user.getReceiving_IP();
		userIP = userIP == null ? "" : userIP;
		profileID = user.getProfile_ID();
		int selectIndex = 0;
		UserProfile currentProfile;
		
		if (usrProfiles == null) {
			usrProfiles = AccountController.getInstance().getProfiles();
		}
		
		if (usrProfiles != null) {
			for (int i = 0; i < usrProfiles.size(); i++) {
				if (usrProfiles.get(i).getProfile_ID() == profileID) {
					selectIndex = i;
					currentProfile = usrProfiles.get(i);
					
					logger.info("User-" + username + " is a " + currentProfile.getProfile_Name() + " account.");

					String rights = "<html>";
					if (currentProfile.isAdmin_Right()) {
						rights = rights + " ADMIN <br>";
					}
					if (currentProfile.isSMS_Send_Right()) {
						rights = rights + " SEND <br>";
					}
					if (currentProfile.isSMS_Receive_Right()) {
						rights = rights + " RECEIVE <br>";
					}

					lblthisRight.setText(rights);
					lblthisRight.setEnabled(true);
					
					
					profileComboBox.setModel(new ProfileComboBoxModel(usrProfiles));
					profileComboBox.setRenderer(new ProfileListCellRenderer());
					profileComboBox.setSelectedIndex(selectIndex);
					profileComboBox.addItemListener(profileCBSelectListener);
					
					break;
				}
			}
		}	

		userIPTxt.setText(userIP);
		lblthisLoginTime.setText(logintime);
		userDetailPanel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), username,
				TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));

		userOnDisplay = user;

		//listProfiles(profileID, usrProfiles);
		logger.info("User Opened in display");

	}

	private void handleSelectProfile() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				UserProfile profile = (UserProfile) profileComboBox.getModel().getSelectedItem();
				int newProfileID = profile.getProfile_ID();
				logger.info("Profile ID " + newProfileID + " selected.");
				if (newProfileID == userOnDisplay.getProfile_ID()) {
					lblthisRight.setEnabled(true);

				} else {
					lblthisRight.setEnabled(false);
				}
			}
		});
	}

	private void clearUserDetails() {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				lblthisRight.setText("");
				lblthisRight.setEnabled(true);

				lblthisLoginTime.setText("");
				userDetailPanel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "",
						TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));

				userOnDisplay = null;

				profileComboBox.removeAllItems();
				logger.info("User details display cleared.");

			}
		});

	}

	public class UserTableModel extends AbstractTableModel {
		private static final long serialVersionUID = 1L;

		private String[] columnNames = { "USERNAME" };
		private List<User> userData = null;

		public UserTableModel() {
		}

		public UserTableModel(List<User> userData) {
			this.userData = new ArrayList<User>(userData);
		}

		public String getColumnName(int col) {

			return columnNames[col];
		}

		@Override
		public int getColumnCount() {
			return columnNames.length;
		}

		@Override
		public int getRowCount() {
			int result = 0;
			if (userData != null) {
				result = userData.size();
			}
			return result;
		}

		@Override
		public Object getValueAt(int row, int col) {
			Object value = "??";
			User u = userData.get(row);

			switch (col) {
			case 0:
				value = u.getUser_Name();
				break;
			case 1:
				value = u.getProfile_ID();
				break;
			case 2:
				value = u.getLast_Login_Time();
				break;
			}

			return value;
		}

		public User getUserAt(int idxmodel) {
			User u = userData.get(idxmodel);
			return u;
		}
	}

}

class ProfileComboBoxModel extends DefaultComboBoxModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 3417222662881492240L;

	public ProfileComboBoxModel() {
		super();
	}

	public ProfileComboBoxModel(final List<UserProfile> items) {
		super();
		int i, c;
		for (i = 0, c = items.size(); i < c; i++) {
			addElement(items.get(i));

		}
	}
}

class ProfileListCellRenderer extends DefaultListCellRenderer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 959395141102571876L;

	public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
			boolean cellHasFocus) {

		if (value instanceof UserProfile) {
			value = ((UserProfile) value).getProfile_Name();
		}

		return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

	}

}
