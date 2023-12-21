// TICControlDlg.h: interface for the CTICControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TICCONTROLDLG_H__57487833_9C92_4E6F_A4C3_B48C40EFAB47__INCLUDED_)
#define AFX_TICCONTROLDLG_H__57487833_9C92_4E6F_A4C3_B48C40EFAB47__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TICControlDlg.h : header file
//
#include "VMSDialog.h"
#include "ImageArea.h"
#include "ReportCtrl.h"

#define		PICTO_WIDTH			48
#define		PICTO_HEIGHT		48

/////////////////////////////////////////////////////////////////////////////
// CTICControlDlg dialog

class CTICControlDlg : public CVMSDialog
{
// Construction
public:
	CTICControlDlg(CWnd* pParent = NULL);   // standard constructor
	~CTICControlDlg();
	void DoAction(CString sType, CString sCommand);

	CGlobeVar::ST_TIC stCurStatus;
	CGlobeVar::ST_TIC stNewStatus;

	CString sEquipType;
	CString sSelEquipID;
	CString sSelEquipCmd;

private:
	bool IsBlankTemplate(int templateId);
	bool IsFlashing(int flashMode);
	bool IsPageSet(CGlobeVar::ST_TIC stTic, int pageIndex);
	bool IsPageEnabled(CGlobeVar::ST_TIC stTic, int pageIndex);
	BOOL IsPageUnlocked(CGlobeVar::ST_TIC stTic, int pageIndex);
	void UpdateImage(CImageArea &image, CString name);
	void fromString(CGlobeVar::ST_TIC &stTic, CString resource);
	void AddCmdMsg(CString sEquipID);
	void AddCmdDim(CString sEquipID);
	CString FormMsgControl(int displayMode, int toggleMode, int msgPriority, CString flashing, CString message);
	CString FormDimControl(int dimMode, int dimLevel);
	CString getStringContent(CGlobeVar::ST_TIC stTic, short toggleDuration);
	bool IsKeywordMatch(CString msg, CString searchStr);
	int GetImageIndex(CString desc);

	void ShowCurrentStatus();
	void ShowNewStatus();

	void ClearCurrentStatus();
	void ClearNewStatus();

	void UpdateTL(CGlobeVar::ST_TIC stTic);
	void UpdateTR(CGlobeVar::ST_TIC stTic);

	void UpdateBL(CGlobeVar::ST_TIC stTic);
	void UpdateBR(CGlobeVar::ST_TIC stTic);

	void DecodeCDLCmd(CString sCommand);
	void DecodeCDDCmd(CGlobeVar::ST_TIC &stTic, CString resource);
	void ShowEditView(bool bReadOnly);
	bool bPPEdit;
	bool bBtnStatus;
	bool bGisEC;
	bool bToggled;
	int iSelectedPageIndex; // the index of the selected page
	int iBlankTemplateId;
	int iImageTemplateId;
	CMutex m_mutex;

	void SendEquipmentControl(CString sEquipID);
	void DisplayResult(CString sReply);
	void AddToCmdList(CString sEquipID);
	enum PageColumnEnum { LEFT, RIGHT };

protected:
	long lListSelID;
	CImageList m_ImageList;
	CImageArea m_ImageArea;

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
	int GetCurrentPageIndex(PageColumnEnum col); // Return the page number as 0 based index
	bool GetCurrentStatus();
	bool GetCurrentStatus(bool showMsgbox);
	CGlobeVar::ST_TIC GetNewStatus();
	void DrawImgList();
	void GetPictgmImgList();
	void InitDimCtrl();
	void InitPageToggleCtrl();
	void InitToggleCtrl();
	void InitIconBg();
	void SetButtonToggled();
	void SetButtonUnToggled();
	void SetNewDim();
	CString GetPctgmName(unsigned short rCode);
	void OnPageToggle();
	short GetToggleDuration();

	int GetCurrentDisplayMode() const { return stCurStatus.iDisplayMode; }
	void SetCurrentDisplayMode(int mode) { stCurStatus.iDisplayMode = mode; }

	int GetCurrentState() const { return stCurStatus.iVmsStat; }
	void SetCurrentState(int state) { stCurStatus.iVmsStat = state; }

	int GetCurrToggleMode() const { return stCurStatus.iToggleMode; }
	void SetCurrToggleMode(int mode) { stCurStatus.iToggleMode = mode; }

	int GetCurrDimMode() const { return stCurStatus.iDimMode; }
	void SetCurrDimMode(int mode) { stCurStatus.iDimMode = mode; }

	int GetCurrDimLvl() const { return stCurStatus.iDimLvl; }
	void SetCurrDimLvl(int level) { stCurStatus.iDimLvl = level; }

	int GetNewDisplayMode() const { return stNewStatus.iDisplayMode; }
	void SetNewDisplayMode(int mode) { stNewStatus.iDisplayMode = mode; }

	int GetNewToggleMode() const { return stNewStatus.iToggleMode; }
	void SetNewToggleMode(int mode) { stNewStatus.iToggleMode = mode; }

	int GetNewMessagePriority() const { return stNewStatus.iMsgPriority; }
	void SetNewMessagePriority(int priority) { stNewStatus.iMsgPriority = priority; }

	int GetNewDimMode() const { return stNewStatus.iDimMode; }
	void SetNewDimMode(int mode) { stNewStatus.iDimMode = mode; }

	int GetNewDimLvl() const { return stNewStatus.iDimLvl; }
	void SetNewDimLvl(int level) { stNewStatus.iDimLvl = level; }

// Dialog Data
	//{{AFX_DATA(CTICControlDlg)
	enum { IDD = IDD_DLG_TIC_CTL };
	CEdit	m_filter;
	CButton	m_flashBR;
	CButton	m_flashBL;
	CButton	m_flashTR;
	CButton	m_flashTL;
	CButton	m_radioBL;
	CButton	m_radioBR;
	CStatic	m_pageTR;
	CStatic	m_pageTL;
	CButton	m_blankBL;
	CButton	m_blankBR;
	CButton	m_blankTL;
	CButton	m_blankTR;
	CComboBox	m_newToggle;
	CEdit	m_currToggle;
	CButton	m_enableTR;
	CButton	m_enableTL;
	CButton	m_enableBR;
	CButton	m_enableBL;
	CImageArea	m_newIconBR;
	CImageArea	m_newIconBL;
	CImageArea	m_curIconTR;
	CButton	m_newPageTggl;
	CButton	m_currPageTggl;
	CStatic	m_cCDLRes;
	CStatic	m_cCDDRes;
	CReportCtrl	m_ListPiclibTmd;
	CStatic	m_cOpeState;
	CStatic	m_Mark;
	CImageArea	m_NewIcon;
	CStatic	m_NewFlash;
	CImageArea	m_curIconTL;
	CString	m_sOpeState;
	CComboBox	m_newDimMode;
	CComboBox	m_newDimLvl;
	CStatic	m_currDimModeLbl;
	CStatic	m_currDimLvlLbl;
	CEdit	m_currDimLvl;
	CEdit	m_currDimMode;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CTICControlDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CTICControlDlg)
	afx_msg void OnApply();
	afx_msg void OnVmsLib();
	virtual BOOL OnInitDialog();
	afx_msg void OnDefault();
	afx_msg void OnCancel();
	afx_msg void OnViewGis();
	afx_msg void OnDblclkListPiclibTic(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnSelchangeDimMode();
	afx_msg void OnSelchangeDimLvl();
	afx_msg void OnSelchangeToggle();
	afx_msg void OnNewPageTggl();
	afx_msg void OnCurPageTggl();
	afx_msg void OnRadioBL();
	afx_msg void OnRadioBR();
	afx_msg void OnEnableBL();
	afx_msg void OnEnableBR();
	afx_msg void OnBlankBL();
	afx_msg void OnBlankBR();
	afx_msg void OnNewIconBL();
	afx_msg void OnNewIconBR();
	afx_msg void OnNewLFlash();
	afx_msg void OnNewRFlash();
	afx_msg void OnTimer(UINT nIDEvent);
	afx_msg void OnChangeFilter();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TICCONTROLDLG_H__57487833_9C92_4E6F_A4C3_B48C40EFAB47__INCLUDED_)
