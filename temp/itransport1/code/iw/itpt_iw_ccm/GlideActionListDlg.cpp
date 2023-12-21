// GlideActionListDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "GlideActionListDlg.h"
#include "GlideHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGlideActionListDlg dialog


CGlideActionListDlg::CGlideActionListDlg(CWnd* pParent /*=NULL*/)
	: CGlideDlg(CGlideActionListDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGlideActionListDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CGlideActionListDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGlideActionListDlg)
	DDX_Control(pDX, IDC_LIST_CMD, m_CmdList);
	DDX_Control(pDX, IDC_GLIDE_AL_CHANGEVAL, m_GlideActionList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGlideActionListDlg, CDialog)
	//{{AFX_MSG_MAP(CGlideActionListDlg)
	ON_BN_CLICKED(IDC_GLIDE_AL_APPLY, OnGlideAlApply)
	ON_BN_CLICKED(IDC_GLIDE_AL_CANCEL, OnGlideAlCancel)
	ON_CBN_EDITCHANGE(IDC_GLIDE_AL_CHANGEVAL, OnEditchangeGlideAlChangeval)
	ON_CBN_SELCHANGE(IDC_GLIDE_AL_CHANGEVAL, OnSelchangeGlideAlChangeval)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGlideActionListDlg message handlers

void CGlideActionListDlg::OnGlideAlApply() 
{
	// TODO: Add your control notification handler code here
	// Load in the selected items
	int nRes(-1);
	UpdateData(TRUE);
	long lSiteID	= atol(m_strSiteID);

	CString	szTemp, _sAction;
	int _iAction = m_GlideActionList.GetCurSel();
	if(_iAction > -1)
	{
		m_GlideActionList.GetLBText(_iAction, _sAction);
		
		if (m_iWorkMode == 0) {		// Not used 
		    // Validation of Operator's privilege
			if (!m_ValidateUser()) {
				return;
			}

		}
		else if (m_iWorkMode == 1) {// Add to PP
			m_PPCmdString.Cmd_ID = 0;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("AL");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID); // no site ID needed , m_strSiteID
			m_PPCmdString.Cmd_String.Format("%s,%s", m_strRegID, _sAction);
			m_PPCmdString.Confirm = 0;
			m_AddPPCmdToBuffer(m_PPCmdString);
		}
		else if (m_iWorkMode == 2) {// Modify contents in PP
			m_PPCmdString.Cmd_ID = m_iCmdIndex + 1;
			m_PPCmdString.Sys_ID.Format("GL");
			m_PPCmdString.Ctrl_Type.Format("AL");
			m_PPCmdString.Eqt_SiteID.Format(m_strSiteID);// no site ID needed, m_strSiteID
			m_PPCmdString.Cmd_String.Format("%s,%s", _sRegName, _sAction);
			m_PPCmdString.Confirm = 0;
			pApp->m_PPCmdDetail[m_iCmdIndex] = m_PPCmdString;
		}
	}
	else
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "No Action selected from list !";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;		
	}
	GetDlgItem(IDC_GLIDE_AL_APPLY)->EnableWindow(FALSE);
}

void CGlideActionListDlg::OnGlideAlCancel() 
{
	// TODO: Add your control notification handler code here
	GetDlgItem(IDC_GLIDE_AL_CHANGEVAL)->EnableWindow(TRUE);
	m_GlideActionList.SetCurSel(0);
	UpdateData(FALSE);
}

BOOL CGlideActionListDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	m_strSiteID.Format("");

	InitListHeader();
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


BOOL CGlideActionListDlg::m_ValidateUser()
{
	return TRUE;		

	CFunctionControl	m_FunctionControl;
	CString				m_EqtZoneID;
	
	m_EqtZoneID = pApp->pGlideHandling->GetZoneIDBySiteID(atol(m_strSiteID));
	if (m_FunctionControl.IsZoneMatched(atoi(m_EqtZoneID)))
		return	TRUE;
	else {
		IWErrorMsgDlg	ErrMsgDlg;

		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("You do not have the permission to perform the selected operations!");
		ErrMsgDlg.DoModal();
		return	FALSE;
	}
}


// ------------------------------------------------------------------------- //
//       Generic Functions of the Action List Dialog
// ------------------------------------------------------------------------- //

void CGlideActionListDlg::DoAction(CString sType, CString sCommand)
{
	// Load SiteID and Command List Index from sCommand
	int		i = 0, j = 0;
	char	szItem[20], szTemp[20];

	sprintf(szTemp, "%s", sCommand);

	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_strRegID.Format(szItem);
	

	i++;	j = 0;
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_iCmdIndex = atoi(szItem);
	
	i++;	j = 0;
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_strSiteID.Format(szItem);

	// Load Work Mode from sType
	if (sType.Compare("PPAddEdit") == 0) {
		m_iWorkMode = 1;
		m_InitSelection(TRUE);
	}
	else if (sType.Compare("PPViewEdit") == 0) {
		m_iWorkMode = 2;
		m_LoadSelection();
	}
	else if (sType.Compare("ImplementView") == 0) {
		m_iWorkMode = 3;
		m_LoadSelection();
	}
	else if (sType.Compare("OffLine") == 0) {
		m_iWorkMode = 4;
		m_DisableAllControl();
	}
	else {
		m_iWorkMode = 0;
		m_InitSelection(FALSE);
	}
}


void CGlideActionListDlg::m_InitSelection(BOOL bCtrl)
{
	GetDlgItem(IDC_GLIDE_AL_APPLY)->EnableWindow(bCtrl);
	GetDlgItem(IDC_GLIDE_AL_CHANGEVAL)->EnableWindow(bCtrl);
	GetDlgItem(IDC_GLIDE_AL_CANCEL)->EnableWindow(bCtrl);
	
	if(bCtrl){
		m_LoadActionList(m_strRegID);
	}

}

void CGlideActionListDlg::m_DisableAllControl() 
{
	GetDlgItem(IDC_GLIDE_AL_APPLY)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_AL_CHANGEVAL)->EnableWindow(FALSE);
	GetDlgItem(IDC_GLIDE_AL_CANCEL)->EnableWindow(FALSE);
}


void CGlideActionListDlg::m_AddPPCmdToBuffer(PPCommandStruct PPNewCmdString)
{
	// Re-arrangement of command sequence in buffer
	int i, iOriginalSize;
	CArray<PPCommandStruct, PPCommandStruct>	m_PPExchangeBuffer;

	// Load Details into Local buffer
	iOriginalSize = pApp->m_PPCmdDetail.GetSize();
	for (i=0; i<iOriginalSize; i++)
		m_PPExchangeBuffer.Add(pApp->m_PPCmdDetail[i]);

	// Load New Details into Global buffer
	pApp->m_PPCmdDetail.RemoveAll();
	for (i=0; i<m_iCmdIndex; i++)
		pApp->m_PPCmdDetail.Add(m_PPExchangeBuffer[i]);
	pApp->m_PPCmdDetail.Add(PPNewCmdString);
	for (i=m_iCmdIndex; i<iOriginalSize; i++)
		pApp->m_PPCmdDetail.Add(m_PPExchangeBuffer[i]);

	// Re-number the Command ID
	for (i=0; i<pApp->m_PPCmdDetail.GetSize(); i++)
		pApp->m_PPCmdDetail[i].Cmd_ID = i+1;

	// Clean up the local buffer
	m_PPExchangeBuffer.RemoveAll();
}



void CGlideActionListDlg::m_LoadSelection()
{
	// Load control selection from Predefined Plan based on m_iCmdIndex
	// Load information from CIWApp
	int		i = 0, j = 0, k = 0, iSelect = 0;
	char	szItem[20], szTemp[20];

	// Set Plan ID (if any) and Lock Time
	CString sTemp = pApp->m_PPCmdDetail[m_iCmdIndex].Cmd_String;
	if (GetIPStatus() == true)
	{
		sTemp.Replace("|", ",");
	}
	sprintf(szTemp, "%s", sTemp);

	while (szTemp[i] != ',')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	
	//////////////////pass regname//////
	//CString _sRegName;
	_sRegName.Format(szItem);
	////////////////////////////////////

	GetDlgItem(IDC_GLIDE_AL_CHANGEVAL)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_AL_CHANGEVAL)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_AL_APPLY)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_AL_APPLY)->EnableWindow(TRUE);
	GetDlgItem(IDC_GLIDE_AL_CANCEL)->ShowWindow(SW_SHOW);
	GetDlgItem(IDC_GLIDE_AL_CANCEL)->EnableWindow(TRUE);
	

	i++;	j = 0;
	while (szTemp[i] != '\0')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';

	/////////////////Action list///////////////
	CString _sAction;
	_sAction.Format(szItem);
	m_LoadActionList(_sRegName,_sAction);
	/////////////////////////////////////

	UpdateData(FALSE);	
	

	// Enable / Disable controls according to Work Mode
	if (m_iWorkMode == 2) {
		GetDlgItem(IDC_GLIDE_AL_APPLY)->EnableWindow(TRUE);
	}
	else if (m_iWorkMode == 3) {
		GetDlgItem(IDC_GLIDE_AL_CANCEL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_AL_APPLY)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_AL_CHANGEVAL)->EnableWindow(FALSE);
		GetDlgItem(IDC_GLIDE_AL_APPLY)->ShowWindow(SW_HIDE);// ver 6.31 
	}
	GetDlgItem(IDC_GLIDE_AL_CANCEL)->ShowWindow(SW_HIDE);
	



}

void CGlideActionListDlg::m_LoadActionList(CString m_strRegName)
{
	pApp->pGlideHandling->GetGlideActionList(m_strRegName);
	m_GlideActionList.ResetContent();
	int _size = pApp->pGlideHandling->GlideActionList.GetSize();
	for(int i=0; i<_size; i++){
		m_GlideActionList.AddString(pApp->pGlideHandling->GlideActionList.ElementAt(i));
	}
	int _selected = 0;
	m_GlideActionList.SetCurSel(_selected);
	showCmdList(_selected);

}

void CGlideActionListDlg::m_LoadActionList(CString m_strRegName, CString m_strAction)
{
	pApp->pGlideHandling->GetGlideActionList(m_strRegName);
	int _selected = 0;
	m_GlideActionList.ResetContent();
	CString _sTemp;
	for(int i=0; i<pApp->pGlideHandling->GlideActionList.GetSize(); i++){
		 _sTemp = pApp->pGlideHandling->GlideActionList.ElementAt(i);

		m_GlideActionList.AddString(_sTemp);
		if(_sTemp.CompareNoCase(_T(m_strAction)) == 0){
			_selected = i;
		}
	}
	m_GlideActionList.SetCurSel(_selected);
	showCmdList(_selected);
}


void CGlideActionListDlg::InitListHeader()
{

	CReportCtrl *pList=&m_CmdList;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("SN, 35; Commands, 395"));
}


void CGlideActionListDlg::OnEditchangeGlideAlChangeval() 
{
	// TODO: Add your control notification handler code here

	int _selected = m_GlideActionList.GetCurSel();
	showCmdList(_selected);
}

void CGlideActionListDlg::showCmdList(int _selected)
{
	CReportCtrl *cList=&m_CmdList;
	cList->DeleteAllItems();
	
	if(m_GlideActionList.GetCount() > 0){
		CString actId;
		actId= pApp->pGlideHandling->GlideActionList.ElementAt(_selected);

		pApp->pGlideHandling->GetGlideCmdList(actId);
		
		int _size = pApp->pGlideHandling->GlideCmdList.GetSize();
		for(int i=0; i<_size; i++){
			CString cmdItem = pApp->pGlideHandling->GlideCmdList.ElementAt(i);
			CString sn;
			sn.Format(_T("%d"), i+1);
			cList->InsertItem(i, sn, cmdItem);
			cList->SetItemColor(i,RGB(70,70,70)); 
				
		}
	}
	
	
}

void CGlideActionListDlg::OnSelchangeGlideAlChangeval() 
{
	// TODO: Add your control notification handler code here
	int _selected = m_GlideActionList.GetCurSel();
	showCmdList(_selected);
}
