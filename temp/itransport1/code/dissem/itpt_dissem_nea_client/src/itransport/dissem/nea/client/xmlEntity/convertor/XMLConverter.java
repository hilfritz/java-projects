package itransport.dissem.nea.client.xmlEntity.convertor;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.StringReader;
import java.util.concurrent.ConcurrentLinkedQueue;

import javax.xml.XMLConstants;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import org.apache.log4j.Logger;
import org.xml.sax.SAXException;

public class XMLConverter<T> {
	private static final Logger logger = Logger.getLogger(XMLConverter.class);
	private Schema _schema = null;
	private JAXBContext _context = null;
	private ConcurrentLinkedQueue<Unmarshaller> _unmarshallerList = new ConcurrentLinkedQueue<Unmarshaller>();
	private ConcurrentLinkedQueue<Marshaller> _marshallerList = new ConcurrentLinkedQueue<Marshaller>();

	public XMLConverter(Class<T> convertingClass) throws JAXBException {
		_context = JAXBContext.newInstance(convertingClass);
	}

	public XMLConverter(Class<T> convertingClass, String pathToSchema)
			throws JAXBException, SAXException {
		this(convertingClass);
		SchemaFactory sf = SchemaFactory
				.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
		_schema = sf.newSchema(new File(pathToSchema));
	}

	@SuppressWarnings("unchecked")
	public T convertObjectFromXML(String xmlString) throws JAXBException {
		boolean invalidArgument = xmlString == null || xmlString.isEmpty();
		if (invalidArgument) {
			throw new IllegalArgumentException();
		}

		T data = null;

		StringReader originalContent = new StringReader(xmlString);
		Unmarshaller unmarshaller;
		try {
			unmarshaller = getUnmarshaller();
			data = (T) unmarshaller.unmarshal(originalContent);
			releaseUnmarshaller(unmarshaller);
		} catch (JAXBException e) {
			logger.error("XML to Java Object Conversion Error.");
			throw e;
		}
		return data;
	}

	public String convertObjectToXML(T convertingObject) throws Exception {
		boolean invalidArgument = convertingObject == null;
		if (invalidArgument) {
			throw new IllegalArgumentException();
		}

		ByteArrayOutputStream resultSpace = new ByteArrayOutputStream();
		try {
			Marshaller marshaller = getMarshaller();
			marshaller.marshal(convertingObject, resultSpace);
			releaseMarshaller(marshaller);
		} catch (Exception e) {
			logger.error("Java Object to XML Conversion Error.", e);
			throw e;
		}
		return resultSpace.toString();
	}

	private void releaseUnmarshaller(Unmarshaller unmarshaller) {
		_unmarshallerList.offer(unmarshaller);
	}

	private Unmarshaller getUnmarshaller() throws JAXBException {
		Unmarshaller unmarshaller = _unmarshallerList.poll();
		boolean noMoreUnmarshaller = unmarshaller == null;
		if (noMoreUnmarshaller) {
			unmarshaller = createUnmarshaller();
		}
		return unmarshaller;
	}

	private Unmarshaller createUnmarshaller() throws JAXBException {
		Unmarshaller unmarshaller = _context.createUnmarshaller();
		if (_schema != null) {
			unmarshaller.setSchema(_schema);
		}
		return unmarshaller;
	}

	private void releaseMarshaller(Marshaller marshaller) {
		_marshallerList.offer(marshaller);
	}

	private Marshaller getMarshaller() throws JAXBException, SAXException {
		Marshaller marshaller = _marshallerList.poll();
		boolean noMoreMarshaller = marshaller == null;
		if (noMoreMarshaller) {
			marshaller = createMarshaller();
		}
		return marshaller;
	}

	private Marshaller createMarshaller() throws JAXBException, SAXException {
		Marshaller marshaller = _context.createMarshaller();
		if (_schema != null) {
			marshaller.setSchema(_schema);
		}
		return marshaller;
	}

	// public static void main(String[] args){
	// System.out.println("XMLConverter Starting XSD to XML:: ");
	//
	// SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	//
	// try {
	// XMLConverter converter = new XMLConverter(TAXI.class,
	// "./resource/Taxi_New.xsd");
	// ObjectFactory factory = new ObjectFactory();
	// TAXI data = factory.createTAXI();
	// data.setDirection(10);
	// data.setLatitude((float) 0.0);
	// data.setLongitude((float) 0.0);
	// data.setServerDateTime(format.format(new Date()));
	// data.setSpeed(255);
	// data.setStatus("5-80");
	// data.setTaxiDateTime(format.format(new Date()));
	// data.setTaxiID("SGD2371X");
	// String value = converter.convertObjectToXML(data);
	// System.out.println(value);
	// TAXI object = (TAXI) converter.convertObjectFromXML(value);
	// System.out.println(object);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// }
}
