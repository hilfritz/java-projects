package umh.motion.xml;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class SaxParseService extends DefaultHandler {
	private List nodes = null;
	private XMLTableStructure node = null;

	private String preTag = null;// recode the reading tag

	public final List readXml(InputStream xmlStream) throws Exception {
		SAXParserFactory factory = SAXParserFactory.newInstance();
		factory.setValidating(false);
		SAXParser parser = factory.newSAXParser();
		SaxParseService handler = new SaxParseService();
		parser.parse(xmlStream, handler);

		return handler.getNodes();
	}

	public final List getNodes() {
		return nodes;
	}

	public void startDocument() throws SAXException {
		nodes = new ArrayList();
	}

	public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
		if ("column".equalsIgnoreCase(qName) || "sql".equalsIgnoreCase(qName)) {
			node = new XMLTableStructure();
		}
		preTag = qName;// preTag
	}

	public void endElement(String uri, String localName, String qName) throws SAXException {
		if ("column".equalsIgnoreCase(qName) || "sql".equalsIgnoreCase(qName)) {
			nodes.add(node);
		}
		preTag = null; // very important
	}

	public void characters(char[] ch, int start, int length) throws SAXException {
		if (preTag != null) {
			String content = new String(ch, start, length);
			if ("name".equals(preTag)) {
				node.setName(content);
			} else if ("type".equals(preTag)) {
				node.setType(content);
			} else if ("format".equals(preTag)) {
				node.setFormat(content);
			} else if ("overridesql".equals(preTag)) {
				node.setOverridesql(content);
			} else if ("sql".equals(preTag)) {
				node.setSql(content);
			}
			/** For Oracle in particular **/
			else if ("sqlhint".equals(preTag)) {
				node.setSqlhint(content);
			}
		}
	}

}