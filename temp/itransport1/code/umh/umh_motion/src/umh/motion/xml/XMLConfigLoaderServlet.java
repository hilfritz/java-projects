package umh.motion.xml;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.log4j.xml.DOMConfigurator;

import umh.motion.constants.Constants;

public class XMLConfigLoaderServlet extends HttpServlet {

	private static final long serialVersionUID = 1044706295146687676L;
	private static Log logger = LogFactory.getLog(XMLConfigLoaderServlet.class);

	public static String[] strArray = { Constants.getXMLFilename(Constants.WORKORDER_TABLE),
			Constants.getXMLFilename(Constants.EQUIPMENT_TABLE),
			Constants.getXMLFilename(Constants.WOASSIGNMENTQUEUE_TABLE),
			Constants.getXMLFilename(Constants.SERVICECONTRACT_TABLE),
			Constants.getXMLFilename(Constants.LOCATIONS_TABLE), Constants.getXMLFilename(Constants.LABOR_TABLE),
			Constants.getXMLFilename(Constants.DYNALIST_TABLE), Constants.getXMLFilename(Constants.COMPANIES_TABLE),
			Constants.getXMLFilename(Constants.USER_TABLE), Constants.getXMLFilename(Constants.WOPRIORITY_TABLE),
			Constants.getXMLFilename(Constants.FAILURECLASS_TABLE),
			Constants.getXMLFilename(Constants.MOTION_WORKORDER_REQ_TABLE),
			Constants.getXMLFilename(Constants.MOTION_AUTOKEY_TABLE) };

	// for testing only
	// public static void main(String args[]) {
	// XMLConfigLoaderServlet s = new XMLConfigLoaderServlet();
	// s.readXml();
	// }

	private void readProperties() {
		logger.debug("readProperties loaded..");

		final Properties prop = new Properties();
		final InputStream input = this.getClass().getResourceAsStream("/steworkorder.txt");
		try {
			prop.load(input);
		} catch (IOException e) {
			logger.error("Error upon reading properties file ", e);
			e.printStackTrace();
		}

		final XMLConfigSingleton xmlInstance = XMLConfigSingleton.getInstance();
		xmlInstance.setErrorMsgProp(prop);

		logger.debug("Test: Print out one the content of steworkorder.txt>>>");
		final Iterator itr = prop.keySet().iterator();
		if (itr.hasNext()) {
			final String key = (String) itr.next();
			logger.debug("Prop[" + key + "]=" + prop.getProperty(key));
		}
	}

	private void readXml() {
		logger.debug("readXml loaded..");

		final HashMap map = new HashMap();

		for (int i = 0; i < strArray.length; i++) {
			final SaxParseService sax = new SaxParseService();

			final InputStream input = this.getClass().getResourceAsStream("/config/" + strArray[i]);
			try {
				final List list = sax.readXml(input);
				map.put(strArray[i], list);
			} catch (Exception e) {
				e.printStackTrace();
				logger.error("Error upon reading xml file ", e);
			}
		}

		final XMLConfigSingleton xmlInstance = XMLConfigSingleton.getInstance();
		xmlInstance.setMap(map);

		logger.debug("Test: Print out all the content of dyna_list.xml>>>");

		xmlInstance.getData("dyna_list.xml");
	}

	private void readWorkflowStatusXml() {
		logger.debug("readWorkflowStatusXml loaded..");

		final WorkflowStatusXMLParser workflowStatusParser = new WorkflowStatusXMLParser();
		final InputStream input = this.getClass().getResourceAsStream("/config/MotionWorkflowStatus.xml");
		try {
			final WorkflowStatus workflowStatus = workflowStatusParser.readXml(input);
			final XMLConfigSingleton xmlInstance = XMLConfigSingleton.getInstance();
			xmlInstance.setWorkflowStatus(workflowStatus);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error upon reading xml file ", e);
		}
	}

	private void initLog4J() {
		java.net.URL url = Thread.currentThread().getContextClassLoader().getResource("log4J.xml");
		DOMConfigurator.configure(url);
	}

	public void init(ServletConfig config) throws ServletException {
		logger.debug("init XMLConfigLoaderServlet.");
		readXml();
		readWorkflowStatusXml();
		readProperties();
		initLog4J();
	}

	public static String[] getStrArray() {
		return strArray;
	}

}
