/******************************************************************************************/
/* 										TaggingDlg.h									  */
/*----------------------------------------------------------------------------------------*/ 
/*     This class is to implement EMAS equipment tagging functionalities for IW			  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : ZhuoLiang, KokWee															  */
/* Created :																			  */
/******************************************************************************************/

#if !defined(AFX_TAGGINGDLG_H__4AC202B3_A628_4F08_9A19_976D4D25DB59__INCLUDED_)
#define AFX_TAGGINGDLG_H__4AC202B3_A628_4F08_9A19_976D4D25DB59__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TaggingDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CTaggingDlg dialog
#include "ReportCtrl.h"
#include "GlobeVar.h"					//*YL*
#include "ControllableDialog.h"			//*YL*			
#include "EquipCtrlSubDlg.h"			//*YL*

#define	EQT_ID_COLUMN			0		//*YL*
#define	TAGGING_MODE_COLUMN		2		//*YL*

#define CONTROL_TYPE_CODE_CDG	"cdg"	//*YL*


// Constant for defining the array size of the EMAS equipments
#define TAG_PMCS_VEN_TITLE			0
#define TAG_PMCS_VEN_START			TAG_PMCS_VEN_TITLE+1
#define TAG_PMCS_VEN_END			TAG_PMCS_VEN_START+7

#define TAG_PMCS_AIRCON_TITLE		TAG_PMCS_VEN_END+1
#define TAG_PMCS_AIRCON_START		TAG_PMCS_AIRCON_TITLE+1
#define TAG_PMCS_AIRCON_END			TAG_PMCS_AIRCON_START+1

#define TAG_PMCS_LIGHTING_TITLE		TAG_PMCS_AIRCON_END+1
#define TAG_PMCS_LIGHTING_START		TAG_PMCS_LIGHTING_TITLE+1
#define TAG_PMCS_LIGHTING_END		TAG_PMCS_LIGHTING_START+6

#define TAG_PMCS_DRAINAGE_TITLE		TAG_PMCS_LIGHTING_END+1
#define TAG_PMCS_DRAINAGE_START		TAG_PMCS_DRAINAGE_TITLE+1
#define TAG_PMCS_DRAINAGE_END		TAG_PMCS_DRAINAGE_START+5

#define TAG_PMCS_DOOR_TITLE			TAG_PMCS_DRAINAGE_END+1
#define TAG_PMCS_DOOR_START			TAG_PMCS_DOOR_TITLE+1
#define TAG_PMCS_DOOR_END			TAG_PMCS_DOOR_START+5

#define TAG_PMCS_POWER_TITLE		TAG_PMCS_DOOR_END+1
#define TAG_PMCS_POWER_START		TAG_PMCS_POWER_TITLE+1
#define TAG_PMCS_POWER_END			TAG_PMCS_POWER_START+27		

#define TAG_PMCS_COMM_TITLE			TAG_PMCS_POWER_END+1
#define TAG_PMCS_COMM_START			TAG_PMCS_COMM_TITLE+1
#define TAG_PMCS_COMM_END			TAG_PMCS_COMM_START		
	
#define TAG_PMCS_FIREALARM_TITLE	TAG_PMCS_COMM_END+1			
#define TAG_PMCS_FIREALARM_START	TAG_PMCS_FIREALARM_TITLE+1
#define TAG_PMCS_FIREALARM_END		TAG_PMCS_FIREALARM_START

#define TAG_FCT_TITLE				TAG_PMCS_FIREALARM_END+1
#define TAG_FCT_START				TAG_FCT_TITLE+1
#define TAG_FCT_END					TAG_FCT_START + 11

#define TAG_WVT_TITLE				TAG_FCT_END+1				//WangDa modified for WVT version
#define TAG_WVT_START				TAG_WVT_TITLE+1
#define TAG_WVT_END					TAG_WVT_START + 23

#define TAG_SGT_TITLE				TAG_WVT_END+1				//Zhenbiao added for SGT version
#define TAG_SGT_START				TAG_SGT_TITLE+1
#define TAG_SGT_END					TAG_SGT_START + 26
//EA
#define TAG_EA_TITLE TAG_SGT_END+1
#define TAG_EA_START TAG_EA_TITLE+1

#define TAG_EA_AVMS_TITLE TAG_EA_TITLE+1
#define TAG_EA_AVMS_START TAG_EA_AVMS_TITLE+1
#define TAG_EA_AVMS_END TAG_EA_AVMS_START+1

#define TAG_EA_CCMS_TITLE TAG_EA_AVMS_END+1
#define TAG_EA_CCMS_START TAG_EA_CCMS_TITLE+1
#define TAG_EA_CCMS_END TAG_EA_CCMS_START+25

#define TAG_EA_CRAC_TITLE TAG_EA_CCMS_END+1
#define TAG_EA_CRAC_START TAG_EA_CRAC_TITLE+1
#define TAG_EA_CRAC_END TAG_EA_CRAC_START

#define TAG_EA_DSSS_TITLE TAG_EA_CRAC_END+1
#define TAG_EA_DSSS_START TAG_EA_DSSS_TITLE+1
#define TAG_EA_DSSS_END TAG_EA_DSSS_START+3

#define TAG_EA_TICSS_TITLE TAG_EA_DSSS_END+1
#define TAG_EA_TICSS_START TAG_EA_TICSS_TITLE+1
#define TAG_EA_TICSS_END TAG_EA_TICSS_START+2

#define TAG_EA_END TAG_EA_TICSS_END

//PGS
//#define TAG_PGS_TITLE TAG_EA_END+1
//#define TAG_PGS_START TAG_PGS_TITLE+1
//#define TAG_PGS_END TAG_PGS_START+5



#define TAG_TOTAL TAG_EA_END+1

class CTaggingDlg : public CControllableDialog
{
// Construction
public:
	CTaggingDlg(CWnd* pParent = NULL);   // standard constructor

	//CString stTaggingCtl[TAG_TOTAL];	
	TV_INSERTSTRUCT TreeCtrlItem;


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTaggingDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL
	 

//*YL*---------------------------------------------------------
public:
	struct ST_EQT_TAG {
		CString sDesc;
		CString sType;
	};
	CButton *pTagModeButtion1;
	CButton *pTagModeButtion2;
	CButton *pTagModeButtion3;

	ST_EQT_TAG stTaggingCtl[TAG_TOTAL];
	ST_EQT_TAG TT172TaggingCtl[16];				//WangDa added for TT172

	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> aEMASEqtInfo;
	CArray <CGlobeVar::ST_EAEqtInfoStruct, CGlobeVar::ST_EAEqtInfoStruct> aEAEqtInfo;
	CArray <CGlobeVar::ST_PGSEqtInfoStruct, CGlobeVar::ST_PGSEqtInfoStruct> aPGSEqtInfo;
	CGlobeVar::ST_EMASEqtInfoStruct stEMASEqtInfo;
	CGlobeVar::ST_EAEqtInfoStruct stEAEqtInfo;
	CGlobeVar::ST_PGSEqtInfoStruct stPGSEqtInfo;

//	CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> aTableEWAY_CODE_LAB;
//	CGlobeVar::ST_EWayConfigStruct stEWayConfigStruct;

	void ClearDisplay();
//	void LoadEwayList();
//	CString GetExpresswayName(unsigned short rEWAY_CODE);
	CString GetTaggingMode(CString sEqt_ID);
	CString GetTaggingMode_EA(CString sEqt_ID);
	CString GetDirectionName(short rDir);

	CString sSelEquipID;
	void SendReplyMsg(const char *CmdID, long ReplyCode);
	void SendEquipmentControl(CString sEquipID);
	void SendEquipmentControl_EA(CString sEquipID);
	void SendEquipmentControl_ST(CString sEquipID);
	void DisplayResult(CString sReply);
	void WVTTaggingStatus(CString sEqt_Type);				//WangDa created for WVT version
	void SGTTaggingStatus(CString sEqt_Type);				//WangDa created for WVT version

	CArray<CEquipCtrlSubDlg::CmdReplyList, CEquipCtrlSubDlg::CmdReplyList> cmdReplyList;

	CString sTaggingComment;
//*YL*---------------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTaggingDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelChangedTagEqt(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnTagMode1Radio();
	afx_msg void OnTagMode2Radio();
	afx_msg void OnTagMode3Radio();
	afx_msg void OnClickTagEqtList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnTagChangeApply();
	virtual void OnCancel();
	afx_msg void OnItemchangedTageqtList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnKeydownTageqtList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnBtnTaggedEquipment();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:	
	void InitArray();
	void InitTree();
	BOOL InitTreeRootItem(HTREEITEM hParent,HTREEITEM *hItem, CString sTitle, LPARAM lParam);
	BOOL InitTreeSubItem(HTREEITEM hParent, CString sTitle, LPARAM lParam);
	//
	//void GetEqtTaggingList(CString eqtName );
   
	CString GetTaggingMode_ST(CString sEqt_ID);
    void GetEqtTaggingListITS(CString eqtName, CString its_id );
	CString sITS_ID;
private:
// Dialog Data
	//{{AFX_DATA(CTaggingDlg)
	enum { IDD = IDD_DLG_TAGGING };
	CEdit	m_cEditComment;
	CStatic	m_cCDGRes;
	CButton	m_TagChangeApply;
	CTreeCtrl	m_SelectTree;
	CReportCtrl	m_TaggingList;
	CString	m_Comment;
	CString	m_sEditComment;
	//}}AFX_DATA

	CString m_equipType;
	CString m_TaggingMode;	
	BOOL bKeyMove;				//*YL*
	CIWErrorLog log;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TAGGINGDLG_H__4AC202B3_A628_4F08_9A19_976D4D25DB59__INCLUDED_)
