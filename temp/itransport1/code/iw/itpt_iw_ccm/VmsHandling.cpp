// VmsHandling.cpp: implementation of the VmsHandling class.
//
//////////////////////////////////////////////////////////////////////
#include "stdafx.h"
#include "iw.h"
#include "VmsHandling.h"
#include "VmsViewerCtrl.h"
#include "VmsUtil.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VmsHandling* VmsHandling::instance = NULL;

VmsHandling::VmsHandling()
{
	m_ConfigFile.SetConfigFile(CGlobeVar::CCM_PATH + "Setting.cfg");
	_bstr_t sGisPath;
	if (!m_ConfigFile.GetTagValue("[GIS VMS path]", sGisPath))
		m_gisPath = CGlobeVar::CCM_PATH + "\\VMS\\";
	else
		m_gisPath = (char *)sGisPath;
	CIWErrorLog log;
	log.Message("VmsHandling()", "GIS VMS path set to " + m_gisPath);
}

VmsHandling* VmsHandling::getInstance()
{
	if (!instance)
		return new VmsHandling();
	else
		return instance;
}

static void ConvertVms1Data(const itransport::VMS1_Status& _val, CGlobeVar::ST_VMS1& status)
{
	status.iVmsStat = _val.vmsStat; 
	status.iBrightLvl = _val.brightLvl;
	status.iDimMode = _val.dimMode;
	status.iMessageMode = _val.messageMode;
	status.iDisplayMode = _val.displayMode;
	status.iToggleTime = _val.toggleTime;
	status.iScrollingTime = _val.ScrollingTime;
	status.bSchedule = _val.schedule;
	status.lStartTime = _val.startTime;
	status.lEndTime = _val.endTime;

	if (_val.pages.length() < 3)
	{
		//Reset
		for (int i = 0; i < 3; ++i)
			status.pages[i].enabled = false;

		//Enable only available pages
		for (int j = 0; j < _val.pages.length(); ++j) {
			status.pages[j].enabled = true;
			status.pages[j].sLine1 = _val.pages[j].Line1;
			status.pages[j].sLine2 = _val.pages[j].Line2;
			status.pages[j].sLine3 = _val.pages[j].Line3;
			status.pages[j].sLine4 = _val.pages[j].Line4;
			status.pages[j].sLine5 = _val.pages[j].Line5;
			status.pages[j].sLine6 = _val.pages[j].Line6;
		}
	}
	else {
		for (int i = 0; i < 3; ++i)
		{
			status.pages[i].enabled = true;
			status.pages[i].sLine1 = _val.pages[i].Line1;
			status.pages[i].sLine2 = _val.pages[i].Line2;
			status.pages[i].sLine3 = _val.pages[i].Line3;
			status.pages[i].sLine4 = _val.pages[i].Line4;
			status.pages[i].sLine5 = _val.pages[i].Line5;
			status.pages[i].sLine6 = _val.pages[i].Line6;
		}
	}

}

static void ConvertVms2Data(const itransport::VMS2_Status& _val, CGlobeVar::ST_VMS2& status)
{
	status.iVmsStat = _val.vmsStat; 
	status.iBrightLvl = _val.brightLvl;
	status.iDimMode = _val.dimMode;
	status.iMessageMode = _val.messageMode;
	status.iDisplayMode = _val.displayMode;
	status.iToggleTime = _val.toggleTime;
	status.iScrollingTime = _val.ScrollingTime;
	status.bSchedule = _val.schedule;
	status.lStartTime = _val.startTime;
	status.lEndTime = _val.endTime;

	if (_val.pages.length() < 3)
	{
		//Reset
		for (int i = 0; i < 3; ++i)
			status.pages[i].enabled = false;

		//Enable only available pages
		for (int j = 0; j < _val.pages.length(); ++j) {
			status.pages[j].enabled = true;
			status.pages[j].sLine1 = _val.pages[j].Line1;
			status.pages[j].sLine2 = _val.pages[j].Line2;
			status.pages[j].sLine3 = _val.pages[j].Line3;
			status.pages[j].sLine4 = _val.pages[j].Line4;
			status.pages[j].sLine5 = _val.pages[j].Line5;
			status.pages[j].sLine6 = _val.pages[j].Line6;
		}
	}
	else {
		for (int i = 0; i < 3; ++i)
		{
			status.pages[i].enabled = true;
			status.pages[i].sLine1 = _val.pages[i].Line1;
			status.pages[i].sLine2 = _val.pages[i].Line2;
			status.pages[i].sLine3 = _val.pages[i].Line3;
			status.pages[i].sLine4 = _val.pages[i].Line4;
			status.pages[i].sLine5 = _val.pages[i].Line5;
			status.pages[i].sLine6 = _val.pages[i].Line6;
		}
	}
}

static void ConvertRvmsData(const itransport::RVMS_Status& _val, CGlobeVar::ST_RVMS& status)
{
	status.iVmsStat = _val.vmsStat; 
	status.iDimMode = _val.dimMode;
	status.iDimLvl = _val.dimLvl;
	status.iDisplayMode = _val.displayMode;
	status.iToggleMode = _val.toggleMode;

	if (_val.pages.length() < 3)
	{
		//Reset
		for (int i = 0; i < 3; ++i)
			status.pages[i].enabled = false;

		//Enable only available pages
		for (int j = 0; j < _val.pages.length(); ++j) {
			status.pages[j].enabled = true;
			status.pages[j].iPageMode = _val.pages[j].pageMode;
			status.pages[j].iTemplateId = _val.pages[j].templateId;

			status.pages[j].sLine1 = _val.pages[j].Line1;
			status.pages[j].sLine2 = _val.pages[j].Line2;
			status.pages[j].sLine3 = _val.pages[j].Line3;
			status.pages[j].sLine4 = _val.pages[j].Line4;
			status.pages[j].sLine5 = _val.pages[j].Line5;
			status.pages[j].sLine6 = _val.pages[j].Line6;
			status.pages[j].sLineColor1 = _val.pages[j].LineColor1;
			status.pages[j].sLineColor2 = _val.pages[j].LineColor2;
			status.pages[j].sLineColor3 = _val.pages[j].LineColor3;
			status.pages[j].sLineColor4 = _val.pages[j].LineColor4;
			status.pages[j].sLineColor5 = _val.pages[j].LineColor5;
			status.pages[j].sLineColor6 = _val.pages[j].LineColor6;
			status.pages[j].iPicCode1 = _val.pages[j].PicCode1;
			status.pages[j].iPicCode2 = _val.pages[j].PicCode2;
			status.pages[j].iPicCode3 = _val.pages[j].PicCode3;
			status.pages[j].iPicCode4 = _val.pages[j].PicCode4;
			status.pages[j].iPicCode5 = _val.pages[j].PicCode5;
		}
	}
	else {
		for (int i = 0; i < 3; ++i) {
			status.pages[i].enabled = true;
			status.pages[i].iPageMode = _val.pages[i].pageMode;
			status.pages[i].iTemplateId = _val.pages[i].templateId;
			status.pages[i].sLine1 = _val.pages[i].Line1;
			status.pages[i].sLine2 = _val.pages[i].Line2;
			status.pages[i].sLine3 = _val.pages[i].Line3;
			status.pages[i].sLine4 = _val.pages[i].Line4;
			status.pages[i].sLine5 = _val.pages[i].Line5;
			status.pages[i].sLine6 = _val.pages[i].Line6;
			status.pages[i].sLineColor1 = _val.pages[i].LineColor1;
			status.pages[i].sLineColor2 = _val.pages[i].LineColor2;
			status.pages[i].sLineColor3 = _val.pages[i].LineColor3;
			status.pages[i].sLineColor4 = _val.pages[i].LineColor4;
			status.pages[i].sLineColor5 = _val.pages[i].LineColor5;
			status.pages[i].sLineColor6 = _val.pages[i].LineColor6;
			status.pages[i].iPicCode1 = _val.pages[i].PicCode1;
			status.pages[i].iPicCode2 = _val.pages[i].PicCode2;
			status.pages[i].iPicCode3 = _val.pages[i].PicCode3;
			status.pages[i].iPicCode4 = _val.pages[i].PicCode4;
			status.pages[i].iPicCode5 = _val.pages[i].PicCode5;
		}
	}
}

static void ConvertCvmsData(const itransport::CVMS_Status& _val, CGlobeVar::ST_CVMS& status)
{
	status.iVmsStat = _val.vmsStat; 
	status.iDimMode = _val.dimMode;
	status.iDimLvl = _val.dimLvl;
	status.iDisplayMode = _val.displayMode;
	status.iToggleMode = _val.toggleMode;

	if (_val.pages.length() < 3)
	{
		//Reset
		for (int i = 0; i < 3; ++i)
			status.pages[i].enabled = false;

		//Enable only available pages
		for (int j = 0; j < _val.pages.length(); ++j) {
			status.pages[j].enabled = true;
			status.pages[j].iPageMode = _val.pages[j].pageMode;
			status.pages[j].iTemplateId = _val.pages[j].templateId;

			status.pages[j].sLine1 = _val.pages[j].Line1;
			status.pages[j].sLine2 = _val.pages[j].Line2;
			status.pages[j].sLine3 = _val.pages[j].Line3;
			status.pages[j].sLine4 = _val.pages[j].Line4;
			status.pages[j].sLine5 = _val.pages[j].Line5;
			status.pages[j].sLine6 = _val.pages[j].Line6;
			status.pages[j].sLineColor1 = _val.pages[j].LineColor1;
			status.pages[j].sLineColor2 = _val.pages[j].LineColor2;
			status.pages[j].sLineColor3 = _val.pages[j].LineColor3;
			status.pages[j].sLineColor4 = _val.pages[j].LineColor4;
			status.pages[j].sLineColor5 = _val.pages[j].LineColor5;
			status.pages[j].sLineColor6 = _val.pages[j].LineColor6;
			status.pages[j].iPicCode1 = _val.pages[j].PicCode1;
			status.pages[j].iPicCode2 = _val.pages[j].PicCode2;
			status.pages[j].iPicCode3 = _val.pages[j].PicCode3;
			status.pages[j].iPicCode4 = _val.pages[j].PicCode4;
			status.pages[j].iPicCode5 = _val.pages[j].PicCode5;
		}
	}
	else {
		for (int i = 0; i < 3; ++i) {
			status.pages[i].enabled = true;
			status.pages[i].iPageMode = _val.pages[i].pageMode;
			status.pages[i].iTemplateId = _val.pages[i].templateId;
			status.pages[i].sLine1 = _val.pages[i].Line1;
			status.pages[i].sLine2 = _val.pages[i].Line2;
			status.pages[i].sLine3 = _val.pages[i].Line3;
			status.pages[i].sLine4 = _val.pages[i].Line4;
			status.pages[i].sLine5 = _val.pages[i].Line5;
			status.pages[i].sLine6 = _val.pages[i].Line6;
			status.pages[i].sLineColor1 = _val.pages[i].LineColor1;
			status.pages[i].sLineColor2 = _val.pages[i].LineColor2;
			status.pages[i].sLineColor3 = _val.pages[i].LineColor3;
			status.pages[i].sLineColor4 = _val.pages[i].LineColor4;
			status.pages[i].sLineColor5 = _val.pages[i].LineColor5;
			status.pages[i].sLineColor6 = _val.pages[i].LineColor6;
			status.pages[i].iPicCode1 = _val.pages[i].PicCode1;
			status.pages[i].iPicCode2 = _val.pages[i].PicCode2;
			status.pages[i].iPicCode3 = _val.pages[i].PicCode3;
			status.pages[i].iPicCode4 = _val.pages[i].PicCode4;
			status.pages[i].iPicCode5 = _val.pages[i].PicCode5;
		}
	}
}

CString VmsHandling::GetColorDescFromName(CString colorStr)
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

static void ConvertEmasVmsData(const itransport::EMAS_VMS_Msg& _val, CGlobeVar::ST_EMASVMS& status)
{
	status.iDisplayMode = _val.displayMode;
	status.iToggleMode = _val.toggleMode;
	status.iMsgPriority = _val.msgPriority;
	
	if (_val.pages.length() < 3)
	{
		//Reset
		for (int i = 0; i < 3; ++i)
			status.pages[i].enabled = false;
		
		//Enable only available pages
		for (int j = 0; j < _val.pages.length(); ++j) {
			status.pages[j].enabled = true;
			status.pages[j].iPageMode = _val.pages[j].pageMode;
			status.pages[j].iTemplateId = _val.pages[j].templateId;
			status.pages[j].iToggleDuration = _val.pages[j].toggleTime;

			status.pages[j].sLine1 = _val.pages[j].Line1;
			status.pages[j].sLine2 = _val.pages[j].Line2;
			status.pages[j].sLine3 = _val.pages[j].Line3;
			status.pages[j].sLine4 = _val.pages[j].Line4;
			status.pages[j].sLine5 = _val.pages[j].Line5;
			status.pages[j].sLine6 = _val.pages[j].Line6;
			status.pages[j].sLineColor1 = _val.pages[j].LineColor1;
			status.pages[j].sLineColor2 = _val.pages[j].LineColor2;
			status.pages[j].sLineColor3 = _val.pages[j].LineColor3;
			status.pages[j].sLineColor4 = _val.pages[j].LineColor4;
			status.pages[j].sLineColor5 = _val.pages[j].LineColor5;
			status.pages[j].sLineColor6 = _val.pages[j].LineColor6;
			status.pages[j].iPicCode1 = _val.pages[j].PicCode1;
			status.pages[j].iPicCode2 = _val.pages[j].PicCode2;
			status.pages[j].iPicCode3 = _val.pages[j].PicCode3;
			status.pages[j].iPicCode4 = _val.pages[j].PicCode4;
			status.pages[j].iPicCode5 = _val.pages[j].PicCode5;
		}
	}
	else {
		for (int i = 0; i < 3; ++i) {
			status.pages[i].enabled = true;
			status.pages[i].iPageMode = _val.pages[i].pageMode;
			status.pages[i].iTemplateId = _val.pages[i].templateId;
			status.pages[i].iToggleDuration = _val.pages[i].toggleTime;
			status.pages[i].sLine1 = _val.pages[i].Line1;
			status.pages[i].sLine2 = _val.pages[i].Line2;
			status.pages[i].sLine3 = _val.pages[i].Line3;
			status.pages[i].sLine4 = _val.pages[i].Line4;
			status.pages[i].sLine5 = _val.pages[i].Line5;
			status.pages[i].sLine6 = _val.pages[i].Line6;
			status.pages[i].sLineColor1 = _val.pages[i].LineColor1;
			status.pages[i].sLineColor2 = _val.pages[i].LineColor2;
			status.pages[i].sLineColor3 = _val.pages[i].LineColor3;
			status.pages[i].sLineColor4 = _val.pages[i].LineColor4;
			status.pages[i].sLineColor5 = _val.pages[i].LineColor5;
			status.pages[i].sLineColor6 = _val.pages[i].LineColor6;
			status.pages[i].iPicCode1 = _val.pages[i].PicCode1;
			status.pages[i].iPicCode2 = _val.pages[i].PicCode2;
			status.pages[i].iPicCode3 = _val.pages[i].PicCode3;
			status.pages[i].iPicCode4 = _val.pages[i].PicCode4;
			status.pages[i].iPicCode5 = _val.pages[i].PicCode5;
		}
	}
}

CString VmsHandling::PrepareFileName(CString eqtId, bool isEMF)
{
	if(isEMF)
		return m_gisPath + eqtId + ".emf";
	else
		return m_gisPath + eqtId + ".bmp";
}

void VmsHandling::UpdateCvms(const itransport::CVMS_Detail_Seq& seq)
{
	CGlobeVar::ST_CVMS _vms;

	try
	{
		for (int i = 0; i < seq.length(); ++i)
		{
			CString eqtId = seq[i].equipId;
			ConvertCvmsData(seq[i].message, _vms);
			VmsViewerCtrl ctrl;
			vms::initEaVmsPalette(ctrl);
			ctrl.SetRedraw(FALSE);
			ctrl.setContentFromString(vms::toString(_vms));
			//CIWErrorLog log;
			//log.Message("VmsHandling::UpdateCvms()", vms::toString(_vms));
			ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
		}
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateCvms()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateCvms(CString eqtid, const itransport::CVMS_Status& status)
{
	CGlobeVar::ST_CVMS _vms;
	
	try
	{
		CString eqtId = eqtid;
		ConvertCvmsData(status, _vms);
		VmsViewerCtrl ctrl;
		vms::initEaVmsPalette(ctrl);
		ctrl.SetRedraw(FALSE);
		CString ss = vms::toString(_vms);
		ctrl.setContentFromString(vms::toString(_vms));
		//CIWErrorLog log;
		//log.Message("VmsHandling::UpdateCvms()", vms::toString(_vms));
		ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
		
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateCvms()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateRvms(const itransport::RVMS_Detail_Seq& seq)
{
	CGlobeVar::ST_RVMS _vms;
	try {
		for (int i = 0; i < seq.length(); ++i)
		{
			CString eqtId = seq[i].equipId;
			ConvertRvmsData(seq[i].message, _vms);
			VmsViewerCtrl ctrl;
			vms::initEaVmsPalette(ctrl);
			ctrl.SetRedraw(FALSE);
			ctrl.setContentFromString(vms::toString(_vms));
			//CIWErrorLog log;
			//log.Message("VmsHandling::UpdateRvms()", vms::toString(_vms));
			ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
		}
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateRvms()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateRvms(CString eqtid, const itransport::RVMS_Status& status)
{
	CGlobeVar::ST_RVMS _vms;
	try {
		
		CString eqtId = eqtid;
		ConvertRvmsData(status, _vms);
		VmsViewerCtrl ctrl;
		vms::initEaVmsPalette(ctrl);
		ctrl.SetRedraw(FALSE);
		CString aa = vms::toString(_vms);
		ctrl.setContentFromString(vms::toString(_vms));
		//CIWErrorLog log;
		//log.Message("VmsHandling::UpdateRvms()", vms::toString(_vms));
		ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
		
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateRvms()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateVms1(const itransport::VMS1_Detail_Seq& seq)
{
	CGlobeVar::ST_VMS1 _vms;
	try
	{
		for (int i = 0; i < seq.length(); ++i)
		{
			CString eqtId = seq[i].equipId;
			ConvertVms1Data(seq[i].message, _vms);
			_vms.Eqt_Id = eqtId;
			VmsViewerCtrl ctrl;
			vms::initPgsVmsPalette(ctrl);
			ctrl.SetRedraw(FALSE);
			ctrl.setContentFromString(vms::toString(_vms));
			//CIWErrorLog log;
			//log.Message("VmsHandling::UpdateVms1()", vms::toString(_vms));
			ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
		}
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateVms1()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateVms1(CString eqtid, const itransport::VMS1_Status& status)
{
	CGlobeVar::ST_VMS1 _vms;
	try
	{
		CString eqtId = eqtid;
		ConvertVms1Data(status, _vms);
		_vms.Eqt_Id = eqtId;
		VmsViewerCtrl ctrl;
		vms::initPgsVmsPalette(ctrl);
		ctrl.SetRedraw(FALSE);
		ctrl.setContentFromString(vms::toString(_vms));
		//CIWErrorLog log;
		//log.Message("VmsHandling::UpdateVms1()", vms::toString(_vms));
		ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateVms1()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateVms2(const itransport::VMS2_Detail_Seq& seq)
{
	CGlobeVar::ST_VMS2 _vms;
	try
	{
		for (int i = 0; i < seq.length(); ++i)
		{
			CString eqtId = seq[i].equipId;
			ConvertVms2Data(seq[i].message, _vms);
			_vms.Eqt_Id = eqtId;
			VmsViewerCtrl ctrl;
			vms::initPgsVmsPalette(ctrl);
			ctrl.SetRedraw(FALSE);
			ctrl.setContentFromString(vms::toString(_vms));
			//CIWErrorLog log;
			//log.Message("VmsHandling::UpdateVms2()", vms::toString(_vms));
			ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
		}
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateVms2()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateVms2(CString eqtid, const itransport::VMS2_Status& status)
{
	CGlobeVar::ST_VMS2 _vms;
	try
	{
		CString eqtId = eqtid;
		ConvertVms2Data(status, _vms);
		_vms.Eqt_Id = eqtId;
		VmsViewerCtrl ctrl;
		vms::initPgsVmsPalette(ctrl);
		ctrl.SetRedraw(FALSE);
		ctrl.setContentFromString(vms::toString(_vms));
		//CIWErrorLog log;
		//log.Message("VmsHandling::UpdateVms1()", vms::toString(_vms));
		ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateVms2()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateMCEVMSImage(const itransport::MceSignboardImage& message)			//WangDa added for MCE version
{
	CIWErrorLog log;
	CString eqtid = message.equipmentId;
	const unsigned char* image = NULL; 
	CString pszFileName = PrepareFileName(eqtid, false);
	image = message.image.get_buffer();
	CFile imageFile;
	CFileException fileException;
	log.InsertLog("VmsHandling::UpdateMCEVMSImage","eqtid = ",eqtid);
	log.InsertLog("VmsHandling::UpdateMCEVMSImage","filepath = ",pszFileName);

	if ( !imageFile.Open( pszFileName, CFile::modeCreate |   
		CFile::modeReadWrite, &fileException ) )
	{
		TRACE( "Can't open file %s, error = %u\n",
			pszFileName, fileException.m_cause );
	}

	imageFile.Write((char*)image,message.image.length());
	imageFile.Close();
}

void VmsHandling::UpdateEmasVms(const itransport::EMAS_VMS_Detail& seq)
{
	CIWErrorLog log;
	CGlobeVar::ST_EMASVMS _vms;
	try
	{
		CString eqtId = seq.equipId;
		CString eqtType = eqtId.Mid(2,3);
		ConvertEmasVmsData(seq.message, _vms);
		_vms.Eqt_Id = eqtId;
		_vms.iDimMode = seq.dimMode;
		_vms.iDimLvl = seq.dimLvl;
		log.MessageFormat("VmsHandling::UpdateEmasVms", "EqtType - [%s], EqtId - [%s]", eqtType, eqtId);

		VmsViewerCtrl ctrl;
		vms::initEmasVmsPalette(ctrl);
		ctrl.SetRedraw(FALSE);
		if (eqtType.CompareNoCase("TIP") == 0)
		{
			ctrl.setContentFromStringEmas(vms::toString(_vms), vms::getDefaultTIPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TEP") == 0)
		{
			ctrl.setContentFromStringEmas(vms::toString(_vms), vms::getDefaultTEPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TTP") == 0)
		{
			ctrl.setContentFromStringEmas(vms::toString(_vms), vms::getDefaultTTPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TSP") == 0)
		{
			ctrl.setContentFromStringEmas(vms::toString(_vms), vms::getDefaultTSPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TIC") == 0)
		{
			ctrl.setContentFromStringEmas(vms::toString(_vms), vms::getDefaultTICPage(), true, true);
		}
		else
		{
			log.WarningFormat("VmsHandling::UpdateEmasVms", "Unknown equipment type. EqtType - [%s], EqtId - [%s]", eqtType, eqtId);
		}

		//CIWErrorLog log;
		//log.Message("VmsHandling::UpdateEmasVms()", vms::toString(_vms));
		ctrl.exportToFile(PrepareFileName(eqtId, true), 3, 1.6, 6);

		// Additional file generated for Tunnel view. File name is appended with "_s".
		//ctrl.exportToFile(PrepareFileName(eqtId + "_s"), 1.6, 6);

	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateEmasVms()", vms::toString(_vms));
	}
}

void VmsHandling::UpdateSGTColorVms(CGlobeVar::ST_COLORVMS& status)
{
	CIWErrorLog log;
	//CGlobeVar::ST_COLORVMS _vms;

	try 
	{
		CString eqtId = status.eqt_id;
		CString defaultColor = status.defaultColor;
		CString eqtType = eqtId.Mid(0,4);

		VmsViewerCtrl ctrl;
		vms::initSTVmsPalette(ctrl,defaultColor);
		ctrl.SetRedraw(FALSE);

		CString encodeStr = vms::toString(status);

		char delimiter = getSTTunnelPageDelimiter();
		CStringArray aPage_msg;
		//int pageSize = StringUtil::Split(status.page_msg,delimiter,aPage_msg, false);
		int pageSize = 2;

		log.MessageFormat("VmsHandling::UpdateSGTColorVms", "EqtType - [%s], EqtId - [%s], Message - [%s], DC - [%s]", eqtType, eqtId, encodeStr, defaultColor);

		if (eqtType.CompareNoCase("AVMS")==0)
		{
			ctrl.setContentFromStringSGT(encodeStr, true);
		}
		else if (eqtType.CompareNoCase("EVMS")==0)
		{
			ctrl.setContentFromStringSGT(encodeStr, true);
		}
		
		ctrl.exportToFile(PrepareFileName(eqtId, true), pageSize, 1.6, 6);
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateSGTColorVms()", vms::toString(status));
	}
}

void VmsHandling::UpdateEmasPPSimulation(CString ppCommand, CString eqtId, CString fileName)
{
	CIWErrorLog log;
	CString eqtType = eqtId.Mid(2,3);
	int nPos;

	log.MessageFormat("VmsHandling::UpdateEmasPPSimulation", "EqtType - [%s], EqtId - [%s]", eqtType, eqtId);

	//get display mode
	nPos = ppCommand.Find(vms::getTokenDelimiter());
	CString displayMode = ppCommand.Left(nPos);
	ppCommand = ppCommand.Right(ppCommand.GetLength()-nPos-1);
	
	//get toggle mode
	nPos = ppCommand.Find(vms::getTokenDelimiter());
	CString toggleMode = ppCommand.Left(nPos);
	ppCommand = ppCommand.Right(ppCommand.GetLength()-nPos-1);
	
	//get message priority
	nPos = ppCommand.Find(vms::getTokenDelimiter());
	CString messagePriority = ppCommand.Left(nPos);
	ppCommand = ppCommand.Right(ppCommand.GetLength()-nPos-1);
	
	
	//get flash mode(page mode) for each page
	nPos = ppCommand.Find(vms::getTokenDelimiter());
	CString flashModeStr = ppCommand.Left(nPos);
	ppCommand = ppCommand.Right(ppCommand.GetLength()-nPos-1);


	try
	{
		VmsViewerCtrl ctrl;
		vms::initEmasVmsPalette(ctrl);
		ctrl.SetRedraw(FALSE);

		if (eqtType.CompareNoCase("TIP")==0)
		{
			ctrl.setContentFromStringEmas(ppCommand, vms::getDefaultTIPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TEP")==0)
		{
			ctrl.setContentFromStringEmas(ppCommand, vms::getDefaultTEPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TTP")==0)
		{
			ctrl.setContentFromStringEmas(ppCommand, vms::getDefaultTTPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TSP")==0)
		{
			ctrl.setContentFromStringEmas(ppCommand, vms::getDefaultTSPPage(), true, true);
		}
		else if (eqtType.CompareNoCase("TIC")==0)
		{
			ctrl.setContentFromStringEmas(ppCommand, vms::getDefaultTICPage(), true, true);
		}
		else
		{
			log.WarningFormat("VmsHandling::UpdateEmasPPSimulation", "Unknown equipment type. EqtType - [%s], EqtId - [%s]", eqtType, eqtId);
		}

		ctrl.exportToFile(fileName, 3, 1.6, 6);
	}
	catch (...)
	{
		CIWErrorLog log;
		log.InsertExceptionError("VmsHandling::UpdateEmasPPSimulation()", ppCommand);
	}
}
