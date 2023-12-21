// TSDControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: TSDControlDlg.cpp
//
// Objective: This class implements the controls of TSD.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "TSDControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTSDControlDlg dialog

CTSDControlDlg::CTSDControlDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTSDControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTSDControlDlg)
	m_sOpeState = _T("");
	m_bFlashingMode = FALSE;
	m_nBrightness = -1;
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bBtnStatus = false;
	bGisEC = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;

	sFlashingDesc[0] = "Not flashing";
	sFlashingDesc[1] = "Flashing";

	bReSendCommand = FALSE;
}

void CTSDControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTSDControlDlg)
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_LIST_PICLIB_TMD, m_ListPiclibTmd);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
//	DDX_Control(pDX, IDC_NEW_ICON, m_NewIcon);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_CUR_FLASH, m_CurFlash);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Check(pDX, IDC_FLASH_MODE, m_bFlashingMode);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTSDControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTSDControlDlg)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_RADIO1, OnRadioBrightness)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_RADIO2, OnRadioBrightness)
	ON_BN_CLICKED(IDC_RADIO3, OnRadioBrightness)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_NOTIFY(NM_CLICK, IDC_LIST_PICLIB_TMD, OnClickListPiclibTmd)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTSDControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CTSDControlDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	GetPictgmImgList();
	//aPictogramData.Copy(aPictogramData);

	m_ListPiclibTmd.SetImageList(&m_ImageList, LVSIL_SMALL);
	m_ListPiclibTmd.SetGridLines(TRUE);
	m_ListPiclibTmd.SetHeadings(_T("Icon & Description, 245"));		//*YL*
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclibTmd.GetItemCount() > 0) {
		m_ListPiclibTmd.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED);
	}

	// no selection in upper text List
	lListSelID = -1;

	// ----------- Normal Operations Control ------------------------------- //
	if(bDisableVMSLibButton == FALSE)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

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

		  ////////// version 6.37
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

		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);	// Leong HC - 20/01/04
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);	//*YL* 041125

		if ((nRes == 2) && bOP) {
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

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

CString CTSDControlDlg::GetPctgmName(unsigned short rCode)
{
	//*YL*--------------------------------------------------------------
	/*
	CString sResult = "";
	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aPictogramData[i].rID)
		{
			sResult = aPictogramData[i].sPath;
			break;
		}
	}
	return sResult;
	*/

	CString sResult = "";

	int i, iSize = pFrame->m_Globe.aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == pFrame->m_Globe.aPictogramData[i].rID)
		{
			sResult = pFrame->m_Globe.aPictogramData[i].sPath;
			break;
		}
	}
	return sResult;
	//*YL*--------------------------------------------------------------
}

void  CTSDControlDlg::DrawImgList()
{
	int iImageNumber = aPictogramData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclibTmd.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclibTmd.GetItemCount() != 0)
		m_ListPiclibTmd.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		m_ListPiclibTmd.InsertItem(i, aPictogramData[i].sDescription, i);
	}

	//show the new thumbnails
	m_ListPiclibTmd.SetRedraw(TRUE);
}

void CTSDControlDlg::GetPictgmImgList()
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

	aPictogramData.Copy(pFrame->m_Globe.aPictogramData);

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
			log.Error("CTSDControlDlg::GetPictgmImgList()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageList.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CTSDControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");	//*YL*

	if (sType.Compare("Shrink") == 0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}

	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;		//*YL*
		sSelEquipID = sCommand;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		ClearAllStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);

		if ((nRes == 2) && (bOP == TRUE)) {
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

		ClearAllStatus();
		ShowCurrentStatus(GetCurrentStatus());

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);	// Leong HC - 20/01/04
		m_ViewGIS.EnableWindow(TRUE);
		return;
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearAllStatus();
		HideCurrentStatus(TRUE);

		EnableButton(TRUE && bOP);
		m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 3;

		ClearAllStatus();
		HideCurrentStatus(TRUE);

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(FALSE);	// Leong HC - 20/01/04
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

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
		DisableRadioBtn();
		SetCurIPStatus(true);
	}

	////////// version 6.37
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
		GetDlgItem(IDC_LIST_PICLIB_TMD)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_FLASH_MODE)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_GRAPHIC)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_BRIGHT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO3)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CDD_RES)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CDL_RES)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_APPLY)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CANCEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VMS_LIB)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VIEW_GIS)->ShowWindow(SW_HIDE);
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
CGlobeVar::ST_TSD CTSDControlDlg::GetCurrentStatus()
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));
	if (bAddEquipPPlan || (nApplyBehavior == 1))
	{
		// Do not update for New Status
	}
	else
	{
		stNewStatus = stCurStatus;
	}
	return stCurStatus;
}

int CTSDControlDlg::ShowCurrentStatus(CGlobeVar::ST_TSD stTid)
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str = stTid.Status;
	nTemp = atoi(str);
	if (nTemp>=0 && nTemp<5)			//*YL*
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[5];		//*YL*
	m_cOpeState.SetWindowText(m_sOpeState);

	m_CurIcon.SetWindowText(GetPctgmName(atoi(stTid.sGraphicCode)));

	int nFlashMode = stTid.iFlashMode ;
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_CurFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

	//if (stTid.iBrightness >= 0)								//*YL*
	if ((stTid.iBrightness >= 0) && (stTid.iBrightness <= 2))	//*YL*
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);

	HideCurrentStatus(FALSE);
	m_Default.EnableWindow(TRUE);

	int cdl_ack,cdd_ack;
	cdl_ack = stTid.cdl_ack;
	cdd_ack = stTid.cdd_ack;

	if (cdl_ack >= 0 && cdl_ack <= 99 )
		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);
	if(cdd_ack >= 0 && cdd_ack <= 99)
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);

	return nTemp;
}

void CTSDControlDlg::HideCurrentStatus(BOOL bHide)
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));
		m_CurIcon.SetWindowText(_T(""));
		m_CurFlash.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
	m_cOpeState.ShowWindow(iShow);
	m_CurIcon.ShowWindow(iShow);
	m_CurFlash.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);

	EnableButton(FALSE);
}

void CTSDControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	m_CurIcon.SetWindowText("");
	//m_CurIcon.SetWindowText(stTid.sGraphicCode);
	m_CurFlash.SetWindowText("");
	m_CurBright.SetWindowText("");

	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
	GetDlgItem(IDC_CDL_RES)->SetWindowText("");
}

void CTSDControlDlg::HideNewStatus(BOOL bHide)
{
//	m_cCDDRes.SetWindowText("");	//*YL*
//	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		//m_NewIcon.SetWindowText(_T(""));
		//m_NewBright.SetWindowText(_T(""));
	}
	else
		iShow = SW_SHOW;

	//m_NewIcon.ShowWindow(iShow);
	//m_NewFlash.ShowWindow(iShow);
	//m_NewBright.ShowWindow(iShow);
}

void CTSDControlDlg::ShowNewStatus(CGlobeVar::ST_TSD stTid)
{
	int	iShow = SW_SHOW;

	//m_NewIcon.SetWindowText(stTid.sGraphicCode);
	m_NewFlash.SetWindowText(pFrame->m_Globe.VMS_FlashMode[stTid.iFlashMode]);
	m_NewBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);

	HideNewStatus(FALSE);
}

void CTSDControlDlg::ClearAllStatus()
{
	stNewStatus.iFlashMode	= 0;
	stNewStatus.iBrightness	= -1;

	m_ListPiclibTmd.UnSelectAllItems();
	((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	UncheckRadioBtn();
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CTSDControlDlg::OnApply()
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), i(-1), nState(-1);
	IWErrorMsgDlg errorDlg;
	CEquipCtrlSubDlg *pDlg ;

	// Get Graphic code
	nSel = m_ListPiclibTmd.GetFirstSelectedItem();
	if (nSel >= 0)
	{
		//stNewStatus.sGraphicCode.Format("%d", nSel+1);					//*YL*
		stNewStatus.sGraphicCode.Format("%d", aPictogramData[nSel].rID);	//*YL*
	}
	else
	{
		stNewStatus.sGraphicCode = stCurStatus.sGraphicCode;
	}

	// default value is 0, no flashing
	if (m_bFlashingMode == TRUE)
	{
		stNewStatus.iFlashMode = 1;
	}
	else
	{
		stNewStatus.iFlashMode = 0;
	}

	stNewStatus.iBrightness = m_nBrightness;

	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);
		//EnableButton(FALSE);		//*YL*
		//HideNewStatus(TRUE);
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
			pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.Status);
			if (nState != 2)
			{
				errorDlg.m_sMsg = "Please check equipment operational status, some are not in operational mode!";
				errorDlg.DoModal();
				return;
			}
		}
		for (i= 0; i<nSize;i++)
		{
			pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}
		//HideNewStatus(TRUE);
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
	//m_nBrightness = -1;		//*YL*

	UpdateData(FALSE);
}

void CTSDControlDlg::OnCancel()
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	//m_NewIcon.SetWindowText(_T(""));
	//m_NewFlash.SetWindowText(_T(""));
	//m_NewBright.SetWindowText(_T(""));

	m_ListPiclibTmd.UnSelectAllItems();

	((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	UncheckRadioBtn();
	HideNewStatus(TRUE);
	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CTSDControlDlg::OnViewGis()
{
#define SEL_ALARM_ID	0
	if (pFrame->bSocketConnected)//if GIS is ready
	{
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
	else
		AfxMessageBox("GIS is not ready!");
}

void CTSDControlDlg::OnVmsLib()
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init","ST_TSD");
	if (vmsLibDlg.DoModal() == IDOK)
	{
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (stCurStatus.Status == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

		ShowNewStatus(vmsLibDlg.m_TSDLibDlg.stCurLibStatus);

		// Set New Status here
		stNewStatus.iFlashMode  = vmsLibDlg.m_TSDLibDlg.stCurLibStatus.iFlashMode;
		stNewStatus.sGraphicCode.Format("%d", vmsLibDlg.m_TSDLibDlg.stCurLibStatus.sGraphicCode);
		stNewStatus.iBrightness = vmsLibDlg.m_TSDLibDlg.stCurLibStatus.iBrightness;

		if (bBtnStatus)
			EnableButton(TRUE);
	}
}

void CTSDControlDlg::OnRadioBrightness()
{
	//if (bBtnStatus)			//*YL*
	//	EnableButton(TRUE);		//*YL*
}

void CTSDControlDlg::OnDefault()
{
	CString sMsg,sTemp, sTempFlash, sTempGraphicCode;
	int nPos(-1);
	m_nBrightness = -1;	//*YL*

	stNewStatus.iFlashMode = 0;
	stNewStatus.sGraphicCode = "0";

	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));

	sTemp = sMsg;
	nPos = sTemp.Find(",");
	sTempGraphicCode = sTemp.Left(nPos);
	stNewStatus.sGraphicCode = sTempGraphicCode;
	sTemp = sTemp.Right(sTemp.GetLength()- nPos -1);
	stNewStatus.iFlashMode = atoi(sTemp);
	m_bFlashingMode = stNewStatus.iFlashMode;

	((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(m_bFlashingMode);
	m_ListPiclibTmd.SelectItem(atoi(stNewStatus.sGraphicCode), FALSE);
	m_ListPiclibTmd.EnsureVisible(atoi(stNewStatus.sGraphicCode), TRUE); //*YL*
	UpdateData(FALSE);

//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CTSDControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nSel(-1);
	int nLen(-1);

	nSel = m_ListPiclibTmd.GetFirstSelectedItem();
	if (nSel > -1) {
		if (m_bFlashingMode == TRUE)
		{
			stNewStatus.iFlashMode = 1;
			//stNewStatus.sGraphicCode.Format("%d", nSel+1);					//*YL*
			stNewStatus.sGraphicCode.Format("%d", aPictogramData[nSel].rID);	//*YL*
			//sCommand1.Format("cdd%s, %d", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);	//*YL*
			sCommand1.Format("cdd%s,%d", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);		//*YL*
		}
		else
		{
			stNewStatus.iFlashMode = 0;
			//stNewStatus.sGraphicCode.Format("%d", nSel+1);					//*YL*
			stNewStatus.sGraphicCode.Format("%d", aPictogramData[nSel].rID);	//*YL*
			//sCommand1.Format("cdd%s, %d", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);	//*YL*
			sCommand1.Format("cdd%s,%d", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);		//*YL*
		}
	}
	else
	{
		sCommand1.Format("");
	}

	if (m_nBrightness >= 0)
	{
		sCommand2.Format("cdl%d",stNewStatus.iBrightness);
	}
	else
	{
		sCommand2 = "";
	}

	sMsgValue = sCommand1 + "|" + sCommand2;

	//////////////////////////////////////////////////////////////////////////
	//	condition 1: if no command is selected
	//////////////////////////////////////////////////////////////////////////
	nLen = sMsgValue.GetLength();
	if (nLen <= 1) // if only contains a pipe bar only
		return;

	//////////////////////////////////////////////////////////////////////////
	//	condition 2: for Inference, if the ope status is not equal to 2
	//////////////////////////////////////////////////////////////////////////
	if (GetCurIPStatus() == true)
	{
		if (atoi(GetCurrentStatus().Status) != 2)
		{
			AfxMessageBox("equipment ope status is not operational, cannot add this equipment to current IP or AP!");
			return;
		}
	}

	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	sSelEquipID = sEquipID;
	cmdList.ope_status = atoi(GetCurrentStatus().Status);
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CTSDControlDlg::SendEquipmentControl(CString sEquipID)
{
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
	CString sMsgValue;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl ;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	//do not check the messages are changed or not	//*YL*
	//if( (stNewStatus.iFlashMode == stCurStatus.iFlashMode) && (stNewStatus.sGraphicCode == stCurStatus.sGraphicCode))
	//{
	//	// New status equals to current, no need to send out command
	//	if (nApplyBehavior != 2)
	//		m_cCDDRes.SetWindowText("Not sent");	//*YL*
	//}
	//else
	//{
		sMsgValue.Format("%s,%d", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "ASI";
			tReply.sEqtID = sEquipID;
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);
		m_Default.EnableWindow(FALSE);
	//}

	Sleep(3);
	// brightness and adjustment mode
	// 0 automatic, 1 forced to day, 2 forced to night

	//if ( (stNewStatus.iBrightness != stCurStatus.iBrightness) && (stNewStatus.iBrightness !=-1))	//*YL*
	if (stNewStatus.iBrightness != -1)
	{
		sMsgValue.Format("%d", stNewStatus.iBrightness);
		emasRemoteCtrl.CtrlTypeCode = "cdl";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "ASI";
			tReply.sEqtID = sEquipID;
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);
		m_Default.EnableWindow(FALSE);
	}
	else {
		if (nApplyBehavior != 2)
			m_cCDLRes.SetWindowText("Not sent");
	}
}

void CTSDControlDlg::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);

		idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

//	sCtrlType = sReply.Left(3);
//	sCode = sReply.Mid(3);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("CDL") == 0)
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

void CTSDControlDlg::ShowEditView(bool bReadOnly)
{
	int		iValSelected;
	CString	strEqType, strEqValue;

	// Show Current Status, Hide some button controls
	ShowCurrentStatus(GetCurrentStatus());
	HideNewStatus(FALSE);
	m_ViewGIS.EnableWindow(TRUE);

	// Load in Selections
	strEqType	= sSelEquipCmd.Left(3);
	strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
	iValSelected= atoi(strEqValue);
	if (strEqType.Compare("cdd") == 0)
	{
		DecodeCDDCmd(strEqValue);
	}

	if (strEqType.Compare("cdl") == 0)
	{
		// brightness control
		DecodeCDLCmd(iValSelected);
	}
}

void CTSDControlDlg::DecodeCDDCmd(CString strEqValue)
{
	//  Flashing and graphic code
	CString sTemp = strEqValue;
	CString sGraphic, sFlash;
	int nPos;

	nPos = sTemp.Find(",");
	sGraphic = sTemp.Left(nPos);

	CString strPath;

	// Get Position of picture in list
	int	iCount, iTotalPic(0), iPicPosition(0);
	iTotalPic = aPictogramData.GetSize();
	for (iCount=0; iCount<iTotalPic; iCount++) {
		//PicId = aPictogramData[iCount].rID;
		//strPath = aPictogramData[iCount].sPath;

		if (aPictogramData[iCount].rID == atoi(sGraphic)) {
			iPicPosition = iCount;
			break;
		}
	}

	//m_ListPiclibTmd.SelectItem(atoi(sGraphic)-1,FALSE);
	m_ListPiclibTmd.SelectItem(iPicPosition, FALSE);
	sFlash = sTemp.Right(sTemp.GetLength()- nPos -1);

	stNewStatus.iFlashMode  = atoi(sFlash);
	stNewStatus.sGraphicCode = sGraphic;

	if (atoi(sFlash) == 1) { // flash true
		((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(1);
	}
	else {
		((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	}

	DisableRadioBtn();
	m_ListPiclibTmd.EnsureVisible(iPicPosition, TRUE); // Leong HC - 05/12
}

void CTSDControlDlg::DecodeCDLCmd(int iValSelected)
{
	switch(iValSelected) {
	case 0:
		((CButton*)GetDlgItem(IDC_RADIO1))->SetCheck(1);
		break;
	case 1:
		((CButton*)GetDlgItem(IDC_RADIO2))->SetCheck(1);
		break;
	case 2:
		((CButton*)GetDlgItem(IDC_RADIO3))->SetCheck(1);
		break;
	default:
		break;
	}
	m_ListPiclibTmd.UnSelectAllItems();
	((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	GetDlgItem(IDC_FLASH_MODE)->EnableWindow(FALSE);
	GetDlgItem(IDC_LIST_PICLIB_TMD)->EnableWindow(FALSE);
}

void CTSDControlDlg::OnClickListPiclibTmd(NMHDR* pNMHDR, LRESULT* pResult)
{
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (stCurStatus.Status == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

	*pResult = 0;
}
