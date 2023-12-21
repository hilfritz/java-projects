// VmsTemplateLoader.h: interface for the VmsTemplateLoader class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSTEMPLATELOADER_H__887E9231_76F9_4EE1_B99C_CD69CE182C56__INCLUDED_)
#define AFX_VMSTEMPLATELOADER_H__887E9231_76F9_4EE1_B99C_CD69CE182C56__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include <vector>
#include "VmsTemplate.h"

class VmsTemplateLoader  
{
public:
	VmsTemplateLoader();
	virtual ~VmsTemplateLoader();
	VmsTemplate GetFromId(CString);
	VmsTemplate GetFromName(CString);
	void GetTemplateIdList(CString equipType, CStringArray& alist);
	void GetTemplateList(CString equipType, CStringArray& alist);
	void GetTemplateList(CString equipType, std::vector<CString> templateIdList, CStringArray& alist);
	virtual bool LoadTemplates();
protected:
	bool LoadTemplateContentFromFile(CString filename, CString& content);
	CStdioFile m_file;
	std::vector <VmsTemplate> m_templateTable;
	const static CString templateFile;
	bool m_bAvailable;
};

#endif // !defined(AFX_VMSTEMPLATELOADER_H__887E9231_76F9_4EE1_B99C_CD69CE182C56__INCLUDED_)
