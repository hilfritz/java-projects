// VmsTemplateLoaderDB.cpp: implementation of the VmsTemplateLoaderDB class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VmsTemplateLoaderDB.h"
#include "IWErrorLog.h"
#include "VmsTemplate.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VmsTemplateLoaderDB::VmsTemplateLoaderDB():VmsTemplateLoader()
{
}

VmsTemplateLoaderDB::~VmsTemplateLoaderDB()
{

}

bool VmsTemplateLoaderDB::LoadTemplates()
{
	try {
		::itransport::VmsTemplateSeq_var seqvar;
		CIWApp* pApp = (CIWApp *) AfxGetApp();
		CCorbaIwClient* pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		if (pCorbaClient->GetVmsTemplateConfig(seqvar)) {
			std::vector<CString> templateList;
			m_templateTable.clear();
			for (int i = 0; i < seqvar->length(); ++i) {
				CString type = (*seqvar)[i].vmsType;
				CString id = StringUtil::toString((long)((*seqvar)[i].templateId));
				CString name = (*seqvar)[i].templateDesc;
				int main_picto_width = (*seqvar)[i].mainPictoWidth;
				int main_picto_height = (*seqvar)[i].mainPictoHeight;
				CString show = (*seqvar)[i].display?"show":"hide";
				CString content = (*seqvar)[i].content;

				VmsTemplate vmsTemplate(type, id, name, main_picto_width, main_picto_height, show, content);
				m_templateTable.push_back(vmsTemplate);

				templateList.push_back(
					id + "\t" +
					name + "\t" +
					StringUtil::toString(main_picto_width) + "\t" +
					StringUtil::toString(main_picto_height));
			}

			CIWErrorLog log;
			CString sTemplateList;
			StringUtil::Join(sTemplateList, '\n', templateList);
			log.TraceFormat("VmsTemplateLoaderDB::LoadTemplates", "Template list:\n%s", sTemplateList);
		}
		else
		{
			CIWErrorLog log;
			log.Error("VmsTemplateLoaderDB::LoadTemplates()", "Failed to load templates from OIE. Trying to load from files");
			return VmsTemplateLoader::LoadTemplates();
		}

		if (m_templateTable.empty())
		{
			CIWErrorLog log;
			log.Error("VmsTemplateLoaderDB::LoadTemplates()", "No template found in DB. Trying to load from files");
			return VmsTemplateLoader::LoadTemplates();
		}
		else
		{
			m_bAvailable = true;
			return true;
		}
	}
	catch (...) {
		CIWErrorLog log;
		log.Error("VmsTemplateLoaderDB::LoadTemplates()", "Failed to load templates from OIE. Trying to load from files.");
		return VmsTemplateLoader::LoadTemplates();
	}
}
