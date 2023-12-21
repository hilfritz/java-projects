// Login.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:23
	filename: 	C:\IW\Login.cpp
	file path:	C:\IW
	file base:	Login
	file ext:	cpp
	Company:    CET Technologies Pte Ltd
	author:		ZhouLiang
	modified:   Yinghe
	purpose:
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Login.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLogin dialog

unsigned short CLogin::m_bZone[NoOfZone];

CLogin::CLogin(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CLogin::IDD, pParent)
{
	//{{AFX_DATA_INIT(CLogin)
	m_userLoginPassWord = _T("");
	m_UserID = _T("");
	//}}AFX_DATA_INIT

	for (int i=0;i<NoOfZone;i++)
	{
		m_bZone[i] = ZONE_FREE;
	}

	CButton* buttonPtrList[NoOfZone] = {
		&m_CtlZoneTunnel,
		&m_CtlZone1,
		&m_CtlZone2,
		&m_CtlZone3,
		&m_CtlZone4,
		&m_CtlZone5,
		&m_CtlZone6,
		&m_CtlZoneFCT, 
		&m_CtlZoneWVT,         //WangDa added for WVT version
		&m_CtlZoneSGT,		   //Zhenbiao added for SGT version 2014-05-28
		&m_CtlEAC50,
		&m_CtlEAC51,
		&m_CtlEAC52,
		&m_CtlEAC53,
		&m_CtlEAC54,
		&m_CtlEAC55,
		&m_CtlEAC56,
		&m_CtlEAC57,
		&m_CtlEAC58,
		&m_CtlEAC59
	};
	m_zoneManager.MapZoneButtonList(buttonPtrList, NoOfZone);
}

void CLogin::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CLogin)
	DDX_Control(pDX, IDC_CHECK_ZONE6, m_CtlZone6);
	DDX_Control(pDX, IDC_CHECK_ZONE5, m_CtlZone5);
	DDX_Control(pDX, IDC_CHECK_ZONE4, m_CtlZone4);
	DDX_Control(pDX, IDC_CHECK_ZONE3, m_CtlZone3);
	DDX_Control(pDX, IDC_CHECK_ZONE2, m_CtlZone2);
	DDX_Control(pDX, IDC_CHECK_ZONE1, m_CtlZone1);
	DDX_Control(pDX, IDC_LOGINID, m_userLoginName);
	DDX_Text(pDX, IDC_EDIT_PASSWORD, m_userLoginPassWord);
	DDX_Text(pDX, IDC_LOGINID, m_UserID);
	DDX_Control(pDX, IDC_CHECK_ZONETUNNEL, m_CtlZoneTunnel);
	DDX_Control(pDX, IDC_CHECK_SHORTTUNNEL, m_CtlZoneFCT);
	DDX_Control(pDX, IDC_CHECK_SHORTTUNNEL2,m_CtlZoneWVT);  //WangDa added for WVT version
	DDX_Control(pDX, IDC_CHECK_SHORTTUNNEL3, m_CtlZoneSGT);	//Zhenbiao added for SGT version 2014-05-28
	DDX_Control(pDX, IDC_CHECK_EAC50, m_CtlEAC50);
	DDX_Control(pDX, IDC_CHECK_EAC51, m_CtlEAC51);
	DDX_Control(pDX, IDC_CHECK_EAC52, m_CtlEAC52);
	DDX_Control(pDX, IDC_CHECK_EAC53, m_CtlEAC53);
	DDX_Control(pDX, IDC_CHECK_EAC54, m_CtlEAC54);
	DDX_Control(pDX, IDC_CHECK_EAC55, m_CtlEAC55);
	DDX_Control(pDX, IDC_CHECK_EAC56, m_CtlEAC56);
	DDX_Control(pDX, IDC_CHECK_EAC57, m_CtlEAC57);
	DDX_Control(pDX, IDC_CHECK_EAC58, m_CtlEAC58);
	DDX_Control(pDX, IDC_CHECK_EAC59, m_CtlEAC59);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CLogin, CDialog)
	//{{AFX_MSG_MAP(CLogin)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLogin message handlers

BOOL CLogin::OnInitDialog()
{
	CControllableDialog::OnInitDialog();

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	CString m_sTitle;
	m_sTitle = ((CIWApp*)AfxGetApp())->wKStnId;
	m_sTitle = m_sTitle +" Login";
	SetWindowText(m_sTitle);

	for (int i = 0; i < NoOfZone; ++i)
	{
		if (m_bZone[i] == ZONE_OCCUPIED)
			m_zoneManager.GetZoneButton(i)->EnableWindow(FALSE);
	}

	return TRUE;  // return TRUE uless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CLogin::OnOK()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CFunctionControl func_ctl;

	m_userLoginName.GetWindowText(pFrame->m_Globe.sCurrentUserID);
	CString sTitle;
	BOOL bResult (FALSE);
	int	i, j = 0;
	// Leong HC - 06/10
	int	iSelectedZoneNum = 0;
	bool bZoneABSelected(false);
	bool bEACZoneSelected(false);
	std::vector<CString> zoneVec;

	UpdateData(TRUE);

	sTitle = pFrame->strOTitle;
	if (pApp->nCurrentWorkMode == PLATFORM_MODE)
	{
		sTitle = sTitle + " Mode: Platform/";
	}
	if (pApp->nCurrentWorkMode == FALLBACK_MODE)
	{
		sTitle = sTitle + " Mode: Fallback/";
	}

	for (i = 0; i < NoOfZone; ++i)	
	{
		if (m_zoneManager.GetZoneButton(i)->GetCheck() == 1) {
			m_bZone[i] = ZONE_SELECTED;
			iSelectedZoneNum++;
			if (i == ZoneManager::PreProcessZone(TUNNEL_ZONE)) {
				zoneVec.push_back("CTE Tunnel");
				log.Message("CLogin::OnOK()-Zone selected", "CTE Tunnel");
			}
			else if (i == ZoneManager::PreProcessZone(FCT_ZONE)) {;
				zoneVec.push_back("FCT");
				log.Message("CLogin::OnOK()-Zone selected", "FCT");
			}
			else if (i == ZoneManager::PreProcessZone(WVT_ZONE)) {
				zoneVec.push_back("WVT");
				log.Message("CLogin::OnOK()-Zone selected", "WVT");
			}
			else if (i == ZoneManager::PreProcessZone(SGT_ZONE)) {
				zoneVec.push_back("SGT");
				log.Message("CLogin::OnOK()-Zone selected", "SGT");
			}
			else if ((i >= ZoneManager::PreProcessZone(EAC_50)) && (i <= ZoneManager::PreProcessZone(EAC_59))) {
				CString sEACNo;
				sEACNo.Format("EAC %d", (i+40));
				zoneVec.push_back(sEACNo);

				bEACZoneSelected = true;

				log.Message("CLogin::OnOK()-Zone selected", sEACNo);
			}
			else {
				CString sZoneNo;
				sZoneNo.Format("Zone %d", i);
				zoneVec.push_back(sZoneNo);

				log.Message("CLogin::OnOK()-Zone selected", sZoneNo);
			}
		}
	}

	if (((CButton*)GetDlgItem(IDC_RADIO_ZoneA))->GetCheck()) {
		bZoneABSelected = true;
		//iSelectedZoneNum++;
		log.Message("CLogin::OnOK()","Zone A selected");
	}

	if (((CButton*)GetDlgItem(IDC_RADIO_ZoneB))->GetCheck()) {
		bZoneABSelected = true;
		//iSelectedZoneNum++;
		log.Message("CLogin::OnOK()","Zone B selected");
	}

	std::vector<CString>::iterator it;
	int ii = 0;
	for(it = zoneVec.begin(); it != zoneVec.end(); ++ it)
	{
		if (ii==0)
		{
			sTitle += *it;
		} else {
			sTitle += "|";
			sTitle += *it;
		}
		
		ii++;
	}

	//sTitle = sTitle+ zoneDesc;

	if (func_ctl.IsFunctionValid("DEV_DEBUG"))
		sTitle = sTitle + " Build date = " + __DATE__ + " " + __TIME__;
	pFrame->SetWindowText(sTitle);

	pFrame->m_Globe.stInitZone.iTotalItems = iSelectedZoneNum;
	CString strZone;

	for (i=0; i<NoOfZone; i++) {
		if (m_bZone[i] == ZONE_SELECTED)
		{
			if (i == ZoneManager::PreProcessZone(TUNNEL_ZONE))
				strZone.Format("%d", TUNNEL_ZONE);
			else if (i == ZoneManager::PreProcessZone(FCT_ZONE))
				strZone.Format("%d", FCT_ZONE);
			else if (i == ZoneManager::PreProcessZone(WVT_ZONE))
				strZone.Format("%d", WVT_ZONE);
			else if (i == ZoneManager::PreProcessZone(SGT_ZONE))
				strZone.Format("%d", SGT_ZONE);
			else if ((i >= ZoneManager::PreProcessZone(EAC_50)) && (i <= ZoneManager::PreProcessZone(EAC_59)))
				strZone.Format("%d", (i+40));
			else
				strZone.Format("%d", i);
			pFrame->m_Globe.stInitZone.sZoneID[j++] = strZone;
		}
	}

	if (func_ctl.IsZoneBased() == TRUE)
	{
		log.Message("CLogin::OnOK()","Zone-based user detected");
	}

	if (bZoneABSelected && !bEACZoneSelected)
	{
		log.Message("CLogin::OnOK()","Zone A or B selected without selecting nay EACs");
	}

	if (iSelectedZoneNum == 0)
	{
		log.Message("CLogin::OnOK()","No specific zone selected");
	}

	/*
	judge Zone based first, if the operator is zone based,
	but does not select any zone, shall not allow the operator
	to log in
	*/
	if ((func_ctl.IsZoneBased() == TRUE) && ( iSelectedZoneNum == 0) && !bZoneABSelected) //  Zone based
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please select a zone to log in.";
		Dlg.nType = 1;
		Dlg.DoModal();
	}
	else if ((func_ctl.IsZoneBased() == TRUE) && bZoneABSelected && !bEACZoneSelected)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please select at least one EAC to log in.";
		Dlg.nType = 1;
		Dlg.DoModal();
	}
	else
	{
		CDialog::OnOK();
	}

}

void CLogin::OnCancel()
{
	CDialog::OnCancel();
}

void CLogin::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

