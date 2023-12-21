/******************************************************************************************/
/* 								FaxEventInfoDlg.cpp										  */
/*----------------------------------------------------------------------------------------*/ 
/*	This class is to implement IW Fax Event configuration dialog					      */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "FaxEventInfoDlg.h"
#include "oi_iw_data_c.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxEventInfoDlg dialog

/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/
CFaxEventInfoDlg::CFaxEventInfoDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CFaxEventInfoDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFaxEventInfoDlg)
	m_Label = _T("");
	m_SelectedType = 0;
	//}}AFX_DATA_INIT
}

void CFaxEventInfoDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxEventInfoDlg)
	DDX_Control(pDX, IDC_FAXEVENTLIST, m_DBEventList);
	DDX_Control(pDX, IDC_FAXEVENTLABEL_LIST, m_FaxEventList);
	DDX_Text(pDX, IDC_EVENTLABEL_EDIT, m_Label);
	DDV_MaxChars(pDX, m_Label, 40);
	DDX_Radio(pDX, IDC_FAXIRTYPE_RADIO, m_SelectedType);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CFaxEventInfoDlg, CDialog)
	//{{AFX_MSG_MAP(CFaxEventInfoDlg)
	ON_BN_CLICKED(IDC_FAXADDEVENT_BUTTON, OnFaxAddEventButton)
	ON_BN_CLICKED(IDC_EVENTLABELAPPLY_BUTTON, OnEventLabelApplyButton)
	ON_NOTIFY(NM_CLICK, IDC_FAXEVENTLABEL_LIST, OnClickFaxEventLabelList)
	ON_BN_CLICKED(IDC_FAXEVENTLABELUP__BUTTON, OnFaxEventLabelMoveUpButton)
	ON_BN_CLICKED(IDC_FAXEVENTLABELDOWN_BUTTON, OnFaxEventLabelMoveDownButton)
	ON_BN_CLICKED(IDC_FAXREMOVEEVENT_BUTTON, OnFaxRemoveEventButton)
	ON_BN_CLICKED(IDC_FAXIRTYPE_RADIO, OnFaxIRTypeRadio)
	ON_BN_CLICKED(IDC_FAXTATYPE_RADIO, OnFaxTATypeRadio)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()	
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxEventInfoDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/ 
/*				Set the necessary parameter before the dialog is displayed				  */
/******************************************************************************************/
BOOL CFaxEventInfoDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();		//*YL*
	
	// TODO: Add extra initialization here
	m_IRLabels = new EventLabelVector;
	m_TALabels = new EventLabelVector;

	m_DBEventList.SetGridLines(TRUE);
	m_DBEventList.SetHeadings(_T("Event Name, 240"));
	
	m_FaxEventList.SetGridLines(TRUE);
	m_FaxEventList.SetHeadings(_T("Event Label, 250; Event Name, 240"));

	InitialEventList();
	m_Label="";
	UpdateData(false);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 									InitialEventList									  */
/*----------------------------------------------------------------------------------------*/ 
/* For inserting the event label data into the event label list for display				  */
/******************************************************************************************/
void CFaxEventInfoDlg::InitialEventList()
{
CFaxEventLabel* tmpEvent;
short tmp=0;
/*------------------------------------------*/
/* CORBA variables							*/
/*------------------------------------------*/
BOOL CorbaResult;
CCorbaIwClient *pCorbaClient;
::itransport::FaxIrItemStructSeq_var IrItem_List;

	// Get Corba object
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	// Empty get information from DB
	if(m_SelectedType==0)
	{
		if(m_IRLabels->empty())
		{
			/*----------------------------------------------------------------------------*/
			/* CORBA function to retrieve data from DB									  */
			/*----------------------------------------------------------------------------*/
			CorbaResult = pCorbaClient->Get_FaxTempl("IR", IrItem_List.out());
			// Error in CORBA call
			if(CorbaResult==FALSE)
				return;
			
			for (::CORBA::ULong i = 0; i < IrItem_List->length(); i++) 
			{
				tmpEvent =  new CFaxEventLabel(CString(IrItem_List[i].FIELD_DESC), 
											   CString(IrItem_List[i].IR_FIELD), "", 
											   IrItem_List[i].DISP_SEQ);			
				m_IRLabels->push_back(*tmpEvent);
				
			}
		}
		m_EventLabels = m_IRLabels;
	}
	else
	{
		if(m_TALabels->empty())
		{
			/*----------------------------------------------------------------------------*/
			/* CORBA function to retrieve data from DB									  */
			/*----------------------------------------------------------------------------*/
			CorbaResult = pCorbaClient->Get_FaxTempl("TA", IrItem_List.out());			
			// Error in CORBA call
			if(CorbaResult==FALSE)
				return;

			for (::CORBA::ULong i = 0; i < IrItem_List->length(); i++) 
			{
				tmpEvent =  new CFaxEventLabel(CString(IrItem_List[i].FIELD_DESC), 
											   CString(IrItem_List[i].IR_FIELD), "", 
											   IrItem_List[i].DISP_SEQ);			
				m_TALabels->push_back(*tmpEvent);
				
				
			}
		}
		m_EventLabels = m_TALabels;	
	}

	// Clear the content of the list
	m_FaxEventList.DeleteAllItems();
	m_DBEventList.DeleteAllItems();

	// Insert item into Event label list
	for(int j=m_EventLabels->size()-1; j>=0; j--)
	{
		if((*m_EventLabels)[j].GetEventSeqNo()>=0)
			m_FaxEventList.InsertItem(0, (*m_EventLabels)[j].GetEventLabel(), (*m_EventLabels)[j].GetEventType());
		else
			m_DBEventList.InsertItem(0, (*m_EventLabels)[j].GetEventType());
	}

	// Insert a blank for purpose of separate categories.
	m_DBEventList.InsertItem(0, "");

}

/******************************************************************************************/
/* 									OnFaxAddEventButton									  */
/*----------------------------------------------------------------------------------------*/ 
/* Add a new event type information to be faxed											  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnFaxAddEventButton() 
{
int i=-1;
CString type, label;

	// TODO: Add your control notification handler code here
	i = m_DBEventList.GetFirstSelectedItem();

	if(i<0) return;

	// Get the information of the recipient
	type	= m_DBEventList.GetItemText(i, 0);
	
	// Change the list to fax event
	m_FaxEventList.InsertItem(0, "", type);

	if(type !="")
	{
		for(int j=m_EventLabels->size()-1; j>=0; j--)
		{
			if((*m_EventLabels)[j].GetEventType()==type) 
				(*m_EventLabels)[j].SetEventSeqNo(1);
		}
		
		// Don't remove blank separate label
		m_DBEventList.DeleteItem(i);
	}

}

/******************************************************************************************/
/* 									OnFaxRemoveEventButton								  */
/*----------------------------------------------------------------------------------------*/ 
/* Remove an event type information from faxing											  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnFaxRemoveEventButton() 
{	
int i=-1;
CString type, label;

	// TODO: Add your control notification handler code here
	i = m_FaxEventList.GetFirstSelectedItem();

	if(i<0) return;

	// Get the information of the recipient
	label	= m_FaxEventList.GetItemText(i, 0);
	type	= m_FaxEventList.GetItemText(i, 1);
	
	if(type!="")
	{
		for(int j=m_EventLabels->size()-1; j>=0; j--)	
		{
			if((*m_EventLabels)[j].GetEventType()==type) 
				(*m_EventLabels)[j].SetEventSeqNo(-1);
		}
		
		// Don't insert the blank back into the selection
		m_DBEventList.InsertItem(0, type);
	}

	m_FaxEventList.DeleteItem(i);
	
}

/******************************************************************************************/
/* 								OnEventLabelApplyButton									  */
/*----------------------------------------------------------------------------------------*/ 
/* Apply the new label to the event in the list											  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnEventLabelApplyButton() 
{
int i=-1;
int j, k;
CString type, oldlabel;
CFaxEventLabel* tmp;

	// TODO: Add your control notification handler code here
	i = m_FaxEventList.GetFirstSelectedItem();

	if(i<0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please select a valid item first";
		Dlg.DoModal();
		m_Label="";
		UpdateData(false);
		return;
	}

	oldlabel = m_FaxEventList.GetItemText(i, 0);
	type     = m_FaxEventList.GetItemText(i, 1);
	UpdateData(true);

	// No change return;
	if(oldlabel==m_Label) return;

	// Seperator title
	if(type=="")
	{
		// Search for old title
		for(k=m_EventLabels->size()-1; k>=0; k--)
		{
			if((*m_EventLabels)[k].GetEventLabel()==oldlabel) 
			{
				// If separator is being removed
				if(m_Label=="" && (*m_EventLabels)[k].GetEventType()=="")
					m_EventLabels->erase(&(*m_EventLabels)[k]);	
				
				if(m_Label!="" && (*m_EventLabels)[k].GetEventType()=="")
						(*m_EventLabels)[k].SetEventLabel(m_Label);
			}
		}

		// New title being created
		if(oldlabel="" && m_Label!="")
		{
			// Create new title
			tmp = new CFaxEventLabel(m_Label, "", "", 1);
			m_EventLabels->push_back(*tmp);
		}
	}
	else // Normal IR field
	{
		// Update label in memory
		for(j=m_EventLabels->size()-1; j>=0; j--)
		{
			if((*m_EventLabels)[j].GetEventLabel()==oldlabel && (*m_EventLabels)[j].GetEventType()==type) 
				(*m_EventLabels)[j].SetEventLabel(m_Label);

		}
	}

	m_FaxEventList.SetItemText(i, 0, m_Label);		

}

/******************************************************************************************/
/* 								OnClickFaxEventLabelList								  */
/*----------------------------------------------------------------------------------------*/ 
/* Show the label on the edit box for the selected event type							  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnClickFaxEventLabelList(NMHDR* pNMHDR, LRESULT* pResult) 
{
int i=-1;

	// TODO: Add your control notification handler code here
	i = m_FaxEventList.GetFirstSelectedItem();
	m_Label= m_FaxEventList.GetItemText(i, 0);
	UpdateData(false);

	*pResult = 0;
}

/******************************************************************************************/
/* 								OnFaxEventLabelMoveUpButton								  */
/*----------------------------------------------------------------------------------------*/ 
/* Move selected item up a row															  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnFaxEventLabelMoveUpButton() 
{
int i=-1;

	// TODO: Add your control notification handler code here
	i = m_FaxEventList.GetFirstSelectedItem();
	m_FaxEventList.MoveUp(i);
}

/******************************************************************************************/
/* 								OnFaxEventLabelMoveDownButton							  */
/*----------------------------------------------------------------------------------------*/ 
/* Move selected item down a row														  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnFaxEventLabelMoveDownButton() 
{
int i=-1;

	// TODO: Add your control notification handler code here
	i = m_FaxEventList.GetFirstSelectedItem();
	m_FaxEventList.MoveDown(i);
}

/******************************************************************************************/
/* 								OnFaxIRTypeRadio										  */
/*----------------------------------------------------------------------------------------*/ 
/* Base on selected type update the event list											  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnFaxIRTypeRadio() 
{
	// TODO: Add your control notification handler code here
	UpdateData(true);
	InitialEventList();
}

/******************************************************************************************/
/* 								OnFaxTATypeRadio										  */
/*----------------------------------------------------------------------------------------*/ 
/* Base on selected type update the event list											  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnFaxTATypeRadio() 
{
	// TODO: Add your control notification handler code here
	UpdateData(true);
	InitialEventList();
}

/******************************************************************************************/
/* 											OnOK										  */
/*----------------------------------------------------------------------------------------*/ 
/* Save the content in the Event Label list on the screen to the global variable		  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnOK() 
{
int j=-1;
int counter=0; 
CString label, type, value;
CFaxEventLabel* tmp;
EventLabelVector tmpVector;

CIWApp *pApp = (CIWApp*) AfxGetApp();
CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

/*------------------------------------------*/
/* Corba variables							*/
/*------------------------------------------*/
BOOL CorbaResult;
CCorbaIwClient *pCorbaClient;
::itransport::FaxIrItemStruct tmpStruct;

	// TODO: Add extra validation here
	//Copy the content to a temporary vector
	for(int i=0; i<m_EventLabels->size(); i++)
	{
		tmpVector.push_back((*m_EventLabels)[i]);
	}

	// Remove the content of the event label vector
	m_EventLabels->erase(m_EventLabels->begin(), m_EventLabels->end());

	for(j=0; ;j++)
	{

		label	= m_FaxEventList.GetItemText(j, 0);
		type	= m_FaxEventList.GetItemText(j, 1);

		// Continue when encounter empty field
		if(label=="" && type =="") 
		{
			if(counter<20)
			{
				counter++;
				continue;
			}
			else 
				break;
		}
		else
			counter=0;


		// Handle separator title
		if(label!="" && type =="")
		{
			// Search for existing title
			for(int k=0; k<tmpVector.size();k++)
			{
				if(tmpVector[k].GetEventLabel()==label && tmpVector[k].GetEventType()=="")
				{
					m_EventLabels->push_back(tmpVector[k]);
					tmpVector.erase(&tmpVector[k]);
					break;
				}					
			}
			

			// Reset and continue
			label="";
			continue;
		}

		// Get the value from the original list
		for(int l=0; l<tmpVector.size();l++)
		{
			if(tmpVector[l].GetEventType()==type)
			{
				// insert a new event label into the vector
				tmp = new CFaxEventLabel(label, type, "", 1);
				m_EventLabels->push_back(*tmp);
				tmpVector.erase(&tmpVector[l]);
				break;
			}
		}
		// Reset value of the string
		label=type=value="";
	}

	// Store the unselected IR field
	for(int m=0; m<tmpVector.size();m++)
	{
		if(tmpVector[m].GetEventType()!="")
			m_EventLabels->push_back(tmpVector[m]);
	}

	/*------------------------------------------------------------------------------------*/
	/* CORBA function to update list													  */
	/*------------------------------------------------------------------------------------*/
	// Allocation memory for the sequence
	::itransport::FaxIrItemStruct* dynamicArray = ::itransport::FaxIrItemStructSeq::allocbuf((::CORBA::ULong)m_EventLabels->size());
	::itransport::FaxIrItemStructSeq IrItem_List((::CORBA::ULong)m_EventLabels->size(), (::CORBA::ULong)m_EventLabels->size(), dynamicArray, 1);

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();


	for(short x=0, y=0; x<m_EventLabels->size(); x++)
	{
		tmpStruct.IR_FIELD   = (*m_EventLabels)[x].GetEventType();
		// Reassign sequence no.
		if((*m_EventLabels)[x].GetEventSeqNo()>=0)
			tmpStruct.DISP_SEQ   = y++;
		else//For not select IR type
			tmpStruct.DISP_SEQ   = -1;
		tmpStruct.FIELD_DESC = (*m_EventLabels)[x].GetEventLabel();

		IrItem_List[x] = tmpStruct;
	}

	if(m_SelectedType==0)
	{

		CorbaResult = pCorbaClient->Update_FaxTempl(pFrame->m_Globe.sCurrentUserID, 
													"IR", IrItem_List);
		// Error in CORBA call
		if(CorbaResult==FALSE)
		{
			CDialog::OnOK();
			return;
		}
	}
	else
	{
		CorbaResult = pCorbaClient->Update_FaxTempl(pFrame->m_Globe.sCurrentUserID, 
													"TA", IrItem_List);
		// Error in CORBA call
		if(CorbaResult==FALSE)
		{
			CDialog::OnOK();
			return;
		}
	}
	/*------------------------------------------------------------------------------------*/
	/* End CORBA function																  */
	/*------------------------------------------------------------------------------------*/

	delete m_IRLabels;
	delete m_TALabels;
	m_EventLabels=NULL;

	CDialog::OnOK();
}

/******************************************************************************************/
/* 											OnCancel									  */
/*----------------------------------------------------------------------------------------*/ 
/* Release memory																		  */
/******************************************************************************************/
void CFaxEventInfoDlg::OnCancel() 
{
	// TODO: Add extra cleanup here
	delete m_IRLabels;
	delete m_TALabels;
	m_EventLabels=NULL;
	
	CDialog::OnCancel();
}


void CFaxEventInfoDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}

BOOL CFaxEventInfoDlg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/Fax/View Fax Template.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
