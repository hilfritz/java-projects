#if !defined(AFX_VMSDEFAULTDLG_H__6AF21EF4_3426_4F53_9610_F881CD7F2222__INCLUDED_)
#define AFX_VMSDEFAULTDLG_H__6AF21EF4_3426_4F53_9610_F881CD7F2222__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VmsDefaultDlg.h : header file
//

#include "ReportCtrl.h"
#include "XTabCtrl.h"

#include "TIDDefaultDlg.h"
#include "TMDDefaultDlg.h"
#include "TEDDefaultDlg.h"
#include "TTDDefaultDlg.h"
#include "TSDDefaultDlg.h"

#include "STSVMSDefaultDlg.h"
#include "STBVMSDefaultDlg.h"
#include "STEVMSDefault.h"				//WangDa added for WVT version
#include "TIPDefaultDlg.h"
#include "TEPDefaultDlg.h"
#include "TTPDefaultDlg.h"
#include "RVMSDefaultDlg.h"
#include "CVMSDefaultDlg.h"
#include "VMS1DefaultDlg.h"
#include "VMS2DefaultDlg.h"

#include "STColorVMSDefaultDlg.h"

#include "VmsLibDlg.h"

#include "ControllableDialog.h"

#include "dib.h"
#include "ImageArea.h"

/////////////////////////////////////////////////////////////////////////////
// CVmsDefaultDlg dialog

class CVmsDefaultDlg : public CControllableDialog
{
	// Construction
	public:
		CVmsDefaultDlg(CWnd* pParent = NULL);   // standard constructor

		// Dialog Data
		//{{AFX_DATA(CVmsDefaultDlg)
		enum { IDD = IDD_DLG_VMS_DEFAULT };
		CComboBox	m_system_type;
		CComboBox	m_Equip;
		CXTabCtrl	m_TabCtl;
		CReportCtrl	m_List;
		CComboBox	m_expressway_type;
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CVmsDefaultDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//}}AFX_VIRTUAL

	public:
		void InitList();
		void InitTab();
		void EquipNoSelection();
		void EquipSingleSelection(CString sMsg, CString equipID);
		void EquipMultiSelections();
		void DoAction(CString sType, CString sCommand);
		bool CheckDuplicatedEquipment(CString eqtType);

		int iCurEquipType;
		long lCurrentSelExpressway;
		CString lCurrentSelExpresswayName;
		int iCurSystem;
		CString m_Equip_Type;

		CString GetExpresswayName(long lSelExpressway);
		CString GetCorridorName(long lSelExpressway);
		CString GetPgsAreaName(long lSelExpressway);
		void RefreshList(); 
		void GetPictgmImgList();

		void RecordModification();
		BOOL IsNewVmsDefaultData();
		void InitSystemList();
		void LoadEwayList();
		void LoadCorridorList();
		void LoadCMSList();
		void LoadEquipList();

		void GetPictgmImgList_STSVMS();
		void GetPictgmImgList_STBVMS();
		void GetPictgmImgList_STEVMS();	//WangDa added for WVT version

		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;

		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicSVMSData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicBVMSData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicEVMSData;     //WangDa added for WVT version
		CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> aTableEWAY_CODE_LAB;
		CArray <CGlobeVar::ST_Eac_Config_VMS_Lib, CGlobeVar::ST_Eac_Config_VMS_Lib> aTableEAC_ID_DESC;
		CArray <CGlobeVar::ST_Pgs_Area_Config_VMS_Lib, CGlobeVar::ST_Pgs_Area_Config_VMS_Lib> aTablePGS_AREA_DESC;
		CGlobeVar::ST_EWayConfigStruct stEWayConfigStruct;

		int iSelListIdx;
		CString	sSubItemIndex;

		CImageList m_ImageList_STSVMS;
		CImageList m_ImageList_STBVMS;
		CImageList m_ImageList_STEVMS;	//WangDa added for WVT version

		CImageList m_ImageList;
		CImageArea m_ImageArea;

		struct ST_VMS_DEFAULT_DATA
		{
			int iSystem;
			int iEquipmentType;
			long lExpressway;
			CString sEqtID;
			CString sMsg;
			BOOL bModified;
		};
		CArray <ST_VMS_DEFAULT_DATA, ST_VMS_DEFAULT_DATA> aVmsDefaultData;
		ST_VMS_DEFAULT_DATA stData;

		CArray <CString, CString> aStrList_EqtID, aStrList_Msg;

		CTIDDefaultDlg m_TIDDefaultDlg;
		CTMDDefaultDlg m_TMDDefaultDlg;
		CTEDDefaultDlg m_TEDDefaultDlg;
		CTTDDefaultDlg m_TTDDefaultDlg;
		CTSDDefaultDlg m_TSDDefaultDlg;

 		CSTColorVMSDefaultDlg m_STColorAVMSDefaultDlg;
 		CSTColorVMSDefaultDlg m_STColorEVMSDefaultDlg;


		CSTSVMSDefaultDlg m_STSVMSDefaultDlg;
		CSTBVMSDefaultDlg m_STBVMSDefaultDlg;
		CSTEVMSDefault m_STEVMSDefaultDlg;	//WangDa added for WVT version
		CTIPDefaultDlg m_TIPDefaultDlg;
		CTEPDefaultDlg m_TEPDefaultDlg;
		CTTPDefaultDlg m_TTPDefaultDlg;
		CRVMSDefaultDlg m_RVMSDefaultDlg;
		CCVMSDefaultDlg m_CVMSDefaultDlg;

		CVMS1DefaultDlg m_VMS1DefaultDlg;
		CVMS2DefaultDlg m_VMS2DefaultDlg;

	protected:
		struct ST_VMS_DEFAULT
		{
			CString sName;
			CString sSystem;
			CString sLocation;
			int		iDlgID;
			CControllableDialog	*pWnd;
		};

		CArray<ST_VMS_DEFAULT, ST_VMS_DEFAULT>  stVmsDefault;
		BOOL bKeyMove;
	private:
		CControllableDialog* GetDefaultDlg(CString eqt, CString loc);
		void InitLocationList();

		// Implementation
	protected:

		// Generated message map functions
		//{{AFX_MSG(CVmsDefaultDlg)
		virtual BOOL OnInitDialog();
		virtual void OnCancel();
		afx_msg void OnSelchangeEquipment();
		afx_msg void OnSelchangeExpresswayType();
		virtual void OnOK();
		afx_msg void OnClickList(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnClose();
		afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
		afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
		afx_msg void OnItemchangedList(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnKeydownList(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnSelchangeSystemType();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VMSDEFAULTDLG_H__6AF21EF4_3426_4F53_9610_F881CD7F2222__INCLUDED_)
