#include "stdafx.h"
#include <cstdlib>
#include <vector>
#include "VmsContainer.h"
#include "StringUtil.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "IWErrorLog.h"
#include "VmsViewerCtrl.h"

using namespace vms;

VmsContainer::VmsContainer(VmsViewerCtrl* parent) : m_offsetx(0), m_offsety(0), m_currentPageNo(1), m_parent(parent)
{
	m_vmsPageList.clear();
}

VmsContainer::~VmsContainer()
{
	if (!m_vmsPageList.empty()) {
		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
			delete (*it);
		m_vmsPageList.clear();
	}
}

/** 
 * @brief Factory method to dynamically create VmsContainer from an encodedStr. 
 * The caller is responsible for deleting the resource.
 * 
 * @param encodedStr Source encoded string 
 * 
 * @return pointer to a newly created VmsContainer
 *
 * */
VmsContainer* VmsContainer::createFromString(VmsViewerCtrl* parent, const CString& encodedStr, bool padPage)
{
	//CIWErrorLog log;
	//log.Trace("VmsContainer::createFromString", "MsgString - [%s]", encodedStr);

	CStringArray fieldTokens;
	StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);

	if (4 != fieldTokens.GetSize()) {
		CString out;
		out = "The encoded string must contains 4 fields: ";
		out += encodedStr;
		CIWErrorLog log;
		log.Error("VmsContainer::createFromString()", out);
		//AfxMessageBox(out);
		return NULL;
	}
	else
	{
		int i = 0;
		//Template field
		CString templateField = fieldTokens.GetAt(i++);
		CStringArray templateTokens;
		int noTemplatePage = StringUtil::Split(templateField, getPageDelimiter(), templateTokens);

		//Pic Code field
		CString picCodeField = fieldTokens.GetAt(i++);
		CStringArray picCodeTokens;
		int noPicCodePage = StringUtil::Split(picCodeField, getPageDelimiter(), picCodeTokens);

		//Color Code field
		CString colorCodeField = fieldTokens.GetAt(i++);
		CStringArray colorCodeTokens;
		int noColorCodePage = StringUtil::Split(colorCodeField, getPageDelimiter(), colorCodeTokens);

		//Text Code field
		CString textCodeField = fieldTokens.GetAt(i++);
		CStringArray textCodeTokens;
		int noTextCodePage = StringUtil::Split(textCodeField, getPageDelimiter(), textCodeTokens);

		if ((noTemplatePage == noPicCodePage) &&
				(noPicCodePage == noColorCodePage) &&
				(noColorCodePage == noTextCodePage))
		{
			VmsContainer* container = new VmsContainer(parent);

			//Page by page
			for(int i = 0; i < noTemplatePage; i += 1)
			{
				try {
					int j;
					VmsPage* page = new VmsPage(container);
					//Set template id and load template
					page->setTemplateId(templateTokens.GetAt(i));
					page->LoadTemplate();

					//Set pics
					CString picListStr = picCodeTokens.GetAt(i);
					CStringArray picList; 
					StringUtil::Split(picListStr, getLineDelimiter(), picList);
					for (j = 0; j < picList.GetSize(); ++j) {
						int picCode = strtol(picList.GetAt(j), NULL, 10);
						if (picCode != 0)
							page->setPicCode(j, picCode);
						else
							page->setPicCode(j, -1);
					}

					//Get colors
					CString colorListStr = colorCodeTokens.GetAt(i);
					CStringArray colorList;
					StringUtil::Split(colorListStr, getLineDelimiter(), colorList);

					//Get text
					CString textListStr = textCodeTokens.GetAt(i);
					CStringArray textList;
					StringUtil::Split(textListStr, getLineDelimiter(), textList);

					//Set text and color
					if (colorList.GetSize() == textList.GetSize())
						for (j = 0; j < textList.GetSize(); ++j) {
							page->setTextLine(j, textList.GetAt(j));
							//if (colorList.GetAt(j).GetLength() == 1)
							//page->setColorCode(j, strtol(colorList.GetAt(j), NULL, 10));
							//else {
							page->setColorString(j, colorList.GetAt(j));
							//}
						}
					else {
						CString out;
						out = "VmsContainer::createFromString() - Number of text and color fields do not match: ";
						out += encodedStr;
						//AfxMessageBox(out);
						CIWErrorLog log;
						log.Error("VmsContainer::createFromString()", out);
					}

					page->setContent();
					page->setEnable(TRUE);
					container->addPage(page);
				}
				catch (VmsException& ex)
				{
					CIWErrorLog log;
					log.Error("VmsContainer::createFromString()", "Failed to add page to vms viewer control: " + ex.getMessage());
				}
			}

			if (padPage)
			{
				//Add empty page(s) to ensure container has NoOfPage size
				//If not enabled, these page are not exported when client calls 
				//getStringContent()
				if (container->getSize() < NoOfPage) {
					int orinSize = container->getSize();
					int addition = NoOfPage - orinSize;
					for (i = 0; i < addition; ++i)	{
						container->addPageFromString(getDefaultRVMSPage(), FALSE); //initially disabled
					}
				}
			}
			return container;
		}
		else {
			//AfxMessageBox("VmsContainer::createFromString() - Number of tokens in each field mismatches");
			CIWErrorLog log;
			log.Error("VmsContainer::createFromString()", 
					"No of page: \ntemplate = " + 
					StringUtil::toString(noTemplatePage) +
					"\npic code = " + 
					StringUtil::toString(noPicCodePage) +
					"\ncolor code = " + 
					StringUtil::toString(noColorCodePage) +
					"\ntext code = " + 
					StringUtil::toString(noTextCodePage)
					);
			return NULL;
		}
	}
}

VmsContainer* VmsContainer::createFromStringEmas(VmsViewerCtrl* parent, const CString& encodedStr, CString defaultPage, bool padPage, bool export)
{
	//CIWErrorLog log;
	//log.Trace("VmsContainer::createFromStringEmas", "start. MsgString - [%s], PadPage - [%s], Export - [%s]", encodedStr, StringUtil::toString(padPage), StringUtil::toString(export));

	CStringArray fieldTokens;
	StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);

	if (5 != fieldTokens.GetSize()) {
		CString out;
		out = "The encoded string must contains 5 fields: ";
		out += encodedStr;
		CIWErrorLog log;
		log.Error("VmsContainer::createFromStringEmas()", out);
		//AfxMessageBox(out);
		return NULL;
	}
	else
	{
		int i = 0;
		//Template field
		CString templateField = fieldTokens.GetAt(i++);
		CStringArray templateTokens;
		int noTemplatePage = StringUtil::Split(templateField, getPageDelimiter(), templateTokens);

		//Toggle duration field
		CString toggleDurationField = fieldTokens.GetAt(i++);
		CStringArray toggleDurationTokens;
		int noToggleDurationPage = StringUtil::Split(toggleDurationField, getPageDelimiter(), toggleDurationTokens);

		//Pic Code field
		CString picCodeField = fieldTokens.GetAt(i++);
		CStringArray picCodeTokens;
		int noPicCodePage = StringUtil::Split(picCodeField, getPageDelimiter(), picCodeTokens);

		//Color Code field
		CString colorCodeField = fieldTokens.GetAt(i++);
		CStringArray colorCodeTokens;
		int noColorCodePage = StringUtil::Split(colorCodeField, getPageDelimiter(), colorCodeTokens);

		//Text Code field
		CString textCodeField = fieldTokens.GetAt(i++);
		CStringArray textCodeTokens;
		int noTextCodePage = StringUtil::Split(textCodeField, getPageDelimiter(), textCodeTokens);

		if ((noTemplatePage == noToggleDurationPage) &&
				(noToggleDurationPage == noPicCodePage) &&
				(noPicCodePage == noColorCodePage) &&
				(noColorCodePage == noTextCodePage))
		{
			VmsContainer* container = new VmsContainer(parent);

			//Page by page
			for(int i = 0; i < noTemplatePage; i += 1)
			{
				try {
					int j;
					VmsPage* page = new VmsPage(container);
					//Set template id and load template
					page->setTemplateId(templateTokens.GetAt(i));
					page->LoadTemplate();
					if (export)
					{
						page->setExportScale();
					}
					else
					{
						page->setPaintScale();
					}

					//Set pics
					CString picListStr = picCodeTokens.GetAt(i);
					CStringArray picList; 
					StringUtil::Split(picListStr, getLineDelimiter(), picList);
					for (j = 0; j < picList.GetSize(); ++j) {
						int picCode = strtol(picList.GetAt(j), NULL, 10);
						if (picCode != 0)
							page->setPicCode(j, picCode);
						else
							page->setPicCode(j, -1);
					}

					//Get colors
					CString colorListStr = colorCodeTokens.GetAt(i);
					CStringArray colorList;
					StringUtil::Split(colorListStr, getLineDelimiter(), colorList);

					//Get text
					CString textListStr = textCodeTokens.GetAt(i);
					CStringArray textList;
					StringUtil::Split(textListStr, getLineDelimiter(), textList);

					//Set text and color
					if (colorList.GetSize() == textList.GetSize())
						for (j = 0; j < textList.GetSize(); ++j) {
							page->setTextLine(j, textList.GetAt(j));
							//if (colorList.GetAt(j).GetLength() == 1)
							//page->setColorCode(j, strtol(colorList.GetAt(j), NULL, 10));
							//else {
							page->setColorString(j, colorList.GetAt(j));
							//}
						}
					else {
						CString out;
						out = "VmsContainer::createFromStringEmas() - Number of text and color fields do not match: ";
						out += encodedStr;
						//AfxMessageBox(out);
						CIWErrorLog log;
						log.Error("VmsContainer::createFromStringEmas()", out);
					}

					page->setContent();
					page->setEnable(TRUE);
					container->addPage(page);
				}
				catch (VmsException& ex)
				{
					CIWErrorLog log;
					log.Error("VmsContainer::createFromStringEmas()", "Failed to add page to vms viewer control: " + ex.getMessage());
				}
			}

			// log.Trace("VmsContainer::createFromStringEmas", "PadPage - [%s], DefaultPage - [%s], PageCount - [%d]", StringUtil::toString(padPage), defaultPage, container->getSize());
			if (padPage)
			{
				//Add empty page(s) to ensure container has NoOfPage size
				//If not enabled, these page are not exported when client calls 
				//getStringContent()
				if (container->getSize() < NoOfPage) {
					int orinSize = container->getSize();
					int addition = NoOfPage - orinSize;
					for (i = 0; i < addition; ++i)	{
						container->addPageFromStringEmas(defaultPage, FALSE, export); //initially disabled
					}
				}
			}

			// log.Trace("VmsContainer::createFromStringEmas", "end.");
			return container;
		}
		else {
			//AfxMessageBox("VmsContainer::createFromStringEmas() - Number of tokens in each field mismatches");
			CIWErrorLog log;
			log.Error("VmsContainer::createFromStringEmas()", 
					"No of page: \ntemplate = " + 
					StringUtil::toString(noTemplatePage) +
					"\ntoggle duration = " + 
					StringUtil::toString(noToggleDurationPage) +
					"\npic code = " + 
					StringUtil::toString(noPicCodePage) +
					"\ncolor code = " + 
					StringUtil::toString(noColorCodePage) +
					"\ntext code = " + 
					StringUtil::toString(noTextCodePage)
					);
			return NULL;
		}
	}
}

VmsContainer* VmsContainer::createFromStringSGT(VmsViewerCtrl* parent, const CString& encodedStr, bool export)
{
	CIWErrorLog log;
	CString sMsg;
	sMsg.Format("start. MsgString - [%s], Export - [%s]", encodedStr, StringUtil::toString(export));
	log.Trace("VmsContainer::createFromStringSGT", sMsg);

	CStringArray fieldTokens;
	StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);

	if (4 != fieldTokens.GetSize()) {
		CString out;
		out = "The encoded string must contains 4 fields: ";
		out += encodedStr;
		CIWErrorLog log;
		log.Error("VmsContainer::createFromStringSGT()", out);
		return NULL;
	}
	else
	{
		int i = 0;
		//Template field
		CString templateField = fieldTokens.GetAt(i++);
		CStringArray templateTokens;
		int noTemplatePage = StringUtil::Split(templateField, getPageDelimiter(), templateTokens);

		log.TraceFormat("VmsContainer::createFromStringSGT", "Number of pages-%d", noTemplatePage);

// 		//Toggle duration field
// 		CString toggleDurationField = fieldTokens.GetAt(i++);
// 		CStringArray toggleDurationTokens;
// 		int noToggleDurationPage = StringUtil::Split(toggleDurationField, getPageDelimiter(), toggleDurationTokens);

		//Pic Code field
		CString picCodeField = fieldTokens.GetAt(i++);
		CStringArray picCodeTokens;
		int noPicCodePage = StringUtil::Split(picCodeField, vms::getPageDelimiter(), picCodeTokens);

		//Color Code field
		CString colorCodeField = fieldTokens.GetAt(i++);
		CStringArray colorCodeTokens;
		int noColorCodePage = StringUtil::Split(colorCodeField, vms::getPageDelimiter(), colorCodeTokens);

		//Text Code field
		CString textCodeField = fieldTokens.GetAt(i++);
		CStringArray textCodeTokens;
		int noTextCodePage = StringUtil::Split(textCodeField, vms::getPageDelimiter(), textCodeTokens);

		if ((noPicCodePage == noColorCodePage) &&
				(noColorCodePage == noTextCodePage))
		{
			VmsContainer* container = new VmsContainer(parent);

			//Page by page
			for(int i = 0; i < noTemplatePage; i += 1)
			{
				try {
					int j;
					VmsPage* page = new VmsPage(container);
					//Set template id and load template
					page->setTemplateId(templateTokens.GetAt(i));
					page->LoadTemplate();
					if (export)
					{
						page->setExportScale();
					}
					else
					{
						page->setPaintScale();
					}

					//Set pics
					CString picListStr = picCodeTokens.GetAt(i);
					CStringArray picList; 
					StringUtil::Split(picListStr, getLineDelimiter(), picList);
					for (j = 0; j < picList.GetSize(); ++j) {
						int picCode = strtol(picList.GetAt(j), NULL, 10);
						if (picCode != 0)
							page->setPicCode(j, picCode);
						else
							page->setPicCode(j, -1);
					}

					//Get colors
					CString colorListStr = colorCodeTokens.GetAt(i);
					CStringArray colorList;
					StringUtil::Split(colorListStr, getLineDelimiter(), colorList);

					//Get text
					CString textListStr = textCodeTokens.GetAt(i);
					CStringArray textList;
					StringUtil::Split(textListStr, getLineDelimiter(), textList);

					//Set text and color
					if (colorList.GetSize() == textList.GetSize())
						for (j = 0; j < textList.GetSize(); ++j) {
							page->setTextLine(j, textList.GetAt(j));
							//if (colorList.GetAt(j).GetLength() == 1)
							//page->setColorCode(j, strtol(colorList.GetAt(j), NULL, 10));
							//else {
							page->setColorString(j, colorList.GetAt(j));
							//}
						}
					else {
						CString out;
						out = "VmsContainer::createFromStringSGT() - Number of text and color fields do not match: ";
						out += encodedStr;
						//AfxMessageBox(out);
						CIWErrorLog log;
						log.Error("VmsContainer::createFromStringSGT()", out);
					}

					page->setContent();
					page->setEnable(TRUE);
					container->addPage(page);
				}
				catch (VmsException& ex)
				{
					CIWErrorLog log;
					log.Error("VmsContainer::createFromStringSGT()", "Failed to add page to vms viewer control: " + ex.getMessage());
				}
			}

// 			// log.Trace("VmsContainer::createFromStringSGT", "PadPage - [%s], DefaultPage - [%s], PageCount - [%d]", StringUtil::toString(padPage), defaultPage, container->getSize());
// 			if (padPage)
// 			{
// 				//Add empty page(s) to ensure container has NoOfPage size
// 				//If not enabled, these page are not exported when client calls 
// 				//getStringContent()
// 				if (container->getSize() < NoOfPage) {
// 					int orinSize = container->getSize();
// 					int addition = NoOfPage - orinSize;
// 					for (i = 0; i < addition; ++i)	{
// 						container->addPageFromStringSGT(defaultPage, FALSE, export); //initially disabled
// 					}
// 				}
// 			}

			// log.Trace("VmsContainer::createFromStringSGT", "end.");
			return container;
		}
		else {
			//AfxMessageBox("VmsContainer::createFromStringSGT() - Number of tokens in each field mismatches");
			CIWErrorLog log;
			log.Error("VmsContainer::createFromStringSGT()", 
					"No of page: \ntemplate = " + 
					StringUtil::toString(noTemplatePage) +
					"\npic code = " + 
					StringUtil::toString(noPicCodePage) +
					"\ncolor code = " + 
					StringUtil::toString(noColorCodePage) +
					"\ntext code = " + 
					StringUtil::toString(noTextCodePage)
					);
			return NULL;
		}
	}
}

int VmsContainer::setPageFromString(VmsPage* page, CString encodedStr)
{
	CIWErrorLog log;
	log.TraceFormat("VmsContainer::setPageFromString", "MsgString - [%s]", encodedStr);

	CStringArray fieldTokens;
	StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);

	if (4 != fieldTokens.GetSize()) {
		//AfxMessageBox("VmsContainer::setPageFromString() - Cannot decode the page's encoded string");
		CIWErrorLog log;
		log.Error("VmsContainer::createFromString()", "Cannot decode the page's encoded string");
		return -1;
	}
	else
	{
		try {
			int i = 0;
			CString templateId = fieldTokens.GetAt(i++);
			CString picCodes = fieldTokens.GetAt(i++);
			CString colorCodes = fieldTokens.GetAt(i++);
			CString textLines = fieldTokens.GetAt(i++);

			//Set template id and load template
			page->setTemplateId(templateId);
			page->LoadTemplate();

			//Set pics
			CStringArray picList; 
			StringUtil::Split(picCodes, getLineDelimiter(), picList);
			int j;
			for (j = 0; j < picList.GetSize(); ++j) {
				int picCode = strtol(picList.GetAt(j), NULL, 10);
				if (picCode != 0)
					page->setPicCode(j, picCode);
				else
					page->setPicCode(j, -1);
			}
			//Get colors
			CStringArray colorList;
			StringUtil::Split(colorCodes, getLineDelimiter(), colorList);

			//Get text
			CStringArray textList;
			StringUtil::Split(textLines, getLineDelimiter(), textList);

			//Set text and color
			if (colorList.GetSize() == textList.GetSize())
			{
				for (j = 0; j < textList.GetSize(); ++j) {
					page->setTextLine(j, textList.GetAt(j));
					if (colorList.GetAt(j).GetLength() == 1)
						page->setColorCode(j, strtol(colorList.GetAt(j), NULL, 10));
					else 
					{
						page->setColorString(j, colorList.GetAt(j));
					}
				}
			}
			else
			{
				//AfxMessageBox("Number of text and color fields do not match!");
				CIWErrorLog log;
				log.Error("VmsContainer::setPageFromString()", "Number of text and color fields do not match!");
			}

			page->setContent();
			page->setEnable(TRUE);
		}
		catch (...) {
			//AfxMessageBox("Failed to add page to this vms");
			CIWErrorLog log;
			log.Error("VmsContainer::setPageFromString()", "Failed to add page to this vms");
			return -1;
		}
	}
	return 0;
}

int VmsContainer::setPageFromStringSGT(VmsPage* page, CString encodedStr, bool export)
{
	CIWErrorLog log;
	log.TraceFormat("VmsContainer::setPageFromStringSGT", "start. MsgString - [%s]", encodedStr);
	
	CStringArray fieldTokens;
	StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
	
	if (4 != fieldTokens.GetSize()) {
		//AfxMessageBox("VmsContainer::setPageFromString() - Cannot decode the page's encoded string");
		CIWErrorLog log;
		log.Error("VmsContainer::setPageFromStringSGT()", "Cannot decode the page's encoded string");
		return -1;
	}
	else
	{
		try {
			int i = 0;
			CString templateId = fieldTokens.GetAt(i++);
			CString picCodes = fieldTokens.GetAt(i++);
			CString colorCodes = fieldTokens.GetAt(i++);
			CString textLines = fieldTokens.GetAt(i++);
			
			//Set template id and load template
			page->setTemplateId(templateId);
			page->LoadTemplate();
			if (export)
			{
				page->setExportScale();
			}
			else
			{
				page->setPaintScale();
			}
			
			//Set pics
			CStringArray picList; 
			StringUtil::Split(picCodes, getLineDelimiter(), picList);
			int j;
			for (j = 0; j < picList.GetSize(); ++j) {
				int picCode = strtol(picList.GetAt(j), NULL, 10);
				if (picCode != 0)
					page->setPicCode(j, picCode);
				else
					page->setPicCode(j, -1);
			}
			//Get colors
			CStringArray colorList;
			StringUtil::Split(colorCodes, getLineDelimiter(), colorList);
			
			//Get text
			CStringArray textList;
			StringUtil::Split(textLines, getLineDelimiter(), textList);
			
			//Set text and color
			if (colorList.GetSize() == textList.GetSize())
			{
				for (j = 0; j < textList.GetSize(); ++j) {
					page->setTextLine(j, textList.GetAt(j));
					if (colorList.GetAt(j).GetLength() == 1)
						page->setColorCode(j, strtol(colorList.GetAt(j), NULL, 10));
					else 
					{
						page->setColorString(j, colorList.GetAt(j));
					}
				}
			}
			else
			{
				//AfxMessageBox("Number of text and color fields do not match!");
				CIWErrorLog log;
				log.Error("VmsContainer::setPageFromStringSGT()", "Number of text and color fields do not match!");
			}
			
			page->setContent();
			page->setEnable(TRUE);
		}
		catch (...) {
			//AfxMessageBox("Failed to add page to this vms");
			CIWErrorLog log;
			log.Error("VmsContainer::setPageFromStringSGT()", "Failed to add page to this vms");
			return -1;
		}
	}
	
	log.Trace("VmsContainer::setPageFromStringSGT", "end.");
	return 0;
}

int VmsContainer::setPageFromStringEmas(VmsPage* page, CString encodedStr, bool export)
{
	CIWErrorLog log;
	log.TraceFormat("VmsContainer::setPageFromStringEmas", "start. MsgString - [%s]", encodedStr);
	
	CStringArray fieldTokens;
	StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
	
	if (5 != fieldTokens.GetSize()) {
		//AfxMessageBox("VmsContainer::setPageFromString() - Cannot decode the page's encoded string");
		CIWErrorLog log;
		log.Error("VmsContainer::setPageFromStringEmas()", "Cannot decode the page's encoded string");
		return -1;
	}
	else
	{
		try {
			int i = 0;
			CString templateId = fieldTokens.GetAt(i++);
			CString toggleDuration = fieldTokens.GetAt(i++);
			CString picCodes = fieldTokens.GetAt(i++);
			CString colorCodes = fieldTokens.GetAt(i++);
			CString textLines = fieldTokens.GetAt(i++);
			
			//Set template id and load template
			page->setTemplateId(templateId);
			page->LoadTemplate();
			if (export)
			{
				page->setExportScale();
			}
			else
			{
				page->setPaintScale();
			}
			
			//Set pics
			CStringArray picList; 
			StringUtil::Split(picCodes, getLineDelimiter(), picList);
			int j;
			for (j = 0; j < picList.GetSize(); ++j) {
				int picCode = strtol(picList.GetAt(j), NULL, 10);
				if (picCode != 0)
					page->setPicCode(j, picCode);
				else
					page->setPicCode(j, -1);
			}
			//Get colors
			CStringArray colorList;
			StringUtil::Split(colorCodes, getLineDelimiter(), colorList);
			
			//Get text
			CStringArray textList;
			StringUtil::Split(textLines, getLineDelimiter(), textList);
			
			//Set text and color
			if (colorList.GetSize() == textList.GetSize())
			{
				for (j = 0; j < textList.GetSize(); ++j) {
					page->setTextLine(j, textList.GetAt(j));
					if (colorList.GetAt(j).GetLength() == 1)
						page->setColorCode(j, strtol(colorList.GetAt(j), NULL, 10));
					else 
					{
						page->setColorString(j, colorList.GetAt(j));
					}
				}
			}
			else
			{
				//AfxMessageBox("Number of text and color fields do not match!");
				CIWErrorLog log;
				log.Error("VmsContainer::setPageFromStringEmas()", "Number of text and color fields do not match!");
			}
			
			page->setContent();
			page->setEnable(TRUE);
		}
		catch (...) {
			//AfxMessageBox("Failed to add page to this vms");
			CIWErrorLog log;
			log.Error("VmsContainer::setPageFromStringEmas()", "Failed to add page to this vms");
			return -1;
		}
	}

	log.Trace("VmsContainer::setPageFromStringEmas", "end.");
	return 0;
}

void VmsContainer::addPageFromString(CString encodedStr, BOOL enable)
{
	try{
		//Create a new page
		VmsPage* page = new VmsPage(this);
		if (setPageFromString(page, encodedStr) == 0) {
			page->setEnable(enable);
			this->addPage(page);
		}
		else {
			delete page;
			throw VmsException("VmsContainer::addPageFromString() - Failed to set content from string");
		}
	}
	catch (VmsException& ex) {
		//AfxMessageBox(ex.getMessage());
		CIWErrorLog log;
		log.Error("", ex.getMessage());
		return;
	}
	catch (...) {
		AfxMessageBox("VmsContainer::addPageFromString() - Unknown error: Failed to add page to this vms");
		return;
	}
}

void VmsContainer::addPageFromStringEmas(CString encodedStr, BOOL enable, bool export)
{
	CIWErrorLog log;
	log.TraceFormat("VmsContainer::addPageFromStringEmas", "MsgString - [%s], Enable - [%d], Export - [%s]", encodedStr, enable, StringUtil::toString(export));

	try{
		//Create a new page
		VmsPage* page = new VmsPage(this);
		if (setPageFromStringEmas(page, encodedStr, export) == 0) {
			page->setEnable(enable);
			this->addPage(page);
		}
		else {
			delete page;
			throw VmsException("VmsContainer::addPageFromStringEmas() - Failed to set content from string");
		}
	}
	catch (VmsException& ex) {
		//AfxMessageBox(ex.getMessage());
		CIWErrorLog log;
		log.Error("", ex.getMessage());
		return;
	}
	catch (...) {
		AfxMessageBox("VmsContainer::addPageFromString() - Unknown error: Failed to add page to this vms");
		return;
	}
}

void VmsContainer::addPageFromStringSGT(CString encodedStr, BOOL enable, bool export)
{
	CIWErrorLog log;
	log.TraceFormat("VmsContainer::addPageFromStringSGT", "MsgString - [%s], Enable - [%d], Export - [%s]", encodedStr, enable, StringUtil::toString(export));
	
	try{
		//Create a new page
		VmsPage* page = new VmsPage(this);
		if (setPageFromStringSGT(page, encodedStr, export) == 0) {
			page->setEnable(enable);
			this->addPage(page);
		}
		else {
			delete page;
			throw VmsException("VmsContainer::addPageFromStringSGT() - Failed to set content from string");
		}
	}
	catch (VmsException& ex) {
		//AfxMessageBox(ex.getMessage());
		CIWErrorLog log;
		log.Error("", ex.getMessage());
		return;
	}
	catch (...) {
		AfxMessageBox("VmsContainer::addPageFromStringSGT() - Unknown error: Failed to add page to this vms");
		return;
	}
}

void VmsContainer::DrawCurrentPage(Graphics& graphics, float down_scale, int x, int y) const
{
	VmsPage* vmsPage = getCurrentPage();
	if (vmsPage != NULL)
	{
		vmsPage->Draw(graphics, down_scale, x, y, vmsPage->getScaledWidth(), vmsPage->getScaledHeight());
	}
	//else
		//AfxMessageBox("Failed to draw current page");
}

void VmsContainer::DrawExportCurrentPage(Graphics& graphics, float down_scale, int x, int y, int width, int height) const
{
	VmsPage* vmsPage = getCurrentPage();
	if (vmsPage != NULL)
	{
		vmsPage->DrawExport(graphics, down_scale, x, y, width, height);
	}
	//else
	//AfxMessageBox("Failed to draw current page");
}

void VmsContainer::setOffset(int x, int y)
{
	if (!m_vmsPageList.empty()) {
		m_offsetx = x;
		m_offsety = y;
		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
			(*it)->setOffset(x, y);
	}
}

VmsPage* VmsContainer::getPage(int pageNo) const 
{ 
	if (pageNo > m_vmsPageList.size())
		return NULL;
	else if (pageNo <=0)
		return NULL;
	else if (m_vmsPageList.size() == 0)
		return NULL;
	else
		return m_vmsPageList[pageNo-1]; 
}

VmsPage* VmsContainer::getCurrentPage() const
{ 
	try 
	{
		if (m_vmsPageList.empty())
			return NULL;
		else if (m_currentPageNo > m_vmsPageList.size())
			return NULL;
		else if (m_currentPageNo < 1)
			return NULL;
		else
			return m_vmsPageList[m_currentPageNo-1]; 
	}
	catch(...)
	{
		return NULL;
	}
}

void VmsContainer::setModeAll(int mode)
{
	if (!m_vmsPageList.empty()) {
		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
			if ((*it) != NULL)
				(*it)->setMode(mode);
	}
}

void VmsContainer::setEnableAll(BOOL enable)
{
	if (!m_vmsPageList.empty()) {
		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
			if ((*it) != NULL)
				(*it)->setEnable(enable);
	}
}

void VmsContainer::resetAll()
{
	if (!m_vmsPageList.empty()) {
		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
			if ((*it) != NULL)
				(*it)->resetContent();
	}
}

void VmsContainer::setModeCurrentPage(int mode)
{
	VmsPage* page = getCurrentPage();
	if (page != NULL)
		page->setMode(mode);
}

void VmsContainer::setCurrentPage(int pageNo) 
{ 
	if (m_vmsPageList.empty())
		throw VmsException("setCurrentPage: no page exists");
	else if ((pageNo >0) && (pageNo <= getSize())) {
		m_currentPageNo = pageNo; 
	}
	else
		throw VmsException("setCurrentPage: pageNo out of range"); 
}

CString VmsContainer::getPicCodeContent()
{
	CIWErrorLog log;
	CString result;

	if (!m_vmsPageList.empty()) {
		CStringArray picCodeTokens;
		
		log.TraceFormat("VmsContainer::getStringContent", "Page size-%d", m_vmsPageList.size());
		
		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
		{
			if (((*it) != NULL) && ((*it)->isEnabled())) {
				picCodeTokens.Add((*it)->exportPicCodesToString());
			}
		}
		
		StringUtil::Join(result, getPageDelimiter(), picCodeTokens);
		
		log.TraceFormat("VmsContainer::getPicCodeContent()", "Result string - [%s]", result);
		
		return result;
	}
	else
	{
		return "";
	}
}

/** 
 * @brief Opposite of createFromString(), this method generate the string represents current container
 *
 * @note Disabled page(s) are not exported
 * 
 * @return encoded string represents current container
 */
CString VmsContainer::getStringContent()
{
	CIWErrorLog log;

	if (!m_vmsPageList.empty()) {
		CStringArray templateTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;

		log.TraceFormat("VmsContainer::getStringContent", "Page size-%d", m_vmsPageList.size());

		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
		{
			int i = 1;
			log.TraceFormat("VmsContainer::getStringContent", "Page-%d, template-%s, pic-%s, color-%s, text-%s", 
				i, (*it)->getTemplateId(), (*it)->exportPicCodesToString(), (*it)->exportColorStrToString(), (*it)->exportTextlinesToString());

			if (((*it) != NULL) && ((*it)->isEnabled())) {
				templateTokens.Add((*it)->getTemplateId());
				picCodeTokens.Add((*it)->exportPicCodesToString());
				colorCodeTokens.Add((*it)->exportColorStrToString());
				textCodeTokens.Add((*it)->exportTextlinesToString());
			}
			i++;
		}

		CString templateField = "";
		CString picCodeField = "";
		CString colorCodeField = "";
		CString textCodeField = "";

		StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
		StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);

		CStringArray fieldTokens;
		fieldTokens.Add(templateField);
		fieldTokens.Add(picCodeField);
		fieldTokens.Add(colorCodeField);
		fieldTokens.Add(textCodeField);

		CString result = "";
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);

		log.TraceFormat("VmsContainer::getStringContent()", "Result string - [%s]", result);

		return result;
	}
	else
	{
		return "";
	}
}

CString VmsContainer::getStringContent(short toggleDuration)
{
	CIWErrorLog log;
	log.TraceFormat("VmsContainer::getStringContent(short)", "start. ToggleDuration - [%d], Page count - [%d]", toggleDuration, m_vmsPageList.size());

	if (!m_vmsPageList.empty()) {
		CStringArray templateTokens;
		CStringArray toggleDurationTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;

		std::vector<VmsPage*>::const_iterator it;
		for (it = m_vmsPageList.begin(); it != m_vmsPageList.end(); ++it)
		{
			if (((*it) != NULL) && ((*it)->isEnabled())) {
				templateTokens.Add((*it)->getTemplateId());
				toggleDurationTokens.Add(StringUtil::toString(toggleDuration));
				picCodeTokens.Add((*it)->exportPicCodesToString());
				colorCodeTokens.Add((*it)->exportColorStrToString());
				textCodeTokens.Add((*it)->exportTextlinesToString());
			}
		}

		CString templateField = "";
		CString toggleDurationField = "";
		CString picCodeField = "";
		CString colorCodeField = "";
		CString textCodeField = "";

		StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
		StringUtil::Join(toggleDurationField, getPageDelimiter(), toggleDurationTokens);
		StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);

		CStringArray fieldTokens;
		fieldTokens.Add(templateField);
		fieldTokens.Add(toggleDurationField);
		fieldTokens.Add(picCodeField);
		fieldTokens.Add(colorCodeField);
		fieldTokens.Add(textCodeField);

		CString result = "";
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);

		log.TraceFormat("VmsContainer::getStringContent(short)", "Result string - [%s]", result);
		return result;
	}
	else
	{
		return "";
	}
}

void VmsContainer::setEnable(int pageNo, BOOL enable) 
{ 
	VmsPage* page = getPage(pageNo);
	if (page != NULL)
		page->setEnable(enable); 
}

int VmsContainer::getSize() const 
{ 
	return m_vmsPageList.size(); 
}

int VmsContainer::getHeight() const 
{ 
	VmsPage* page = getCurrentPage();
	if (page != NULL)
		return page->getHeight(); 
	else
		return 0;
}

int VmsContainer::getWidth() const 
{
	VmsPage* page = getCurrentPage();
	if (page != NULL)
		return page->getWidth(); 
	else
		return 0;
}

int VmsContainer::getScaledHeight() const 
{ 
	VmsPage* page = getCurrentPage();
	if (page != NULL)
		return page->getScaledHeight(); 
	else
		return 0;
}

int VmsContainer::getScaledWidth() const 
{
	VmsPage* page = getCurrentPage();
	if (page != NULL)
		return page->getScaledWidth(); 
	else
		return 0;
}

ShapeColor VmsContainer::getColorFromPalette(int i) const
{
	return m_parent->getColorFromPalette(i);
}

int VmsContainer::getPaletteSize()
{
	return m_parent->getPaletteSize();
}

CString VmsContainer::getTemplateId(int pageNo)
{
	VmsPage* page = getPage(pageNo);
	if (page != NULL)
		return page->getTemplateId();
	else
		throw VmsException("Page number out of range");
}

BOOL VmsContainer::isPageEnabled(int pageNo) 
{
	VmsPage* page = getPage(pageNo);
	if (page != NULL)
		return page->isEnabled(); 
	else
		throw VmsException("Page number out of range");
}

void VmsContainer::addPage(VmsPage* page) 
{ 
	page->setParent(this);
	m_vmsPageList.push_back(page); 
}

int VmsContainer::getCurrentPageNo() const
{
	return m_currentPageNo;
}
