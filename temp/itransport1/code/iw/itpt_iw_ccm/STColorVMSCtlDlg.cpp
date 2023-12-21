// STColorVMSCtlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STColorVMSCtlDlg.h"
#include "VmsUtil.h"
#include "EquipCtrlSubDlg.h"
#include "EquipmentControlUtil.h"
#include "MiscHandling.h"
#include "MainFrm.h"
#include "EquipIdParser.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSCtlDlg dialog
static const int TIMER_REFRESH_CURRENT_STATUS = 0;

const CString MSG_CTL_TYPE_CODE = "DISP_AH_MSG";
const CString DIM_CTL_TYPE_CODE = "SET_DIM_LVL";

CONST long ST_COLOR_AVMS_THREE_LINES_TEMPLATE = 11001;
CONST long ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE = 11002;
CONST long ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE = 11003;
CONST long ST_COLOR_EVMS_THREE_LINES_TEMPLATE = 11004;
CONST long ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE = 11005;

CONST CString ST_COLOR_BLANK_TEXT = "^^``^``";

CSTColorVMSCtlDlg::CSTColorVMSCtlDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CSTColorVMSCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTColorVMSCtlDlg)
	m_sOpeState = _T("");
	m_nBrightness = -1;
	m_iCurPage = 1;
	m_iNewPage = 1;
	//}}AFX_DATA_INIT

	m_PPBrightness = "";
	m_EquipId = "";
	sMode = "";
	m_mode = 1;
	nApplyBehavior = SINGLE_SELECT_NOPP;
	m_AVMSDefaultColor = "white";
	m_EVMSDefaultColor = "white";
	
	stBlankStatus.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;

    stBlankStatus.sLine1 = "";
    stBlankStatus.sLine2 = "";
    stBlankStatus.sLine3 = "";
	
	stBlankStatus.sLineColor1 = "";
	stBlankStatus.sLineColor2 = "";
	stBlankStatus.sLineColor3 = "";
}

CSTColorVMSCtlDlg::~CSTColorVMSCtlDlg()
{
	KillTimer(TIMER_REFRESH_CURRENT_STATUS);
}

void CSTColorVMSCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTColorVMSCtlDlg)
	DDX_Control(pDX, IDC_OPE_STATUS, m_cOpeState);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_brightnessLabelCur);
	DDX_Control(pDX, IDC_CURR_LFLASH, m_flashLabelCur);
	DDX_Control(pDX, IDC_VMSVIEWER_TL, m_vmsCtrlCur);
	DDX_Control(pDX, IDC_NEW_DIMMD_COMBO, m_newBrightness);
	DDX_Control(pDX, IDC_NEW_FLASH, m_flashLabelNew);
	DDX_Control(pDX, IDC_VMSVIEWER_BL, m_vmsCtrlNew);
	DDX_Control(pDX, IDC_CDD_RES, m_cddCtlStatus);
	DDX_Control(pDX, IDC_CDL_RES, m_cdlCtlStatus);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGis);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	DDX_Control(pDX, IDC_VMS_LIB, m_Lib);
	DDX_Text(pDX, IDC_EDIT_PAGE, m_iCurPage);
	DDX_Text(pDX, IDC_EDIT_PAGE_NEW, m_iNewPage);
	DDX_Control(pDX, IDC_SPIN_ST_VMS,m_spin);
	DDX_Control(pDX, IDC_SPIN_ST_VMS_NEW,m_spinNew);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTColorVMSCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CSTColorVMSCtlDlg)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_WM_VSCROLL()
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_WM_TIMER()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSCtlDlg message handlers

BOOL CSTColorVMSCtlDlg::OnInitDialog()
{
	try
	{
		CDialog::OnInitDialog();
		//SetTimer(TIMER_REFRESH_CURRENT_STATUS, 2000, NULL);
		InitDimCtrl();
		//InitPalette("");

		m_spin.SetRange(1, 10);
		m_spin.SetPos(m_iCurPage);
		
		m_spinNew.SetRange(1, 10);
		m_spinNew.SetPos(m_iNewPage);

		InitDialog();
		//GetDefaultVMSColor();

		SetTimer(TIMER_REFRESH_CURRENT_STATUS, 10000, NULL);

		return TRUE;  // return TRUE unless you set the focus to a control
		// EXCEPTION: OCX Property Pages should return FALSE
	}
	catch (...)
	{
		log.Error("STColorVMSControlDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CSTColorVMSCtlDlg::DoAction(CString sType, CString sCommand)
{
	CString sMsg;
	sMsg.Format("start. Type - [%s], Command - [%s]", sType, sCommand);
	
	log.Trace("STColorVMSControlDlg::DoAction", sMsg);

	try
	{
		if (sType == "GIS_EC") {
			m_EquipId = sCommand;
			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

			if (m_EquipId.Find("AVMS") != -1)
			{
				InitPalette(m_AVMSDefaultColor);
			} else {
				InitPalette(m_EVMSDefaultColor);
			}

			nApplyBehavior = SINGLE_SELECT_FROM_GIS;
		}

		if (sType == "EquipSingleSelection") {
			//clear new status
			//m_stNewSTColorVms.Reset();
			m_cddCtlStatus.SetWindowText("");
			m_cdlCtlStatus.SetWindowText("");
			//ShowNewStatus();
			
			EnableButtons(TRUE);
			
			m_EquipId = sCommand;
			GetDefaultVMSColor();

			if (m_EquipId.Find("AVMS") != -1)
			{
				InitPalette(m_AVMSDefaultColor);
			} else {
				InitPalette(m_EVMSDefaultColor);
			}

			CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
			if (GetCurrentStatus()) {
				ShowCurrentStatus();
				//Update GIS when click the equipment id
				pApp->pMiscHandling->UpdateEqtInfoGIS(m_EquipId,"SGT_Channel");

				CString sMsg;
				sMsg.Format("Send Socket message to update %s on GIS", m_EquipId);
				log.Message("STColorVMSControlDlg::DoAction", sMsg);
			}
			else {
				ShowCurrentNoStatus();
			}
			
			if (bAddEquipPPlan) {
				nApplyBehavior = SINGLE_SELECT_PP;
				m_Apply.SetWindowText("Add");
			}
			else {
				CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
				nApplyBehavior = SINGLE_SELECT_NOPP;
				m_Apply.SetWindowText("Apply");
			}
			
			EnableButtons(TRUE);
		}

		if (sType == "PPViewEdit") {
			int nPos = sCommand.Find("|");
			m_EquipId = sCommand.Left(nPos);
			GetDefaultVMSColor();

			if (m_EquipId.Find("AVMS") != -1)
			{
				InitPalette(m_AVMSDefaultColor);
			} else {
				InitPalette(m_EVMSDefaultColor);
			}
			
			CEquipCtrlSubDlg::ppCmdList.RemoveAll();
			CString cmdType = "";
			ParsePPViewEditCommand(sCommand, cmdType);
			
			if (cmdType == MSG_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_EDIT_PP_MSG;
			}
			else if (cmdType == DIM_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_EDIT_PP_DIM;
			}
		}
		
		if (sType == "ImplementViewOnly") {
			int nPos = sCommand.Find("|");
			m_EquipId = sCommand.Left(nPos);
			GetDefaultVMSColor();

			if (m_EquipId.Find("AVMS") != -1)
			{
				InitPalette(m_AVMSDefaultColor);
			} else {
				InitPalette(m_EVMSDefaultColor);
			}
			
			CEquipCtrlSubDlg::ppCmdList.RemoveAll();
			CString cmdType = "";
			ParsePPViewEditCommand(sCommand, cmdType);
			
			if (cmdType == MSG_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_PP_MSG_ONLY;
			}
			else if (cmdType == DIM_CTL_TYPE_CODE) {
				nApplyBehavior = VIEW_PP_DIM_ONLY;
			}
		}
		
		if (sType == "Command Reply")
		{
			DisplayResult(sCommand);
		}
		
		if (sType == "EquipNoSelection")
		{
			m_EquipId = "";
			EnableButtons(FALSE);

			if (sCommand == "selection")
				m_mode = VMSLIB_SELECTION;
			else 
				m_mode = VMSLIB_CONFIGURATION;
				
			ResetVMS();
		}
		
		if (sType == "HideNewStatus")
		{
			m_newBrightness.ShowWindow(FALSE);
			m_cddCtlStatus.ShowWindow(FALSE);
			m_cdlCtlStatus.ShowWindow(FALSE);
			ShowWindowBL(FALSE);
			ShowButtons(FALSE);
		}

	}
	catch (...)
	{
		log.Error("STColorVMSControlDlg::DoAction", "Error occurred");
	}
}

void CSTColorVMSCtlDlg::GetDefaultVMSColor() {
	::CORBA::String_var	colorRefVMS;
	
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	if (m_EquipId.Find("AVMS") != -1)
	{
		if (pCorbaClient->Get_ST_Default_AVMS_Color(colorRefVMS) == TRUE)
		{
			m_AVMSDefaultColor = colorRefVMS;
		} else {
			log.Error("CSTColorVMSLibDlg::GetDefaultVMSColor", "Failed to get default AVMS color code");
		}

		stBlankStatus.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
		stBlankStatus.Eqt_Id = m_EquipId;
	} else {
		if (pCorbaClient->Get_ST_Default_EVMS_Color(colorRefVMS) == TRUE)
		{
			m_EVMSDefaultColor = colorRefVMS;
		} else {
			log.Error("CSTColorVMSLibDlg::GetDefaultVMSColor", "Failed to get default EVMS color code");
		}

		stBlankStatus.iTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
		stBlankStatus.Eqt_Id = m_EquipId;
	}
}

void CSTColorVMSCtlDlg::ResetVMS()
{
	sMode = "Init";
	ShowWindowTL(TRUE);
	ShowWindowBL(TRUE);

	ResetCurrentVms();
	ResetProposedVms();
}

void CSTColorVMSCtlDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_flashLabelCur.EnableWindow(bEnable);
	m_vmsCtrlCur.EnableWindow(bEnable);
}

void CSTColorVMSCtlDlg::EnableProposedPanel(BOOL bEnable)
{
	m_flashLabelNew.EnableWindow(bEnable);
	m_vmsCtrlNew.EnableWindow(bEnable);
}

void CSTColorVMSCtlDlg::ResetCurrentVms()
{
	CString encodeStr = vms::toString(stBlankStatus);

	if (encodeStr != "")
	{
		SetCurrentPanel(encodeStr);
	}

	EnableCurrentPanel(FALSE);
}

void CSTColorVMSCtlDlg::ResetProposedVms()
{
	CString encodeStr = vms::toString(stBlankStatus);

	if (encodeStr != "")
	{
		SetProposedPanel(encodeStr);
	}
	
	EnableProposedPanel(FALSE);
}

void CSTColorVMSCtlDlg::ParsePPViewEditCommand(CString  sCommand, CString& cmdType)
{
	log.MessageFormat(
		"STColorVMSControlDlg::ParsePPViewEditCommand",
		"sCommand - [%s], cmdType - [%s]",
		sCommand,
		cmdType);

	int nPos = sCommand.Find("~");
	CString header = sCommand.Left(nPos);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);
	
	nPos = header.Find("|");
	m_EquipId = header.Left(nPos);
	cmdType = header.Right(header.GetLength()-nPos-1);

	char delimiter = getSTColorVMSDimDelimiter();

	if (cmdType.CompareNoCase(MSG_CTL_TYPE_CODE) == 0)
	{
		CString sPage_flag,sFlash_mode,sPage_msg;
		CGlobeVar::ST_T_COLORVMS statusPP;

		int iPos = sCommand.Find(delimiter);
		if(iPos != -1) {
			sPage_flag = sCommand.Left(iPos);
			sCommand = sCommand.Right(sCommand.GetLength()-iPos-1);
		}

		iPos = sCommand.Find(delimiter);
		if(iPos != -1) {
			sPage_msg = sCommand.Left(iPos);
			sCommand = sCommand.Right(sCommand.GetLength()-iPos-1);
		}

		sFlash_mode = sCommand;

		statusPP.sPage_Flag = sPage_flag;
		statusPP.sPage_Msg = sPage_msg;
		statusPP.sFlash_Mode = sFlash_mode;

		log.MessageFormat(
			"STColorVMSControlDlg::ParsePPViewEditCommand",
			"sPage_Flag - [%s], sPage_Msg - [%s], sFlash_Mode - [%s]",
			sPage_flag,
			sPage_msg,
			sFlash_mode);

		GetNewPage(statusPP);
		
	} else if (cmdType.CompareNoCase(DIM_CTL_TYPE_CODE) == 0) {
		m_PPBrightness = sCommand;
	}
}

void CSTColorVMSCtlDlg::DisplayResult( CString sCommand)
{
	CString sEqtId, sCtrlType;
	int iReplyCode;
	
	EquipmentControlUtil::ParseCommandReply(sCommand, sEqtId, sCtrlType, iReplyCode);
	
	log.MessageFormat(
		"STColorVMSControlDlg::DisplayResult",
		"EquipId - [%s], ControlType - [%s], Reply status - [%s]",
		sEqtId,
		sCtrlType,
		vms::getEmasReplyStatusString(iReplyCode));
	
	if (sEqtId == m_EquipId) {
		if (sCtrlType.Compare("DISP_AH_MSG") == 0)
			m_cddCtlStatus.SetWindowText(REPLY_STATE[iReplyCode]);
		if (sCtrlType.Compare("SET_DIM_LVL") == 0)
			m_cdlCtlStatus.SetWindowText(REPLY_STATE[iReplyCode]);
	}

	pApp->pMiscHandling->UpdateEqtInfoGIS(m_EquipId,"SGT_Channel");
	
	CString str1, str2;
	m_cddCtlStatus.GetWindowText(str1);
	m_cdlCtlStatus.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		EnableButtons(TRUE);
	}
}

void CSTColorVMSCtlDlg::ShowCurrentStatus()
{
	CString encodedStr = vms::toString(stCurStatus);

	SetAlarmStatus(stCurStatus.Status);
	SetCurBrightness(stCurStatus.iBrightness);

	if (encodedStr != "") {
		SetCurrentPanel(encodedStr);
		m_vmsCtrlCur.EnableWindow(TRUE);
	}
	else
		AfxMessageBox("VMS lib item's content is empty");
}

void CSTColorVMSCtlDlg::SetAlarmStatus(CString status)
{
	CString alarmStatus;
	int	nTemp = atoi(status);
	
	if (nTemp == 0)
		alarmStatus = "Alarm off";
	else
		alarmStatus = "Alarm on";
	
	m_cOpeState.SetWindowText(alarmStatus);
}

void CSTColorVMSCtlDlg::SetCurBrightness(long level)
{
	if ((level >= 0) && (level <= 2))
		m_brightnessLabelCur.SetWindowText(pFrame->m_Globe.VMS_Brightness[level]);
}

void CSTColorVMSCtlDlg::SetCurrentPanel(CString encodedStr)
{
	//m_vmsCtrlCur.setContentFromStringSGT(encodedStr, GetDefaultVmsPage());
	m_vmsCtrlCur.setContentFromStringSGT(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_vmsCtrlCur.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_vmsCtrlCur.setModeAll(VMS_CUSTOM_EDITABLE);

	m_flashLabelCur.SetWindowText(vms::getSTColorVMSFlashName(atoi(stCurStatus.sFlash_Mode)));
	
	m_vmsCtrlCur.Invalidate();
	m_vmsCtrlCur.UpdateWindow();
}

CString CSTColorVMSCtlDlg::GetDefaultVmsPage()
{
	CString result;

	if (m_EquipId.Find("AVMS") != -1)
	{
		result = vms::getDefaultSGTAVMSPage();
	}
	else if (m_EquipId.Find("EVMS") != -1)
	{
		result = vms::getDefaultSGTEVMSPage();
	}

	return result;
}

void CSTColorVMSCtlDlg::SetProposedPanel(CString encodedStr)
{
	//m_vmsCtrlNew.setContentFromStringSGT(encodedStr, GetDefaultVmsPage());
	m_vmsCtrlNew.setContentFromStringSGT(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_vmsCtrlNew.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_vmsCtrlNew.setModeAll(VMS_CUSTOM_EDITABLE);
	
	m_flashLabelNew.SetWindowText(vms::getSTColorVMSFlashName(atoi(stNewStatus.sFlash_Mode)));
	
	m_vmsCtrlNew.Invalidate();
	m_vmsCtrlNew.UpdateWindow();
}

void CSTColorVMSCtlDlg::ShowNewStatus()
{
	CString encodedStr = vms::toString(stNewStatus);

	log.TraceFormat("CSTColorVMSCtlDlg::ShowNewStatus", "%s", encodedStr);
	
	if (encodedStr != "") {
		SetProposedPanel(encodedStr);
		m_vmsCtrlNew.EnableWindow(TRUE);
	}
	else
	AfxMessageBox("VMS lib item's content is empty");
}

void CSTColorVMSCtlDlg::HideCurrentStatus(BOOL bHide)
{

}

void CSTColorVMSCtlDlg::HideNewStatus(BOOL bEnable)
{

}

void CSTColorVMSCtlDlg::OnTimer(UINT nIDEvent)
{
	try
	{
		if ( (m_EquipId.CompareNoCase("") != 0) && GetCurrentStatus())
		{
			ShowCurrentStatus();
		}
		
		CDialog::OnTimer(nIDEvent);
	}
	catch (...)
	{
		log.Error("CSTColorVMSCtlDlg::OnTimer", "Error occurred");
	}
}

BOOL CSTColorVMSCtlDlg::GetCurrentStatus(){
	CGlobeVar::ST_COLORVMS stColorVms;
	
	pApp->pITSEquipCtrl->GetEquipStatus_ST(m_EquipId, (void *)(&stColorVms));
	stCurColorVMS = stColorVms;
	
	log.TraceFormat(
		"STColorVMSControlDlg::GetCurrentStatus",
		"end. EquipId - [%s], CurrMsg - [%s], Alarm - [%s]",
		m_EquipId,
		stCurColorVMS.page_msg, stCurColorVMS.alarm);
	
	GetCurrentPage(stCurColorVMS);

	if(aCurStatus.GetSize() > 0) {
		stCurStatus = aCurStatus.ElementAt(0);
		m_iCurPage =1 ;
		
		//CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
		
		m_spin.SetPos(m_iCurPage);
	   }
	else
       	AfxMessageBox("No message data !");
	

	return TRUE;
}

void CSTColorVMSCtlDlg::GetCurrentPage(CGlobeVar::ST_COLORVMS stColorVMS)
{
	try
	{
		int i;
		CString sPage_flag,sFlash_mode,sPage_msg;
		
		sPage_flag = stColorVMS.page_flag;
		sFlash_mode = stColorVMS.flash_mode;
		sPage_msg = stColorVMS.page_msg;
		
		CStringArray aPage_Flag,aFlash_mode,aPage_msg;
		CStringArray aMsg;
		CGlobeVar::ST_COLORVMS_PAGE page;

		char delimiter = getSTTunnelPageDelimiter();
		
		StringUtil::Split(sPage_flag,delimiter,aPage_Flag, false);
		StringUtil::Split(sFlash_mode,delimiter,aFlash_mode, false);
		StringUtil::Split(sPage_msg,delimiter,aPage_msg, false);

		if (aPage_Flag.GetSize() != aFlash_mode.GetSize() || aPage_Flag.GetSize() != aPage_msg.GetSize())
		{
			log.WarningFormat(
				"CSTColorVMSCtlDlg::GetCurrentPage",
				"Inconsistent token size. PageFlag - [%s] FlashMode - [%s] PageMsg - [%s]",
				sPage_flag,
				sFlash_mode,
				sPage_msg);
			return;
		}

		ClearCurStatus(aPage_Flag.GetSize());

		BOOL isAVMSEquipment = m_EquipId.Find("AVMS")!=-1;
		
		for (i=0; i< aPage_Flag.GetSize(); i++) {
			page.Eqt_Id = m_EquipId;
			page.sPage_Msg = aPage_msg.ElementAt(i);
			page.Status = stColorVMS.alarm;

			int iBrightness;
			if (stColorVMS.dim_mode == "A")
				iBrightness = 0;
			else {
				iBrightness = atol(stColorVMS.dim_level);
			}

			page.iBrightness = iBrightness;

			if (aPage_Flag.ElementAt(i) == "G") {
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
				} else {
					page.iTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
				}

				StringUtil::Split(aPage_msg.ElementAt(i),vms::getSTTunnelLineDelimiter(),aMsg, false);

				page.sPage_Flag = "G";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = atoi(aMsg.ElementAt(0));

				page.sLine1 = "";
				page.sLine2 = "";
				page.sLine3 = "";

				page.sLineColor1 = "";
				page.sLineColor2 = "";
				page.sLineColor3 = "";
			} else if(aPage_Flag.ElementAt(i) == "T") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);

				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;

					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_AVMSDefaultColor);
				} else {
					page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_TEMPLATE;

					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
				}

				page.sPage_Flag = "T";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = -1;

			} else if(aPage_Flag.ElementAt(i) == "C") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);
				
				if (isAVMSEquipment)
				{
					log.Error("CSTColorVMSCtlDlg::GetCurrentPage", "No page flag C for ST Color AVMS");
					continue;
				}

				if (pageInfo != 4) {
					log.Error("CSTColorVMSCtlDlg::GetCurrentPage", "ST Color EMVS message with page flag C should have 4 elements");
					continue;
				}

				page.sPage_Flag = "C";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = atoi(aMsg.ElementAt(0));
				page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;

				vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[3], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
			} else {
				log.ErrorFormat("CSTColorVMSCtlDlg::GetCurrentPage", "Wrong page flag- [%s]", aPage_Flag.ElementAt(i));
				continue;;
			}
			
			aCurStatus.SetAt(i,page);
		}
	}
	catch (...)
	{
		log.InsertExceptionError("CSTColorVMSCtlDlg::GetCurrentPage()", "Exception occurs.");
		ShowErrorDialog("Failed retrieving equipment current message.");
	}
}

void CSTColorVMSCtlDlg::GetNewPage(CGlobeVar::ST_T_COLORVMS stColorVMS) {
	try
	{
		int i;
		CString sPage_flag,sFlash_mode,sPage_msg;
		
		sPage_flag = stColorVMS.sPage_Flag;
		sFlash_mode = stColorVMS.sFlash_Mode;
		sPage_msg = stColorVMS.sPage_Msg;
		
		CStringArray aPage_Flag,aFlash_mode,aPage_msg;
		CStringArray aMsg;
		CGlobeVar::ST_COLORVMS_PAGE page;

		char delimiter = getSTTunnelPageDelimiter();

		StringUtil::Split(sPage_flag,delimiter,aPage_Flag, false);
		StringUtil::Split(sFlash_mode,delimiter,aFlash_mode, false);
		StringUtil::Split(sPage_msg,delimiter,aPage_msg, false);

		if (aPage_Flag.GetSize() != aFlash_mode.GetSize() || aPage_Flag.GetSize() != aPage_msg.GetSize())
		{
			log.WarningFormat(
				"CSTColorVMSCtlDlg::GetNewPage",
				"Inconsistent token size. PageFlag - [%s] FlashMode - [%s] PageMsg - [%s]",
				sPage_flag,
				sFlash_mode,
				sPage_msg);
			return;
		}

		ClearNewStatus(aPage_Flag.GetSize());
		
		BOOL isAVMSEquipment = m_EquipId.Find("AVMS")!=-1;

		for (i=0; i< aPage_Flag.GetSize(); i++) {
			page.Eqt_Id = m_EquipId;
			page.sPage_Msg = aPage_msg.ElementAt(i);
			
			if (aPage_Flag.ElementAt(i) == "G") {
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
				} else {
					page.iTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
				}
				
				StringUtil::Split(aPage_msg.ElementAt(i),vms::getSTTunnelLineDelimiter(),aMsg, false);
				
				page.sPage_Flag = "G";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = atoi(aMsg.ElementAt(0));
				
				page.sLine1 = "";
				page.sLine2 = "";
				page.sLine3 = "";
				
				page.sLineColor1 = "";
				page.sLineColor2 = "";
				page.sLineColor3 = "";
			} else if(aPage_Flag.ElementAt(i) == "T") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);
				
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;
					
					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_AVMSDefaultColor);
				} else {
					page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_TEMPLATE;
					
					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
				}
				
				page.sPage_Flag = "T";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = -1;
				
			} else if(aPage_Flag.ElementAt(i) == "C") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);
				
				if (isAVMSEquipment)
				{
					log.Error("CSTColorVMSCtlDlg::GetCurrentPage", "No page flag C for ST Color AVMS");
					continue;
				}
				
				if (pageInfo != 4) {
					log.Error("CSTColorVMSCtlDlg::GetCurrentPage", "ST Color EMVS message with page flag C should have 4 elements");
					continue;
				}
				
				page.sPage_Flag = "C";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.iPicCode = atoi(aMsg.ElementAt(0));
				page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;
				
				vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[3], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
			} else {
				log.ErrorFormat("CSTColorVMSCtlDlg::GetCurrentPage", "Wrong page flag- [%s]", aPage_Flag.ElementAt(i));
				continue;;
			}
			
			aNewStatus.SetAt(i,page);
		}
	}
	catch (...)
	{
		log.InsertExceptionError("CSTColorVMSCtlDlg::GetNewPage()", "Exception occurs.");
		ShowErrorDialog("Failed retrieving equipment current message.");
	}
}

void CSTColorVMSCtlDlg::ClearCurStatus(int size)
{
	int i;
	
	aCurStatus.RemoveAll();
	
	stCurStatus = stBlankStatus;
	
	for (i =0 ; i< size; i++)  {
		aCurStatus.Add(stCurStatus);
    }
	
	ShowCurrentStatus();
}

void CSTColorVMSCtlDlg::ClearNewStatus(int size)
{
	int i;
	
	aNewStatus.RemoveAll();
	
	stNewStatus = stBlankStatus;
	
	for (i =0 ; i< size; i++)  {
		aNewStatus.Add(stNewStatus);
    }
	
	ShowNewStatus();
	EnableProposedPanel(FALSE);
}

void CSTColorVMSCtlDlg::ShowErrorDialog(CString message)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = message;
	Dlg.m_sTitle = "Equipment Control";
	Dlg.DoModal();
}

void CSTColorVMSCtlDlg::OnApply()
{
	try
	{
		log.TraceFormat("CSTColorVMSCtlDlg::OnApply", "Behavior - [%d]", nApplyBehavior);
		switch (nApplyBehavior) {
		case CSTColorVMSCtlDlg::SINGLE_SELECT_FROM_GIS:
		case CSTColorVMSCtlDlg::SINGLE_SELECT_NOPP:
			m_cddCtlStatus.SetWindowText("");
			m_cdlCtlStatus.SetWindowText("");
			m_cddCtlStatus.Invalidate();
			m_cdlCtlStatus.Invalidate();
			m_cddCtlStatus.UpdateWindow();
			m_cdlCtlStatus.UpdateWindow();
			Sleep(1);
			SendCmdMsg();
			SendCmdDim();
			break;
		case CSTColorVMSCtlDlg::SINGLE_SELECT_PP:
			AddToCmdList(ADD_CMD_ALL);
			m_Apply.EnableWindow(FALSE);
			break;
		case CSTColorVMSCtlDlg::VIEW_EDIT_PP_MSG:
			AddToCmdList(ADD_CMD_MSG);
			m_Apply.EnableWindow(FALSE);
			break;
		case CSTColorVMSCtlDlg::VIEW_EDIT_PP_DIM:
			AddToCmdList(ADD_CMD_DIM);
			m_Apply.EnableWindow(FALSE);
			break;
		}
		
		log.Trace("CSTColorVMSCtlDlg::OnApply", "end.");
	}
	catch (...)
	{
		log.Error("CSTColorVMSCtlDlg::OnApply", "Error occurred");
	}
}

CString CSTColorVMSCtlDlg::GetMessageCommand()
{
	char pageJoiner = getSTTunnelPageDelimiter();
	char contentJoiner = getSTColorVMSDimDelimiter();

	CString commandMsg = "";

	if (aNewStatus.GetSize()>0)
	{
		CString flagMsg;
		CString pageMsg;
		CString flashMsg;
		
		for (int i=0;i<aNewStatus.GetSize();i++)
		{
			if (i==0) {
				flagMsg = aNewStatus.ElementAt(i).sPage_Flag;
				pageMsg = aNewStatus.ElementAt(i).sPage_Msg;
				flashMsg = aNewStatus.ElementAt(i).sFlash_Mode;
			}
			else {
				flagMsg = flagMsg + pageJoiner + aNewStatus.ElementAt(i).sPage_Flag;
				pageMsg = pageMsg + pageJoiner + aNewStatus.ElementAt(i).sPage_Msg;
				flashMsg = flashMsg + pageJoiner + aNewStatus.ElementAt(i).sFlash_Mode;
			}
		}
		
		commandMsg = flagMsg + contentJoiner + pageMsg + contentJoiner + flashMsg;
	} else {
		log.Message("CSTColorVMSCtlDlg::GetMessageCommand", "No new status found!");
	}

	return commandMsg;
}

void CSTColorVMSCtlDlg::SendCmdMsg()
{
// 	if (pFrame->bCurrentST_Status == false)
// 	{
// 		IWErrorMsgDlg Dlg;
// 		Dlg.m_sMsg = "ST system link error, cannot send the remote control command!";
// 		Dlg.nType = 1;
// 		Dlg.DoModal();
// 		return;
// 	}
	
	log.TraceFormat("CSTColorVMSCtlDlg::SendCmdMsg", "start. equipmentID-%s", m_EquipId);
	EnableButtons(FALSE);

	char pageJoiner = getSTTunnelPageDelimiter();
	char contentJoiner = getSTColorVMSDimDelimiter();

	if (aNewStatus.GetSize()>0)
	{
		CString commandMsg = GetMessageCommand();

		log.TraceFormat("CSTColorVMSCtlDlg::SendCmdMsg", "CmdMsg-%s", commandMsg);

		CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = m_EquipId;
		emasRemoteCtrl.CtrlTypeCode = MSG_CTL_TYPE_CODE;
		emasRemoteCtrl.NewValue = commandMsg;
		
		log.TraceFormat("STColorVMSControlDlg::SendCmdMsg", 
			"sControlType-%s, sCommandID-%s, sEqtID-%s, commandMsg-%s", 
		emasRemoteCtrl.CtrlTypeCode, emasRemoteCtrl.CmdID, emasRemoteCtrl.EquipID, emasRemoteCtrl.NewValue);

		//Add to reply command list
		CString eqtType = m_EquipId.Mid(0,4);

		CEquipCtrlSubDlg::CmdReplyList tReply;
		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
		tReply.sCommandID = emasRemoteCtrl.CmdID;
		tReply.sEqtID = m_EquipId;
		//tReply.sAbbreveName = EquipIdParser::GetStEquipType(m_EquipId);
		if (eqtType.CompareNoCase("AVMS") == 0)
		{
			tReply.sAbbreveName = "SGTAVMS";
		}

		if (eqtType.CompareNoCase("EVMS") == 0)
		{
			tReply.sAbbreveName = "SGTEVMS";
		}
		
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		
		CStringArray aReplyList;
		CString sReplyList;
		for (int k = 0; k < CEquipCtrlSubDlg::cmdReplyList.GetSize(); k++)
		{
			CString msg;
			msg.Format("%s, %s", CEquipCtrlSubDlg::cmdReplyList[k].sCommandID, CEquipCtrlSubDlg::cmdReplyList[k].sAbbreveName);
			aReplyList.Add(msg);
		}
		
		StringUtil::Join(sReplyList, '\n', aReplyList);
		log.TraceFormat("CSTColorVMSCtlDlg::SendCmdMsg", "Reply count - [%d], Reply list:\n%s", CEquipCtrlSubDlg::cmdReplyList.GetSize(), sReplyList);
		
		if (!pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl))
		{
			//AfxMessageBox("Failed to send remote control to EMAS");
			log.Message("CSTColorVMSCtlDlg::SendCmdMsg() failed", "Command ="+ emasRemoteCtrl.NewValue);
			EnableButtons(TRUE);
		}
		else
		{
			//AfxMessageBox("Successfully sent remote control to EMAS. Reply pending");
			log.Message("CSTColorVMSCtlDlg::SendCmdMsg() succeeded", "");
		}
	}

	log.Trace("CSTColorVMSCtlDlg::SendCmdMsg", "end.");
}

void CSTColorVMSCtlDlg::SendCmdDim()
{
// 	if (pFrame->bCurrentST_Status == false)
// 	{
// 		IWErrorMsgDlg Dlg;
// 		Dlg.m_sMsg = "ST system link error, cannot send the remote control command!";
// 		Dlg.nType = 1;
// 		Dlg.DoModal();
// 		return;
// 	}

	log.TraceFormat("CSTColorVMSCtlDlg::SendCmdDim", "start. equipmentID-%s", m_EquipId);
	EnableButtons(FALSE);

	CString dimMsg = GetBrightnessCode(m_newBrightness);

	if (dimMsg != "-1")
	{
		CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = m_EquipId;
		emasRemoteCtrl.CtrlTypeCode = DIM_CTL_TYPE_CODE;
		emasRemoteCtrl.NewValue = dimMsg;

		//Add to reply command list
		CString eqtType = m_EquipId.Mid(0,4);
		CEquipCtrlSubDlg::CmdReplyList tReply;
		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode;
		tReply.sCommandID = emasRemoteCtrl.CmdID;
		tReply.sEqtID = m_EquipId;

		if (eqtType.CompareNoCase("AVMS") == 0)
		{
			tReply.sAbbreveName = "SGTAVMS";
		}
		
		if (eqtType.CompareNoCase("EVMS") == 0)
		{
			tReply.sAbbreveName = "SGTEVMS";
		}

		
		//tReply.sAbbreveName = EquipIdParser::GetEmasEquipType(m_EquipId);
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		
		CStringArray aReplyList;
		CString sReplyList;
		for (int k = 0; k < CEquipCtrlSubDlg::cmdReplyList.GetSize(); k++)
		{
			CString msg;
			msg = CEquipCtrlSubDlg::cmdReplyList[k].sCommandID + ", " + CEquipCtrlSubDlg::cmdReplyList[k].sAbbreveName;
			aReplyList.Add(msg);
		}
		
		StringUtil::Join(sReplyList, '\n', aReplyList);
		log.TraceFormat("CSTColorVMSCtlDlg::SendCmdDim", "Reply count - [%d], Reply list:\n%s", CEquipCtrlSubDlg::cmdReplyList.GetSize(), sReplyList);
		
		if (!pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl))
		{
			log.Message("CSTColorVMSCtlDlg::SendCmdDim() failed",  "Command = " + emasRemoteCtrl.NewValue);
			EnableButtons(TRUE);
		}
		else
		{
			log.Message("CSTColorVMSCtlDlg::SendCmdDim() succeeded", "");
		}
	}
	
	log.Trace("CSTColorVMSCtlDlg::SendCmdDim", "end.");
}

CString CSTColorVMSCtlDlg::GetBrightnessCode(CComboBox& combo)
{
	int index = combo.GetCurSel();
	CString name = "";
	if (index >= 0)
	{
		combo.GetLBText(index, name);
	}
	
	if (name.CompareNoCase("Automatic") == 0)
		return "0";
	else if (name.CompareNoCase("Force to Day") == 0)
		return "1";
	else if (name.CompareNoCase("Force to Night") == 0)
		return "2";
	else
		return "-1";
}

void CSTColorVMSCtlDlg::AddCmdMsg()
{
	CString msg = GetMessageCommand();
	
	CEquipCtrlSubDlg::PPCmdList cmdListItem;
	cmdListItem.sEqtID = m_EquipId;
	cmdListItem.sCmd.Format("%s~%s", MSG_CTL_TYPE_CODE, msg);
	cmdListItem.ope_status = atoi(stCurColorVMS.alarm);
	CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
}

void CSTColorVMSCtlDlg::AddCmdDim()
{
	CString msg = GetBrightnessCode(m_newBrightness);

	if (msg.CompareNoCase("-1") != 0)
	{
		CEquipCtrlSubDlg::PPCmdList cmdListItem;
		cmdListItem.sEqtID = m_EquipId;
		cmdListItem.sCmd.Format("%s~%s", DIM_CTL_TYPE_CODE, msg);
		cmdListItem.ope_status = atoi(stCurColorVMS.alarm);
		CEquipCtrlSubDlg::ppCmdList.Add(cmdListItem);
	}
}

void CSTColorVMSCtlDlg::AddToCmdList(AddCmdType cmdType)
{
	log.TraceFormat("CSTColorVMSCtlDlg::AddToCmdList", "start. CmdType - [%d], CmdCount - [%d]", cmdType, CEquipCtrlSubDlg::ppCmdList.GetSize());
	if (cmdType == ADD_CMD_ALL) {
		AddCmdMsg();
		AddCmdDim();
	}
	else if (cmdType == ADD_CMD_MSG) {
		AddCmdMsg();
	}
	else if (cmdType == ADD_CMD_DIM) {
		AddCmdDim();
	}
	
	log.TraceFormat("CSTColorVMSCtlDlg::AddToCmdList", "end. CmdCount - [%d]", CEquipCtrlSubDlg::ppCmdList.GetSize());
}

void CSTColorVMSCtlDlg::OnViewGis()
{
	try
	{
		if (pFrame->bSocketConnected)//if GIS is ready
		{
			GisProtocol::SendGisTAlarmPos stSendGisTAPos;
			if (m_EquipId != "")
			{
				stSendGisTAPos.sEqtID = m_EquipId;
				if (pFrame->m_pConnectedSock != NULL)
					pFrame->m_pConnectedSock->SendTechnicalAlarmPos("SGT",
					stSendGisTAPos);
			}
		}
		else
		{
			AfxMessageBox("GIS is not ready!");
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSControlDlg::OnViewGis", "Error occurred");
	}
}

void CSTColorVMSCtlDlg::OnVmsLib()
{
	log.Trace("CSTColorVMSCtlDlg::OnVmsLib", "start.");

	CString eqtType;

	if (m_EquipId.Find("AVMS")!=-1)
		eqtType = "ST_AVMS";
	if (m_EquipId.Find("EVMS")!=-1)
		eqtType = "ST_EVMS";

	CGlobeVar::ST_T_COLORVMS statusFromLib;

	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", eqtType, "SGT");

	if (vmsLibDlg.DoModal() == IDOK) {
		if (eqtType == "ST_AVMS")
			statusFromLib = vmsLibDlg.m_SGTAVMSLibDlg.GetCurrentMessage();
		else
			statusFromLib = vmsLibDlg.m_SGTEVMSLibDlg.GetCurrentMessage();

		log.Trace("CSTColorVMSCtlDlg::OnVmsLib",statusFromLib.sPage_Msg);

		GetNewPage(statusFromLib);

		if(aNewStatus.GetSize() > 0)  {
			CSpinButtonCtrl* pSpin =(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_ST_VMS_NEW);
			m_iNewPage= 1;
            pSpin->SetPos(m_iNewPage);
		    stNewStatus = aNewStatus.ElementAt(0);
		}

		ShowNewStatus();
	}
	
	log.TraceFormat("CSTColorVMSCtlDlg::OnVmsLib", "end.");
}

void CSTColorVMSCtlDlg::OnDefault()
{
	CString encodedStr;

	if (!pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(m_EquipId, (void *) (&encodedStr)))
	{
		log.MessageFormat("CSTColorVMSCtlDlg::OnDefault() failed.", "Str - [%s]", encodedStr);
		AfxMessageBox("Failed to retrieve default message for " + m_EquipId);
		return;
	}
	else
		log.MessageFormat("CSTColorVMSCtlDlg::OnDefault() succeeded.", "Str = [%s]", encodedStr);


	GetNewPage(GetStringStatus(encodedStr));
	
	if(aNewStatus.GetSize() > 0)  {
		CSpinButtonCtrl* pSpin =(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_ST_VMS_NEW);
		m_iNewPage= 1;
		pSpin->SetPos(m_iNewPage);
		stNewStatus = aNewStatus.ElementAt(0);
	}
	
	ShowNewStatus();
}

CGlobeVar::ST_T_COLORVMS CSTColorVMSCtlDlg::GetStringStatus(CString sMsg)
{
	CGlobeVar::ST_T_COLORVMS status;
	CStringArray fieldTokens;

	CString delimiter = vms::getSTColorVMSDimDelimiter();

	StringUtil::Split(sMsg,delimiter,fieldTokens, false);

	if (fieldTokens.GetSize() == 3)
	{
		status.sPage_Flag = fieldTokens.ElementAt(0);
		status.sPage_Msg = fieldTokens.ElementAt(1);
		status.sFlash_Mode = fieldTokens.ElementAt(2);
	} else {
		log.MessageFormat("CSTColorVMSCtlDlg::GetStringStatus() failed.", "Str - [%s]", sMsg);
		AfxMessageBox("Failed to retrieve status for " + sMsg);
	}
	
	return status;
}

void CSTColorVMSCtlDlg::OnClear()
{
	m_cddCtlStatus.SetWindowText("");
	m_cdlCtlStatus.SetWindowText("");
	
	ClearNewStatus(0);
}

void CSTColorVMSCtlDlg::OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar)
{
	if (nSBCode == SB_ENDSCROLL) {
        return;
    }
    // Process scroll messages from IDC_SPIN1 only
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN_ST_VMS) {	
        CString strValue;
        strValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
			->SetWindowText(strValue);
		if (aCurStatus.GetSize() >= nPos) {
			stCurStatus = aCurStatus.ElementAt(nPos-1);
			ShowCurrentStatus();
		} else
		{
			stCurStatus = stBlankStatus;
			ShowCurrentStatus();
			EnableCurrentPanel(FALSE);
		}
    }
	
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN_ST_VMS_NEW) {
	
        CString strNewValue;
        strNewValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
			->SetWindowText(strNewValue);
		if (aNewStatus.GetSize() >= nPos) {
			stNewStatus = aNewStatus.ElementAt(nPos-1);
			ShowNewStatus();
		}
		else
		{
			stNewStatus = stBlankStatus;
			ShowNewStatus();
			EnableProposedPanel(FALSE);
		}
    }
}

void CSTColorVMSCtlDlg::InitDialog()
{
	log.TraceFormat("CSTColorVMSCtlDlg::InitDialog()", "Start. Behavior - [%d]", nApplyBehavior);

	m_Apply.SetWindowText("Apply");
	
	if (nApplyBehavior == SINGLE_SELECT_PP) {
	}
	if (nApplyBehavior == SINGLE_SELECT_NOPP) {
	}
	else if (nApplyBehavior == SINGLE_SELECT_FROM_GIS) {
		log.Trace("STColorVMSControlDlg::InitDialog()", 
			"SINGLE_SELECT_FROM_GIS, eqtId = " + m_EquipId);

		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();

		//ShowNewStatus();
		m_Apply.EnableWindow(TRUE);
		m_Apply.SetWindowText("Apply");
		EnableButtons(TRUE);
	}
	else if (nApplyBehavior == VIEW_EDIT_PP_MSG) {
		m_Apply.SetWindowText("Modify");
		m_Clear.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
		m_ViewGis.EnableWindow(TRUE);
		m_newBrightness.EnableWindow(FALSE);
		m_cOpeState.ShowWindow(FALSE);
		m_cddCtlStatus.ShowWindow(FALSE);
		m_cdlCtlStatus.ShowWindow(FALSE);

		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();

		if(aNewStatus.GetSize() > 0)  {
			CSpinButtonCtrl* pSpin =(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_ST_VMS_NEW);
			m_iNewPage= 1;
            pSpin->SetPos(m_iNewPage);
			stNewStatus = aNewStatus.ElementAt(0);
		}
		
		ShowNewStatus();

		//ShowNewStatus();
		m_Apply.EnableWindow(TRUE);
	}
	else if (nApplyBehavior == VIEW_PP_MSG_ONLY) {
		m_Clear.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
		m_ViewGis.EnableWindow(TRUE);
		m_newBrightness.EnableWindow(FALSE);
		m_cOpeState.ShowWindow(FALSE);
		m_cddCtlStatus.ShowWindow(FALSE);
		m_cdlCtlStatus.ShowWindow(FALSE);
		
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
		
		if(aNewStatus.GetSize() > 0)  {
			CSpinButtonCtrl* pSpin =(CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_ST_VMS_NEW);
			m_iNewPage= 1;
            pSpin->SetPos(m_iNewPage);
			stNewStatus = aNewStatus.ElementAt(0);
		}
		
		ShowNewStatus();
		
		//ShowNewStatus();
		m_Apply.EnableWindow(FALSE);
	}
	else if (nApplyBehavior == VIEW_EDIT_PP_DIM) {
		m_Apply.SetWindowText("Modify");
		m_Clear.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
		m_ViewGis.EnableWindow(TRUE);
		m_cOpeState.ShowWindow(FALSE);
		m_cddCtlStatus.ShowWindow(FALSE);
		m_cdlCtlStatus.ShowWindow(FALSE);

		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();

		m_newBrightness.SetCurSel(atoi(m_PPBrightness)+1);
		
		//Hide message content
		stNewStatus = stBlankStatus;
		ShowNewStatus();
		EnableProposedPanel(FALSE);

		m_Apply.EnableWindow(TRUE);
	}
	else if (nApplyBehavior == VIEW_PP_DIM_ONLY) {
		m_Clear.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);
		m_ViewGis.EnableWindow(TRUE);
		m_cOpeState.ShowWindow(FALSE);
		m_cddCtlStatus.ShowWindow(FALSE);
		m_cdlCtlStatus.ShowWindow(FALSE);

		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();

		m_newBrightness.SetCurSel(atoi(m_PPBrightness)+1);
		
		//Hide message content
		stNewStatus = stBlankStatus;
		ShowNewStatus();
		EnableProposedPanel(FALSE);
		
		m_Apply.EnableWindow(FALSE);
	}
}

void CSTColorVMSCtlDlg::InitDimCtrl()
{
	CString dimMode;
	m_newBrightness.ResetContent();
	m_newBrightness.AddString("");
	m_newBrightness.AddString("Automatic");
	m_newBrightness.AddString("Force to Day");
	m_newBrightness.AddString("Force to Night");
	
	m_newBrightness.SetCurSel(0);
}

void CSTColorVMSCtlDlg::InitPalette(CString defaultColor)
{
	vms::initSTVmsPalette(m_vmsCtrlCur, defaultColor);
	vms::initSTVmsPalette(m_vmsCtrlNew, defaultColor);
}

void CSTColorVMSCtlDlg::EnableButtons(BOOL bEnable)
{
	m_Default.EnableWindow(bEnable);
	m_Clear.EnableWindow(bEnable);
	m_Apply.EnableWindow(bEnable);
	m_ViewGis.EnableWindow(bEnable);
	m_Lib.EnableWindow(bEnable);
}

void CSTColorVMSCtlDlg::ShowButtons(BOOL bShow)
{
	m_Clear.ShowWindow(bShow);
	m_Default.ShowWindow(bShow);
	m_ViewGis.ShowWindow(bShow);
	m_Lib.EnableWindow(bShow);
}

void CSTColorVMSCtlDlg::ShowBrightnessCtrl(BOOL bShow)
{
	m_brightnessLabelCur.ShowWindow(bShow);
	m_newBrightness.ShowWindow(bShow);
}

void CSTColorVMSCtlDlg::ShowWindowTL(BOOL bShow)
{
	m_vmsCtrlCur.ShowWindow(bShow);
}

void CSTColorVMSCtlDlg::ShowWindowBL(BOOL bShow)
{
	m_vmsCtrlNew.ShowWindow(bShow);
}

void CSTColorVMSCtlDlg::ShowCurrentNoStatus()
{

}
