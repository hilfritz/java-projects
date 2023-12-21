package itransport.twitter.client;

import itransport.twitter.dataobject.Incident;
import itransport.twitter.dataobject.IncidentTweetsSentTracker;
import itransport.twitter.dataobject.TweetRecord;
import itransport.twitter.logic.TwitterConversion;
import itransport.twitter.utils.TwitterConfigs;
import itransport.twitter.utils.TwitterConstants;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;

import twitter4j.Status;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;
import twitter4j.conf.PropertyConfiguration;

public class ConnectingClient {
	private static final Logger	log		= Logger.getLogger(ConnectingClient.class);

	private static ArrayList<Twitter> twitterAccountList = new ArrayList<Twitter>();
	private static HashMap<Twitter, Boolean> twitterEnableMapping = new HashMap<Twitter, Boolean>();
	
	public static ConcurrentHashMap<String, String> tweetsBuffer = new ConcurrentHashMap<String, String>();
	private static ScheduledExecutorService scheduler = Executors
			.newScheduledThreadPool(1);
	public static final IncidentTweetsSentTracker	incidentTweetsSentTracker	= new IncidentTweetsSentTracker();
	
	private static long sendingRate;
	private static long lifeTimeInBuffer;

	/**
	 * Initialise the Client to connect to Twitter API
	 * 
	 * @throws Exception
	 */
	public static void init() throws Exception {
		log.info("Initialise the ConnectingClient Start");
		initAllTwitterAccount();
		log.info("Initialise the ConnectingClient End");
		
		log.info("Initialise the tweets sending thread");
		
		if (TwitterConfigs.getTwitterSendingRate() != null) {
			sendingRate = Long.valueOf(TwitterConfigs.getTwitterSendingRate());
		} else
			sendingRate = TwitterConstants.DEF_SENDING_RATE;
		
		if (TwitterConfigs.getTwitterBufferLifeTime() != null) {
			lifeTimeInBuffer = Long.valueOf(TwitterConfigs.getTwitterBufferLifeTime());
		} else
			lifeTimeInBuffer = TwitterConstants.DEF_LIFE_TIME_IN_BUFFER;
		
		initSendingScheduleTasks();
		
		log.info("Initialise the tweets sending thread End");
	}

	public static void reInitTwitterAccount() throws Exception {
		log.info("Re-Initialise the ConnectingClient Start");
		
		twitterAccountList.clear();
		twitterEnableMapping.clear();
		
		initAllTwitterAccount();
		log.info("Re-Initialise the ConnectingClient End");
	}
	
	private static void initSendingScheduleTasks() {
		Runnable sendingTask = new Runnable() {
			@Override
			public void run() {
				sendingTweetsToPublic();
			}
		};
		scheduler.scheduleAtFixedRate(sendingTask, 0, sendingRate, TimeUnit.MILLISECONDS);
	}
	
	private static void sendingTweetsToPublic() {
		log.info("SENDING::The size of tweets in buffer is: " + tweetsBuffer.size());
		
		Date currentDate = new Date();
		Date recordDate = null;
		int irID = -1;
		Iterator<String> itr = tweetsBuffer.keySet().iterator();

		while(itr.hasNext()){
			String key = itr.next();
			String valueInKey[] = key.split(TwitterConstants.DELIMITER_IN_BUFFER_RECORD);
			String ir_id = valueInKey[0];
			String ir_date = valueInKey[1];
			
			// compare the date of records in buffer with current date
			// do not send too old record and remove it from the buffer
			try {
				if (ir_date != null) {
					recordDate = TwitterConstants.DATE_FORMATE.parse(ir_date);
				} else 
					log.error("SENDING::Wrong key value in tweetsBuffer for date: " + key);
				
				if (ir_id != null) {
					irID = Integer.valueOf(ir_id);
				} else 
					log.error("SENDING::Wrong key value in tweetsBuffer for id: " + key);
			} catch (ParseException e) {
				log.error("SENDING::Parsing error: ", e);
			}
			
			long dateDiff = currentDate.getTime() - recordDate.getTime();
			
			if (dateDiff >= lifeTimeInBuffer) {
				tweetsBuffer.remove(key);
				log.info("SENDING::Removed OLD tweets record: " + key + "--" + tweetsBuffer.get(key));
			} else {
				sendTweetsToTwitterServer(tweetsBuffer.get(key), irID, ir_date, incidentTweetsSentTracker);
			}
		}
	}

	private static void initAllTwitterAccount() {
		String[] nameList = TwitterConfigs.getTwitterAccountNames();
		connectTwitterAccounts(nameList);
	}

	private static void connectTwitterAccounts(String[] nameList) {
		for(String accountName : nameList){
			String twitter4jURL = TwitterConfigs.getTwitter4JURL(accountName);
			Boolean enableTwitterAccount = TwitterConfigs.getTwitterEnableFlag(accountName);
			if(twitter4jURL==null || enableTwitterAccount==null){
				log.info("Twitter Account [" + accountName +"] is skipped due to insufficient configuration...");
				continue;
			}
			
			try {
				log.info("Initializing for Twitter Account [" + accountName + "]");
				Twitter	twitterAccount = new TwitterFactory(new PropertyConfiguration(new FileInputStream(twitter4jURL))).getInstance();
				twitterAccount.verifyCredentials();
				twitterAccountList.add(twitterAccount);
				twitterEnableMapping.put(twitterAccount, enableTwitterAccount);
				log.info("Connected Twitter Account [" + accountName + "]...");
			} catch (FileNotFoundException e) {
				log.error("Cannot find Twitter4j Config file " + twitter4jURL, e);
			} catch (TwitterException e) {
				log.error("Cannot connect to Twitter Account... ", e);
			}
		}
	}

	/**
	 * Handling of Incident to convert to Tweets
	 * 
	 * @param incident
	 */
	public static void handleIncident(Incident incident) {
		Thread thread = new Thread(new TwitterConversion(incident));
		thread.setDaemon(true);
		thread.start();
	}

	/**
	 * Send Tweets to Twitter Server
	 * 
	 * @param tweets
	 * @param incidentTweetsSentTracker
	 * @param irId
	 */
	public static boolean sendTweetsToTwitterServer(String tweets, int irId, String irDate,
													IncidentTweetsSentTracker incidentTweetsSentTracker) {
		boolean requiredToTrackedIncidentTweets = false;
		Status status;
		boolean sentSuccessful = false;
		
		try {
			for(Twitter twitter : twitterAccountList){
				boolean isEnable = twitterEnableMapping.get(twitter)!=null && twitterEnableMapping.get(twitter)==true;
				if(isEnable){
					log.info("SENDING::Start sending to account: " + twitter.getScreenName());
					status = twitter.updateStatus(tweets);
					log.debug(status.toString());
					log.info("SENDING::Finish sending Tweets: " + tweets);
					
					sentSuccessful = true;
				}
			}
			requiredToTrackedIncidentTweets = true;
			
			if (sentSuccessful){
				String key = String.valueOf(irId) + TwitterConstants.DELIMITER_IN_BUFFER_RECORD + irDate;
				/* The code below is possibly a bug
				 * Should not have the quotes. Currently this will remove nothing.
				 * If there are any duplicate tweet issue in future, fix it.
				 */
				tweetsBuffer.remove("key");
				log.info("SENDING::Tweets removed from buffer after sent out: " + key);
			}

			//log.info("Finish sending Tweets: " + tweets);
		} catch (TwitterException ex) {
			log.error("SENDING::Error in sendTweetsToTwitterServer!", ex);
			
			requiredToTrackedIncidentTweets = false;

			// If due to limit exceed or duplicated status, considered as sent
			if (ex.getStatusCode() == TwitterException.FORBIDDEN) {
				requiredToTrackedIncidentTweets = true;
			}

		} finally {

			if (requiredToTrackedIncidentTweets) {

				// Keep track of incident sent as Tweets
				synchronized (incidentTweetsSentTracker) {
					TweetRecord tweetRecord = new TweetRecord(irId, tweets, new Date());
					incidentTweetsSentTracker.put(irId, tweetRecord);
					log.info("Current Tweets buffer size is: " + incidentTweetsSentTracker.size());
				}
			}
		}
		
		return sentSuccessful;
	}
	
	public static void main(String[] args){
		System.out.println("Testing Twitter Functionality...");
		try {
			Twitter	twitter1 = new TwitterFactory(new PropertyConfiguration(new FileInputStream("C:\\RP147_WORKSPACE\\ea_main\\itpt_twitter\\prop\\twitter4j_testing1.properties"))).getInstance();
			Twitter	twitter2 = new TwitterFactory(new PropertyConfiguration(new FileInputStream("C:\\RP147_WORKSPACE\\ea_main\\itpt_twitter\\prop\\twitter4j_testing2.properties"))).getInstance();

			twitter1.verifyCredentials();
			twitter2.verifyCredentials();
			
			String tweetText = "Testing1... + " + Calendar.getInstance().getTime();
			System.out.println("TweetText=["+tweetText+"]");
			Status status1 = twitter1.updateStatus(tweetText);
			Status status2 = twitter2.updateStatus(tweetText);
			
			System.out.println("status1 - " + status1.toString());
			System.out.println("status2 - " + status2.toString());
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("End Testing...");
	}
}
