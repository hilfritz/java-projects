/*
 * Created on 2003-8-8
 *
 * This class is a Message class which accept
 * a msg string and convert it into a Message object
 */
package itransport.oim.intf.rimsgis;
import java.util.*;
/**
 * @author Cherlyn Loh Siew Mei
 *
 */
public class Message {
	/**
	 * The numlayer is the NUM_LAYER parameter of the message
	 */
	protected int numLayer = -1;

	/**
	 * The date is the TRANSMIT_DATE or UPDATE_DATE parameter of the message
	 */
	protected Date date = null;

	/**
	 * The layerName is the LYR_NAME parameter of the message
	 */
	protected String layerName = null;

	/**
	 * The area is the AREA parameter of the message
	 */
	protected String area = null;

	public Message(String msg)
	{
		StringTokenizer msgParts = new StringTokenizer(msg, "|");
		String part;
		while(msgParts.hasMoreTokens())
		{
			part = msgParts.nextToken();
                        //System.out.println("part=" + part);
			if(part.startsWith("NUM_LYR="))
				numLayer = Integer.parseInt(part.substring(8));
			else if(part.startsWith("LYR_NAME={"))
				layerName = part.substring(10, part.length()-1);
			else if(part.startsWith("AREA={"))
				area = part.substring(6, part.length()-1);
			else if(part.startsWith("TRANSMIT_DATE="))
				//date = (new GregorianCalendar(Integer.parseInt(part.substring(20)),Integer.parseInt(part.substring(17,19))-1,Integer.parseInt(part.substring(14,16)))).getTime();
                                date = (new GregorianCalendar(Integer.parseInt(part.substring(14,18)),Integer.parseInt(part.substring(19,21))-1,Integer.parseInt(part.substring(22,24)),
                                       Integer.parseInt(part.substring(25,27)),Integer.parseInt(part.substring(28,30)),Integer.parseInt(part.substring(31)))).getTime();
                        else if(part.startsWith("UPLOAD_DATE="))
				date = (new GregorianCalendar(Integer.parseInt(part.substring(18)),Integer.parseInt(part.substring(15,17))-1,Integer.parseInt(part.substring(12,14)))).getTime();
		}
	}
}
