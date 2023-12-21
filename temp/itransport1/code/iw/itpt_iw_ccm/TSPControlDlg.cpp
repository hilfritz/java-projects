// TSPControlDlg.cpp: implementation of the CTSPControlDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "IW.h"
#include "EquipmentControlUtil.h"
#include "TSPControlDlg.h"
#include "VmsException.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static const int TIMER_REFRESH_CURRENT_STATUS = 0;

static CIWErrorLog Log;

const CString MSG_CTL_TYPE_CODE = "cdd";
const CString DIM_CTL_TYPE_CODE = "cdl";
const int DEFAULT_MSG_PRIORITY = 0;
const int NORMAL_MSGPRIORITY = 1;
const int NON_FLASHING = 0;
const int GRAPHIC_FLASHING = 3;

/////////////////////////////////////////////////////////////////////////////
// CTSPControlDlg dialog

CTSPControlDlg::CTSPControlDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTSPControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTSPControlDlg)
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bBtnStatus = false;
	bGisEC = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;

	bReSendCommand = FALSE;
}

CTSPControlDlg::~CTSPControlDlg()
{
	aPictogramData.RemoveAll();
	aPictogramData.FreeExtra();
}

void CTSPControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTSPControlDlg)
	DDX_Control(pDX, IDC_FILTER, m_filter);
	DDX_Control(pDX, IDC_NEW_RFLASH, m_flashBR);
	DDX_Control(pDX, IDC_NEW_LFLASH, m_flashBL);
	DDX_Control(pDX, IDC_CURR_RFLASH, m_flashTR);
	DDX_Control(pDX, IDC_CURR_LFLASH, m_flashTL);
	DDX_Control(pDX, IDC_RADIO_BL, m_radioBL);
	DDX_Control(pDX, IDC_RADIO_BR, m_radioBR);
	DDX_Control(pDX, IDC_PAGETR, m_pageTR);
	DDX_Control(pDX, IDC_PAGETL, m_pageTL);
	DDX_Control(pDX, IDC_BLANK_BL, m_blankBL);
	DDX_Control(pDX, IDC_BLANK_BR, m_blankBR);
	DDX_Control(pDX, IDC_BLANK_TL, m_blankTL);
	DDX_Control(pDX, IDC_BLANK_TR, m_blankTR);
	DDX_Control(pDX, IDC_NEW_TOGGLE_COMBO, m_newToggle);
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_ENABLE_TR, m_enableTR);
	DDX_Control(pDX, IDC_ENABLE_TL, m_enableTL);
	DDX_Control(pDX, IDC_ENABLE_BR, m_enableBR);
	DDX_Control(pDX, IDC_ENABLE_BL, m_enableBL);
	DDX_Control(pDX, IDC_NEW_ICON_BR, m_newIconBR);
	DDX_Control(pDX, IDC_NEW_ICON_BL, m_newIconBL);
	DDX_Control(pDX, IDC_CUR_ICON_TR, m_curIconTR);
	DDX_Control(pDX, IDC_NEW_PAGE_TGGL, m_newPageTggl);
	DDX_Control(pDX, IDC_CUR_PAGE_TGGL, m_currPageTggl);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_LIST_PICLIB_TSP, m_ListPiclibTmd);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_CUR_ICON_TL, m_curIconTL);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_NEW_DIMMD_COMBO, m_newDimMode);
	DDX_Control(pDX, IDC_NEW_DIMLV_COMBO, m_newDimLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD_LABEL, m_currDimModeLbl);
	DDX_Control(pDX, IDC_CUR_DIMLV_LABEL, m_currDimLvlLbl);
	DDX_Control(pDX, IDC_CUR_DIMLV, m_currDimLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_currDimMode);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTSPControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTSPControlDlg)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_NOTIFY(NM_DBLCLK, IDC_LIST_PICLIB_TSP, OnDblclkListPiclibTsp)
	ON_CBN_SELCHANGE(IDC_NEW_DIMMD_COMBO, OnSelchangeDimMode)
	ON_CBN_SELCHANGE(IDC_NEW_DIMLV_COMBO, OnSelchangeDimLvl)
	ON_CBN_SELCHANGE(IDC_NEW_TOGGLE_COMBO, OnSelchangeToggle)
	ON_BN_CLICKED(IDC_NEW_PAGE_TGGL, OnNewPageTggl)
	ON_BN_CLICKED(IDC_CUR_PAGE_TGGL, OnCurPageTggl)
	ON_BN_CLICKED(IDC_RADIO_BL, OnRadioBL)
	ON_BN_CLICKED(IDC_RADIO_BR, OnRadioBR)
	ON_BN_CLICKED(IDC_ENABLE_BL, OnEnableBL)
	ON_BN_CLICKED(IDC_ENABLE_BR, OnEnableBR)
	ON_BN_CLICKED(IDC_BLANK_BL, OnBlankBL)
	ON_BN_CLICKED(IDC_BLANK_BR, OnBlankBR)
	ON_BN_CLICKED(IDC_NEW_ICON_BL, OnNewIconBL)
	ON_BN_CLICKED(IDC_NEW_ICON_BR, OnNewIconBR)
	ON_BN_CLICKED(IDC_NEW_LFLASH, OnNewLFlash)
	ON_BN_CLICKED(IDC_NEW_RFLASH, OnNewRFlash)
	ON_WM_TIMER()
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_EN_CHANGE(IDC_FILTER, OnChangeFilter)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTSPControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CTSPControlDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	SetTimer(TIMER_REFRESH_CURRENT_STATUS, 2000, NULL);

	iBlankTemplateId = 900;
	iImageTemplateId = 901;
	sEquipType = "TSP";

	GetPictgmImgList();
	//aPictogramData.Copy(aPictogramData);

	m_ListPiclibTmd.SetImageList(&m_ImageList, LVSIL_SMALL);
	m_ListPiclibTmd.SetGridLines(TRUE);
	m_ListPiclibTmd.SetHeadings(_T("Icon & Description, 650"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclibTmd.GetItemCount() > 0) {
		m_ListPiclibTmd.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED);
	}

	// no selection in upper text List
	lListSelID = -1;
	iSelectedPageIndex = -1;

	InitDimCtrl();
	InitToggleCtrl();
	InitPageToggleCtrl();
	InitIconBg();

	Log.TraceFormat("CTSPControlDlg::OnInitDialog", "DisableVmsLibButton - [%s], PPEdit - [%s], GisEC - [%s]",
		StringUtil::toString(bDisableVMSLibButton), StringUtil::toString(bPPEdit), StringUtil::toString(bGisEC));

	ClearNewStatus();
	if (GetCurrentStatus())
	{
		ShowCurrentStatus();
	}

	// ----------- Normal Operations Control ------------------------------- //
	if(bDisableVMSLibButton == FALSE)
	{
		EnableButton(FALSE);
		m_VmsLib.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
	}
	// ----------- View Activated by PP Implementation --------------------- //
	else
	{
		// Show Current Status, Disable all button controls
		bool bReadOnly = true;
		ShowEditView(bReadOnly);

		if(	bReSendCommand) {
			EnableButton(TRUE);
			m_VmsLib.EnableWindow(TRUE);
			m_Default.EnableWindow(TRUE);
        }
		else
		{
			EnableButton(FALSE);
			m_VmsLib.EnableWindow(FALSE);
		    m_Default.EnableWindow(FALSE);
		}
		///////////////////////

		m_ViewGIS.EnableWindow(TRUE);
	}
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		bool bReadOnly = false;
		ShowEditView(bReadOnly);

		m_Apply.SetWindowText("Modify");
		m_Apply.EnableWindow(TRUE);

		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");

		if ((GetCurrentState() == 2) && bOP) {
			EnableButton(TRUE);
			bBtnStatus = true;
		}
		else {
			EnableButton(FALSE);
			bBtnStatus = false;
		}
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	UpdateTL(stCurStatus);
	UpdateTR(stCurStatus);

	ShowNewStatus();
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CTSPControlDlg::InitDimCtrl()
{
	CString dimLvl;
	m_newDimLvl.ResetContent();
	for (int i = 1; i <= 12; ++i) {
		dimLvl.Format("Level %d", i);
		m_newDimLvl.AddString(dimLvl);
	}
	dimLvl.Format("Level %d", GetCurrDimLvl());
	//Log.Trace("CTSPControlDlg::InitDimCtrl()", "Current dimming level - [%s]", dimLvl);
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));

	CString dimMode;
	m_newDimMode.ResetContent();
	m_newDimMode.AddString("Manual");
	m_newDimMode.AddString("Automatic");
	m_newDimMode.AddString("Timetable");
	//Log.Trace("CTSPControlDlg::InitDimCtrl()", "Current dimming mode - [%s]", dimMode);
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0, vms::getEmasDimModeName(GetCurrDimMode())));

	SetNewDim();
}

void CTSPControlDlg::InitPageToggleCtrl()
{
	SetButtonUnToggled();
	bToggled = false;
}

void CTSPControlDlg::InitToggleCtrl()
{
	m_newToggle.ResetContent();
	m_newToggle.AddString("No toggle");
	m_newToggle.AddString("Toggle");
	m_newToggle.AddString("Scroll up");
	m_newToggle.SetCurSel(1);
	m_newToggle.SetCurSel(m_newToggle.FindString(0, vms::getEmasToggleModeName(GetNewToggleMode())));
}

void CTSPControlDlg::InitIconBg()
{
	m_newIconBL.EnableWindow(TRUE);
	m_newIconBR.EnableWindow(TRUE);
	// m_newIconBgBL.ShowWindow(SW_HIDE);
	// m_newIconBgBR.ShowWindow(SW_HIDE);
}

void CTSPControlDlg::SetNewDim()
{
	CString dimMode;
	dimMode = vms::getEmasDimModeName(GetNewDimMode());
	//Log.Trace("CTSPControlDlg::InitDimCtrl()", "New dimming mode - [%s]", dimMode);
	m_newDimMode.SetCurSel(m_newDimMode.FindString(0, dimMode));
	
	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	//Log.Trace("CTSPControlDlg::InitDimCtrl()", "New dimming level - [%s]", dimLvl);
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));
	OnSelchangeDimMode();
}

CString CTSPControlDlg::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";

	int i, iSize = pFrame->m_Globe.aPictogramFGData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == pFrame->m_Globe.aPictogramFGData[i].rID)
		{
			sResult = pFrame->m_Globe.aPictogramFGData[i].sPath;
			break;
		}
	}
	return sResult;
}

void  CTSPControlDlg::DrawImgList()
{
	int iImageNumber = aPictogramData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclibTmd.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclibTmd.GetItemCount() != 0)
	{
		m_ListPiclibTmd.DeleteAllItems();
	}

	CString sFilter;
	m_filter.GetWindowText(sFilter);
	sFilter.TrimLeft();
	sFilter.TrimRight();
	if (sFilter.IsEmpty())
	{
		for (int i = 0; i < iImageNumber; i++) {
			m_ListPiclibTmd.InsertItem(i, aPictogramData[i].sDescription, i);
		}
	}
	else
	{
		for (int i = 0; i < iImageNumber; i++) {
			if (IsKeywordMatch(aPictogramData[i].sDescription, sFilter))
			{
				m_ListPiclibTmd.InsertItem(i, aPictogramData[i].sDescription, i);
			}
		}
	}

	//show the new thumbnails
	m_ListPiclibTmd.SetRedraw(TRUE);
}

void CTSPControlDlg::GetPictgmImgList()
{
	CBitmap*    pImage = NULL;
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CDib		dib;
	CString		strPath;
	int			nWidth, nHeight;
	int i;
	int iImageNumber;

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> tmpList;
	tmpList.Copy(pFrame->m_Globe.aPictogramFGData);
	int index = 0;
	for (i = 0; i < tmpList.GetSize(); i++)
	{
		int ans = m_ImageArea.Draw16ColorBmpImage("EMAS", "FGVMS", tmpList.GetAt(i).sPath, TRUE, FALSE);
		if (ans != GOOD_PIC) {
			if (ans == QUIT) break;
		}
		else {
			int height = m_ImageArea.GetHeight();
			int width = m_ImageArea.GetWidth();
			if ((width == PICTO_WIDTH) && (height == PICTO_HEIGHT))
			{
				aPictogramData.InsertAt(index++, tmpList.GetAt(i));
			}
		}
	}

	iImageNumber = aPictogramData.GetSize();

	m_ImageList.Create(PIC_IN_LIST_WIDTH, PIC_IN_LIST_HEIGHT, ILC_COLOR24, 0, 1);

	// set the size of the image list
	m_ImageList.SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
		// load the bitmap
		strPath = aPictogramData[i].sPath;

		try
		{
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				ImgFile.Open(strPath, CFile::modeRead);
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				nWidth = dib.m_pBMI->bmiHeader.biWidth;
				nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = PIC_IN_LIST_WIDTH;
				dib.m_pBMI->bmiHeader.biHeight = PIC_IN_LIST_HEIGHT;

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
						PIC_IN_LIST_WIDTH, PIC_IN_LIST_HEIGHT,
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
				m_ImageList.Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch(CString& ex) {
			CIWErrorLog log;
			log.Error("CTSPControlDlg::GetPictgmImgList()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageList.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CTSPControlDlg::DoAction(CString sType, CString sCommand)
{
	Log.TraceFormat("CTSPControlDlg::DoAction", "Type - [%s], Command - [%s], AddEquipPPlan - [%s]", sType, sCommand, StringUtil::toString(bAddEquipPPlan));
	BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");

	if (sType.Compare("Shrink") == 0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}

	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		ClearNewStatus();
		if (GetCurrentStatus())
		{
			ShowCurrentStatus();
		}

		if ((GetCurrentState() == 2) && (bOP == TRUE)) {
			EnableButton(TRUE);
			bBtnStatus = true;
		}
		else {
			EnableButton(FALSE);
			bBtnStatus = false;
		}
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 1;
		sSelEquipID = sCommand;

		ClearNewStatus();
		if (GetCurrentStatus())
		{
			ShowCurrentStatus();
		}

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
		return;
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearNewStatus();
		ClearCurrentStatus();

		EnableButton(TRUE && bOP);
		m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 3;

		ClearNewStatus();
		ClearCurrentStatus();
		EnableButton(FALSE);

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		sSelEquipID = "";
		ClearCurrentStatus();
		ClearNewStatus();

		EnableButton(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("PPViewEdit") == 0)
	{
		nApplyBehavior = 1;
		bPPEdit = true;
		CEquipCtrlSubDlg::ppCmdList.RemoveAll();

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;
	}
	if (sType.Compare("ImplementViewOnly") == 0)
	{
   		bDisableVMSLibButton = TRUE;

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;
	}

	if (sType.Compare("Command Reply") == 0)
	{
		DisplayResult(sCommand);
		return;
	}
	if (sType.Compare("GIS_EC") == 0)
	{
		nApplyBehavior = 0;
		bGisEC = true;
		sSelEquipID = sCommand;
		return;
	}

	if (sType.Compare("DISABLE_RADIO") ==0 )
	{
		DisableDimControls();
		SetCurIPStatus(true);
	}

	if (sType.Compare("ReSendCommand") == 0)
	{
		nApplyBehavior = 0;
		bDisableVMSLibButton = TRUE;
		bReSendCommand = TRUE;

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;
	}
	///////////////////////////////////////////////////////////

	if (sType.CompareNoCase("HideNewStatus") == 0)
	{
		GetDlgItem(IDC_STATIC_NEW)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_GRAPHIC)->ShowWindow(SW_HIDE);
		m_ListPiclibTmd.ShowWindow(SW_HIDE);

		GetDlgItem(IDC_NEW_DIMMD_LABEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_DIMLV_LABEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_TOGGLE_LABEL)->ShowWindow(SW_HIDE);
		m_newDimMode.ShowWindow(SW_HIDE);
		m_newDimLvl.ShowWindow(SW_HIDE);
		m_newToggle.ShowWindow(SW_HIDE);

		m_cCDDRes.ShowWindow(SW_HIDE);
		m_cCDLRes.ShowWindow(SW_HIDE);
		m_radioBL.ShowWindow(SW_HIDE);
		m_radioBR.ShowWindow(SW_HIDE);
		m_enableBL.ShowWindow(SW_HIDE);
		m_enableBR.ShowWindow(SW_HIDE);
		m_blankBL.ShowWindow(SW_HIDE);
		m_blankBR.ShowWindow(SW_HIDE);
		m_flashBL.ShowWindow(SW_HIDE);
		m_flashBR.ShowWindow(SW_HIDE);
		m_newIconBL.ShowWindow(SW_HIDE);
		m_newIconBR.ShowWindow(SW_HIDE);
		m_newPageTggl.ShowWindow(SW_HIDE);

		m_Apply.ShowWindow(SW_HIDE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_VmsLib.ShowWindow(SW_HIDE);
		m_Default.ShowWindow(SW_HIDE);
		m_ViewGIS.ShowWindow(SW_HIDE);
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
void CTSPControlDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_LEFT_ARROW));
}

void CTSPControlDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_RIGHT_ARROW));
}

int CTSPControlDlg::GetCurrentPageIndex(PageColumnEnum col)
{
	if (bToggled)
	{
		return col + 2;
	}
	else
	{
		return col;
	}
}

bool CTSPControlDlg::IsBlankTemplate(int templateId)
{
	return iBlankTemplateId == templateId;
}

bool CTSPControlDlg::IsFlashing(int flashMode)
{
	return flashMode != NON_FLASHING;
}

bool CTSPControlDlg::IsPageSet(CGlobeVar::ST_TSP stTsp, int pageIndex)
{
	if (pageIndex < 0 || pageIndex > 2)
	{
		return false;
	}

	if (!stTsp.pages[pageIndex].enabled)
	{
		return false;
	}

	if (stTsp.pages[pageIndex].iTemplateId <=0)
	{
		return false;
	}

	if (stTsp.pages[pageIndex].iTemplateId == iBlankTemplateId)
	{
		return false;
	}

	if (stTsp.pages[pageIndex].iPicCode1 <= 0)
	{
		return false;
	}

	return true;
}

bool CTSPControlDlg::IsPageEnabled(CGlobeVar::ST_TSP stTsp, int pageIndex)
{
	if (pageIndex < 0 || pageIndex > 2)
	{
		return false;
	}
	
	return stTsp.pages[pageIndex].enabled;
}

BOOL CTSPControlDlg::IsPageUnlocked(CGlobeVar::ST_TSP stTsp, int pageIndex)
{
	if (pageIndex == 0)
	{
		if (IsPageEnabled(stTsp, pageIndex + 1))
		{
			return FALSE;
		}
		else
		{
			return TRUE;
		}
	}
	else if (pageIndex > 0 && pageIndex < 2)
	{
		if (IsPageSet(stTsp, pageIndex - 1) && !IsPageEnabled(stTsp, pageIndex + 1))
		{
			return TRUE;
		}
		else
		{
			return FALSE;
		}
	}
	else if (pageIndex == 2)
	{
		if (IsPageSet(stTsp, pageIndex - 1))
		{
			return TRUE;
		}
		else
		{
			return FALSE;
		}
	}
	else
	{
		Log.TraceFormat("CTSPControlDlg::IsPageReady", "Page index is beyond the range. Index - [%d]", pageIndex);
		return TRUE;
	}
}

bool CTSPControlDlg::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CTSPControlDlg::GetCurrentStatus(bool showMsgbox)
{
	if (showMsgbox)
	{
		Log.Trace("CTSPControlDlg::GetCurrentStatus", "start.");
	}

	if (sSelEquipID == "")
	{
		stCurStatus.Reset();
		return false;
	}

	CGlobeVar::ST_TSP stEmasVms;
	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(sSelEquipID, (void *)(&stEmasVms), showMsgbox);
	stCurStatus = stEmasVms;
	if (showMsgbox)
	{
		Log.TraceFormat(
			"CTSPControlDlg::GetCurrentStatus",
			"end. EquipId - [%s], CurrMsg - [%s], ShowMsgbox - [%s]",
			sSelEquipID,
			vms::toString(stCurStatus),
			StringUtil::toString(showMsgbox));
	}

	return res;
}

CGlobeVar::ST_TSP CTSPControlDlg::GetNewStatus()
{
	return stNewStatus;
}

void CTSPControlDlg::ShowCurrentStatus()
{
	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		Log.InsertExceptionError("CTSPControlDlg::ShowCurrentStatus ",_T("Lock Failed."));
	}

	int iState = GetCurrentState();
	if (iState>=0 && iState<5)
		m_sOpeState = pFrame->m_Globe.OPE_STATE[iState];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[5];
	m_cOpeState.SetWindowText(m_sOpeState);

	m_currDimMode.SetWindowText(vms::getEmasDimModeName(GetCurrDimMode()));

	if (GetCurrDimMode() == 0) // Manual dimming mode
	{
		CString dimLvl;
		dimLvl.Format("Level %d", GetCurrDimLvl());
		m_currDimLvl.SetWindowText(dimLvl);
	}
	else
	{
		m_currDimLvl.SetWindowText("");
	}

	m_currToggle.SetWindowText(vms::getEmasToggleModeName(GetCurrToggleMode()));

	UpdateTL(stCurStatus);
	UpdateTR(stCurStatus);

	if (!sLock.Unlock())
	{
		Log.InsertExceptionError("CTSPControlDlg::ShowCurrentStatus ",_T("UnLock Failed."));
	}
}

void CTSPControlDlg::UpdateTL(CGlobeVar::ST_TSP stTsp)
{
	int pageIndex = GetCurrentPageIndex(LEFT);
	if (pageIndex >= 0 && pageIndex <= 2)
	{
		m_pageTL.ShowWindow(SW_SHOW);
		m_curIconTL.ShowWindow(SW_SHOW);
		m_enableTL.ShowWindow(SW_SHOW);
		if (pageIndex == 0)
		{
			m_blankTL.ShowWindow(SW_SHOW);
		}
		else
		{
			m_blankTL.ShowWindow(SW_HIDE);
		}

		m_flashTL.ShowWindow(SW_SHOW);
	}
	else
	{
		m_pageTL.ShowWindow(SW_HIDE);
		m_curIconTL.ShowWindow(SW_HIDE);
		m_enableTL.ShowWindow(SW_HIDE);
		m_blankTL.ShowWindow(SW_HIDE);
		m_flashTL.ShowWindow(SW_HIDE);
	}

	CString name;
	name.Format("Page %d", pageIndex + 1);
	m_pageTL.SetWindowText(name);
	m_curIconTL.SetWindowText(GetPctgmName(stTsp.pages[pageIndex].iPicCode1));

	if (IsFlashing(stTsp.pages[pageIndex].iPageMode))
	{
		m_flashTL.SetCheck(BST_CHECKED);
	}
	else
	{
		m_flashTL.SetCheck(BST_UNCHECKED);
	}

	if (IsBlankTemplate(stTsp.pages[pageIndex].iTemplateId))
	{
		m_blankTL.SetCheck(BST_CHECKED);
	}
	else
	{
		m_blankTL.SetCheck(BST_UNCHECKED);
	}

	if (stTsp.pages[pageIndex].enabled)
	{
		m_enableTL.SetCheck(BST_CHECKED);
	}
	else
	{
		m_enableTL.SetCheck(BST_UNCHECKED);
	}
}

void CTSPControlDlg::UpdateTR(CGlobeVar::ST_TSP stTsp)
{
	int pageIndex = GetCurrentPageIndex(RIGHT);
	if (pageIndex >= 0 && pageIndex <= 2)
	{
		m_pageTR.ShowWindow(SW_SHOW);
		m_curIconTR.ShowWindow(SW_SHOW);
		m_enableTR.ShowWindow(SW_SHOW);
		if (pageIndex == 0)
		{
			m_blankTR.ShowWindow(SW_SHOW);
		}
		else
		{
			m_blankTR.ShowWindow(SW_HIDE);
		}

		m_flashTR.ShowWindow(SW_SHOW);
	}
	else
	{
		m_pageTR.ShowWindow(SW_HIDE);
		m_curIconTR.ShowWindow(SW_HIDE);
		m_enableTR.ShowWindow(SW_HIDE);
		m_blankTR.ShowWindow(SW_HIDE);
		m_flashTR.ShowWindow(SW_HIDE);
	}

	CString name;
	name.Format("Page %d", pageIndex + 1);
	m_pageTR.SetWindowText(name);
	m_curIconTR.SetWindowText(GetPctgmName(stTsp.pages[pageIndex].iPicCode1));

	if (IsFlashing(stTsp.pages[pageIndex].iPageMode))
	{
		m_flashTR.SetCheck(BST_CHECKED);
	}
	else
	{
		m_flashTR.SetCheck(BST_UNCHECKED);
	}

	if (IsBlankTemplate(stTsp.pages[pageIndex].iTemplateId))
	{
		m_blankTR.SetCheck(BST_CHECKED);
	}
	else
	{
		m_blankTR.SetCheck(BST_UNCHECKED);
	}

	if (stTsp.pages[pageIndex].enabled)
	{
		m_enableTR.SetCheck(BST_CHECKED);
	}
	else
	{
		m_enableTR.SetCheck(BST_UNCHECKED);
	}
}

void CTSPControlDlg::UpdateBL(CGlobeVar::ST_TSP stTsp)
{
	int pageIndex = GetCurrentPageIndex(LEFT);
	if (pageIndex >= 0 && pageIndex <= 2)
	{
		m_radioBL.ShowWindow(SW_SHOW);
		m_newIconBL.ShowWindow(SW_SHOW);
		m_enableBL.ShowWindow(SW_SHOW);
		if (pageIndex == 0)
		{
			m_blankBL.ShowWindow(SW_SHOW);
		}
		else
		{
			m_blankBL.ShowWindow(SW_HIDE);
		}

		m_flashBL.ShowWindow(SW_SHOW);
	}
	else
	{
		m_radioBL.ShowWindow(SW_HIDE);
		m_newIconBL.ShowWindow(SW_HIDE);
		m_enableBL.ShowWindow(SW_HIDE);
		m_blankBL.ShowWindow(SW_HIDE);
		m_flashBL.ShowWindow(SW_HIDE);
		return;
	}

	CString name;
	name.Format("Page %d", pageIndex + 1);
	m_radioBL.SetWindowText(name);

	BOOL unlocked = IsPageUnlocked(stTsp, pageIndex);
	m_enableBL.EnableWindow(unlocked);
	if (stTsp.pages[pageIndex].enabled)
	{
		m_enableBL.SetCheck(BST_CHECKED);

		m_blankBL.EnableWindow(unlocked);
		if (IsBlankTemplate(stTsp.pages[pageIndex].iTemplateId))
		{
			m_blankBL.SetCheck(BST_CHECKED);

			m_flashBL.EnableWindow(FALSE);
			m_flashBL.SetCheck(BST_UNCHECKED);

			m_radioBL.EnableWindow(FALSE);
			m_newIconBL.EnableWindow(FALSE);
			m_radioBL.SetCheck(BST_UNCHECKED);
			if (pageIndex == iSelectedPageIndex)
			{
				iSelectedPageIndex = -1;
			}
		}
		else
		{
			m_blankBL.SetCheck(BST_UNCHECKED);

			m_flashBL.EnableWindow(TRUE);
			if (IsFlashing(stTsp.pages[pageIndex].iPageMode))
			{
				m_flashBL.SetCheck(BST_CHECKED);
			}
			else
			{
				m_flashBL.SetCheck(BST_UNCHECKED);
			}

			m_radioBL.EnableWindow(TRUE);
			m_newIconBL.EnableWindow(TRUE);
			if (pageIndex == iSelectedPageIndex)
			{
				m_radioBL.SetCheck(BST_CHECKED);
			}
			else
			{
				m_radioBL.SetCheck(BST_UNCHECKED);
			}
		}

		m_newIconBL.SetWindowText(GetPctgmName(stTsp.pages[pageIndex].iPicCode1));
	}
	else
	{
		m_enableBL.SetCheck(BST_UNCHECKED);

		m_flashBL.EnableWindow(FALSE);
		m_flashBL.SetCheck(BST_UNCHECKED);

		m_radioBL.EnableWindow(FALSE);
		m_newIconBL.EnableWindow(FALSE);
		m_radioBL.SetCheck(BST_UNCHECKED);
		if (pageIndex == iSelectedPageIndex)
		{
			iSelectedPageIndex = -1;
		}

		m_blankBL.EnableWindow(FALSE);
		m_blankBL.SetCheck(BST_UNCHECKED);

		m_newIconBL.EnableWindow(FALSE);
		m_newIconBL.SetWindowText("");
	}
}

void CTSPControlDlg::UpdateBR(CGlobeVar::ST_TSP stTsp)
{
	int pageIndex = GetCurrentPageIndex(RIGHT);
	if (pageIndex >= 0 && pageIndex <= 2)
	{
		m_radioBR.ShowWindow(SW_SHOW);
		m_newIconBR.ShowWindow(SW_SHOW);
		m_enableBR.ShowWindow(SW_SHOW);
		if (pageIndex == 0)
		{
			m_blankBR.ShowWindow(SW_SHOW);
		}
		else
		{
			m_blankBR.ShowWindow(SW_HIDE);
		}

		m_flashBR.ShowWindow(SW_SHOW);
	}
	else
	{
		m_radioBR.ShowWindow(SW_HIDE);
		m_newIconBR.ShowWindow(SW_HIDE);
		m_enableBR.ShowWindow(SW_HIDE);
		m_blankBR.ShowWindow(SW_HIDE);
		m_flashBR.ShowWindow(SW_HIDE);
		return;
	}
	
	CString name;
	name.Format("Page %d", pageIndex + 1);
	m_radioBR.SetWindowText(name);

	BOOL unlocked = IsPageUnlocked(stTsp, pageIndex);
	m_enableBR.EnableWindow(unlocked);
	if (stTsp.pages[pageIndex].enabled)
	{
		m_enableBR.SetCheck(BST_CHECKED);

		m_blankBR.EnableWindow(unlocked);
		if (IsBlankTemplate(stTsp.pages[pageIndex].iTemplateId))
		{
			m_blankBR.SetCheck(BST_CHECKED);

			m_flashBR.EnableWindow(FALSE);
			m_flashBR.SetCheck(BST_UNCHECKED);

			m_radioBR.EnableWindow(FALSE);
			m_newIconBR.EnableWindow(FALSE);
			m_radioBR.SetCheck(BST_UNCHECKED);
			if (pageIndex == iSelectedPageIndex)
			{
				iSelectedPageIndex = -1;
			}
		}
		else
		{
			m_blankBR.SetCheck(BST_UNCHECKED);

			m_flashBR.EnableWindow(TRUE);
			if (IsFlashing(stTsp.pages[pageIndex].iPageMode))
			{
				m_flashBR.SetCheck(BST_CHECKED);
			}
			else
			{
				m_flashBR.SetCheck(BST_UNCHECKED);
			}

			m_radioBR.EnableWindow(TRUE);
			m_newIconBR.EnableWindow(TRUE);
			if (pageIndex == iSelectedPageIndex)
			{
				m_radioBR.SetCheck(BST_CHECKED);
			}
			else
			{
				m_radioBR.SetCheck(BST_UNCHECKED);
			}
		}

		m_newIconBR.EnableWindow(TRUE);
		m_newIconBR.SetWindowText(GetPctgmName(stTsp.pages[pageIndex].iPicCode1));
	}
	else
	{
		m_enableBR.SetCheck(BST_UNCHECKED);

		m_flashBR.EnableWindow(FALSE);
		m_flashBR.SetCheck(BST_UNCHECKED);

		m_radioBR.EnableWindow(FALSE);
		m_newIconBR.EnableWindow(FALSE);
		m_radioBR.SetCheck(BST_UNCHECKED);
		if (pageIndex == iSelectedPageIndex)
		{
			iSelectedPageIndex = -1;
		}

		m_blankBR.EnableWindow(FALSE);
		m_blankBR.SetCheck(BST_UNCHECKED);

		m_newIconBR.EnableWindow(FALSE);
		m_newIconBR.SetWindowText("");
	}
}

void CTSPControlDlg::UpdateImage(CImageArea &image, CString name)
{
	image.SetWindowText(name);
}

void CTSPControlDlg::AddCmdMsg(CString sEquipID)
{
	CGlobeVar::ST_TSP stTsp = GetNewStatus();
	SetNewMessagePriority(NORMAL_MSGPRIORITY);
	CString msg = FormMsgControl(GetNewDisplayMode(), GetNewToggleMode(), GetNewMessagePriority(),
		vms::extractFlash(stTsp), getStringContent(stTsp, GetToggleDuration()));

	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = sEquipID;
	cmdListItem.sCmd.Format("%s%s", MSG_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = GetCurrentState();
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CTSPControlDlg::AddCmdDim(CString sEquipID)
{
	CString msg = FormDimControl(GetNewDimMode(), GetNewDimLvl());

	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = sEquipID;
	cmdListItem.sCmd.Format("%s%s", DIM_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = GetCurrentState();
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

CString CTSPControlDlg::FormMsgControl(int displayMode, int toggleMode, int msgPriority, CString flashing, CString message)
{
	CString result;
	CStringArray controlTokens;
	controlTokens.Add(StringUtil::toString(displayMode));
	controlTokens.Add(StringUtil::toString(toggleMode));
	controlTokens.Add(StringUtil::toString(msgPriority));
	controlTokens.Add(flashing);
	controlTokens.Add(message);
	StringUtil::Join(result, vms::getEMASMsgDelimiter(), controlTokens);
	Log.TraceFormat("CTSPControlDlg::FormMsgControl", "Result string - [%s]", result);
	return result;
}

CString CTSPControlDlg::FormDimControl(int dimMode, int dimLevel)
{
	CString result;
	CStringArray controlTokens;
	controlTokens.Add(StringUtil::toString(dimMode));
	controlTokens.Add(StringUtil::toString(dimLevel));
	StringUtil::Join(result, vms::getEMASDimDelimiter(), controlTokens);
	Log.TraceFormat("CTSPControlDlg::FormDimControl", "Result string - [%s]", result);
	return result;
}

CString CTSPControlDlg::getStringContent(CGlobeVar::ST_TSP stTsp, short toggleDuration)
{
	CStringArray templateTokens;
	CStringArray toggleDurationTokens;
	CStringArray picCodeTokens;
	CStringArray colorCodeTokens;
	CStringArray textCodeTokens;

	for (int i = 0; i < 3; ++i)
	{
		if (stTsp.pages[i].enabled) {
			if (stTsp.pages[i].iTemplateId == iBlankTemplateId)
			{
				templateTokens.Add(StringUtil::toString(stTsp.pages[i].iTemplateId));
				toggleDurationTokens.Add("");
				picCodeTokens.Add("");
				colorCodeTokens.Add("");
				textCodeTokens.Add("");
			}
			else
			{
				if (stTsp.pages[i].iPicCode1 <= 0)
				{
					templateTokens.Add(StringUtil::toString(iBlankTemplateId));
					toggleDurationTokens.Add("");
					picCodeTokens.Add("");
					colorCodeTokens.Add("");
					textCodeTokens.Add("");
				}
				else
				{
					templateTokens.Add(StringUtil::toString(stTsp.pages[i].iTemplateId));
					toggleDurationTokens.Add(StringUtil::toString(toggleDuration));
					picCodeTokens.Add(StringUtil::toString(stTsp.pages[i].iPicCode1));
					colorCodeTokens.Add(stTsp.pages[i].sLineColor1);
					textCodeTokens.Add(stTsp.pages[i].sLine1);
				}
			}
		}
	}
		
	CString templateField = "";
	CString toggleDurationField = "";
	CString picCodeField = "";
	CString colorCodeField = "";
	CString textCodeField = "";
	
	StringUtil::Join(templateField, getPageDelimiter(), templateTokens);
	StringUtil::Join(toggleDurationField, getPageDelimiter(), toggleDurationTokens);
	StringUtil::Join(picCodeField, getPageDelimiter(), picCodeTokens);
	StringUtil::Join(colorCodeField, getPageDelimiter(), colorCodeTokens);
	StringUtil::Join(textCodeField, getPageDelimiter(), textCodeTokens);
	
	CStringArray fieldTokens;
	fieldTokens.Add(templateField);
	fieldTokens.Add(toggleDurationField);
	fieldTokens.Add(picCodeField);
	fieldTokens.Add(colorCodeField);
	fieldTokens.Add(textCodeField);
	
	CString result = "";
	StringUtil::Join(result, getTokenDelimiter(), fieldTokens);
	Log.TraceFormat("CTSPControlDlg::getStringContent", "String result - [%s]", result);
	
	return result;
}

void CTSPControlDlg::ClearCurrentStatus()
{
	stCurStatus.Reset();

	m_cCDDRes.SetWindowText("");
	m_cCDLRes.SetWindowText("");

	m_cOpeState.SetWindowText("");
	m_currDimMode.SetWindowText("");
	m_currDimLvl.SetWindowText("");
	m_currToggle.SetWindowText("");

	m_curIconTL.SetWindowText("");
	m_enableTL.SetCheck(BST_UNCHECKED);
	m_blankTL.SetCheck(BST_UNCHECKED);
	m_flashTL.SetCheck(BST_UNCHECKED);

	m_curIconTR.SetWindowText("");
	m_enableTR.SetCheck(BST_UNCHECKED);
	m_flashTR.SetCheck(BST_UNCHECKED);
	m_blankTR.SetCheck(BST_UNCHECKED);

	UpdateTL(stCurStatus);
	UpdateTL(stCurStatus);
}

void CTSPControlDlg::ShowNewStatus()
{
	m_newDimMode.SetWindowText(vms::getEmasDimModeName(GetNewDimMode()));

	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	m_newDimLvl.SetWindowText(dimLvl);

	m_newToggle.SetWindowText(vms::getEmasToggleModeName(GetNewToggleMode()));

	CGlobeVar::ST_TSP stTsp = GetNewStatus();
	UpdateBL(stTsp);
	UpdateBR(stTsp);
}

void CTSPControlDlg::ClearNewStatus()
{
	stNewStatus.Reset();

	m_cCDDRes.SetWindowText("");
	m_cCDLRes.SetWindowText("");

	ClearDimControls();
	m_newToggle.SetWindowText("");
	m_ListPiclibTmd.UnSelectAllItems();

	m_newIconBL.SetWindowText("");
	m_enableBL.SetCheck(BST_UNCHECKED);
	m_flashTL.SetCheck(BST_UNCHECKED);
	m_blankBL.SetCheck(BST_UNCHECKED);

	m_newIconBR.SetWindowText("");
	m_enableBR.SetCheck(BST_UNCHECKED);
	m_flashBR.SetCheck(BST_UNCHECKED);
	m_blankBR.SetCheck(BST_UNCHECKED);

	UpdateBL(stNewStatus);
	UpdateBR(stNewStatus);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CTSPControlDlg::OnApply()
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), i(-1), nState(-1);
	IWErrorMsgDlg errorDlg;
	CEquipCtrlSubDlg *pDlg ;

	m_cCDDRes.SetWindowText("");
	m_cCDLRes.SetWindowText("");

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);
		break;
	case 1:
		AddToCmdList(sSelEquipID);
		m_Apply.EnableWindow(FALSE);
		break;
	case 2:
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		nSize = pDlg->sSelIDArray.GetSize();

		for (i=0; i<nSize; i++)
		{
			pApp->pITSEquipCtrl->GetEquipStatus_EMAS(pDlg->sSelIDArray[i], (void *)(&stCurStatus), true);
			nState = GetCurrentState();
			if (nState != 2)
			{
				errorDlg.m_sMsg = "Please check equipment operational status, some are not in operational mode!";
				errorDlg.DoModal();
				return;
			}
		}
		for (i= 0; i<nSize;i++)
		{
			pApp->pITSEquipCtrl->GetEquipStatus_EMAS(pDlg->sSelIDArray[i], (void *)(&stCurStatus), true);
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}

		break;
	case 3:
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		nSize = pDlg->sSelIDArray.GetSize();

		for (i=0; i<nSize;i++)
		{
			AddToCmdList( pDlg->sSelIDArray[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;
	default:
		break;
	}

	UpdateData(FALSE);
}

void CTSPControlDlg::OnCancel()
{
	Log.TraceFormat("CTSPControlDlg::OnCancel", "start. NewMsg - [%s]", vms::toString(stNewStatus));
	ClearNewStatus();
	CGlobeVar::ST_TSP stTsp = GetNewStatus();
	UpdateBL(stTsp);
	UpdateBR(stTsp);
	Log.TraceFormat("CTSPControlDlg::OnCancel", "end. NewMsg - [%s]", vms::toString(stNewStatus));
}

void CTSPControlDlg::OnViewGis()
{
#define SEL_ALARM_ID	0

	CString sEqtID;
	GisProtocol::SendGisTAlarmPos stSendGisTAPos;

	if (bGisEC || bPPEdit || bDisableVMSLibButton)
	{
		stSendGisTAPos.sEqtID = sSelEquipID;
	}
	else
	{
		CEquipCtrlSubDlg *pDlg;
		CEquipControlAllDlg *pAllDlg;
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		pAllDlg = (CEquipControlAllDlg*) (pDlg->GetParent());

		int nSel = pAllDlg->m_EquipList.GetFirstSelectedItem(-1);
		if (nSel < 0)
		{
			return;
		}

		sEqtID = pAllDlg->m_EquipList.GetItemText(nSel, SEL_ALARM_ID);
		stSendGisTAPos.sEqtID = sEqtID;
	}

	if (pFrame->m_pConnectedSock != NULL)
		pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS", stSendGisTAPos);
}

void CTSPControlDlg::OnVmsLib()
{
	
}

void CTSPControlDlg::OnDefault()
{
	CString sMsg;
	int nPos(-1);

	stNewStatus.Reset();
	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));
	fromString(stNewStatus, sMsg);
	UpdateData(FALSE);

	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CTSPControlDlg::AddToCmdList(CString sEquipID)
{
	//////////////////////////////////////////////////////////////////////////
	//	condition 1: for Inference, if the ope status is not equal to 2
	//////////////////////////////////////////////////////////////////////////
	if (GetCurIPStatus() == true)
	{
		if (GetCurrentState() != 2)
		{
			AfxMessageBox("equipment ope status is not operational, cannot add this equipment to current IP or AP!");
			return;
		}
	}

	AddCmdMsg(sEquipID);
	AddCmdDim(sEquipID);

	sSelEquipID = sEquipID;
}

void CTSPControlDlg::SendEquipmentControl(CString sEquipID)
{
	Log.TraceFormat("CTSPControlDlg::SendEquipmentControl", "start. EqtId - [%s]", sEquipID);
	EnableButton(TRUE);	//*YL*

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CEquipCtrlSubDlg::CmdReplyList tReply;
	CGlobeVar::ST_TSP stTsp = GetNewStatus();
	SetNewMessagePriority(NORMAL_MSGPRIORITY);
	CString sMsgValue = FormMsgControl(GetNewDisplayMode(), GetNewToggleMode(), GetNewMessagePriority(),
		vms::extractFlash(stTsp), getStringContent(stTsp, GetToggleDuration()));

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl ;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;
	emasRemoteCtrl.CtrlTypeCode = MSG_CTL_TYPE_CODE;
	emasRemoteCtrl.NewValue = sMsgValue;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

	if (nApplyBehavior != 2) {
		tReply.sCommandID = emasRemoteCtrl.CmdID;
		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName = "TSP";
		tReply.sEqtID = sEquipID;
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}

	pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl);
	EnableButton(FALSE);
	m_Default.EnableWindow(FALSE);

	Sleep(3);

	// Dimming mode and level
	// 0 manual, 1 automatic, 2 timetable
	if (GetNewDimMode() != -1 && GetNewDimLvl() != -1)
	{
		sMsgValue = FormDimControl(GetNewDimMode(), GetNewDimLvl());
		emasRemoteCtrl.CtrlTypeCode = DIM_CTL_TYPE_CODE;
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "TSP";
			tReply.sEqtID = sEquipID;
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}

		pApp->pITSEquipCtrl->SendRemoteControl_EMAS(emasRemoteCtrl);
		EnableButton(FALSE);
		m_Default.EnableWindow(FALSE);
	}
	else {
		if (nApplyBehavior != 2)
			m_cCDLRes.SetWindowText("Not sent");
	}

	CStringArray aReplyList;
	CString sReplyList;
	for (int k = 0; k < CEquipCtrlSubDlg::cmdReplyList.GetSize(); k++)
	{
		aReplyList.Add(CString(CEquipCtrlSubDlg::cmdReplyList[k].sCommandID + ", " + CEquipCtrlSubDlg::cmdReplyList[k].sAbbreveName));
	}

	StringUtil::Join(sReplyList, '\n', aReplyList);
	Log.TraceFormat("CTSPControlDlg::SendEquipmentControl", "end. Reply count - [%d], Reply list:\n%s", CEquipCtrlSubDlg::cmdReplyList.GetSize(), sReplyList);
}

void CTSPControlDlg::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);

	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.CompareNoCase("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.CompareNoCase("CDL") == 0)
			m_cCDLRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cCDDRes.GetWindowText(str1);
	m_cCDLRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		DelayAwhile();  // version 6.40
		EnableButton(TRUE);
		m_Default.EnableWindow(TRUE);
	}
}

void CTSPControlDlg::ShowEditView(bool bReadOnly)
{
	int		iValSelected;
	CString	strEqType, strEqValue;

	m_ViewGIS.EnableWindow(TRUE);

	// Load in Selections
	strEqType	= sSelEquipCmd.Left(3);
	strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
	if (strEqType.Compare(MSG_CTL_TYPE_CODE) == 0)
	{
		stNewStatus.Reset();
		DecodeCDDCmd(stNewStatus, strEqValue);
	}

	if (strEqType.Compare(DIM_CTL_TYPE_CODE) == 0)
	{
		// brightness control
		DecodeCDLCmd(strEqValue);
	}
}

void CTSPControlDlg::DecodeCDLCmd(CString sCommand)
{
	int nPos = sCommand.Find(",");
	SetNewDimMode(atoi(sCommand.Left(nPos)));
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
	
	//Extract dim level
	SetNewDimLvl(atoi(sCommand));

	m_newDimMode.SetCurSel(m_newDimMode.FindString(0,
		vms::getEmasDimModeName(GetNewDimMode())));
	
	CString dimLvl;
	dimLvl.Format("Level %d", GetNewDimLvl());
	m_newDimLvl.SetCurSel(m_newDimLvl.FindString(-1, dimLvl));
	OnSelchangeDimMode();
}

void CTSPControlDlg::DecodeCDDCmd(CGlobeVar::ST_TSP &stTsp, CString sCommand)
{
	CGlobeVar::ST_TSP stTemp = GetNewStatus();
	try {
		//Extract display mode
		int nPos = sCommand.Find("^");
		if (nPos != -1)
			Log.TraceFormat("CTSPControlDlg::DecodeCDDCmd", "Display mode - [%s]", sCommand.Left(nPos));
		else
			throw VmsException("Invalid default message");
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract toggle mode
		nPos = sCommand.Find("^");
		if (nPos != -1)
			SetNewToggleMode(atoi(sCommand.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract message priority
		nPos = sCommand.Find("^");
		if (nPos != -1)
			SetNewMessagePriority(atoi(sCommand.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract Page mode (aka flash mode)
		nPos = sCommand.Find("^");
		if (nPos != -1)
		{
			vms::applyFlash(stTsp, sCommand.Left(nPos));
		}
		else
			throw VmsException("Invalid default message");
		sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

		//Extract Page content
		vms::fromString(stTsp, sCommand);
		ShowNewStatus();

		return;
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		stTsp = stTemp;
		return;
	}
}

void CTSPControlDlg::fromString(CGlobeVar::ST_TSP &stTsp, CString resource)
{
	CGlobeVar::ST_TSP stTemp = GetNewStatus();
	try {
		//Extract dim mode
		int nPos = resource.Find("^");
		if (nPos != -1)
			SetNewDimMode(atoi(resource.Left(nPos)));
		else
			throw VmsException("Invalid default message");
		resource = resource.Right(resource.GetLength()-nPos-1);

		//Extract dim level
		nPos = resource.Find("^");
		if (nPos != -1)
			SetNewDimLvl(atoi(resource.Left(nPos))) ;
		else
			throw VmsException("Invalid default message");
		resource = resource.Right(resource.GetLength()-nPos-1);

		DecodeCDDCmd(stTsp, resource);
		return;
	}
	catch (VmsException& ex)
	{
		AfxMessageBox(ex.getMessage());
		//Revert back
		stTsp = stTemp;
		return;
	}
}

void CTSPControlDlg::OnDblclkListPiclibTsp(NMHDR* pNMHDR, LRESULT* pResult) 
{
	int nSel = m_ListPiclibTmd.GetFirstSelectedItem();
	if (iSelectedPageIndex >= 0)
	{
		if (nSel > -1) {
			CString desc = m_ListPiclibTmd.GetItemText(nSel, 0);
			int index = GetImageIndex(desc);
			if (index >= 0)
			{
				stNewStatus.pages[iSelectedPageIndex].iTemplateId = iImageTemplateId;
				stNewStatus.pages[iSelectedPageIndex].iPicCode1 = aPictogramData[index].rID;
			}
			else
			{
				Log.ErrorFormat("CTSPControlDlg::OnDblclkListPiclibTsp", "Image not found. Description - [%s]", desc);
			}
		}
		
		Log.TraceFormat("CTSPControlDlg::OnDblclkListPiclibTsp",
			"Page index - [%d], Picto index - [%d], Picto Id - [%d].",
			iSelectedPageIndex, nSel, stNewStatus.pages[iSelectedPageIndex].iPicCode1);
		
		CGlobeVar::ST_TSP stTsp = GetNewStatus();
		UpdateBL(stTsp);
		UpdateBR(stTsp);
	}
	else
	{
		Log.Trace("CTSPControlDlg::OnDblclkListPiclibTsp", "no page is selected.");
	}

	*pResult = 0;
}

void CTSPControlDlg::OnSelchangeDimMode()
{
	CString dimModeStr;
	m_newDimMode.GetLBText(m_newDimMode.GetCurSel(), dimModeStr);
	SetNewDimMode(vms::getEmasDimModeCode(dimModeStr));
	if (vms::getEmasDimModeCode(dimModeStr) !=  0)
	{
		m_newDimLvl.EnableWindow(FALSE);
	}
	else
	{
		m_newDimLvl.EnableWindow(TRUE);
	}
}

void CTSPControlDlg::OnSelchangeDimLvl()
{
	CString dimLvlStr;
	int n = m_newDimLvl.GetLBTextLen(m_newDimLvl.GetCurSel());
	m_newDimLvl.GetLBText(m_newDimLvl.GetCurSel(), dimLvlStr.GetBuffer(n));
	dimLvlStr.ReleaseBuffer();
	CString dimLvl = dimLvlStr.Right(2);
	dimLvl.TrimLeft();
	dimLvl.TrimRight();
	SetNewDimLvl(atoi(dimLvl));
}

void CTSPControlDlg::OnSelchangeToggle() 
{
	int curSel = m_newToggle.GetCurSel();
	SetNewToggleMode(curSel);
}

void CTSPControlDlg::OnNewPageTggl() 
{
	OnPageToggle();
}

void CTSPControlDlg::OnCurPageTggl() 
{
	OnPageToggle();
}

void CTSPControlDlg::OnPageToggle()
{
	Log.Trace("CTSPControlDlg::OnPageToggle", "start.");
	if (!bToggled)
	{
		bToggled = true;
		SetButtonToggled();
	}
	else
	{
		bToggled = false;
		SetButtonUnToggled();
	}

	GetCurrentStatus();
	UpdateTL(stCurStatus);
	UpdateTR(stCurStatus);

	CGlobeVar::ST_TSP stTsp = GetNewStatus();
	UpdateBL(stTsp);
	UpdateBR(stTsp);
	Log.TraceFormat("CTSPControlDlg::OnPageToggle", "end.\nCurrMsg - [%s]\nNewMsg - [%s]", vms::toString(stCurStatus), vms::toString(stNewStatus));
}

short CTSPControlDlg::GetToggleDuration()
{
	short duration;
	if (!pApp->pITSEquipCtrl->Get_EmasToggleDuration(sEquipType, duration, true))
	{
		duration = EquipmentControlUtil::GetToggleDuration(sEquipType);
		CString msg;
		msg.Format("Get toggle duration not successful.\nDefault value %d(seconds) will be used.", duration);
		AfxMessageBox(msg);
		Log.Trace("CEMASVMSControlDlg::GetToggleDuration", msg);
	}
	
	Log.TraceFormat("CEMASVMSControlDlg::GetToggleDuration", "Toggle duration %d", duration);
	return duration;
}

void CTSPControlDlg::OnRadioBL() 
{
	m_radioBR.SetCheck(BST_UNCHECKED);
	iSelectedPageIndex = GetCurrentPageIndex(LEFT);
}

void CTSPControlDlg::OnRadioBR() 
{
	m_radioBL.SetCheck(BST_UNCHECKED);
	iSelectedPageIndex = GetCurrentPageIndex(RIGHT);
}

void CTSPControlDlg::OnEnableBL() 
{
	CGlobeVar::ST_TSP *pTsp = &stNewStatus;
	int index = GetCurrentPageIndex(LEFT);
	if (m_enableBL.GetCheck() == BST_CHECKED)
	{
		pTsp->pages[index].enabled = true;
		OnRadioBL();
	}
	else
	{
		pTsp->pages[index].enabled = false;
	}

	UpdateBL(*pTsp);
	UpdateBR(*pTsp);
}

void CTSPControlDlg::OnEnableBR() 
{
	CGlobeVar::ST_TSP *pTsp = &stNewStatus;
	int index = GetCurrentPageIndex(RIGHT);
	if (m_enableBR.GetCheck() == BST_CHECKED)
	{
		pTsp->pages[index].enabled = true;
		OnRadioBR();
	}
	else
	{
		pTsp->pages[index].enabled = false;
	}

	UpdateBL(*pTsp);
	UpdateBR(*pTsp);
}

void CTSPControlDlg::OnBlankBL() 
{
	CGlobeVar::ST_TSP *pTsp = &stNewStatus;
	int index = GetCurrentPageIndex(LEFT);
	if (m_blankBL.GetCheck() == BST_CHECKED)
	{
		pTsp->pages[index].iTemplateId = iBlankTemplateId;
		pTsp->pages[index].iPicCode1 = 0;
	}
	else
	{
		pTsp->pages[index].iTemplateId = iImageTemplateId;
		pTsp->pages[index].iPageMode = NON_FLASHING;
	}

	UpdateBL(*pTsp);
	UpdateBR(*pTsp);
}

void CTSPControlDlg::OnBlankBR() 
{
	CGlobeVar::ST_TSP *pTsp = &stNewStatus;
	int index = GetCurrentPageIndex(RIGHT);
	if (m_blankBR.GetCheck() == BST_CHECKED)
	{
		pTsp->pages[index].iTemplateId = iBlankTemplateId;
		pTsp->pages[index].iPicCode1 = 0;
	}
	else
	{
		pTsp->pages[index].iTemplateId = iImageTemplateId;
		pTsp->pages[index].iPageMode = NON_FLASHING;
	}

	UpdateBL(*pTsp);
	UpdateBR(*pTsp);
}

void CTSPControlDlg::OnNewIconBL() 
{
	Log.Trace("CTSPControlDlg::OnNewIconBL", "Icon clicked");
	if (m_radioBL.IsWindowEnabled())
	{
		m_radioBL.SetCheck(BST_CHECKED);
		OnRadioBL();
	}
}

void CTSPControlDlg::OnNewIconBR() 
{
	Log.Trace("CTSPControlDlg::OnNewIconBR", "Icon clicked");
	if (m_radioBR.IsWindowEnabled())
	{
		m_radioBR.SetCheck(BST_CHECKED);
		OnRadioBR();
	}
}

void CTSPControlDlg::OnNewLFlash() 
{
	CGlobeVar::ST_TSP *pTsp = &stNewStatus;
	int index = GetCurrentPageIndex(LEFT);
	if (m_flashBL.GetCheck() == BST_CHECKED)
	{
		pTsp->pages[index].iPageMode = GRAPHIC_FLASHING;
	}
	else
	{
		pTsp->pages[index].iPageMode = NON_FLASHING;
	}
}

void CTSPControlDlg::OnNewRFlash() 
{
	CGlobeVar::ST_TSP *pTsp = &stNewStatus;
	int index = GetCurrentPageIndex(RIGHT);
	if (m_flashBR.GetCheck() == BST_CHECKED)
	{
		pTsp->pages[index].iPageMode = GRAPHIC_FLASHING;
	}
	else
	{
		pTsp->pages[index].iPageMode = NON_FLASHING;
	}
}

void CTSPControlDlg::OnTimer(UINT nIDEvent) 
{
	if (GetCurrentStatus(false))
	{
		ShowCurrentStatus();
	}

	CDialog::OnTimer(nIDEvent);
}

void CTSPControlDlg::OnChangeFilter() 
{
	DrawImgList();
}

bool CTSPControlDlg::IsKeywordMatch(CString msg, CString searchStr)
{
	CString temp = msg;
	searchStr.TrimLeft();
	searchStr.TrimRight();
	searchStr.MakeUpper();
	if (!searchStr.IsEmpty()) {
		temp.MakeUpper();
		if (-1 == temp.Find((LPCTSTR)searchStr))
		{
			return false;
		}
	}
	return true;
}

int CTSPControlDlg::GetImageIndex(CString desc)
{
	int index = -1;
	int iImageNumber = aPictogramData.GetSize();
	for (int i = 0; i < iImageNumber; i++)
	{
		if (aPictogramData[i].sDescription.CompareNoCase(desc) == 0)
		{
			index = i;
			break;;
		}
	}

	return index;
}
