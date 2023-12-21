// EquipEditCtrlDlg.cpp : implementation file
//
/******************************************************************************************/
/* 								 EquipEditCtrlDlg.cpp 											  */
/*----------------------------------------------------------------------------------------*/
/*	This class is to Edit Equipment control Dialog	in Predefined Plan					  */
/*----------------------------------------------------------------------------------------*/
/* Authors : Yinghe
/*																						  */
/* Created :																			  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "EquipEditCtrlDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEquipEditCtrlDlg dialog
// 

int CEquipEditCtrlDlg::nDlgType =0 ;

CEquipEditCtrlDlg::CEquipEditCtrlDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEquipEditCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEquipEditCtrlDlg)
	//}}AFX_DATA_INIT
}

void CEquipEditCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEquipEditCtrlDlg)
	DDX_Control(pDX, IDC_TAB, m_TabCtl);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEquipEditCtrlDlg, CDialog)
	//{{AFX_MSG_MAP(CEquipEditCtrlDlg)
	ON_MESSAGE(WM_CLOSE_EQT_WINDOW, CloseEqtWindow)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEquipEditCtrlDlg message handlers

void CEquipEditCtrlDlg::InitTab()
{
	CPoint point;
	RECT rc;
	int nPageID = 0;

	m_TabCtl.GetWindowRect(&rc);
	point.x=rc.left+10;
	point.y=rc.top-85;

	m_TabCtl.SetTopLeftCorner(point);

	m_EquipCtrlSubDlg.InitDialogString(sEqtType);
	m_EquipCtrlSubDlg.InitResponseDialog(this);
	m_EquipCtrlSubDlg.Create (IDD_DLG_EQUIP_CTL_SUB,this);
	m_TabCtl.AddTab (&m_EquipCtrlSubDlg,_T("         Command List    "), nPageID++);
	m_TabCtl.SelectTab(0);
}

BOOL CEquipEditCtrlDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();	//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,0,50,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	CString str,strTitle;
	InitTab();
	if (nDlgType == 0) // Edit/View from PP
	{
		strTitle = "Edit Equipment Parameter:/";
		str = strTitle + sEqtType;
		str = str+"/";
		str = str+sEqtID;
	}

	if (nDlgType == 1) // Triggered from GIS
	{
		strTitle = "Remote Control:/";
		str = strTitle + sEqtType;
		str = str+"/";
		str = str+sEqtID;
	}

	SetWindowText(str);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CEquipEditCtrlDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CEquipEditCtrlDlg::DoAction(CString sType, CString sCommand)
{
	CIWErrorLog log;
	log.TraceFormat("CEquipEditCtrlDlg::DoAction", "start. Type - [%s], Command - [%s]", sType, sCommand);
	if (sType.Compare("Close Window") == 0)
	{
		CDialog::OnOK();
	}
	if (sType.Compare("PPViewEdit") == 0)
	{
		m_EquipCtrlSubDlg.DoAction(sType,sCommand);
	}

	if (sType.Compare("ImplementViewOnly") == 0)
	{
		m_EquipCtrlSubDlg.DoAction(sType,sCommand);
	}

	if (sType.Compare("Shrink") == 0)
	{
		m_EquipCtrlSubDlg.DoAction(sType,sCommand);
	}

	if (sType.Compare("GIS_EC") == 0)
	{
		m_EquipCtrlSubDlg.DoAction(sType,sCommand);
	}
	if (sType.Compare("ReSendCommand") == 0)
	{
		m_EquipCtrlSubDlg.DoAction(sType,sCommand);
	}

	log.Trace("CEquipEditCtrlDlg::DoAction", "end.");
}

void CEquipEditCtrlDlg::OnOK()
{
	CDialog::OnOK();
}

LRESULT CEquipEditCtrlDlg::CloseEqtWindow(WPARAM wParam, LPARAM lParam )
{
	OnOK();
	return 1L;
}

void CEquipEditCtrlDlg::EMAS_Reply_Command(const char *CmdID, long ReplyCode)
{
	m_EquipCtrlSubDlg.SendReplyMsg(CmdID, ReplyCode);
}

void CEquipEditCtrlDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}
