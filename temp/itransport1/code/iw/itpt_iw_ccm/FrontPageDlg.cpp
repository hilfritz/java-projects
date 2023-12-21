// FrontPageDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: FrontPageDlg.cpp
//
// Objective: Front Page Implement class function
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : Yang xiaobo 01/10/2005
//
// Remarks	:
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "FrontPageDlg.h"
#include "MainFrm.h"
#include "PasswordError.h"
#include "SvrConnectedSock.h"
#include "ReadingAlarmHandling.h"
#include "MiscHandling.h"
#include "IWErrorLog.h"

#define CHECK_USER_PASSWORD	TRUE	//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CFrontPageDlg dialog
const int CHK_LOGIN= 201;

CFrontPageDlg::CFrontPageDlg(CWnd* pParent /*=NULL*/)
	: CBDialog(CFrontPageDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFrontPageDlg)
	//}}AFX_DATA_INIT
	pLoginDlg = NULL;
}

void CFrontPageDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFrontPageDlg)

	DDX_Control(pDX, IDC_BACKGROUND1, m_Background1);
	DDX_Control(pDX, IDC_BACKGROUND2, m_Background2);
	DDX_Control(pDX, IDC_EXIT, m_Exit);
	DDX_Control(pDX, IDC_LOGIN, m_Login);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CFrontPageDlg, CDialog)
	//{{AFX_MSG_MAP(CFrontPageDlg)
	ON_BN_CLICKED(IDC_LOGIN, OnLogin)
	ON_BN_CLICKED(IDC_EXIT, OnExit)
	ON_WM_PAINT()
	ON_WM_TIMER()
	ON_MESSAGE(WM_HOTKEY,OnHotKey)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFrontPageDlg message handlers

BOOL CFrontPageDlg::OnInitDialog()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	//CString sIWPath = pApp->GetCurrentIWPath();
    CString sIWPath = pApp->m_sIWPath;

	CString sBackgroundBmp1;
	sBackgroundBmp1.Format(CGlobeVar::CCM_PATH + "iTransport1.bmp");//, sIWPath);

	CString sBackgroundBmp2;
	sBackgroundBmp2.Format(CGlobeVar::CCM_PATH + "iTransport2.bmp");//, sIWPath);

	aUserLoginRecord.RemoveAll();					//*YL*
	lPasswordExpiryDays = -1;						//*YL*
	lPasswordExpiryDaysW = -1;						//*YL*
	lLoginRetryLimitation = -1;						//*YL*

	#define HOTKEY_LOGIN 0x1234
	#define HOTKEY_EXIT  0x1235
	RegisterHotKey(GetSafeHwnd(), HOTKEY_LOGIN, MOD_CONTROL, 'L');
	RegisterHotKey(GetSafeHwnd(), HOTKEY_EXIT, MOD_CONTROL, 'X');

	CDialog::OnInitDialog();

	m_Background1.SetWindowPos(&wndBottom, 0, 0, FRAME_DEFAULT_X -5, FRAME_DEFAULT_Y, SWP_SHOWWINDOW);
	m_Background1.SetWindowText(sBackgroundBmp1);
	m_Background2.SetWindowPos(&wndBottom, FRAME_DEFAULT_X, 0, FRAME_DEFAULT_X -5, FRAME_DEFAULT_Y, SWP_SHOWWINDOW);
	m_Background2.SetWindowText(sBackgroundBmp2);

	InitButtons();
 	SetLoginBtnBitmap(false);

	CButton * pButton;
	pButton = (CButton *)GetDlgItem(IDC_LOGIN);
	// create the tooltip control with a pointer from the tooltip control's parent

	m_ToolTips.Create(this);
	// add as many tooltips to as many controls as you have pointers to...

	m_ToolTips.AddTool(pButton, "Ready To Log in now.");

	//SetBitmapStyle(StyleStretch);
	//SetBitmap((const char*)(CGlobeVar::CCM_PATH + "newiTransport.bmp"));

	SetTimer(CHK_LOGIN, 300, NULL);
	statusLogTimestamp = 0;
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CFrontPageDlg::InitButtons()
{
	if (!m_Login.LoadBitmaps(IDB_BM_LOGIN_UP, IDB_BM_LOGIN_DOWN, NULL, IDB_BM_LOGIN_DISABLE))
	{
		TRACE0("Failed to load bitmaps for login button\n");
		AfxThrowResourceException();
	}

	if (!m_Exit.LoadBitmaps(IDB_BM_EXIT_UP, IDB_BM_EXIT_DOWN, NULL, NULL))
	{
		TRACE0("Failed to load bitmaps for login button\n");
		AfxThrowResourceException();
	}
}

void CFrontPageDlg::OnLogin()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CPasswordError passWordErrorDlg;
	int nResponse;
	CFunctionControl func_ctl; // get user desc, profile id,

	if (pLoginDlg != NULL)
	{
		AfxMessageBox("Log in dialog is already opened!");
		return;
	}

	if (SystemReady() == false)
	{
		AfxMessageBox("System not ready!");
		return;
	}

	// Bug fix for checking zone-based user
	pApp->InitLocDbData();

	pLoginDlg = new CLogin();
	BeginWaitCursor();
	LoadUserZoneInfo();
	EndWaitCursor();

	nResponse=pLoginDlg->DoModal();

	if (nResponse == IDOK)
	{
		BeginWaitCursor();
		UserExpireCheck();
		//pApp->InitLocDbData();
		EndWaitCursor();

		UpdateData();
		CString sUserID = pLoginDlg->m_UserID;
		CString sPassword = pLoginDlg->m_userLoginPassWord;

		bProperUser = FALSE;
		pFrame->m_Globe.sCurrentUserID = "Unchecked User_ID";

		BOOL bFoundUser = FALSE;
		BOOL bCorrectPwd = FALSE;

		bFoundUser = IsUserFound(sUserID, sPassword, bCorrectPwd);

		if (bFoundUser == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.nType = 1;
			ErrorDlg.m_sMsg = "Incorrect User ID or Password ! ";
			ErrorDlg.DoModal();

			//block user
			if (AddUserLoginRecord(sUserID) >= lLoginRetryLimitation) {
				BlockUser(sUserID);
				DelUserLoginRecord(sUserID);
			}
		}

		if ((bFoundUser == TRUE) && (bCorrectPwd == TRUE)) {
			pFrame->m_Globe.sCurrentUserID = sUserID;
			bProperUser = TRUE;
		}
		else {
			bProperUser = FALSE;
		}

		if (bProperUser == TRUE) {
			bProperUser = FALSE;
			bProperUser = IsUserValidForCurrentMode();
		}

		if (bProperUser == TRUE) {
			LoginSuccess();
// 			// Load status of full graphic vms equipments
// 			CTime myTime1 = CTime::GetCurrentTime().GetTime();
// 			pApp->LoadVMSFullStatus();
// 			CTime myTime2 = CTime::GetCurrentTime().GetTime();
// 
// 			int t1M = myTime1.GetMinute();
// 			int t1S = myTime1.GetSecond();
// 
// 			int t2M = myTime2.GetMinute();
// 			int t2S = myTime2.GetSecond();
// 
// 			int tSec = (myTime2.GetMinute()*60+myTime2.GetSecond()) - (myTime1.GetMinute()*60+myTime1.GetSecond());
// 
// 			CString sMsg;
// 			sMsg.Format("Saving Full Graphic images used %d seconds", tSec);
// 			log.Message("CFrontPageDlg::OnLogin()", sMsg);

		}

		CFrontPageDlg::OnOK();

		delete pLoginDlg;
		pLoginDlg = NULL;
	}
	else if (nResponse== IDCANCEL)
	{
		delete pLoginDlg;
		pLoginDlg = NULL;
	}
}

void CFrontPageDlg::OnOK()
{
	if (bProperUser == TRUE)
		CDialog::OnOK();
}

void CFrontPageDlg::OnExit()
{
	if (ConfirmExit() == false)
		return;

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendGisExit();

	Sleep(500);

	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendGisExit();

	pApp->pCorbaIW->ShutDown();		//WangDa added to fix Visinotify bug

	KillTimer(CHK_LOGIN);

	// When IW CCM quits, then kill the Scats Access it opened.

	WinExec("taskkill /IM ScatsAccess.exe", SW_HIDE);
	CDialog::OnCancel();
}

/*************************************************************************
 *
 * RestartOS()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void             -
 *
 * Description:
 * This function will call reboot application to restart windows
 *
 ************************************************************************/
void CFrontPageDlg::RestartOS()
{
    CIWApp *pApp = (CIWApp *) AfxGetApp();
  	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
    CIWErrorLog log;

	log.InsertLog(_T("<<<<===================== Windows System Restart due to CCM logout "),_T("Start"), _T("=====================>>>>"));

   // CString sIWPath = pApp->GetCurrentIWPath();
	CString sIWPath =pApp->m_sIWPath;

	CString sExe;
	sExe.Format("%s%\\IWReboot.exe", sIWPath);
	long nRes = WinExec(sExe, SW_HIDE);
    log.InsertLog(_T("<<<<===================== Windows System Restart due to CCM logout "),_T("End"), _T("=====================>>>>"));

	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendGisExit();

	Sleep(500);

	if (pFrame->m_pConnectedSock !=NULL)
		pFrame->m_pConnectedSock->SendGisExit();

	KillTimer(CHK_LOGIN);

	// When IW CCM quits, then kill the Scats Access it opened.

	WinExec("taskkill /IM ScatsAccess.exe", SW_HIDE);

    pFrame->PostMessage(WM_CLOSE);
}

void CFrontPageDlg::OnPaint()
{
	CPaintDC dc(this); // device context for painting

	m_Background1.Redraw();
	m_Background2.Redraw();
	m_Login.RedrawWindow();
	m_Exit.RedrawWindow();

	// Do not call CBDialog::OnPaint() for painting messages
}

BOOL CFrontPageDlg::PreTranslateMessage(MSG* pMsg)
{
	return CDialog::PreTranslateMessage(pMsg);
}

void CFrontPageDlg::OnTimer(UINT nIDEvent)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	bool bCondition(false);

	if (nIDEvent == CHK_LOGIN)
	{
		if (SystemReady() == true)
		{
			KillTimer(CHK_LOGIN);

			// Load status of full graphic vms equipments
			CTime myTime1 = CTime::GetCurrentTime().GetTime();
			pApp->LoadVMSFullStatus();
			//pApp->LoadSTColorVMSFullStatus();
			CTime myTime2 = CTime::GetCurrentTime().GetTime();
		
			int tSec = (myTime2.GetMinute()*60+myTime2.GetSecond()) - (myTime1.GetMinute()*60+myTime1.GetSecond());
			
			CString sMsg;
			sMsg.Format("Saving Full Graphic images used %d seconds", tSec);
			log.Message("CFrontPageDlg::OnTimer()", sMsg);

			pApp->LoadRoadsForShoulder();

			SetLoginBtnBitmap(true);

			// Notify the DO to start the service
			if (pApp->nCurrentWorkMode == FALLBACK_MODE && pApp->bStartService == TRUE)
			{
				IWErrorMsgDlg dlg;
				dlg.nType = 5;
				dlg.m_sTitle = "IW Message";
				dlg.m_sMsg = "Proceed to start the rest of IWs in fallback Mode";
				dlg.DoModal();
			}
		}
	}
	CDialog::OnTimer(nIDEvent);
}

/*************************************************************************
 *
 * SystemReady()
 *
 * Parameters:
 *
 *
 *
 * Return Value:
 *
 * BOOL             - TRUE if IW initialized successfully and ready, FALSE otherwise
 *
 * Description:
 *  This function will check Socket connection  and Corba status to indentify whether system is ready or not.
 *
 ************************************************************************/
bool CFrontPageDlg::SystemReady()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	CIWErrorLog log;

	// To be Removed
	//	pFrame->bSocketConnected = true;
	bool bCondition(false);

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
// 		if (pFrame->bSocketConnected)  //GIS already connected,
// 		{
			if (pApp->pCorbaIW->GetIWCorbaStatus() == false)
			{
				bCondition = true;
			}
			else
			{
				if (statusLogTimestamp > 10)
				{
					statusLogTimestamp = 0;
					
					pCorbaClient->InformLogInIssue(pApp->wKStnId);
					log.InsertLog(_T("Corba"), _T("CFrontPageDlg::SystemReady"), _T("Corba status is false"));
					log.InsertLog(_T("Corba"), _T("CFrontPageDlg::SystemReady"), _T("Inform OIE LogIn got issue"));
				}
				else
				{
					statusLogTimestamp++;
				}
			}
// 		}
// 		else
// 		{
// 			if (statusLogTimestamp > 10)
// 			{
// 				statusLogTimestamp = 0;
// 				log.InsertLog(_T("Socket"), _T("CFrontPageDlg::SystemReady"),_T("socket connection is not ready"));
// 			}
// 			else
// 			{
// 				statusLogTimestamp++;
// 			}
// 		}

		break;

	case FALLBACK_MODE:
		//if( (pFrame->bReceivedPort == false)  && (pFrame->bFBCorbaReady == true) && (pFrame->bSocketConnected == true))
		if( (pFrame->bReceivedPort == false)  && (pFrame->bFBCorbaReady == true) && (pFrame->bSocketConnected == true) && (pApp->pCorbaIW->GetIWCorbaStatus() == false))
		{
			bCondition = true;
		}

		break;
	}

	return bCondition;
}

/*************************************************************************
 *
 * SetLoginBtnBitmap()
 *
 * Parameters:
 *
 * bool bStatus      - IW Initialized status
 *
 * Return Value:
 *
 * void          -
 *
 * Description:
 * if system initialized successfully,this function shall enable login button,
 * disable it otherwise.
 *
 *
 ************************************************************************/
void CFrontPageDlg::SetLoginBtnBitmap(bool bStatus)
{
	m_Exit.EnableWindow(TRUE);
	if (bStatus) {
		m_Login.EnableWindow(TRUE);
	}
	else {
		m_Login.EnableWindow(FALSE);
	}

	m_Login.Invalidate();
	m_Login.UpdateWindow();
	m_Exit.Invalidate();
	m_Exit.UpdateWindow();

	//CRect rect;
	//m_Login.GetClientRect(&rect);
	//InvalidateRect(&rect,TRUE);
}

/*************************************************************************
 *
 * DeluserLoginRecord()
 *
 * Parameters:
 *
 * CString  str
 *
 *
 * Return Value:
 *
 * void
 *
 * Description: To clear the user login record from list
 *
 *
 ************************************************************************/

void CFrontPageDlg::DelUserLoginRecord(CString str)
{
	int i, iSize = aUserLoginRecord.GetSize();
	for (i = iSize - 1; i >= 0; i--) {
		if (aUserLoginRecord[i].CompareNoCase(str) == 0) {
			aUserLoginRecord.RemoveAt(i);
		}
	}
}

/*************************************************************************
 *
 * ADDUserLoginRecord()
 *
 * Parameter:
 *
 * CString str    -user ID
 *
 * Return Value:
 *
 * int             - record queue number
 *
 * Description:
 *
 * This function add user ID into recoprd list and count the number
 *
 *
 ************************************************************************/

int CFrontPageDlg::AddUserLoginRecord(CString str)
{
	aUserLoginRecord.Add(str);
	int ct(0), i, iSize = aUserLoginRecord.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aUserLoginRecord[i].CompareNoCase(str) == 0) {
			ct++;
		}
	}
	return ct;
}

/*************************************************************************
 *
 * BlockUser()
 *
 * Parameter :
 *
 * CString str    - User ID
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *
 * This function block user ID
 *
 *
 ************************************************************************/
void CFrontPageDlg::BlockUser(CString str)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	int i, iSize = pFrame->m_Globe.aUserList.GetSize();
	for (i = 0; i < iSize; i++) {
		if (pFrame->m_Globe.aUserList[i].sUSER_ID == str) {
			stIWUserConfig = pFrame->m_Globe.aUserList[i];
			stIWUserConfig.rBlocked = 1;

			if (pApp->m_OIUserProfileCfg.Modify_IWUser(str, &stIWUserConfig) == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Login";
				ErrorDlg.m_sMsg = "User block failed !";
				ErrorDlg.DoModal();
			}
			else {
				IWErrorMsgDlg ErrorDlg;
				//ErrorDlg.nType = 3; //tick
				ErrorDlg.m_sTitle = "Login";
				ErrorDlg.m_sMsg = "This user has been blocked !";
				ErrorDlg.DoModal();
			}

			break;
		}
	}
}

LRESULT CFrontPageDlg::OnHotKey(WPARAM wParam, LPARAM lParam)
{
	if (wParam == HOTKEY_LOGIN) {
		OnLogin();
	}

	if (wParam == HOTKEY_EXIT) {
		OnExit();
	}
	return 0;
}

/*************************************************************************
 *
 * ConfirmExit()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * BOOL             - TRUE if user confirm yes , FALSE otherwise
 *
 * Description: Confirm exit application
 *
 ************************************************************************/

bool CFrontPageDlg::ConfirmExit()
{
	IWErrorMsgDlg dlg;
	dlg.m_sTitle.Format("Integrated Workstation");
	dlg.m_sMsg = " Are you sure you want to exit Integrated Workstation?";
	dlg.nType = QUESTION_DIALOG;

	if (dlg.DoModal() == IDYES)
	{
		return true;
	}

	return false;
}

void CFrontPageDlg::OnCancel()
{
	// TODO: Add extra cleanup here

//	CDialog::OnCancel();
}

/*************************************************************************
 *
 * UserExpireCheck()
 *
 * Parameters:
 *
 * Return Value:
 *
 * void
 *
 * Description:
 * This function will check whether user's password expired or not.
 *
 ************************************************************************/

void CFrontPageDlg::UserExpireCheck()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CLocDbHandler m_LocDbHandler;
	m_LocDbHandler.Db_Read_IWUser(&pFrame->m_Globe.aUserList);
	m_LocDbHandler.Db_Read_IWFunc(&pFrame->m_Globe.aFunctionList);
	m_LocDbHandler.Db_Read_IWUserProfile(&pFrame->m_Globe.aProfileList);

	CGlobeVar::ST_PwdPolicy stTmp;
	if (pApp->m_OIUserProfileCfg.GetIWPwdPolicy(&stTmp) != TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "User Login";
		ErrorDlg.m_sMsg = "Password policy load failed !";
		ErrorDlg.DoModal();

		lPasswordExpiryDays = PASSWORD_EXPIRY_DAYS;
		lPasswordExpiryDaysW = PASSWORD_EXPIRY_DAYS_W;
		lLoginRetryLimitation = LOGIN_RETRY_LIMITATION;
	}
	else {
		lPasswordExpiryDays = stTmp.lPasswordExpiryDays;
		lPasswordExpiryDaysW = stTmp.lPasswordExpiryDaysW;
		lLoginRetryLimitation = stTmp.lLoginRetryLimitation;
	}

	if (lPasswordExpiryDays < 0) lPasswordExpiryDays = PASSWORD_EXPIRY_DAYS;
	if (lPasswordExpiryDaysW < 0) lPasswordExpiryDaysW = PASSWORD_EXPIRY_DAYS_W;
	if (lLoginRetryLimitation < 0) lLoginRetryLimitation = LOGIN_RETRY_LIMITATION;
}

/*************************************************************************
 *
 * LoadUserZoneInfo()
 *
 * Parameters:
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  To load user Zone infomation
 *
 *
 ************************************************************************/
void CFrontPageDlg::LoadUserZoneInfo()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	for (int m=0; m<NoOfZone; m++)
	{
		CLogin::m_bZone[m] = ZONE_FREE;
	}

	ASSERT(pApp->pMiscHandling != NULL);
	pApp->pMiscHandling->LoadUserList();
	int nSize = pApp->pMiscHandling->ZoneIwUserInfoBuffer.GetSize();
	int nZoneSize;
	for (int i=0; i<nSize; i++)
	{
		nZoneSize = pApp->pMiscHandling->ZoneIwUserInfoBuffer[i].Zone.length();
		for (int k=0; k<nZoneSize; k++)
		{
			int zone = pApp->pMiscHandling->ZoneIwUserInfoBuffer[i].Zone[k];
			if ((zone >= 0) && (zone < NoOfZone))
				CLogin::m_bZone[zone] = ZONE_OCCUPIED;
		}
	}
}

/*************************************************************************
 *
 * LoginSucess()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * void
 *
 * Description:
 *  After a operator has already logged in one iw, shall make all these global variables
 *  only after the operator successfully logged in.
 * 	Make these variables globally available:
 *  sUserID; nZoneNo; sUserProfile; sProfileDesc; training_flag
 *
 ************************************************************************/
void CFrontPageDlg::LoginSuccess()
{
	CIWApp* pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
    CIWErrorLog log;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	BOOL bResult (FALSE);
	short training_flag;
	CFunctionControl func_ctl; // get user desc, profile id,

	BOOL bTraining = func_ctl.IsTrainingMode();
	if (bTraining == TRUE)
	{
		training_flag = 1;
	}
	else
	{
		training_flag = 0;
	}

	CString sUserProfile = func_ctl.GetUserProfileID(pFrame->m_Globe.sCurrentUserID);
	CString sProfileDesc = func_ctl.GetUserProfileDesc(pFrame->m_Globe.sCurrentUserID);

	bResult = pCorbaClient->Login(
		pFrame->m_Globe.sCurrentUserID,
		pApp->wKStnId,
		//loginDlg.m_bZone,
		pLoginDlg->m_bZone,
		pFrame->m_Globe.stInitZone.iTotalItems,
		sUserProfile,
		sProfileDesc,
		training_flag
		);

	if (bResult == FALSE)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Operator already logged in.";
		Dlg.nType = 1;
		Dlg.DoModal();
		bProperUser = FALSE;

		delete pLoginDlg;
		pLoginDlg = NULL;
		return;
    }

	pApp->sUserID = pFrame->m_Globe.sCurrentUserID;
	pApp->nZoneNo = pFrame->m_Globe.stInitZone.iTotalItems;
	pApp->sUserProfile = sUserProfile;
	pApp->sProfileDesc = sProfileDesc;
	pApp->training_flag = training_flag;
	pApp->SetLoginStatus(true);
}

/*************************************************************************
 *
 * IsUserFound()
 *
 * Parameters:
 *
 * CString  sUserID          - User ID
 *
 * CString  sPassword        - password
 *
 * BOOL    bCorrectpwd       - True if password id valid
 *
 *
 * Return Value:
 *
 * BOOL             - TRUE if user ID is valid , FALSE otherwise
 *
 * Description:
 *  To check whether this user account is blocked or not
 *  To check password expired or not
 *
 *
 ************************************************************************/
BOOL CFrontPageDlg::IsUserFound(CString sUserID, CString sPassword, BOOL &bCorrectPwd)
{
	BOOL bFoundUser(FALSE);
	CIWApp* pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString sDecryptedPwd = "";

	long lExpiration = lPasswordExpiryDays * 24 * 60 * 60; //90 days
	long lReminder = lPasswordExpiryDaysW * 24 * 60 * 60; //83 days

	int i, iSize = pFrame->m_Globe.aUserList.GetSize();
	for (i = 0; i < iSize; i++) {
		if (pFrame->m_Globe.aUserList[i].sUSER_ID == sUserID) {
			bFoundUser = TRUE;
			CCrypto m_Crypto;
			sDecryptedPwd = pFrame->m_Globe.aUserList[i].sPASSWORD;
			m_Crypto.pData = &sDecryptedPwd;
			CString sRetStr = m_Crypto.DecryptStr();
			if (sRetStr != "OK") {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "User Login";
				ErrorDlg.m_sMsg = "Password decrypt failed !\n" + sRetStr;
				ErrorDlg.DoModal();
				sDecryptedPwd = "";
			}
			if ((sPassword == sDecryptedPwd) && (sDecryptedPwd.GetLength() > 0)) {
				bCorrectPwd = TRUE;
				pFrame->m_Globe.sCurrentUserID = sUserID;
				DelUserLoginRecord(sUserID);

				if (pFrame->m_Globe.aUserList[i].rBlocked != 0) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.nType = 1;
					ErrorDlg.m_sMsg = "This user account has been blocked! \n Please talk to the DO.";
					ErrorDlg.DoModal();
					bCorrectPwd = FALSE;
					break;
				}

				CTime t = CTime::GetCurrentTime();
				long lTimeDifference = t.GetTime() - pFrame->m_Globe.aUserList[i].lLAST_PWD_DATE;

				if (lTimeDifference > lExpiration) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "User Login";
					ErrorDlg.nType = 3;
					CString str = "";
					str.Format("This password has been used for %d days or more, now you must change it !",
						   	lPasswordExpiryDays);
					ErrorDlg.m_sMsg = str;
					ErrorDlg.DoModal();

					CChangeUserPwdDlg changeUserPwdDlg;
					int nRes = changeUserPwdDlg.DoModal();
					if (nRes != IDOK) {
						bCorrectPwd = FALSE;
					}
					break;
				}

				if (lTimeDifference > lReminder) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "IW Reminder";
					ErrorDlg.nType = 3;
					CString str = "";
					str.Format("This password has been used for almost %d days, please change it! \nOtherwise, your account will be suspended on \n%s",
							lPasswordExpiryDays,
							CMappingBuffer::ConvertTimeToString(pFrame->m_Globe.aUserList[i].lLAST_PWD_DATE + lExpiration));
					ErrorDlg.m_sMsg = str;
					ErrorDlg.DoModal();
				}
			}
			else {
				if (CHECK_USER_PASSWORD) {
					bFoundUser = FALSE;
				}
				else {
					bCorrectPwd = TRUE;
				}
			}
			break;
		}
	}

	return bFoundUser;
}

/*************************************************************************
 *
 * IsUserValidForCurrentMode()
 *
 * Parameters:
 *
 *
 * Return Value:
 *
 * BOOL             - TRUE if user ID is valid , FALSE otherwise
 *
 * Description:
 *  To check whether this user account is valid or not ,for current mode.
 *
 *
 *
 ************************************************************************/
BOOL CFrontPageDlg::IsUserValidForCurrentMode()
{
	CIWApp* pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CFunctionControl func_ctl; // get user desc, profile id,
	CString sUserID = pFrame->m_Globe.sCurrentUserID;
	BOOL bRes(FALSE);

	if (pApp->nCurrentWorkMode == PLATFORM_MODE) {
		if (func_ctl.IsPCMModeUser(sUserID) == TRUE) {
			bRes = TRUE;
		}
		else {
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "This user can not work under Platform Mode.";
			Dlg.nType = 1;
			Dlg.DoModal();

			bRes = FALSE;
		}
	}

	if (pApp->nCurrentWorkMode == FALLBACK_MODE) {
		if (func_ctl.IsFCMModeUser(sUserID) == TRUE) {
			bRes = TRUE;
		}
		else {
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "This user can not work under Fallback Mode.";
			Dlg.nType = 1;
			Dlg.DoModal();

			bRes = FALSE;
		}
	}

	return bRes;
}
