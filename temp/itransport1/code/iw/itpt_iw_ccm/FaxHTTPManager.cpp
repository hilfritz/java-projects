// FaxHTTPManager.cpp: implementation of the FaxHTTPManager class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "FaxHTTPManager.h"
#include "FaxTemplateForm.h"
#include "FaxPdfWriter.h"
#include "b64/encode.h"
#include "b64/decode.h"
#include "curl/curl.h"

#include <fstream>
#include <iostream>
#include <sstream>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
FaxHTTPManager::FaxHTTPManager(CString serverIP, CFaxTemplateForm* form): 
	m_serverIp(serverIP), m_attSet(FALSE), m_xmlContent(""), m_attachContent(""), 
	m_xmlSet(FALSE), m_form(form) 
{
	FaxPdfWriter writer(form);
	if (writer.Export2Pdf("content.pdf") != 0)
		throw CString("FaxHTTPManager: Cannot generate pdf file");
	Base64Encode("content.pdf");
}

FaxHTTPManager::~FaxHTTPManager()
{
	TCHAR* pFileName1 = _T("content.pdf");
	TCHAR* pFileName2 = _T("output.b64");
	try {
		CFile::Remove(pFileName1);
		CFile::Remove(pFileName2);
	}
	catch (CFileException* pEx) {
		pEx->Delete();
	}
}

/** 
 * @brief Encode a file to base64, stored in m_attachContent
 * 
 * @param filename
 * @post m_attSet = TRUE
 * @post m_attachContent stores the base64 encoded content
 */
void FaxHTTPManager::Base64Encode(CString filename)
{
	std::ifstream instream((const char *)filename, std::ios_base::in | std::ios_base::binary);
	if (!instream.is_open()) {
		throw CString("Base64Encode: Cannot open pdf input file");
	}
	std::ostringstream outstream;
	base64::encoder E;
	E.encode(instream, outstream);
	m_attachContent = outstream.str().c_str(); //Convert from stringstream -> std::string -> c style string -> CString !!! Ah, how I hate C++
	m_attSet = TRUE;
}

void FaxHTTPManager::Base64Decode(CString filename)
{
	std::ifstream instream((const char *)filename, std::ios_base::in | std::ios_base::binary);
	if (!instream.is_open())
		AfxMessageBox("Cannot open b64 input file");
	std::ofstream outstream("output2.pdf", std::ios_base::out | std::ios_base::binary);
	if (!outstream.is_open())
		AfxMessageBox("Cannot open pdf output file");
	base64::decoder D;
	D.decode(instream, outstream);
}

/** 
 * @brief Generate XML content to send over HTTP
 * @pre Pdf attachment must be generated and converted to base64 encoding
 * @post m_xmlContent contains the complete message to be sent to fax server
 * @post m_xmlSet is TRUE
 */
void FaxHTTPManager::GenerateXML(CString recipient, CString faxNo, CString phoneNo)
{
	if (m_attSet) {
		m_xmlContent  = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"; 	
		m_xmlContent += "<schedule_fax>\n";

		m_xmlContent += "  <sender> \n";
		m_xmlContent += "    <name>" + m_form->m_Sender + "</name> \n";
		m_xmlContent += "    <organization>Land Transport Authority, ITS Centre</organization> \n";
		m_xmlContent += "    <phone_number></phone_number> \n";
		m_xmlContent += "    <fax_number>" + m_form->m_SenderNo + "</fax_number> \n";
		m_xmlContent += "    <email_address></email_address> \n";
		m_xmlContent += "  </sender> \n";

		m_xmlContent += "  <recipient> \n";
		m_xmlContent += "    <name>" + recipient + "</name> \n";
		m_xmlContent += "    <organization></organization> \n";
		m_xmlContent += "    <fax_number>" + faxNo + "</fax_number> \n";
		m_xmlContent += "    <phone_number>" + phoneNo + "</phone_number> \n";
		m_xmlContent += "  </recipient> \n";

		m_xmlContent += "  <attachment> \n";
		m_xmlContent += "    <location>inline</location> \n";
		m_xmlContent += "    <name>content.pdf</name> \n";
		m_xmlContent += "    <content_type>application/pdf</content_type> \n";
		m_xmlContent += "    <content_transfer_encoding>base64</content_transfer_encoding> \n";
		m_xmlContent += "    <content>" + m_attachContent + "</content> \n";
		m_xmlContent += "  </attachment> \n";

		m_xmlContent += "  <max_tries>3</max_tries> \n";
		m_xmlContent += "  <priority>3</priority> \n";
		m_xmlContent += "  <try_interval>30</try_interval> \n";
		m_xmlContent += "  <receipt>failure</receipt> \n";
		m_xmlContent += "  <receipt_attachment>none</receipt_attachment> \n";

		m_xmlContent += "</schedule_fax> \n";
		m_xmlSet      = TRUE;
	}
	else
		throw CString("Generate XML: attachment not set");
}

size_t fax_write_data(void *ptr, size_t size, size_t nmemb, FILE *stream)
{
	const char* filename = "output";
	static FILE* outfile;
	outfile = fopen(filename, "w");
	if (outfile == NULL)
		return -1;
	return fwrite(ptr, size, nmemb, outfile);
}

/** 
 * @brief Send the fax entry to server
 * @pre Fax content in xml must be created
 */
void FaxHTTPManager::Send2Server()
{
	if (!m_xmlSet)
	{
		throw CString("Send2Server: XML content not set");
	}
	else
	{
		CString url = "http://" + m_serverIp + "/ffws/v1/ofax";
		CURL *curl_handle;
		CURLcode res;

		//Init
		curl_handle = curl_easy_init();
		if(curl_handle) {
			curl_easy_setopt(curl_handle, CURLOPT_URL, url);
			curl_easy_setopt(curl_handle, CURLOPT_USERPWD, "test:steria");
#ifdef __DEBUG
			//Add proxy (Fiddler) for debugging purpose
			curl_easy_setopt(curl_handle, CURLOPT_PROXY, "127.0.0.1:8888");
			curl_easy_setopt(curl_handle, CURLOPT_WRITEFUNCTION, fax_write_data);
#endif
			char * curl_error_buffer = new char[CURL_ERROR_SIZE];
			curl_easy_setopt(curl_handle, CURLOPT_ERRORBUFFER, curl_error_buffer); 

			//Header
			struct curl_slist * headers = NULL;
			headers = curl_slist_append(headers, "Content-Type: application/xml");
			curl_easy_setopt(curl_handle, CURLOPT_HTTPHEADER, headers);

			//Content
			curl_easy_setopt(curl_handle, CURLOPT_POSTFIELDS,  m_xmlContent);

			//Send out
			res = curl_easy_perform(curl_handle);

			if (res != 0)
				AfxMessageBox(CString(curl_error_buffer));

			//Cleanup
			delete[] curl_error_buffer;
			curl_slist_free_all(headers);
			curl_easy_cleanup(curl_handle);
		}
		else
			throw CString("Send2Server: Cannot init Curl");
	}
}

void FaxHTTPManager::SendSingleFax(CString recipient, CString faxNo, CString phoneNo)
{
	try {
		GenerateXML(recipient, faxNo, phoneNo);
		Send2Server();
	}
	catch (CString ex)
	{
		AfxMessageBox(ex);
	}
	ResetFlags();
}
