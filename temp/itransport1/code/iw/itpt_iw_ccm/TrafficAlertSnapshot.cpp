// TrafficAlertSnapshot.cpp: implementation of the TrafficAlertSnapshot class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TrafficAlertSnapshot.h"
#include "TrafficAlertView.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//Time out in seconds
#define SNAPSHOT_WAIT_TIMEOUT 20 
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

TrafficAlertSnapshot::TrafficAlertSnapshot(CWnd* pParent /*= NULL*/) :
	CDialog(TrafficAlertSnapshot::IDD, pParent), iCounter(0),
	bReadyToDraw(false)

{
	m_loadingStatus = "Loading image snapshot...";
	m_pImage = NULL;
	m_pParent = (CTrafficAlertView*)pParent;
}

TrafficAlertSnapshot::~TrafficAlertSnapshot()
{
	delete m_pImage;
}

BOOL TrafficAlertSnapshot::OnInitDialog() 
{
	CDialog::OnInitDialog();

	m_saveBtn.EnableWindow(FALSE);
	SetTimer(0, 1000, NULL);
	return TRUE;
}

BEGIN_MESSAGE_MAP(TrafficAlertSnapshot, CDialog)
	ON_WM_CLOSE()
	ON_WM_PAINT()
	ON_WM_TIMER()
	ON_BN_CLICKED(IDC_SAVE, OnSave)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
END_MESSAGE_MAP()

void TrafficAlertSnapshot::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	DDX_Control(pDX, IDC_SNAPSHOT, m_imageBox);
	DDX_Control(pDX, IDC_SAVE, m_saveBtn);
	DDX_Control(pDX, IDC_CLOSE, m_closeBtn);
	DDX_Control(pDX, IDC_COMMONDIALOG1, m_saveFileDlg);
}

bool TrafficAlertSnapshot::WriteToFile(CString path, char *buffer, int len)
{
	CIWErrorLog log;
	log.Message("CCorbaIwServerImpl::WriteToFile() starts", "");
	CFile file;
	if (file.Open(path, CFile::modeCreate | CFile::modeWrite) == TRUE)
	{
		try {
			file.Write(buffer, len);
		}
		catch (CException* e)
		{
			TCHAR szCause[255];
			e->GetErrorMessage(szCause, 255);
			CString sOutput = "Failed to write traffic alert snapshot to file";
			sOutput += szCause;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = sOutput;
			ErrorDlg.DoModal();
			e->Delete();
			file.Close();
			return false;
		}
		file.Close();
		log.Message("CCorbaIwServerImpl::WriteToFile() ends", "File written");
		return true;
	}
	else
	{
		file.Close();
		log.Error("CCorbaIwServerImpl::WriteToFile() ends", "File written error");
		return false;
	}
}

bool TrafficAlertSnapshot::SaveSnapShot(::itransport::byteSeq _snapshotFile)
{
	CIWErrorLog log;
	log.MessageFormat("TrafficAlertSnapshot::SaveSnapShot", "length = %s", StringUtil::toString((long)_snapshotFile.length()));
	try
	{
		char* buf = new char[_snapshotFile.length()];
		for (int i = 0; i < _snapshotFile.length(); ++i)
			buf[i] = _snapshotFile[i];
		log.Message("CCorbaIwServerImpl::OC_ReturnImageSnapshot()", "before writing to file");

		CString snapShotDir = CGlobeVar::CCM_PATH + "temp";
		if (GetFileAttributes(snapShotDir) == INVALID_FILE_ATTRIBUTES)
		{
			CreateDirectory(snapShotDir, NULL);
		}

		WriteToFile(snapShotDir + "\\snapshot.jpg", buf, _snapshotFile.length());
		delete[] buf;
	}
	catch (...)
	{
		log.InsertExceptionError("CCorbaIwServerImpl::OC_ReturnImageSnapshot()", "Failed to write to file");
		return false;
	}
	
	return true;
}

void TrafficAlertSnapshot::PostNcDestroy()
{
	CDialog::PostNcDestroy();
	if (m_pParent == NULL)
		AfxMessageBox("My parent is null");
	else
		m_pParent->OnSnapshotDlgClosed(0, 0);
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	
	pFrame->m_Globe.SetSnapshotStatus(false);
	delete this;
}

void TrafficAlertSnapshot::OnClose()
{
	//CDialog::OnClose();
	//Don't call base class's OnClose()
	DestroyWindow();
}

void TrafficAlertSnapshot::OnTimer(UINT nIDEvent)
{
	iCounter++;
	m_loadingStatus.Format("Waiting for reply from EA. Time out in %d seconds...", SNAPSHOT_WAIT_TIMEOUT - iCounter);

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	
	if (pFrame->m_Globe.IsSnapshotReceived())
	{
		KillTimer(0);
		ShowSnapshot();
		m_saveBtn.EnableWindow(TRUE);
	}
	else if (iCounter == SNAPSHOT_WAIT_TIMEOUT)
	{
		KillTimer(0);
		m_loadingStatus = "Loading snapshot timeout!";
	}
	Invalidate();
	UpdateWindow();
	CDialog::OnTimer(nIDEvent);
}

void TrafficAlertSnapshot::ShowSnapshot()
{
	bReadyToDraw = true;
	CString picPath = CGlobeVar::CCM_PATH + "temp\\snapshot.jpg";
	LPWSTR wc_path = new WCHAR[picPath.GetLength()+1];
	StringUtil::S2W(picPath, wc_path);

	delete m_pImage;
	m_pImage = new Image(wc_path);
	delete[] wc_path;

	int height = m_pImage->GetHeight();
	int width = m_pImage->GetWidth();
}

void TrafficAlertSnapshot::OnPaint()
{
	CPaintDC dc(this); // device context for painting
	CRect rect;
	GetClientRect( &rect );
	if (bReadyToDraw)
	{
		Graphics graphics(dc.m_hDC);
		if (m_pImage != NULL)
		{
			CRect borderRect;
			m_imageBox.GetWindowRect(borderRect);
			ScreenToClient(borderRect);
			Rect rect2(borderRect.left + 5, borderRect.top + 8, borderRect.right - borderRect.left - 10, borderRect.bottom - borderRect.top - 14);
			graphics.DrawImage(m_pImage, rect2, 0, 0,
					m_pImage->GetWidth(), m_pImage->GetHeight(),
					UnitPixel, NULL, NULL, NULL);
		}
	}
	else
	{
		dc.SetBkMode(TRANSPARENT);
		dc.SetTextAlign( TA_BASELINE | TA_CENTER );
		dc.TextOut( rect.right / 2, rect.bottom / 2, 
				m_loadingStatus, m_loadingStatus.GetLength() );
	}
	// Do not call CWnd::OnPaint() for painting messages
}

void TrafficAlertSnapshot::OnSave()
{
	m_saveFileDlg.SetFlags(0x4); // hide read only box
	m_saveFileDlg.SetFilter("Images Files (*.jpg)|*.jpg|All Files (*.*)|*.*");
	m_saveFileDlg.SetFileName("");
	m_saveFileDlg.ShowSave();

	CString str = m_saveFileDlg.GetFileName();
	if (!::CopyFile(CGlobeVar::CCM_PATH + "temp\\snapshot.jpg", str, TRUE))
		AfxMessageBox("Failed to save image file. Error code = " + StringUtil::toString((long)::GetLastError()));
}
