// MessengerDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "MessengerDlg.h"
#include "messengerHandling.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define RELOAD_RECIPIENT_LIST_TIMER 0
#define SEND true
#define RECEIVE false

/////////////////////////////////////////////////////////////////////////////
// CMessengerDlg dialog


CMessengerDlg::CMessengerDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CMessengerDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CMessengerDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	m_parent = pParent;
}


void CMessengerDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CMessengerDlg)
	DDX_Control(pDX, IDC_SWITCH_RECIPIENT, m_switchRecipientChk);
	DDX_Control(pDX, IDC_SEND_MESSAGE_EDIT, m_sendMsgEdit);
	DDX_Control(pDX, IDC_MESSAGES_EDIT, m_messagesEdit);
	DDX_Control(pDX, IDC_RECIPIENT_LIST, m_recipientList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CMessengerDlg, CDialog)
	//{{AFX_MSG_MAP(CMessengerDlg)
	ON_BN_CLICKED(IDC_SEND_BTN, OnSendBtn)
	ON_BN_CLICKED(IDC_SEND_ALL_BTN, OnSendAllBtn)
	ON_BN_CLICKED(IDC_CLOSE_BTN, OnCloseBtn)
	ON_WM_TIMER()
	ON_WM_CTLCOLOR()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMessengerDlg message handlers

BOOL CMessengerDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	CenterWindow(m_parent);
	ReloadRecipentList();
	SetTimer(RELOAD_RECIPIENT_LIST_TIMER, 10*1000, NULL);
	m_switchRecipientChk.SetCheck(BST_CHECKED);
	
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CMessengerDlg::OnSendBtn() 
{
	CString sendMsg, infoText;
	m_sendMsgEdit.GetWindowText(sendMsg);

	CStringArray iwList;
	GetSelectedIWs(iwList);

	if (iwList.GetSize() == 0)
	{
		AfxMessageBox("Please select at least one recipient before sending");
		return;
	}

	AppendMessage(iwList, sendMsg, SEND, CMessengerHandling::SendMessage(iwList, sendMsg));

	m_sendMsgEdit.SetWindowText("");
}

void CMessengerDlg::OnSendAllBtn() 
{
	CString sendMsg, infoText;
	m_sendMsgEdit.GetWindowText(sendMsg);

	CStringArray iwList;
	GetAllIWs(iwList);

	if (iwList.GetSize() != 0)
		AppendMessage(iwList, sendMsg, SEND, CMessengerHandling::SendMessage(iwList, sendMsg));
	m_sendMsgEdit.SetWindowText("");
}

void CMessengerDlg::OnCloseBtn() 
{
	DestroyWindow();
}

void CMessengerDlg::PostNcDestroy() 
{
	CDialog::PostNcDestroy();
	((CMainFrame*)m_parent)->m_pMessengerDlg = NULL;
	delete this;
}

void CMessengerDlg::ReceiveMessage(CString sourceIw, CString msg)
{
	CStringArray iwList;
	iwList.Add(sourceIw);
	AppendMessage(iwList, msg, RECEIVE);
	m_sendMsgEdit.SetFocus();

	if (m_switchRecipientChk.GetCheck() == BST_CHECKED)
	{
		int index = m_recipientList.FindStringExact(-1, sourceIw);
		m_recipientList.SetSel(-1, FALSE);
		if (index != -1)
			m_recipientList.SetSel(index, TRUE);
	}
}

void CMessengerDlg::OnTimer(UINT nIDEvent) 
{
	CDialog::OnTimer(nIDEvent);
	if (nIDEvent == RELOAD_RECIPIENT_LIST_TIMER)
	{
		ReloadRecipentList();
	}
}

/* Only use this method to manipulate messages edit box */
void CMessengerDlg::AppendMessage(CStringArray& iwList, CString msg, bool sendReceiveFlag, bool successFlag)
{
	CTime myTime = CTime::GetCurrentTime();
	time_t time = myTime.GetTime();
	CString curTime = CMappingBuffer::ConvertTimeToString(time);

	CString toFrom;
	if (sendReceiveFlag) {
		if (successFlag)
			toFrom = " - Message sent to ";
		else
			toFrom = " - Message failed to send to ";
	}
	else
		toFrom = " - Message received from ";

	CString infoText;
	StringUtil::Join(infoText, ", ", iwList);

	CString appendedMsg = curTime + toFrom + infoText + ":\r\n" +
		msg; 

	CString curMsg;
	m_messagesEdit.GetWindowText(curMsg);
	if (curMsg == "")
		m_messagesEdit.SetWindowText(appendedMsg);
	else
		m_messagesEdit.SetWindowText(curMsg + "\r\n\r\n" + appendedMsg);

	//Scroll to bottom
	m_messagesEdit.LineScroll(m_messagesEdit.GetLineCount());
}

static bool IsPartOf(const CString& text, const CStringArray& array)
{
	for (int i = 0; i < array.GetSize(); ++i)
		if (text == array.GetAt(i))
			return true;
	return false;
}

void CMessengerDlg::ReloadRecipentList()
{
	CStringArray lastIwList, iwList;
	GetSelectedIWs(lastIwList);
	CMessengerHandling::GetCurrentOnlineUserList(iwList);

	m_recipientList.ResetContent();
	if (iwList.GetSize() != 0)
	{
		for (int i = 0; i < iwList.GetSize(); ++i)
		{
			m_recipientList.AddString(iwList.GetAt(i));
		}
		for (i = 0; i < iwList.GetSize(); ++i)
			if (IsPartOf(iwList.GetAt(i), lastIwList))
				m_recipientList.SetSel(i);
	}
}

/** 
 * @brief Fill iwList with currently selected IWs
 * 
 * @param iwList
 */
void CMessengerDlg::GetSelectedIWs(CStringArray& iwList)
{
	CArray<int, int> aryListBoxSel;
	int nCount = m_recipientList.GetSelCount();
	aryListBoxSel.SetSize(nCount);
	m_recipientList.GetSelItems(nCount, aryListBoxSel.GetData());

	iwList.RemoveAll();
	CString text;
	for (int i = 0; i < aryListBoxSel.GetSize(); ++i)
	{
		m_recipientList.GetText(aryListBoxSel[i], text);
		iwList.Add(text);
	}
}

void CMessengerDlg::GetAllIWs(CStringArray& iwList)
{
	int nCount = m_recipientList.GetCount();

	iwList.RemoveAll();
	CString text;
	for (int i = 0; i < nCount; ++i)
	{
		m_recipientList.GetText(i, text);
		iwList.Add(text);
	}
}

BOOL CMessengerDlg::PreTranslateMessage(MSG* pMsg) 
{
	if ( pMsg->message == WM_KEYDOWN && pMsg->wParam == VK_RETURN )	
	{
		OnSendBtn();
	}

	return CDialog::PreTranslateMessage(pMsg);
}

HBRUSH CMessengerDlg::OnCtlColor(CDC* pDC, CWnd* pWnd, UINT nCtlColor) 
{
	HBRUSH hbr = CDialog::OnCtlColor(pDC, pWnd, nCtlColor);

	if ((pWnd->GetDlgCtrlID() == IDC_MESSAGES_EDIT ))
	{
		pDC->SetTextColor(RGB(0,0,0));
		pDC->SetBkColor(RGB(255,255,255));

		hbr = (HBRUSH)GetStockObject(WHITE_BRUSH);
	}

	return hbr;
}
