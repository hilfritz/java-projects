package itransport.sms.staging.client.view.GUI;

import java.awt.Container;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import javax.swing.JTextField;

import itransport.sms.staging.client.controller.SMSController;
import itransport.sms.staging.client.controller.ShutDownController;
import itransport.sms.staging.client.controller.ViewController;
import itransport.sms.staging.client.controller.listener.IShutDownListener;
import itransport.sms.staging.client.model.SMSContent;
import itransport.sms.staging.client.util.Constant;
import itransport.sms.staging.client.view.IListener;

import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.Label;
import java.awt.Toolkit;

import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;

public class NewSMSWindow implements IShutDownListener{
	private static final Logger logger = LoggerFactory.getLogger(InboxWindow.class);

	private JFrame frmNewSms;
	private JTextField PhoneNumberField;
	private JTextArea MessageArea;
	private JButton btnSend;
	private String smsErrors;
	private String newline;
	private String initialNum;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					NewSMSWindow window = new NewSMSWindow("","");
					window.frmNewSms.setVisible(true);
					logger.info("New SMS Window launched.");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	public void setVisible(boolean status) {
		frmNewSms.setVisible(true);
	}

	public JFrame getFrame() {
		return frmNewSms;
	}
	/**
	 * Create the application.
	 */
	public NewSMSWindow(String username, String phoneNumber) {
		ShutDownController.getInstance().registerShutDownListener(this);
		initialize(username, phoneNumber);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize(final String username, String phoneNumber) {
		frmNewSms = new JFrame();
		frmNewSms.setResizable(false);
		frmNewSms.setTitle("iTransport SMS - New SMS - " + username);
		//frmNewSms.setIconImage(Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icon.png")));
		frmNewSms.setBounds(150, 100, 450, 250);		
		//frmNewSms.setLocationByPlatform(true);

		frmNewSms.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frmNewSms.getContentPane().setLayout(null);
		
		PhoneNumberField = new JTextField();
		PhoneNumberField.setBounds(80, 21, 329, 20);
		frmNewSms.getContentPane().add(PhoneNumberField);
		PhoneNumberField.setColumns(10);
		PhoneNumberField.setText(phoneNumber);
		initialNum = phoneNumber;
		
		JPanel panel = new JPanel();
		panel.setBounds(80, 52, 329, 122);
		frmNewSms.getContentPane().add(panel);
		panel.setLayout(null);
		
		scrollPane = new JScrollPane();
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setBounds(0, 0, 329, 122);
		panel.add(scrollPane);
		
		MessageArea = new JTextArea();
		scrollPane.setViewportView(MessageArea);
		MessageArea.setLineWrap(true);
		
		btnSend = new JButton("Send");
		
		btnSend.setBounds(320, 185, 89, 23);
		frmNewSms.getContentPane().add(btnSend);
		
		Label ToLabel = new Label("To: ");
		ToLabel.setAlignment(Label.RIGHT);
		ToLabel.setBounds(43, 21, 31, 20);
		frmNewSms.getContentPane().add(ToLabel);

		Label MessageLabel = new Label("Message: ");
		MessageLabel.setAlignment(Label.RIGHT);
		MessageLabel.setBounds(10, 52, 64, 20);
		frmNewSms.getContentPane().add(MessageLabel);

		newline = System.getProperty("line.separator");

		btnSend.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseReleased(MouseEvent e) {
				if (isValidEntry()) {

					SMSContent queuedSMS = new SMSContent();
					Date timestamp = new Date();
					String toField = PhoneNumberField.getText(); // Check the formatting of this number? remove all
																	// non-digits?
					String message = MessageArea.getText();
					queuedSMS.setReceiverNumber(toField);
					queuedSMS.setReceiveDate(timestamp);
					queuedSMS.setMessageText(message);
					queuedSMS.setMessageType("SENT");

					SMSController.getInstance().sendSMS(queuedSMS, new IListener<String>() {
						@Override
						public void update(final String sentSMS) {
							//TODO: sendSMS check if response successful
							Container container = frmNewSms.getContentPane();
							ViewController.getInstance().toggleComponents(container, false);
							frmNewSms.setTitle("iTransport SMS - SMS sending");
							String showingMsg = "";
							if (sentSMS.compareToIgnoreCase("sent") == 0) {
								showingMsg = "SMS sent successfully";
							} else if (sentSMS.compareToIgnoreCase("failed") == 0) {
								showingMsg = "SMS sent unsuccessfully!";
							} else if (sentSMS.compareToIgnoreCase("exception") == 0) {
								showingMsg = "SMS sent unsuccessfully and client throw exception!";
							}
							
							JOptionPane.showMessageDialog(frmNewSms, showingMsg);
							frmNewSms.dispose();
							}
						}
					);
						
					
				} else {
					JOptionPane.showMessageDialog(null, "There are one or more errors in your edited SMS:" + smsErrors);

				}
			}
		});

		frmNewSms.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                handleClosing();
            }
        });
		

	}
	
	private void handleClosing() {
	
		if (frmNewSms.getTitle().matches("(.*)sent(.*)")) {
			frmNewSms.dispose();
		} else if (hasUnsavedSMS()) {
			int dialogButton = JOptionPane.YES_NO_OPTION;
			int answer =  JOptionPane.showConfirmDialog (null, "Unsent message. Close the SMS editor?","Yes",dialogButton);

			switch (answer) {
			case JOptionPane.YES_OPTION:
				frmNewSms.dispose();
				break;
			case JOptionPane.NO_OPTION:
				break;
			}
		} else {
			frmNewSms.dispose();
		}
	}
     
    private boolean hasUnsavedSMS() {
    	boolean unsaved = false;
    	String numberStr = PhoneNumberField.getText();
    	String message = MessageArea.getText();
    	message = message.replaceAll("\\s+","");
    	
    	if (!numberStr.equals(initialNum)){
    		unsaved = true;
    	}
    	if (message.length() > 0){
    		unsaved = true;
    	}
        return unsaved;
    }
    
/*    private boolean isInternationalNumber() {
    	boolean isIntlNumber = false;
    	String numberStr = PhoneNumberField.getText();

    	if (numberStr.charAt(0) == '+') {
    		isIntlNumber = true;
    		PhoneNumberField.setText(numberStr.substring(1));
    	}
    	
    	return isIntlNumber;
    }*/
    
    private boolean isValidEntry() {
    	//TODO Rules for valid SMS entry
    	boolean isValid = true;
    	String numberStr = PhoneNumberField.getText();
    	String message = MessageArea.getText();
    	smsErrors = "";

    	message = message.replaceAll("\\s+","");
    	numberStr = numberStr.replaceAll("\\s+","");
    	
    	String[] numbers = numberStr.split(Constant.CONST_SENDING_NUMBER_DELIMITER);

    	//allow up to one +, and only digits. No limit to length bc international numbers can be different.
    	for (String num : numbers) {
	    	if (!(num.matches("[+]{0,1}[0-9]+"))) {
	    		isValid = false;
	    		smsErrors = smsErrors + newline + ">> Invalid Phone Number. Please do not enter any special characters such as: ( ) , . [ ] ";
	    		break;
	    	}
    	}

    	
    	if (message.length() == 0 ) {
    		//may have further checks for prefixes
    		isValid = false;
    		smsErrors = smsErrors + newline + ">> SMS message is empty. ";
    	}    	
    	
    	//return (valid == 2) ? true: false;
    	return isValid;
    }

	@Override
	public void shutdown() {
		frmNewSms.dispose();
	}
    


 
}
