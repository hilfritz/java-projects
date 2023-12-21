/******************************************************************************************/
/* 							FaxRecipientAddrBkDlg.cpp									  */
/*----------------------------------------------------------------------------------------*/ 
/*					This class is to implement IW Fax address book						  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "FaxRecipientAddrBkDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxRecipientAddrBkDlg dialog


/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/
CFaxRecipientAddrBkDlg::CFaxRecipientAddrBkDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CFaxRecipientAddrBkDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFaxRecipientAddrBkDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	m_SelectedContact=-1;
	m_GroupFlag=FALSE;
}

void CFaxRecipientAddrBkDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxRecipientAddrBkDlg)
	DDX_Control(pDX, IDC_FAXRECIPIENT_LIST, m_RecipientList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CFaxRecipientAddrBkDlg, CDialog)
	//{{AFX_MSG_MAP(CFaxRecipientAddrBkDlg)
	ON_NOTIFY(NM_DBLCLK, IDC_FAXRECIPIENT_LIST, OnDblClkFaxRecipientList)
	ON_BN_CLICKED(IDC_FAXRECIPIENTEDIT_BUTTON, OnFaxRecipientEditButton)
	ON_BN_CLICKED(IDC_FAXRECIPIENT_NEW_BUTTON, OnFaxRecipientNewButton)
	ON_COMMAND(ID_FAXRECIPIENT_NEWCONTACT, OnFaxRecipientNewContact)
	ON_COMMAND(ID_FAXRECIPIENT_NEWGROUP, OnFaxRecipientNewGroup)
	ON_BN_CLICKED(IDC_FAXRECIPIENTVIEW_BUTTON, OnFaxRecipientViewButton)
	ON_COMMAND(ID_FAXVIEWRECIPIENT_BYCONTACT, OnFaxViewRecipientByContact)
	ON_COMMAND(ID_FAXVIEWRECIPIENT_BYGROUP, OnFaxViewRecipientByGroup)
	ON_BN_CLICKED(IDC_FAXRECIPIENT_REMOVE_BUTTON, OnFaxRecipientRemoveButton)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxRecipientAddrBkDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/ 
/*				Set the necessary parameter before the dialog is displayed				  */
/******************************************************************************************/
BOOL CFaxRecipientAddrBkDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();		//*YL*
	
	// TODO: Add extra initialization here
	m_Recipients=	new RecipientVector;
	m_GroupRecipients = new GroupRecipientVector;

	m_RecipientList.SetGridLines(TRUE);
	m_RecipientList.SetHeadings(_T("Name,150; Salutation, 100; Designation, 200; Organisation, 200; Handphone No, 120; Phone No, 90; Pager No, 90; Fax No,90 "));
	
	m_GroupFlag=FALSE;
	InitrecipientGroupList();
	InitrecipientList();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 										InitrecipientList								  */
/*----------------------------------------------------------------------------------------*/ 
/*									Get the initial recipient list						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::InitrecipientList()
{
CFaxRecipient* tmprecipient;

/*------------------------------------------*/
/* CORBA variables							*/
/*------------------------------------------*/
BOOL CorbaResult;
CCorbaIwClient *pCorbaClient;
::itransport::RecipientStructSeq_var vRecpList;

	m_RecipientList.DeleteAllItems();
	m_RecipientList.DeleteAllColumns();
	m_RecipientList.SetHeadings(_T("Name,150; Salutation, 100; Designation, 200; Organisation, 200; Handphone No, 120; Phone No, 90; Pager No, 90; Fax No,90 "));

	// Empty get information from DB
	if(m_Recipients->empty())
	{
		/*--------------------------------------------------------------------------------*/
		/* CORBA function to retrieve data from DB										  */
		/*--------------------------------------------------------------------------------*/
		pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
		CorbaResult = pCorbaClient->GetConfig_Recipients(vRecpList.out());
		
		// Error in CORBA call
		//*YL*--------------------------------------------------------------
		//if(CorbaResult==FALSE)
		//	return;

		if(CorbaResult == FALSE) {		
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "recipient list load failed ! ";
			Dlg.m_sTitle = "FAX Contact Configuration";	
			Dlg.nType = 1;										
			Dlg.DoModal();
			return;
		}
		//*YL*--------------------------------------------------------------

		for (::CORBA::ULong j = 0; j < vRecpList->length(); j++) 
		{		
			tmprecipient = new CFaxRecipient(CString(vRecpList[j].NAME), CString(vRecpList[j].SALUTATION),
											  CString(vRecpList[j].DESIGNATION), CString(vRecpList[j].ORGANIZATION), 
											  CString(vRecpList[j].HANDPHONE),  CString(vRecpList[j].PHONE_NO), 
											  CString(vRecpList[j].PGR_NO), CString(vRecpList[j].FAX_NO));
			
			m_Recipients->push_back(*tmprecipient);
			
		}
	}

	// To insert item into the list
	for(int i=0; i<m_Recipients->size(); i++)
	{
		m_RecipientList.InsertItem(0, (*m_Recipients)[i].GetName(), (*m_Recipients)[i].GetSalutation(),
			                       (*m_Recipients)[i].GetDesignation(), (*m_Recipients)[i].GetOrganisation(), 
								   (*m_Recipients)[i].GetHandphoneNo(), (*m_Recipients)[i].GetPhoneNo(),
								   (*m_Recipients)[i].GetPagerNo(), (*m_Recipients)[i].GetFaxNo());
	}
}

/******************************************************************************************/
/* 									InitrecipientGroupList								  */
/*----------------------------------------------------------------------------------------*/ 
/*								Get the initial group recipient list					  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::InitrecipientGroupList()
{
CString GroupName;
CFaxGroupRecipient* tmpGroup;
MemberVector		tmpVector;

/*------------------------------------------*/
/* CORBA variables							*/
/*------------------------------------------*/
BOOL CorbaResult;
CCorbaIwClient *pCorbaClient;
::itransport::RecipientGroupStructSeq_var vRecGrpList;
::itransport::RGMappingStructSeq_var vRecGrpMapList;

	m_RecipientList.DeleteAllItems();
	m_RecipientList.DeleteAllColumns();
	m_RecipientList.SetHeadings(_T("Name,150; Description, 890"));

	// Empty get information from DB
	if(m_GroupRecipients->empty())
	{
		/*--------------------------------------------------------------------------------*/
		/* CORBA function to retrieve data from DB										  */
		/*--------------------------------------------------------------------------------*/
		pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

		CorbaResult = pCorbaClient->GetConfig_RGMappings(vRecGrpMapList.out());
		
		// Error in CORBA call
		//*YL*--------------------------------------------------------------
		//if(CorbaResult==FALSE)
		//	return;

		if(CorbaResult == FALSE) {		
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Get recipient group mapping failed ! ";
			Dlg.m_sTitle = "FAX Group Contact Configuration";	
			Dlg.nType = 1;										
			Dlg.DoModal();
			return;
		}
		//*YL*--------------------------------------------------------------

		CorbaResult = pCorbaClient->GetConfig_RecipientGroups(vRecGrpList.out());		
		
		// Error in CORBA call
		//*YL*--------------------------------------------------------------
		//if(CorbaResult==FALSE)
		//	return;

		if(CorbaResult == FALSE) {		
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Get recipient group list failed ! ";
			Dlg.m_sTitle = "FAX Group Contact Configuration";	
			Dlg.nType = 1;										
			Dlg.DoModal();
			return;
		}
		//*YL*--------------------------------------------------------------

		// Get the member of the group
		for (::CORBA::ULong j = 0; j < vRecGrpList->length(); j++) 
		{
			GroupName = CString(vRecGrpList[j].GROUP_ID);
			
			// Search for the member base on group name
			for(::CORBA::ULong k = 0; k < vRecGrpMapList->length(); k++)
			{
				if(GroupName == CString(vRecGrpMapList[k].GROUP_ID))
					tmpVector.push_back(CString(vRecGrpMapList[k].RECIPIENT_NAME));
			}
			// Add the member into the group
			tmpGroup = new CFaxGroupRecipient(GroupName, CString(vRecGrpList[j].GROUP_DESC), tmpVector );
			m_GroupRecipients->push_back(*tmpGroup);

			// Erase the content of the temp vector
			tmpVector.erase(tmpVector.begin(), tmpVector.end());
		}
	}

	if(	m_GroupFlag==TRUE)
	{
		for(int i=0; i<m_GroupRecipients->size(); i++)
			m_RecipientList.InsertItem(0, (*m_GroupRecipients)[i].GetGroupName(), (*m_GroupRecipients)[i].GetGroupDesc());
	}

}

/******************************************************************************************/
/* 										UpdateContact									  */
/*----------------------------------------------------------------------------------------*/ 
/*	Get the contact information and set it in the contact dialog						  */
/******************************************************************************************/
BOOL CFaxRecipientAddrBkDlg::UpdateContact(BOOL New)
{
int  i;
CString sname, sorg, ssalu, sdesi;
CString shp, sphone, spager, sfax;
CFaxRecipient* NewRecipient;

CIWApp *pApp = (CIWApp*) AfxGetApp();
CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

/*------------------------------------------*/
/* CORBA variables							*/
/*------------------------------------------*/
BOOL CorbaResult;
CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;
::itransport::RecipientStruct tmpStruct;


// commented by yinghe 2005/05/09, this checking is done in the FaxContactDlg.cpp
/*
	// Ignore entries if these fields are empty
	if(m_FaxContact.GetName()=="")
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please filled in the field for Name";
		Dlg.DoModal();

		return FALSE;
	}

	//*YL* 041026 --------------------------------------------------------
	if(m_FaxContact.GetOrganisation() == "")
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please filled in the field for Organisation";
		Dlg.DoModal();

		return FALSE;
	}

	//at least one contact number should be filled
	if ((m_FaxContact.GetHandphoneNo() == "0") && 
		   (m_FaxContact.GetPhoneNo() == "0") &&
		   (m_FaxContact.GetPagerNo() == "0") && 
		   (m_FaxContact.GetFaxNo() == "0"))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please filled in the field for Contact Number";
		Dlg.DoModal();

		return FALSE;
	}
	//*YL* 041026 --------------------------------------------------------

*/

	// Check for duplicate entry
	for(int j=0; j<m_Recipients->size(); j++)
	{
		// If new contact and are using the same user name
		if(m_FaxContact.GetName()==(*m_Recipients)[j].GetName() && New==TRUE)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please select a different user name";
			Dlg.DoModal();
			
			return FALSE;
		}

		if(m_FaxContact.GetName()        ==(*m_Recipients)[j].GetName()       && 
		   m_FaxContact.GetOrganisation()==(*m_Recipients)[j].GetOrganisation() && 
		   m_FaxContact.GetSalutation()  ==(*m_Recipients)[j].GetSalutation() && 
		   m_FaxContact.GetDesignation() ==(*m_Recipients)[j].GetDesignation() && 
		   m_FaxContact.GetHandphoneNo() ==(*m_Recipients)[j].GetHandphoneNo() && 
		   m_FaxContact.GetPhoneNo()     ==(*m_Recipients)[j].GetPhoneNo() &&
		   m_FaxContact.GetPagerNo()     ==(*m_Recipients)[j].GetPagerNo() && 
		   m_FaxContact.GetFaxNo()       ==(*m_Recipients)[j].GetFaxNo())
		{
			return FALSE;
		}
	}
	
	//*YL* 041104 --------------------------------------------
	/*-----------------------------------------------------------------------------------*/
	/* Create new contact and insert into the m_recipient								 */
	/*-----------------------------------------------------------------------------------*/
	//
	// Insert new contact into array
	//NewRecipient = new CFaxRecipient(m_FaxContact.GetName(), m_FaxContact.GetSalutation(), m_FaxContact.GetDesignation(),
	//								 m_FaxContact.GetOrganisation(), m_FaxContact.GetHandphoneNo(), m_FaxContact.GetPhoneNo(), 
	//								 m_FaxContact.GetPagerNo(), m_FaxContact.GetFaxNo());
	//m_Recipients->push_back(*NewRecipient);
	//*YL* 041104 --------------------------------------------


	/*------------------------------------------------------------------------------------*/
	/* CORBA function to add recipient into DB											  */
	/*------------------------------------------------------------------------------------*/
	tmpStruct.NAME			= m_FaxContact.GetName();
	tmpStruct.SALUTATION	= m_FaxContact.GetSalutation();
	tmpStruct.DESIGNATION	= m_FaxContact.GetDesignation();
	tmpStruct.ORGANIZATION	= m_FaxContact.GetOrganisation();
	tmpStruct.HANDPHONE		= m_FaxContact.GetHandphoneNo();
	tmpStruct.PHONE_NO		= m_FaxContact.GetPhoneNo();
	tmpStruct.PGR_NO		= m_FaxContact.GetPagerNo();
	tmpStruct.FAX_NO		= m_FaxContact.GetFaxNo();

	if(New==TRUE)
	{

		CorbaResult = pCorbaClient->Add_Recipient(pFrame->m_Globe.sCurrentUserID, 
												 tmpStruct);

		// Error in CORBA call
		if(CorbaResult==FALSE) { 
			IWErrorMsgDlg Dlg;							//*YL* 041021
			Dlg.m_sTitle = "FAX Contact Configuration";	//*YL* 041021
			Dlg.m_sMsg = "Recipient add failed !";		//*YL* 041021
			Dlg.nType = 1;								//*YL* 041021					
			Dlg.DoModal();								//*YL* 041021

			return FALSE;
		}
	}
	
	/*-----------------------------------------------------------------------------------*/
	/* Not new contact. Delete old contact. Update all members data in the different	 */
	/* group																			 */
	/*-----------------------------------------------------------------------------------*/
	if(New==FALSE)
	{

		//*YL* 041104 --------------------------------------------
		CorbaResult = pCorbaClient->Modify_Recipient(pFrame->m_Globe.sCurrentUserID, 
													 tmpStruct);

		// Error in CORBA call
		if(CorbaResult == FALSE) {
			IWErrorMsgDlg Dlg;							//*YL* 041021
			Dlg.m_sTitle = "FAX Contact Configuration";	//*YL* 041021
			Dlg.m_sMsg = "Recipient modify failed !";	//*YL* 041021
			Dlg.nType = 1;								//*YL* 041021					
			Dlg.DoModal();								//*YL* 041021
				
			return FALSE;
		}
		//*YL* 041104 --------------------------------------------


		i = m_RecipientList.GetFirstSelectedItem();

		if(i<0) return FALSE;

		// Get the information of the recipient
		sname  = m_RecipientList.GetItemText(i, 0);
		ssalu  = m_RecipientList.GetItemText(i, 1);
		sdesi  = m_RecipientList.GetItemText(i, 2);
		sorg   = m_RecipientList.GetItemText(i, 3);
		shp    = m_RecipientList.GetItemText(i, 4);
		sphone = m_RecipientList.GetItemText(i, 5);
		spager = m_RecipientList.GetItemText(i, 6);
		sfax   = m_RecipientList.GetItemText(i, 7);
	
		// Check for existing entry and delete it
		for(int k=0; k<m_Recipients->size(); k++)
		{
			if(sname  ==(*m_Recipients)[k].GetName()       && 
			   sorg   ==(*m_Recipients)[k].GetOrganisation() && 
			   ssalu  ==(*m_Recipients)[k].GetSalutation() && 
			   sdesi  ==(*m_Recipients)[k].GetDesignation() && 
			   shp	  ==(*m_Recipients)[k].GetHandphoneNo() && 
			   sphone ==(*m_Recipients)[k].GetPhoneNo() &&
			   spager ==(*m_Recipients)[k].GetPagerNo() && 
			   sfax   ==(*m_Recipients)[k].GetFaxNo())
			{
				m_Recipients->erase(&(*m_Recipients)[k]);

				//*YL* 041104 --------------------------------------------
				/*------------------------------------------------------------------------*/
				/* CORBA function to delete recipient from DB							  */
				/*------------------------------------------------------------------------*/
				//CorbaResult = pCorbaClient->Modify_Recipient(pFrame->m_Globe.sCurrentUserID, 
				//											 tmpStruct);
				//
				// Error in CORBA call
				//if(CorbaResult == FALSE) {
				//	IWErrorMsgDlg Dlg;							//*YL* 041021
				//	Dlg.m_sTitle = "FAX Contact Configuration";	//*YL* 041021
				//	Dlg.m_sMsg = "Recipient modify failed !";	//*YL* 041021
				//	Dlg.nType = 1;								//*YL* 041021					
				//	Dlg.DoModal();								//*YL* 041021
				//
				//	return FALSE;
				//}
				//*YL* 041104 --------------------------------------------

				break;
			}
		}
	}


	//*YL* 041104 --------------------------------------------
	// Create new contact and insert into the m_recipient
	// Insert new contact into array
	NewRecipient = new CFaxRecipient(m_FaxContact.GetName(), m_FaxContact.GetSalutation(), m_FaxContact.GetDesignation(),
									 m_FaxContact.GetOrganisation(), m_FaxContact.GetHandphoneNo(), m_FaxContact.GetPhoneNo(), 
									 m_FaxContact.GetPagerNo(), m_FaxContact.GetFaxNo());
	m_Recipients->push_back(*NewRecipient);
	//*YL* 041104 --------------------------------------------


	// A existing contact in the list is deleted
	if(m_SelectedContact!=-1)
		m_RecipientList.DeleteItem(m_SelectedContact);
	
	// Insert new or updated contact into the list 
	m_RecipientList.InsertItem(0, m_FaxContact.GetName(), m_FaxContact.GetSalutation(), m_FaxContact.GetDesignation(),
							   m_FaxContact.GetOrganisation(), m_FaxContact.GetHandphoneNo(), m_FaxContact.GetPhoneNo(), 
							   m_FaxContact.GetPagerNo(), m_FaxContact.GetFaxNo());

	return TRUE;
}

/******************************************************************************************/
/* 										SetContactInfo									  */
/*----------------------------------------------------------------------------------------*/ 
/*					Get the contact information and set it in the contact dialog		  */
/******************************************************************************************/
BOOL CFaxRecipientAddrBkDlg::SetContactInfo()
{
int i=-1;
CString name, org, salu, desi;
CString phone, pager, fax, hp;

	i = m_RecipientList.GetFirstSelectedItem();

	if(i<0) return FALSE;

	// Get the information of the recipient
	name  = m_RecipientList.GetItemText(i, 0);
	salu  = m_RecipientList.GetItemText(i, 1);
	desi  = m_RecipientList.GetItemText(i, 2);
	org   = m_RecipientList.GetItemText(i, 3);
	hp    = m_RecipientList.GetItemText(i, 4);
	phone = m_RecipientList.GetItemText(i, 5);
	pager = m_RecipientList.GetItemText(i, 6);
	fax   = m_RecipientList.GetItemText(i, 7);
	
	//Insert the data into the contact dialog
	m_FaxContact.InsertData(name, salu, desi, org, hp, phone, pager, fax);
	m_SelectedContact = i;

	return TRUE;

}

/******************************************************************************************/
/* 										SetGroupContactInfo								  */
/*----------------------------------------------------------------------------------------*/ 
/*				Get the contact information and set it in the group contact dialog		  */
/******************************************************************************************/
BOOL CFaxRecipientAddrBkDlg::SetGroupContactInfo()
{
int i=-1;
int j=0;
CString name;

	i = m_RecipientList.GetFirstSelectedItem();

	if(i<0) return FALSE;

	// Get the information of the recipient
	name = m_RecipientList.GetItemText(i, 0);
	
	//Insert the data into the contact dialog
	for(j=0; j<m_GroupRecipients->size();j++)
		if((*m_GroupRecipients)[j].GetGroupName()==name)break;


	m_FaxGroupContact.InsertData(*m_Recipients, *m_GroupRecipients, (*m_GroupRecipients)[j]);
	m_SelectedContact = i;

	return TRUE;

}

/******************************************************************************************/
/* 									    UpdateAddrBk									  */
/*----------------------------------------------------------------------------------------*/ 
/*									Edit the recipient properties						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::UpdateAddrBk()
{
	// Check current view state
	if(m_GroupFlag==FALSE)
	{
		m_FaxContact.SetNewContact(FALSE);

		// Set up information in contact dialog
		if(SetContactInfo()==FALSE) 
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please select a valid contact first";
			Dlg.DoModal();
						
			return;
		}

		// Check for changes in the list
		if(m_FaxContact.DoModal()==IDOK)UpdateContact(FALSE);
		
	}
	else
	{
		m_FaxGroupContact.SetNewGroupContact(FALSE);

		// Set up information in group contact dialog
		if(SetGroupContactInfo()==FALSE) 
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please select a valid group contact first";
			Dlg.DoModal();

			return;
		}
		
		// Check for changes in the list
		if(m_FaxGroupContact.DoModal()==IDOK)InitrecipientGroupList();
	}
	m_SelectedContact=-1;
}

/******************************************************************************************/
/* 									OnDblClkFaxRecipientList							  */
/*----------------------------------------------------------------------------------------*/ 
/*	Handle double click action on a recipient or group recipient						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnDblClkFaxRecipientList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	// TODO: Add your control notification handler code here
	UpdateAddrBk();

	*pResult = 0;
}

/******************************************************************************************/
/* 									OnFaxRecipientEditButton							  */
/*----------------------------------------------------------------------------------------*/ 
/*	Handle double click action on a recipient or group recipient						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxRecipientEditButton() 
{
	// TODO: Add your control notification handler code here
	// Set the data in the dialog before calling the it
	UpdateAddrBk();
}

/******************************************************************************************/
/* 									OnFaxRecipientNewButton								  */
/*----------------------------------------------------------------------------------------*/ 
/*							Pop up submenu when click on new button						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxRecipientNewButton() 
{
POINT point;
CRect rect;
CMenu menu;

	// TODO: Add your control notification handler code here
	// Load the menu
    menu.LoadMenu(IDR_FAXNEWRECIPENT_MENU);
    CMenu *pmenuPopup = menu.GetSubMenu(0);


	// Get  x and y of the button
	((CButton*) GetDlgItem(IDC_FAXRECIPIENT_NEW_BUTTON))->GetWindowRect(rect);
    point.x = rect.left;
    point.y = rect.bottom;

	// check this profile propertie to decide whether allow the user to config
//	m_FunctionControl.IsFunctionValid("CONFIG_PARTNER");

    pmenuPopup->TrackPopupMenu( (TPM_LEFTALIGN|TPM_LEFTBUTTON), point.x, point.y, this);

	// Destroy Menu
    pmenuPopup->DestroyMenu();
}

/******************************************************************************************/
/*								OnFaxReciptientNewContact								  */
/*----------------------------------------------------------------------------------------*/ 
/*					Show a contact dialog	for creating a new contact					  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxRecipientNewContact() 
{
	// TODO: Add your command handler code here
	OnFaxViewRecipientByContact();

	m_FaxContact.SetNewContact(TRUE);
	
	// Check to see if the contact had been change
	if(m_FaxContact.DoModal()==IDOK)UpdateContact();

}

/******************************************************************************************/
/*								OnFaxRecipientNewGroup									  */
/*----------------------------------------------------------------------------------------*/ 
/*					Show a group contact dialog	for creating a new group				  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxRecipientNewGroup() 
{
	// TODO: Add your command handler code here
	OnFaxViewRecipientByGroup();

	m_FaxGroupContact.SetNewGroupContact(TRUE);

	m_FaxGroupContact.InsertData(*m_Recipients, *m_GroupRecipients);

	// If contact had been change, update the list
	if(m_FaxGroupContact.DoModal()==IDOK) InitrecipientGroupList();
}

/******************************************************************************************/
/* 									OnFaxRecipientViewButton							  */
/*----------------------------------------------------------------------------------------*/ 
/*							Pop up submenu when click on view button					  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxRecipientViewButton() 
{
	// TODO: Add your control notification handler code here
POINT point;
CRect rect;
CMenu menu;

	// TODO: Add your control notification handler code here
	// Load the menu
    menu.LoadMenu(IDR_FAXVIEWRECIPIENT_MENU);
    CMenu *pmenuPopup = menu.GetSubMenu(0);

	// Get  x and y of the button
	((CButton*) GetDlgItem(IDC_FAXRECIPIENTVIEW_BUTTON))->GetWindowRect(rect);
    point.x = rect.left;
    point.y = rect.bottom;
	
    pmenuPopup->TrackPopupMenu( (TPM_LEFTALIGN|TPM_LEFTBUTTON), point.x, point.y, this);

	// Destroy Menu
    pmenuPopup->DestroyMenu();	
}

/******************************************************************************************/
/* 									OnFaxViewRecipientByContact							  */
/*----------------------------------------------------------------------------------------*/ 
/*									View only single recipients 						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxViewRecipientByContact() 
{
	// TODO: Add your command handler code here
	if(m_GroupFlag!=FALSE) 
	{
		m_GroupFlag=FALSE;
		InitrecipientList();
	}
	
}

/******************************************************************************************/
/* 									OnFaxViewRecipientByGroup							  */
/*----------------------------------------------------------------------------------------*/ 
/*									View only group recipients 							  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxViewRecipientByGroup() 
{
	// TODO: Add your command handler code here
	if(m_GroupFlag!=TRUE)	
	{
		m_GroupFlag=TRUE;
		InitrecipientGroupList();
	}
}

/******************************************************************************************/
/* 									OnFaxRecipientRemoveButton							  */
/*----------------------------------------------------------------------------------------*/ 
/*									Remove recipients 									  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnFaxRecipientRemoveButton() 
{
int i=0;
CString name, salu, org, desi;
CString phone, pager, fax, hp;

/*------------------------------------------*/
/* CORBA variables							*/
/*------------------------------------------*/
BOOL CorbaResult;
CCorbaIwClient *pCorbaClient;

	// TODO: Add your control notification handler code here
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	i = m_RecipientList.GetFirstSelectedItem();

	if(i<0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please select a valid contact first";
		Dlg.DoModal();

		return;
	}


	// Get the information of the recipient
	name = m_RecipientList.GetItemText(i, 0);
	
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Confirm remove: " + name;
	Dlg.nType = 2;
	if (Dlg.DoModal()== IDNO)
		return;

	if(m_GroupFlag==FALSE)
	{
		//*YL* 041104 --------------------------------------------------------------
		CorbaResult = pCorbaClient->Delete_Recipient(pFrame->m_Globe.sCurrentUserID,
															   name);
		if(CorbaResult == FALSE) {		
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Contact: " + name + " remove failed !";
			Dlg.m_sTitle = "FAX Contact Configuration";	
			Dlg.nType = 1;										
			Dlg.DoModal();
			return;
		}
		//*YL* 041104 --------------------------------------------------------------

		salu  = m_RecipientList.GetItemText(i, 1);
		desi  = m_RecipientList.GetItemText(i, 2);
		org   = m_RecipientList.GetItemText(i, 3);
		hp    = m_RecipientList.GetItemText(i, 4);
		phone = m_RecipientList.GetItemText(i, 5);
		pager = m_RecipientList.GetItemText(i, 6);
		fax   = m_RecipientList.GetItemText(i, 7);

		// Locate the recipient in the array and remove it.
		for(int j=0; j<m_Recipients->size(); j++)
		{
			if(name==(*m_Recipients)[j].GetName()		 && salu==(*m_Recipients)[j].GetSalutation() &&
			   org==(*m_Recipients)[j].GetOrganisation() && desi==(*m_Recipients)[j].GetDesignation() &&
			   hp==(*m_Recipients)[j].GetHandphoneNo() && phone==(*m_Recipients)[j].GetPhoneNo() &&
			   pager==(*m_Recipients)[j].GetPagerNo()	 && fax==(*m_Recipients)[j].GetFaxNo()) 
			{
				//*YL* 041104 --------------------------------------------------------------
				/* Delete the recipient from DB											  */
				//CorbaResult = pCorbaClient->Delete_Recipient(pFrame->m_Globe.sCurrentUserID,
				//											   name);
				//	
				// Error in CORBA call
				//if(CorbaResult == FALSE) {		
				//	return;
				//}
				//*YL* 041104 --------------------------------------------------------------

				//Delete the recipient from memory
				m_Recipients->erase(&(*m_Recipients)[j]);
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Contact " +name+ " is being Removed";
				Dlg.m_sTitle = "FAX Contact Configuration";	//*YL*
				Dlg.nType = 3;								//*YL*
				Dlg.DoModal();
				break;
			}
		}
	}
	else
	{
		for(int k=0; k<m_GroupRecipients->size(); k++)
		{
			if(name==(*m_GroupRecipients)[k].GetGroupName())
			{
				/*------------------------------------------------------------------------*/
				/* Delete the recipient group from DB									  */
				/*------------------------------------------------------------------------*/
				CorbaResult = pCorbaClient->Delete_RecipientGroup(pFrame->m_Globe.sCurrentUserID,
																  name);
				
				// Error in CORBA call
				//*YL*--------------------------------------------------------------
				//if(CorbaResult==FALSE)
				//	return;

				if(CorbaResult == FALSE) {		
					IWErrorMsgDlg Dlg;
					Dlg.m_sMsg = "Group: " + name + " remove failed !";
					Dlg.m_sTitle = "FAX Group Contact Configuration";	
					Dlg.nType = 1;										
					Dlg.DoModal();
					return;
				}
				//*YL*--------------------------------------------------------------

				//Delete the recipient group from memory
				m_GroupRecipients->erase(&(*m_GroupRecipients)[k]);

				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Group: " +name+ " is being Removed";
				Dlg.m_sTitle = "FAX Group Contact Configuration";	//*YL*
				Dlg.nType = 3;										//*YL*
				Dlg.DoModal();

				break;
			}
		}
		
	}
	// Remove item from the list
	m_RecipientList.DeleteItem(i);

}

/******************************************************************************************/
/* 										OnCancel										  */
/*----------------------------------------------------------------------------------------*/ 
/*									Empty the vector recipients 						  */
/******************************************************************************************/
void CFaxRecipientAddrBkDlg::OnCancel() 
{
	// TODO: Add extra cleanup here
	m_Recipients->erase(m_Recipients->begin(), m_Recipients->end());
	m_Recipients=NULL;
	m_GroupRecipients->erase(m_GroupRecipients->begin(), m_GroupRecipients->end());
	m_GroupRecipients=NULL;

	CDialog::OnCancel();
}


void CFaxRecipientAddrBkDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}


BOOL CFaxRecipientAddrBkDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/Fax/View Recipient List.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
