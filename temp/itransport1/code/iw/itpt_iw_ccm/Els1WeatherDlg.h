#if !defined(AFX_ELS1WEATHERDLG_H__79E4F192_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
#define AFX_ELS1WEATHERDLG_H__79E4F192_332C_11D7_8D0E_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els1WeatherDlg.h : header file
//

#include "ControllableDialog.h"

/////////////////////////////////////////////////////////////////////////////
// CEls1WeatherDlg dialog

class CEls1WeatherDlg : public CControllableDialog
{
// Construction
public:
	void DisableEditFields(BOOL flag);
	void SetTextField(CIRDataWeather *pIrWeatherPtr);
	void RetrieveDlgData(CIRDataWeather *pIrWeatherPtr);
	CEls1WeatherDlg(CWnd* pParent = NULL);   // standard constructor
	int CreateContent(CDC *pDC, int YCoor); // added by XS
    void DisableComments(BOOL flag);
// Dialog Data
	//{{AFX_DATA(CEls1WeatherDlg)
	enum { IDD = IDD_DLG_ELS_EVENT_WEATHER };
	CEdit	m_Comments;
	CComboBox	m_Visibility;
	CComboBox	m_Opinion;
	CComboBox	m_WeatherEvent;
	CComboBox	m_WeatherDetail;
	CString	m_strComments;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls1WeatherDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


//*YL*------------------------------------------------
	// ***************************************
	// for I/O use -- to|from database
//	CString strWeather_Event_Rain;
//	CString strWeather_Event_Wind;
//	BOOL strWeather_Event_Bush_Fire;
//	BOOL strWeather_Event_Haze;
//	CString strOpinion;
//	CString strVisibility;
//	CString strComments;
	// ***************************************
//*YL*------------------------------------------------


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls1WeatherDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeWeatherEvent();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	CString GetVisibilityDesc(int nID);
	CString GetOpinionDesc(int nID);
	CString GetWeatherEventDesc(int nID);
	CString GetWeatherDetailDesc(int nEventID,int nID);
	int GetWeatherEventID(CString sDesc);
	int GetWeatherDetailID(CString sDesc);
	int GetOpinionID(CString sDesc);
	int GetVisbilityID(CString sDesc);

	//added by XS
	CString GetWeatherEvent();
	CString GetWeather();
	CString GetOpinion();
	CString GetVisibility();
	CString GetComments();
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS1WEATHERDLG_H__79E4F192_332C_11D7_8D0E_00B0D0A11347__INCLUDED_)
