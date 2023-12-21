// VmsLibImport.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "VmsLibImport.h"
#include "MainFrm.h"

#define TIME_OUT_INTERVAL	300000

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;
static CString sVmsFile;

/////////////////////////////////////////////////////////////////////////////
// CVmsLibImport dialog


CVmsLibImport::CVmsLibImport(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CVmsLibImport::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVmsLibImport)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CVmsLibImport::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVmsLibImport)
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDC_BTN_LOAD_FILE, m_Load);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_COMMONDIALOG1, m_cd1);
	DDX_Control(pDX, IDC_PROGRESS, m_progress);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CVmsLibImport, CDialog)
	//{{AFX_MSG_MAP(CVmsLibImport)
	ON_BN_CLICKED(IDC_BTN_LOAD_FILE, OnBtnLoadFile)
	ON_BN_CLICKED(IDCANCEL, OnCancel)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	ON_WM_TIMER()
	ON_MESSAGE(WM_USER_RESET_PROGRESS, OnResetProgress)
	ON_MESSAGE(WM_USER_INC_PROGRESS, OnIncProgress)
	ON_MESSAGE(WM_USER_IMPORT_COMPLETED, OnImportCompleted)
	ON_MESSAGE(WM_USER_EXPORT_COMPLETED, OnExportCompleted)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CVmsLibImport message handlers

BOOL CVmsLibImport::OnInitDialog()
{
	CControllableDialog::OnInitDialog();
	m_hWnd = GetSafeHwnd();

	Log.TraceFormat("CVmsLibImport::OnInitDialog()", "Mode - [%s]", sMode);

	// TODO: Add extra initialization here
	m_pWorkerThread = NULL;
	if (sMode == "Exp") {
		this->SetWindowText(_T("VMS Library Export"));
		ExportHandler();
	}

	m_Apply.EnableWindow(FALSE);
	m_Edit1.SetLimitText(2000000);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CVmsLibImport::OnBtnLoadFile()
{
	sImprotFilePath = GetFilePath();
	if (!sImprotFilePath.IsEmpty()) {
		ImportHandler();
	}
}

BOOL CVmsLibImport::ReadVmsFile(CString sFilePath)
{
	BOOL bRet = FALSE;
	sVmsFile = "";
	CFile m_File;
	int i = 0;
	char pbuf[5000];

	if (m_File.Open(sFilePath, CFile::modeRead) == TRUE) {
		try {
			do {
				i = m_File.Read(pbuf, 4096);
				if (i > 0) {
					pbuf[i] = '\0';
					sVmsFile += pbuf;
				}
			}
			while (i > 0);
			bRet = TRUE;
		}
		catch (CException* e) {
			TCHAR szCause[255];
			e->GetErrorMessage(szCause, 255);
			CString sOutput = "VMS Library Import Exception: ";
			sOutput += szCause;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Import";
			ErrorDlg.m_sMsg = sOutput;
			ErrorDlg.DoModal();
			e->Delete();
			bRet = FALSE;
		}
		m_File.Close();
	}

	return bRet;
}

BOOL CVmsLibImport::WriteVmsFile(CString sFilePath)
{
	BOOL bRet = FALSE;
	CFile m_File;

	if (m_File.Open(sFilePath, CFile::modeCreate|CFile::modeReadWrite|CFile::modeNoTruncate) == TRUE) {
		try {
			CString str;
			int i, iSize = aList.GetSize();
			for (i = 0; i < iSize; i++) {
				str = aList[i] + "\r\n";
				m_File.WriteHuge(str, str.GetLength());
			}
			m_File.Flush();
			bRet = TRUE;
		}
		catch (CException* e) {
			TCHAR szCause[255];
			e->GetErrorMessage(szCause, 255);
			CString sOutput = "VMS Library Export Exception: ";
			sOutput += szCause;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Export";
			ErrorDlg.m_sMsg = sOutput;
			ErrorDlg.DoModal();
			e->Delete();
			bRet = FALSE;
		}
		m_File.Close();
	}

	return bRet;
}

void CVmsLibImport::OnOK()
{
	COIVmsLibConfig m_OIVmsLibConfig;

	CString str;
	char cLine[250];
	int i, j, iSize = m_Edit1.GetLineCount();

	aList.RemoveAll();
	for (i = 0; i < iSize; i++) {
		j = m_Edit1.GetLine(i, cLine, 250);
		cLine[j] = '\0';
		str = cLine;
		str.TrimRight();
		if (str.GetLength() > 0) aList.Add(str);
	}

	if (m_OIVmsLibConfig.Import_VMSLibrary(pFrame->m_Globe.sCurrentUserID, &aList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Import";
		ErrorDlg.m_sMsg = "VMS library import failed!";
		ErrorDlg.DoModal();
	}
	else {
		CDialog::OnOK();
	}
}

void CVmsLibImport::ImportHandler()
{
	iProgress = 0;
	iThreadRetVal = 0;
	m_Load.EnableWindow(FALSE);
	m_Cancel.EnableWindow(FALSE);

	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "Loading in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);

	m_pWorkerThread = AfxBeginThread(this->Import_VMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	m_pWorkerThread->m_bAutoDelete = FALSE;
	StartThread(m_pWorkerThread);

	Log.Trace("CVmsLibImport::ImportHandler()", "VMS library import worker thread start");
	return;
}

void CVmsLibImport::ExportHandler()
{
	iProgress = 0;
	iThreadRetVal = 0;
	m_Load.EnableWindow(FALSE);
	m_Cancel.EnableWindow(FALSE);


	aList.RemoveAll();
	sUserID = pFrame->m_Globe.sCurrentUserID;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "Exporting in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);

	COIVmsLibConfig m_OIVmsLibConfig;
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.Export_VMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	m_pWorkerThread->m_bAutoDelete = FALSE;
	StartThread(m_pWorkerThread);

	Log.Trace("CVmsLibImport::ExportHandler()", "VMS library export worker thread start");
	return;
}

UINT CVmsLibImport::Import_VMSLibrary(LPVOID pParam)
{
	CVmsLibImport*pThis = (CVmsLibImport*)pParam;
	CString str = pThis->sImprotFilePath;
	if (ReadVmsFile(str) == TRUE) {
		pThis->iThreadRetVal = PROCESS_COMPLETED;
		return PROCESS_COMPLETED;
	}
	else {
		pThis->iThreadRetVal = PROCESS_FAILED;
		return PROCESS_FAILED;
	}
}

void CVmsLibImport::StartThread(CWinThread* pThread)
{
	::ResumeThread(pThread->m_hThread);
}

void CVmsLibImport::TerminateThread(CWinThread* pThread)
{
	::SuspendThread(pThread->m_hThread);
	if(pThread->m_hThread != NULL){
		DWORD lpExitCode;
		::GetExitCodeThread(pThread->m_hThread, &lpExitCode);
		::TerminateThread(pThread->m_hThread, lpExitCode);
		pThread->Delete();
	}
	else {
		Log.Trace("CVmsLibImport::TerminateThread(CWinThread*)", "Thread handler is null.");
	}
}

CString CVmsLibImport::GetFilePath()
{
	CString str = "";
	m_cd1.SetFlags(0x4); // hide read only box
	m_cd1.SetFilter("Text Files (*.txt)|*.txt|All Files (*.*)|*.*");
	m_cd1.SetFileName("");

	if (sMode == "Exp") {
		m_cd1.ShowSave();
	}
	else {
		m_cd1.ShowOpen();
	}

	str = m_cd1.GetFileName();
	return str;
}

void CVmsLibImport::OnCancel()
{
	if(m_pWorkerThread != NULL){
		TerminateThread(m_pWorkerThread);
	}

	Log.TraceFormat("CVmsLibImport::OnCancel()", "Thread return value - [%d]", iThreadRetVal);

	sVmsFile = _T("");
	iThreadRetVal = 0;

	CDialog::OnCancel();
}

void CVmsLibImport::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

BOOL CVmsLibImport::OnHelpInfo(HELPINFO* pHelpInfo)
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {

		HWND
		hwnd=
		HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH,
						HH_DISPLAY_TOPIC,
						NULL);

		if (sMode == "Exp")
		{
		hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/VMS library/Export.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
		}
		else
		{
		hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/VMS library/Import.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
		}
	}

	return(TRUE);
}

void CVmsLibImport::OnTimer(UINT nIDEvent)
{
	if (iProgress == TIME_OUT_INTERVAL/1000){
		NotifyUI(NOTIFY_RESET_PROGRESS);

// 		iThreadRetVal = 99;
// 		KillTimer(0);
// 		Log.Trace("CVmsLibImport::OnTimer(UINT nIDEvent)", "VMS library export worker thread time out ");
	}
	else if (iThreadRetVal > 0){
			KillTimer(0);
		if (sMode == "Exp") {
			NotifyUI(NOTIFY_EXPORT_COMPLETED);
		}else {
			NotifyUI(NOTIFY_IMPORT_COMPLETED);
		}
	}
	else{
		NotifyUI(NOTIFY_INC_PROGRESS);
	}

	CDialog::OnTimer(nIDEvent);
}

void CVmsLibImport::NotifyUI(UINT uNotificationType)
{
	if(::IsWindow( m_hWnd )){
	switch(uNotificationType)
		{
			case NOTIFY_RESET_PROGRESS:
				::PostMessage(m_hWnd, WM_USER_RESET_PROGRESS, 0, 0);
				break;
			case NOTIFY_INC_PROGRESS:
				::PostMessage(m_hWnd, WM_USER_INC_PROGRESS, 0, 0);
				break;
			case NOTIFY_IMPORT_COMPLETED:
				::PostMessage(m_hWnd, WM_USER_IMPORT_COMPLETED, 0, 0);
				break;
			case NOTIFY_EXPORT_COMPLETED:
				::PostMessage(m_hWnd, WM_USER_EXPORT_COMPLETED, 0, 0);
				break;
			default:
				ASSERT(0);
	    }
	}
}

LRESULT CVmsLibImport::OnResetProgress(WPARAM wParam, LPARAM lParam)
{
	iProgress = 0;
	m_progress.SetPos(0);
	return 0;
}

LRESULT CVmsLibImport::OnIncProgress(WPARAM wParam, LPARAM lParam)
{
	iProgress ++;
	m_progress.OffsetPos(1);
	return 0;
}

LRESULT CVmsLibImport::OnImportCompleted(WPARAM wParam, LPARAM lParam)
{
	m_progress.ResetStartTime();
	m_progress.SetPos(TIME_OUT_INTERVAL/1000);

	switch(iThreadRetVal){
	case PROCESS_COMPLETED:
		{
			Log.Trace("CVmsLibImport::OnImportCompleted()", "VMS library import worker thread end");
			m_progress.m_str = "Loading completed";

			m_Edit1.SetWindowText(sVmsFile);
			m_Apply.EnableWindow(TRUE);
			m_Load.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);
		
			m_progress.m_str = "";
			m_progress.SetPos(0);
		}
	break;

	case PROCESS_CANCELLED:
		{
			m_Load.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);

			m_progress.m_str = "User canceled";
			m_progress.SetPos(0);
			CDialog::OnCancel();
		}	
		break;

	case PROCESS_FAILED:
	case PROCESS_TIMEOUT:
		{
			Log.Trace("CVmsLibImport::OnImportCompleted()", "VMS library import failed ! iThreadRetVal =  " + StringUtil::toString(iThreadRetVal));
			m_progress.m_str = "VMS library file read failed!";

			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Import";
			ErrorDlg.m_sMsg = "VMS library file read failed!";
			ErrorDlg.DoModal();
		
			m_Load.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);

			m_progress.m_str = "";
			m_progress.SetPos(0);
		}
		break;
	}

	iThreadRetVal = 0;
	return 0;
}

LRESULT CVmsLibImport::OnExportCompleted(WPARAM wParam, LPARAM lParam)
{
	m_progress.ResetStartTime();
	m_progress.SetPos(TIME_OUT_INTERVAL/1000);

	switch(iThreadRetVal){
	case PROCESS_COMPLETED:
		{
			Log.Trace("CVmsLibImport::OnExportCompleted()", "VMS library export worker thread end");
			m_progress.m_str = "Library exported";

			CString str = GetFilePath();
			if (!str.IsEmpty()) {
				if (WriteVmsFile(str) == FALSE) {
					m_progress.m_str = "VMS library file write failed!";

					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "VMS library export";
					ErrorDlg.m_sMsg = "VMS library file write failed!";
					ErrorDlg.DoModal();
				}
			}
		
			m_progress.m_str = "";
			m_progress.SetPos(0);
		}
		break;
	
	case PROCESS_CANCELLED:
		{
			m_progress.m_str = "User canceled";
			m_progress.SetPos(0);
			CDialog::OnCancel();
		}
		break;
	
	case PROCESS_FAILED:
	case PROCESS_TIMEOUT:
		{
			Log.Trace("CVmsLibImport::OnExportCompleted()", "VMS library export failed ! iThreadRetVal =  " + StringUtil::toString(iThreadRetVal));
			m_progress.m_str = "VMS library file write failed!";

			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Export";
			ErrorDlg.m_sMsg = "VMS library export failed! iThreadRetVal = " + StringUtil::toString(iThreadRetVal);
			ErrorDlg.DoModal();
		
			m_progress.m_str = "";
			m_progress.SetPos(0);
		}
		break;
	}

	iThreadRetVal = 0;
	EndDialog(IDOK);
	return 0;
}
