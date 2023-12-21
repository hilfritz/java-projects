package itransport.sms.staging.client.view.GUI;

import itransport.sms.staging.client.controller.AccountController;
import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.controller.SMSController;
import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.model.SMSContent;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.view.IListener;
import itransport.sms.staging.common.model.constant.RequestResult;
import itransport.sms.staging.common.model.data.User;
import itransport.sms.staging.common.model.data.UserProfile;
import itransport.sms.staging.common.model.response.GeneralResponse;
import itransport.sms.staging.common.model.response.auth.LoginResponse;

import java.awt.EventQueue;
import java.util.*;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JMenu;
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;
import java.awt.Font;

import javax.swing.ScrollPaneConstants;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.UIManager;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import java.awt.Color;

import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;

public class InboxWindow implements IShutDownListener {
	private static final Logger logger = LoggerFactory.getLogger(InboxWindow.class);

	private static User currentUser;
	private JFrame frmSmsConsole;
	private JTextPane SMSViewerArea;
	private static JTable InboxSMSTable;
	private JMenuBar InboxMenuBar;
	private JMenu mnViewMenu;
	private JMenuItem mntmReceivedSms;
	private JMenuItem mntmSentSms;
	private JMenuItem mntmAllSms;
	private JMenuItem mntmUnreadSms;
	private JPanel SMSViewerPanel;
	private JMenu mnSendMenu;
	private JMenuItem mntmReply;
	private JMenuItem mntmNewSms;
	private JMenu mnUserMenu;
	private JMenuItem mntmManageAccounts;
	private JMenuItem mntmChangePassword;
	private JMenuItem mntmEditConfig;
	private JScrollPane inboxScrollPane;
	private JScrollPane SMSViewerScrollPane;
	private JLabel inboxSummaryLabel;

	private ListSelectionListener tableSelectListener;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		logger.info("Started =========== <InboxWindow> =============");

		EventQueue.invokeLater(new Runnable() {

			public void run() {
				try {
					currentUser = new User();
					InboxWindow window = new InboxWindow(currentUser);
					window.frmSmsConsole.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void setVisible(boolean status) {
		frmSmsConsole.setVisible(true);
	}

	/**
	 * Create the application.
	 */
	
	public InboxWindow(User currentuser) {
		ShutDownController.getInstance().registerShutDownListener(this);
		initialize(currentuser);
	}

	/**
	 * Initialize the contents of the frame.
	 */

	private void initialize(final User currentuser) {
		
		
		
		frmSmsConsole = new JFrame();
		//frmSmsConsole.setIconImage(Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icon.png")));

		frmSmsConsole.setResizable(false);
		frmSmsConsole.setBounds(100, 100, 550, 374);
		frmSmsConsole.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frmSmsConsole.getContentPane().setLayout(null);
		frmSmsConsole.setTitle("iTransport SMS Inbox - " + currentuser.getUser_Name());

		inboxScrollPane = new JScrollPane();
		inboxScrollPane.setBounds(10, 55, 524, 116);
		frmSmsConsole.getContentPane().add(inboxScrollPane);

		InboxSMSTable = new JTable(new InboxTableModel());
		InboxSMSTable.setFillsViewportHeight(true);
		InboxSMSTable.setBorder(UIManager.getBorder("EditorPane.border"));
		InboxSMSTable.setFont(new Font("Tahoma", Font.PLAIN, 11));
		InboxSMSTable.setDefaultRenderer(Date.class, new InboxCellRenderer());
		InboxSMSTable.setDefaultRenderer(String.class, new InboxCellRenderer());

		InboxSMSTable.setTableHeader(null); // remove headers

		inboxScrollPane.setViewportView(InboxSMSTable);

		InboxMenuBar = new JMenuBar();
		InboxMenuBar.setBounds(0, 0, 639, 23);
		frmSmsConsole.getContentPane().add(InboxMenuBar);

		mnViewMenu = new JMenu("View");
		InboxMenuBar.add(mnViewMenu);

		mntmUnreadSms = new JMenuItem("Unread SMS");
		mnViewMenu.add(mntmUnreadSms);

		mntmReceivedSms = new JMenuItem("Received SMS");
		mnViewMenu.add(mntmReceivedSms);

		mntmSentSms = new JMenuItem("Sent SMS");
		mnViewMenu.add(mntmSentSms);

		mntmAllSms = new JMenuItem("All SMS");
		mnViewMenu.add(mntmAllSms);

		mnSendMenu = new JMenu("Send");
		InboxMenuBar.add(mnSendMenu);

		mntmReply = new JMenuItem("Reply");
		mntmReply.setEnabled(false);

		mnSendMenu.add(mntmReply);

		mntmNewSms = new JMenuItem("New SMS");
		mnSendMenu.add(mntmNewSms);

		mnUserMenu = new JMenu("User");
		InboxMenuBar.add(mnUserMenu);

		mntmChangePassword = new JMenuItem("Change Password");
		mnUserMenu.add(mntmChangePassword);
		
		mntmEditConfig = new JMenuItem("View/Edit Configuration");
		mnUserMenu.add(mntmEditConfig);


		mntmManageAccounts = new JMenuItem("Manage Accounts");
		mnUserMenu.add(mntmManageAccounts);
		// Check whether account is admin
		AccountController.getInstance().lookupProfID(currentuser.getProfile_ID(), new IListener<UserProfile>(){
			@Override
			public void update(UserProfile updates) {
				if (updates.isAdmin_Right()) {
					EventQueue.invokeLater(new Runnable() {
						public void run() {
					mntmManageAccounts.setEnabled(true);
					logger.info("User is admin account. Manage Accounts menu item enabled.");
						}
						});
				}
				else {
					mntmManageAccounts.setEnabled(false);
				}
					
			}
		});


		SMSViewerPanel = new JPanel();
		SMSViewerPanel.setBounds(10, 182, 524, 137);
		frmSmsConsole.getContentPane().add(SMSViewerPanel);
		SMSViewerPanel.setLayout(null);

		SMSViewerScrollPane = new JScrollPane();
		SMSViewerScrollPane.setBounds(10, 20, 504, 106);
		SMSViewerScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		SMSViewerPanel.add(SMSViewerScrollPane);

		SMSViewerArea = new JTextPane();
		SMSViewerArea.setEditable(false);
		SMSViewerArea.setContentType("text/html");
		SMSViewerArea.setBackground(UIManager.getColor("Button.background"));
		
		SMSViewerPanel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "", TitledBorder.LEADING,
				TitledBorder.TOP, null, new Color(0, 0, 0)));
		SMSViewerArea.setFont(new Font("Tahoma", Font.PLAIN, 13));
		SMSViewerScrollPane.setViewportView(SMSViewerArea);

		inboxSummaryLabel = new JLabel("");
		inboxSummaryLabel.setBounds(10, 25, 524, 23);
		frmSmsConsole.getContentPane().add(inboxSummaryLabel);

		// View Menu Button Events
		mntmUnreadSms.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				handleViewMenuClick(e, "UNREAD");
			}
		});

		mntmReceivedSms.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				handleViewMenuClick(e, "RECEIVED");
			}
		});

		mntmSentSms.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				handleViewMenuClick(e, "SENT");
			}
		});

		mntmAllSms.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				handleViewMenuClick(e, "ALL");
			}
		});

		// Send Menu Button Events
		mntmReply.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int idx = InboxSMSTable.getSelectedRow();
				int idxmodel = InboxSMSTable.convertRowIndexToModel(idx);
				InboxTableModel inboxModel = (InboxTableModel) InboxSMSTable.getModel();

				if (idxmodel != -1) {
					SMSContent selectedSMS = inboxModel.getSMSat(idxmodel);
					if (!selectedSMS.getMessageType().equals("SENT")) {
						ViewController.getInstance().showSendSMSWindow(currentuser.getUser_Name(), selectedSMS.getSenderNumber());

					}

				} 

			}
		});

		mntmNewSms.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent arg0) {
				// open Send dialog
				ViewController.getInstance().showSendSMSWindow(currentuser.getUser_Name(), "");

			}
		});
		
		
		mntmChangePassword.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {

				try {
					ViewController.getInstance().popPasswordReset(currentuser.getUser_Name(), 
							ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD), false, 
							new IListener() {
								@Override
								public void update(Object updates) {
									relogin();
								}
							});
				} catch (Exception err) {
					logger.error("PasswordResetWindow failed to open. ", err);
				}

			}
		});
		
		mntmEditConfig.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {

				try {
					ViewController.getInstance().showConfigViewer();
				} catch (Exception err) {
					logger.error("ConfigWindow failed to open. ", err);
				}

			}
		});

		mntmManageAccounts.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					ViewController.getInstance().showManageAcctWindow();
				} catch (Exception err) {
					logger.error("NewAccount Window failed to open. ", err);
				}
			}
		});

		// Opening SMS from the table
		InboxSMSTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		tableSelectListener = new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					handleSelectSMS();
				} 
			}
		};

		frmSmsConsole.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				handleClosing();
			}
		});

		populateInbox();

	}
	
	private void relogin() {
		ViewController.getInstance().toggleComponents(frmSmsConsole,false);
		ConfigurationController.getInstance();
		if (ConfigurationController.getInstance().isAuthConfigExist()) {
			final String userName = ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_USER_NAME);
			String password = ConfigurationController.getInstance().getProperties(Constant.CONST_KEY_ACCOUNT_PASSWORD);
			
			AccountController.getInstance().login(userName, password, new IListener() {
				@Override
				public void update(Object updates) {
					LoginResponse response = (LoginResponse) updates;
					if (RequestResult.SUCCESS.toString().equals(response.getStatus())) {
						logger.info("Re Login Successful.");
						// Check whether account is admin
						AccountController.getInstance().lookupUsername(userName, new IListener<User>() {
							@Override
							public void update(User updates) {
								AccountController.getInstance().lookupProfID(updates.getProfile_ID(),
										new IListener<UserProfile>() {
											@Override
											public void update(UserProfile updates) {
												if (updates.isAdmin_Right()) {
													EventQueue.invokeLater(new Runnable() {
														public void run() {
															mntmManageAccounts.setEnabled(true);
															logger.info(
																	"User is admin account. Manage Accounts menu item enabled.");
														}
													});
												}
												else {
													mntmManageAccounts.setEnabled(false);
												}
											}
										});
							}
						});
						
						ViewController.getInstance().toggleComponents(frmSmsConsole, true);
						populateInbox();

					} else {
						logger.info("Login Failed. Shutdown application..  ");
						JOptionPane.showMessageDialog(null,
								"iTransport SMS Staging application is no longer logged in. Please restart the application. ");
						ShutDownController.getInstance().shutdown();
					}
				}
			});
			
		} else {
			logger.info("iTransport SMS Client Authentication Details is NOT detected.");
			logger.info("Login Failed. Shutdown application..  ");
			JOptionPane.showMessageDialog(null, "iTransport SMS Staging application is no longer logged in. Please restart the application. ");
			ShutDownController.getInstance().shutdown();
		}
		
	}

	private void handleClosing() {
		int dialogButton = JOptionPane.YES_NO_OPTION;
		String msg = "Closing the console will shut down this session of the iTransport SMS Staging Application, including any unsent messages. Are you sure?";
		int dialogResult = JOptionPane.showConfirmDialog(null, msg, "Yes", dialogButton);
		int answer = dialogResult;

		switch (answer) {
		case JOptionPane.YES_OPTION:
			ShutDownController.getInstance().shutdown();
			break;
		case JOptionPane.NO_OPTION:
			break;
		}
	}

	private void handleViewMenuClick(MouseEvent e, final String filterType) {

		SMSController.getInstance().getAllSMS(new IListener<List<SMSContent>>() {
			@Override
			public void update(final List<SMSContent> updates) {
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						ListSelectionModel selectionModel = InboxSMSTable.getSelectionModel();
						selectionModel.removeListSelectionListener(tableSelectListener);
						InboxSMSTable.clearSelection();

						InboxTableModel inboxModel = new InboxTableModel(updates);
						InboxSMSTable.setModel(inboxModel);
						filterInbox(filterType);
						if (inboxModel.getRowCount() > 0) {
							InboxSMSTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
							clearSMSdisplay();

							selectionModel.addListSelectionListener(tableSelectListener);
						}

						logger.info("handleViewMenuClick: Inbox filtered to " + filterType + " list.");
						notifyUnreadCt();
					}
				});
			}
		});

	}

	private void handleSelectSMS() {
		// Send message to SMSViewerArea.
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				int idx = InboxSMSTable.getSelectedRow();
				int idxmodel = 0;
				if (idx != -1) {
					idxmodel = InboxSMSTable.convertRowIndexToModel(idx);
				}
				else {
					idxmodel = -1;
				}
				
				InboxTableModel inboxModel = (InboxTableModel) InboxSMSTable.getModel();

				if (idxmodel != -1 && idxmodel < inboxModel.getRowCount()) {
					SMSContent selectedSMS = inboxModel.getSMSat(idxmodel);
					SMSController.getInstance().openSMS(selectedSMS, new IListener<SMSContent>() {
						@Override
						public void update(final SMSContent openedSMS) {
							displaySMS(openedSMS);
						}
					});

					if (selectedSMS.getMessageType() == "UNREAD") {
						((InboxTableModel) InboxSMSTable.getModel()).setValueAt("READ", idxmodel, 3);
						notifyUnreadCt();
					}
				}
				else {
					clearSMSdisplay();
				}

			}
		});

	}

	public class InboxTableModel extends AbstractTableModel {

		private static final long serialVersionUID = 1L;

		private String[] columnNames = { "number", "date", "message" };

		private List<SMSContent> smsData = null;

		public InboxTableModel() {
		}

		public InboxTableModel(List<SMSContent> smsData) {
			this.smsData = new ArrayList<SMSContent>(smsData);
		}

		public int getColumnCount() {
			return columnNames.length;
		}

		@Override
		public int getRowCount() {
			int result = 0;

			if (smsData != null) {
				result = smsData.size();
			}

			return result;
		}

		public String getColumnName(int col) {
			String[] allColNames = { "number", "date", "message", "type" };
			return allColNames[col];
		}

		@Override
		public Object getValueAt(int row, int col) {
			Object value = "??";
			SMSContent sms = smsData.get(row);
			String msgType = sms.getMessageType();
			switch (col) {
			case 0:
				if (msgType.equals("SENT"))
					value = "To " + sms.getReceiverNumber();
				else
					value = "From " + sms.getSenderNumber();
				break;
			case 1:
				value = sms.getReceiveDate();
				break;
			case 2:
				value = sms.getMessageText();
				break;
			case 3:
				value = sms.getMessageType();
				break;
			}

			return value;
		}

		public SMSContent getSMSat(int row) {
			SMSContent thisSms = smsData.get(row);
			return thisSms;
		}

		public void setValueAt(String value, int row, int col) {
			logger.info("Setting  " + getColumnName(col) + " to " + value);

			SMSContent sms = smsData.get(row);
			switch (col) {
			case 0:
				if (sms.getMessageType().equals("SENT"))
					sms.setReceiverNumber(value);
				else
					sms.setSenderNumber(value);
				break;
			case 1:
				sms.setReceiveDate(value);
				break;
			case 2:
				sms.setMessageText(value);
				break;
			case 3:
				sms.setMessageType(value);
				break;
			}

			fireTableRowsUpdated(row, row);
		}

		public void addSMS(SMSContent newSMS) {
			smsData.add(newSMS);
			fireTableDataChanged();
		}

		@Override
		public Class<?> getColumnClass(int columnIndex) {
			return (getValueAt(0, columnIndex).getClass());
		}

		@Override
		public boolean isCellEditable(int rowIndex, int columnIndex) {
			return false;
		}
	}

	class InboxCellRenderer extends DefaultTableCellRenderer {

		private static final long serialVersionUID = -813404053416118681L;

		public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
				int row, int column) {

			SimpleDateFormat f = new SimpleDateFormat("hh:mm a EEE dd/MM/YYYY");
			if (value instanceof Date) {
				value = f.format(value);
			}

			Component superRenderer = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row,
					column);
			int modelRow = table.convertRowIndexToModel(row);
			String messageType = ((InboxTableModel) table.getModel()).getValueAt(modelRow, 3).toString();

			switch (messageType) {
			case "SENT":
				superRenderer.setFont(superRenderer.getFont().deriveFont(Font.ITALIC));
				break;
			case "UNREAD":
				superRenderer.setFont(superRenderer.getFont().deriveFont(Font.BOLD));
				break;
			}

			return superRenderer;

		}
	}

	private void populateInbox() {
		// Populate Inbox (1) get all SMS (2) filter to received SMS
		// (3) count unread messages

 		SMSController.getInstance().getAllSMS(new IListener<List<SMSContent>>() {
			@Override
			public void update(final List<SMSContent> updates) {
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						InboxTableModel inboxModel = new InboxTableModel(updates);
						InboxSMSTable.setModel(inboxModel);
						filterInbox("RECEIVED");
						notifyUnreadCt();

						InboxSMSTable.getColumnModel().getColumn(0).setPreferredWidth(10);
						InboxSMSTable.getColumnModel().getColumn(1).setPreferredWidth(60);
						InboxSMSTable.getColumnModel().getColumn(2).setPreferredWidth(100);

						logger.info("Inbox initialized with messages loaded.");
						ListSelectionModel selectionModel = InboxSMSTable.getSelectionModel();
						selectionModel.addListSelectionListener(tableSelectListener);
					}});
			}
		});
	}

	public void filterInbox(final String filterStr) {

		RowFilter<InboxTableModel, Integer> filter = new RowFilter<InboxTableModel, Integer>() {
			@Override
			public boolean include(Entry<? extends InboxTableModel, ? extends Integer> entry) {
				SMSContent sms = entry.getModel().getSMSat(entry.getIdentifier());
				boolean include = true;
				switch (filterStr) {
				case "RECEIVED":
					include = (sms.getMessageType() == "UNREAD" || sms.getMessageType() == "READ");
					break;
				case "UNREAD":
					include = (sms.getMessageType() == "UNREAD");
					break;
				case "SENT":
					include = (sms.getMessageType() == "SENT");
					break;
				case "ALL":
					include = true;
					break;
				}
				return include;
			}
		};

		InboxTableModel inboxModel = (InboxTableModel) InboxSMSTable.getModel();

		TableRowSorter<InboxTableModel> sorter = new TableRowSorter<InboxTableModel>(inboxModel);
		sorter.toggleSortOrder(1); // sort by date
		sorter.setRowFilter(filter);

		InboxSMSTable.setRowSorter(sorter);
	}

	private void displaySMS(final SMSContent SMS) {
		// TODO change status of sms to read to SMScontroller
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				String message;
				SimpleDateFormat f = new SimpleDateFormat("hh:mm a EEE dd/MM/YYYY");
				String timestamp = f.format(SMS.getReceiveDate());
				String msg = SMS.getMessageText();
				String msgType = SMS.getMessageType();
				String numberInfo = "";
				String smsBorderTitle = "";
				
				switch (msgType) {
				case "SENT":
					numberInfo = "To: " + SMS.getReceiverNumber();
					smsBorderTitle = "Sent at " + timestamp;
					mntmReply.setEnabled(false);
					break;
				case "READ":
				case "UNREAD":
					numberInfo = "From: " + SMS.getSenderNumber();
					smsBorderTitle = "Received at " + timestamp;
					mntmReply.setEnabled(true);
					break;
				}
				message = "<p style=\"font-family:Tahoma\">" + numberInfo + "<br><br>" + msg;

				SMSViewerArea.setText(message);
				SMSViewerArea.setCaretPosition(0);
				SMSViewerPanel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), smsBorderTitle,
						TitledBorder.LEADING, TitledBorder.TOP, null, new Color(0, 0, 0)));

				logger.info("SMS Opened in display");
				
			}
		});
		
	}

	private void clearSMSdisplay() {
		mntmReply.setEnabled(false);
		SMSViewerArea.setText("");
		SMSViewerPanel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "", TitledBorder.LEADING,
				TitledBorder.TOP, null, new Color(0, 0, 0)));
		logger.info("SMS display cleared");
	}

	private void notifyUnreadCt() {
		// calculate unread messages
		EventQueue.invokeLater(new Runnable() {

			public void run() {
				try {
					int unreadCt = 0;
					InboxTableModel currModel = (InboxTableModel) InboxSMSTable.getModel();

					for (int row = 0; row < currModel.getRowCount(); row++) {
						if (currModel.getSMSat(row).getMessageType().equals("UNREAD")) {
							unreadCt = unreadCt + 1;
						}
					}
					
					inboxSummaryLabel.setText(unreadCt + " unread messages.");
					logger.info("Unread messages count updated: " + unreadCt + " / " + currModel.getRowCount());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

	}

	@Override
	public void shutdown() {
		frmSmsConsole.dispose();
	}
}
