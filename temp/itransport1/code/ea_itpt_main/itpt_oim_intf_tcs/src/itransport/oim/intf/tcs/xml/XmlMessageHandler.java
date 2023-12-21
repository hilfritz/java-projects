package itransport.oim.intf.tcs.xml;

import java.util.Arrays;

import itransport.TCSTrafficMeasure;
import itransport.Tech_Alarm_TCS;
import itransport.oim.intf.tcs.corba.CorbaClientOI;

import org.apache.log4j.Logger;

public class XmlMessageHandler {
	private static Logger log = Logger.getLogger(XmlMessageHandler.class);

	public static boolean handleXmlMessage(String message) {
		try {
			if (TrafficDataXmlExtractor.isRealtimeTrafficDataXml(message)) {
				log.debug("Message is Realtime Traffic Data XML");

				TCSTrafficMeasure[] trafficMeasures = TrafficDataXmlExtractor
						.extract(message);

				if (log.isDebugEnabled()) {
					log.debug("trafficMeasures="
							+ Arrays.toString(trafficMeasures));
				}

				CorbaClientOI.TCO_Traffic_Measure(trafficMeasures);

				return true;
			} else if (TrafficDataXmlExtractor
					.isHistoricalTrafficDataXml(message)) {
				log.debug("Message is Historical Traffic Data XML");

				TCSTrafficMeasure[] histTrafficMeasures = TrafficDataXmlExtractor
						.extract(message);

				if (log.isDebugEnabled()) {
					log.debug("histTrafficMeasures="
							+ Arrays.toString(histTrafficMeasures));
				}

				CorbaClientOI.TCO_Hist_Traffic_Measure(histTrafficMeasures);

				return true;
			} else if (TechAlarmXmlExtractor.isTechAlarmXml(message)) {
				log.debug("Message is Tech Alarm XML");

				Tech_Alarm_TCS[] techAlarms = TechAlarmXmlExtractor
						.extract(message);

				log.info("techAlarms=" + Arrays.toString(techAlarms));

				CorbaClientOI.TCO_Tech_Alarm(techAlarms);

				return true;
			} else {
				log.error("Not able to determine XML format from message");
				return false;
			}
		} catch (Exception ex) {
			log.error("Error in handleXmlMessage", ex);
			return false;
		}
	}
}
