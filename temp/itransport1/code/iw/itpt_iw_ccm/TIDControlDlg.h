#if !defined(AFX_TIDCONTROLDLG_H__F89FED3A_4561_11D7_8D19_00B0D0A11347__INCLUDED_)
#define AFX_TIDCONTROLDLG_H__F89FED3A_4561_11D7_8D19_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// TIDControlDlg.h : header file
//
#include "ImageArea.h"
#include "VMSDialog.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"
/////////////////////////////////////////////////////////////////////////////
// CTIDControlDlg dialog

struct TIDMultiDefault
{
	CString eqtid;
	CGlobeVar::ST_TID tidvms;
};

class CTIDControlDlg : public CVMSDialog
{
// Construction
public:
    void ParseCommand(CString sCommand);
//    BOOL ShrinkDialog();
    CTIDControlDlg(CWnd* pParent = NULL);   // standard constructor

    void DoAction(CString sType, CString sCommand);

    OPE_STATUS ShowCurrentStatus(CGlobeVar::ST_TID stTid);
    void HideCurrentStatus(BOOL bHide); 
    void ShowNewStatus(CGlobeVar::ST_T_TID stTTid);    //*YL*
    void HideNewStatus(BOOL bEnable);

    CString GetPctgmName(unsigned short rCode);        //*YL*
    CGlobeVar::ST_TID GetCurrentStatus();

    CGlobeVar::ST_TID stCurStatus;
    CGlobeVar::ST_TID stNewStatus;
    CString sSelEquipID;
    CString sSelEquipCmd;

	CIWErrorLog log;
	bool bMutipleEqt;
	CString m_MultipleEqt;
	std::vector<TIDMultiDefault> m_MultiDefault;
	std::vector<CString> FailedEqt;

private:
    void DecodeCDDCmd(CString strEqValue);
    void DecodeCDLCmd(int iValSelected);
    void ClearCurrentStatus();
    void ClearAllStatus();
    void AddToCmdList(CString sEquipID);
    void SendEquipmentControl(CString sEquipID);
	void SendMultiEquipmentControl();
    void LineMsgOutput(CString &sMsgOut);
    void DisplayResult(CString sReply);
	void LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TID &stTid);
	void SetNewTIDDefaultVMS(CString EquipmentID);
	bool IsEqtInMultiDefaultList(CString equipID);

    bool bBtnStatus;
    bool bGisEC;
    bool bPPEdit;
    CString sFlashingDesc[4];

public:
//    void EnableButton(BOOL bEnable);

// Dialog Data
    //{{AFX_DATA(CTIDControlDlg)
    enum { IDD = IDD_DLG_TID_CTL };
    CStatic    m_cOpeState;
    CStatic    m_cCDLRes;
    CStatic    m_cCDDRes;
    CStatic    m_Mark;
    CImageArea    m_NewIcon;
    CImageArea    m_CurIcon;
    CStatic    m_NewAltLine2;
    CStatic    m_CurLine1;
    CStatic    m_NewLine2;
    CStatic    m_NewLine1;
    CStatic    m_NewFlash;
    CStatic    m_NewBright;
    CStatic    m_NewAltLine1;
    CStatic    m_CurLine2;
    CStatic    m_CurFlash;
    CStatic    m_CurBright;
    CStatic    m_CurAltLine2;
    CStatic    m_CurAltLine1;
    CString    m_sOpeState;
    int        m_nBrightness;
    //}}AFX_DATA


// Overrides
    // ClassWizard generated virtual function overrides
    //{{AFX_VIRTUAL(CTIDControlDlg)
    protected:
    virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
    //}}AFX_VIRTUAL

// Implementation
protected:

    // Generated message map functions
    //{{AFX_MSG(CTIDControlDlg)
    afx_msg void OnApply();
    afx_msg void OnVmsLib();
    afx_msg void OnRadioBrightness();
    virtual BOOL OnInitDialog();
    afx_msg void OnDefault();
    afx_msg void OnCancel();
    afx_msg void OnViewGis();
    //}}AFX_MSG
    DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_TIDCONTROLDLG_H__F89FED3A_4561_11D7_8D19_00B0D0A11347__INCLUDED_)
