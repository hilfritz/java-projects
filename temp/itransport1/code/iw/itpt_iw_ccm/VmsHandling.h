// VmsHandling.h: interface for the VmsHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSHANDLING_H__CC2C6DA3_ABDD_4035_A870_45F9311E197A__INCLUDED_)
#define AFX_VMSHANDLING_H__CC2C6DA3_ABDD_4035_A870_45F9311E197A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "stdafx.h"
#include "ConfigFile.h"
class VmsHandling  
{
public:
	static VmsHandling* getInstance();
	virtual ~VmsHandling() {}
	void UpdateCvms(const itransport::CVMS_Detail_Seq&);
	void UpdateCvms(CString, const itransport::CVMS_Status&);
	void UpdateRvms(const itransport::RVMS_Detail_Seq&);
	void UpdateRvms(CString, const itransport::RVMS_Status&);
	void UpdateVms1(const itransport::VMS1_Detail_Seq&);
	void UpdateVms1(CString, const itransport::VMS1_Status&);
	void UpdateVms2(const itransport::VMS2_Detail_Seq&);
	void UpdateVms2(CString, const itransport::VMS2_Status&);
	void UpdateMCEVMSImage(const itransport::MceSignboardImage&);			//WangDa added for MCE version
	void UpdateEmasVms(const itransport::EMAS_VMS_Detail&);
	void UpdateSGTColorVms(CGlobeVar::ST_COLORVMS&);
	CString GetColorDescFromName(CString colorStr);
	void UpdateEmasPPSimulation(CString ppComand, CString eqtId, CString fileName); //Zhenbiao added for EMAS Full Graphic
private:
	CConfigFile m_ConfigFile;
	VmsHandling();
	VmsHandling(const VmsHandling&) {}
	VmsHandling& operator= (const VmsHandling&) {}
	static VmsHandling* instance;
	CString m_gisPath;
	CString PrepareFileName(CString, bool);
};

#endif // !defined(AFX_VMSHANDLING_H__CC2C6DA3_ABDD_4035_A870_45F9311E197A__INCLUDED_)
