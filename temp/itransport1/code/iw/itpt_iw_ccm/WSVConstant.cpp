#include "stdafx.h"
#include "IW.h"
#include "WSVConstant.h"
#include "StringUtil.h"
#include "VmsUtil.h"

using namespace WSV;
using namespace std;

namespace WSV {
	static CString EVMSLineDelimiter = "|";

	CString getStOpeStatusString(CString opeStatusCode)
	{
		int iStatus = atoi(opeStatusCode);
		if (iStatus == 0)
			return "Alarm off";
		else
			return "Alarm on";
	}

	CString getEvmsFlashName(int flashCode)
	{
		const char* flashMap[2] = { "Not flashing", "Flashing" };
		if (flashCode >= 0 && flashCode <= 1)
			return CString(flashMap[flashCode]);
		else
			return "";
	}

	CString getEvmsDimModeName(int mode)
	{
		if (mode == 0)
			return "Manual";
		else if (mode == 1)
			return "Automatic";
		else
			return "";
	}

	CString getEvmsDimLvlName(int lvl)
	{
		if (lvl == 1)
			return "Force to Day";
		else if (lvl == 2)
			return "Force to Night";
		else
			return "";
	}

	CString getEVMSPageTemplate(const EVMSPage& page)
	{
		if (page.msgType == "G")
			return "20003"; 
		if (page.msgType == "T")
			return "20002"; 
		if (page.msgType == "C")
			return "20001"; 
		return "-1";
	}

	CString getEVMSMsgType(const CString& templateId)
	{
		if (templateId == "20001")
			return "C";
		if (templateId == "20002")
			return "T";
		if (templateId == "20003")
			return "G";
		return "";
	}

	CString EVMSPage::GetMessage() const 
	{
		CString ret = "";
		if (msgType == "G")
			ret = StringUtil::toString(graphicsCode);
		if (msgType == "T")
			ret = line1 + EVMSLineDelimiter + line2 + EVMSLineDelimiter + line3;
		if (msgType == "C")
			ret = StringUtil::toString(graphicsCode) + EVMSLineDelimiter +
				line1 + EVMSLineDelimiter + line2 + EVMSLineDelimiter +
				line3; 
		return ret;
	}

	bool EVMSPage::AssertValid() const 
	{
		if (msgType != "G" && msgType != "T" && msgType != "C")
			return false;

		if (msgType == "T") {
			if (line1.GetLength() > 11 || line2.GetLength() > 11 || line3.GetLength() > 11)
				return false;
		}

		if (msgType == "C") {
			if (line1.GetLength() > 8 || line2.GetLength() > 8 || line3.GetLength() > 11)
				return false;
		}

		if (flashing != 0 && flashing != 1)
			return false;
		return true;
	}

	CString EVMSPage::toString() const
	{
		return "20002^^``^``";	
	}

	void EVMSPage::Reset()
	{
		msgType = "T";
		graphicsCode = 0;
		line1 = "";
		line2 = "";
		line3 = "";
		flashing = 0;
		duration = 3;
	}

	CString TSDPage::GetMessage() const 
	{
		return StringUtil::toString(picCode);
	}

	bool TSDPage::AssertValid() const 
	{
		if (flashing != 0 && flashing != 1)
			return false;
		return true;
	}

	void TSDPage::Reset()
	{
		flashing = 0;
		picCode = 0;
		duration = 3;
	}

	/** 
	 * @brief 
	 * 
	 * @param full 
	 * 		- if true: all information including dim mode, dim level
	 * 	, flashing and duration are exported to string.
	 * 		- Otherwise only the parts relevant for drawing the vms 
	 * 	(template, pic code and texts) are exported. 
	 * 		- Default to false.  
	 * 
	 * @return 
	 */
	CString EVMS::toString(bool full) const
	{
		vector<CString> templateTokens;	
		vector<CString> picCodeTokens;
		vector<CString> colorCodeTokens;
		vector<CString> textLineTokens;

		vector<EVMSPage>::const_iterator it;
		for (it = pages.begin(); it != pages.end(); ++it)
		{
			templateTokens.push_back(getEVMSPageTemplate(*it));
			if (it->msgType == "G" || it->msgType == "C")
				picCodeTokens.push_back(it->graphicsCode);
			else
				picCodeTokens.push_back("");

			if (it->msgType == "T" || it->msgType == "C")
			{
				//Color codes, which is 0
				vector<CString> colorCodeList;
				colorCodeList.push_back(StringUtil::DuplicateChar('0', it->line1.GetLength()));
				colorCodeList.push_back(StringUtil::DuplicateChar('0', it->line2.GetLength()));
				colorCodeList.push_back(StringUtil::DuplicateChar('0', it->line3.GetLength()));
				CString colorCodeStr;
				StringUtil::Join(colorCodeStr, vms::getLineDelimiter(), colorCodeList);
				colorCodeTokens.push_back(colorCodeStr);

				//Text lines
				vector<CString> textLineList;
				textLineList.push_back(it->line1);
				textLineList.push_back(it->line2);
				textLineList.push_back(it->line3);
				CString textLineStr;
				StringUtil::Join(textLineStr, vms::getLineDelimiter(), textLineList);
				textLineTokens.push_back(textLineStr);
			}
			else {
				colorCodeTokens.push_back("");
				textLineTokens.push_back("");
			}
		}

		CString templateField = _T("");
		CString picCodeField = _T("");
		CString colorCodeField = _T("");
		CString textCodeField = _T("");

		StringUtil::Join(templateField, vms::getPageDelimiter(), templateTokens);
		StringUtil::Join(picCodeField, vms::getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, vms::getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, vms::getPageDelimiter(), textLineTokens);

		vector<CString> fieldTokens;

		if (full) {
			vector<CString> flashTokens;
			vector<CString> durationTokens;

			vector<EVMSPage>::const_iterator it;
			for (it = pages.begin(); it != pages.end(); ++it)
			{
				flashTokens.push_back(StringUtil::toString((*it).flashing));
				durationTokens.push_back(StringUtil::toString((*it).duration));
			}

			CString flashField, durationField;
			StringUtil::Join(flashField, vms::getPageDelimiter(), flashTokens);
			StringUtil::Join(durationField, vms::getPageDelimiter(), durationTokens);

			fieldTokens.push_back(StringUtil::toString(dimMode));
			fieldTokens.push_back(StringUtil::toString(dimLvl));
			fieldTokens.push_back(flashField);
			fieldTokens.push_back(durationField);
		}

		fieldTokens.push_back(templateField);
		fieldTokens.push_back(picCodeField);
		fieldTokens.push_back(colorCodeField);
		fieldTokens.push_back(textCodeField);

		CString result = "";
		StringUtil::Join(result, vms::getTokenDelimiter(), fieldTokens);
		return result;
	}

	/** 
	 * @brief import data from string
	 * 
	 * @param str
	 * 		- str can contains 8 tokens (dim mode, dim level, flashing, 
	 * 	duration, template, pic code, color code and text lines) for 
	 * 	full info or the latter four for partial info.
	 */
	void EVMS::fromString(CString str)
	{
		CStringArray fieldTokens;
		StringUtil::Split(str, vms::getTokenDelimiter(), fieldTokens);

		if ((4 != fieldTokens.GetSize()) && //partial info
					(8 != fieldTokens.GetSize())) //full info
		{
			CString out;
			out = _T("Number of tokens are not correct: ");
			out += str;
			out += ("\r\nIt must be either 4 or 8.");
			AfxMessageBox(out);
		}
		else
		{
			bool fullInfo = (fieldTokens.GetSize() == 8);
			int i = 0;

			CString flashField, durationField;
			CStringArray flashTokens, durationTokens;
			int noFlashPage = 0, noDurationPage = 0;

			if (fullInfo) {
				//Dim Mode field
				dimMode = strtol(fieldTokens.GetAt(i++), NULL, 10);

				//Dim Level field
				dimLvl = strtol(fieldTokens.GetAt(i++), NULL, 10);

				//Flash field
				flashField = fieldTokens.GetAt(i++);
				noFlashPage = StringUtil::Split(flashField, vms::getPageDelimiter(), flashTokens);

				//Duration field
				durationField = fieldTokens.GetAt(i++);
				noDurationPage = StringUtil::Split(durationField, vms::getPageDelimiter(), durationTokens);

			}

			//Template field
			CString templateField = fieldTokens.GetAt(i++);
			CStringArray templateTokens;
			int noTemplatePage = StringUtil::Split(templateField, vms::getPageDelimiter(), templateTokens);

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

			if (!fullInfo) {
				//Make noFlashPage and noDurationPage equals noTemplatePage
				//so the next if works when fullInfo == false
				noFlashPage = noDurationPage = noTemplatePage;
			}

			if ((noFlashPage == noDurationPage) &&
					(noDurationPage == noTemplatePage) &&
					(noTemplatePage == noPicCodePage) &&
					(noPicCodePage == noColorCodePage) &&
					(noColorCodePage == noTextCodePage))
			{
				pages.clear();
				for(i = 0; i < noTemplatePage; i += 1)
				{
					EVMSPage page;
					if (fullInfo) {
						page.flashing = strtol(flashTokens.GetAt(i), NULL, 10);
						page.duration = strtol(durationTokens.GetAt(i), NULL, 10);
					}

					//Set template
					page.msgType = getEVMSMsgType(templateTokens.GetAt(i));

					//Set pics
					CString picListStr = picCodeTokens.GetAt(i);
					CStringArray picList; 
					StringUtil::Split(picListStr, vms::getLineDelimiter(), picList);
					if (picList.GetSize() == 0)
						page.graphicsCode = 0;
					else
						page.graphicsCode = strtol(picList.GetAt(0), NULL, 10);

					//Set text
					CString textListStr = textCodeTokens.GetAt(i);
					CStringArray textList;
					StringUtil::Split(textListStr, vms::getLineDelimiter(), textList);
					while (textList.GetSize() < 3)
						textList.Add(_T(""));
					page.line1 = textList.GetAt(0);
					page.line2 = textList.GetAt(1);
					page.line3 = textList.GetAt(2);

					pages.push_back(page);
				}
			}
			else {
				CString out = _T("vms::fromString() - Number of tokens in each field mismatches");
				out += "\r\nNo. of flash tokens = " + StringUtil::toString(noFlashPage);
				out += "\r\nNo. of duration tokens = " + StringUtil::toString(noDurationPage);
				out += "\r\nNo. of template tokens = " + StringUtil::toString(noTemplatePage);
				out += "\r\nNo. of pic code tokens = " + StringUtil::toString(noPicCodePage);
				out += "\r\nNo. of color code tokens = " + StringUtil::toString(noColorCodePage);
				out += "\r\nNo. of text line tokens = " + StringUtil::toString(noTextCodePage);
				AfxMessageBox(out);
			}
		}
	}
	
	void EVMS::Reset()
	{
		dimMode = 0;
		dimLvl = 0;
		//vector<EVMSPage>::iterator it;
		//for (it = pages.begin(); it != pages.end(); ++it)
			//it->Reset();

		pages.clear();
	}

	bool EVMS::AssertValid() const
	{
		// check if dim mode and dim level is valid
		vector<EVMSPage>::const_iterator it;
		for (it = pages.begin(); it != pages.end(); ++it)
		{
			if (!(it->AssertValid()))
				return false;
		}
		return true;
	}

	CString getDefaultEVMS()
	{
		return "20002~20002~20002^~~^``~``~``^``~``~``";
	}

	CString getDefaultEVMSTemplateId()
	{
		return "20002";
	}
}
