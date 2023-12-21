package system.sequencers;

import java.util.*;
import org.w3c.dom.*;
import javax.xml.xpath.*;
import java.io.IOException;
import javax.xml.parsers.*;
import system.common.Globals;
import org.apache.log4j.Logger;
import org.xml.sax.SAXException;
import system.properties.Configuration;

public class XMLImplementation {

	/* Initialize log for this package */
	static Logger logger = Logger.getLogger(XMLImplementation.class);

	/**
	 * @title QueryXML
	 * @desc  Module to query the XML. Need to be 
	 * 		  specific on how many details inside
	 * 		  the structure
	 */
	public static List<String> QueryXML(String strSection, int intQuery) throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {
		String xString = null;
		List<String> lstGetAllData = new LinkedList<String>();
		
		DocumentBuilderFactory domFactory = DocumentBuilderFactory.newInstance();
	    domFactory.setNamespaceAware(true); 
	    
	    DocumentBuilder builder = domFactory.newDocumentBuilder();
	    
	    Document doc = builder.parse(Globals.XML_DIR);
	    
	    XPath xpath = XPathFactory.newInstance().newXPath();

	    XPathExpression expr = xpath.compile(Configuration.getXmlCommand(strSection));
	
	    Object result = expr.evaluate(doc, XPathConstants.NODESET);

	    NodeList nodes = (NodeList) result;
	    
	    for (int i = 0; i < nodes.getLength(); i++) {
	     xString = null;
	     for (int x = i; x < (i+intQuery); x++){
	    	 if (xString == null){
	    		 xString = nodes.item(x).getNodeValue().trim();
	    	 }else{
	    		 xString = xString+";"+nodes.item(x).getNodeValue().trim();
	    	 }
	     }
	     lstGetAllData.add(xString);
	     i = i + (intQuery - 1);
	    }
	    
	    return lstGetAllData;
	}
	
	public static String QueryConfiguration(String strSection) throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {

		DocumentBuilderFactory domFactory = DocumentBuilderFactory.newInstance();
	    
		domFactory.setNamespaceAware(true); 
	    
	    DocumentBuilder builder = domFactory.newDocumentBuilder();
	    
	    Document doc = builder.parse(Globals.XML_CONFIG);
	    
	    XPath xpath = XPathFactory.newInstance().newXPath();

	    XPathExpression expr = xpath.compile(Configuration.getXmlConfig(strSection));
	
	    Object result = expr.evaluate(doc, XPathConstants.NODESET);

	    NodeList nodes = (NodeList) result;
	    
	    return nodes.item(0).getNodeValue().trim();
	}
	
}
