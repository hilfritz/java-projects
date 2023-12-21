#if !defined(AFX_ELS2DLG_H__4288DBDE_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
#define AFX_ELS2DLG_H__4288DBDE_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els2Dlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls2Dlg dialog

#include "PartnerDlg.h"
#include "TowInfoDlg.h"
#include "ReportUnSort.h"
//Yinghe
#include "IRDataAccident.h"
#include <afxtempl.h> // *YL*



class CEls2Dlg : public CDialog
{
// Construction
public:
	CEls2Dlg(CWnd* pParent = NULL);   // standard constructor

	void InitPartnerList();
	void InitTowList();
	
// Dialog Data
	//{{AFX_DATA(CEls2Dlg)
	enum { IDD = IDD_DLG_ELS_RESP_ACCIDENT };
	CReportUnSort	m_TowList;
	CReportUnSort	m_PartnerList;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls2Dlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	virtual BOOL OnCommand(WPARAM wParam, LPARAM lParam);
	//}}AFX_VIRTUAL


public:
	void DisableEditFields(BOOL flag);
	void InsertTowRecord(CIRDataBase *pIrIncident);
	void InsertPartnerRecord(CIRDataBase *pIrIncident);
	void RetrieveData(CIRDataBase *pIrIncident);
	void DisplayPartnerList();
	void DisplayTowList();
	int ConvertStr2Int(CString str);

	// ************************
	// for I/O use -- to|from database
	CArray<CPartnerDlg::PartnerData, CPartnerDlg::PartnerData> TablePartnerData;
	CArray<CTowInfoDlg::TowData, CTowInfoDlg::TowData> TableTowData;
	// ************************

	bool bTowAvailable;
	static bool isItemModificable;
	void CreateContent(CDC *pDC, int YCoor);
    
	CString GetStatusTypeDesc(unsigned short status_type_id);
	CString GetTowedTypeDesc(unsigned short towed_type_id);
	CString GetTowingTypeDesc(unsigned short partner_type_id);
	CString GetPartnerTypeDesc(unsigned short towing_type_id);
	
	int CreatePartnerContent(CDC *pDC, int YCoor);
	int CreateTowContent(CDC *pDC, int YCoor);
	int CreateTowContent_Ext(CDC *pDC, int YCoor);

    long PartnerAddVRS();
	long PartnerAddLTM();
	bool isDuplicate(CString sType);
	long getFirstLTMNotificationTime();
	long getFirstVRSNotificationTime();


// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls2Dlg)
	afx_msg void OnPartnerAdd();
	afx_msg void OnTowAdd();
	afx_msg void OnPartnerEdit();
	afx_msg void OnTowEdit();
	virtual BOOL OnInitDialog();
	virtual void OnCancel();
	afx_msg void OnPartnerDelete();
	afx_msg void OnTowDelete();
	afx_msg void OnDblclkPartnerList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnDblclkTowList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnPaint();
	afx_msg void OnPartnerVrs();
	afx_msg void OnPartnerLtm();
	afx_msg void OnClickPartnerList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
private:
	bool GetPartnerField();
	bool GetTowField();
	bool bTowField;
	bool bPartnerField;
	void DisableTowField();
	void DisablePartnerField();
	bool CheckItemModificable(int index);

	unsigned short GetPartnerTypeID(CString sDesc);
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS2DLG_H__4288DBDE_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
