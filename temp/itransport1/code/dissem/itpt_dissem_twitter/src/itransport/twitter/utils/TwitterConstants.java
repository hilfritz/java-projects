package itransport.twitter.utils;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class TwitterConstants {

	// Keys in TwitterService.properties file
	public static final String	TWITTER4J_PROP_KEY			= "ITRANSPORT.TWITTER.TWITTER4J.PROPERTIES.URL";
	public static final String	LISTENING_PORT_KEY			= "ITRANSPORT.TWITTER.LISTENING.PORT";
	public static final String	LISTENING_INCOMING_IP_KEY	= "ITRANSPORT.TWITTER.LISTENING.INCOMING.IP";
	public static final String	ALLOWED_IR_TYPE_SUBTYPE_KEY	= "ITRANSPORT.TWITTER.ALLOWED.IR.TYPE.SUBTYPE";
	public static final String	EXCLUSION_START_TIME_KEY	= "ITRANSPORT.TWITTER.EXCLUSION.START.TIME";
	public static final String	EXCLUSION_END_TIME_KEY		= "ITRANSPORT.TWITTER.EXCLUSION.END.TIME";
	public static final String	TINY_URL_KEY				= "ITRANSPORT.TWITTER.TINY.URL";
	public static final String	TINY_URL_PREFIX_KEY			= "ITRANSPORT.TWITTER.TINY.URL.PREFIX";
	public static final String TWEETS_SENDING_RATE 			= "ITRANSPORT.TWITTER.SENDING.RATE";
	public static final String TWEETS_LIFE_TIME_IN_BUFFER 	= "ITRANSPORT.TWITTER.LIFETIME_INBUFFER";

	// Keys in Incident HashMap
	public static final String	IR_ID_KEY					= "IR_ID";
	public static final String	IR_TYPE_KEY					= "IR_TYPE";
	public static final String	IR_SUB_TYPE_KEY				= "IR_SUB_TYPE";
	public static final String	START_DATE_KEY				= "START_DATE";
	public static final String	END_DATE_KEY				= "END_DATE";
	public static final String	NEW_MSG_KEY					= "NEW_MSG";
	public static final String	OLD_MSG_KEY					= "OLD_MSG";

	public static final char	SPACE_CHAR					= ' ';
	public static final char	FULL_STOP_CHAR				= '.';
	public static final char	COMMA_CHAR					= ',';
	public static final char	FORWARD_SLASH_CHAR			= '/';

	public static final int		MAX_TWEETS_SIZE				= 140;
	
	public static final long DEF_SENDING_RATE					= 5000;
	public static final long DEF_LIFE_TIME_IN_BUFFER			= 18000000;

	public static final String	ACCOUNT_NAME_SEPARATOR		= ",";
	public static final String	ACCOUNT_NAME_KEY			= "ITRANSPORT.TWITTER.ACCOUNT.NAME";
	public static final String	NAME_TWITTER4J_PROP_KEY		= "ITRANSPORT.TWITTER.TWITTER4J.PROPERTIES.URL";
	public static final String	NAME_TWITTER4J_ENABLE		= "ITRANSPORT.TWITTER.TWITTER4J.ENABLE";
	
	public static DateFormat DATE_FORMATE = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	public static final String DELIMITER_IN_BUFFER_RECORD = "::";
}
