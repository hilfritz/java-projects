package itransport.sms.staging.client.model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SMSContent {
	//private String senderName;
	private String senderNumber;
	private String receiverNumber;
	private Date receiveDate;
	private String MessageType; //Read, Sent, Unread
	private String MessageText;
	
	public SMSContent() {
		
	}

	public String getSenderNumber() {
		return senderNumber;
	}

	public void setSenderNumber(String senderNumber) {
		this.senderNumber = senderNumber;
	}

	public Date getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(String receiveDate) {
		try {
			this.receiveDate = new SimpleDateFormat("dd-MM-yyyy").parse(receiveDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}

	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}

	public String getMessageText() {
		return MessageText;
	}

	public void setMessageText(String messageText) {
		MessageText = messageText;
	}
	
	public String getMessageType() {
		return MessageType;
	}

	public void setMessageType(String messageType) {
		MessageType = messageType;
	}

	public String getReceiverNumber() {
		return receiverNumber;
	}

	public void setReceiverNumber(String receiverNumber) {
		this.receiverNumber = receiverNumber;
	}



	

}
