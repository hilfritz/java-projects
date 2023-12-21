package itransport.twitter.logic;

import java.util.Date;

import org.apache.log4j.Logger;

import itransport.twitter.client.ConnectingClient;
import itransport.twitter.dataobject.ExclusionTime;
import itransport.twitter.dataobject.Incident;
import itransport.twitter.utils.TwitterConfigs;
import itransport.twitter.utils.TwitterConstants;
import twitter4j.util.CharacterUtil;

public class TwitterConversion implements Runnable {
	private static final Logger						log							= Logger.getLogger(TwitterConversion.class);

	private Incident								incident					= null;

	public TwitterConversion(Incident incident) {
		this.incident = incident;
	}

	@Override
	public void run() {
		try {
			if (!isSupportedIrTypeSubType()) {
				return;
			}

			if (isIncidentOver()) {
				return;
			}

			if (isIncidentWithinExclusionTimeRange()) {
				return;
			}

			if (!isIncidentMessageNotSentOrChanged()) {
				return;
			}

			log.info("Proceed to convert Incident: " + incident.getIrId() + " to Tweets");
			String tweets = generateTweets();
			log.info("Incident: " + incident.getIrId() + ", Tweets=" + tweets);

			if (!isTweetsLengthValid(tweets)) {
				return;
			}

			//ConnectingClient.sendTweetsToTwitterServer(tweets, incident.getIrId(), incidentTweetsSentTracker);
			
			String keyStr = String.valueOf(incident.getIrId())
					+ TwitterConstants.DELIMITER_IN_BUFFER_RECORD
					+ TwitterConstants.DATE_FORMATE.format(incident
							.getStartDate());
			ConnectingClient.tweetsBuffer.put(keyStr, tweets);

		} catch (Exception ex) {
			log.error("Error in TwitterConversion!", ex);
		}
	}

	/**
	 * Check if IR Type/SubType is supported to convert to Tweets
	 * 
	 * @return
	 */
	private boolean isSupportedIrTypeSubType() {
		// Verify against configs
		if (!TwitterConfigs.isAllowedIrTypeSubType(incident.getType(), incident.getSubType())) {
			log.info("Incident: " + incident.getIrId() + ", Type=" + incident.getType() + ", SubType="
						+ incident.getSubType() + ", is not allowed to convert to Tweets");
			return false;
		} else {
			return true;
		}

	}

	/**
	 * Check if Incident is over
	 * 
	 * @return
	 */
	private boolean isIncidentOver() {
		boolean isEndedIR = incident.getEndDate() != null;
		boolean isOverIR = incident.getNewMsg().toLowerCase().contains("over")
				|| incident.getNewMsg().toLowerCase().contains("clear");

		if (isEndedIR && isOverIR) {
			log.info("Ignore Incident: " + incident.getIrId() + ", EndDate="
					+ incident.getEndDate() + ", Message="
					+ incident.getNewMsg());
			return true;

		}

		return false;
		
//		// If Incident have an end date
//		if (incident.getEndDate() != null) {
//
//			// If the end date is before current date
//			if (incident.getEndDate().before(new Date())) {
//				log.info("Incident: " + incident.getIrId() + ", EndDate=" + incident.getEndDate()
//							+ ", is over and not allowed to convert to Tweets");
//				return true;
//			} else {
//				return false;
//			}
//		} else {
//			return false;
//		}
	}

	/**
	 * Check if the incident updates is within the exclusion time range
	 * configured
	 * 
	 * @return
	 */
	private boolean isIncidentWithinExclusionTimeRange() {

		ExclusionTime exclusionStartTime = TwitterConfigs.getExclusionStartTime();
		ExclusionTime exclusionEndTime = TwitterConfigs.getExclusionEndTime();

		// If exclusion is turn off
		if (!ExclusionTime.isExclusionTurnOn(exclusionStartTime, exclusionEndTime)) {
			return false;
		} else {
			Date currentDate = new Date();

			// If the incident update is within the exclusion time range
			if (currentDate.after(ExclusionTime.generateStartTime(exclusionStartTime, exclusionEndTime))
				&& currentDate.before(ExclusionTime.generateEndTime(exclusionStartTime, exclusionEndTime))) {
				log.info("Incident: " + incident.getIrId()
							+ ", is within exclusion time range and not allowed to convert to Tweets");
				return true;
			} else {
				return false;
			}

		}

	}

	/**
	 * Check if the incident message have not been sent as Tweets before or new
	 * and old incident message have changed
	 * 
	 * @return
	 * @throws Exception
	 */
	private boolean isIncidentMessageNotSentOrChanged() throws Exception {

		synchronized (ConnectingClient.incidentTweetsSentTracker) {

			// If tracker does not contains record of this incident
			if (!ConnectingClient.incidentTweetsSentTracker.containsKey(incident.getIrId())) {
				return true;
			} else {
				String tweetsFromNewMsg = TweetsCanningLogic.canIncidentToTweets(incident.getNewMsg());
				String tweetsSent = ConnectingClient.incidentTweetsSentTracker.get(incident.getIrId()).getTweetMsg();
				
				// check if the message has sent before
				if (tweetsFromNewMsg.compareToIgnoreCase(tweetsSent) == 0) {
					log.info("Incident: " + incident.getIrId() + ", duplicate tweet message= " + tweetsFromNewMsg);
					return false;
				} else {
					return true;
					
				}
			}
		}

//		String tweetsFromNewMsg = TweetsCanningLogic.canIncidentToTweets(incident.getNewMsg());
//		String tweetsFromOldMsg = TweetsCanningLogic.canIncidentToTweets(incident.getOldMsg());
//
//		// Compare the canned message for old and new message
//		if (tweetsFromNewMsg.equals(tweetsFromOldMsg)) {
//			log.info("Incident: " + incident.getIrId() + ", no changes in new/old canned message=" + tweetsFromNewMsg
//						+ ", is not allowed to convert to Tweets");
//			return false;
//		} else {
//			return true;
//		}

	}

	/**
	 * Generate Tweets from Incident
	 * 
	 * @return
	 * @throws Exception
	 */
	private String generateTweets() throws Exception {
		return TweetsCanningLogic.canIncidentToTweets(incident);
	}

	/**
	 * Validate the message size of Tweets
	 * 
	 * @param tweets
	 * @return
	 */
	private boolean isTweetsLengthValid(String tweets) {
		if (CharacterUtil.isExceedingLengthLimitation(tweets)) {
			log.error("Generated Tweets exceeded length limitation: " + CharacterUtil.count(tweets));
			return false;
		} else {
			return true;
		}
	}
}
