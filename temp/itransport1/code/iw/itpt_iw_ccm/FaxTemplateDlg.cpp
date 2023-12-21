/******************************************************************************************/
/* 									FaxTemplateDlg.cpp									  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax Template											  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : KokWee																		  */
/* Created :																			  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "FaxTemplateDlg.h"
#include <process.h>


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDlg dialog

/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/
CFaxTemplateDlg::CFaxTemplateDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CFaxTemplateDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFaxTemplateDlg)
	m_Remark = _T("");
	m_SenderNo = _T("");
	m_EventStatus = _T("CONFIRMED");
	m_ReferenceNo = _T("00001");
	m_Sender = _T("");
	//}}AFX_DATA_INIT

}


void CFaxTemplateDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxTemplateDlg)
	DDX_Control(pDX, IDC_FAXSELRECIPIENTS_LIST, m_FaxRecipientList);
	DDX_Control(pDX, IDC_FAXALLRECIPIENTS_LIST, m_RecipientList);
	DDX_Control(pDX, IDC_FAXEVENT_LIST, m_EventList);
	DDX_Text(pDX, IDC_FAXREMARK_EDIT, m_Remark);
	DDV_MaxChars(pDX, m_Remark, 1000);
	DDX_Text(pDX, IDC_FAXSENDERNO_EDIT, m_SenderNo);
	DDX_Text(pDX, IDC_FAXEVENTSTATUS_EDIT, m_EventStatus);
	DDX_Text(pDX, IDC_FAXREFERENCENO_EDIT, m_ReferenceNo);
	DDX_Text(pDX, IDC_FAXSENDER_EDIT, m_Sender);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CFaxTemplateDlg, CDialog)
	//{{AFX_MSG_MAP(CFaxTemplateDlg)
	ON_BN_CLICKED(ID_FAXSEND_BUTTON, OnFaxSendButton)
	ON_BN_CLICKED(IDC_FAXPREVIEW_BUTTON, OnFaxPreviewButton)
	ON_BN_CLICKED(IDC_FAXADDRECIPIENT_BUTTON, OnFaxAddRecipientButton)
	ON_BN_CLICKED(IDC_FAXREMOVERECIPIENT_BUTTON, OnFaxRemoveRecipientButton)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/ 
/*	Set the necessary parameter before the dialog is displayed							  */
/******************************************************************************************/
BOOL CFaxTemplateDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here

	// Setup the list box for the fax template
	m_RecipientList.SetGridLines(TRUE);
	m_RecipientList.SetHeadings(_T("recipient,200; Fax No.,100"));
	m_FaxRecipientList.SetGridLines(TRUE);
	m_FaxRecipientList.SetHeadings(_T("recipient,200; Fax No.,100"));

	m_EventList.SetGridLines(TRUE);
	m_EventList.SetHeadings(_T("Type,378; Value,380"));

	//Get the initial value
	InitrecipientList();
	GetSenderInfo();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 										InitrecipientList								  */
/*----------------------------------------------------------------------------------------*/ 
/*	Get the initial recipient list														  */
/******************************************************************************************/
void CFaxTemplateDlg::InitrecipientList()
{
char fax[10];
RecipientVector		 tmpVector;
EventLabelVector	 tmpEventVector;
GroupRecipientVector tmpGrpVector;

	// To get the recipient, group recipient, event information from Main window
	tmpVector=pFrame->Recipients;
	for(int i=0; i<tmpVector.size(); i++)
	{
		sprintf(fax, "%d", tmpVector[i].GetFaxNo());
		m_RecipientList.InsertItem(0, tmpVector[i].GetName(), fax);
	}

	tmpGrpVector=pFrame->GroupRecipients;
	for(int j=0; j<tmpGrpVector.size(); j++)
		m_RecipientList.InsertItem(0, tmpGrpVector[j].GetGroupName(), "");

	tmpEventVector=pFrame->EventLabels;
	for(int k=tmpEventVector.size()-1; k>=0; k--)
		m_EventList.InsertItem(0, tmpEventVector[k].GetEventLabel(), tmpEventVector[k].GetEventValue());
}

/******************************************************************************************/
/* 										GetSenderFaxNo									  */
/*----------------------------------------------------------------------------------------*/ 
/*							Based on selected item get the sender fax no				  */
/******************************************************************************************/
void CFaxTemplateDlg::GetSenderInfo()
{
	//Sample Code for testing can be removed
	// To add code for getting information from EMAS.
	m_Sender="Tan Ah Boo, operator, ITS Centre";
	m_SenderNo="53326952";

	UpdateData(false);
}

/******************************************************************************************/
/* 								OnFaxAddrecipientButton								  */
/*----------------------------------------------------------------------------------------*/ 
/*							To add the recipient to the Fax list						  */
/******************************************************************************************/
void CFaxTemplateDlg::OnFaxAddRecipientButton() 
{
int i=0;
CString recipient, faxNo;

	// TODO: Add your control notification handler code here
	// Get the selected item
	i = m_RecipientList.GetFirstSelectedItem();

	// Get the information of the recipient and add it to the fax recipient list
	recipient = m_RecipientList.GetItemText(i, 0);
	faxNo = m_RecipientList.GetItemText(i, 1);
	if(recipient!="" || faxNo!="")
		m_FaxRecipientList.InsertItem(1, recipient, faxNo);

	// Delete the item from the recipient list
	m_RecipientList.DeleteItem(i);
}

/******************************************************************************************/
/* 								OnFaxRemoverecipientButton								  */
/*----------------------------------------------------------------------------------------*/ 
/*							To remove the recipient to the Fax list					  */
/******************************************************************************************/
void CFaxTemplateDlg::OnFaxRemoveRecipientButton() 
{
int i=0;
CString recipient, faxNo;

	// TODO: Add your control notification handler code here
	// Get the selected item
	i=m_FaxRecipientList.GetFirstSelectedItem();

	// Get the information of the fax recipient and add it to the recipient list
	recipient = m_FaxRecipientList.GetItemText(i, 0);
	faxNo = m_FaxRecipientList.GetItemText(i, 1);
	if(recipient!="")
		m_RecipientList.InsertItem(1, recipient, faxNo);

	// Delete the item from the fax recipient list
	m_FaxRecipientList.DeleteItem(i);
		
}


/******************************************************************************************/
/*	 								OnFaxSendButton										  */
/*----------------------------------------------------------------------------------------*/ 
/*							Sending fax template information to fax server				  */
/******************************************************************************************/
void CFaxTemplateDlg::OnFaxSendButton() 
{
	// TODO: Add your control notification handler code here
	UpdateData(true);

	//Sample Code for testing can be removed
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Fax send";
	Dlg.DoModal();

	PostMessage(WM_CLOSE);
}

/******************************************************************************************/
/*	 								OnFaxPreviewButton									  */
/*----------------------------------------------------------------------------------------*/ 
/*					Preview the fax document before sending it to server				  */
/******************************************************************************************/
void CFaxTemplateDlg::OnFaxPreviewButton() 
{
	// TODO: Add your control notification handler code here

	// For presentation
	_spawnl( _P_NOWAIT, "C:\\Program Files\\Microsoft Office\\Office\\winword.exe", "winword.exe", "C:\\fax.doc", NULL );
}
