#if !defined(AFX_EQUIPCTRLSUBDLG_H__6048B865_C43F_46EA_92D2_51A3627BBAA7__INCLUDED_)
#define AFX_EQUIPCTRLSUBDLG_H__6048B865_C43F_46EA_92D2_51A3627BBAA7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// EquipCtrlSubDlg.h : header file
//

#include "XTabCtrl.h"
#include "ControllableDialog.h"

#include "CameraCtlDlg.h"

#include "TIDControlDlg.h"
#include "TMDControlDlg.h"
#include "TEDControlDlg.h"
#include "TTDControlDlg.h"
#include "TSDControlDlg.h"
#include "TIPControlDlg.h"
#include "TEPControlDlg.h"
#include "TTPControlDlg.h"
#include "TSPControlDlg.h"
#include "TICControlDlg.h"

#include "RVMSControlDlg.h"
#include "CVMSControlDlg.h"
#include "VMS1ControlDlg.h"
#include "VMS2ControlDlg.h"

//#include "stevmscontroldlg.h"

#include "LUSControlDlg.h"
#include "TSControlDlg.h"

#include "VenJetFanCtlDlg.h"
#include "VenTunnelSectionCtlDlg.h"
#include "VenVisMeterCtlDlg.h"

#include "AirConControlDlg.h"

#include "LightPhotometerCtlDlg.h"
#include "LightLineLightSwitchCtlDlg.h"
#include "LightNTunnelCtlDlg.h"
#include "LightSTunnelCtlDlg.h"
#include "LightBoostCtlDlg.h"
#include "LightBoostGroupDlg.h"

#include "DrainageCPumpCtlDlg.h"
#include "DrainageCSumpCtlDlg.h"
#include "DrainageDWPump.h"
#include "DrainageDWSumpCtlDlg.h"
#include "DrainageMainPump.h"
#include "DrainageMainSump.h"

#include "DnSESFanCtlDlg.h"
#include "DnSPdsDoorCtlDlg.h"
#include "DnSPressFanCtlDlg.h"
#include "DnSVehicleDoorCtlDlg.h"

#include "PowerDieselGeneratorCtlDlg.h"
#include "PowerMDBFeederCtlDlg.h"
#include "BlankDlg.h"

#include "StrobeLightsDlg.h"
#include "StrategyControlDlg.h"

#include "CameraExpresswayDetection.h"
#include "CameraExpresswaySurveillance.h"
#include "MonitorDlg.h"

#include "CameraKPESurveillance.h"
#include "AVMSControlDlg.h"
#include "STAirConControlDlg.h"
#include "STSVMSControlDlg.h"
#include "STBeaconLightingControlDlg.h"
#include "STCameraControlDlg.h"
#include "STJetFanControlDlg.h"
#include "STLUSControlDlg.h"
#include "STNESControlDlg.h"
#include "STNLTControlDlg.h"
#include "STRBBIControlDlg.h"
#include "STBVMSControlDlg.h"
#include "STTunnelLightingControlDlg.h"
#include "STGenControlDlg.h"
#include "STFAFControlDlg.h"
#include "STJFNGControlDlg.h"
#include "STCBControlDlg.h"
/*--------------------WangDa added for WVT version----------------------*/
#include "STEVMSCtl.h"
#include "RBIWControlDlg.h"			
#include "IWErrorLog.h"
#include "WSVLUSControlDlg.h"		
#include "WSVJetFanCtlDlg.h"		
#include "WSVJFNGControlDlg.h"		
#include "WSVBEAControlDlg.h"		
#include "WSVTLSControlDlg.h"		
#include "WSVACMControlDlg.h"		
#include "WSVFAFControlDlg.h"		
#include "WSVGENControlDlg.h"	
#include "WSVLSCControlDlg.h"
#include "WSVMVFControlDlg.h"
#include "WSVFOPControlDlg.h"
#include "WSVDSVControlDlg.h"
#include "WSVDCTControlDlg.h"
#include "WSVWWFLControlDlg.h"
#include "WSVIASCControlDlg.h"
#include "WSVITDRControlDlg.h"
#include "WSVELDRControlDlg.h"
#include "WSVFEDRControlDlg.h"
#include "WSVDORControlDlg.h"
#include "WSVDRTMControlDlg.h"
#include "WSVERBGControlDlg.h"
#include "WSVTSControlDlg.h"
/*--------------------Zhenbiao added for SGT version----------------------*/
#include "SGTEVMSCtrlDlg.h"
#include "SGTAVMSCtrlDlg.h"
#include "SGTTSCtrlDlg.h"
#include "SGTERBGCtrlDlg.h"
#include "SGTLUSCtrlDlg.h"
#include "SGTJetFanCtrlDlg.h"
#include "SGTJFNGCtrlDlg.h"
#include "SGTLSCCtrlDlg.h"
#include "SGTTLSCtrlDlg.h"
#include "SGTBEACtrlDlg.h"
#include "SGTSTECtrlDlg.h"
#include "SGTRBIWCtrlDlg.h"
#include "SGTACMCtrlDlg.h"
#include "SGTFAFCtrlDlg.h"
#include "SGTMVFCtrlDlg.h"
#include "SGTGENCtrlDlg.h"
#include "SGTFOPCtrlDlg.h"
#include "SGTDSVCtrlDlg.h"
#include "SGTDRTMCtrlDlg.h"
#include "SGTCALCtrlDlg.h"
#include "SGTWWCPCtrlDlg.h"
#include "SGTIASCCtrlDlg.h"
#include "SGTITDRCtrlDlg.h"
#include "SGTELDRCtrlDlg.h"
#include "SGTDDRCtrlDlg.h"
#include "SGTFEDRCtrlDlg.h"
#include "SGTDORCtrlDlg.h"
#include "SGTEDRCtrlDlg.h"
#include "STColorVMSCtlDlg.h"

/////////////////////////////////////////////////////////////////////////////
// CEquipCtrlSubDlg dialog

class CEquipCtrlSubDlg : public CControllableDialog
{
// Construction
public:
	void SetIP(bool bIP);
	void SendReplyMsg(const char * CmdID, long ReplyCode);
	struct PPCmdList
	{
		CString sEqtID;
		CString sCmd;
		int ope_status;
		int tagging;
	};

	struct CmdReplyList
	{
		CString sCommandID;
		CString sControlType;
		CString sAbbreveName;
		CString sEqtID;	
	};

	static	CArray<PPCmdList, PPCmdList> ppCmdList;
	static  CArray<CmdReplyList, CmdReplyList> cmdReplyList;
	static  CString sCommandID;
	static  CString sAbbreveName;
	CArray<CString, CString> sSelIDArray;
	CString strDialogName;
	
	void InitDialogString(CString str);
	CEquipCtrlSubDlg(CWnd* pParent = NULL);   // standard constructor
	void InitResponseDialog(CControllableDialog *pDlg);
	void DoAction(CString sType, CString sCommand);


	CBlankDlg m_BlankDlg;
	CCameraCtlDlg m_CameraCtlDlg1;
	CCameraExpresswayDetection m_CameraEwayDetection;
	CCameraExpresswaySurveillance m_CameraEwaySurveillance;
	CCameraKPESurveillance m_CameraKPESurveillance;
	CMonitorDlg m_MonitorDlg;
	CTIDControlDlg m_TIDCtrlDlg;
	CTMDControlDlg m_TMDCtrlDlg;
	CTEDControlDlg m_TEDCtrlDlg;
	CTTDControlDlg m_TTDCtrlDlg;
	CTSDControlDlg m_TSDCtrlDlg;
	CTIPControlDlg m_TIPCtrlDlg;
	CTEPControlDlg m_TEPCtrlDlg;
	CTTPControlDlg m_TTPCtrlDlg;
	CTSPControlDlg m_TSPCtrlDlg;
	CTICControlDlg m_TICCtrlDlg;

	CLUSControlDlg m_LUSControlDlg;
	CTSControlDlg m_TSControlDlg;

	CAirConControlDlg m_AirConControlDlg;

	CVenJetFanCtlDlg m_VenJetFanCtlDlg;
	CVenTunnelSectionCtlDlg m_VenTunnelSectionCtlDlg;
	CVenVisMeterCtlDlg m_VenVisMeterCtlDlg;

	CLightPhotometerCtlDlg m_LightPhotometerCtlDlg;
	CLightLineLightSwitchCtlDlg m_LightLineLightSwitchCtlDlg;
	CLightNTunnelCtlDlg m_LightNTunnelCtlDlg;
	CLightSTunnelCtlDlg m_LightSTunnelCtlDlg;
	CLightBoostCtlDlg m_LightBoostCtlDlg;
	CLightBoostGroupDlg m_LightBoostGroupCtlDlg;
	
	CDrainageCPumpCtlDlg m_DrainageCPumpCtlDlg;
	CDrainageCSumpCtlDlg m_DrainageCSumpCtlDlg;
	CDrainageDWPump m_DrainageDWPump;
	CDrainageDWSumpCtlDlg m_DrainageDWSumpCtlDlg;
	CDrainageMainPump m_DrainageMainPump;
	CDrainageMainSump m_DrainageMainSump;

	CDnSESFanCtlDlg m_DnSESFanCtlDlg;
	CDnSPdsDoorCtlDlg m_DnSPdsDoorCtlDlg;
	CDnSPressFanCtlDlg m_DnSPressFanCtlDlg;
	CDnSVehicleDoorCtlDlg m_DnSVehicleDoorCtlDlg;

	CPowerDieselGeneratorCtlDlg m_PowerDieselGeneratorCtlDlg;
	CPowerMDBFeederCtlDlg m_PowerMDBFeederCtlDlg;
	CStrobeLightsDlg      m_StrobeLightsDlg;
	CStrategyControlDlg   m_StrategyClassDlg;
		
	CIWErrorLog log;

	//EA control dialogs
	CRVMSControlDlg m_RVMSCtrlDlg;
	CCVMSControlDlg m_CVMSCtrlDlg;

	//PGS control dialogs
	VMS1ControlDlg m_VMS1CtrlDlg;
	VMS2ControlDlg m_VMS2CtrlDlg;

	void InsertTab(CString sITSID, CString sName);
	void InitTab();
	void InitArray();

	struct ST_Equipment_Control
	{
		CString sName;
		CString sAbbrevName;
		int		iContolDlgID;
		CControllableDialog	*pWnd;
		CStringArray *aRoots;

		CString GetITSID ()
		{
			if(aRoots->GetSize() > 0){
				return aRoots->GetAt(0);
			}
			else{
				return _T("");
			}
		}

		__declspec(property(get=GetITSID)) CString sITSID;
	};

	CArray<ST_Equipment_Control, ST_Equipment_Control> stEquipmentCtl;

	int GetEquipmentCtlCount();
	__declspec(property(get=GetEquipmentCtlCount)) int iTotalEquipmentCtl;

	bool IsVisible(ST_Equipment_Control item); // Determine whether the equipment is shown in the equipment control tree

	CSTAirConControlDlg mSTAirConControlDlg;
	CSTSVMSControlDlg   mSTSVMSControlDlg;
	CSTBeaconLightingControlDlg mSTBeaconLightingControlDlg;
	CSTCameraControlDlg mSTCameraControlDlg;
	CSTJetFanControlDlg mSTJetFanControlDlg;
	CSTLUSControlDlg    mSTLUSControlDlg;
	CSTNESControlDlg    mSTNESControlDlg;
	CSTNLTControlDlg	mSTNLTControlDlg;
	CSTRBBIControlDlg	mSTRBBIControlDlg;
	CRBIWControlDlg		mSTRBIWControlDlg;
	CSTBVMSControlDlg	mSTBVMSControlDlg;
	CSTTunnelLightingControlDlg mSTTunnelLightingControlDlg;
	CSTGenControlDlg mSTGenControlDlg;
	CSTFAFControlDlg mSTFAFControlDlg;
	CSTJFNGControlDlg mSTJFNGControlDlg;
	CSTCBControlDlg mSTCBControlDlg;
/*----------------WangDa added for WVT version-----------------*/
	CWSVLUSControlDlg	m_WVTLUSControlDlg;	
	CWSVJetFanCtlDlg    m_WVTJetFanControlDlg;
	CSTEVMSCtl			m_WVTEVMSCtrlDlg;		
	CAVMSControlDlg		m_WVTAVMSControlDlg;
	CWSVBEAControlDlg	m_WVTBEAControlDlg;
	CWSVTLSControlDlg	m_WVTTLSControlDlg;
	WSVACMControlDlg	m_WVTACMControlDlg;
	CWSVFAFControlDlg	m_WVTFAFContrlDlg;
	CWSVGENControlDlg	m_WVTGENContrlDlg;
	CWSVJFNGControlDlg	m_WVTJFNGControlDlg;
	CWSVLSCControlDlg	m_WVTLSCControlDlg;
	CWSVMVFControlDlg	m_WVTMVFControlDlg;
	CWSVFOPControlDlg	m_WVTFOPControlDlg;
	CWSVDSVControlDlg	m_WVTDSVControlDlg;
	WSVDCTControlDlg	m_WVTDCTControlDlg;
	CWSVWWFLControlDlg	m_WVTWWFLControlDlg;
	CWSVIASCControlDlg	m_WVTIASCControlDlg;
	CWSVITDRControlDlg	m_WVTITDRControlDlg;
	CWSVELDRControlDlg	m_WVTELDRControlDlg;
	CWSVFEDRControlDlg	m_WVTFEDRControlDlg;
	CWSVDORControlDlg	m_WVTDORControlDlg;
	CWSVDRTMControlDlg	m_WVTDRTMControlDlg;
	CWSVERBGControlDlg	m_WVTERBGControlDlg;
	CWSVTSControlDlg	m_WVTTSControlDlg;
/*----------------Zhenbiao added for SGT version-----------------*/
	CSGTEVMSCtrlDlg		m_SGTEVMSControlDlg;
	CSGTAVMSCtrlDlg		m_SGTAVMSControlDlg;
	CSGTTSCtrlDlg		m_SGTTSControlDlg;
	CSGTERBGCtrlDlg		m_SGTERBGControlDlg;
	CSGTLUSCtrlDlg		m_SGTLUSControlDlg;
	CSGTJetFanCtrlDlg	m_SGTJetFanControlDlg;
	CSGTJFNGCtrlDlg		m_SGTJFNGControlDlg;
	CSGTLSCCtrlDlg		m_SGTLSCControlDlg;
	CSGTTLSCtrlDlg		m_SGTTLSControlDlg;
	CSGTBEACtrlDlg		m_SGTBEAControlDlg;
	CSGTSTECtrlDlg		m_SGTSTEControlDlg;
	CSGTRBIWCtrlDlg		m_SGTRBIWControlDlg;
	CSGTACMCtrlDlg		m_SGTACMControlDlg;
	CSGTMVFCtrlDlg		m_SGTMVFControlDlg;
	CSGTFAFCtrlDlg		m_SGTFAFControlDlg;
	CSGTGENCtrlDlg		m_SGTGENControlDlg;
	CSGTFOPCtrlDlg		m_SGTFOPControlDlg;
	CSGTDSVCtrlDlg		m_SGTDSVControlDlg;
	CSGTDRTMCtrlDlg		m_SGTDRTMControlDlg;
	CSGTCALCtrlDlg		m_SGTCALControlDlg;
	CSGTWWCPCtrlDlg		m_SGTWWCPControlDlg;
	CSGTIASCCtrlDlg		m_SGTIASCControlDlg;
	CSGTITDRCtrlDlg		m_SGTITDRControlDlg;
	CSGTELDRCtrlDlg		m_SGTELDRControlDlg;
	CSGTDDRCtrlDlg		m_SGTDDRControlDlg;
	CSGTFEDRCtrlDlg		m_SGTFEDRControlDlg;
	CSGTDORCtrlDlg		m_SGTDORControlDlg;
	CSGTEDRCtrlDlg		m_SGTEDRControlDlg;

	CSTColorVMSCtlDlg m_STColorAVMSCtlDlg;
	CSTColorVMSCtlDlg m_STColorEVMSCtlDlg;


// Dialog Data
	//{{AFX_DATA(CEquipCtrlSubDlg)
	enum { IDD = IDD_DLG_EQUIP_CTL_SUB };
	CXTabCtrl	m_TabCtl;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEquipCtrlSubDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEquipCtrlSubDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool IsRequired(CString sAbbrevName);
	bool IsIP();
	bool bIsIP;
	CString sEqtID;
	CStringArray aItemHidden; // List of equipment types to be hidden from the tree: equipment abbreviations are stored as the identifications
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_EQUIPCTRLSUBDLG_H__6048B865_C43F_46EA_92D2_51A3627BBAA7__INCLUDED_)
