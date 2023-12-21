package itransport;

import itransport.AxisPushWsStub.Incident;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Random;

import org.apache.log4j.Logger;

public class XmlThread implements Runnable {
	private static final Logger	log			= Logger.getLogger(XmlThread.class);
	private AxisPushWsStub		stub		= null;

	private static final String	XML_HEADER	= "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n";

	public XmlThread(AxisPushWsStub stub) {
		this.stub = stub;
	}

	private static String getXmlStartTag(String attributeName) {
		return "<" + attributeName + ">";
	}

	private static String getXmlStartTagWithNewLine(String attributeName) {
		return getXmlStartTag(attributeName) + "\n";
	}

	private static String getXmlTagWithValue(String attributeName, String value) {
		return getXmlStartTag(attributeName) + value + getXmlEndTag(attributeName);
	}

	private static String getXmlEndTag(String attributeName) {
		return "</" + attributeName + ">\n";
	}

	@Override
	public void run() {
		try {
			Incident[] incidents = stub.getIncident().get_return();

			StringBuilder buffer = new StringBuilder(5000);
			buffer.append(XML_HEADER);

			buffer.append(getXmlStartTagWithNewLine("IncidentsInfo"));
			for (Incident incident : incidents) {
				buffer.append(getXmlStartTagWithNewLine("Incident"));

				buffer.append(getXmlTagWithValue("StartXCoor", "" + incident.getStartXCoor()));
				buffer.append(getXmlTagWithValue("StartYCoor", "" + incident.getStartYCoor()));
				buffer.append(getXmlTagWithValue("DLinkID", "" + incident.getDownLinkId()));
				buffer.append(getXmlTagWithValue("EndXCoor", "" + incident.getEndXCoor()));
				buffer.append(getXmlTagWithValue("EndYCoor", "" + incident.getEndYCoor()));
				buffer.append(getXmlTagWithValue("ULinkID", "" + incident.getUpLinkId()));
				buffer.append(getXmlTagWithValue("Type", "" + incident.getType()));
				buffer.append(getXmlTagWithValue("RoadName", incident.getRoadName()));
				buffer.append(getXmlTagWithValue("Message", incident.getMsg()));

				buffer.append(getXmlEndTag("Incident"));
			}
			buffer.append(getXmlEndTag("IncidentsInfo"));

			String filename = System.currentTimeMillis() + "-" + new Random().nextInt(65535) + ".xml";
			filename = "./xmls/" + filename;

			BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
			writer.write(buffer.toString());
			writer.flush();
			writer.close();

		} catch (Exception ex) {
			log.error("Error in XmlThread!", ex);
		}
	}

}
