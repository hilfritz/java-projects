package umh.motion.xml;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class XMLConfigSingleton {
	private static Log logger = LogFactory.getLog(XMLConfigSingleton.class);

	private Map xmlMap = new HashMap();
	private WorkflowStatus workflowStatus = null;
	private Properties errMsgProp = null;

	public static XMLConfigSingleton getInstance() {
		return XMLConfigSingletonHolder.getInstance();
	}

	/**
	 * Using holder pattern to implement lazy initialization and thread safe
	 */
	private static class XMLConfigSingletonHolder {
		private static final XMLConfigSingleton instance = new XMLConfigSingleton();

		static XMLConfigSingleton getInstance() {
			return XMLConfigSingletonHolder.instance;
		}
	}

	public final Map getMap() {
		return xmlMap;
	}

	public void setMap(final Map map) {
		this.xmlMap = map;
	}

	public final void setWorkflowStatus(final WorkflowStatus workflowStatus) {
		this.workflowStatus = workflowStatus;
	}

	public final WorkflowStatus getWorkflowStatus() {
		return workflowStatus;
	}

	public final Properties getErrorMsgProp() {
		return errMsgProp;
	}

	public void setErrorMsgProp(final Properties errMsgProp) {
		this.errMsgProp = errMsgProp;
	}

	public final List getData(final String xmlFileName) {
		final List list = (List) getMap().get(xmlFileName);
		for (int i = 0; i < list.size(); i++) {
			XMLTableStructure node = (XMLTableStructure) list.get(i);
			System.out.print(node.getName() + " ");
			System.out.print(node.getType() + " ");
			System.out.println(node.getFormat());

			logger.debug("Name[" + node.getName() + "] Type[" + node.getType() + "] Format[" + node.getFormat() + "]");
		}

		return list;
	}
}
