package itransport.dissem.nea.client.xmlEntity.convertor;

import java.util.HashMap;
import java.util.List;

import javax.xml.bind.JAXBException;

import org.apache.log4j.Logger;
import org.xml.sax.SAXException;

@SuppressWarnings("rawtypes")
public abstract class XMLToDBEntityConverter<DBEntity, JAXBObject> {
	protected final Logger log = Logger.getLogger(this.getClass());

	private static final HashMap<Class, XMLConverter> XMLConverterMap = new HashMap<Class, XMLConverter>();
	private static final HashMap<Class, String> previousPathToXMLSchemaMap = new HashMap<Class, String>();

	private Class<DBEntity> entityClass = null;
	private Class<JAXBObject> JAXBObjectClass = null;

	protected XMLToDBEntityConverter(Class<DBEntity> entityClass,
			Class<JAXBObject> JAXBClass) {
		this.setJAXBObjectClass(JAXBClass);
		this.setEntityClass(entityClass);
	}

	protected void setJAXBObjectClass(Class<JAXBObject> JAXBObjectClass) {
		this.JAXBObjectClass = JAXBObjectClass;
	}

	protected Class<JAXBObject> getJAXBObjectClass() {
		return this.JAXBObjectClass;
	}

	protected void setEntityClass(Class<DBEntity> entityClass) {
		this.entityClass = entityClass;
	}

	protected Class<DBEntity> getEntityClass() {
		return this.entityClass;
	}

	@SuppressWarnings("unchecked")
	protected XMLConverter<JAXBObject> getExistingJAXBConverter(
			Class<JAXBObject> JAXBObjectClass) throws JAXBException,
			SAXException {
		XMLConverter<JAXBObject> converter = XMLConverterMap
				.get(JAXBObjectClass);
		return converter;
	}

	protected void registerNewXMLConverter(Class<JAXBObject> JAXBObjectClass,
			XMLConverter<JAXBObject> converter) {
		XMLConverterMap.put(JAXBObjectClass, converter);
	}

	protected Boolean isChangedPathToXMLSchema(
			Class<JAXBObject> JAXBObjectClass, String currPathToXMLSchema) {
		String previousPathToXMLSchema = previousPathToXMLSchemaMap
				.get(JAXBObjectClass);
		boolean isXMLSchemaPathChanged = !(currPathToXMLSchema == null
				? previousPathToXMLSchema == null
				: currPathToXMLSchema.equals(previousPathToXMLSchema));
		previousPathToXMLSchemaMap.put(JAXBObjectClass, currPathToXMLSchema);
		return isXMLSchemaPathChanged;
	}

	protected abstract String getXMLSchemaFileDirectory();

	private void initXMLConverter() throws JAXBException, SAXException {
		String pathToXMLSchema = getXMLSchemaFileDirectory();
		boolean XMLSchemaPathChanged = isChangedPathToXMLSchema(
				JAXBObjectClass, pathToXMLSchema);

		Class<JAXBObject> JAXBObjectClass = this.getJAXBObjectClass();
		XMLConverter<JAXBObject> converter = getExistingJAXBConverter(JAXBObjectClass);
		boolean XMLConverterNotInitialized = converter == null;

		if (XMLSchemaPathChanged || XMLConverterNotInitialized) {
			if (pathToXMLSchema != null) {
				converter = new XMLConverter<JAXBObject>(getJAXBObjectClass(),
						pathToXMLSchema);
			} else {
				converter = new XMLConverter<JAXBObject>(getJAXBObjectClass());
			}
			registerNewXMLConverter(JAXBObjectClass, converter);
		}
	}

	protected JAXBObject getJAXBObject(String XMLString) throws JAXBException,
			SAXException {
		initXMLConverter();
		Class<JAXBObject> JAXBObjectClass = this.getJAXBObjectClass();
		XMLConverter<JAXBObject> converter = getExistingJAXBConverter(JAXBObjectClass);
		return converter.convertObjectFromXML(XMLString);
	}

	protected abstract List<DBEntity> mapJAXBObjectToDBEntity(JAXBObject object) throws Exception ;

	public List<DBEntity> convert(String XMLString) throws Exception {
		return mapJAXBObjectToDBEntity(getJAXBObject(XMLString));
	}
}
