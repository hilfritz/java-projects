// FaxHTTPManager.h: interface for the FaxHTTPManager class.
// Created: 16/08/2010
// Author: Dinh Khac Thanh
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_FAXHTTPMANAGER_H__236CD7D6_86F1_4862_BE0F_76AE14BC8703__INCLUDED_)
#define AFX_FAXHTTPMANAGER_H__236CD7D6_86F1_4862_BE0F_76AE14BC8703__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CFaxTemplateForm;
class FaxHTTPManager  
{
	public:
		//It is costly to call this constructor
		//So the recommended way is to call this only once for each form
		FaxHTTPManager(CString serverIP, CFaxTemplateForm* form);
		void SendSingleFax(CString recipient, CString faxNo, CString phoneNo);

		virtual ~FaxHTTPManager();
	private:
		//Explicitly disable default constructor
		FaxHTTPManager() {}
		void Send2Server();
		void GenerateXML(CString recipient, CString faxNo, CString phoneNo);
		void Base64Encode(CString fileName);
		void Base64Decode(CString fileName); //For debugging
		void ResetFlags()
		{
			m_xmlSet = FALSE;
		}


		CFaxTemplateForm* m_form;
		CString m_xmlContent;
		CString m_attachContent;
		CString m_serverIp;
		bool m_attSet;
		bool m_xmlSet;
};

#endif // !defined(AFX_FAXHTTPMANAGER_H__236CD7D6_86F1_4862_BE0F_76AE14BC8703__INCLUDED_)
