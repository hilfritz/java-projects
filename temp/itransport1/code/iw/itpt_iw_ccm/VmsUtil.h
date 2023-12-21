#ifndef __VMS_UTIL_H__
#define __VMS_UTIL_H__
#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

struct CGlobeVar::ST_T_VMS_BASE;
enum { MSG_MODE_REVERT, MSG_MODE_3_PAGES, MSG_MODE_1_PAGE };
namespace vms
{
	class VmsContainer;
	class VmsPage;
	class VmsViewerCtrl;

	CString getSTVMSColorCode(CString color);
	int getSTVMSColorIndex(CString defaultColor);
	void initSTVmsPalette(VmsViewerCtrl& ctrl, CString defaultColor);
	void initEmasVmsPalette(VmsViewerCtrl& ctrl);
	void initEaVmsPalette(VmsViewerCtrl& ctrl);
	void initPgsVmsPalette(VmsViewerCtrl& ctrl);
	CString getPicFileName(CString picCode, CString eqtType);
	CString getPicFileName(int picCode, CString eqtType);
	//CString getTemplateFileName(CString templateId);
	CString getTemplateContent(CString templateId);
	CString getTemplateName(CString templateId);
	void getTemplateIdList(CString equipType, CStringArray& alist);
	void getTemplateList(CString equipType, CStringArray& alist);
	void getTemplateList(CString equipType, std::vector<CString> templateIdList, CStringArray& alist);
	CString getTemplateId(const CString& templateName);
	CString getBlankTemplateName(CString equipType);
	int getVms1TemplateId();
	int getVms2TemplateId();
	CString decodeTemplateId(const CString& encodedStr);
	CString decodeEmasTemplateId(const CString& encodedStr);
	CString decodeSGTVMSTemplateId(const CString& encodedStr);
	void getMainPictoSize(CString templateName, int& width, int& height);
	CString getBlankPictoId(int width, int height);
	CString getEaToggleModeName(int toggleMode);
	int getEaToggleModeCode(CString toggleModeName);
	CString getEmasToggleModeName(int toggleMode);
	CString getSTColorVMSToggleModeName(int toggleMode);
	int getEmasToggleModeCode(CString toggleModeName);
	CString getEmasDimModeName(int dimMode);
	CString getSTColorVMSDimModeName(CString dimMode);
	int getEmasDimModeCode(CString dimMode);
	CString getEaDimModeName(int dimMode);
	int getEaDimModeCode(CString dimMode);
	CString getFlashName(int flashCode);
	CString getSTColorVMSFlashName(int flashCode);
	int getFlashCode(CString flashName);
	int getSTColorVMSFlashCode(CString flashName);
	CString extractContentEAVMS(CString encodedStr);
	CString RemoveSTColorCode(CString msg);
	CString extractContentEMASVMS(CString encodedStr);
	CString extractContentPGSVMS(CString encodedStr);
	CString getDefaultTIP();
	CString getDefaultTIPPage();
	CString getBlankTIPPage();
	CString getDefaultTIPTemplateId();
	CString getDefaultTIPTemplateId(bool hybrid);
	CString getDefaultTEP();
	CString getDefaultTEPPage();
	CString getBlankTEPPage();
	CString getDefaultTEPTemplateId();
	CString getDefaultTEPTemplateId(bool hybrid);
	CString getDefaultTTP();
	CString getDefaultTTPPage();
	CString getDefaultSGTAVMS();
	CString getDefaultSGTAVMSPage();
	CString getDefaultSGTEVMS();
	CString getDefaultSGTEVMSPage();
	CString getDefaultSGTAVMSTemplateId();
	CString getDefaultSGTEVMSTemplateId();
	CString getDefaultTTPHybridPage();
	CString getBlankTTPPage();
	CString getBlankSGTAVMSPage();
	CString getBlankSGTEVMSPage();
	CString getDefaultTTPTemplateId();
	CString getDefaultTTPTemplateId(bool hybrid);
	CString getDefaultTSP();
	CString getDefaultTSPPage();
	CString getBlankTSPPage();
	CString getDefaultTSPTemplateId();
	CString getDefaultTIC();
	CString getDefaultTICPage();
	CString getBlankTICPage();
	CString getDefaultTICTemplateId();
	CString getDefaultRVMS();
	CString getDefaultVMS1();
	CString getDefaultVMS2();
	CString getDefaultRVMSPage();
	CString getDefaultCVMS();
	CString getDefaultRVMSTemplateId();
	CString getDefaultCVMSTemplateId();
	CString toString(CGlobeVar::ST_T_COLORVMS_PAGE&);
	CString toString(CGlobeVar::ST_COLORVMS&);
	CString toString(CGlobeVar::ST_COLORVMS_PAGE&);
	CString toString(CGlobeVar::ST_T_VMS_BASE&);
	CString toString(CGlobeVar::ST_T_VMS_EMAS_BASE&);
	CString toString(CGlobeVar::ST_T_VMS1&);
	CString toString(CGlobeVar::ST_T_VMS2&);
	CString toString(CGlobeVar::ST_EMASVMS& vmsStruct);
	CString toString(CGlobeVar::ST_EAVMS& vmsStruct);
	CString toString(CGlobeVar::ST_PGSVMS& vmsStruct);
	CString extractFlash(CGlobeVar::ST_EMASVMS& vmsStruct);
	CString extractFlash(CGlobeVar::ST_EAVMS& vmsStruct);
	void applyFlash(CGlobeVar::ST_EMASVMS& vmsStruct, CString flashStr);
	void applyFlash(CGlobeVar::ST_EAVMS& vmsStruct, CString flashStr);
	void fromString(CGlobeVar::ST_EMASVMS&, CString source);
	void fromString(CGlobeVar::ST_EAVMS&, CString source);
	void fromString(CGlobeVar::ST_PGSVMS&, CString source);
	void fromString(itransport::EAPageDataSeq&, CString source);
	void fromString(itransport::PGSPageDataSeq&, CString source);
	void fromString(itransport::EMAS_VMS_Page_Seq&, CString source);
	void Output2Bmp(VmsPage* page, CString fileName);
	void OutputActual2Bmp(VmsPage* page, CString fileName);
	char getLineDelimiter();
	char getSTTunnelLineDelimiter();
	char getSTTunnelPageDelimiter();
	char getPageDelimiter();
	char getTokenDelimiter();
	char getEMASDimDelimiter();
	char getSTColorVMSDimDelimiter();
	char getEMASMsgDelimiter();
	int getMainPictoCode(const CString& encodedStr);

	void GetSGTLineMSGContentAndColorCode(CString message, CString& lineContent, CString& lineColor, CString defaultColor);
	CString GetColorDescFromName(CString colorStr);
	CString FormSTColorVMSPageMsg(CString message);
	CString FormSTColorVMSColorMsg(CString line, CString color);
	CString GetSTColorVMSColorDesc(char code);

	void setRGB(int color, int& R, int& G, int&B);
	int getColor(int R, int G, int B);
	void parsePgsVmsTextLine(CString source, CString& colorStr, CString& textStr);
	void convertPgsVmsTextLine(CString& dest, CString sourceColorStr, CString
			sourceTextStr);
	CString getPgsDimModeName(int dimMode);
	int getPgsDimModeCode(CString dimMode);
	CString getEaOpeStatusString(int opeStatusCode);
	CString getEaReplyStatusString(int replyStatusCode);
	CString getEmasReplyStatusString(int replyStatusCode);
	CString getPgsOpeStatusString(int opeStatusCode);
	CString getPgsReplyStatusString(int replyStatusCode);
	CString getPgsMsgMode(int msgMode);
	CString getPgsDisplayMode(int displayMode);

	void getConnectingEACZone(byte& zoneID);
}
#endif // __VMS_UTIL_H__
