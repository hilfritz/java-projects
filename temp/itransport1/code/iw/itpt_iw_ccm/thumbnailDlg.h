// thumbnailDlg.h : header file
//
//{{AFX_INCLUDES()
#include "commondialog.h"
//}}AFX_INCLUDES

#if !defined(AFX_THUMBNAILDLG_H__98C53A4C_3F9C_4588_B819_2CE493C4C690__INCLUDED_)
#define AFX_THUMBNAILDLG_H__98C53A4C_3F9C_4588_B819_2CE493C4C690__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include	"resource.h"
#include	"ImageArea.h"
#include	<vector>


#include	"ReportCtrl.h"	
#include	"GlobeVar.h"
#include	"ControllableDialog.h"

#define		MaxPathLen		500		

#define		ColorBitDepth	4		//bit

#define		GOOD_PIC		0
#define		DRAW_ONLY		1
#define		SIZE_ERROR		2
#define		COLOR_ERROR		3	
#define		FILE_NOT_EXIST	4
#define		NOT_BMP_FILE	5
#define		BAD_FILE		6
#define		QUIT			7


/////////////////////////////////////////////////////////////////////////////
// CThumbnailDlg dialog

class CThumbnailDlg : public CControllableDialog
{
// Construction
public:
	CThumbnailDlg(CWnd* pParent = NULL);	// standard constructor

	void  DrawSelectedImage();	// draw the selected thumbnail image in full size
	
	void InitData();
	void InitPictogramData();
	void ClearInputArea();
	int  GetTableIdx(int idxInList);
	int  GetListIdx(int idxInTable);
	void GetImgList();
	void DrawImgList();
	void SynTableList();
	void CheckImageFiles();
	CString GetFileNameOnly(CString str);
	void EnableInputArea(BOOL bStatus);

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aFilteredPictogramData;
	int iCt;
	int iSelTabItem;
	CString strBmpFileName;
	CString sMode;
	
    int	iTHUMBNAIL_WIDTH,iTHUMBNAIL_HEIGHT;
	CString sITS, sPIC_TYPE;
	int iMAXPIC;
	void DoAction(CString sType, CString sCommand);

// Dialog Data
	//{{AFX_DATA(CThumbnailDlg)
	enum { IDD = IDD_THUMBNAIL_DIALOG };
	CComboBox	m_resolutionList;
	CStatic	m_StaticID;
	CStatic	m_StaticDesc;
	CButton	m_BtnDiscard;
	CButton	m_BtnConfirm;
	CButton	m_BtnModify;
	CButton	m_BtnLoadPic;
	CButton	m_BtnDelete;
	CButton	m_BtnAdd;
	CButton	m_BtnClear;
	CButton	m_ok1;
	CEdit	m_edit2;
	CEdit	m_edit1;
	CReportCtrl	m_ListThumbnail;
	CImageArea	m_ImageRect;
	CImageArea	m_ImageRectST;
	CCommonDialog1	m_cd1;
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CThumbnailDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);	// DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	void AddToResolutionList(int width, int height);
	void InitResolutionCombo();
	void FilterImageList(CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>& destList);

	struct PictoResolutionStruct {
		int width;
		int height;
		bool operator==(const PictoResolutionStruct& rhs)
		{
			if ((width == rhs.width) && (height == rhs.height))
				return true;
			else
				return false;
		}
	};
	std::vector<PictoResolutionStruct> m_pictoResolutionList;
	std::vector<int> m_pictoResolutionCountList;
	int IsInResolutionList(PictoResolutionStruct& pictoResolutionStruct);
	bool IsCorrectSize(CString strPath);
	HICON m_hIcon;
	int m_filterWidth, m_filterHeight;
	int m_curSel;

	CImageList				m_ImageListThumb;		// image list holding the thumbnails
	std::vector<CString>	m_VectorImageNames;		// vector holding the image names
	int						iSelectedItem;


	// Generated message map functions
	//{{AFX_MSG(CThumbnailDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg void OnPaint();
	afx_msg HCURSOR OnQueryDragIcon();
	afx_msg void OnBtnLoad();
	afx_msg void OnClickListThumb(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnKeydownListThumb(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnButtonDelete();
	afx_msg void OnButtonAdd();
	afx_msg void OnButtonClear();
	afx_msg void OnBtnOk();
	afx_msg void OnBTNCancel();
	afx_msg void OnBtnModify();
	afx_msg void OnBtnDiscard();
	afx_msg void OnBtnConfirm();
	afx_msg void OnClose();
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	afx_msg void OnSelchangeResolutionCombo();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_THUMBNAILDLG_H__98C53A4C_3F9C_4588_B819_2CE493C4C690__INCLUDED_)
