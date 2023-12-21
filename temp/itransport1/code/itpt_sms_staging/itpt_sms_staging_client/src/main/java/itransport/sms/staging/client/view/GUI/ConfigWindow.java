package itransport.sms.staging.client.view.GUI;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JPanel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.ConfigurationController;
import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.model.ConfigKVP;
import itransport.sms.staging.client.view.IListener;

import javax.swing.ListSelectionModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JDialog;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.AbstractTableModel;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import javax.swing.JTextPane;

public class ConfigWindow implements IShutDownListener {
	private static final Logger logger = LoggerFactory.getLogger(ConfigWindow.class);

	private JFrame frmConfigViewer;
	
	private JTable configTable;
	private ListSelectionListener tableSelectListener;
	private JTextPane txtPaneDesc;
	private JButton btnEditProp;

	private JScrollPane scrollPaneDisplay;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ConfigWindow frame = new ConfigWindow();
					frame.frmConfigViewer.setVisible(true);
					logger.info("Config window launched.");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public JFrame getFrame() {
		return frmConfigViewer;
	}

	public void setVisibility(boolean status) {
		frmConfigViewer.setVisible(true);
	}

	/**
	 * Create the frame.
	 */
	public ConfigWindow() {
		ShutDownController.getInstance().registerShutDownListener(this);

		frmConfigViewer = new JFrame();
		frmConfigViewer.setResizable(false);
		frmConfigViewer.setTitle("iTransport SMS Staging Client - View/Edit Configuration Properties");
		//frmConfigViewer.setIconImage(Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icon.png")));
		frmConfigViewer.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frmConfigViewer.setBounds(200, 100, 486, 318);
		frmConfigViewer.setLocationByPlatform(true);

		JPanel configPanel = new JPanel();

		frmConfigViewer.getContentPane().add(configPanel);
		
		configPanel.setBounds(0, 0, 455, 203);
		configPanel.setLayout(null);

		configTable = new JTable();
		configTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		configTable.setAutoCreateRowSorter(true);
		
		tableSelectListener = new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					handleSelectProperty();
				}
			}
		};
		

		JScrollPane scrollPaneTable = new JScrollPane();
		scrollPaneTable.setBounds(10, 11, 460, 146);
		configPanel.add(scrollPaneTable);
		scrollPaneTable.setViewportView(configTable);
		
		scrollPaneDisplay = new JScrollPane();
		scrollPaneDisplay.setBounds(10, 169, 460, 89);
		configPanel.add(scrollPaneDisplay);
		
		txtPaneDesc = new JTextPane();
		txtPaneDesc.setContentType("text/html");
		txtPaneDesc.putClientProperty(JTextPane.HONOR_DISPLAY_PROPERTIES, true);
		scrollPaneDisplay.setViewportView(txtPaneDesc);
		
		btnEditProp = new JButton("Edit Selected Property");
		btnEditProp.setBounds(10, 256, 459, 23);
		btnEditProp.setEnabled(false);
		configPanel.add(btnEditProp);
		btnEditProp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				logger.info("Edit this property!");
				handleEditProperty();
			}
		});


		listProperties();

	}
	
	public void listProperties() {
		// Function to refresh or populate User list (1) get all users (2) fill table
		ListSelectionModel selectionModel = configTable.getSelectionModel();
		selectionModel.removeListSelectionListener(tableSelectListener);
		
		
		ConfigurationController.getInstance().getConfigData(new IListener<List<ConfigKVP>>() {
			@Override
			public void update(final List<ConfigKVP> updates) {
				EventQueue.invokeLater(new Runnable() {
					public void run() {
						ConfigTableModel userModel = new ConfigTableModel(updates);
						configTable.setModel(userModel);

						ListSelectionModel selectionModel = configTable.getSelectionModel();
						selectionModel.addListSelectionListener(tableSelectListener);
						logger.info("User table has been refreshed.");
					}
				});
			}
		});
	}

	private void displayPropertyDetails(final ConfigKVP KVP) {

		String Key = KVP.getKey();
		String Value = KVP.getValue();
		String Description =  KVP.getDescription();
		boolean isReadOnly = KVP.isReadOnly();
		
		String displaytext = "<html><body style='width: 335px'><h3>" + Key.toUpperCase();
		
		if (isReadOnly) {
			btnEditProp.setEnabled(false);
			displaytext = displaytext + " (Read-only)</h3>" + Description;
		}
		else {
			btnEditProp.setEnabled(true);
			displaytext = displaytext + "</h3>" + Description;
		}
		
		txtPaneDesc.setText(displaytext);
		txtPaneDesc.setCaretPosition(0);
		logger.info("Config Property Opened in display");

	}

	private void handleSelectProperty() {
		int idx = configTable.getSelectedRow();
		int idxmodel = configTable.convertRowIndexToModel(idx);
		ConfigTableModel configModel = (ConfigTableModel) configTable.getModel();

		if (idxmodel != -1) {
			ConfigKVP selectedProperty = configModel.getPairAt(idxmodel);
			displayPropertyDetails(selectedProperty);
		}

	}

	private void handleEditProperty() {
		ViewController.getInstance().toggleComponents(frmConfigViewer,false); 
		new Thread() {
			@Override
			public void run() {
				int idx = configTable.getSelectedRow();
				int idxmodel = configTable.convertRowIndexToModel(idx);
				ConfigTableModel configModel = (ConfigTableModel) configTable.getModel();

				if (idxmodel != -1) {
					final ConfigKVP selectedProperty = configModel.getPairAt(idxmodel);
					String key = selectedProperty.getKey();
					String value = selectedProperty.getValue();
					String type = selectedProperty.getType();
					String group = selectedProperty.getGroup();

					EventQueue.invokeLater(new Runnable() {
						public void run() {
							new ChangePropDialog(frmConfigViewer, selectedProperty).setVisible(true);
						}
					});
				} 
			}

		}.start();
		
	}

	public class ConfigTableModel extends AbstractTableModel {
		private static final long serialVersionUID = 1L;

		private String[] columnNames = { "GROUP", "KEY" , "VALUE", "TYPE", ""};
		private List<ConfigKVP> configData = null;

		public ConfigTableModel() {
		}

		public ConfigTableModel(List<ConfigKVP> configData) {
			this.configData = new ArrayList<ConfigKVP>(configData);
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
			if (configData != null) {
				result = configData.size();
			}
			return result;
		}

		@Override
		public Object getValueAt(int row, int col) {
			Object value = "??";
			ConfigKVP u = configData.get(row);

			switch (col) {
			case 0:
				value = u.getGroup();
				break;
			case 1:
				value = u.getKey();
				break;
			case 2:
				value = u.getValue();
				break;
			case 3:
				value = u.getType();
				break;
			case 4:
				if (u.isReadOnly())
					value = "READ-ONLY";
				else
					value = "";
				break;
			case 5:
				value = u.getDescription();
				break;
			}

			return value;
		}

		public ConfigKVP getPairAt(int idxmodel) {
			ConfigKVP u = configData.get(idxmodel);
			return u;
		}
	}

	@Override
	public void shutdown() {
		frmConfigViewer.dispose();
	}
}


class ChangePropDialog extends JDialog
 {
	private static final Logger logger = LoggerFactory.getLogger(ChangePropDialog.class);
	
	private String inputErrors;
	private IListener listener;

	private JTextField keyField;
	private JTextField valueField;
	private JTextField typeField;
	private JTextField groupField;
	private JButton btnUpdate;
	
	public ChangePropDialog(final JFrame configViewer, ConfigKVP KVP) {

		super(configViewer, true);
		
		setTitle("iTransport SMS Staging Client - Change Configuration Property");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(0, 0, 368, 225);
		
		setLocationRelativeTo(configViewer);
		
		String key = KVP.getKey();
		String value = KVP.getValue();
		String type = KVP.getType();
		String group = KVP.getGroup();


		JPanel inputPanel = new JPanel();
		
		inputPanel = new JPanel();
		inputPanel.setBounds(0, 0, 368, 185);
		inputPanel.setLayout(null);

		JLabel lblKey = new JLabel("Key:");
		lblKey.setHorizontalAlignment(SwingConstants.RIGHT);
		lblKey.setBounds(10, 27, 64, 16);
		inputPanel.add(lblKey);
		
		keyField = new JTextField();
		keyField.setBounds(84, 22, 252, 24);
		inputPanel.add(keyField);
		keyField.setColumns(10);
		keyField.setText(key);
		
		JLabel lblValue = new JLabel("Value:");
		lblValue.setHorizontalAlignment(SwingConstants.RIGHT);
		lblValue.setBounds(10, 57, 64, 16);
		inputPanel.add(lblValue);
		
		valueField = new JTextField();
		valueField.setBounds(84, 52, 252, 26);
		inputPanel.add(valueField);
		valueField.setText(value);
		
		JLabel lblType = new JLabel("Type:");
		lblType.setHorizontalAlignment(SwingConstants.RIGHT);
		lblType.setBounds(10, 89, 64, 16);
		inputPanel.add(lblType);

		typeField = new JTextField();
		typeField.setBounds(84, 84, 252, 26);
		inputPanel.add(typeField);
		typeField.setText(type);
		
		JLabel lblGroup = new JLabel("Group:");
		lblGroup.setHorizontalAlignment(SwingConstants.RIGHT);
		lblGroup.setBounds(10, 120, 64, 16);
		inputPanel.add(lblGroup);

		groupField = new JTextField();
		groupField.setBounds(84, 116, 252, 26);
		inputPanel.add(groupField);
		groupField.setText(group);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.setBounds(115, 151, 80, 23);
		inputPanel.add(btnCancel);

		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearEditPanel();
				ViewController.getInstance().toggleComponents(configViewer,true); 
				setVisible(false);
			}
			});
		
		
		btnUpdate = new JButton("Update Property");
		btnUpdate.setBounds(205, 151, 130, 23);
		btnUpdate.setEnabled(false);
		inputPanel.add(btnUpdate);
		

		//Only enable update button if textfields have changes
		DocumentListener NewTextDocumentListener = new DocumentListener() {
		    private JTextField textField;

		    @Override
		    public void insertUpdate(DocumentEvent e) {
		    	btnUpdate.setEnabled(true);
		    }
		    @Override
		    public void removeUpdate(DocumentEvent e) {
		    	btnUpdate.setEnabled(true);
		    }
		    @Override
		    public void changedUpdate(DocumentEvent e) {
		    	btnUpdate.setEnabled(true);
		    }
		};
		
		keyField.getDocument().addDocumentListener(NewTextDocumentListener);
		valueField.getDocument().addDocumentListener(NewTextDocumentListener);
		typeField.getDocument().addDocumentListener(NewTextDocumentListener);
		typeField.getDocument().addDocumentListener(NewTextDocumentListener);
		
		
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConfigKVP updatedProp = new ConfigKVP();
				updatedProp.setKey(keyField.getText());
				updatedProp.setValue(valueField.getText());
				updatedProp.setType(typeField.getText());
				updatedProp.setGroup(groupField.getText());
				
				if (isValidInput()) {
					logger.info("Update Property Input valid.");
					ConfigurationController.getInstance().updateProperty(updatedProp, new IListener() {

						@Override
						public void update(Object updates) {
							//IF response is successfull
							/*			GeneralResponse response = (GeneralResponse) updates;
							//logger.info(response.toString());

							if (RequestResult.SUCCESS.toString().equals(response.getResult())) {
								JOptionPane.showMessageDialog(null, "Property updated successfully! ");
								listener.update(response);
								frmResetPW.dispose();
							} else {
								JOptionPane.showMessageDialog(null, "Unable to update configuration property. ");
								throw new Exception("Update configuration property not successful. " + response.getRemark());
							}*/
							if (true) {
								JOptionPane.showMessageDialog(null, "Property updated successfully! ");
								ViewController.getInstance().toggleComponents(configViewer,true); 
								setVisible(false);
							}
							else {
								JOptionPane.showMessageDialog(null, "Unable to update property. ");
							}

						}
						
						});

				} else {
					
					JOptionPane.showMessageDialog(null,
							"There are one or more errors preventing this property from updating: " + inputErrors);
				}

			}
		});
		

		setContentPane(inputPanel);
		
			

	}
	

	
	public boolean isValidInput() {
		//TODO determine what are valid inputs for config changes.
		String userName = keyField.getText();
		String newline = System.getProperty("line.separator");
		inputErrors = newline + ">> You're wrong!";
		
		boolean valid = true;
		return valid;
	}

	
	public void clearEditPanel() {
		 keyField.setText("");
		 valueField.setText("");
		 typeField.setText("");
		 groupField.setText("");
	}
	
}

