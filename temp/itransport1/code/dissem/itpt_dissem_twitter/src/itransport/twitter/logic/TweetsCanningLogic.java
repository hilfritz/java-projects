package itransport.twitter.logic;

import itransport.twitter.dataobject.Incident;
import itransport.twitter.utils.TwitterConfigs;
import itransport.twitter.utils.TwitterConstants;

public class TweetsCanningLogic {

	/**
	 * Can Incident message to Tweets.
	 * 
	 * @param incident
	 * @return
	 * @throws Exception
	 */
	public static String canIncidentToTweets(Incident incident) throws Exception {
		String result = incident.getNewMsg();

		result = removeStartingDateTime(result);
		result = removeEndingCharacter(result, TwitterConstants.FULL_STOP_CHAR);
		result = truncateToTweetsMaxSize(result);

		return result;
	}

	/**
	 * Can Incident message to Tweets.<br>
	 * If message is null, return it back.
	 * 
	 * @param message
	 * @return
	 * @throws Exception
	 */
	public static String canIncidentToTweets(String message) throws Exception {

		if (message != null) {
			message = removeStartingDateTime(message);
			message = removeEndingCharacter(message, TwitterConstants.FULL_STOP_CHAR);
			message = truncateToTweetsMaxSize(message);
		}

		return message;
	}

	/**
	 * Remove the starting datetime from the message.
	 * 
	 * @param result
	 * @return
	 * @throws Exception
	 */
	private static String removeStartingDateTime(String result) throws Exception {
		return result.substring(result.indexOf(" ") + 1);
	}

	/**
	 * Remove the ending character from the message.
	 * 
	 * @param result
	 * @return
	 * @throws Exception
	 */
	private static String removeEndingCharacter(String result, char charToRemove) throws Exception {
		if (result.charAt(result.length() - 1) == charToRemove) {
			return result.substring(0, result.length() - 1);
		} else {
			return result;
		}
	}

	/**
	 * Truncate the incident message to within the size limit of Tweets.
	 * 
	 * @param result
	 * @return
	 */
	private static String truncateToTweetsMaxSize(String result) throws Exception {

		// Truncate only when exceeding the max Tweets size
		if (result.length() > TwitterConstants.MAX_TWEETS_SIZE) {

			// Concat the prefix and Tiny URL
			String tinyUrl = TwitterConfigs.getTinyUrlPrefix() + TwitterConfigs.getTinyUrl();

			// Truncate the message based on max Tweets size and length of Tiny
			// URL
			result = result.substring(0, TwitterConstants.MAX_TWEETS_SIZE - tinyUrl.length());

			// Remove ending ',' '.' '/' from message
			result = removeEndingCharacter(result, TwitterConstants.SPACE_CHAR);
			result = removeEndingCharacter(result, TwitterConstants.FULL_STOP_CHAR);
			result = removeEndingCharacter(result, TwitterConstants.COMMA_CHAR);
			result = removeEndingCharacter(result, TwitterConstants.FORWARD_SLASH_CHAR);

			// Return the truncated message concat with Tiny URL
			return result + tinyUrl;
		} else {
			return result;
		}
	}
}
