/******************************************************************************************/
/* 								FaxGroupContactDlg.cpp									  */
/*----------------------------------------------------------------------------------------*/
/*	This class is to implement IW Fax address book contact group properties	dialog		  */
/*----------------------------------------------------------------------------------------*/
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/
#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "FaxGroupContactDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxGroupContactDlg dialog

/******************************************************************************************/
/* 										Constructor										  */
/******************************************************************************************/
CFaxGroupContactDlg::CFaxGroupContactDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CFaxGroupContactDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFaxGroupContactDlg)
	m_GroupName = _T("");
	m_GroupDesc = _T("");
	//}}AFX_DATA_INIT
	m_Members=NULL;
	m_NewGroupContactF=FALSE;
}

void CFaxGroupContactDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxGroupContactDlg)
	DDX_Control(pDX, IDC_FAXNOTGROUPMEMBER_LIST, m_RecipientList);
	DDX_Control(pDX, IDC_FAXGROUPMEMBER_LIST, m_MemberList);
	DDX_Text(pDX, IDC_FAXGROUPNAME_EDIT, m_GroupName);
	DDV_MaxChars(pDX, m_GroupName, 10);
	DDX_Text(pDX, IDC_FAXGROUPDESC_EDIT, m_GroupDesc);
	DDV_MaxChars(pDX, m_GroupDesc, 30);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CFaxGroupContactDlg, CDialog)
	//{{AFX_MSG_MAP(CFaxGroupContactDlg)
	ON_BN_CLICKED(IDC_FAXADDGROUPRECIPIENT_BUTTON, OnFaxAddGroupRecipientButton)
	ON_BN_CLICKED(IDC_FAXREMOVEGROUPRECIPIENT_BUTTON, OnFaxRemoveGroupRecipientButton)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxGroupContactDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/
/*				Set the necessary parameter before the dialog is displayed				  */
/******************************************************************************************/
BOOL CFaxGroupContactDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	// TODO: Add extra initialization here
	m_RecipientList.SetGridLines(TRUE);
	m_RecipientList.SetHeadings(_T("Name,150; Salutation, 100; Designation, 200; Organisation, 200; Handphone No, 120; Phone No, 90; Pager No, 90; Fax No.,90 "));

	m_MemberList.SetGridLines(TRUE);
	m_MemberList.SetHeadings(_T("Member Name, 250"));

	if(m_NewGroupContactF==FALSE)
	{
		((CEdit*)GetDlgItem(IDC_FAXGROUPNAME_EDIT))->SetReadOnly();
		((CEdit*)GetDlgItem(IDC_FAXGROUPDESC_EDIT))->SetReadOnly();
	}
	else
	{
		((CEdit*)GetDlgItem(IDC_FAXGROUPNAME_EDIT))->SetReadOnly(FALSE);
		((CEdit*)GetDlgItem(IDC_FAXGROUPDESC_EDIT))->SetReadOnly(FALSE);
	}

	InitRecipient();

	UpdateData(true);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 									InitRecipient										  */
/*----------------------------------------------------------------------------------------*/
/*	For initial display of different member and non-member recipient to different lists	  */
/******************************************************************************************/
void CFaxGroupContactDlg::InitRecipient()
{
boolean	memberflag=false;
CString name, salu, org, desi;
CString phone, fax, pager, hp;

	for(int i=0; i<m_Recipients.size(); i++)
	{
		name	= m_Recipients[i].GetName();
		salu	= m_Recipients[i].GetSalutation();
		desi	= m_Recipients[i].GetDesignation();
		org		= m_Recipients[i].GetOrganisation();
		hp		= m_Recipients[i].GetHandphoneNo();
		phone	= m_Recipients[i].GetPhoneNo();
		pager	= m_Recipients[i].GetPagerNo();
		fax		= m_Recipients[i].GetFaxNo();

		memberflag=false;

		// Check for member in a group
		if(m_Members!=NULL)
		{
			for(int j=0; j<m_Members->size(); j++)
			{
				if((*m_Members)[j]==name)
				{
					m_MemberList.InsertItem(0, name);
					memberflag=true;
					break;
				}
			}
		}
		// Recipient that is not in the group
		if(memberflag==false)
			m_RecipientList.InsertItem(0, name, salu, desi, org, hp, phone, pager, fax);
	}
}

/******************************************************************************************/
/* 									OnFaxAddGroupRecipientButton						  */
/*----------------------------------------------------------------------------------------*/
/* Add a new member to the member list													  */
/******************************************************************************************/
void CFaxGroupContactDlg::OnFaxAddGroupRecipientButton()
{
int i=-1;
CString name, org, salu, desi;
CString phone, pager, fax, hp;

	// TODO: Add your control notification handler code here
	i = m_RecipientList.GetFirstSelectedItem();

	if(i<0) return;

	// Get the information of the recipient
	name	= m_RecipientList.GetItemText(i, 0);

	// Insert new member into the list
	m_Members->push_back(name);

	// Change the list from recipient to member for display
	m_MemberList.InsertItem(0, name);
	m_RecipientList.DeleteItem(i);
}

/******************************************************************************************/
/* 							OnFaxRemoveGroupRecipientButton								  */
/*----------------------------------------------------------------------------------------*/
/* Remove a member from the member list													  */
/******************************************************************************************/
void CFaxGroupContactDlg::OnFaxRemoveGroupRecipientButton()
{
int i=-1;
int j=0;
CString name;

	// TODO: Add your control notification handler code here
	i = m_MemberList.GetFirstSelectedItem();

	if(i<0) return;

	// Get item from the list
	name = m_MemberList.GetItemText(i, 0);

	if(m_Members->size()==0) return;

	for(j=0; j<m_Recipients.size(); j++)
	{
		if(m_Recipients[j].GetName()==name)
			break;
	}

	// Change the list from recipient to member for display
	m_RecipientList.InsertItem(0, m_Recipients[j].GetName(), m_Recipients[j].GetSalutation(),
							   m_Recipients[j].GetDesignation(), m_Recipients[j].GetOrganisation(),
							   m_Recipients[j].GetHandphoneNo(), m_Recipients[j].GetPhoneNo(),
							   m_Recipients[j].GetPagerNo(), m_Recipients[j].GetFaxNo());
	m_MemberList.DeleteItem(i);

	// Remove the recipient from the list
	for(int k=0; k<m_Members->size(); k++)
	{
		if((*m_Members)[k]==name)
			m_Members->erase(&(*m_Members)[k]);
	}
}

/******************************************************************************************/
/* 										InsertData										  */
/*----------------------------------------------------------------------------------------*/
/*								Get the initial group recipient list					  */
/******************************************************************************************/
void CFaxGroupContactDlg::InsertData(RecipientVector recipients, GroupRecipientVector &group, CFaxGroupRecipient& members)
{
	// Use the latest recipient list
	m_Recipients = recipients;
	m_GroupRecipients = &group;

	m_GroupName = members.GetGroupName();
	m_GroupDesc = members.GetGroupDesc();
	m_Members	= members.GetGroupMembers();
}

/******************************************************************************************/
/* 										InsertData										  */
/*----------------------------------------------------------------------------------------*/
/*								Get the initial group recipient list					  */
/******************************************************************************************/
void CFaxGroupContactDlg::InsertData(RecipientVector recipients, GroupRecipientVector &group)
{
	// Use the latest recipient list
	m_Recipients= recipients;
	m_GroupRecipients = &group;

	m_Members = new MemberVector;
}

/******************************************************************************************/
/* 										ResetData										  */
/*----------------------------------------------------------------------------------------*/
/******************************************************************************************/
void CFaxGroupContactDlg::ResetData()
{
	m_Recipients.erase(m_Recipients.begin(), m_Recipients.end());
	m_GroupName		= _T("");
	m_GroupDesc		= _T("");
	m_Members		= NULL;
	m_NewGroupContactF=FALSE;
}

/******************************************************************************************/
/* 										SetNewContact									  */
/*----------------------------------------------------------------------------------------*/
/*	Determine if it is a new recipient contact											  */
/******************************************************************************************/
void CFaxGroupContactDlg::SetNewGroupContact(BOOL flag)
{
	ResetData();
	m_NewGroupContactF = flag;
}

/******************************************************************************************/
/* 									 OnOK												  */
/*----------------------------------------------------------------------------------------*/
/* Update the list for group recipient													  */
/******************************************************************************************/
void CFaxGroupContactDlg::OnOK()
{
	int	index=0;
	int Size=0;
	bool existF=false;
	CFaxGroupRecipient* tmp;
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	::itransport::RGMappingStruct tmpStruct;
	::itransport::RecipientGroupStruct tmpGroupStruct;
	::itransport::RGMappingStructSeq_var vRecGrpMapList;
	CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;

	// Allocation memory for the sequence
	::itransport::RGMappingStructSeq MapItemList;

	UpdateData(true);

	//*YL*-----------------------------------------------------------------------
	if (m_GroupName.GetLength() > 10) {
			MsgTooLong("GroupName", 10);
			return;
	}
	if (m_GroupDesc.GetLength() > 30) {
			MsgTooLong("GroupDesc", 30);
			return;
	}
	//*YL*-----------------------------------------------------------------------

	/*------------------------------------------------------------------------------------*/
	/* CORBA function to get recipient group mapping									  */
	/*------------------------------------------------------------------------------------*/
	CorbaResult = pCorbaClient->GetConfig_RGMappings(vRecGrpMapList.out());

	// Error in CORBA call
	//*YL*-----------------------------------------------
	//if(CorbaResult==FALSE)
	//	return;

	if(CorbaResult == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "FAX Group Contact Configuration";
		ErrorDlg.m_sMsg = "Get recipient group mapping failed ! ";
		ErrorDlg.DoModal();
		return;
	}
	//*YL*-----------------------------------------------

	// Update the mapping
	// compute the size needed for the map variable
	for(::CORBA::ULong z = 0; z < vRecGrpMapList->length(); z++)
	{
		if(m_GroupName!=CString(vRecGrpMapList[z].GROUP_ID))
			Size++;
	}
	MapItemList.length((::CORBA::ULong)(m_Members->size()+Size));

	// Duplicate the other group recipient mapping
	for(::CORBA::ULong x = 0; x < vRecGrpMapList->length(); x++)
	{
		if(m_GroupName!=CString(vRecGrpMapList[x].GROUP_ID))
		{
			tmpStruct.RECIPIENT_NAME	= vRecGrpMapList[x].RECIPIENT_NAME;
			tmpStruct.GROUP_ID			= vRecGrpMapList[x].GROUP_ID;
			MapItemList[index++]		= tmpStruct;
		}
	}

	// There is member in the list
	if(m_Members->size()>0)
	{
		// Update new member list
		for(int y=0; y<m_Members->size(); y++)
		{
			tmpStruct.RECIPIENT_NAME	= (*m_Members)[y];
			tmpStruct.GROUP_ID			= m_GroupName;
			MapItemList[index++]		= tmpStruct;
		}
	}

	// Check that that the name is present
	if(m_GroupName!="")
	{
		for(int i=0; i<m_GroupRecipients->size(); i++)
		{
			// Check whether a group already exist
			if((*m_GroupRecipients)[i].GetGroupName()==m_GroupName)
			{
				existF=true;
				break;
			}
		}
		// Insert a new group into the list
		if(existF!=true)
		{
			/*----------------------------------------------------------------------------*/
			/* CORBA function to add in new group										  */
			/*----------------------------------------------------------------------------*/
			tmpGroupStruct.GROUP_ID =	m_GroupName;
			tmpGroupStruct.GROUP_DESC = m_GroupDesc;

			CorbaResult = pCorbaClient->Add_RecipientGroup(pFrame->m_Globe.sCurrentUserID,
														   tmpGroupStruct);
			// Error in CORBA call
			//*YL*-----------------------------------------------
			//if(CorbaResult==FALSE)
			//	return;

			if(CorbaResult == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "FAX Group Contact Configuration";
				ErrorDlg.m_sMsg = "Add in new group failed ! ";
				ErrorDlg.DoModal();
				return;
			}
			//*YL*-----------------------------------------------

			// Add only after corba success
			tmp = new CFaxGroupRecipient(m_GroupName, m_GroupDesc, *m_Members);
			m_GroupRecipients->push_back(*tmp);
		}

		/*--------------------------------------------------------------------------------*/
		/* CORBA function to update members mapping in database for the group			  */
		/*--------------------------------------------------------------------------------*/
		if(m_Members->size()>0)
		{
			CorbaResult = pCorbaClient->UpdateList_RGMapping(pFrame->m_Globe.sCurrentUserID,
														     MapItemList);
			// Error in CORBA call
			//*YL*-----------------------------------------------
			//if(CorbaResult==FALSE)
			//	return;

			if(CorbaResult == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "FAX Group Contact Configuration";
				ErrorDlg.m_sMsg = "Update member mapping failed ! ";
				ErrorDlg.DoModal();
				return;
			}
			//*YL*-----------------------------------------------
		}
	}
	else
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please enter a name for the group";
		Dlg.DoModal();

		return;
	}
	CDialog::OnOK();
}

void CFaxGroupContactDlg::MsgTooLong(CString sField, int iLen)
{
	CString str = "";
	str.Format("%d", iLen);
	str = "The maximal length of <" + sField + "> is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "FAX Group Contact Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}

void CFaxGroupContactDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CFaxGroupContactDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

