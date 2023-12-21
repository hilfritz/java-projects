// VmsTemplateLoader.cpp: implementation of the VmsTemplateLoader class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include <vector>
#include "VmsTemplateLoader.h"
#include "StringUtil.h"
#include "VmsTemplate.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

const CString VmsTemplateLoader::templateFile = "template_table.csv";

static CIWErrorLog log;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VmsTemplateLoader::VmsTemplateLoader() : m_bAvailable(false)
{
}

VmsTemplateLoader::~VmsTemplateLoader()
{
	m_templateTable.clear();
}

bool VmsTemplateLoader::LoadTemplates()
{
	CIWErrorLog log;
	log.Message("VmsTemplateLoader::LoadTemplates", "start.");
	if (!m_file.Open(templateFile, CFile::modeRead | CFile::typeText)) {
		AfxMessageBox("Failed to load EA templates");
		log.Error("VmsTemplateLoader::LoadTemplates()", "Failed to load " + templateFile);
		return false;
	}
	CString textLine;
	
	//Skip the header
	if (!m_file.ReadString(textLine))
	{
		log.Error("VmsTemplateLoader::LoadTemplates()", "Failed to load header from template table file");
		return false;
	}

	m_templateTable.clear();
	while (m_file.ReadString(textLine))
	{
		CStringArray templateTokens;
		StringUtil::Split(textLine, ',', templateTokens);
		if (templateTokens.GetSize() == 7)
		{
			CString content = "";
			LoadTemplateContentFromFile(templateTokens[3], content);
			VmsTemplate vmsTemplate(templateTokens[0], templateTokens[1],
					templateTokens[2],
					strtol(templateTokens[4], NULL, 10),
				   	strtol(templateTokens[5], NULL, 10),
					templateTokens[6], content);
			m_templateTable.push_back(vmsTemplate);
		}
		else
			continue;
	}	
	m_file.Close();
	log.Message("VmsTemplateLoader::LoadTemplates", "end.");
	return true;
}

bool VmsTemplateLoader::LoadTemplateContentFromFile(CString filename, CString& content)
{
	content = "";
	CStdioFile file;
	if (!file.Open(filename, CFile::modeRead | CFile::typeText)) {
		log.Error("VmsTemplateLoader::LoadTemplateContentFromFile()", "Failed to load " + filename);
		m_bAvailable = false;
		return false;
	}
	CString textLine;

	while (file.ReadString(textLine))
	{
		content += textLine;
	}
	file.Close();
	m_bAvailable = true;
	return true;
}

VmsTemplate VmsTemplateLoader::GetFromId(CString _id)
{
	if (!m_bAvailable)
		return VmsTemplate("", "", "", 0, 0, "", "");
	std::vector<VmsTemplate>::const_iterator it;
	for (it = m_templateTable.begin(); it != m_templateTable.end(); ++ it)
		if ((*it).id == _id)
			return (*it);
	return VmsTemplate("", "", "", 0, 0, "", "");
}

VmsTemplate VmsTemplateLoader::GetFromName(CString _name)
{
	if (!m_bAvailable)
		return VmsTemplate("", "", "", 0, 0, "", "");
	std::vector<VmsTemplate>::const_iterator it;
	for (it = m_templateTable.begin(); it != m_templateTable.end(); ++ it)
		if ((*it).name == _name)
			return (*it);
	return VmsTemplate("", "", "", 0, 0, "", "");
}

void VmsTemplateLoader::GetTemplateIdList(CString equipType, CStringArray& alist)
{
	alist.RemoveAll();
	if (!m_bAvailable) {
		AfxMessageBox("Failed to load template list");
		return;
	}
	
	CString msg;
	CStringArray msgList;
	std::vector<VmsTemplate>::const_iterator it;
	for (it = m_templateTable.begin(); it != m_templateTable.end(); ++ it){
		if (((*it).type == equipType) && ((*it).show == "show")){
			alist.Add((*it).id);
			msg.Format("Id - [%s], Name - [%s]", (*it).id, (*it).name);
			msgList.Add(msg);
		}
	}
	
	if(msgList.GetSize() <= 0){
		log.Trace("VmsTemplateLoader::GetTemplateIdList", "Empty template list.");
	}else{
		CString message;
		StringUtil::Join(message, '\n', msgList);
		log.TraceFormat("VmsTemplateLoader::GetTemplateIdList", "\n%s", message);
	}
	
	return;
}

void VmsTemplateLoader::GetTemplateList(CString equipType, CStringArray& alist)
{
	alist.RemoveAll();
	if (!m_bAvailable) {
		AfxMessageBox("Failed to load template list");
		return;
	}
	
	CString msg;
	CStringArray msgList;
	std::vector<VmsTemplate>::const_iterator it;
	for (it = m_templateTable.begin(); it != m_templateTable.end(); ++ it){
		if (((*it).type == equipType) && ((*it).show == "show")){
			alist.Add((*it).name);
			msg.Format("Id - [%s], Name - [%s]", (*it).id, (*it).name);
			msgList.Add(msg);
		}
	}

	if(msgList.GetSize() <= 0){
		log.Trace("VmsTemplateLoader::GetTemplateList(CString, CStringArray&)", "Empty template list.");
	}else{
		CString message;
		StringUtil::Join(message, '\n', msgList);
		log.TraceFormat("VmsTemplateLoader::GetTemplateList(CString, CStringArray&)", "\n%s", message);
	}

	return;
}

void VmsTemplateLoader::GetTemplateList(CString equipType, std::vector<CString> templateIdList, CStringArray& alist)
{
	alist.RemoveAll();
	if (!m_bAvailable) {
		AfxMessageBox("Failed to load template list");
		return;
	}

	CString msg;
	CStringArray msgList;
	std::vector<VmsTemplate>::const_iterator it;
	std::vector<CString>::const_iterator idIt;
	for (it = m_templateTable.begin(); it != m_templateTable.end(); ++ it){
		if (((*it).type == equipType) && ((*it).show == "show")){
			for(idIt = templateIdList.begin(); idIt != templateIdList.end(); ++ idIt){
				if((*it).id.CompareNoCase(*idIt) == 0){
					alist.Add((*it).name);
					msg.Format("Id - [%s], Name - [%s]", (*it).id, (*it).name);
					msgList.Add(msg);
					break;
				}
			}
		}
	}

	if(msgList.GetSize() <= 0){
		log.Trace("VmsTemplateLoader::GetTemplateList(CString, std::vector<CString>, CStringArray&)", "Empty template list.");
	}else{
		CString message;
		StringUtil::Join(message, '\n', msgList);
		log.TraceFormat("VmsTemplateLoader::GetTemplateList(CString, std::vector<CString>, CStringArray&)", "\n%s", message);
	}

	return;
}
