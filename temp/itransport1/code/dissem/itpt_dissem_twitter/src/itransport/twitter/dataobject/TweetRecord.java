package itransport.twitter.dataobject;

import java.util.Date;

public class TweetRecord {
	private int irID;
	private String tweetMsg;
	private Date sentDate;

	public TweetRecord(int irID, String tweetMsg, Date sentDate) {
		super();
		this.irID = irID;
		this.tweetMsg = tweetMsg;
		this.sentDate = sentDate;
	}

	public int getIrID() {
		return irID;
	}

	public void setIrID(int irID) {
		this.irID = irID;
	}

	public String getTweetMsg() {
		return tweetMsg;
	}

	public void setTweetMsg(String tweetMsg) {
		this.tweetMsg = tweetMsg;
	}

	public Date getSentDate() {
		return sentDate;
	}

	public void setSentDate(Date sentDate) {
		this.sentDate = sentDate;
	}

}
