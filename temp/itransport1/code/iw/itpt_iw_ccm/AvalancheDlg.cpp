/******************************************************************************************/
/* 										AvalancheDlg.cpp								  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement EMAS avalanche filtering function for IW					  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : ZhuoLiang, KokWee, Ye Lei															  */
/* Created :																			  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "AvalancheDlg.h"
#include "MainFrm.h"	//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CAvalancheDlg dialog

/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/
CAvalancheDlg::CAvalancheDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CAvalancheDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CAvalancheDlg)
	//}}AFX_DATA_INIT


	//*YL*-----------------------------------------------------
	/*
	m_AirconSetting				=_T("");
	m_CommunicationSetting		=_T("");
	m_DoorAndStaircaseSetting	=_T("");
	m_DrainageSetting			=_T("");
	m_FireSetting				=_T("");
	m_LightingSetting			=_T("");
	m_PowerSetting				=_T("");
    m_VentilationSetting		=_T("");
	*/
	//*YL*-----------------------------------------------------
}


void CAvalancheDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAvalancheDlg)
	DDX_Control(pDX, IDC_AVALANCHE_APPLY, m_AvalancheApply);
	DDX_Control(pDX, IDC_AVA_RES, m_cAVARes);
	DDX_Control(pDX, IDC_ALL_CHECK, m_ChkAll);
	DDX_Control(pDX, IDC_VENTILATION_CHECK, m_ChkVentilation);
	DDX_Control(pDX, IDC_POWER_CHECK, m_ChkPower);
	DDX_Control(pDX, IDC_LIGHTING_CHECK, m_ChkLighting);
	DDX_Control(pDX, IDC_FIRE_CHECK, m_ChkFire);
	DDX_Control(pDX, IDC_DRAINAGE_CHECK, m_ChkDrainage);
	DDX_Control(pDX, IDC_DOORSTAIRCASE_CHECK, m_ChkDoorStairCase);
	DDX_Control(pDX, IDC_COMMUNICATION_CHECK, m_ChkCommunication);
	DDX_Control(pDX, IDC_AIRCON_CHECK, m_ChkAircon);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CAvalancheDlg, CDialog)
	//{{AFX_MSG_MAP(CAvalancheDlg)
	ON_BN_CLICKED(IDC_AVALANCHE_APPLY, OnAvalancheApply)
	ON_BN_CLICKED(IDC_ALL_CHECK, OnAllCheck)
	ON_BN_CLICKED(IDC_DOORSTAIRCASE_CHECK, OnDoorstaircaseCheck)
	ON_BN_CLICKED(IDC_LIGHTING_CHECK, OnLightingCheck)
	ON_BN_CLICKED(IDC_AIRCON_CHECK, OnAirconCheck)
	ON_BN_CLICKED(IDC_DRAINAGE_CHECK, OnDrainageCheck)
	ON_BN_CLICKED(IDC_POWER_CHECK, OnPowerCheck)
	ON_BN_CLICKED(IDC_COMMUNICATION_CHECK, OnCommunicationCheck)
	ON_BN_CLICKED(IDC_FIRE_CHECK, OnFireCheck)
	ON_BN_CLICKED(IDC_VENTILATION_CHECK, OnVentilationCheck)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CAvalancheDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/ 
/* Get the relative information from EMAS before the dialog is displayed				  */
/******************************************************************************************/
BOOL CAvalancheDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();	//*YL*
	
	// TODO: Add extra initialization here

	//Add code to get filtering setting from EMAS

/*  make use of the code in the comment to set the relative check box

	if(m_AirconSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_CommunicationSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_DoorAndStaircaseSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_DrainageSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_FireSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_LightingSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_PowerSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
	if(m_VentilationSetting = "1")
		((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->SetCheck(  );
	
*/	


//*YL*------------------------------------------------------------------------------
	// read current settings from database via OIE
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	if (pFrame->m_COIAvalancheFilterCfg.Get_AvalancheFilter(&stAvalanchFilter) == FALSE) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "PMCS filtering Configuration";
		ErrorDlg.m_sMsg = "PMCS filtering settings load failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		if (stAvalanchFilter.rAircon != 0x00) {
			m_ChkAircon.SetCheck(1);
		}
		else {
			m_ChkAircon.SetCheck(0);
		}
		
		if (stAvalanchFilter.rCommunication != 0x00) {
			m_ChkCommunication.SetCheck(1);
		}
		else {
			m_ChkCommunication.SetCheck(0);
		}

		if (stAvalanchFilter.rDoorAndStaircase != 0x00) {
			m_ChkDoorStairCase.SetCheck(1);
		}
		else {
			m_ChkDoorStairCase.SetCheck(0);
		}
		
		if (stAvalanchFilter.rDrainage != 0x00) {
			m_ChkDrainage.SetCheck(1);
		}
		else {
			m_ChkDrainage.SetCheck(0);
		}
		
		if (stAvalanchFilter.rFire != 0x00) {
			m_ChkFire.SetCheck(1);
		}
		else {
			m_ChkFire.SetCheck(0);
		}
		
		if (stAvalanchFilter.rLighting != 0x00) {
			m_ChkLighting.SetCheck(1);
		}
		else {
			m_ChkLighting.SetCheck(0);
		}
		
		if (stAvalanchFilter.rPower != 0x00) {
			m_ChkPower.SetCheck(1);
		}
		else {
			m_ChkPower.SetCheck(0);
		}
		
		if (stAvalanchFilter.rVentilation != 0x00) {
			m_ChkVentilation.SetCheck(1);
		}
		else {
			m_ChkVentilation.SetCheck(0);
		}
	}
//*YL*------------------------------------------------------------------------------


	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


/******************************************************************************************/
/* 										OnAvalancheApply								  */
/*----------------------------------------------------------------------------------------*/ 
/* Applied the setting for EMAS avalanche filtering option and send to EMAS				  */
/******************************************************************************************/
void CAvalancheDlg::OnAvalancheApply() 
{
//*YL*-------------------------------------------------------
/*
	char tmp[1];
	int i;

	// TODO: Add your control notification handler code here
	i= ((CButton*)GetDlgItem(IDC_AIRCON_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_AirconSetting = CString(tmp);

	i= ((CButton*)GetDlgItem(IDC_COMMUNICATION_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_CommunicationSetting = CString(tmp);

	i= ((CButton*)GetDlgItem(IDC_DOORSTAIRCASE_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_DoorAndStaircaseSetting = CString(tmp);
	
	i= ((CButton*)GetDlgItem(IDC_DRAINAGE_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_DrainageSetting = CString(tmp);

	i= ((CButton*)GetDlgItem(IDC_FIRE_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_FireSetting = CString(tmp);
	
	i= ((CButton*)GetDlgItem(IDC_LIGHTING_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_LightingSetting = CString(tmp);
	
	i= ((CButton*)GetDlgItem(IDC_POWER_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_PowerSetting = CString(tmp);
	
	i= ((CButton*)GetDlgItem(IDC_VENTILATION_CHECK))->GetCheck();
	sprintf(tmp, "%d", i);
	m_VentilationSetting = CString(tmp);

	//MessageBox(m_AirconSetting+m_CommunicationSetting+m_DoorAndStaircaseSetting+m_DrainageSetting+m_FireSetting+m_LightingSetting+m_PowerSetting+m_VentilationSetting);
	// Add code here to send to EMAS
*/

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CEquipCtrlSubDlg::CmdReplyList tReply;

	m_cAVARes.SetWindowText("");

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	stAvalanchFilter.rAircon = (unsigned short)m_ChkAircon.GetCheck();
	stAvalanchFilter.rCommunication = (unsigned short)m_ChkCommunication.GetCheck();
	stAvalanchFilter.rDoorAndStaircase = (unsigned short)m_ChkDoorStairCase.GetCheck();
	stAvalanchFilter.rDrainage = (unsigned short)m_ChkDrainage.GetCheck();
	stAvalanchFilter.rFire = (unsigned short)m_ChkFire.GetCheck();
	stAvalanchFilter.rLighting = (unsigned short)m_ChkLighting.GetCheck();
	stAvalanchFilter.rPower = (unsigned short)m_ChkPower.GetCheck();
    stAvalanchFilter.rVentilation = (unsigned short)m_ChkVentilation.GetCheck();
	
	tReply.sCommandID = pFrame->CreateTimeStamp();
	tReply.sControlType = "ava";
	tReply.sAbbreveName = "AVA";
	cmdReplyList.Add(tReply);

	if (pFrame->m_COIAvalancheFilterCfg.EMAS_Avalanche_Filter(pFrame->m_Globe.sCurrentUserID,
																tReply.sCommandID,
																stAvalanchFilter) == FALSE) {		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "PMCS filtering Configuration";
		ErrorDlg.m_sMsg = "PMCS filtering value set failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		m_AvalancheApply.EnableWindow(false);
	}
}


void CAvalancheDlg::OnAllCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);

	if (m_ChkAll.GetCheck() == 1) {
		m_ChkAircon.SetCheck(1);
		m_ChkCommunication.SetCheck(1);
		m_ChkDoorStairCase.SetCheck(1);
		m_ChkDrainage.SetCheck(1);
		m_ChkFire.SetCheck(1);
		m_ChkLighting.SetCheck(1);
		m_ChkPower.SetCheck(1);
		m_ChkVentilation.SetCheck(1);
		m_ChkAircon.EnableWindow(FALSE);
		m_ChkCommunication.EnableWindow(FALSE);
		m_ChkDoorStairCase.EnableWindow(FALSE);
		m_ChkDrainage.EnableWindow(FALSE);
		m_ChkFire.EnableWindow(FALSE);
		m_ChkLighting.EnableWindow(FALSE);
		m_ChkPower.EnableWindow(FALSE);
		m_ChkVentilation.EnableWindow(FALSE);
	}
	else {
		m_ChkAircon.SetCheck(0);
		m_ChkCommunication.SetCheck(0);
		m_ChkDoorStairCase.SetCheck(0);
		m_ChkDrainage.SetCheck(0);
		m_ChkFire.SetCheck(0);
		m_ChkLighting.SetCheck(0);
		m_ChkPower.SetCheck(0);
		m_ChkVentilation.SetCheck(0);
		m_ChkAircon.EnableWindow(TRUE);
		m_ChkCommunication.EnableWindow(TRUE);
		m_ChkDoorStairCase.EnableWindow(TRUE);
		m_ChkDrainage.EnableWindow(TRUE);
		m_ChkFire.EnableWindow(TRUE);
		m_ChkLighting.EnableWindow(TRUE);
		m_ChkPower.EnableWindow(TRUE);
		m_ChkVentilation.EnableWindow(TRUE);
	}
}


void CAvalancheDlg::SendReplyMsg(const char *CmdID, long ReplyCode)
{
	CString sReplyCode;
	sReplyCode.Format("%d", ReplyCode);
	int nSize(-1);

	nSize = cmdReplyList.GetSize();

	for (int m = 0; m < nSize; m++)
	{
		if (cmdReplyList[m].sCommandID == CmdID)
		{
			DisplayResult("Avalanche|" + cmdReplyList[m].sControlType + sReplyCode);
			break;
		}
	}
}

void CAvalancheDlg::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
	sCtrlType = sReply.Left(3);
	sCode = sReply.Mid(3);
	
	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sCtrlType.Compare("AVA") == 0)
		m_cAVARes.SetWindowText(REPLY_STATE[nReply]);

	//enable setting
	m_AvalancheApply.EnableWindow(true);
}


void CAvalancheDlg::OnCancel() 
{
	CDialog::OnCancel();
}


void CAvalancheDlg::OnDoorstaircaseCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnLightingCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnAirconCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnDrainageCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnPowerCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnCommunicationCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnFireCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnVentilationCheck() 
{
	cmdReplyList.RemoveAll();
	m_cAVARes.SetWindowText("");
	m_AvalancheApply.EnableWindow(true);	
}


void CAvalancheDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}
//*YL*-------------------------------------------------------


BOOL CAvalancheDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH+ "::IW Help/Configuration/PMCS Avalanche Selection/PMCS Avalanche Selection.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
