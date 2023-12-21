#if !defined(AFX_PICTOGRAMSELECTIONDLG_H__A2344B55_1EB7_47F9_A388_17BF1A695A7C__INCLUDED_)
#define AFX_PICTOGRAMSELECTIONDLG_H__A2344B55_1EB7_47F9_A388_17BF1A695A7C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// PictogramSelectionDlg.h : header file
// Copyright 2010 (C) Steria Asia Pte Ltd
// Author Dinh Khac Thanh

#include "ReportCtrl.h"	
#include "GlobeVar.h"
#include "ImageArea.h"
/////////////////////////////////////////////////////////////////////////////
// CPictogramSelectionDlg dialog

class CIWApp;
class CMainFrame;
class CPictogramSelectionDlg : public CDialog
{
	// Construction
	public:
		CPictogramSelectionDlg(CWnd* pParent = NULL);   // standard constructor
		void SetFilterHeight(int height);
		void SetFilterWidth(int width);
		void SetITS(CString itsName);
		void SetEquipmentType(CString eqtType);
		void FilterImageFiles();
		int GetSelectedPicCode() const;
		CString GetSelectedPicPath();

		// Dialog Data
		//{{AFX_DATA(CPictogramSelectionDlg)
		enum { IDD = IDD_PICTOGRAM_SELECTION_DLG };
		CEdit	m_searchBox;
		CButton	m_refreshBtn;
		CButton     m_cancelBtn;
		CButton     m_selectBtn;
		CReportCtrl m_pictoListCtrl;
		//}}AFX_DATA

		// Overrides
		// ClassWizard generated virtual function overrides
		//{{AFX_VIRTUAL(CPictogramSelectionDlg)
	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		virtual BOOL PreTranslateMessage(MSG* pMsg);
		//}}AFX_VIRTUAL

		// Implementation
	protected:
		void InitData();
		void InitPictogramData();
		void GetImgList();
		void DrawImgList();
		bool IsKeywordMatch(CString msg);
		void FilterByKeyword();
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
		CImageArea m_ImageRect;
		CImageList m_imageList;
		int m_filterWidth, m_filterHeight;
		CString m_itsName, m_eqtType;
		int iSelected;
		int iSelectedId;
		CString sSelectedPath;

		CIWApp *pApp;
		CMainFrame *pFrame;

		// Generated message map functions
		//{{AFX_MSG(CPictogramSelectionDlg)
		void OnOK();
		afx_msg void OnCancel();
		afx_msg void OnSelect();
		virtual BOOL OnInitDialog();
		afx_msg void OnItemchanged(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnKeywordFilterBtn();
	afx_msg void OnRclickListThumb(NMHDR* pNMHDR, LRESULT* pResult);
		afx_msg void OnClickList(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_PICTOGRAMSELECTIONDLG_H__A2344B55_1EB7_47F9_A388_17BF1A695A7C__INCLUDED_)
