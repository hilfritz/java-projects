// PictogramSelectionDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "PictogramSelectionDlg.h"
#include "MainFrm.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CPictogramSelectionDlg dialog

enum TABLE_LOCATION
{
	PICTURE_LOCATION = 0,
	ID_LOCATION,
	DESCRIPTION_LOCATION,
	DIMENSION_LOCATION,
	STATUS_LOCATION
};

CPictogramSelectionDlg::CPictogramSelectionDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CPictogramSelectionDlg::IDD, pParent), iSelected(-1), m_filterHeight(60), m_filterWidth(60), m_itsName("EMAS"), m_eqtType("VMS")
{
	//{{AFX_DATA_INIT(CPictogramSelectionDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	pApp = (CIWApp*)AfxGetApp();
    pFrame = (CMainFrame*)(pApp->m_pMainWnd);
}

void CPictogramSelectionDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPictogramSelectionDlg)
	DDX_Control(pDX, IDC_SEARCH_STRING, m_searchBox);
	DDX_Control(pDX, IDC_REFRESH, m_refreshBtn);
	DDX_Control(pDX, IDC_CANCEL, m_cancelBtn);
	DDX_Control(pDX, IDC_SELECT, m_selectBtn);
	DDX_Control(pDX, IDC_LIST_THUMB, m_pictoListCtrl);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CPictogramSelectionDlg, CDialog)
	//{{AFX_MSG_MAP(CPictogramSelectionDlg)
	ON_BN_CLICKED(IDC_SELECT, OnSelect)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_LIST_THUMB, OnItemchanged)
	ON_BN_CLICKED(IDC_REFRESH, OnKeywordFilterBtn)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_NOTIFY(NM_RCLICK, IDC_LIST_THUMB, OnRclickListThumb)
	ON_NOTIFY(NM_CLICK, IDC_LIST_THUMB, OnClickList)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CPictogramSelectionDlg message handlers

void CPictogramSelectionDlg::OnCancel() 
{
	CDialog::OnCancel();
}

void CPictogramSelectionDlg::OnSelect() 
{
	CDialog::OnOK();
}

void CPictogramSelectionDlg::OnOK()
{
	if (GetFocus() != &m_searchBox)
		CDialog::OnOK();
}

int CPictogramSelectionDlg::GetSelectedPicCode() const
{
	if (iSelected < 0)
	{
		return -1;
	}
	else
	{
		return iSelectedId;
	}
}

BOOL CPictogramSelectionDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	SetWindowText("VMS Pictogram Selection for " + m_itsName + " " + m_eqtType);
	
	m_pictoListCtrl.SetExtendedStyle(m_pictoListCtrl.GetExtendedStyle()|LVS_EX_FULLROWSELECT|LVS_EX_GRIDLINES);
  	m_imageList.Create(60, 60, ILC_COLOR24, 0, 1);
	m_pictoListCtrl.SetImageList(&m_imageList, LVSIL_SMALL);
	m_pictoListCtrl.InsertColumn( 1, "Picture", LVCFMT_CENTER, 80); 
	m_pictoListCtrl.InsertColumn( 2, "ID", LVCFMT_CENTER, 45); 
	m_pictoListCtrl.InsertColumn( 3, "Description", LVCFMT_LEFT, 300); 
	m_pictoListCtrl.InsertColumn( 4, "Dimensions", LVCFMT_LEFT, 100); 
    m_pictoListCtrl.InsertColumn( 5, "Slot Status", LVCFMT_LEFT, 80); 
	InitData();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CPictogramSelectionDlg::InitData()
{
	InitPictogramData();
	FilterImageFiles();

	GetImgList();
	DrawImgList();
}

void CPictogramSelectionDlg::InitPictogramData()
{
	Log.TraceFormat("CPictogramSelectionDlg::InitPictogramData", "%s|%s", m_itsName, m_eqtType);
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* pPictogramData = 
		pFrame->m_Globe.RetrievePictogramData(m_itsName, m_eqtType);

	int size = pPictogramData->GetSize();

	if (pPictogramData != NULL)
		aPictogramData.Copy(*pPictogramData);
	else
		AfxMessageBox("CPictogramSelectionDlg::InitPictogramData() - Cannot retrieve pictogram data");
	Log.TraceFormat("CPictogramSelectionDlg::InitPictogramData", "end. Picto count - [%d]", aPictogramData.GetSize());
}

void  CPictogramSelectionDlg::GetImgList()
{
	Log.Trace("CPictogramSelectionDlg::GetImgList", "start.");
	CBitmap*    pImage = NULL;	
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;	
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CDib		dib;
	CString		strPath, sDimension;

	int			nWidth, nHeight;
	int			i;

	int iCt = aPictogramData.GetSize();

	// no images
	if (iCt <= 0) return;

	// reset our image list
	m_imageList.DeleteImageList();
  	m_imageList.Create(m_filterWidth, m_filterHeight, ILC_COLOR24, 0, 1);
	m_pictoListCtrl.SetImageList(&m_imageList, LVSIL_SMALL);

	// set the size of the image list
	m_imageList.SetImageCount(iCt);

	// make the image list
	for(i = 0; i < iCt; i++)
	{		
		// load the bitmap
		strPath = aPictogramData[i].sPath;

		if (aPictogramData[i].rID != 0) {

			ImgFile.Open(strPath, CFile::modeRead);
			if (dib.Read(ImgFile) == 0) {
				ImgFile.Close();
				continue;
			}
			ImgFile.Close();

			// borrow our dib header to create our thumbnail bitmap
			nWidth = dib.m_pBMI->bmiHeader.biWidth;
			nHeight = dib.m_pBMI->bmiHeader.biHeight;
			dib.m_pBMI->bmiHeader.biWidth = m_filterWidth;
			dib.m_pBMI->bmiHeader.biHeight = m_filterHeight;

			sDimension.Format("%d x %d", nHeight, nWidth); 
			aPictogramData[i].sDimension = sDimension;

			// create thumbnail bitmap section
			hBitmap = ::CreateDIBSection(NULL, 
					dib.m_pBMI, 
					DIB_RGB_COLORS, 
					NULL, 
					NULL, 
					0); 

			// restore dib header
			dib.m_pBMI->bmiHeader.biWidth = nWidth;
			dib.m_pBMI->bmiHeader.biHeight = nHeight;

			// select thumbnail bitmap into screen dc
			hMemDC = ::CreateCompatibleDC(NULL);	
			hOldObj = ::SelectObject(hMemDC, hBitmap);

			// grayscale image, need palette
			if(dib.m_pPalette != NULL)
			{
				hPal = ::SelectPalette(hMemDC, 
						(HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
				::RealizePalette(hMemDC);
			}

			// set stretch mode
			::SetStretchBltMode(hMemDC, COLORONCOLOR);

			// populate the thumbnail bitmap bits
			::StretchDIBits(hMemDC, 0, 0, 
					m_filterWidth, m_filterHeight,
					0, 0, 
					dib.m_pBMI->bmiHeader.biWidth, 
					dib.m_pBMI->bmiHeader.biHeight, 
					dib.m_pBits, 
					dib.m_pBMI, 
					DIB_RGB_COLORS, 
					SRCCOPY);

			// restore DC object
			::SelectObject(hMemDC, hOldObj);

			// restore DC palette
			if(dib.m_pPalette != NULL)
				::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

			// clean up
			::DeleteObject(hMemDC);

			// attach the thumbnail bitmap handle to an CBitmap object
			pImage = new CBitmap();		 
			pImage->Attach(hBitmap);

			// add bitmap to our image list
			m_imageList.Replace(i, pImage, NULL);

			delete pImage;
		}
	}

	Log.Trace("CPictogramSelectionDlg::GetImgList", "end.");
}

void  CPictogramSelectionDlg::DrawImgList()
{
	Log.Trace("CPictogramSelectionDlg::DrawImgList", "start.");
	CString sID,sSlotStatus;

	// hold the window update to avoid flicking
	m_pictoListCtrl.SetRedraw(FALSE);

	// remove all items from list view
	if(m_pictoListCtrl.GetItemCount() != 0)
		m_pictoListCtrl.DeleteAllItems();

	for (int i = 0; i < aPictogramData.GetSize(); i++) {
		// put item to display
		m_pictoListCtrl.InsertItem(i, "", i);
		sID.Format("%d", aPictogramData[i].rID); 
		m_pictoListCtrl.SetItemText(i, 1, sID);
		m_pictoListCtrl.SetItemText(i, 2, aPictogramData[i].sDescription);

		m_pictoListCtrl.SetItemText(i, 3, aPictogramData[i].sDimension);

		if (aPictogramData[i].rSlotStatus == 0 && aPictogramData[i].rID > 100)
		   m_pictoListCtrl.SetItemText(i, 4, "OK");
        else
           m_pictoListCtrl.SetItemText(i, 4, "");
	}
	
	m_pictoListCtrl.SetColumnWidth(0, LVSCW_AUTOSIZE);
	// let's show the new thumbnails
	m_pictoListCtrl.SetRedraw(TRUE);

	Log.Trace("CPictogramSelectionDlg::DrawImgList", "end.");
}

CString CPictogramSelectionDlg::GetSelectedPicPath()
{
	if (iSelected < 0)
	{
		return _T("");
	}
	else
	{
		return sSelectedPath;
	}
}

void CPictogramSelectionDlg::OnItemchanged(NMHDR* pNMHDR, LRESULT* pResult) 
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	if ((pNMListView->uChanged & LVIF_STATE) && 
			(pNMListView->uNewState & LVIS_SELECTED)) 
	{
		iSelected = m_pictoListCtrl.GetFirstSelectedItem();

		CString sID = m_pictoListCtrl.GetItemText(iSelected, ID_LOCATION);
		sID.TrimLeft();
		sID.TrimRight();
		iSelectedId = atoi(sID);

		for (int i = 0; i < aPictogramData.GetSize(); i++)
		{
			if (iSelectedId == aPictogramData[i].rID)
			{
				sSelectedPath = aPictogramData[i].sPath;
			}
		}
	}

	*pResult = 0;
}

void CPictogramSelectionDlg::SetFilterHeight(int height)
{
	m_filterHeight = height;
}

void CPictogramSelectionDlg::SetFilterWidth(int width)
{
	m_filterWidth = width;
}

void CPictogramSelectionDlg::SetITS(CString itsName)
{
	m_itsName = itsName;
}

void CPictogramSelectionDlg::SetEquipmentType(CString eqtType)
{
	m_eqtType = eqtType;
}

void CPictogramSelectionDlg::FilterImageFiles()
{
	Log.Trace("CPictogramSelectionDlg::FilterImageFiles", "start.");
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aTmpList;
	aTmpList.RemoveAll();

	for (int i = 0; i < aPictogramData.GetSize(); i++) {
		CString strFileName = aPictogramData[i].sPath;
		int ans = m_ImageRect.Draw16ColorBmpImage(m_itsName, m_eqtType, strFileName, TRUE, FALSE);
		if (ans != GOOD_PIC) {
			if (ans == QUIT) break;
		}
		else {
			int height = m_ImageRect.GetHeight();
			int width = m_ImageRect.GetWidth();
			if ((width == m_filterWidth) && (height == m_filterHeight))
			{
				aTmpList.Add(aPictogramData[i]);
			}
		}
	}

	aPictogramData.RemoveAll();
	aPictogramData.FreeExtra();
	aPictogramData.Copy(aTmpList);
	Log.TraceFormat("CPictogramSelectionDlg::FilterImageFiles", "end. Picto count - [%d]", aPictogramData.GetSize());
}

bool CPictogramSelectionDlg::IsKeywordMatch(CString msg)
{
	CString temp = msg;
	CString searchStr; 
	m_searchBox.GetWindowText(searchStr);
	searchStr.TrimLeft();
	searchStr.TrimRight();
	if (!searchStr.IsEmpty()) {
		temp.MakeUpper();
		if (-1 == temp.Find((LPCTSTR)searchStr))
			return false;
	}
	return true;
}


void CPictogramSelectionDlg::OnKeywordFilterBtn() 
{
	InitPictogramData();
	FilterImageFiles();
	FilterByKeyword();

	GetImgList();
	DrawImgList();
}

void CPictogramSelectionDlg::FilterByKeyword()
{
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aTmpList;
	aTmpList.RemoveAll();

	for (int i = 0; i < aPictogramData.GetSize(); i++) {
		if (IsKeywordMatch(aPictogramData[i].sDescription))
			aTmpList.Add(aPictogramData[i]);
	}

	aPictogramData.RemoveAll();
	aPictogramData.FreeExtra();
	aPictogramData.Copy(aTmpList);
}


void CPictogramSelectionDlg::OnRclickListThumb(NMHDR* pNMHDR, LRESULT* pResult) 
{
	*pResult = 0;
}

void CPictogramSelectionDlg::OnClickList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	iSelected = m_pictoListCtrl.GetFirstSelectedItem();

	CString sID = m_pictoListCtrl.GetItemText(iSelected, ID_LOCATION);
	sID.TrimLeft();
	sID.TrimRight();
	iSelectedId = atoi(sID);
	
	for (int i = 0; i < aPictogramData.GetSize(); i++)
	{
		if (iSelectedId == aPictogramData[i].rID)
		{
			sSelectedPath = aPictogramData[i].sPath;
		}
	}

	*pResult = 0;
}

BOOL CPictogramSelectionDlg::PreTranslateMessage(MSG* pMsg) 
{
	if(pMsg->message==WM_KEYDOWN)
	{
		if(pMsg->wParam==VK_RETURN)
			if (GetFocus() == &m_searchBox)
			{
				OnKeywordFilterBtn();
			}
	}
	return CDialog::PreTranslateMessage(pMsg);
}
