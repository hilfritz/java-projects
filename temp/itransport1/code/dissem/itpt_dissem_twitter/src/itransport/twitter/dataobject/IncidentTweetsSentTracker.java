package itransport.twitter.dataobject;

import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;

import org.apache.log4j.Logger;

/**
 * This class will store the list of Incident that have been converted to Tweets
 * and send out to Twitter Server.<br>
 * 
 * @author kokkuan.ang
 * 
 */
public class IncidentTweetsSentTracker extends LinkedHashMap<Integer, TweetRecord> {

	private static final Logger	log		= Logger.getLogger(IncidentTweetsSentTracker.class);
	private static final long	serialVersionUID	= 2260070837876674591L;

	public IncidentTweetsSentTracker() {
		super(100, 0.85f, false);
	}

	@Override
	protected boolean removeEldestEntry(java.util.Map.Entry<Integer, TweetRecord> eldest) {

		// Generate the Date for 1 day ago
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, -1);
		Date oneDayAgoDate = cal.getTime();

		// If the oldest incident stored is before 1 day ago, cleanup
		if (eldest.getValue() != null && eldest.getValue().getSentDate().before(oneDayAgoDate)) {
			log.info("Remove record from buffer: " + eldest.getValue().getIrID());
			return true;
		} else {
			return false;
		}
	}

}
