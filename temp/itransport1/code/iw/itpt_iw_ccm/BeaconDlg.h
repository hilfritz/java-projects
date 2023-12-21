#if !defined(AFX_BEACONDLG_H__DB8B9D84_687E_48A7_9095_FD085F1D19D3__INCLUDED_)
#define AFX_BEACONDLG_H__DB8B9D84_687E_48A7_9095_FD085F1D19D3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// BeaconDlg.h : header file
//

#include "mmsystem.h"

/////////////////////////////////////////////////////////////////////////////
// CBeaconDlg dialog
#include "BDialog.h"
#include "ImageArea.h"
//#include "IWBitmap.h"

class CBeaconDlg : public CBDialog
{
// Construction
public:
	virtual BOOL PreTranslateMessage(MSG* pMsg);

	CBeaconDlg(CWnd* pParent = NULL);   // standard constructor
	~CBeaconDlg();

	CBitmap oBitmapAlertOn,oBitmapAlertOff;
//	CIWBitmap oBitmapAlertOn,oBitmapAlertOff;
	CBitmap oBitmapAlarmOn,oBitmapAlarmOff;
	CBitmap oBitmapFireOn,oBitmapFireOff;
	CBitmap oBitmapFloodOn,oBitmapFloodOff;
	int altCount,i;
	bool m_bAlert;
	bool m_bAlarm;
	bool m_bFire;
	bool m_bFlood;
    CToolTipCtrl m_tooltip;
    bool m_bFireLocation[7]; //Zhenbiao modified for SGT version
	virtual void SetFireBeacon(CString test);

// Dialog Data
	//{{AFX_DATA(CBeaconDlg)
	enum { IDD = IDD_DLG_BEACON };
	CStatic	m_Flood;
	CImageArea	m_Background;
	CStatic	m_Alarm;
	CStatic	m_Alert;
	CStatic	m_Fire;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CBeaconDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	// Generated message map functions
	//{{AFX_MSG(CBeaconDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnTimer(UINT nIDEvent);
	virtual void OnCancel();
	virtual void OnOK();
	afx_msg void OnLButtonDown(UINT nFlags, CPoint point);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
	void OnIWHelp();
private:
	BOOL    m_bFireAlarmPlay;
	BOOL	m_bMute;
	UINT m_nNumMixers;
	HMIXER m_hMixer;
	MIXERCAPS m_mxcaps;

	bool PlayResource(LPTSTR  lpname);

	CString m_strDstLineName, m_strMuteControlName;
	DWORD m_dwMuteControlID;

	BOOL amdUninitialize();
	BOOL amdInitialize();
	BOOL amdGetMasterMuteControl();
	BOOL amdGetMasterMuteValue(LONG &lVal) const;
	BOOL amdSetMasterMuteValue(LONG lVal) const;



	CString  m_strVolumeControlName;
	DWORD m_dwMinimum, m_dwMaximum;
	DWORD m_dwVolumeControlID;

	BOOL amdVolumeUninitialize();
	BOOL amdVolumeInitialize();
	BOOL amdGetMasterVolumeControl();
	BOOL amdGetMasterVolumeValue(DWORD &dwVal) const;
	BOOL amdSetMasterVolumeValue(DWORD dwVal) const;

};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_BEACONDLG_H__DB8B9D84_687E_48A7_9095_FD085F1D19D3__INCLUDED_)
