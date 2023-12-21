// thumbnailDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "thumbnailDlg.h"
#include "dib.h"
#include "MainFrm.h"	//*YL*
#include "IWErrorLog.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif



/////////////////////////////////////////////////////////////////////////////
// CThumbnailDlg dialog

	CThumbnailDlg::CThumbnailDlg(CWnd* pParent /*=NULL*/)
: CControllableDialog(CThumbnailDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CThumbnailDlg)
	//}}AFX_DATA_INIT
	// Note that LoadIcon does not require a subsequent DestroyIcon in Win32
	m_hIcon = pApp->LoadIcon(IDR_IWTYPE);
	m_curSel = 0;
}

void CThumbnailDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CThumbnailDlg)
	DDX_Control(pDX, IDC_RESOLUTION_COMBO, m_resolutionList);
	DDX_Control(pDX, IDC_STATIC_ID, m_StaticID);
	DDX_Control(pDX, IDC_STATIC_DESC, m_StaticDesc);
	DDX_Control(pDX, IDC_BTN_DISCARD, m_BtnDiscard);
	DDX_Control(pDX, IDC_BTN_CONFIRM, m_BtnConfirm);
	DDX_Control(pDX, IDC_BTN_MODIFY, m_BtnModify);
	DDX_Control(pDX, IDC_BTN_LoadPic, m_BtnLoadPic);
	DDX_Control(pDX, IDC_BTN_Delete, m_BtnDelete);
	DDX_Control(pDX, IDC_BTN_AddEdit, m_BtnAdd);
	DDX_Control(pDX, IDC_BTN_Clear, m_BtnClear);
	DDX_Control(pDX, IDC_BTN_OK, m_ok1);
	DDX_Control(pDX, IDC_EDIT2, m_edit2);
	DDX_Control(pDX, IDC_EDIT1, m_edit1);
	DDX_Control(pDX, IDC_LIST_THUMB, m_ListThumbnail);
	DDX_Control(pDX, IDC_IMAGE_RECT, m_ImageRect);
	DDX_Control(pDX, IDC_IMAGE_RECT_ST, m_ImageRectST);
	DDX_Control(pDX, IDC_COMMONDIALOG1, m_cd1);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CThumbnailDlg, CDialog)
	//{{AFX_MSG_MAP(CThumbnailDlg)
	ON_WM_SYSCOMMAND()
	ON_WM_PAINT()
	ON_WM_QUERYDRAGICON()
	ON_BN_CLICKED(IDC_BTN_LoadPic, OnBtnLoad)
	ON_NOTIFY(NM_CLICK, IDC_LIST_THUMB, OnClickListThumb)
	ON_NOTIFY(LVN_KEYDOWN, IDC_LIST_THUMB, OnKeydownListThumb)
	ON_BN_CLICKED(IDC_BTN_Delete, OnButtonDelete)
	ON_BN_CLICKED(IDC_BTN_AddEdit, OnButtonAdd)
	ON_BN_CLICKED(IDC_BTN_Clear, OnButtonClear)
	ON_BN_CLICKED(IDC_BTN_OK, OnBtnOk)
	ON_BN_CLICKED(IDC_BTN_Cancel, OnBTNCancel)
	ON_BN_CLICKED(IDC_BTN_MODIFY, OnBtnModify)
	ON_BN_CLICKED(IDC_BTN_DISCARD, OnBtnDiscard)
	ON_BN_CLICKED(IDC_BTN_CONFIRM, OnBtnConfirm)
	ON_WM_CLOSE()
	ON_WM_HELPINFO()
ON_CBN_SELCHANGE(IDC_RESOLUTION_COMBO, OnSelchangeResolutionCombo)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CThumbnailDlg message handlers

BOOL CThumbnailDlg::OnInitDialog()
{
	//CDialog::OnInitDialog();				//*YL*
	CControllableDialog::OnInitDialog();	//*YL*

	m_ListThumbnail.SetExtendedStyle
		(m_ListThumbnail.GetExtendedStyle()|LVS_EX_FULLROWSELECT|LVS_EX_GRIDLINES);


	// Set the icon for this dialog.  The framework does this automatically
	//  when the application's main window is not a dialog
	SetIcon(m_hIcon, TRUE);			// Set big icon
	SetIcon(m_hIcon, FALSE);		// Set small icon

	m_ImageListThumb.Create(iTHUMBNAIL_WIDTH, iTHUMBNAIL_HEIGHT, ILC_COLOR24, 0, 1);

	m_ListThumbnail.SetImageList(&m_ImageListThumb, LVSIL_SMALL); // NORMAL 
	iSelectedItem = 0;

	m_ListThumbnail.InsertColumn( 1, "Picture", LVCFMT_CENTER, 80); 
	m_ListThumbnail.InsertColumn( 2, "ID", LVCFMT_CENTER, 45); 
	m_ListThumbnail.InsertColumn( 3, "Description", LVCFMT_LEFT, 300); 
	m_ListThumbnail.InsertColumn( 4, "Dimensions", LVCFMT_LEFT, 100); 
	m_ListThumbnail.InsertColumn( 5, "Slot Status", LVCFMT_LEFT, 80); 

	strBmpFileName = "";

	InitData();
	m_BtnModify.EnableWindow(FALSE);
	m_BtnDelete.EnableWindow(FALSE);
	EnableInputArea(FALSE);
	sMode = "";

	if (sITS == "ST") 
		m_ImageRect.ShowWindow(false);
	else
		m_ImageRectST.ShowWindow(false);

	if (sITS.CompareNoCase("EMAS") == 0 && sPIC_TYPE.CompareNoCase("FGVMS") == 0)
	{
		SetWindowText("VMS Pictogram - EMAS Full Graphic");
	}
	else
	{
		SetWindowText("VMS Pictogram - " + sITS);
	}

	return TRUE;  // return TRUE  unless you set the focus to a control
}

void CThumbnailDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	{
		//CDialog::OnSysCommand(nID, lParam);			//*YL*
		CControllableDialog::OnSysCommand(nID, lParam);	//*YL*
	}
}

// If you add a minimize button to your dialog, you will need the code below
//  to draw the icon.  For MFC applications using the document/view model,
//  this is automatically done for you by the framework.
void CThumbnailDlg::OnPaint() 
{
	if (IsIconic())
	{
		CPaintDC dc(this); // device context for painting

		SendMessage(WM_ICONERASEBKGND, (WPARAM) dc.GetSafeHdc(), 0);

		// Center icon in client rectangle
		int cxIcon = GetSystemMetrics(SM_CXICON);
		int cyIcon = GetSystemMetrics(SM_CYICON);
		CRect rect;
		GetClientRect(&rect);
		int x = (rect.Width() - cxIcon + 1) / 2;
		int y = (rect.Height() - cyIcon + 1) / 2;

		// Draw the icon
		dc.DrawIcon(x, y, m_hIcon);
	}
	else
	{
		CDialog::OnPaint();
	}
}

// The system calls this to obtain the cursor to display while the user drags
//  the minimized window.
HCURSOR CThumbnailDlg::OnQueryDragIcon()
{
	return (HCURSOR) m_hIcon;
}

void CThumbnailDlg::OnBtnLoad() 
{
	CString str;
	m_cd1.SetFlags(0x4); // hide read only box
	m_cd1.SetFilter("Bitmap Files (*.bmp)|*.bmp|All Files (*.*)|*.*");
	m_cd1.SetFileName("");

	m_cd1.ShowOpen();
	str = m_cd1.GetFileName();

	if (!str.IsEmpty()) {
		if (IsCorrectSize(str)){
			if (sITS == "ST")
			{
				m_ImageRectST.Draw16ColorBmpImage(sITS, sPIC_TYPE, str, TRUE, TRUE);		//WangDa modified to fix bug
			}
			else
			{
				m_ImageRect.Draw16ColorBmpImage(sITS, sPIC_TYPE, str, TRUE, TRUE);			
			}
		}
		else {
			CString out;
			out.Format("The resolution is incorrect. Please choose an image with correct resolution: %d x %d", m_filterWidth, m_filterHeight);
			AfxMessageBox(out);
		}
	}
}

void CThumbnailDlg::OnClickListThumb(NMHDR* pNMHDR, LRESULT* pResult) 
{
	if (m_ListThumbnail.GetSelectedItemCount() > 0) {
		iSelectedItem = m_ListThumbnail.GetSelectionMark();
		m_BtnModify.EnableWindow(TRUE);
		m_BtnDelete.EnableWindow(TRUE);
	}	
	else {
		ClearInputArea();
		m_BtnModify.EnableWindow(FALSE);
		m_BtnDelete.EnableWindow(FALSE);
	}

	// select the item clicked
	*pResult = 0;
}

void CThumbnailDlg::OnKeydownListThumb(NMHDR* pNMHDR, LRESULT* pResult) 
{
	LV_KEYDOWN* pLVKeyDow = (LV_KEYDOWN*)pNMHDR;

	if (pLVKeyDow->wVKey == VK_UP || pLVKeyDow->wVKey == VK_DOWN)	
	{	
		// get total number of items in the list
		int nTotal = m_ListThumbnail.GetItemCount();

		// rule out the situation of an empty list
		if(nTotal == 0)
		{
			*pResult = 1; // current record stays selected
			return;
		}

		// reset selected item index
		int  nNewItem = -1;

		// set the selection
		if(pLVKeyDow->wVKey == VK_UP)	// up arrow
		{
			if(iSelectedItem > 0)
				nNewItem = iSelectedItem - 1;
		}
		else							// down arrow
		{
			if(iSelectedItem < nTotal-1)
				nNewItem = iSelectedItem + 1;
		}

		// update the selection
		if(nNewItem != -1)
		{
			// update the selected item index
			iSelectedItem = nNewItem;
			// draw the selected image
			//DrawSelectedImage();
		}	 
	}

	// high-light the selected item
	*pResult = 0;
}

void CThumbnailDlg::OnButtonDelete() 
{
	CSize sz;

	if (m_ListThumbnail.GetSelectedItemCount() > 0) {
		int i = 0;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Configuration";
		ErrorDlg.m_sMsg = "This action will erase the sign! Continue? ";
		ErrorDlg.nType = 2;
		int iAnswer = ErrorDlg.DoModal();

		if (iAnswer == IDYES) {			
			iSelTabItem = GetTableIdx(iSelectedItem);

			// try to remove the item from database via OIE
			CGlobeVar::ST_PICTOGRAM stPictogramData;

			stPictogramData.rID = aPictogramData[iSelTabItem].rID;
			stPictogramData.sDescription = aPictogramData[iSelTabItem].sDescription ;
			stPictogramData.sFileName = aPictogramData[iSelTabItem].sFileName ;
			stPictogramData.sPath = aPictogramData[iSelTabItem].sPath ;
			if (pFrame->m_OIPictogramCfg.Delete_ITSPicCode(pFrame->m_Globe.sCurrentUserID, 
						sITS, sPIC_TYPE, &stPictogramData) == TRUE) 
			{	
				// remove from local config window
				aPictogramData.RemoveAt(iSelTabItem);
				m_ListThumbnail.DeleteItem(iSelectedItem);
				aPictogramData.FreeExtra();

				// copy to globe memory
				pFrame->m_Globe.CopyPictogramData(sITS, sPIC_TYPE, aPictogramData);

				iCt = aPictogramData.GetSize();

				SynTableList();

				if (iSelectedItem == iCt) iSelectedItem--;
				if (iSelectedItem < 0) iSelectedItem = 0;			
				if (iCt > 0) {				
					// reload pic
					CheckImageFiles();
					GetImgList(); 
					DrawImgList();
					//DrawSelectedImage();
					// show item
					sz.cx = 0;
					sz.cy = (m_filterHeight + 2) * (iSelectedItem - m_ListThumbnail.GetTopIndex() - 2); 
					m_ListThumbnail.Scroll(sz);
					// select next
					m_ListThumbnail.SetItemState(iSelectedItem, 
							LVIS_SELECTED|LVIS_FOCUSED, 
							LVIS_SELECTED|LVIS_FOCUSED); 
				}
				else {
					ClearInputArea();
				}
			}
			else {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Configuration";
				ErrorDlg.m_sMsg = "Item delete failed ! ";
				ErrorDlg.DoModal();	
			}
		}
	}	
}

void CThumbnailDlg::OnButtonAdd() 
{
	sMode = "Add";
	m_BtnModify.EnableWindow(FALSE);
	m_BtnDelete.EnableWindow(FALSE);

	EnableInputArea(TRUE);
}

void CThumbnailDlg::InitData()  
{
	InitPictogramData();
	CheckImageFiles();
	InitResolutionCombo();
}

void CThumbnailDlg::InitPictogramData()
{
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* pPictogramData = 
		pFrame->m_Globe.RetrievePictogramData(sITS, sPIC_TYPE);
	if (pPictogramData != NULL)
		aPictogramData.Copy(*pPictogramData);
	else
		AfxMessageBox("CThumbnailDlg::InitData() - Cannot retrieve pictogram data");


	iCt = aPictogramData.GetSize();
	CIWErrorLog log;
	//for (int i = 0; i < iCt; ++i)
	//log.Message("CThumbnailDlg::InitData()", aPictogramData[i].sFileName);
	log.Message("CThumbnailDlg::InitData()", "iCt = " + StringUtil::toString(iCt));
}

void  CThumbnailDlg::ClearInputArea()  
{
	m_edit1.SetWindowText(""); 
	m_edit2.SetWindowText(""); 
	m_ImageRect.SetWindowText(""); 
	m_ImageRectST.SetWindowText(""); 

	strBmpFileName = "";
}

void CThumbnailDlg::OnButtonClear()  
{
	ClearInputArea();
}

void CThumbnailDlg::OnBtnOk() 
{
	CDialog::OnOK();
}

void CThumbnailDlg::OnBTNCancel() 
{
	CDialog::OnCancel();
}

int CThumbnailDlg::GetTableIdx(int idxInList)
{
	int idxInTable = -1;
	int k;
	unsigned short rID;

	rID = (unsigned short)atoi(m_ListThumbnail.GetItemText(idxInList, 1));
	for (k = 0; k < iCt; k++) {
		if (aPictogramData[k].rID == rID) {
			idxInTable = k;
			break;
		}
	}

	//return -1 if can not find the same ID 
	return idxInTable;
}

int CThumbnailDlg::GetListIdx(int idxInTable)
{
	int idxInList = -1;
	int k, kct;
	unsigned short rID;

	kct = m_ListThumbnail.GetItemCount();
	for (k = 0; k < kct; k++) {
		rID = (unsigned short)atoi(m_ListThumbnail.GetItemText(k, 1));
		if (rID == aPictogramData[idxInTable].rID) {
			idxInList = k;
			break;
		}
	}
	//return -1 if can not find the same ID 
	return idxInList;
}

void  CThumbnailDlg::DrawImgList()
{
	CString sID,sSlotStatus;

	// hold the window update to avoid flicking
	m_ListThumbnail.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListThumbnail.GetItemCount() != 0)
	{
		m_ListThumbnail.DeleteAllItems();
	}

	for (int i = 0; i < aFilteredPictogramData.GetSize(); i++) {
		// put item to display
		m_ListThumbnail.InsertItem(i, "", i);
		sID.Format("%d", aFilteredPictogramData[i].rID); 
		m_ListThumbnail.SetItemText(i, 1, sID);
		m_ListThumbnail.SetItemText(i, 2, aFilteredPictogramData[i].sDescription);

		m_ListThumbnail.SetItemText(i, 3, aFilteredPictogramData[i].sDimension);

		if (aFilteredPictogramData[i].rSlotStatus == 0 && aPictogramData[i].rID > 100) 
			m_ListThumbnail.SetItemText(i, 4, "OK");
		else
			m_ListThumbnail.SetItemText(i, 4, "");

	}

	m_ListThumbnail.SetColumnWidth(0, LVSCW_AUTOSIZE);
	// let's show the new thumbnails
	m_ListThumbnail.SetRedraw(TRUE); 
}

/// In the cases where pictures have multiple dimensions,
/// to reorganize the picto list so that the selected pictograms are on the top of the list (starting from 0)
void  CThumbnailDlg::SynTableList()
{
	int j;
	unsigned short a,e;
	CString b,c,d;
	for (int i = 0; i < m_ListThumbnail.GetItemCount(); i++) {
		j = GetTableIdx(i);
		if (j > 0)
		{
			a = aPictogramData[i].rID;
			b = aPictogramData[i].sDescription;
			c = aPictogramData[i].sFileName;
			d = aPictogramData[i].sPath;
			e = aPictogramData[i].rSlotStatus;
			aPictogramData[i].rID = aPictogramData[j].rID;
			aPictogramData[i].sDescription = aPictogramData[j].sDescription;
			aPictogramData[i].sFileName = aPictogramData[j].sFileName;
			aPictogramData[i].sPath = aPictogramData[j].sPath;
			aPictogramData[i].rSlotStatus = aPictogramData[j].rSlotStatus ;
			aPictogramData[j].rID = a;
			aPictogramData[j].sDescription = b;
			aPictogramData[j].sFileName = c;
			aPictogramData[j].sPath = d;
			aPictogramData[j].rSlotStatus  = e;
		}
	}
}

void  CThumbnailDlg::CheckImageFiles()
{			
	CString	strFileName;
	CFile	ImgFile;	
	int i;
	int ans;
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aTmpList;
	CIWErrorLog log;

	log.MessageFormat("CThumbnailDlg::CheckImageFiles()", "ITS - [%s], Type - [%s], Count - [%d] ", sITS, sPIC_TYPE, iCt);
	aTmpList.RemoveAll();
	m_pictoResolutionList.clear();
	m_pictoResolutionCountList.clear();

	for (i = 0; i < iCt; i++) {
		strFileName = aPictogramData[i].sPath;
		ans = m_ImageRect.Draw16ColorBmpImage(sITS, sPIC_TYPE, strFileName, TRUE, FALSE);  
		if (ans == QUIT) {
			log.Error("CThumbnailDlg::CheckImageFiles()", "Can not load pic. ans = " + StringUtil::toString(ans) + ";path = " + strFileName + ";i = " + StringUtil::toString(i));
			break;
		}
		else if (ans != GOOD_PIC) {
			log.Error("CThumbnailDlg::CheckImageFiles()", "Can not load pic. ans = " + StringUtil::toString(ans) + ";path = " + strFileName + ";i = " + StringUtil::toString(i));
		}
		else {
			AddToResolutionList(m_ImageRect.GetWidth(), m_ImageRect.GetHeight());
			aTmpList.Add(aPictogramData[i]);
			//log.Message("CThumbnailDlg::CheckImageFiles()", "Add file = " + strFileName);
		}
	}

	aPictogramData.RemoveAll();
	aPictogramData.FreeExtra();
	aPictogramData.Copy(aTmpList);

	// total good pic number
	iCt = aPictogramData.GetSize();

	//clear
	ClearInputArea();
}

void  CThumbnailDlg::GetImgList()
{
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
	CIWErrorLog log;

	//Filter image list
	FilterImageList(aFilteredPictogramData);

	int iCt = aFilteredPictogramData.GetSize();	
	//for (i = 0; i < iCt; ++i)
		//log.Message("CThumbnailDlg::GetImgList()", "aFilteredPictogramData = " + aFilteredPictogramData[i].toString());

	// no images
	if (iCt <= 0) 
	{
		log.Error("CThumbnailDlg::GetImgList()", "No image found for width = "
				+ StringUtil::toString(m_filterWidth) + "; height = "
				+ StringUtil::toString(m_filterHeight));
		return;
	}

	// reset our image list
	for(i = 0; i < m_ImageListThumb.GetImageCount(); i++)
		m_ImageListThumb.Remove(i);	
	m_ImageListThumb.DeleteImageList();
	m_ImageListThumb.Create(m_filterWidth, m_filterHeight, ILC_COLOR24, 0, 1);

	// set the size of the image list
	m_ImageListThumb.SetImageCount(iCt);
	m_ListThumbnail.SetImageList(&m_ImageListThumb, LVSIL_SMALL); // NORMAL 
	log.Message("CThumbnailDlg::GetImgList()", "width = " + StringUtil::toString(m_filterWidth) + ";height = " + StringUtil::toString(m_filterHeight) + ";iCt = " + StringUtil::toString(iCt));

	// make the image list
	for(i = 0; i < iCt; i++)
	{		
		// load the bitmap
		strPath = aFilteredPictogramData[i].sPath;

		if (aFilteredPictogramData[i].rID != 0) {
			//log.Message("CThumbnailDlg::GetImgList()", "path = " + strPath);

			if (!ImgFile.Open(strPath, CFile::modeRead))
			{
				log.Error("CThumbnailDlg::GetImgList()", "Load file " + strPath  + " failed");
				ImgFile.Close();
				continue;
			}
			if (!dib.Read(ImgFile))
			{
				log.Error("CThumbnailDlg::GetImgList()", "Load dib failed");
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
			aFilteredPictogramData[i].sDimension = sDimension;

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
				hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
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
			m_ImageListThumb.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void  CThumbnailDlg::DrawSelectedImage()
{
	CString	sID, strPath;

	if (iCt <= 0) {
		ClearInputArea();
		return; 
	}

	iSelTabItem = GetTableIdx(iSelectedItem);
	if (iSelTabItem < 0) {
		ClearInputArea();
		return;
	}

	sID.Format("%d", aPictogramData[iSelTabItem].rID);

	m_edit1.SetWindowText(sID);
	m_edit2.SetWindowText(aPictogramData[iSelTabItem].sDescription);

	strPath = aPictogramData[iSelTabItem].sPath;

	m_ImageRect.Draw16ColorBmpImage(sITS, sPIC_TYPE, strPath, TRUE, TRUE); 	
}

CString CThumbnailDlg::GetFileNameOnly(CString str)
{
	CString sRet = "";
	int iPos;

	iPos = str.ReverseFind('\\');
	if (iPos != -1) {
		sRet = str.Right(str.GetLength() - iPos - 1);		
	}

	return sRet;
}

void CThumbnailDlg::EnableInputArea(BOOL bStatus)
{
	m_BtnConfirm.EnableWindow(bStatus);
	m_BtnDiscard.EnableWindow(bStatus);
	m_BtnClear.EnableWindow(bStatus);
	m_edit1.EnableWindow(bStatus);
	if ((bStatus == TRUE) && (sMode == "Mod")) m_edit1.EnableWindow(FALSE);
	m_edit2.EnableWindow(bStatus);

	if (sITS == "ST" && sPIC_TYPE == "SVMS")
		m_ImageRectST.EnableWindow(bStatus);

	if (sITS == "ST" && sPIC_TYPE == "BVMS")
		m_ImageRectST.EnableWindow(bStatus); 

	if (sITS == "EMAS" && (sPIC_TYPE == "VMS" || sPIC_TYPE == "FGVMS"))
		m_ImageRect.EnableWindow(bStatus);

	if(sITS == "ST" && sPIC_TYPE == "EVMS")      //WangDa added for WVT version
		m_ImageRectST.EnableWindow(bStatus);

//	if(sITS == "ST" && sPIC_TYPE == "TSD")      
//		m_ImageRect.EnableWindow(bStatus);


	m_BtnLoadPic.EnableWindow(bStatus);
	m_StaticID.EnableWindow(bStatus);
	m_StaticDesc.EnableWindow(bStatus);

	m_ListThumbnail.EnableWindow(!bStatus);
	m_ok1.EnableWindow(!bStatus);
}

void CThumbnailDlg::OnBtnModify() 
{
	sMode = "Mod";
	m_BtnDelete.EnableWindow(FALSE);
	m_BtnAdd.EnableWindow(FALSE);

	EnableInputArea(TRUE);
	DrawSelectedImage();
}

void CThumbnailDlg::OnBtnDiscard() 
{
	if (m_ListThumbnail.GetSelectedItemCount() > 0) {
		m_BtnAdd.EnableWindow(TRUE);
		m_BtnModify.EnableWindow(TRUE);
		m_BtnDelete.EnableWindow(TRUE);
	}	
	else {
		m_BtnAdd.EnableWindow(TRUE);
		m_BtnModify.EnableWindow(FALSE);
		m_BtnDelete.EnableWindow(FALSE);
	}

	ClearInputArea();
	EnableInputArea(FALSE);
	sMode = "";
}

void CThumbnailDlg::OnBtnConfirm() 
{
	CString str1, str2;
	unsigned short rID;
	int iAnswer = IDNO;
	int idx = 0;
	CSize sz;

	m_edit1.GetWindowText(str1); 
	m_edit2.GetWindowText(str2); 
	str1.TrimLeft();
	str1.TrimRight();
	str2.TrimLeft();
	str2.TrimRight();

	if (sITS == "ST" && sPIC_TYPE == "SVMS")
		strBmpFileName = m_ImageRectST.strBmpFileName; 

	if (sITS == "ST" && sPIC_TYPE == "BVMS")
		strBmpFileName = m_ImageRectST.strBmpFileName; 

	if (sITS == "EMAS" && (sPIC_TYPE == "VMS" || sPIC_TYPE == "FGVMS"))
		strBmpFileName = m_ImageRect.strBmpFileName; 		

	if (sITS == "EA" && sPIC_TYPE == "VMS")
		strBmpFileName = m_ImageRect.strBmpFileName; 

	if (sITS == "ST" && sPIC_TYPE == "EVMS")
		strBmpFileName = m_ImageRectST.strBmpFileName;

	if (str1.IsEmpty() == TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Configuration";
		ErrorDlg.m_sMsg = "Please fill up data !";
		ErrorDlg.DoModal();
		m_edit1.SetFocus();
		return;
	}

	if (str2.IsEmpty() == TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Configuration";
		ErrorDlg.m_sMsg = "Please fill up data !";
		ErrorDlg.DoModal();
		m_edit2.SetFocus();
		return;
	}

	if (strBmpFileName.IsEmpty() == TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Configuration";
		ErrorDlg.m_sMsg = "Please choose a picture !";
		ErrorDlg.DoModal();
		m_BtnLoadPic.SetFocus();
		return;
	}

	//check total picture number
	if (iCt > iMAXPIC) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Pictogram Configuration";
		ErrorDlg.m_sMsg = "Too much data entered !";
		ErrorDlg.DoModal();
		return;
	}

	//check entered picture predefined ID  EMAS only

	rID = (unsigned short)atoi(str1);

	if (sITS == "EMAS") { 
		if (rID <= 0 || rID > iMAXPIC) {
			CString str;
			str.Format("%d", iMAXPIC);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Pictogram Configuration";
			ErrorDlg.m_sMsg = "The graphic ID should be from 1 to " + str + " !";
			ErrorDlg.DoModal();
			m_edit1.SetFocus();
			return;
		}
	}


	//check entered picture ad-hoc ID  only for ST
	if (sITS == "ST")  {
		if(sPIC_TYPE == "EVMS"){
			if (rID<800 || rID>999)
			{
				CString str;
				//str.Format("%d", iMAXPIC);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Configuration";
				ErrorDlg.m_sMsg = "The graphic ID should be from 0-799 (predefined) and 800-999 (ad-hoc) !";
				ErrorDlg.DoModal();
				m_edit1.SetFocus();
			    return;
			}
		}
		else
		{
			if (rID <= 0 || rID > 189) {
				CString str;
				//str.Format("%d", iMAXPIC);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Pictogram Configuration";
				ErrorDlg.m_sMsg = "The graphic ID should be from 0-169 (predefined) and 170-189 (ad-hoc) !";
				ErrorDlg.DoModal();
				m_edit1.SetFocus();
				return;
			}
		}
	}

	str1.Format("%d", rID);
	m_edit1.SetWindowText(str1);
	
	int found = 0;

	for (int j = 0; j < iCt; j++) {
		if (aPictogramData[j].rID == rID) {
			found = 1;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Pictogram Configuration";
			ErrorDlg.m_sMsg = "This ID exists already, replace it ? ";
			ErrorDlg.nType = 2;
			iAnswer = ErrorDlg.DoModal();

			if (iAnswer == IDYES) {
				// try to replace the item in database via OIE
				CGlobeVar::ST_PICTOGRAM stPictogramData;

				stPictogramData.rID = rID;
				stPictogramData.sDescription = str2;
				stPictogramData.sFileName = GetFileNameOnly(strBmpFileName);
				stPictogramData.sPath = strBmpFileName;


				if (pFrame->m_OIPictogramCfg.Modify_ITSPicCode(pFrame->m_Globe.sCurrentUserID, sITS, sPIC_TYPE, &stPictogramData) == TRUE) {
					// replace at local config window (replace old item in Table)
					aPictogramData[j] = stPictogramData;

					// copy to globe memory
					pFrame->m_Globe.CopyPictogramData(sITS, sPIC_TYPE, aPictogramData);

					idx = j;
					break;
				}
				else {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Pictogram Configuration";
					ErrorDlg.m_sMsg = "Item replace failed ! ";
					ErrorDlg.DoModal();
					return;
				}	
			}

			else {
				if (iAnswer == IDNO) {				
					// try to add new item in database via OIE
					CGlobeVar::ST_PICTOGRAM stPictogramData;
					
					stPictogramData.rID = rID;
					stPictogramData.sDescription = str2;
					stPictogramData.sFileName = GetFileNameOnly(strBmpFileName);
					stPictogramData.sPath = strBmpFileName;
					
					
					if (pFrame->m_OIPictogramCfg.Add_ITSPicCode(pFrame->m_Globe.sCurrentUserID, sITS, sPIC_TYPE,  &stPictogramData) == TRUE) {	
						// add to local config window (add new item into Table)
						aPictogramData.Add(stPictogramData);
						// copy to globe memory
						
						pFrame->m_Globe.CopyPictogramData(sITS, sPIC_TYPE, aPictogramData);
						
						iCt = aPictogramData.GetSize();
						idx = iCt - 1;
					}
					else {
						IWErrorMsgDlg ErrorDlg;
						ErrorDlg.m_sTitle = "Pictogram Configuration";
						ErrorDlg.m_sMsg = "Item add failed ! ";
						ErrorDlg.DoModal();
						return;
					}
				}
			}
		}
	}
	if (found == 0)
	{
		CGlobeVar::ST_PICTOGRAM stPictogramData;
				
		stPictogramData.rID = rID;
		stPictogramData.sDescription = str2;
		stPictogramData.sFileName = GetFileNameOnly(strBmpFileName);
		stPictogramData.sPath = strBmpFileName;
		
		if (pFrame->m_OIPictogramCfg.Add_ITSPicCode(pFrame->m_Globe.sCurrentUserID, sITS, sPIC_TYPE, &stPictogramData) == TRUE) {
			// add to local config window (add new item into Table)
			aPictogramData.Add(stPictogramData);
			// copy to globe memory
			pFrame->m_Globe.CopyPictogramData(sITS, sPIC_TYPE, aPictogramData);	
			iCt = aPictogramData.GetSize();
			idx = iCt - 1;
		}
		else {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Pictogram Configuration";
			ErrorDlg.m_sMsg = "Item add failed ! ";
			ErrorDlg.DoModal();
			return;
		}
	}

	// modify data in List
	iSelectedItem = GetListIdx(idx);
	if (iSelectedItem == -1) {
		// add new one
		iSelectedItem = iCt - 1;
		m_ListThumbnail.InsertItem(iSelectedItem, "", iSelectedItem);
		m_ListThumbnail.SetItemText(iSelectedItem, 1, str1);
		m_ListThumbnail.SetItemText(iSelectedItem, 2, str2);

	}
	else {
		// replace old one
		m_ListThumbnail.DeleteItem(iSelectedItem);
		m_ListThumbnail.InsertItem(iSelectedItem, "", idx);
		m_ListThumbnail.SetItemText(iSelectedItem, 1, str1);
		m_ListThumbnail.SetItemText(iSelectedItem, 2, str2);
	}

	SynTableList();
	CheckImageFiles();
	GetImgList();
	DrawImgList();
	// show item
	sz.cx = 0;
	sz.cy = (iTHUMBNAIL_HEIGHT + 2) * (iSelectedItem - m_ListThumbnail.GetTopIndex() - 2); 
	m_ListThumbnail.Scroll(sz);
	// select next
	m_ListThumbnail.SetItemState(iSelectedItem, 
			LVIS_SELECTED|LVIS_FOCUSED, 
			LVIS_SELECTED|LVIS_FOCUSED); 

	// clear input area
	OnBtnDiscard();	
}

void CThumbnailDlg::OnClose() 
{
	if (sMode.GetLength() > 0) {
		return;
	}
	else {
		OnBtnOk();
	}
}

BOOL CThumbnailDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH,
					HH_DISPLAY_TOPIC,
					NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/Pictogram/Pictogram.htm",		
					HH_DISPLAY_TOPIC,
					NULL) ;		
	}

	return(TRUE);
}

void CThumbnailDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("EMAS") == 0 && sCommand.Compare("VMS") == 0)
	{
		sITS = "EMAS";
		sPIC_TYPE = "VMS";
		iMAXPIC= PICTOGRAM_MAX_ITEM_EMAS;
		iTHUMBNAIL_WIDTH = ItemWidth;
		iTHUMBNAIL_HEIGHT = ItemHeight; 
	}

	if(sType.Compare("EMAS") == 0 && sCommand.Compare("FGVMS") == 0)
	{
		sITS = "EMAS";
		sPIC_TYPE = "FGVMS";
		iMAXPIC= PICTOGRAM_MAX_ITEM_EE;
		iTHUMBNAIL_WIDTH = ItemWidth;
		iTHUMBNAIL_HEIGHT = ItemHeight; 
	}

	if(sType.Compare("ST") == 0 && sCommand.Compare("SVMS") == 0) 
	{
		sITS = "ST";
		sPIC_TYPE = "SVMS";
		iMAXPIC= PICTOGRAM_MAX_ITEM_ST;
		iTHUMBNAIL_WIDTH = ItemWidthSVMS;
		iTHUMBNAIL_HEIGHT = ItemHeightSVMS;
	}

	if(sType.Compare("ST") == 0 && sCommand.Compare("BVMS") == 0) 
	{
		sITS = "ST";
		sPIC_TYPE = "BVMS";
		iMAXPIC= PICTOGRAM_MAX_ITEM_ST;
		iTHUMBNAIL_WIDTH = ItemWidthBVMS_G;
		iTHUMBNAIL_HEIGHT = ItemHeightBVMS_C;
	}
	
	if(sType.Compare("ST") == 0 && sCommand.Compare("EVMS") == 0)     //WangDa added for WVT version
	{
		sITS = "ST";
		sPIC_TYPE = "EVMS";
		iMAXPIC= PICTOGRAM_MAX_ITEM_ST;
		iTHUMBNAIL_WIDTH = ItemWidthEVMS_G;
		iTHUMBNAIL_HEIGHT = ItemHeightEVMS_C;
	}
	
	/*if(sType.Compare("ST") == 0 && sCommand.Compare("TSD") == 0)      
	{
		sITS = "ST";
		sPIC_TYPE = "TSD";
		iMAXPIC= PICTOGRAM_MAX_ITEM_ST;
		iTHUMBNAIL_WIDTH = ItemWidthBVMS_G;
		iTHUMBNAIL_HEIGHT = ItemHeightBVMS_C;
	}*/
	if(sType.Compare("EA") == 0 && sCommand.Compare("VMS") == 0) 
	{
		sITS = "EA";
		sPIC_TYPE = "VMS";
		iMAXPIC= PICTOGRAM_MAX_ITEM_EA;
	}
}

/** 
 * @brief Init the top resolution combo
 * @note OnSelchangeResolutionCombo() is called
 */
void CThumbnailDlg::InitResolutionCombo()
{
	m_resolutionList.ResetContent();

	//Add list of resolutions to the combo box
	std::vector<PictoResolutionStruct>::iterator it;
	for (it = m_pictoResolutionList.begin(); it != m_pictoResolutionList.end(); ++it) {
		CString out;
		out.Format("%d x %d", (*it).width, (*it).height);
		m_resolutionList.AddString(out);
	}

	if(m_resolutionList.GetCount() > 0){
		m_resolutionList.SetCurSel(0);  //select the first item
		OnSelchangeResolutionCombo();
	}else{
		AfxMessageBox("No image added");
	}
}

/** 
 * @brief Populate m_pictoResolutionList and m_pictoResolutionCountList
 * @note Remember to clear m_pictoResolution and m_pictoResolutionCountList before use
 * 
 * @param width
 * @param height
 */
void CThumbnailDlg::AddToResolutionList(int width, int height)
{
	PictoResolutionStruct pictoResolutionStruct;
	pictoResolutionStruct.width = width;
	pictoResolutionStruct.height = height;
	int index = IsInResolutionList(pictoResolutionStruct);
	if (index == -1) { //Not found
		m_pictoResolutionList.push_back(pictoResolutionStruct);
		m_pictoResolutionCountList.push_back(1);
	}
	else //Found, icrement the counter
		m_pictoResolutionCountList[index]++;
}

int CThumbnailDlg::IsInResolutionList(PictoResolutionStruct& pictoResolutionStruct)
{
	std::vector<PictoResolutionStruct>::iterator it;
	for (it = m_pictoResolutionList.begin(); it != m_pictoResolutionList.end(); ++it) {
		if (pictoResolutionStruct == (*it))
			return it - m_pictoResolutionList.begin();
	}
	return -1;
}

void CThumbnailDlg::OnSelchangeResolutionCombo() 
{
	m_curSel = m_resolutionList.GetCurSel();
	if (m_curSel != -1) {
		m_filterWidth = m_pictoResolutionList[m_curSel].width;
		m_filterHeight = m_pictoResolutionList[m_curSel].height;

		// load pic
		GetImgList();
		DrawImgList(); 
	}
	else
		AfxMessageBox("No resolution selected");
}

/** 
 * @brief Filter aPictogramData for pictogram with m_filterWidth 
 * and m_filterHeight to destList
 * 
 * @depend aPictogramData
 * @depend m_filterWidth
 * @depend m_filterHeight
 * @post destList contains filtered pictogram data
 * @param destList
 */
void CThumbnailDlg::FilterImageList(CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>& destList)
{
	destList.RemoveAll();
	for(int i = 0; i < aPictogramData.GetSize(); i++)
	{		
		CString strPath = aPictogramData[i].sPath;

		if (aPictogramData[i].rID != 0) {
			if (IsCorrectSize(strPath))
				destList.Add(aPictogramData[i]);
		}
	}
}

bool CThumbnailDlg::IsCorrectSize(CString strPath)
{
	CFile ImgFile;
	ImgFile.Open(strPath, CFile::modeRead);

	CDib dib;
	if (dib.Read(ImgFile) == 0) {
		ImgFile.Close();
		return false;
	}
	ImgFile.Close();
	if ((dib.m_pBMI->bmiHeader.biWidth == m_filterWidth) 
			&& (dib.m_pBMI->bmiHeader.biHeight == m_filterHeight))
		return true;
	else
		return false;
}
