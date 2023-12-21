#if !defined(AFX_VMSLIBDLG_H__D7E7591A_6574_11D7_8D32_00B0D0A11347__INCLUDED_)
#define AFX_VMSLIBDLG_H__D7E7591A_6574_11D7_8D32_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VmsLibDlg.h : header file
//
#include <vector>
#include "ReportCtrl.h"
#include "XTabCtrl.h"
#include "TIDLibDlg.h"
#include "TMDLibDlg.h"
#include "TEDLibDlg.h"
#include "TTDLibDlg.h"
#include "TSDLibDlg.h"
#include "BlankDlg.h"

#include "STSVMSLibDlg.h"
#include "STBVMSLibDlg.h"
#include "TIPLibDlg.h"
#include "TEPLibDlg.h"
#include "TTPLibDlg.h"

#include "SGTAVMSLibDlg.h"
#include "SGTEVMSLibDlg.h"

#include "RVMSLibDlg.h"
#include "CVMSLibDlg.h"
#include "VMS1LibDlg.h"
#include "VMS2LibDlg.h"

#include "STEVMSLib.h"
#include "VMSSaveSelection.h"

#if !defined(AFX_CONTROLLABLEDIALOG_H__F415D170_FF84_476F_A8CC_B836E5ACD2BF__INCLUDED_)
#include "ControllableDialog.h"
#endif

#include "dib.h"					
#include "ImageArea.h"				

#include "ProgressTimeToComplete.h"

#define SUBITEM_ITEM0		0	
#define SUBITEM_INDEX		1		
//#define SUBITEM_EXPRESSWAY	2	
//#define SUBITEM_CATEGORY	3		
#define SUBITEM_ICON		2		
#define SUBITEM_MESSAGE		3		

#define	PIC_IN_LIST_WIDTH	40		
#define	PIC_IN_LIST_HEIGHT	40

#define	PIC_IN_LIST_WIDTH_SVMS	40		
#define	PIC_IN_LIST_HEIGHT_SVMS	32

#define	PIC_IN_LIST_WIDTH_BVMS	40		
#define	PIC_IN_LIST_HEIGHT_BVMS	32

#define	PIC_IN_LIST_WIDTH_EVMS	40	   //WangDa added for WVT version	
#define	PIC_IN_LIST_HEIGHT_EVMS	32

#define MESSAGE_LENGTH_TID 18		
#define MESSAGE_LENGTH_TMD 18		
#define MESSAGE_LENGTH_TED 6		
#define MESSAGE_LENGTH_TTD 15		

#define MESSAGE_LENGTH_SVMS 10
#define MESSAGE_LENGTH_SGT_SVMS 11
#define MESSAGE_LENGTH_BVMS1 11
#define MESSAGE_LENGTH_BVMS2 11
#define MESSAGE_LENGTH_BVMS3 11
#define MESSAGE_LENGTH_EVMS1 8		//WangDa added for WVT version
#define MESSAGE_LENGTH_EVMS2 8
#define MESSAGE_LENGTH_EVMS3 11

#define PIC_DIMENSION_BVMS_C "32 x 32"
#define PIC_DIMENSION_BVMS_G "64 x 144"
#define PIC_DIMENSION_EVMS_C "40 x 40"		//WangDa added for WVT version
#define PIC_DIMENSION_EVMS_G "64 x 144"
/////////////////////////////////////////////////////////////////////////////
// CVmsLibDlg dialog

enum { VMSLIB_CONFIGURATION, VMSLIB_SELECTION };

class CVmsLibDlg : public CControllableDialog
{
	// Construction
	public:
		void EquipNoSelection();
		void EquipSingleSelection(CString sID);			
		CVmsLibDlg(CWnd* pParent = NULL);   // standard constructor
		virtual ~CVmsLibDlg();
		void InitResponseDialog(CControllableDialog *pDlg);
		void DoAction(CString sType, CString sCommand, CString sLocation="");

		void InitImgLists();
		void InitList();
		void InitTab();

		CBlankDlg m_BlankDlg;
		CTIDLibDlg m_TIDLibDlg;
		CTMDLibDlg m_TMDLibDlg;
		CTEDLibDlg m_TEDLibDlg;
		CTTDLibDlg m_TTDLibDlg;
		CTSDLibDlg m_TSDLibDlg;

		CSTSVMSLibDlg m_STSVMSLibDlg;
		CSTBVMSLibDlg m_STBVMSLibDlg;
		CSTEVMSLib m_STEVMSLibDlg;				//WangDa added for WVT version
		CTIPLibDlg m_TIPLibDlg;
		CTEPLibDlg m_TEPLibDlg;
		CTTPLibDlg m_TTPLibDlg;

		CSGTAVMSLibDlg m_SGTAVMSLibDlg;
		CSGTEVMSLibDlg m_SGTEVMSLibDlg;

		CRVMSLibDlg m_RVMSLibDlg;
		CCVMSLibDlg m_CVMSLibDlg;
		CVMS1LibDlg m_VMS1LibDlg;
		CVMS2LibDlg m_VMS2LibDlg;

//		CEVMSLibDlg m_EVMSLibDlg;

		TProgressTimeToComplete	m_progress;

		// Dialog Data
		//{{AFX_DATA(CVmsLibDlg)
	enum { IDD = IDD_DLG_VMS_LIB };
	CButton	m_updatedCategory;
		CComboBox	m_system_type;
		CComboBox	m_expressway_type;
		CComboBox	m_Equip;
		CComboBox	m_category_type;
		CComboBox	m_template_type;
		CStatic	m_templateLbl;
		CButton	m_ShowAll;
		CReportCtrl	m_VmsList;
		CButton		m_CateEdit;
		CXTabCtrl	m_TabCtl;
		CString		m_SearchString;
		CString     m_sRecords;
		BOOL		m_bShowAll;
	//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CVmsLibDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

	public:
		void InitData();
		void ReloadComboBoxes(CString systemType);
		CString GetExpresswayName(long lSelExpressway);
		CString GetEacName(long lSelEac);
		CString GetCategoryName(long lSelCategory);

		void RefreshList();
		void RefreshTIDList(CReportCtrl * pList);
		void RefreshTMDList(CReportCtrl * pList);
		void RefreshTEDList(CReportCtrl * pList);
		void RefreshTTDList(CReportCtrl * pList);
		void RefreshSTAVMSList(CReportCtrl * pList);
		void RefreshSTTMDList(CReportCtrl * pList);
		void RefreshSTEVMSList(CReportCtrl * pList);
		void RefreshSGTAVMSList(CReportCtrl * pList);
		void RefreshSGTEVMSList(CReportCtrl * pList);
		void RefreshTIPList(CReportCtrl * pList);
		void RefreshTEPList(CReportCtrl * pList);
		void RefreshTTPList(CReportCtrl * pList);
		void RefreshRVMSList(CReportCtrl * pList);
		void RefreshCVMSList(CReportCtrl * pList) ;
		void RefreshVMS1List(CReportCtrl * pList);
		void RefreshVMS2List(CReportCtrl * pList);

		void LoadEaPictoListByTemplate(CString templateName);
		void LoadEmasFGPictoListByTemplate(CString templateName);
		void GetPictgmImgList(CImageList* m_ImageListTmp, int iW, int iH);

		void GetPictgmImgList_STSVMS(CImageList* m_ImageListTmp, int iW, int iH);
		void GetPictgmImgList_STBVMS(CImageList* m_ImageListTmp, int iW, int iH);
		void GetPictgmImgList_STEVMS(CImageList* m_ImageListTmp, int iW, int iH);     //WangDa added for WVT version

		CString GetCurrentMessage() { return m_currentMessage; }

		void RecordModification();
		BOOL IsNewVmsMsgLibData();
		void RecordNewDataInBuffer();
		void LoadSystemList();
		void LoadEwayList(CString userId, CArray<CGlobeVar::ST_Eway_Config_VMS_Lib, CGlobeVar::ST_Eway_Config_VMS_Lib>* list);
		void LoadEacList(CString userId, CArray<CGlobeVar::ST_Eac_Config_VMS_Lib, CGlobeVar::ST_Eac_Config_VMS_Lib>* list);
		void LoadPgsList(CString userId, CArray<CGlobeVar::ST_Pgs_Area_Config_VMS_Lib, CGlobeVar::ST_Pgs_Area_Config_VMS_Lib>* list);
		void LoadEquipmentList(CString systemType, BOOL showAll, short eway_code);
		void LoadCateList(CString vmsType, BOOL showAll, CArray<CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct>* list);
		void ResetTemplateList();
		void GetTemplateIdList(CStringArray&);
		void GetTemplateIdList(CString, CStringArray&);
		void LoadTemplateList(CString equipType, std::vector<CString> list);

		bool CheckDuplicatedEquipment(CString eqtType);

		void LoadEwayVMSCateList(CString systemType, short eway_code, CArray<CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct>* list);

		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramEaData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramEmasData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicSVMSData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicBVMSData;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aSTPicEVMSData;	//WangDa added for WVT version

		long lCurrentSelExpressway;
		long lCurrentSelCategory;
		int iInitEquipType;
		CString m_sCurrentSelSystem;
		CString m_sCurrentSelLocation;
		CString m_sCurrentSelTemplate;
		CString m_sCurrentSelVMS;

		long lTmpSelExpressway;
		long lTmpSelCategory;

		BOOL bFromEqtCtrl;
		std::vector<CString> validTemplateIdList;

		CArray <CGlobeVar::ST_T_TID, CGlobeVar::ST_T_TID> aListTID, aListTIDs;
		CArray <CGlobeVar::ST_T_TMD, CGlobeVar::ST_T_TMD> aListTMD, aListTMDs;
		CArray <CGlobeVar::ST_T_TED, CGlobeVar::ST_T_TED> aListTED, aListTEDs;
		CArray <CGlobeVar::ST_T_TTD, CGlobeVar::ST_T_TTD> aListTTD, aListTTDs;

		CArray <CGlobeVar::ST_T_SVMS, CGlobeVar::ST_T_SVMS> aListSVMS, aListSVMSs;
		CArray <CGlobeVar::ST_T_BVMS, CGlobeVar::ST_T_BVMS> aListBVMS, aListBVMSs;
		CArray <CGlobeVar::ST_T_TIP, CGlobeVar::ST_T_TIP> aListTIP, aListTIPs;
		CArray <CGlobeVar::ST_T_TEP, CGlobeVar::ST_T_TEP> aListTEP, aListTEPs;
		CArray <CGlobeVar::ST_T_TTP, CGlobeVar::ST_T_TTP> aListTTP, aListTTPs;

		CArray <CGlobeVar::ST_T_COLORVMS, CGlobeVar::ST_T_COLORVMS> aListSGTAVMS, aListSGTAVMSs;
		CArray <CGlobeVar::ST_T_COLORVMS, CGlobeVar::ST_T_COLORVMS> aListSGTEVMS, aListSGTEVMSs;

		CArray <CGlobeVar::ST_T_RVMS, CGlobeVar::ST_T_RVMS&> aListRVMS, aListRVMSs;
		CArray <CGlobeVar::ST_T_CVMS, CGlobeVar::ST_T_CVMS&> aListCVMS, aListCVMSs;
		CArray <CGlobeVar::ST_T_VMS1, CGlobeVar::ST_T_VMS1&> aListVMS1, aListVMS1s;
		CArray <CGlobeVar::ST_T_VMS2, CGlobeVar::ST_T_VMS2&> aListVMS2, aListVMS2s;
		CArray <CGlobeVar::ST_T_EVMS, CGlobeVar::ST_T_EVMS> aListEVMS, aListEVMSs;     //WangDa added for WVT version

		CGlobeVar::SVMS_PAGE stSVMS;
		CGlobeVar::BVMS_PAGE stBVMS;
		CGlobeVar::EVMS_PAGE stEVMS;      //WangDa added for WVT version
		CGlobeVar::ST_T_TID stTTID;
		CGlobeVar::ST_T_TMD stTTMD;
		CGlobeVar::ST_T_TED stTTED;
		CGlobeVar::ST_T_TTD stTTTD;

		CGlobeVar::ST_T_SVMS stTSVMS;
		CGlobeVar::ST_T_COLORVMS sgtTAVMS;
		CGlobeVar::ST_T_BVMS stTBVMS;
		CGlobeVar::ST_T_EVMS stTEVMS;      //WangDa added for WVT version

		CArray <CGlobeVar::ST_Eway_Config_VMS_Lib, CGlobeVar::ST_Eway_Config_VMS_Lib> aTableEWAY_CODE_LAB;
		CArray <CGlobeVar::ST_Eac_Config_VMS_Lib, CGlobeVar::ST_Eac_Config_VMS_Lib> aTableEAC_ID_DESC;
		CArray <CGlobeVar::ST_Pgs_Area_Config_VMS_Lib, CGlobeVar::ST_Pgs_Area_Config_VMS_Lib> aTablePGS_AREA_DESC;
		CGlobeVar::ST_Eway_Config_VMS_Lib stEway_Config_VMS_Lib;
		CGlobeVar::ST_Eac_Config_VMS_Lib stEac_Config_VMS_Lib;

		CArray <CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct> aTabelCATG_CODE_LAB;
		CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct> aTabelEwayVMSCate;

		CGlobeVar::ST_VMSMsgCateStruct stVMSMsgCateStruct;

		int iIndex_Bas;
		int iList_Count;
		int iSelListIdx;
		CString	sSubItemIndex;
		CImageList m_ImageList, m_ImageList_s;		
		CImageList* m_pImageListEa;
		CImageList* m_pImageListEmas;
		CImageArea m_ImageArea;	

		CImageList m_ImageList_STSVMS, m_ImageList_s_STSVMS;	
		CImageList m_ImageList_STBVMS, m_ImageList_s_STBVMS;
		CImageList m_ImageList_STEVMS, m_ImageList_s_STEVMS;      //WangDa added for WVT version

		struct ST_VMS_LIB_UPDATED
		{
			CString sEquipment;
			long lExpressway;
			long lCategory;
			BOOL bModified;
		};
		CArray <ST_VMS_LIB_UPDATED, ST_VMS_LIB_UPDATED> aVmsLibUpdatedRecord;
		ST_VMS_LIB_UPDATED stUpdate;

		CCorbaIwClient *pCorbaClient;
		int iThreadRetVal;
		CString sUserID;

		CTime tTid, tTmd, tTed, tTtd, tSvms, tBvms, tTip, tTep, tTtp, tRvms, tCvms, tVms1, tVms2, tEvms;

	private:
		CString m_currentMessage;
		BOOL bKeyMove;
		CControllableDialog* GetLibDlg(CString eqtLocation, CString eqtType);
		void FilterVmsCateList(CString systemType, CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct>& list);
		void ShowDebugMessage(CString sID);
		int GetPctgmLoc(unsigned short rCode);
		int GetPctgmLocEa(unsigned short rCode);
		int GetPctgmLocEmas(unsigned short rCode);
		int GetPctgmLoc_STSVMS(unsigned short rCode);
		int GetPctgmLoc_STBVMS(unsigned short rCode);
		int GetPctgmLoc_STEVMS(unsigned short rCode);     //WangDa added for WVT version
		void SetEnableTemplateCombo();
		BOOL IsKeywordMatch(CString msg);
		CIWErrorLog m_Log;

		void WaitForThreadToTerminate(HANDLE hThread);
		void PeekMessageLoop();
		CWinThread* m_pWorkerThread;

		BOOL IsInTheList_VMS(CString VMS);
		BOOL IsInTheList_Cate(CString VMS, long lCate);
		CString GetSystemFromEqtName(CString eqtName);

		long GetExpresswayTypeCode(CString systemType, CString locationType);
		long GetSelectedCategory();
		CString GetSelectedName(CComboBox& combo);

		// Implementation
	protected:
		bool TriggerUpdate_TIDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_TMDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_TEDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_TTDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_STAVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_STColorAVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_STTMDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_STEVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_STColorEVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_TIPLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_TEPLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_TTPLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_RVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_CVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_VMS1Library(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);
		bool TriggerUpdate_VMS2Library(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate);

		struct ST_VMS_LIB
		{
			CString sSystem;
			CString sLocation;
			CString sName;
			int		iControlDlgID;
			CControllableDialog	*pWnd;
		};
		CArray<ST_VMS_LIB, ST_VMS_LIB> aListTempSupport;

		int iTotalVmsLib;
		std::vector<ST_VMS_LIB>  stVmsLib;

		// Generated message map functions
		//{{AFX_MSG(CVmsLibDlg)
		virtual BOOL OnInitDialog();
		afx_msg void OnSelchangeEquipment();
		afx_msg void OnCateEdit();
		virtual void OnCancel();
		afx_msg void OnClickList(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnRClickList(NMHDR* pNMHDR, LRESULT* pResult);
		virtual void OnOK();
		afx_msg void OnSelchangeExpresswayType();
		afx_msg void OnSelchangeCategoryType();
		afx_msg void OnClose();
		afx_msg void OnItemchangedList(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnKeydownList(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
		afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
		afx_msg void OnTimer(UINT nIDEvent);
		afx_msg void OnSearch();
		afx_msg void OnCheckAll();
		afx_msg void OnSelchangeTemplateType();
		afx_msg void OnSelchangeSystemType();
		afx_msg void OnUpdatedCate();
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VMSLIBDLG_H__D7E7591A_6574_11D7_8D32_00B0D0A11347__INCLUDED_)
