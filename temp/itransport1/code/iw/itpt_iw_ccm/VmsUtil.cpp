#include "stdafx.h"
#include "IW.h"
#include <gdiplus.h>
#include "Gdipluspixelformats.h"
#include "GdiplusHelperFunctions.h"
#include "Gdiplusheaders.h"
#include "MainFrm.h"

#include "VmsViewerCtrl.h"
#include "VmsPage.h"
#include "VmsContainer.h"
#include "VmsTemplateLoader.h"
#include "StringUtil.h"
#include "EquipIdParser.h"

CArray<ShapeColor, ShapeColor> stVMSPaletteList;
CArray<CString, CString> stColorMatch;
CArray<CString, CString> stColorStrMatch;
CArray<CString, CString> stColorStr;

#pragma warning(disable: 4786)
namespace vms
{
	void initEmasVmsPalette(VmsViewerCtrl& ctrl)
	{
		CColorEditBoxPalette palette;
		palette.Reset();
		palette.AddColor(BLACK, false); //hidden
		palette.AddColor(BLUE);
		palette.AddColor(GREEN);
		palette.AddColor(CYAN);
		palette.AddColor(RED);
		palette.AddColor(PURPLE);
		palette.AddColor(YELLOW);
		palette.AddColor(WHITE);
		
		ctrl.setPalette(palette);
	}

	CString getSTVMSColorCode(CString color)
	{
		CString result = "";

		if (color.CompareNoCase("r")==0)
		{
			result = "<%r>";
		} else if (color.CompareNoCase("g")==0)
		{
			result = "<%g>";
		} else if (color.CompareNoCase("b")==0)
		{
			result = "<%b>";
		} else if (color.CompareNoCase("a")==0)
		{
			result = "<%a>";
		} else if (color.CompareNoCase("m")==0)
		{
			result = "<%m>";
		} else if (color.CompareNoCase("c")==0)
		{
			result = "<%c>";
		} else if (color.CompareNoCase("w")==0)
		{
			result = "<%w>";
		}
		
		return result;
	}

	int getSTVMSColorIndex(CString defaultColor)
	{

		//enum ShapeColor { BLACK, WHITE, GREEN, AMBER, RED, BLUE, YELLOW, CYAN, PURPLE};

		int result = -1;

		if (defaultColor.CompareNoCase("RED")==0)
		{
			result = 0;
		} else if (defaultColor.CompareNoCase("GREEN")==0)
		{
			result = 1;
		} else if (defaultColor.CompareNoCase("BLUE")==0)
		{
			result = 2;
		} else if (defaultColor.CompareNoCase("AMBER")==0)
		{
			result = 3;
		} else if (defaultColor.CompareNoCase("PURPLE")==0)
		{
			result = 4;
		} else if (defaultColor.CompareNoCase("CYAN")==0)
		{
			result = 5;
		} else if (defaultColor.CompareNoCase("WHITE")==0)
		{
			result = 6;
		}

		return result;
	}

	void initSTVmsPalette(VmsViewerCtrl& ctrl, CString defaultColor)
	{
		CColorEditBoxPalette palette;

		//CArray<ShapeColor, ShapeColor> stVMSPaletteList;
		stVMSPaletteList.RemoveAll();
		stColorMatch.RemoveAll();
		stColorStr.RemoveAll();
		stColorStrMatch.RemoveAll();

		stVMSPaletteList.Add(RED);
		stVMSPaletteList.Add(GREEN);
		stVMSPaletteList.Add(BLUE);
		stVMSPaletteList.Add(AMBER);
		stVMSPaletteList.Add(PURPLE);
		stVMSPaletteList.Add(CYAN);
		stVMSPaletteList.Add(WHITE);

		stColorStr.Add("r");
		stColorStr.Add("g");
		stColorStr.Add("b");
		stColorStr.Add("a");
		stColorStr.Add("m");
		stColorStr.Add("c");
		stColorStr.Add("w");

		int index = getSTVMSColorIndex(defaultColor);

		palette.Reset();
 		palette.AddColor(BLACK, false); //hidden
		for (int color=0;color<7;color++)
		{
			if (color!=index)
			{
				palette.AddColor(stVMSPaletteList.GetAt(color));
				stColorMatch.Add(getSTVMSColorCode(stColorStr.GetAt(color)));
				stColorStrMatch.Add(stColorStr.GetAt(color));
			}
		}

		if ((index>=0) && (index<7)) {
			palette.AddColor(stVMSPaletteList.GetAt(index));
			stColorMatch.Add(getSTVMSColorCode(stColorStr.GetAt(index)));
			stColorStrMatch.Add(stColorStr.GetAt(index));
		}

		ctrl.setPalette(palette);
	}

	void initEaVmsPalette(VmsViewerCtrl& ctrl)
	{
		CColorEditBoxPalette palette;
		palette.Reset();
		palette.AddColor(BLACK, false); //hidden
		palette.AddColor(BLUE);
		palette.AddColor(GREEN);
		palette.AddColor(CYAN);
		palette.AddColor(RED);
		palette.AddColor(PURPLE);
		palette.AddColor(YELLOW);
		palette.AddColor(WHITE);

		ctrl.setPalette(palette);
	}

	void initPgsVmsPalette(VmsViewerCtrl& ctrl)
	{
		CColorEditBoxPalette palette;
		palette.Reset();
		palette.AddColor(BLACK, false); //hidden
		palette.AddColor(RED);
		palette.AddColor(GREEN);
		palette.AddColor(AMBER);

		ctrl.setPalette(palette);
	}

	//CString getTemplateFileName(CString templateId) 
	//{
		//CIWApp *pApp = (CIWApp*)AfxGetApp();
		//CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		//return pFrame->tmplLoader.GetFromId(templateId).filename;
	//}

	CString getTemplateContent(CString templateId) 
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		return pFrame->tmplLoader->GetFromId(templateId).content;
	}

	CString getTemplateName(CString templateId)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		return pFrame->tmplLoader->GetFromId(templateId).name;
	}
	
	void getTemplateIdList(CString equipType, CStringArray& alist)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		pFrame->tmplLoader->GetTemplateIdList(equipType, alist);
	}

	void getTemplateList(CString equipType, CStringArray& alist)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		pFrame->tmplLoader->GetTemplateList(equipType, alist);
	}
	
	void getTemplateList(CString equipType, std::vector<CString> templateIdList, CStringArray& alist)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		pFrame->tmplLoader->GetTemplateList(equipType, templateIdList, alist);
	}

	CString getTemplateId(const CString& templateName)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		return pFrame->tmplLoader->GetFromName(templateName).id;
	}

	CString getBlankTemplateName(CString equipType)
	{
		CStringArray alist;
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		pFrame->tmplLoader->GetTemplateList(equipType, alist);
		for (int i = 0; i < alist.GetSize(); ++i)
		{
			if (StringUtil::IsMatch("blank", alist.GetAt(i)))
				return alist.GetAt(i);
		}
		return "";
	}

	int getVms1TemplateId()
	{
		return 10001;
	}

	int getVms2TemplateId()
	{
		return 10002;
	}

	CString getEaToggleModeName(int toggleMode)
	{
		if (toggleMode == 0)
			return "No toggle";
		else if (toggleMode == 1)
			return "Toggle";
		else if (toggleMode == 2)
			return "Scroll up";
		else
			return "Undefined";
	}

	int getEaToggleModeCode(CString toggleModeName)
	{
		if (toggleModeName.CompareNoCase("No toggle") == 0)
			return 0;
		else if (toggleModeName.CompareNoCase("Toggle") == 0)
			return 1;
		else if (toggleModeName.CompareNoCase("Scroll up") == 0)
			return 2;
		else
			return -1;
	}

	CString getEmasToggleModeName(int toggleMode)
	{
		if (toggleMode == 0)
			return "No toggle";
		else if (toggleMode == 1)
			return "Toggle";
		else if (toggleMode == 2)
			return "Scroll up";
		else
			return "Undefined";
	}

	CString getSTColorVMSToggleModeName(int toggleMode)
	{
		if (toggleMode == 0)
			return "No toggle";
		else if (toggleMode == 1)
			return "Toggle";
		else if (toggleMode == 2)
			return "Scroll up";
		else
			return "Undefined";
	}

	int getEmasToggleModeCode(CString toggleModeName)
	{
		if (toggleModeName.CompareNoCase("No toggle") == 0)
			return 0;
		else if (toggleModeName.CompareNoCase("Toggle") == 0)
			return 1;
		else if (toggleModeName.CompareNoCase("Scroll up") == 0)
			return 2;
		else
			return -1;
	}

	CString getEmasDimModeName(int dimMode)
	{
		if (dimMode == 0)
			return _T("Manual");
		else if (dimMode == 1)
			return _T("Automatic");
		else if (dimMode == 2)
			return _T("Timetable");
		else
			return _T("Undefined");
	}

	CString getSTColorVMSDimModeName(CString dimMode)
	{
		if (dimMode == 77)
			return _T("Manual");
		else if (dimMode == 65)
			return _T("Automatic");
		else
			return _T("Undefined");
	}

	int getEmasDimModeCode(CString dimMode)
	{
		if (dimMode == _T("Manual"))
			return 0;
		else if (dimMode == _T("Automatic"))
			return 1;
		else if (dimMode == _T("Timetable"))
			return 2;
		else
			return 0;
	}

	CString getEaDimModeName(int dimMode)
	{
		if (dimMode == 0)
			return _T("Manual");
		else if (dimMode == 1)
			return _T("Automatic");
		else if (dimMode == 2)
			return _T("Timetable");
		else
			return _T("Undefined");
	}

	int getEaDimModeCode(CString dimMode)
	{
		if (dimMode == _T("Manual"))
			return 0;
		else if (dimMode == _T("Automatic"))
			return 1;
		else if (dimMode == _T("Timetable"))
			return 2;
		else
			return 0;
	}

	CString getPgsDimModeName(int dimMode)
	{
		if (dimMode == 0)
			return _T("Manual");
		else if (dimMode == 1)
			return _T("Automatic");
		else if (dimMode == 2)
			return _T("Day");
		else if (dimMode == 3)
			return _T("Night");
		else if (dimMode == 4)
			return _T("Day/Night");
		else
			return _T("Undefined");
	}

	int getPgsDimModeCode(CString dimMode)
	{
		if (dimMode == _T("Manual"))
			return 0;
		else if (dimMode == _T("Automatic"))
			return 1;
		else if (dimMode == _T("Day"))
			return 2;
		else if (dimMode == _T("Night"))
			return 3;
		else if (dimMode == _T("Day/Night"))
			return 4;
		else
			return 0;
	}

	CString getFlashName(int flashCode)
	{
		if (flashCode == 0)
			return _T("Normal");
		else if (flashCode == 1)
			return _T("Flash All");
		else if (flashCode == 2)
			return _T("Flash Text only");
		else if (flashCode == 3)
			return _T("Flash Graphic only");
		else
			return _T(_T(""));
	}

	CString getSTColorVMSFlashName(int flashCode)
	{
		if (flashCode == 0)
		{
			return _T("No Flashing");
		}
		else if (flashCode == 1)
		{
			return _T("Flashing");
		}
		else
			return _T("");
	}

	int getFlashCode(CString flashName)
	{
		if (flashName == _T("Normal"))
			return 0;
		else if (flashName == _T("Flash All"))
			return 1;
		else if (flashName == _T("Flash Text only"))
			return 2;
		else if (flashName == _T("Flash Graphic only"))
			return 3;
		else
			return 0;
	}

	int getSTColorVMSFlashCode(CString flashName)
	{
		if (flashName.CompareNoCase("No Flashing") == 0)
			return 0;
		else if (flashName.CompareNoCase("Flashing") == 0)
			return 1;
		else
			return 0;
	}

	CString getPicFileName(CString picCode, CString eqtType)
	{
		int iPicCode = strtol(picCode, NULL, 10);
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		return pFrame->m_OIPictogramCfg.GetPictogramFilePath(iPicCode, eqtType);
	}

	CString getPicFileName(int picCode, CString eqtType)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		return pFrame->m_OIPictogramCfg.GetPictogramFilePath(picCode, eqtType);
	}

	void Output2Bmp(VmsPage* page, CString fileName)
	{
		if (page != NULL) 
		{
			Bitmap bmp(page->getWidth()*2, page->getHeight()*2, PixelFormat24bppRGB);
			Graphics graphics(&bmp);
			page->DrawExport(graphics);

			CLSID bmpClsid;
			GetEncoderClsid(L"image/bmp", &bmpClsid);

			LPWSTR wc_path = new WCHAR[fileName.GetLength()+1];
			StringUtil::S2W(fileName, wc_path);
			bmp.Save(wc_path, &bmpClsid, NULL);
			delete[] wc_path;
		}
	}

	void OutputActual2Bmp(VmsPage* page, CString fileName)
	{
		if (page != NULL) 
		{
			Bitmap bmp(page->getWidth(), page->getHeight(), PixelFormat24bppRGB);
			Graphics graphics(&bmp);
			page->DrawActual(graphics);
			
			CLSID bmpClsid;
			GetEncoderClsid(L"image/bmp", &bmpClsid);

			LPWSTR wc_path = new WCHAR[fileName.GetLength()+1];
			StringUtil::S2W(fileName, wc_path);
			bmp.Save(wc_path, &bmpClsid, NULL);
			delete[] wc_path;
		}
	}

	void setRGB(int color, int& R, int& G, int& B) 
	{
		R=0; 
		G=0; 
		B=0;

		switch (color) {
			case BLACK: R=0; G=0; B=0; break; 
			case AMBER: R=255; G=106; B=0; break; 
			case GREEN: R=0;   G=255; B=0;   break; 
			case RED: R=255; G=0;   B=0; break; 
			case BLUE: R=0; G=0; B=255; break; 
			case WHITE: R=255; G=255; B=255; break;
			case YELLOW: R=255; G=255; B=0; break;
			case PURPLE: R=128; G=0; B=128; break;
			case CYAN: R=0; G=255; B=255; break;
			default: R=255; G=255; B=255;  
		}
	}

	int getColor(int R, int G, int B)
	{
		if ((R == 0) && (G == 0) && (B == 0))
			return BLACK;
		if ((R == 255) && (G == 106) && (B == 0))
			return AMBER;
		else if ((R == 0) && (G == 255) && (B == 0))
			return GREEN;
		else if ((R == 255) && (G == 0) && (B == 0))
			return RED;
		else if ((R == 0) && (G == 0) && (B == 255))
			return BLUE;
		else if ((R == 255) && (G == 255) && (B == 255))
			return WHITE;
		else if ((R == 255) && (G == 205) && (B == 0))
			return YELLOW;
		else if ((R == 0) && (G == 255) && (B == 255))
			return CYAN;
		else if ((R == 128) && (G == 0) && (B == 128))
			return PURPLE;
		else
			return WHITE;
	}

	CString getDefaultTIP()
	{
		return _T("611~611~611^2~2~2^0`0`0`0`0~0`0`0`0`0~0`0`0`0`0^`````~`````~`````^`````~`````~`````");
	}

	CString getDefaultTIPPage()
	{
		return _T("611^2^0`0`0`0`0^`````^`````");
	}

	CString getBlankTIPPage()
	{
		return _T("600^2^0`0`0`0`0^`````^`````");
	}

	CString getDefaultTIPTemplateId()
	{
		return _T("600");
	}

	CString getDefaultTIPTemplateId(bool hybrid)
	{
		if (hybrid)
		{
			return _T("602");
		}
		else
		{
			return _T("611");
		}
	}

	CString getDefaultTEP()
	{
		return _T("801~801~801^2~2~2^0`0`0`0`0~0`0`0`0`0~0`0`0`0`0^`````~`````~`````^`````~`````~`````");
	}

	CString getDefaultTEPPage()
	{
		return _T("801^2^0`0`0`0`0^`````^`````");
	}

	CString getBlankTEPPage()
	{
		return _T("805^2^0`0`0`0`0^`````^`````");
	}

	CString getDefaultTEPTemplateId()
	{
		return _T("800");
	}

	CString getDefaultTEPTemplateId(bool hybrid)
	{
		if (hybrid)
		{
			return _T("802");
		}
		else
		{
			return _T("801");
		}
	}
	
	CString getDefaultTTP()
	{
		return _T("114~114~114^2~2~2^0`0`0`0`0~0`0`0`0`0~0`0`0`0`0^`````~`````~`````^`````~`````~`````");
	}

	CString getDefaultTTPPage()
	{
		return _T("114^2^0`0`0`0`0^`````^`````");
	}

	CString getDefaultSGTAVMS()
	{
		return _T("11001~11001~11001^-1~-1~-1^``~``~``^``~``~``");
	}
	
	CString getDefaultSGTAVMSPage()
	{
		return _T("11001^^^");
	}
	
	CString getDefaultSGTEVMS()
	{
		return _T("11003~11003~11003^0~0~0^``~``~``^``~``~``");
	}
	
	CString getDefaultSGTEVMSPage()
	{
		return _T("11003^^^");
	}

	CString getDefaultTTPHybridPage()
	{
		return _T("102^2^0`0`0`0`0^`````^`````");
	}

	CString getBlankTTPPage()
	{
		return _T("100^2^0`0`0`0`0^`````^`````");
	}

	CString getBlankSGTAVMSPage()
	{
		return _T("11001^^^");
	}
	
	CString getBlankSGTEVMSPage()
	{
		return _T("11003^^^");
	}
	
	CString getDefaultTTPTemplateId()
	{
		return _T("100");
	}

	CString getDefaultSGTAVMSTemplateId()
	{
		return _T("11001");
	}
	
	CString getDefaultSGTEVMSTemplateId()
	{
		return _T("11003");
	}

	CString getDefaultTTPTemplateId(bool hybrid)
	{
		if (hybrid)
		{
			return _T("102");
		}
		else
		{
			return _T("114");
		}
	}

	CString getDefaultTSP()
	{
		return _T("901~901~901^~~^~~^~~^~~");
	}

	CString getDefaultTSPPage()
	{
		return _T("901^^^^");
	}

	CString getBlankTSPPage()
	{
		return _T("900^^^^");
	}

	CString getDefaultTSPTemplateId()
	{
		return _T("900");
	}

	CString getDefaultTIC()
	{
		return _T("301~301~301^~~^~~^~~^~~");
	}

	CString getDefaultTICPage()
	{
		return _T("301^^^^");
	}

	CString getBlankTICPage()
	{
		return _T("300^^^^");
	}

	CString getDefaultTICTemplateId()
	{
		return _T("300");
	}

	CString getDefaultRVMS()
	{
		return _T("2~2~2^~~^`````~`````~`````^`````~`````~`````");
	}

	CString getDefaultVMS1()
	{
		return _T("10001~10001~10001^~~^`````~`````~`````^`````~`````~`````");
	}

	CString getDefaultVMS2()
	{
		return _T("10002~10002~10002^~~^``~``~``^``~``~``");
	}

	CString getDefaultRVMSPage()
	{
		return _T("2^^`````^`````");
	}

	CString getDefaultCVMS()
	{
		return _T("502~502~502^~~^```~```~```^```~```~```");
	}

	CString getDefaultRVMSTemplateId()
	{
		return _T("2");
	}

	CString getDefaultCVMSTemplateId()
	{
		return _T("502");
	}

	char getLineDelimiter()
	{
		return '`';	
	}

	char getSTTunnelLineDelimiter()
	{
		return '|';
	}

	char getPageDelimiter()
	{
		return '~';
	}

	char getSTTunnelPageDelimiter()
	{
		return '/';
	}

	char getTokenDelimiter()
	{
		return '^';
	}

	char getEMASDimDelimiter()
	{
		return ',';
	}

	char getSTColorVMSDimDelimiter()
	{
		return ',';
	}


	char getEMASMsgDelimiter(){
		return '^';
	}

	CString RemoveSTColorCode(CString msg) {
		CString result = "";
		
		boolean removing = false;
		for(int i=0; i<msg.GetLength(); i++){
			char currChar = msg.GetAt(i);
			boolean removalStart = currChar == '<';
			boolean removalEnd = currChar == '>';
			
			boolean prevStatus = removing;
			if(removalStart){
				removing=true;
			}
			if(removalEnd){
				removing=false;
			}
			
			if(prevStatus==false && removing==false){
				result += currChar;
			}
			
		}
		
		return result;
	}

	CString extractContentEAVMS(CString encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);

		if (4 != fieldTokens.GetSize()) {
			CIWErrorLog log;
			log.TraceFormat("VmsUtil::extractContentEAVMS", "The encoded string must contains 4 fields: %s", encodedStr);
			AfxMessageBox(_T("The encoded string must contains 4 fields"));
			return _T("");
		}
		else
		{
			return fieldTokens.GetAt(3); //Text message
		}
	}

	CString extractContentEMASVMS(CString encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
		
		if (5 != fieldTokens.GetSize()) {
			CIWErrorLog log;
			log.TraceFormat("VmsUtil::extractContentEMASVMS", "The encoded string must contains 4 fields: %s", encodedStr);
			AfxMessageBox(_T("The encoded string must contains 5 fields"));
			return _T("");
		}
		else
		{
			return fieldTokens.GetAt(4); //Text message
		}
	}

	CString extractContentPGSVMS(CString encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);

		if (4 != fieldTokens.GetSize()) {
			CIWErrorLog log;
			log.TraceFormat("VmsUtil::extractContentPGSVMS", "The encoded string must contains 4 fields: %s", encodedStr);
			AfxMessageBox(_T("The encoded string must contains 4 fields"));
			return _T("");
		}
		else
		{
			return fieldTokens.GetAt(3); //Text message
		}
	}

	CString decodeTemplateId(const CString& encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 4 fields: ");
			out += encodedStr;

			CIWErrorLog log;
			log.Trace("VmsUtil::decodeTemplateId", out);
			AfxMessageBox(out);
			return _T("");
		}
		else
			return fieldTokens.GetAt(0);
	}

	CString decodeEmasTemplateId(const CString& encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
		if (5 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 5 fields: ");
			out += encodedStr;

			CIWErrorLog log;
			log.Trace("VmsUtil::decodeEmasTemplateId", out);
			AfxMessageBox(out);
			return _T("");
		}
		else
			return fieldTokens.GetAt(0);
	}

	CString decodeSGTVMSTemplateId(const CString& encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 5 fields: ");
			out += encodedStr;
			
			CIWErrorLog log;
			log.Trace("VmsUtil::decodeSGTVMSTemplateId", out);
			AfxMessageBox(out);
			return _T("");
		}
		else
			return fieldTokens.GetAt(0);
	}
	
	CString FormSTColorVMSPageMsg(CString message)
	{
		CIWErrorLog log;
		log.Trace("FormSTColorVMSPageMsg", message);
		
		CString result;
		CString picCode, lineContent, colorContent;
		char joiner = getSTTunnelLineDelimiter();
		
		CStringArray fieldTokens;
		StringUtil::Split(message, getTokenDelimiter(), fieldTokens);
		
		picCode = fieldTokens[1];
		colorContent = fieldTokens[2];
		lineContent = fieldTokens[3];
		
		log.TraceFormat("STColorVMSControlDlg::FormTxtMSG", "piccode-%s, color-%s, line-%s", picCode, colorContent, lineContent);
		
		CString textMsg = FormSTColorVMSColorMsg(lineContent, colorContent);
		if (textMsg.CompareNoCase("") == 0)
		{
			return picCode;
		}
		
		if (picCode.CompareNoCase("") == 0)
		{
			result = textMsg;
		} else {
			result = picCode + joiner + textMsg;
		}
		
		return result;
	}

	CString FormSTColorVMSColorMsg(CString line, CString color)
	{
		CIWErrorLog log;
		log.TraceFormat("FormSTColorVMSColorMsg","line-%s, color-%s", line, color);
		CString result;
		
		try 
		{
			result = "";
			bool colorChanged = true;
			char lastColorCode = '?';
			for(int i=0; i<color.GetLength(); i++)
			{
				char currentTextChar = line.GetAt(i);
				char currentColorChar = color.GetAt(i);
				if(currentTextChar == getLineDelimiter())
				{
					currentTextChar = getSTTunnelLineDelimiter();
					colorChanged = true;
				} 
				if(lastColorCode != currentColorChar){
					colorChanged = true;
					lastColorCode = currentColorChar;
				}
				if(colorChanged){
					result += GetSTColorVMSColorDesc(color.GetAt(i));
					colorChanged = false;
				}
				result += currentTextChar;
			}
			
			log.TraceFormat("FormSTColorVMSColorMsg","end. Result - %s", result);
		}
		catch(...)
		{
			result = "";
			log.Error("FormSTColorVMSColorMsg","Error occured");
		}
		
		return result;
	}

	CString GetSTColorVMSColorDesc(char code)
	{
		// 1-r;2-g;3-b;4-y;5-m;6-c;7-w
		
		switch(code)
		{
		case '1':
			return stColorMatch.GetAt(0);
		case '2':
			return stColorMatch.GetAt(1);
		case '3':
			return stColorMatch.GetAt(2);
		case '4':
			return stColorMatch.GetAt(3);
		case '5':
			return stColorMatch.GetAt(4);
		case '6':
			return stColorMatch.GetAt(5);
		case '7':
			return stColorMatch.GetAt(6);
		default:
			return "";
		}
	}

	CString GetColorDescFromName(CString colorStr)
	{
		CIWErrorLog log;
		CString result;
		log.Message("VmsHandling::GetColorCodeFromDesc", colorStr);
		
		if (colorStr.CompareNoCase("red") == 0)
			result = "<%r>";
		else if (colorStr.CompareNoCase("green") == 0)
			result = "<%g>";
		else if (colorStr.CompareNoCase("blue") == 0)
			result = "<%b>";
		else if (colorStr.CompareNoCase("amber") == 0)
			result = "<%a>";
		else if (colorStr.CompareNoCase("magenta") == 0)
			result = "<%m>";
		else if (colorStr.CompareNoCase("cyan") == 0)
			result = "<%c>";
		else if (colorStr.CompareNoCase("white") == 0)
			result = "<%w>";
		else 
			result = "";
		
		return result;
}

	void GetSGTLineMSGContentAndColorCode(CString message, CString& lineContent, CString& lineColor, CString defaultColor)
	{
		CIWErrorLog log;

		CStringArray fieldTokens;
		CStringArray lineContentArray;
		CStringArray lineColorArray;
		lineContent = "";
		lineColor = "";
		CString colorCode = "";
		char joiner = ',';

		int test = message.Find("<%");

		if (message.Find("<%") != 0)
		{
			log.MessageFormat("GetSGTLineMSGContentAndColorCode", "Default color will be used %s.", defaultColor);
			CString colorCode = GetColorDescFromName(defaultColor);

			message = colorCode + message;
		}
		
		message.Replace("<%","|");
		message.Replace(">","|");
		
		StringUtil::Split(message, getSTTunnelLineDelimiter(), fieldTokens);
		
		int i;
		for (i=1;i<(fieldTokens.GetSize()/2+1);i++)
		{
			lineContentArray.Add(fieldTokens[2*i]);
		}
		StringUtil::Join(lineContent, joiner, lineContentArray);
		lineContent.Replace(",", "");

		for (i=0;i<fieldTokens.GetSize()/2;i++)
		{
			CStringArray currColorArray;
			CString currColor;
			int j;
			
			if (stColorStr.GetSize() == 7)
			{
 				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(0)) == 0)
					colorCode = "1";
				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(1)) == 0)
					colorCode = "2";
				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(2)) == 0)
					colorCode = "3";
				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(3)) == 0)
					colorCode = "4";
				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(4)) == 0)
					colorCode = "5";
				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(5)) == 0)
					colorCode = "6";
				if (fieldTokens[2*i+1].CompareNoCase(stColorStrMatch.GetAt(6)) == 0)
					colorCode = "7";
			} else {
				if (fieldTokens[2*i+1].CompareNoCase(_T("r")) == 0)
					colorCode = "1";
				if (fieldTokens[2*i+1].CompareNoCase(_T("g")) == 0)
					colorCode = "2";
				if (fieldTokens[2*i+1].CompareNoCase(_T("b")) == 0)
					colorCode = "3";
				if (fieldTokens[2*i+1].CompareNoCase(_T("a")) == 0)
					colorCode = "4";
				if (fieldTokens[2*i+1].CompareNoCase(_T("m")) == 0)
					colorCode = "5";
				if (fieldTokens[2*i+1].CompareNoCase(_T("c")) == 0)
					colorCode = "6";
				if (fieldTokens[2*i+1].CompareNoCase(_T("w")) == 0)
					colorCode = "7";
			}
			
			
			for (j=0;j<fieldTokens[2*(i+1)].GetLength();j++)
			{
				currColorArray.Add(colorCode);
			}
			StringUtil::Join(currColor, joiner, currColorArray);
			
			lineColorArray.Add(currColor);
		}
		StringUtil::Join(lineColor, joiner, lineColorArray);
		lineColor.Replace(",", "");
	}

	//Main picto code is the picto to be displayed in VmsLibDlg's list
	//It is the first picto in the template xml file
	int getMainPictoCode(const CString& encodedStr)
	{
		CStringArray fieldTokens;
		StringUtil::Split(encodedStr, getTokenDelimiter(), fieldTokens);
		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 4 fields: ");
			out += encodedStr;

			CIWErrorLog log;
			log.Trace("VmsUtil::decodeTemplateId", out);
			AfxMessageBox(out);
			return -1;
		}
		else {
			CString picCodes = fieldTokens.GetAt(1);
			CStringArray picList; 
			StringUtil::Split(picCodes, getLineDelimiter(), picList);
			if (picList.GetAt(0) != _T(_T("")))
				return strtol(picList.GetAt(0), NULL, 10);
			else
				return -1;
		}
	}

	void getMainPictoSize(CString templateName, int& width, int& height)
	{
		CIWApp *pApp = (CIWApp*)AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		width = pFrame->tmplLoader->GetFromName(templateName).main_picto_width;
		height = pFrame->tmplLoader->GetFromName(templateName).main_picto_height;
	}

	CString getBlankPictoId(int width, int height)
	{
		if ((width == 30) && (height == 20))
			return _T("101");
		else if ((width == 20) && (height == 64))
			return _T("301");
		else if ((width == 20) && (height == 40))
			return _T("401");
		else if ((width == 20) && (height == 82))
			return _T("1601");
		else if ((width == 30) && (height == 30))
			return _T("501");
		else if ((width == 128) && (height == 64))
			return _T("801");
		else if ((width == 128) && (height == 1))
			return _T("973");
		else if ((width == 192) && (height == 40))
			return _T("901");
		else if ((width == 30) && (height == 2))
			return _T("998");
		else if ((width == 30) && (height == 3))
			return _T("999");
		else if ((width == 40) && (height == 40))
			return _T("1201");
		else if ((width == 48) && (height == 48))
			return _T("1001");
		else if ((width == 60) && (height == 60))
			return _T("1401");
		else if ((width == 7) && (height == 9))
			return _T("982");
		else if ((width == 64) && (height == 32))
			return _T("889");
		else if ((width == 30) && (height == 64))
			return _T("923");
		else if ((width == 15) && (height == 15))
			return _T("963");
		else if ((width == 20) && (height == 10))
			return _T("964");
		else if ((width == 80) && (height == 32))
			return _T("172");
		else if ((width == 144) && (height == 64))
			return _T("908");
		else
			return _T("");
	}

	CString toString(CGlobeVar::ST_T_COLORVMS_PAGE& vmsStruct)
	{
		CString result = _T("");
		//Template Id
		CString templateStr = StringUtil::toString(vmsStruct.lTemplateId);
		
		//Pic code
		CStringArray picCodeList;
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode1));
		CString picCodeStr;
		StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);
		
		//Color code
		CStringArray colorCodeList;
		colorCodeList.Add(vmsStruct.sLineColor1);
		colorCodeList.Add(vmsStruct.sLineColor2);
		colorCodeList.Add(vmsStruct.sLineColor3);
		CString colorCodeStr;
		StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
		
		//Text line
		CStringArray textLineList;
		textLineList.Add(vmsStruct.sLine1);
		textLineList.Add(vmsStruct.sLine2);
		textLineList.Add(vmsStruct.sLine3);
		CString textLineStr;
		StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);
		
		//Final list
		CStringArray finalList;
		finalList.Add(templateStr);
		finalList.Add(picCodeStr);
		finalList.Add(colorCodeStr);
		finalList.Add(textLineStr);
		StringUtil::Join(result, getTokenDelimiter(), finalList);
		
		return result;
	}

	CString toString(CGlobeVar::ST_T_VMS_BASE& vmsStruct)
	{
		CString result = _T("");
		//Template Id
		CString templateStr = StringUtil::toString(vmsStruct.lTemplateId); 

		//Pic code
		CStringArray picCodeList;
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode1));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode2));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode3));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode4));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode5));
		CString picCodeStr;
		StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);

		//Color code
		CStringArray colorCodeList;
		colorCodeList.Add(vmsStruct.sLineColor1);
		colorCodeList.Add(vmsStruct.sLineColor2);
		colorCodeList.Add(vmsStruct.sLineColor3);
		colorCodeList.Add(vmsStruct.sLineColor4);
		colorCodeList.Add(vmsStruct.sLineColor5);
		colorCodeList.Add(vmsStruct.sLineColor6);
		CString colorCodeStr;
		StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);

		//Text line
		CStringArray textLineList;
		textLineList.Add(vmsStruct.sLine1);
		textLineList.Add(vmsStruct.sLine2);
		textLineList.Add(vmsStruct.sLine3);
		textLineList.Add(vmsStruct.sLine4);
		textLineList.Add(vmsStruct.sLine5);
		textLineList.Add(vmsStruct.sLine6);
		CString textLineStr;
		StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);

		//Final list
		CStringArray finalList;
		finalList.Add(templateStr);
		finalList.Add(picCodeStr);
		finalList.Add(colorCodeStr);
		finalList.Add(textLineStr);
		StringUtil::Join(result, getTokenDelimiter(), finalList);

		return result;
	}

	CString toString(CGlobeVar::ST_T_VMS_EMAS_BASE& vmsStruct)
	{
		CString result = _T("");
		//Template Id
		CString templateStr = StringUtil::toString(vmsStruct.lTemplateId);

		//Toggle duration
		CString toggleDurationStr = StringUtil::toString(vmsStruct.sToggleDuration);

		//Pic code
		CStringArray picCodeList;
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode1));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode2));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode3));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode4));
		picCodeList.Add(StringUtil::toString(vmsStruct.rPicCode5));
		CString picCodeStr;
		StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);

		//Color code
		CStringArray colorCodeList;
		colorCodeList.Add(vmsStruct.sLineColor1);
		colorCodeList.Add(vmsStruct.sLineColor2);
		colorCodeList.Add(vmsStruct.sLineColor3);
		colorCodeList.Add(vmsStruct.sLineColor4);
		colorCodeList.Add(vmsStruct.sLineColor5);
		colorCodeList.Add(vmsStruct.sLineColor6);
		CString colorCodeStr;
		StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);

		//Text line
		CStringArray textLineList;
		textLineList.Add(vmsStruct.sLine1);
		textLineList.Add(vmsStruct.sLine2);
		textLineList.Add(vmsStruct.sLine3);
		textLineList.Add(vmsStruct.sLine4);
		textLineList.Add(vmsStruct.sLine5);
		textLineList.Add(vmsStruct.sLine6);
		CString textLineStr;
		StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);

		//Final list
		CStringArray finalList;
		finalList.Add(templateStr);
		finalList.Add(toggleDurationStr);
		finalList.Add(picCodeStr);
		finalList.Add(colorCodeStr);
		finalList.Add(textLineStr);
		StringUtil::Join(result, getTokenDelimiter(), finalList);

		return result;
	}

	CString toString(CGlobeVar::ST_COLORVMS_PAGE& vmsStruct)
	{
		CString result = "";
		CStringArray templateTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;
		
		int i = 0;
		for (i = 0; i < 1; ++i)
		{
			templateTokens.Add(StringUtil::toString(vmsStruct.iTemplateId));
			
			//Pic code
			CStringArray picCodeList;
			picCodeList.Add(StringUtil::toString(vmsStruct.iPicCode));
			CString picCodeStr;
			StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);
			picCodeTokens.Add(picCodeStr);
			
			//Color code
			CStringArray colorCodeList;
			colorCodeList.Add(vmsStruct.sLineColor1);
			colorCodeList.Add(vmsStruct.sLineColor2);
			colorCodeList.Add(vmsStruct.sLineColor3);
			CString colorCodeStr;
			StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
			colorCodeTokens.Add(colorCodeStr);
			
			//Text line
			CStringArray textLineList;
			textLineList.Add(vmsStruct.sLine1);
			textLineList.Add(vmsStruct.sLine2);
			textLineList.Add(vmsStruct.sLine3);
			CString textLineStr;
			StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);
			textCodeTokens.Add(textLineStr);
		}
		
		CString templateField = _T("");
		CString picCodeField = _T("");
		CString colorCodeField = _T("");
		CString textCodeField = _T("");
		
		StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
		StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);
		
		CStringArray fieldTokens;
		fieldTokens.Add(templateField);
		fieldTokens.Add(picCodeField);
		fieldTokens.Add(colorCodeField);
		fieldTokens.Add(textCodeField);
		
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);
		
		return result;
	}

	CString toString(CGlobeVar::ST_COLORVMS& vmsStruct)
	{
		CString result = "";
		CString color = vmsStruct.defaultColor;

		long ST_COLOR_AVMS_THREE_LINES_TEMPLATE = 11001;
		long ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE = 11002;
		long ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE = 11003;
		long ST_COLOR_EVMS_THREE_LINES_TEMPLATE = 11004;
		long ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE = 11005;

		CStringArray aPage_Flag,aFlash_mode,aPage_msg;
		CStringArray aMsg;
		CGlobeVar::ST_COLORVMS_PAGE page, blankPage;

		blankPage.Eqt_Id = vmsStruct.eqt_id;
		blankPage.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
		blankPage.iPicCode = 0;
		blankPage.sLine1 = "";
		blankPage.sLine2 = "";
		blankPage.sLine3 = "";
		blankPage.sLineColor1 = "";
		blankPage.sLineColor2 = "";
		blankPage.sLineColor3 = "";
		
		char delimiter = getSTTunnelPageDelimiter();
		
		StringUtil::Split(vmsStruct.page_flag,delimiter,aPage_Flag, false);
		StringUtil::Split(vmsStruct.flash_mode,delimiter,aFlash_mode, false);
		StringUtil::Split(vmsStruct.page_msg,delimiter,aPage_msg, false);

		int numOfPage = aPage_Flag.GetSize();

		CArray < CGlobeVar::ST_COLORVMS_PAGE, CGlobeVar::ST_COLORVMS_PAGE > aCurStatus;

		BOOL isAVMSEquipment = vmsStruct.eqt_id.Find("AVMS")!=-1;

		int i = 0;
		for (i =0 ; i< numOfPage; i++)  {
			aCurStatus.Add(blankPage);
		}

		for (i=0; i< numOfPage; i++) {
			if (aPage_Flag.ElementAt(i) == "G") {
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
				} else {
					page.iTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
				}
				
				StringUtil::Split(aPage_msg.ElementAt(i),vms::getSTTunnelLineDelimiter(),aMsg, false);
				
				page.sPage_Flag = "G";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = atoi(aMsg.ElementAt(0));
				
				page.sLine1 = "";
				page.sLine2 = "";
				page.sLine3 = "";
				
				page.sLineColor1 = "";
				page.sLineColor2 = "";
				page.sLineColor3 = "";
			} else if(aPage_Flag.ElementAt(i) == "T") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);
				
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;
					
					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, color);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, color);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, color);
				} else {
					page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_TEMPLATE;
					
					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, color);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, color);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, color);
				}
				
				page.sPage_Flag = "T";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = -1;
				
			} else if(aPage_Flag.ElementAt(i) == "C") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);
				
				if (isAVMSEquipment)
				{
					continue;
				}
				
				if (pageInfo != 4) {
					continue;
				}
				
				page.sPage_Flag = "C";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = atoi(aMsg.ElementAt(0));
				page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;
				
				vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine1, page.sLineColor1, color);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine2, page.sLineColor2, color);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[3], page.sLine3, page.sLineColor3, color);
			} else {
				continue;;
			}
			
			aCurStatus.SetAt(i,page);
		}


		CStringArray templateTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;

		for (i=0; i<aCurStatus.GetSize(); i++)
		{

			templateTokens.Add(StringUtil::toString(aCurStatus.ElementAt(i).iTemplateId));
			
			//Pic code
			CStringArray picCodeList;
			picCodeList.Add(StringUtil::toString(aCurStatus.ElementAt(i).iPicCode));
			CString picCodeStr;
			StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);
			picCodeTokens.Add(picCodeStr);
			
			//Color code
			CStringArray colorCodeList;
			colorCodeList.Add(aCurStatus.ElementAt(i).sLineColor1);
			colorCodeList.Add(aCurStatus.ElementAt(i).sLineColor2);
			colorCodeList.Add(aCurStatus.ElementAt(i).sLineColor3);
			CString colorCodeStr;
			StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
			colorCodeTokens.Add(colorCodeStr);
			
			//Text line
			CStringArray textLineList;
			textLineList.Add(aCurStatus.ElementAt(i).sLine1);
			textLineList.Add(aCurStatus.ElementAt(i).sLine2);
			textLineList.Add(aCurStatus.ElementAt(i).sLine3);
			CString textLineStr;
			StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);
			textCodeTokens.Add(textLineStr);
		}
		
		CString templateField = _T("");
		CString picCodeField = _T("");
		CString colorCodeField = _T("");
		CString textCodeField = _T("");
		
		StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
		StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);
		
		CStringArray fieldTokens;
		fieldTokens.Add(templateField);
		fieldTokens.Add(picCodeField);
		fieldTokens.Add(colorCodeField);
		fieldTokens.Add(textCodeField);
		
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);
		
		return result;
	}


	CString toString(CGlobeVar::ST_EMASVMS& vmsStruct)
	{
		CStringArray templateTokens;
		CStringArray toggleDurationTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;
		
		int i = 0;
		for (i = 0; i < 3; ++i)
		{
			if (vmsStruct.pages[i].enabled) {
				templateTokens.Add(StringUtil::toString(vmsStruct.pages[i].iTemplateId));
				toggleDurationTokens.Add(StringUtil::toString(vmsStruct.pages[i].iToggleDuration));
				
				//Pic code
				CStringArray picCodeList;
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode1));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode2));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode3));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode4));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode5));
				CString picCodeStr;
				StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);
				picCodeTokens.Add(picCodeStr);
				
				//Color code
				CStringArray colorCodeList;
				colorCodeList.Add(vmsStruct.pages[i].sLineColor1);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor2);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor3);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor4);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor5);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor6);
				CString colorCodeStr;
				StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
				colorCodeTokens.Add(colorCodeStr);
				
				//Text line
				CStringArray textLineList;
				textLineList.Add(vmsStruct.pages[i].sLine1);
				textLineList.Add(vmsStruct.pages[i].sLine2);
				textLineList.Add(vmsStruct.pages[i].sLine3);
				textLineList.Add(vmsStruct.pages[i].sLine4);
				textLineList.Add(vmsStruct.pages[i].sLine5);
				textLineList.Add(vmsStruct.pages[i].sLine6);
				CString textLineStr;
				StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);
				textCodeTokens.Add(textLineStr);
			}
		}
		
		CString templateField = _T("");
		CString toggleDurationField = _T("");
		CString picCodeField = _T("");
		CString colorCodeField = _T("");
		CString textCodeField = _T("");
		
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
		
		CString result = _T(_T(""));
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);
		
		return result;
	}

	CString toString(CGlobeVar::ST_EAVMS& vmsStruct)
	{
		CStringArray templateTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;

		int i = 0;
		for (i = 0; i < 3; ++i)
		{
			if (vmsStruct.pages[i].enabled) {
				templateTokens.Add(StringUtil::toString(vmsStruct.pages[i].iTemplateId));

				//Pic code
				CStringArray picCodeList;
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode1));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode2));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode3));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode4));
				picCodeList.Add(StringUtil::toString(vmsStruct.pages[i].iPicCode5));
				CString picCodeStr;
				StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);
				picCodeTokens.Add(picCodeStr);

				//Color code
				CStringArray colorCodeList;
				colorCodeList.Add(vmsStruct.pages[i].sLineColor1);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor2);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor3);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor4);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor5);
				colorCodeList.Add(vmsStruct.pages[i].sLineColor6);
				CString colorCodeStr;
				StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
				colorCodeTokens.Add(colorCodeStr);

				//Text line
				CStringArray textLineList;
				textLineList.Add(vmsStruct.pages[i].sLine1);
				textLineList.Add(vmsStruct.pages[i].sLine2);
				textLineList.Add(vmsStruct.pages[i].sLine3);
				textLineList.Add(vmsStruct.pages[i].sLine4);
				textLineList.Add(vmsStruct.pages[i].sLine5);
				textLineList.Add(vmsStruct.pages[i].sLine6);
				CString textLineStr;
				StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);
				textCodeTokens.Add(textLineStr);
			}
		}

		CString templateField = _T("");
		CString picCodeField = _T("");
		CString colorCodeField = _T("");
		CString textCodeField = _T("");

		StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
		StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);

		CStringArray fieldTokens;
		fieldTokens.Add(templateField);
		fieldTokens.Add(picCodeField);
		fieldTokens.Add(colorCodeField);
		fieldTokens.Add(textCodeField);

		CString result = _T(_T(""));
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);

		return result;
	}

	/** 
	 * @brief parse PGS VMS text line so VmsViewerCtrl can understand 
	 * 
	 * @param source
	 * @param colorStr
	 * @param textStr
	 *
	 * @example source = _T("^C1ORCHARD ROAD^C2 LN 1" -> colorStr = "11111111111122222", textStr = "ORCHARD ROAD LN 1")
	 */
	void parsePgsVmsTextLine(CString source, CString& colorStr, CString& textStr)
	{
		int oldStrLocation, newStrLocation = 0;

		colorStr = _T("");
		textStr = _T("");
		newStrLocation = source.Find(_T("^C"));
		while (newStrLocation != -1)
		{
			oldStrLocation = newStrLocation;
			if (newStrLocation + 2 < source.GetLength()) //valid string
			{
				//Get color code
				char newcolor = source[newStrLocation+2];

				//Find next segment
				newStrLocation = source.Find(_T("^C"), newStrLocation + 2);
				CString newtext = _T(_T(""));
				if (newStrLocation != -1) //Not the last segment
					newtext = source.Mid(oldStrLocation + 3, newStrLocation -
							oldStrLocation - 3);
				else //Last segment
					newtext = source.Mid(oldStrLocation + 3);

				colorStr += StringUtil::DuplicateChar(newcolor, newtext.GetLength());
				textStr += newtext;
			}
			else //terminate
				newStrLocation = -1;
		}
	}

	/** 
	 * @brief Opposite of parsePgsVmsTextLine()
	 * 
	 * @param dest
	 * @param sourceColorStr
	 * @param sourceTextStr
	 */
	void convertPgsVmsTextLine(CString &dest, CString sourceColorStr, CString
			sourceTextStr)
	{
		if (sourceColorStr.GetLength() == 0)
			return;
		if (sourceColorStr.GetLength() > sourceTextStr.GetLength())
			sourceColorStr = sourceColorStr.Left(sourceTextStr.GetLength());
		dest = _T("");
		char curChar = sourceColorStr[0];
		int count = 0, lastStart = 0;
		for (int i = 0; i < sourceColorStr.GetLength(); ++i)
		{
			if (sourceColorStr[i] == curChar)
				count++;
			else
			{
				dest += _T("^C") + CString(curChar) + sourceTextStr.Mid(lastStart, count); 
				lastStart = i;
				count = 1;
				curChar = sourceColorStr[i];
			}

			if (i == sourceColorStr.GetLength() -1)
			{
				dest += _T("^C") + CString(curChar) + sourceTextStr.Mid(lastStart, count); 
				lastStart = i;
			}
		}
		if (sourceColorStr.GetLength() < sourceTextStr.GetLength())
			dest += _T("^C0") + sourceTextStr.Right(sourceTextStr.GetLength() - sourceColorStr.GetLength());
	}

	CString toString(CGlobeVar::ST_PGSVMS& vmsStruct)
	{
		CStringArray templateTokens;
		CStringArray picCodeTokens;
		CStringArray colorCodeTokens;
		CStringArray textCodeTokens;

		int i = 0;
		for (i = 0; i < 3; ++i)
		{
			if (vmsStruct.pages[i].enabled) {
				if (EquipIdParser::GetPgsEquipType(vmsStruct.Eqt_Id) == _T("VMS1"))
					templateTokens.Add(_T("10001"));
				if (EquipIdParser::GetPgsEquipType(vmsStruct.Eqt_Id) == _T("VMS2"))
					templateTokens.Add(_T("10002"));

				//Pic code
				CStringArray picCodeList;
				picCodeList.Add(_T(""));
				picCodeList.Add(_T(""));
				picCodeList.Add(_T(""));
				picCodeList.Add(_T(""));
				picCodeList.Add(_T(""));
				CString picCodeStr;
				StringUtil::Join(picCodeStr, getLineDelimiter(), picCodeList);
				picCodeTokens.Add(picCodeStr);

				//Color code and text line
				CStringArray colorCodeList;
				CStringArray textLineList;
				
				CString colorStr, textStr;
				//Line 1
				parsePgsVmsTextLine(vmsStruct.pages[i].sLine1, colorStr, textStr);
				colorCodeList.Add(colorStr);
				textLineList.Add(textStr);

				//Line 2
				parsePgsVmsTextLine(vmsStruct.pages[i].sLine2, colorStr, textStr);
				colorCodeList.Add(colorStr);
				textLineList.Add(textStr);

				//Line 3
				parsePgsVmsTextLine(vmsStruct.pages[i].sLine3, colorStr, textStr);
				colorCodeList.Add(colorStr);
				textLineList.Add(textStr);

				if (EquipIdParser::GetPgsEquipType(vmsStruct.Eqt_Id) == _T("VMS1"))
				{
					//Line 4
					parsePgsVmsTextLine(vmsStruct.pages[i].sLine4, colorStr, textStr);
					colorCodeList.Add(colorStr);
					textLineList.Add(textStr);

					//Line 5
					parsePgsVmsTextLine(vmsStruct.pages[i].sLine5, colorStr, textStr);
					colorCodeList.Add(colorStr);
					textLineList.Add(textStr);

					//Line 6
					parsePgsVmsTextLine(vmsStruct.pages[i].sLine6, colorStr, textStr);
					colorCodeList.Add(colorStr);
					textLineList.Add(textStr);
				}

				if (EquipIdParser::GetPgsEquipType(vmsStruct.Eqt_Id) == _T("VMS2"))
				{
					//Line 4
					colorCodeList.Add(_T(""));
					textLineList.Add(_T(""));

					//Line 5
					colorCodeList.Add(_T(""));
					textLineList.Add(_T(""));

					//Line 6
					colorCodeList.Add(_T(""));
					textLineList.Add(_T(""));
				}

				CString colorCodeStr;
				StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
				colorCodeTokens.Add(colorCodeStr);

				CString textLineStr;
				StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);
				textCodeTokens.Add(textLineStr);

			}
		}

		CString templateField = _T(_T(""));
		CString picCodeField = _T(_T(""));
		CString colorCodeField = _T(_T(""));
		CString textCodeField = _T(_T(""));

		StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
		StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
		StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
		StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);

		CStringArray fieldTokens;
		fieldTokens.Add(templateField);
		fieldTokens.Add(picCodeField);
		fieldTokens.Add(colorCodeField);
		fieldTokens.Add(textCodeField);

		CString result = _T("");
		StringUtil::Join(result, getTokenDelimiter(), fieldTokens);

		return result;
	
	}

	CString toString(CGlobeVar::ST_T_VMS1& vmsStruct)
	{
		CString result = _T("");
		//Template Id
		CString templateStr = StringUtil::toString(getVms1TemplateId()); 

		//Pic code
		CString picCodeStr = _T("");

		//Text and color
		CStringArray colorCodeList;
		CStringArray textLineList;
		CString colorStr, textStr;

		//Line 1
		parsePgsVmsTextLine(vmsStruct.sLine1, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 2
		parsePgsVmsTextLine(vmsStruct.sLine2, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 3
		parsePgsVmsTextLine(vmsStruct.sLine3, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 4
		parsePgsVmsTextLine(vmsStruct.sLine4, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 5
		parsePgsVmsTextLine(vmsStruct.sLine5, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 6
		parsePgsVmsTextLine(vmsStruct.sLine6, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		CString colorCodeStr;
		StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
		CString textLineStr;
		StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);

		//Final list
		CStringArray finalList;
		finalList.Add(templateStr);
		finalList.Add(picCodeStr);
		finalList.Add(colorCodeStr);
		finalList.Add(textLineStr);
		StringUtil::Join(result, getTokenDelimiter(), finalList);

		return result;
	}

	CString toString(CGlobeVar::ST_T_VMS2& vmsStruct)
	{
		CString result = _T("");
		//Template Id
		CString templateStr = StringUtil::toString(getVms2TemplateId()); 

		//Pic code
		CString picCodeStr = _T("");

		//Text and color
		CStringArray colorCodeList;
		CStringArray textLineList;
		CString colorStr, textStr;

		//Line 1
		parsePgsVmsTextLine(vmsStruct.sLine1, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 2
		parsePgsVmsTextLine(vmsStruct.sLine2, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		//Line 3
		parsePgsVmsTextLine(vmsStruct.sLine3, colorStr, textStr);
		colorCodeList.Add(colorStr);
		textLineList.Add(textStr);

		CString colorCodeStr;
		StringUtil::Join(colorCodeStr, getLineDelimiter(), colorCodeList);
		CString textLineStr;
		StringUtil::Join(textLineStr, getLineDelimiter(), textLineList);

		//Final list
		CStringArray finalList;
		finalList.Add(templateStr);
		finalList.Add(picCodeStr);
		finalList.Add(colorCodeStr);
		finalList.Add(textLineStr);
		StringUtil::Join(result, getTokenDelimiter(), finalList);

		return result;
	}

	//This method only apply for strings that output from VmsViewerCtrl::exportToString()
	//Information like dimMode, dimLvl, DisplayMode, toggleMode are not
	//included in the source string
	void fromString(CGlobeVar::ST_EMASVMS& vmsStruct, CString source)
	{
		CIWErrorLog log;
		CStringArray fieldTokens;
		StringUtil::Split(source, getTokenDelimiter(), fieldTokens);

		if (5 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 5 fields: ");
			out += source;
			log.Trace("fromString(CGlobeVar::ST_EMASVMS&, CString)", out);
			AfxMessageBox(out);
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
				for(i = 0; i < noTemplatePage; i += 1)
				{
					if (i < 3)
					{
						vmsStruct.pages[i].enabled = true;

						//Set template
						vmsStruct.pages[i].iTemplateId = strtol(templateTokens.GetAt(i), NULL, 10);

						//Set toggle duration
						short toggleDuration = strtol(toggleDurationTokens.GetAt(i), NULL, 10);

						if (toggleDuration < 2)
						{
							log.TraceFormat("VmsUtil::fromString", "Invalid toggle duration: %ld", toggleDuration);
							toggleDuration = 2;
						}
						else if (toggleDuration > 60)
						{
							log.TraceFormat("VmsUtil::fromString", "Invalid toggle duration: %ld", toggleDuration);
							toggleDuration = 60;
						}

						vmsStruct.pages[i].iToggleDuration = toggleDuration;

						//Set pics
						CString picListStr = picCodeTokens.GetAt(i);
						CStringArray picList; 
						StringUtil::Split(picListStr, getLineDelimiter(), picList);
						while (picList.GetSize() < 5)
							picList.Add(_T("0"));
						vmsStruct.pages[i].iPicCode1 = strtol(picList.GetAt(0), NULL, 10);
						vmsStruct.pages[i].iPicCode2 = strtol(picList.GetAt(1), NULL, 10);
						vmsStruct.pages[i].iPicCode3 = strtol(picList.GetAt(2), NULL, 10);
						vmsStruct.pages[i].iPicCode4 = strtol(picList.GetAt(3), NULL, 10);
						vmsStruct.pages[i].iPicCode5 = strtol(picList.GetAt(4), NULL, 10);

						//Set colors
						CString colorListStr = colorCodeTokens.GetAt(i);
						CStringArray colorList;
						StringUtil::Split(colorListStr, getLineDelimiter(), colorList);
						while (colorList.GetSize() < 6)
							colorList.Add(_T(""));
						vmsStruct.pages[i].sLineColor1 = colorList.GetAt(0);
						vmsStruct.pages[i].sLineColor2 = colorList.GetAt(1);
						vmsStruct.pages[i].sLineColor3 = colorList.GetAt(2);
						vmsStruct.pages[i].sLineColor4 = colorList.GetAt(3);
						vmsStruct.pages[i].sLineColor5 = colorList.GetAt(4);
						vmsStruct.pages[i].sLineColor6 = colorList.GetAt(5);

						//Set text
						CString textListStr = textCodeTokens.GetAt(i);
						CStringArray textList;
						StringUtil::Split(textListStr, getLineDelimiter(), textList);
						while (textList.GetSize() < 6)
							textList.Add(_T(""));
						vmsStruct.pages[i].sLine1 = textList.GetAt(0);
						vmsStruct.pages[i].sLine2 = textList.GetAt(1);
						vmsStruct.pages[i].sLine3 = textList.GetAt(2);
						vmsStruct.pages[i].sLine4 = textList.GetAt(3);
						vmsStruct.pages[i].sLine5 = textList.GetAt(4);
						vmsStruct.pages[i].sLine6 = textList.GetAt(5);
					}
				}
			}
			else {
				AfxMessageBox(_T("vms::fromString() - Number of tokens in each field mismatches"));
			}
		}
	}

	//This method only apply for strings that output from VmsViewerCtrl::exportToString()
	//Information like dimMode, dimLvl, DisplayMode, toggleMode are not
	//included in the source string
	void fromString(CGlobeVar::ST_EAVMS& vmsStruct, CString source)
	{
		CIWErrorLog log;
		CStringArray fieldTokens;
		StringUtil::Split(source, getTokenDelimiter(), fieldTokens);

		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 4 fields: ");
			out += source;
			log.Trace("fromString(CGlobeVar::ST_EAVMS&, CString)", out);
			AfxMessageBox(out);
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
				for(i = 0; i < noTemplatePage; i += 1)
				{
					if (i < 3)
					{
						vmsStruct.pages[i].enabled = true;

						//Set template
						vmsStruct.pages[i].iTemplateId = strtol(templateTokens.GetAt(i), NULL, 10);

						//Set pics
						CString picListStr = picCodeTokens.GetAt(i);
						CStringArray picList; 
						StringUtil::Split(picListStr, getLineDelimiter(), picList);
						while (picList.GetSize() < 5)
							picList.Add(_T("0"));
						vmsStruct.pages[i].iPicCode1 = strtol(picList.GetAt(0), NULL, 10);
						vmsStruct.pages[i].iPicCode2 = strtol(picList.GetAt(1), NULL, 10);
						vmsStruct.pages[i].iPicCode3 = strtol(picList.GetAt(2), NULL, 10);
						vmsStruct.pages[i].iPicCode4 = strtol(picList.GetAt(3), NULL, 10);
						vmsStruct.pages[i].iPicCode5 = strtol(picList.GetAt(4), NULL, 10);

						//Set colors
						CString colorListStr = colorCodeTokens.GetAt(i);
						CStringArray colorList;
						StringUtil::Split(colorListStr, getLineDelimiter(), colorList);
						while (colorList.GetSize() < 6)
							colorList.Add(_T(""));
						vmsStruct.pages[i].sLineColor1 = colorList.GetAt(0);
						vmsStruct.pages[i].sLineColor2 = colorList.GetAt(1);
						vmsStruct.pages[i].sLineColor3 = colorList.GetAt(2);
						vmsStruct.pages[i].sLineColor4 = colorList.GetAt(3);
						vmsStruct.pages[i].sLineColor5 = colorList.GetAt(4);
						vmsStruct.pages[i].sLineColor6 = colorList.GetAt(5);

						//Set text
						CString textListStr = textCodeTokens.GetAt(i);
						CStringArray textList;
						StringUtil::Split(textListStr, getLineDelimiter(), textList);
						while (textList.GetSize() < 6)
							textList.Add(_T(""));
						vmsStruct.pages[i].sLine1 = textList.GetAt(0);
						vmsStruct.pages[i].sLine2 = textList.GetAt(1);
						vmsStruct.pages[i].sLine3 = textList.GetAt(2);
						vmsStruct.pages[i].sLine4 = textList.GetAt(3);
						vmsStruct.pages[i].sLine5 = textList.GetAt(4);
						vmsStruct.pages[i].sLine6 = textList.GetAt(5);
					}
				}
			}
			else {
				AfxMessageBox(_T("vms::fromString() - Number of tokens in each field mismatches"));
			}
		}
	}

	void fromString(CGlobeVar::ST_PGSVMS& vmsStruct, CString source)
	{
		CIWErrorLog log;
		CStringArray fieldTokens;
		StringUtil::Split(source, getTokenDelimiter(), fieldTokens);

		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 4 fields: ");
			out += source;
			log.Trace("fromString(CGlobeVar::ST_PGSVMS&, CString)", out);
			AfxMessageBox(out);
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
				for(i = 0; i < noTemplatePage; i += 1)
				{
					if (i < 3)
					{
						vmsStruct.pages[i].enabled = true;

						//Set colors and text
						CString colorListStr = colorCodeTokens.GetAt(i);
						CStringArray colorList;
						StringUtil::Split(colorListStr, getLineDelimiter(), colorList);
						CString textListStr = textCodeTokens.GetAt(i);
						CStringArray textList;
						StringUtil::Split(textListStr, getLineDelimiter(), textList);

						while (colorList.GetSize() < 6)
							colorList.Add(_T(_T("")));
						while (textList.GetSize() < 6)
							textList.Add(_T(_T("")));

						convertPgsVmsTextLine(vmsStruct.pages[i].sLine1, colorList.GetAt(0), textList.GetAt(0));
						convertPgsVmsTextLine(vmsStruct.pages[i].sLine2, colorList.GetAt(1), textList.GetAt(1));
						convertPgsVmsTextLine(vmsStruct.pages[i].sLine3, colorList.GetAt(2), textList.GetAt(2));
						convertPgsVmsTextLine(vmsStruct.pages[i].sLine4, colorList.GetAt(3), textList.GetAt(3));
						convertPgsVmsTextLine(vmsStruct.pages[i].sLine5, colorList.GetAt(4), textList.GetAt(4));
						convertPgsVmsTextLine(vmsStruct.pages[i].sLine6, colorList.GetAt(5), textList.GetAt(5));
					}
				}
			}
			else {
				AfxMessageBox(_T("vms::fromString() - Number of tokens in each field mismatches"));
			}
		}
	}
	/** 
	 * @brief Source string -> vmsStruct
	 * 
	 * @param vmsStruct
	 * @param source
	 *
	 * @note vmsStruct's page length needs to be initialized
	 */
	void fromString(itransport::EAPageDataSeq& vmsStruct, CString source)
	{
		CIWErrorLog log;
		CStringArray fieldTokens;
		StringUtil::Split(source, getTokenDelimiter(), fieldTokens);

		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 4 fields: ");
			out += source;
			log.Trace("fromString(itransport::EAPageDataSeq&, CString)", out);
			throw VmsException(out);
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
				if (vmsStruct.length() != noTemplatePage)
				{
					throw VmsException(_T("EAPageDataSeq's length uninitialized or wrong size: ") + StringUtil::toString((long)vmsStruct.length()));
				}
				for(i = 0; i < noTemplatePage; i += 1)
				{
					int j = 0;

					//Set template
					vmsStruct[i].templateID = strtol(templateTokens.GetAt(i), NULL, 10);

					//Set pics
					CString picListStr = picCodeTokens.GetAt(i);
					if (picListStr.GetLength() == 0)
						vmsStruct[i].pictoID.length(0);
					else
					{
						CStringArray picList; 
						StringUtil::Split(picListStr, getLineDelimiter(), picList);
						vmsStruct[i].pictoID.length(picList.GetSize());
						for(j = 0; j < picList.GetSize(); ++j)
						{
							vmsStruct[i].pictoID[j] = strtol(picList.GetAt(j), NULL, 10); 
						}
					}

					//Set colors and text
					CString colorListStr = colorCodeTokens.GetAt(i);
					CStringArray colorList;
					StringUtil::Split(colorListStr, getLineDelimiter(), colorList);

					CString textListStr = textCodeTokens.GetAt(i);
					CStringArray textList;
					StringUtil::Split(textListStr, getLineDelimiter(), textList);

					if ((colorListStr == _T(_T("")) && (textListStr == _T(""))))
						vmsStruct[i].lineSeq.length(0);
					else 
					{
						if (colorList.GetSize() != textList.GetSize())
							throw VmsException(_T("Number of color and text fields mismatches"));
						else
						{
							vmsStruct[i].lineSeq.length(colorList.GetSize());
							for (j = 0; j < colorList.GetSize(); ++j)
							{
								vmsStruct[i].lineSeq[j].colorMsg = colorList.GetAt(j);
								vmsStruct[i].lineSeq[j].textMsg = textList.GetAt(j);
							}
						}
					}

				}
			}
			else {
				throw VmsException(_T("vms::fromString() - Number of tokens in each field mismatches"));
			}
		}
	}

	void fromString(itransport::PGSPageDataSeq& vmsStruct, CString source)
	{
		CStringArray fieldTokens;
		StringUtil::Split(source, getTokenDelimiter(), fieldTokens);

		if (4 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contain 4 fields: ");
			out += source;
			throw VmsException(out);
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
				vmsStruct.length(noTemplatePage);
				for(i = 0; i < noTemplatePage; i += 1)
				{
					//Set colors and text
					CString colorListStr = colorCodeTokens.GetAt(i);
					CStringArray colorList;
					StringUtil::Split(colorListStr, getLineDelimiter(), colorList);

					CString textListStr = textCodeTokens.GetAt(i);
					CStringArray textList;
					StringUtil::Split(textListStr, getLineDelimiter(), textList);

					if (colorList.GetSize() != textList.GetSize())
						throw VmsException(_T("Number of color and text fields mismatches"));
					else
					{
						vmsStruct[i].lineTextSeq.length(colorList.GetSize());
						for (int j = 0; j < colorList.GetSize(); ++j)
						{
							//Take the first charater only for color str
							vmsStruct[i].lineTextSeq[j].colorMsg = colorList.GetAt(j).Left(1);
							vmsStruct[i].lineTextSeq[j].textMsg = textList.GetAt(j);
						}
					}

				}
			}
			else {
				throw VmsException(_T("vms::fromString() - Number of tokens in each field mismatches"));
			}
		}
	}

	void fromString(itransport::EMAS_VMS_Page_Seq& vmsStruct, CString source)
	{
		CIWErrorLog log;
		log.TraceFormat("fromString(itransport::EMAS_VMS_Page_Seq&, CString)", "start. Source - [%s]", source);

		CStringArray fieldTokens;
		StringUtil::Split(source, getTokenDelimiter(), fieldTokens);

		if (5 != fieldTokens.GetSize()) {
			CString out;
			out = _T("The encoded string must contains 5 fields: ");
			out += source;
			log.Trace("fromString(itransport::EMAS_VMS_Page_Seq&, CString)", out);
			throw VmsException(out);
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
				if (vmsStruct.length() < noTemplatePage)
				{
					throw VmsException(_T("EMAS_VMS_Page_Seq's length uninitialized or wrong size: ") + StringUtil::toString((long)vmsStruct.length()));
				}
				for(i = 0; i < noTemplatePage; i += 1)
				{
					int j = 0;

					//Set template
					vmsStruct[i].templateId = strtol(templateTokens.GetAt(i), NULL, 10);

					//Set toggle duration
					vmsStruct[i].toggleTime = strtol(toggleDurationTokens.GetAt(i), NULL, 10);

					//Set pics
					CString picListStr = picCodeTokens.GetAt(i);
					CStringArray picList, tmpList;
					for (j = 0; j < 5; j++)
					{
						picList.Add("-1");
					}

					if (picListStr.GetLength() > 0)
					{
						StringUtil::Split(picListStr, getLineDelimiter(), tmpList);
						for(j = 0; j < tmpList.GetSize() && j < picList.GetSize(); ++j)
						{
							picList.SetAt(j, tmpList.GetAt(j));
						}
					}

					vmsStruct[i].PicCode1 = strtol(picList.GetAt(0), NULL, 10);
					vmsStruct[i].PicCode2 = strtol(picList.GetAt(1), NULL, 10);
					vmsStruct[i].PicCode3 = strtol(picList.GetAt(2), NULL, 10);
					vmsStruct[i].PicCode4 = strtol(picList.GetAt(3), NULL, 10);
					vmsStruct[i].PicCode5 = strtol(picList.GetAt(4), NULL, 10);

					//Set colors
					CString colorListStr = colorCodeTokens.GetAt(i);
					tmpList.RemoveAll();
					CStringArray colorList;
					for (j = 0; j < 6; j++)
					{
						colorList.Add("");
					}

					StringUtil::Split(colorListStr, getLineDelimiter(), tmpList);
					for(j = 0; j < tmpList.GetSize() && j < colorList.GetSize(); ++j)
					{
						colorList.SetAt(j, tmpList.GetAt(j));
					}

					vmsStruct[i].LineColor1 = colorList.GetAt(0);
					vmsStruct[i].LineColor2 = colorList.GetAt(1);
					vmsStruct[i].LineColor3 = colorList.GetAt(2);
					vmsStruct[i].LineColor4 = colorList.GetAt(3);
					vmsStruct[i].LineColor5 = colorList.GetAt(4);
					vmsStruct[i].LineColor6 = colorList.GetAt(5);

					//Set text
					CString textListStr = textCodeTokens.GetAt(i);
					tmpList.RemoveAll();
					CStringArray textList;
					for (j = 0; j < 6; j++)
					{
						textList.Add("");
					}

					StringUtil::Split(textListStr, getLineDelimiter(), tmpList);
					for(j = 0; j < tmpList.GetSize() && j < textList.GetSize(); ++j)
					{
						textList.SetAt(j, tmpList.GetAt(j));
					}

					vmsStruct[i].Line1 = textList.GetAt(0);
					vmsStruct[i].Line2 = textList.GetAt(1);
					vmsStruct[i].Line3 = textList.GetAt(2);
					vmsStruct[i].Line4 = textList.GetAt(3);
					vmsStruct[i].Line5 = textList.GetAt(4);
					vmsStruct[i].Line6 = textList.GetAt(5);
				}
			}
			else {
				throw VmsException(_T("vms::fromString(itransport::EMAS_VMS_Page_Seq&, CString) - Number of tokens in each field mismatches"));
			}
		}

		log.Trace("fromString(itransport::EMAS_VMS_Page_Seq&, CString)", "end.");
	}

	CString extractFlash(CGlobeVar::ST_EMASVMS& vmsStruct)
	{
		CString result = _T("");
		CStringArray flashList;
		for (int i = 0; i < 3; ++i)
		{
			if (vmsStruct.pages[i].enabled)
			{
				flashList.Add(StringUtil::toString(vmsStruct.pages[i].iPageMode));
			}
		}

		StringUtil::Join(result, getPageDelimiter(), flashList);
		CIWErrorLog log;
		log.TraceFormat("extractFlash", "Result string - [%s]", result);
		return result;
	}

	CString extractFlash(CGlobeVar::ST_EAVMS& vmsStruct)
	{
		CString result = _T("");
		CStringArray flashList;
		for (int i = 0; i < 3; ++i)
			if (vmsStruct.pages[i].enabled)
				flashList.Add(StringUtil::toString(vmsStruct.pages[i].iPageMode));
		StringUtil::Join(result, getPageDelimiter(), flashList);
		return result;
	}

	void applyFlash(CGlobeVar::ST_EMASVMS& vmsStruct, CString flashStr)
	{
		CStringArray flashList;
		StringUtil::Split(flashStr, getPageDelimiter(), flashList);
		for (int i = 0; i < flashList.GetSize(); ++i)
		{
			vmsStruct.pages[i].iPageMode = strtol(flashList[i], NULL, 10);
		}
	}

	void applyFlash(CGlobeVar::ST_EAVMS& vmsStruct, CString flashStr)
	{
		CStringArray flashList;
		StringUtil::Split(flashStr, getPageDelimiter(), flashList);
		for (int i = 0; i < flashList.GetSize(); ++i)
		{
			vmsStruct.pages[i].iPageMode = strtol(flashList[i], NULL, 10);
		}
	}

	CString getEaOpeStatusString(int opeStatusCode)
	{
		if (opeStatusCode == 0)
			return _T("Error");
		else if (opeStatusCode == 2)
			return _T("Normal");
		else if (opeStatusCode == 3)
			return _T("Local Control Mode");
		else
			return _T("Unknown");
	}

	CString getEaReplyStatusString(int replyStatusCode)
	{
		if (replyStatusCode == 0)
			return _T("Ok");
		else if (replyStatusCode == 99)
			return _T("Time out");
		else
			return _T("Failed");
	}

	CString getEmasReplyStatusString(int replyStatusCode)
	{
		if (replyStatusCode == 0)
			return _T("Ok");
		else if (replyStatusCode == 99)
			return _T("Time out");
		else
			return _T("Failed");
	}

	CString getPgsOpeStatusString(int opeStatusCode)
	{
		if (opeStatusCode == 0)
			return _T("Error");
		else if (opeStatusCode == 1)
			return _T("Off");
		else if (opeStatusCode == 2)
			return _T("Normal");
		else
			return _T("Unknown");
	}

	CString getPgsReplyStatusString(int replyStatusCode)
	{
		if (replyStatusCode == 0)
			return _T("Ok");
		else if (replyStatusCode == 99)
			return _T("Time out");
		else
			return _T("Failed");
	}

	CString getPgsMsgMode(int msgMode)
	{
		if (msgMode == 0)
			return _T("Revert PGS info");
		if (msgMode == 1)
			return _T("3 pages traffic info");
		else if (msgMode == 2)
			return _T("1 page traffic info");
		else
			return _T("Unknown");
	}

	CString getPgsDisplayMode(int displayMode)
	{
		if (displayMode == 0)
			return _T("Toggling");
		else if (displayMode == 1)
			return _T("Scrolling");
		else if (displayMode == 2)
			return _T("Flashing");
		else
			return _T("Unknown");
	}

	void getConnectingEACZone(byte& zoneID)
	{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

		int newZoneID;
		int tmpzZoneID = -1;
		
		newZoneID = 256 - zoneID;
		
		CString zoneStr;
		zoneStr.Format("%d", newZoneID);
		
		int eacZoneFirst, eacZoneSecond;
		
		eacZoneFirst = atoi("5" + zoneStr.Left(1));
		eacZoneSecond = atoi("5" + zoneStr.Right(1));
		
		int iZoneID;
		for (int j = 0; j < pFrame->m_Globe.stInitZone.iTotalItems; j++) {
			iZoneID = atoi(pFrame->m_Globe.stInitZone.sZoneID[j]);
			
			if (iZoneID == eacZoneFirst)
			{
				tmpzZoneID = eacZoneFirst;
				break;
			} else if (iZoneID == eacZoneSecond){
				tmpzZoneID = eacZoneSecond;
				break;
			} 		
		}
		
		if (tmpzZoneID == -1)
		{
			tmpzZoneID = eacZoneFirst;
		}
		
		zoneID = tmpzZoneID;
	}
}

