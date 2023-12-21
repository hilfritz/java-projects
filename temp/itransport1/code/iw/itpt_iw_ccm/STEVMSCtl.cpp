
/*---------------------------WangDa created for WVT version-------------------------*/
#include "stdafx.h"
#include "iw.h"
#include "STEVMSCtl.h"

#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "GlobeVar.h"
#include "StringUtil.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


CSTEVMSCtl::CSTEVMSCtl(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CSTEVMSCtl::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTEVMSCtl)
	m_sOpeState = _T("");
	m_nBrightness = -1;
	m_iPage = 1;
	m_iNewPage = 1;
	//}}AFX_DATA_INIT
	nApplyBehavior = 0;
	bBtnStatus	= false;
	bGisEC	= false;
	bPPEdit	= false;
	bTagging = false;
	bDisableVMSLibButton = FALSE;

	sFlashingDesc[0] = "No Flashing";
	sFlashingDesc[1] = "Flashing";

	stBlankStatus.Eqt_Id = -1;
    stBlankStatus.Status = -1;
    stBlankStatus.Type = -1;
    stBlankStatus.iBrightness = -1;

    stBlankStatus.sLine1 = "";
    stBlankStatus.sLine2 = "";
    stBlankStatus.sLine3 = "";

	stBlankStatus.sGraphicCode = "0" ;
	stBlankStatus.iFlashMode = 0;
    stBlankStatus.sPage_Flag = "";

//	ClearCurStatus();
//	ClearNewStatus();
}

void CSTEVMSCtl::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTEVMSCtl)
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_DISP_RES, m_cDispRes);
	DDX_Control(pDX, IDC_DIM_RES, m_cDimRes);
	DDX_Control(pDX, IDC_NEW_ICON, m_NewIcon);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE3, m_CurLine3);
	DDX_Control(pDX, IDC_NEW_LINE1, m_NewLine1);
	DDX_Control(pDX, IDC_NEW_LINE2, m_NewLine2);
    DDX_Control(pDX, IDC_NEW_LINE3, m_NewLine3);
	DDX_Control(pDX, IDC_NEW_FLASH, m_NewFlash);
	DDX_Control(pDX, IDC_CUR_FLASH, m_CurFlash);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Text(pDX, IDC_EDIT_PAGE, m_iPage);
	DDV_MinMaxInt(pDX, m_iPage, 1, 10);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	DDX_Text(pDX, IDC_EDIT_NEW_PAGE, m_iNewPage);
	DDV_MinMaxInt(pDX, m_iNewPage, 1, 10);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CSTEVMSCtl, CVMSDialog)
	//{{AFX_MSG_MAP(CSTEVMSCtl)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_RADIO1, OnRadioBrightness)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_RADIO2, OnRadioBrightness)
	ON_WM_PAINT()
	ON_BN_CLICKED(IDC_RADIO3, OnRadioBrightness)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_WM_VSCROLL()
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CSTEVMSCtl::OnInitDialog()
{
	CDialog::OnInitDialog();

	int		iValSelected;
	CString	strEqType, strEqValue;

	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		m_VmsLib.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
	}
	// ----------- View Activated by PP Implementation --------------------- //
	else
	{
		// Show Current Status, Disable all button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

	//	EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		m_VmsLib.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(TRUE);

		// Load in Selections

		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-nPos-1);
		iValSelected= atoi(strEqValue);

		if (strEqType.Compare("SET_DIM_LVL") == 0)
		{
			DecodeDimCmd(iValSelected);
		}

		if (strEqType.Compare("DISP_AH_MSG") == 0)
		{
			 ShowStringStatus(GetStringStatus(strEqValue));
		}

		m_NewIcon.EnableWindow(FALSE);
		m_NewFlash.EnableWindow(FALSE);
		m_NewLine1.EnableWindow(FALSE);
		m_NewLine2.EnableWindow(FALSE);
		m_NewLine3.EnableWindow(FALSE);

		DisableRadioBtn();
	}
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		m_Apply.SetWindowText("Modify");
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);

		// Load in Selections
		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-nPos-1);
		iValSelected= atoi(strEqValue);

		if (strEqType.Compare("SET_DIM_LVL") == 0)
		{
			DecodeDimCmd(iValSelected);
			m_VmsLib.ShowWindow(SW_HIDE);
		}

		if (strEqType.Compare("DISP_AH_MSG") == 0) {
			 ShowStringStatus(GetStringStatus(strEqValue));

			m_VmsLib.ShowWindow(SW_SHOW);
			DisableRadioBtn();
			UpdateData(FALSE);
		}
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);
		if ((nRes == 0) && (bOP == TRUE) && (bTagging == false)) {
			bBtnStatus = true;
			//EnableButton_ST(TRUE);
			m_Apply.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);
		}
		else {
			bBtnStatus = false;
			//EnableButton_ST(FALSE);
			m_Apply.EnableWindow(FALSE);
			m_Cancel.EnableWindow(FALSE);
		}
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	CSpinButtonCtrl* pSpin =
		(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
	pSpin->SetRange(1, 10);
	pSpin->SetPos(m_iPage);

	CSpinButtonCtrl* pNewSpin =
		(CSpinButtonCtrl*) GetDlgItem(IDC_NEW_SPIN);
	pNewSpin->SetRange(1, 10);
	pNewSpin->SetPos(m_iNewPage);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CSTEVMSCtl::DoAction(CString sType, CString sCommand)
{
	bMutipleEqt = false;

	BOOL bOP =  m_FunctionControl.IsZoneMatched(WVT_ZONE);
	if (sType.Compare("Shrink") == 0)
	{
//		ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand;
//		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
		ClearCurrentStatus();
		ClearAllStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);

		if ((nRes == 0) && (bOP == TRUE) && (bTagging == false)) {
			bBtnStatus = true;
			m_Apply.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);
			//EnableButton_ST(TRUE);
		}
		else {
			bBtnStatus = false;
			m_Apply.EnableWindow(FALSE);
			m_Cancel.EnableWindow(FALSE);
			//EnableButton_ST(FALSE);
		}
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);

		if(IsEqtInMultiDefaultList(sCommand))
		{
			nApplyBehavior = 2;
			SetNewWVTDefaultEVMS(sCommand);
			HideNewStatus(FALSE);
		}
		else
			m_MultiDefault.clear();

		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 1;
		sSelEquipID = sCommand;
		ClearAllStatus();
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
		return;
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
	//	CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
		bMutipleEqt = true;

		ClearAllStatus();
		HideCurrentStatus(TRUE);

		//EnableButton_ST(TRUE && bOP);
		m_Apply.EnableWindow(TRUE && bOP);
		m_Cancel.EnableWindow(TRUE && bOP);
		m_VmsLib.EnableWindow(TRUE);
		//m_Default.EnableWindow(FALSE);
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
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		m_VmsLib.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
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

	if (sType.Compare("EquipmentStatus") == 0)
	{
		ParseCommand(sCommand);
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

	if (sType.CompareNoCase("HideNewStatus") == 0)
	{
		GetDlgItem(IDC_STATIC_NEW)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_NEW_PAGE)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_EDIT_NEW_PAGE)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_SPIN)->ShowWindow(SW_HIDE);

		GetDlgItem(IDC_STATIC_GRAPHIC_ICON_)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ICON)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE3)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE3)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_FLASHING)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_FLASH)->ShowWindow(SW_HIDE);

		GetDlgItem(IDC_DISP_RES)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DIM_RES)->ShowWindow(SW_HIDE);

		GetDlgItem(IDC_STATIC_BRIGHTNESS)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO3)->ShowWindow(SW_HIDE);

		GetDlgItem(IDC_APPLY)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CANCEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VMS_LIB)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VIEW_GIS)->ShowWindow(SW_HIDE);
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// -------------------------------------------------------------------------

void CSTEVMSCtl::GetCurrentPage(CGlobeVar::EVMS_ST stEVMS)
{
	try
	{
		CString sPage_flag,sFlash_mode,sPage_msg;
		
		sPage_flag = stEVMS.page_flag;
		sFlash_mode = stEVMS.flash_mode;
		sPage_msg = stEVMS.page_msg;
		
		CStringArray aPage_Flag,aFlash_mode,aPage_msg;
		CStringArray aMsg;
		CGlobeVar::EVMS_PAGE page;
		
		StringUtil::Split(sPage_flag,'/',aPage_Flag, false);
		StringUtil::Split(sFlash_mode,'/',aFlash_mode, false);
		StringUtil::Split(sPage_msg,'/',aPage_msg, false);
		
		if (aPage_Flag.GetSize() != aFlash_mode.GetSize() || aPage_Flag.GetSize() != aPage_msg.GetSize())
		{
			log.WarningFormat(
				"CSTEVMSCtl::GetCurrentPage",
				"Inconsistent token size. PageFlag - [%s] FlashMode - [%s] PageMsg - [%s]",
				sPage_flag,
				sFlash_mode,
				sPage_msg);
			return;
		}
		
		ClearCurStatus();
		
		for (int i=0; i< aPage_Flag.GetSize(); i++) {
			if (aPage_Flag.ElementAt(i) == "G") {
				page.sPage_Flag = "G";
				page.sLine1 ="";
				page.sLine2 ="";
				page.sLine3 ="";
				
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
				
				page.sGraphicCode = aMsg.ElementAt(0);
			} else if(aPage_Flag.ElementAt(i) == "T") {
				page.sPage_Flag = "T";
				page.sGraphicCode = "";
				
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
				
				int iSize = aMsg.GetSize();
				int j;
				for( j = iSize; j <4;  j++)  aMsg.Add("");
				
				page.sLine1 =aMsg.ElementAt(0);
				page.sLine2 =aMsg.ElementAt(1);
				page.sLine3 =aMsg.ElementAt(2);
			} else if(aPage_Flag.ElementAt(i) == "C") {
				page.sPage_Flag = "C";
				
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
				
				int iSize = aMsg.GetSize();
				int j;
				for( j = iSize; j <4;  j++)  aMsg.Add("");
				
				page.sGraphicCode = aMsg.ElementAt(0);
				page.sLine1 =aMsg.ElementAt(1);
				page.sLine2 =aMsg.ElementAt(2);
				page.sLine3 =aMsg.ElementAt(3);
			} else {
				page.sPage_Flag = "";
				page.sLine1 ="";
				page.sLine2 ="";
				page.sLine3 ="";
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				page.sGraphicCode = "";
			}
			
			aCurStatus.SetAt(i,page);
		}
	}
	catch (...)
	{
		log.InsertExceptionError("CSTEVMSCtl::GetCurrentPage()", "Exception occurs.");
		ShowErrorDialog("Failed retrieving equipment current message.");
	}
}

void CSTEVMSCtl::ShowErrorDialog(CString sItemText)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
	Dlg.m_sTitle = "Equipment Control";
	Dlg.DoModal();
}

CGlobeVar::EVMS_PAGE CSTEVMSCtl::GetCurrentStatus()
{
	//pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurEVMS));

    GetCurrentPage(stCurEVMS);

	if(aCurStatus.GetSize() > 0)  {
		CSpinButtonCtrl* pSpin =(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
		 m_iPage= 1;
         pSpin->SetPos(m_iPage);
		 stCurStatus = aCurStatus.ElementAt(0);
	}
     else
       	AfxMessageBox("No message data !");

	if (bAddEquipPPlan || (nApplyBehavior == 1))
	{
		// Do not update for New Status
	}
	else {
		stNewStatus = stCurStatus;
	}

	return stCurStatus;
}

int CSTEVMSCtl::ShowCurrentStatus(CGlobeVar::EVMS_PAGE   stPage)
{
	int		nTemp;
	CString str;
	str = stCurEVMS.alarm;
	nTemp = atoi(str);
	if (nTemp == 0)
		m_sOpeState = "Alarm off";
	else
		m_sOpeState = "Alarm on";

	m_cOpeState.SetWindowText(m_sOpeState);

	m_CurIcon.SetWindowText(GetPctgmName(atoi(stPage.sGraphicCode)));
	m_CurLine1.SetWindowText(stPage.sLine1);
	m_CurLine2.SetWindowText(stPage.sLine2);
    m_CurLine3.SetWindowText(stPage.sLine3);

	int nFlashMode = stPage.iFlashMode;
	if( nFlashMode>= 0 && nFlashMode < 2){
		m_CurFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

	int iBrightness;
    if (stCurEVMS.dim_mode == "A")
		iBrightness = 0;
	else {
       iBrightness = atol(stCurEVMS.dim_level);
	}

	if ((iBrightness >= 0) && (iBrightness <= 2))
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[iBrightness]);
	HideCurrentStatus(FALSE);
	if (stCurEVMS.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);
	return nTemp;
}

void CSTEVMSCtl::HideCurrentStatus(BOOL bHide)
{
	m_cDispRes.SetWindowText("");
	m_cDimRes.SetWindowText("");
	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));
		m_CurIcon.SetWindowText(_T(""));
		m_CurFlash.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
		m_CurLine1.SetWindowText(_T(""));
		m_CurLine2.SetWindowText(_T(""));
		m_CurLine3.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
	m_cOpeState.ShowWindow(iShow);
	m_CurIcon.ShowWindow(iShow);
	m_CurFlash.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);
	m_CurLine1.ShowWindow(iShow);
	m_CurLine2.ShowWindow(iShow);
	m_CurLine3.ShowWindow(iShow);
	m_Apply.EnableWindow(FALSE);
	m_Cancel.EnableWindow(FALSE);
}

void CSTEVMSCtl::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	m_CurIcon.SetWindowText("");
	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");

	m_CurLine3.SetWindowText("");

	m_CurFlash.SetWindowText("");
	m_CurBright.SetWindowText("");

	GetDlgItem(IDC_DISP_RES)->SetWindowText("");
	GetDlgItem(IDC_DIM_RES)->SetWindowText("");
}

void CSTEVMSCtl::HideNewStatus(BOOL bHide)
{
	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_NewIcon.SetWindowText(_T(""));
		m_NewFlash.SetWindowText(_T(""));
		m_NewLine1.SetWindowText(_T(""));
		m_NewLine2.SetWindowText(_T(""));
		m_NewLine3.SetWindowText(_T(""));
	}
	else {
		iShow = SW_SHOW;
	}

	m_NewIcon.ShowWindow(iShow);
	m_NewFlash.ShowWindow(iShow);
	m_NewLine1.ShowWindow(iShow);
	m_NewLine2.ShowWindow(iShow);
	m_NewLine3.ShowWindow(iShow);
}

void CSTEVMSCtl::GetNewPage(CGlobeVar::ST_T_EVMS stEVMS)
{
	CString sPage_flag,sFlash_mode,sPage_msg;

	sPage_flag = stEVMS.sPage_Flag;
    sFlash_mode = stEVMS.sFlash_Mode;
	sPage_msg = stEVMS.sPage_Msg;

	CStringArray aPage_Flag,aFlash_mode,aPage_msg;

	CStringArray aMsg;

	CGlobeVar::EVMS_PAGE page;

    StringUtil::Split(sPage_flag,'/',aPage_Flag, false);
    StringUtil::Split(sFlash_mode,'/',aFlash_mode, false);
	StringUtil::Split(sPage_msg,'/',aPage_msg, false);

	CSpinButtonCtrl* pSpin =
		(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
    pSpin->SetPos(1);

	ClearNewStatus();
	for (int i=0; i< aPage_Flag.GetSize(); i++) {
		if (aPage_Flag.ElementAt(i) == "G") {
             page.sPage_Flag = "G";
		   page.sLine1 ="";
           page.sLine2 ="";
           page.sLine3 ="";

           page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);

           page.sGraphicCode = aMsg.ElementAt(0);
		}
         else if(aPage_Flag.ElementAt(i) == "T") {
             page.sPage_Flag = "T";
			 page.sGraphicCode = "";

		   page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);

		   int iSize = aMsg.GetSize();
		   int j;
		   for( j = iSize; j <4;  j++)  aMsg.Add("");
		   page.sLine1 =aMsg.ElementAt(0);
           page.sLine2 =aMsg.ElementAt(1);
           page.sLine3 =aMsg.ElementAt(2);
		}else if(aPage_Flag.ElementAt(i) == "C") {
             page.sPage_Flag = "C";

		   page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
		   page.sGraphicCode = aMsg.ElementAt(0);
           page.sLine1 =aMsg.ElementAt(1);
           page.sLine2 =aMsg.ElementAt(2);
           page.sLine3 =aMsg.ElementAt(3);
		}
		 else {
			   page.sPage_Flag = "";
		   page.sLine1 ="";
           page.sLine2 ="";
           page.sLine3 ="";
           page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           page.sGraphicCode = "";
		 }

           aNewStatus.SetAt(i,page);
	}

	stNewEVMS.sPage_Flag = sPage_flag;
    stNewEVMS.sPage_Msg	= sPage_msg;
    stNewEVMS.sFlash_Mode = sFlash_mode;
}

void CSTEVMSCtl::ShowNewStatus(CGlobeVar::EVMS_PAGE   stPage)
{
	CIWErrorLog log;
	log.InsertLog(stPage.sLine1,stPage.sLine2,stPage.sLine3);
	CString sNoYes;

	int nFlashMode = stPage.iFlashMode;
	if( nFlashMode>= 0 && nFlashMode < 2){
		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}
	
 	m_NewLine1.SetWindowText(stPage.sLine1);
	m_NewLine2.SetWindowText(stPage.sLine2);
	m_NewLine3.SetWindowText(stPage.sLine3);
	
	m_NewIcon.SetWindowText(GetPctgmName(atoi(stPage.sGraphicCode)));

	HideNewStatus(FALSE);
}

void CSTEVMSCtl::ClearAllStatus()
{
	stNewStatus.sLine1 = _T("");
	stNewStatus.sLine2 = _T("");
	stNewStatus.sLine3 = _T("");
	stNewStatus.iBrightness = -1;

	stCurStatus = stNewStatus;

	UncheckRadioBtn();
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CSTEVMSCtl::OnApply()
{
	UpdateData(TRUE);

	int nSize(-1), nState(-1), i(-1);
	CString sTemp;
	IWErrorMsgDlg errorDlg;

	CEquipCtrlSubDlg *pDlg ;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl ;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;

	////////////////////////////////////////////////////////////////
	// 0 automatic, 1 forced to day, 2 forced to night

	stNewStatus.iBrightness = m_nBrightness;

	m_cDispRes.SetWindowText("");
	m_cDimRes.SetWindowText("");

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
		if(m_MultiDefault.size()==0)
		{
			pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
			nSize = pDlg->sSelIDArray.GetSize();
			for (i=0; i<nSize; i++)
			{
				pApp->pITSEquipCtrl->GetEquipStatus_ST(pDlg->sSelIDArray[i], (void *)(&stCurEVMS));
				
				nState = atoi(stCurEVMS.alarm);
				if (nState != 0)
				{
					errorDlg.nType = 1;
					errorDlg.m_sMsg = "Please check equipment operational status/alarm, some are not in operational mode!";
					errorDlg.DoModal();
					return;
				}
			}
			for (i=0; i<nSize; i++)
			{
				pApp->pITSEquipCtrl->GetEquipStatus_ST(pDlg->sSelIDArray[i], (void *)(&stCurEVMS));
				SendEquipmentControl(pDlg->sSelIDArray[i]);
			}
		}
		else
		{
			FailedEqt.clear();
			SendMultiEquipmentControl();
		}
		break;
	case 3:
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		nSize = pDlg->sSelIDArray.GetSize();

		for (i=0; i<nSize; i++)
		{
			AddToCmdList(pDlg->sSelIDArray[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;
	default:
		break;
	}
	//m_nBrightness = -1;
	UpdateData(FALSE);
}

void CSTEVMSCtl::OnCancel()
{
	m_cDispRes.SetWindowText("");
	m_cDimRes.SetWindowText("");

	ClearNewStatus();

	UncheckRadioBtn();
	HideNewStatus(TRUE);
}

void CSTEVMSCtl::OnViewGis()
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("WVT",stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");	
}

void CSTEVMSCtl::OnVmsLib()
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", "ST_EVMS");

	if (vmsLibDlg.DoModal() == IDOK)
	{
//-------------------------------------------------------

	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

        stNewEVMS = vmsLibDlg.m_STEVMSLibDlg.stCurLibVMS;
		GetNewPage(stNewEVMS);
		if(aNewStatus.GetSize() > 0)  {
			CSpinButtonCtrl* pSpin =(CSpinButtonCtrl*) GetDlgItem(IDC_NEW_SPIN);
			m_iNewPage= 1;
            pSpin->SetPos(m_iNewPage);
		    stNewStatus = aNewStatus.ElementAt(0);
		}

		ShowNewStatus(stNewStatus);

		//Set New Status here

		if (bBtnStatus){
			m_Apply.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);
		}
			//EnableButton_ST(TRUE);
	}
}

void CSTEVMSCtl::OnRadioBrightness()
{
	if (((CButton*)GetDlgItem(IDC_RADIO1))->GetCheck())
	{
		m_nBrightness = 0;
	}
	else if (((CButton*)GetDlgItem(IDC_RADIO2))->GetCheck())
	{
		m_nBrightness = 1;
	}
	else if (((CButton*)GetDlgItem(IDC_RADIO3))->GetCheck())
	{
		m_nBrightness = 2;
	}
	else
		m_nBrightness = -1;
	
	
	if(nApplyBehavior == 2)
	{
		std::vector<WVTEVMSMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(sSelEquipID == it->eqtid)
			{
				it->wvtevmsstatus.iBrightness = m_nBrightness;
				break;
			}
		}
	}
}

void CSTEVMSCtl::OnDefault()
{
// 	CString sMsg;
// 
// 	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));
// 
//     ShowStringStatus(GetStringStatus(sMsg));

	CString sMsg;

	if(!bMutipleEqt){
		pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));		
		ShowStringStatus(GetStringStatus(sMsg));
	}
	else
	{
		m_MultiDefault.clear();
		std::vector<CString> vTemp;
		CEquipCtrlSubDlg *pDlg ;
		
		CString m_sMsg = _T("Are you sure to implement multiple default VMS?");
		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
			int nSize = pDlg->sSelIDArray.GetSize();
			WVTEVMSMultiDefault stTemp;
			
			for (int i=0; i<nSize; i++)
			{
				try{
					pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(pDlg->sSelIDArray[i], (void *) (&sMsg));
					stTemp.eqtid = pDlg->sSelIDArray[i];
					stTemp.wvtevmsstatus = GetStringStatus(sMsg);
					stTemp.wvtevms = stNewEVMS;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CSTEVMSCtl::OnDefault", "Error occurred");
				}
				
			}
			
		}
	}

	HideNewStatus(FALSE);
	if (bBtnStatus){
		m_Apply.EnableWindow(TRUE);
		m_Cancel.EnableWindow(TRUE);
		}

//-------------------------------------------------------

	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------
}

void CSTEVMSCtl::SetNewWVTDefaultEVMS(CString EquipmentID)
{
	if(nApplyBehavior == 2)
	{
		std::vector<WVTEVMSMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(EquipmentID == it->eqtid)
			{
				ShowStringStatus(it->wvtevmsstatus);
				break;
			}
		}
	}
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CSTEVMSCtl::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue, sMsgOut;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);

	if (stNewStatus.iBrightness >= 0)
		sCommand1.Format("SET_DIM_LVL~%d", stNewStatus.iBrightness);
	else
		sCommand1 = "";

	// State of line message window box determine if
	// an empty message or no message selection is chosen
	if (m_NewLine1.IsWindowVisible() == TRUE) {
		sMsgOut = stNewEVMS.sPage_Flag + "," + stNewEVMS.sPage_Msg + "," +  stNewEVMS.sFlash_Mode;
		sCommand2.Format("DISP_AH_MSG~%s", sMsgOut);
	}
	else {
		sCommand2 = "";
	}

	 if (!sCommand1.IsEmpty() && !sCommand1.IsEmpty())
	   sMsgValue = sCommand1 + "^" + sCommand2;

	if (!sCommand1.IsEmpty() && sCommand2.IsEmpty())
	   sMsgValue = sCommand1 ;

	 if (sCommand1.IsEmpty() && !sCommand2.IsEmpty())
	   sMsgValue = sCommand2;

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
		if (atoi(GetCurrentStatus().Status) != 0)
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

void CSTEVMSCtl::SendEquipmentControl(CString sEquipID)
{
	m_Apply.EnableWindow(TRUE);
	m_Cancel.EnableWindow(TRUE);
	//EnableButton_ST(TRUE);

	if (pFrame->bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "ST system link error, cannot send the remote control command!";    //WangDa modified for WVT version
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue, sCommand1, sCommand2;
	CString sTemp;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	if (stNewStatus.iBrightness != -1)
	{
		//  control, adjust the brightness
		sMsgValue.Format("%d", stNewStatus.iBrightness);
		emasRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "EVMS";				
			tReply.sEqtID = sEquipID;
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}

		BOOL ret = pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl);

		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
		m_VmsLib.EnableWindow(FALSE);
	}
	else {
		if (nApplyBehavior != 2)
			m_cDimRes.SetWindowText("Not sent");
	}

	Sleep(3);

	if (m_NewLine1.IsWindowVisible() == FALSE)
	{
		if (nApplyBehavior != 2)
			m_cDispRes.SetWindowText("Not sent");
		return;
	}

	sMsgValue = stNewEVMS.sPage_Flag + "," + stNewEVMS.sPage_Msg + "," +  stNewEVMS.sFlash_Mode;
	emasRemoteCtrl.CtrlTypeCode = "DISP_AH_MSG";
	emasRemoteCtrl.NewValue = sMsgValue;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

	if (nApplyBehavior != 2) {
		tReply.sCommandID	= emasRemoteCtrl.CmdID;
		tReply.sControlType	= emasRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName	= "EVMS";
		tReply.sEqtID		= sEquipID;
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}

	BOOL ret = pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl);

	//EnableButton_ST(FALSE);
	m_Apply.EnableWindow(FALSE);
	m_Cancel.EnableWindow(FALSE);
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
}

void CSTEVMSCtl::SendMultiEquipmentControl()
{
	CString sMsg;
	log.Message("CSTEVMSCtl::SendMultiEquipmentControl() starts", "");

	EnableButton(TRUE);

	if (pFrame->bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "ST system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue, sCommand1, sCommand2;
	CString sTemp;
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	std::vector<WVTEVMSMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = it->eqtid;

		if (it->wvtevmsstatus.iBrightness != -1)	//*YL*
		{
			sMsgValue.Format("%d", it->wvtevmsstatus.iBrightness);
			emasRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
			emasRemoteCtrl.NewValue = sMsgValue;
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if(!pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl))
			{
				log.Message("CSTEVMSCtl::SendMultiEquipmentControl() failed", it->eqtid);
				FailedEqt.push_back(it->eqtid);
			}
			EnableButton(FALSE);
		}

		sMsgValue = it->wvtevms.sPage_Flag + "," + it->wvtevms.sPage_Msg + "," +  it->wvtevms.sFlash_Mode;
		emasRemoteCtrl.CtrlTypeCode = "DISP_AH_MSG";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if(!pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl))
		{
			log.Message("CSTEVMSCtl::SendMultiEquipmentControl() failed", it->eqtid);
			
			//Store new equipid into vector FailedEqt
			std::vector<CString>::iterator tIt;
			bool tExist = false;
			
			for(tIt = FailedEqt.begin(); tIt != FailedEqt.end(); ++ tIt)
			{
				if(it->eqtid.Compare(*tIt) == 0)
					tExist = true;
			}
			
			if(!tExist)
				FailedEqt.push_back(it->eqtid);
		}

		EnableButton(FALSE);
	}

	//Pop up dialog to inform the result to user
	if(FailedEqt.size()==0)
	{
		sMsg.Format("The default VMS of %d selected equipments have been implemented successfully", m_MultiDefault.size());
		AfxMessageBox(sMsg, MB_ICONINFORMATION|MB_OK);
	}
	else
	{
		//sMsg.Format("The default VMS of %d selected equipments haven't been implemented successfully\n", FailedEqt.size());
		sMsg.Format("Failed to implement default VMS for equipment (total %d):\n", FailedEqt.size());
		std::vector<CString>::iterator it;
		for(it = FailedEqt.begin(); it != FailedEqt.end(); ++ it)
		{
			sMsg+=*it;
			sMsg+=_T("\n");
		}
		log.Message("CSTEVMSCtl::SendMultiEquipmentControl()", sMsg);
		AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
	}
}

void CSTEVMSCtl::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx;

	idx		= sReply.Find('|');
	sEqtID	= sReply.Left(idx);
	sReply	= sReply.Mid(idx + 1);

	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("DISP_AH_MSG") == 0)
			m_cDispRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("SET_DIM_LVL") == 0)
			m_cDimRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;

	m_cDispRes.GetWindowText(str1);
	m_cDimRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		DelayAwhile();  // version 6.40
		//EnableButton_ST(TRUE);
		m_Apply.EnableWindow(TRUE);
		m_Cancel.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_VmsLib.EnableWindow(TRUE);
	}
}

CString CSTEVMSCtl::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";

	int i, iSize = pFrame->m_Globe.aSTPicEVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == pFrame->m_Globe.aSTPicEVMSData[i].rID)
		{
			sResult = pFrame->m_Globe.aSTPicEVMSData[i].sPath;
			break;
		}
	}
	return sResult;
}
//*YL*--------------------------------------------------------

void CSTEVMSCtl::ParseCommand(CString sCommand)
{
	CString sTemp, sLine1,sLine2,sSubCmd;
	sSubCmd = sCommand.Right(4);
	sCommand = sCommand.Left(sCommand.GetLength()-4);
	int nPos= sCommand.Find("|");

	if (nPos < 0)
	{
		return;
	}

	//position of the ICON
	sTemp =sCommand.Left(nPos);
	int nVal = atoi(sTemp);

	sTemp = sCommand.Right(sCommand.GetLength()-(nPos+1));
	nPos = sTemp.Find(",");

	if (nPos < 0)
	{
		return;
	}

	sLine1 = sTemp.Left(nPos);
	sLine2 = sTemp.Right(sTemp.GetLength()-(nPos+1));

	nPos = sLine1.Find("/");

	if (nPos<0)
	{
		//means no alternative msg
		stCurStatus.sLine1 = sLine1;
	//	stCurStatus.sLine1a=_T("");
	}

	else
	{
		stCurStatus.sLine1 = sLine1.Left(nPos);
	//	stCurStatus.sLine1a=sLine1.Right(sLine1.GetLength()-(nPos+1));
	}

	nPos = sLine2.Find("/");

	if (nPos<0)
	{
		//means no alternative msg
		stCurStatus.sLine2 = sLine2;
//		stCurStatus.sLine2a=_T("");
	}

	else
	{
		stCurStatus.sLine2 = sLine2.Left(nPos);
//		stCurStatus.sLine2a=sLine2.Right(sLine2.GetLength()-(nPos+1));
	}

	stCurStatus.sGraphicCode= pFrame->m_Globe.aSTPicEVMSData[nVal].sPath;

	sSubCmd = sSubCmd.Right(3);
	nPos = sSubCmd.Find("|");
	sTemp = sSubCmd.Left(nPos);
	stCurStatus.iFlashMode=atoi(sTemp);

	sTemp = sSubCmd.Right(sSubCmd.GetLength()-(nPos+1));
	stCurStatus.iBrightness=atoi(sTemp);
	ShowCurrentStatus(stCurStatus);
}

void CSTEVMSCtl::DecodeDimCmd(int iValSelected)
{
	switch (iValSelected)
	{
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

	m_NewIcon.ShowWindow(SW_HIDE);
	m_NewFlash.ShowWindow(SW_HIDE);
	m_NewLine1.ShowWindow(SW_HIDE);
	m_NewLine2.ShowWindow(SW_HIDE);
	m_NewLine3.ShowWindow(SW_HIDE);
}

void CSTEVMSCtl::OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar)
{
    if (nSBCode == SB_ENDSCROLL) {
        return; // Reject spurious messages
    }
    // Process scroll messages from IDC_SPIN1 only
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN) {
		if (m_CurLine1.IsWindowVisible() == FALSE) return ;

        CString strValue;
        strValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
                                       ->SetWindowText(strValue);
		if (aCurStatus.GetSize() >= nPos) {
		   stCurStatus = aCurStatus.ElementAt(nPos-1);
		   ShowCurrentStatus(stCurStatus);
		}
		else
           AfxMessageBox("No data of this page !");
    }

    if (pScrollBar->GetDlgCtrlID() == IDC_NEW_SPIN) {
		if (m_NewLine1.IsWindowVisible() == FALSE) return ;

        CString strNewValue;
        strNewValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
                                       ->SetWindowText(strNewValue);
		if (aNewStatus.GetSize() >= nPos) {
		   stNewStatus = aNewStatus.ElementAt(nPos-1);
		   ShowNewStatus(stNewStatus);
		}
		else
           AfxMessageBox("No data of this page !");
    }
}

CGlobeVar::EVMS_PAGE CSTEVMSCtl::GetStringStatus(CString stVMS)
{
	GetStringPage(stVMS);

    if(aNewStatus.GetSize() > 0) {
	   stNewStatus = aNewStatus.ElementAt(0);
       m_iPage =1 ;
	   CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
		pSpin->SetPos(m_iPage);
	   }
     else
       	AfxMessageBox("No message data !");
	return stNewStatus;
}

void CSTEVMSCtl::GetStringPage(CString stVMS)
{
    int i, iPos;
	CString sPage_flag,sFlash_mode,sPage_msg;

	CString sMsg;

	iPos = stVMS.Find(',');
	if(iPos != -1) {
		sPage_flag = stVMS.Left(iPos);
	    stVMS.Delete(0,iPos+1);
    }

	iPos = stVMS.Find(',');
	if(iPos != -1) {
		sPage_msg = stVMS.Left(iPos);
		stVMS.Delete(0,iPos+1);
	    sFlash_mode = stVMS;
    }

	CStringArray aPage_Flag,aFlash_mode,aPage_msg;

	CStringArray aMsg;

	CGlobeVar::EVMS_PAGE page;

    StringUtil::Split(sPage_flag,'/',aPage_Flag, false);
    StringUtil::Split(sFlash_mode,'/',aFlash_mode, false);
	StringUtil::Split(sPage_msg,'/',aPage_msg, false);

	ClearNewStatus();

	for (i=0; i< aPage_Flag.GetSize(); i++) {
		if (aPage_Flag.ElementAt(i) == "G") {
		   page.sPage_Flag = "G";
		   page.sLine1 ="";
           page.sLine2 ="";
           page.sLine3 ="";

           page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);

           page.sGraphicCode = aMsg.ElementAt(0);
		}
         else if(aPage_Flag.ElementAt(i) == "T") {
             page.sPage_Flag = "T";
			 page.sGraphicCode = "";

		   page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);

		   int iSize = aMsg.GetSize();
		   int j;
		   for( j = iSize; j <4;  j++)  aMsg.Add("");

           page.sLine1 =aMsg.ElementAt(0);
           page.sLine2 =aMsg.ElementAt(1);
           page.sLine3 =aMsg.ElementAt(2);
		}   else if(aPage_Flag.ElementAt(i) == "C") {
             page.sPage_Flag = "C";

		   page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);

		   page.sGraphicCode = aMsg.ElementAt(0);
           page.sLine1 =aMsg.ElementAt(1);
           page.sLine2 =aMsg.ElementAt(2);
           page.sLine3 =aMsg.ElementAt(3);
		}
		 else {
			   page.sPage_Flag = "";
		   page.sLine1 ="";
           page.sLine2 ="";
           page.sLine3 ="";
           page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
           page.sGraphicCode = "";
		 }

           aNewStatus.SetAt(i,page);
	}

	stNewEVMS.sPage_Flag = sPage_flag;
    stNewEVMS.sPage_Msg	= sPage_msg;
    stNewEVMS.sFlash_Mode = sFlash_mode;
}

void CSTEVMSCtl::ShowStringStatus(CGlobeVar::EVMS_PAGE stPage)
{
		CString sNoYes;

	int nFlashMode = stPage.iFlashMode;
	if( nFlashMode>= 0 && nFlashMode < 2){
		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

 	m_NewLine1.SetWindowText(stPage.sLine1);
	m_NewLine2.SetWindowText(stPage.sLine2);
	m_NewLine3.SetWindowText(stPage.sLine3);

	m_NewIcon.SetWindowText(GetPctgmName(atoi(stPage.sGraphicCode)));

	if(stPage.iBrightness == 0)
		((CButton*)GetDlgItem(IDC_RADIO1))->SetCheck(1);
	if(stPage.iBrightness == 1)
		((CButton*)GetDlgItem(IDC_RADIO2))->SetCheck(1);
	if(stPage.iBrightness == 2)
		((CButton*)GetDlgItem(IDC_RADIO3))->SetCheck(1);

	HideNewStatus(FALSE);
}

void CSTEVMSCtl::ClearCurStatus()
{
	int i;

	aCurStatus.RemoveAll();

	stCurStatus = stBlankStatus;

	for (i =0 ; i<EVMS_MAX_PAGE; i++)  {
		aCurStatus.Add(stCurStatus);
    }

	ShowCurrentStatus(stCurStatus);
}

void CSTEVMSCtl::ClearNewStatus()
{
	int i;

	aNewStatus.RemoveAll();

	stNewStatus = stBlankStatus;

	for (i =0 ; i<EVMS_MAX_PAGE; i++)  {
		aNewStatus.Add(stNewStatus);
    }

	stNewEVMS.sPage_Flag = "/////////";
    stNewEVMS.sPage_Msg	= "/////////";
    stNewEVMS.sFlash_Mode = "/////////";

	ShowNewStatus(stNewStatus);
}

bool CSTEVMSCtl::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<WVTEVMSMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
			{
				return true;
			}
		}
		
		return false;
	}
}
