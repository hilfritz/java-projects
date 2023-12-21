package itpt.dissem.pub.client.xmlEntity.convertor;


import itpt.dissem.pub.client.xmlEntity.cctv_info.CCTVS;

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

	public static void main(String[] args) throws JAXBException, SAXException {
		String schem = "C:\\RP147_WORKSPACE\\itpt_dissem_pub_client\\resource\\cctv_info.xsd";
		XMLConverter<CCTVS> converter = new XMLConverter<CCTVS>(CCTVS.class, schem);
		String testStr = "<CCTVS><CCTV><ID>CB001</ID><Name>Sixth Ave (Bt Timah Canal)</Name><X>23794.3000000000</X><Y>34852.0730000000</Y><Lat>1.3314640000</Lat><Lon>103.7955280000</Lon><CCTVImageURL>http://Pub.cloudapp.net/CCTVS/011</CCTVImageURL><ActivatedDate>2013-06-26 11:4</ActivatedDate></CCTV><CCTV><ID>CB002</ID><Name>Bukit Timah Flood Gate</Name><X>23539.4490000000</X><Y>34975.9210000000</Y><Lat>1.3325840000</Lat><Lon>103.7932380000</Lon><CCTVImageURL>http://Pub.cloudapp.net/CCTVS/213</CCTVImageURL><ActivatedDate>2013-06-26 11:4</ActivatedDate></CCTV><CCTV><ID>CB003</ID><Name>Eng Neo Ave (Dunearn Rd)</Name><X>24058.8350000000</X><Y>34799.7670000000</Y><Lat>1.3309910000</Lat><Lon>103.7979050000</Lon><CCTVImageURL>http://Pub.cloudapp.net/CCTVS/035</CCTVImageURL><ActivatedDate>2013-06-26 11:4</ActivatedDate></CCTV><CCTV><ID>CB004</ID><Name>Hillcrest Road</Name><X>24932.0090000000</X><Y>34439.5030000000</Y><Lat>1.3277330000</Lat><Lon>103.8057510000</Lon><CCTVImageURL>http://Pub.cloudapp.net/CCTVS/007</CCTVImageURL><ActivatedDate>2013-06-26 11:4</ActivatedDate></CCTV><CCTV><ID>CB005</ID><Name>Coronation Walk</Name><X>25382.6180000000</X><Y>34060.2270000000</Y><Lat>1.3243030000</Lat><Lon>103.8098000000</Lon><CCTVImageURL>http://Pub.cloudapp.net/CCTVS/174</CCTVImageURL><ActivatedDate>2013-06-26 11:4</ActivatedDate></CCTV></CCTVS>";

		System.out.println(testStr);
		CCTVS object = converter.convertObjectFromXML(testStr);
		System.out.println(object.getCCTV().size());

	}
}
