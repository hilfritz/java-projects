package com.soprasteria.tt231.fileconverter.XmlToCsv;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;

public class XmlToCsvConvertor {
	public static final int CONST_COUNT_ARGS = 3;
	public static final int CONST_INDEX_ARGS_INPUT_FILE_NAME = 0;
	public static final int CONST_INDEX_ARGS_INPUT_FILE_FOLDER = 1;
	public static final int CONST_INDEX_ARGS_OUTPUT_FILE_FOLDER = 2;

	@SuppressWarnings("static-access")
	public static void main(String[] args) throws ParserConfigurationException, SAXException, IOException, TransformerFactoryConfigurationError, TransformerException {
		if(args.length<CONST_COUNT_ARGS) {
			printUsage("Missing necessary parameters.");
			System.exit(-1);
		}
		String inputFileName = args[CONST_INDEX_ARGS_INPUT_FILE_NAME];
		String inputFileDirectory = args[CONST_INDEX_ARGS_INPUT_FILE_FOLDER];
		String inputFilePath = inputFileDirectory + File.separatorChar + inputFileName;
		
		String outputFileName = inputFileName.substring(0, inputFileName.lastIndexOf(".")) + ".csv";
		String outputFileDirectory = args[CONST_INDEX_ARGS_OUTPUT_FILE_FOLDER];
		String outputFilePath = outputFileDirectory + File.separatorChar + outputFileName;
		
		XMLRuleFileEnum eRMSFileType = XMLRuleFileEnum.getEnumByFileName(inputFileName);
		if(eRMSFileType==null) {
			printUsage("Data file type is not recognized:" + inputFileName);
			System.exit(-1);
		}
		String conversionRuleFile = eRMSFileType.getXMLRuleFile();
		
		File fInputFileDirectory = new File(inputFileDirectory);
		File fInputFilePath = new File(inputFilePath);
		File fOutputFileDirectory = new File(outputFileDirectory);
		File fOutputFilePath = new File(outputFilePath);
		
		if(!fInputFileDirectory.exists() || !fInputFileDirectory.isDirectory()) {
			printUsage("Invalid input folder given. <inputFileDirectory>:" + inputFileDirectory);
			System.exit(-1);
		}
		
		if(!fInputFilePath.exists()) {
			printUsage("Input file not found. <inputFileDirectory> + <inputFileName>:" + inputFilePath);
			System.exit(-1);
		}
		
		if(!fOutputFileDirectory.exists() || !fOutputFileDirectory.isDirectory()) {
			printUsage("Invalid output folder given. <outputputFileDirectory>:" + outputFileDirectory);
			System.exit(-1);
		}
		
		// Conversion start
		System.out.println("XmlToCsvConverter   ====>>>>    Converting " + inputFileName);
		
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document document = builder.parse(fInputFilePath);
		
		ClassLoader classloader = Thread.currentThread().getContextClassLoader();
		InputStream in = classloader.getSystemResourceAsStream(conversionRuleFile);
        StreamSource stylesource = new StreamSource(in);
        Transformer transformer = TransformerFactory.newInstance()
                .newTransformer(stylesource);
        Source source = new DOMSource(document);
        Result outputTarget = new StreamResult(fOutputFilePath);
        transformer.transform(source, outputTarget);
        
		System.out.println("XmlToCsvConverter   ====>>>>    Converted  " + outputFileName);
	}

	public static void printUsage(String errorMsg) {
		System.out.println("==========================================");
		System.out.println("           XmlToCsvConverter              ");
		System.out.println("==========================================");
		System.out.println("");
		System.out.println("***** ERROR: " + errorMsg);
		System.out.println("");
		System.out.println("Parameter:");
		System.out.println("    (1) <inputFileName>: The file name to be converted (XML)");
		System.out.println("    (2) <inputFileDirectory>: The folder directory of the <InputFileName>");
		System.out.println("    (3) <outputputFileDirectory>: The folder directory of the <OutputputFileName>");
		System.out.println("Usage:");
		System.out.println("   java -jar XmlToCsvConvertor.jar <inputFileName> <inputFileDirectory> <outputputFileDirectory>");
	}
}
