/******************************************************************************************/
/* 								MessagingSvcDlg.cpp										  */
/*----------------------------------------------------------------------------------------*/
/*					This class is to implement IW Fax template form						  */
/*----------------------------------------------------------------------------------------*/
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "GlobeVar.h"
#include <process.h>
#include <Shellapi.h>
#include "MessagingSvcDlg.h"
#include "StringUtil.h"
#include "ConfigFile.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define LIMIT_TEXT 750

/////////////////////////////////////////////////////////////////////////////
// CMessagingSvcDlg dialog

CString	CMessagingSvcDlg::m_MsgType="NEW";
int		CMessagingSvcDlg::m_nIRID=-1;
CString	CMessagingSvcDlg::m_nTAID="";

/******************************************************************************************/
/*									Constructor											  */
/******************************************************************************************/
CMessagingSvcDlg::CMessagingSvcDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CMessagingSvcDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CMessagingSvcDlg)
	m_Message = _T("");
	m_sCount = _T("");
	//}}AFX_DATA_INIT
	m_SenderNo	= "9999999";
	m_MsgLog	= _T("");;
}

/******************************************************************************************/
/*									DoDataExchange										  */
/******************************************************************************************/
void CMessagingSvcDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CMessagingSvcDlg)
	DDX_Control(pDX, IDC_STATUS, m_Status);
	DDX_Control(pDX, IDC_MSGSELRECIPIENTS_LIST, m_MsgRecipientList);
	DDX_Control(pDX, IDC_MSGALLRECIPIENTS_LIST, m_RecipientList);
	DDX_Text(pDX, IDC_MSGMESSAGE_EDIT, m_Message);
	DDX_Text(pDX, IDC_COUNT, m_sCount);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CMessagingSvcDlg, CDialog)
	//{{AFX_MSG_MAP(CMessagingSvcDlg)
	ON_BN_CLICKED(IDC_MSGADDRECIPIENT_BUTTON, OnMsgAddRecipientButton)
	ON_BN_CLICKED(IDC_MSGREMOVERECIPIENT_BUTTON, OnMsgRemoveRecipientButton)
	ON_BN_CLICKED(ID_MSGSEND_BUTTON, OnMsgSendButton)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	ON_EN_CHANGE(IDC_MSGMESSAGE_EDIT, OnChangeMsgmessageEdit)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMessagingSvcDlg message handlers
/******************************************************************************************/
/*									OnInitDialog										  */
/******************************************************************************************/
BOOL CMessagingSvcDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();	//*YL*

	// TODO: Add extra initialization here

	// Get sender no from the file
	CConfigFile ConfigFile;
	_bstr_t phoneno;
	_bstr_t smsServer;

	CString ParamFile = CGlobeVar::CCM_PATH + "Setting.cfg";

	if (!ConfigFile.SetConfigFile(ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Config File";
		Dlg.DoModal();
		return FALSE;
	}

	if (!ConfigFile.GetTagValue("[ITSC Phone No]", phoneno))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get ITSC Phone No";
		Dlg.DoModal();
		return FALSE;
	}
#ifdef NEW_FAX_SMS
	if (!ConfigFile.GetTagValue("[SMS Server]", smsServer))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get SMS Server IP address";
		Dlg.DoModal();
		return FALSE;
	}
	m_SmsServer = (char*)smsServer;
#endif
	m_SenderNo = (char*)phoneno;

	//Set dialog position
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	// Setup the list box for the fax template
	m_RecipientList.SetGridLines(TRUE);
	m_RecipientList.SetHeadings(_T("Recipient,200; Handphone No.,100"));
	m_MsgRecipientList.SetGridLines(TRUE);
	m_MsgRecipientList.SetHeadings(_T("Recipient,200; Handphone No.,100"));

	// Clear the content before start
	Reset();

	// Initialise the dialog information
	InitrecipientList();
	InitMsgContent();
	((CEdit*)GetDlgItem(IDC_MSGMESSAGE_EDIT))->SetLimitText(LIMIT_TEXT);

	//Disable Send Button if message character count is 0.
	GetDlgItem(ID_MSGSEND_BUTTON)->EnableWindow(FALSE);
	if(m_Message.GetLength() > 0)
	{
		GetDlgItem(ID_MSGSEND_BUTTON)->EnableWindow(TRUE);
	}


    // Initialize the status text
    m_Status.SetWindowText(_T("Status: Ready"));
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/*									InitrecipientList									  */
/*----------------------------------------------------------------------------------------*/
/*	Get the initial recipients from DB													  */
/******************************************************************************************/
void CMessagingSvcDlg::InitrecipientList()
{
	CString GroupName;
	CFaxRecipient*		 tmprecipient;
	CFaxGroupRecipient*  tmpGroup;
	MemberVector		 tmpVector;

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;
	::itransport::RecipientStructSeq_var vRecpList;
	::itransport::RecipientGroupStructSeq_var vRecGrpList;
	::itransport::RGMappingStructSeq_var vRecGrpMapList;

	/*------------------------------------------------------------------------------------*/
	/* CORBA function to retrieve recipient data from DB								  */
	/*------------------------------------------------------------------------------------*/
	CorbaResult = pCorbaClient->GetConfig_Recipients(vRecpList.out());
	// Error in CORBA call
	if(CorbaResult==FALSE)
		return;

	for (::CORBA::ULong a = 0; a < vRecpList->length(); a++)
	{
		tmprecipient = new CFaxRecipient(CString(vRecpList[a].NAME), CString(vRecpList[a].SALUTATION),
				CString(vRecpList[a].DESIGNATION), CString(vRecpList[a].ORGANIZATION),
				CString(vRecpList[a].HANDPHONE),  CString(vRecpList[a].PHONE_NO),
				CString(vRecpList[a].PGR_NO), CString(vRecpList[a].FAX_NO));

		m_Recipients.push_back(*tmprecipient);
	}

	// Only include those with valid handphone or pager no.
	for(int b=0; b<m_Recipients.size(); b++)
	{
		if(m_Recipients[b].GetHandphoneNo()!="0" || m_Recipients[b].GetHandphoneNo()!="")
			m_RecipientList.InsertItem(0, m_Recipients[b].GetName(), m_Recipients[b].GetHandphoneNo());
		else if(m_Recipients[b].GetPagerNo()!="0" || m_Recipients[b].GetPagerNo()!="")
			m_RecipientList.InsertItem(0, m_Recipients[b].GetName(), m_Recipients[b].GetPagerNo());
	}

	/*------------------------------------------------------------------------------------*/
	/* CORBA function to retrieve group recipient data from DB		 					  */
	/*------------------------------------------------------------------------------------*/
	CorbaResult = pCorbaClient->GetConfig_RGMappings(vRecGrpMapList.out());
	// Error in CORBA call
	if(CorbaResult==FALSE)
		return;

	CorbaResult = pCorbaClient->GetConfig_RecipientGroups(vRecGrpList.out());
	// Error in CORBA call
	if(CorbaResult==FALSE)
		return;

	// Get the member of the group
	for (::CORBA::ULong i = 0; i < vRecGrpList->length(); i++)
	{
		GroupName = CString(vRecGrpList[i].GROUP_ID);

		// Search for the member base on group name
		for(::CORBA::ULong j = 0; j < vRecGrpMapList->length(); j++)
		{
			if(GroupName == CString(vRecGrpMapList[j].GROUP_ID))
				tmpVector.push_back(CString(vRecGrpMapList[j].RECIPIENT_NAME));
		}
		// Add the member into the group
		tmpGroup = new CFaxGroupRecipient(GroupName, CString(vRecGrpList[i].GROUP_DESC), tmpVector );
		m_GroupRecipients.push_back(*tmpGroup);

		// Erase the content of the temp vector
		tmpVector.erase(tmpVector.begin(), tmpVector.end());
	}

	for(int k=0; k<m_GroupRecipients.size(); k++)
		m_RecipientList.InsertItem(0, m_GroupRecipients[k].GetGroupName(), "");
}

/******************************************************************************************/
/*									InitMsgContent										  */
/*----------------------------------------------------------------------------------------*/
/*	Create a paging message																  */
/******************************************************************************************/
void CMessagingSvcDlg::InitMsgContent()
{
	if(m_nTAID!="" && m_MsgType=="TA")
		m_Message = "Call ITSC: " +m_SenderNo+ "; Alarm ID: " +m_nTAID;
	else if (m_MsgType=="IR")
		m_Message = InterpretIR();
	else // New message or Eror;
		m_Message = "";

	m_sCount.Format("%d/%d",m_Message.GetLength(), LIMIT_TEXT);
	UpdateData(false);
}

/******************************************************************************************/
/*									InterpretIR											  */
/*----------------------------------------------------------------------------------------*/
/*	Interpret information for IR message												  */
/******************************************************************************************/
CString CMessagingSvcDlg::InterpretIR()
{
	int nSize=0;
	long timeInSec=0;
	CString temp="";
	CString msg="";

	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	// For interpreting IR fields
	CIRHandling*		 IRInterpretor;

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();;
	::itransport::Itpt_IR_var retIR;
	itransport::IR_Obstacle	_obstval;

	/*------------------------------------------------------------------------------------*/
	/* Incident Record																	  */
	/*------------------------------------------------------------------------------------*/
	// If don't process IR if IR number is negative
	if(m_nIRID < 0)
		return "Invalid IR number";

	if(m_nIRID > 0 && m_MsgType=="IR")
	{
		/*--------------------------------------------------------------------------------*/
		/* CORBA function to retrieve selected IR data from DB							  */
		/*--------------------------------------------------------------------------------*/
		unsigned char bEditable;

		if (sParentType.CompareNoCase("Current") == 0)
			CorbaResult = pCorbaClient->GetIR(pFrame->m_Globe.sCurrentUserID,
					m_nIRID, retIR.out(), bEditable);
		if (sParentType.CompareNoCase("History") == 0)
			CorbaResult = pCorbaClient->GetHistIR(pFrame->m_Globe.sCurrentUserID,
					m_nIRID, retIR.out());

		// Error in CORBA call
		if(CorbaResult==FALSE)
		{
			AfxMessageBox("CORBA Error: Not able to retrieve IR information");
			return "Error in retrieving IR";
		}

		// Get IR pointer from IW class
		IRInterpretor = ((CIWApp*)AfxGetApp())->pIRHandling;

		// Iniitalise values
		nSize=0;
		temp  = msg = "";
		timeInSec = 0;

		/*--------------------------------------------------------------------------------*/
		/* Interpret IR type															  */
		/* Type 2, 6, 10, 12, 13 is removed event										  */
		/*--------------------------------------------------------------------------------*/
		//	msg = GetIRType(retIR->irmain.TYPE);

		switch(retIR->irmain.TYPE)
		{
			case ACCIDENT:
				msg = "ACC;";
				break;
			case ROADWORK:
				msg = "RD WORKS;";
				break;
			case VEHICLEBREAKDOWN:
				msg = "VEH BREAKDOWN;";
				break;
			case WEATHER:
				msg = "WEATHER;";
				break;
			case OBSTACLE:
				{
					// For Obstacle, use it description
					itransport::_extract_from_any(retIR->irtype, _obstval);

					// Interpret Obstaclet Type
					nSize=IRInterpretor->IrObstacleTypeBuffer.GetSize();
					for (int i=0; i<nSize; i++)
					{
						if(_obstval.OBSTACLE_TYPE==IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_ID)
						{
							msg = IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_DESC;
							msg.MakeUpper();
							msg +=";";
							break;
						}
					}
				}
				break;
			case ROADBLOCK:
				msg = "RD BLOCK;";
				break;
			case SLOWTRAFFIC:
				msg = "SLOW TRAFFIC;"; // add 2007-09-12 Slow Traffic -> Heavy Traffic, MJR-62 by H.B.
				break;
			case MISCELLANEOUS:
				msg = "MISC;";
				break;
			case DIVERSION:
				msg = "DIVERSION;";
				break;
			case UNATTENDEDVEHICLE:
				msg = "UNATTENDED VEH;";
				break;
			default:
				return "UNDEFINED EVENT TYPE";
		}

		// Attach LTA to the header

		msg = "LTA;"+msg;
		//////////////////////////////////////////////////////////////////////////
		// State, confirmed, in progress, or over
		//////////////////////////////////////////////////////////////////////////

		msg += pApp->pIRHandling->GetVeriDesc(retIR->irmain.VERI_STATE);
		msg += ";";

		//////////////////////////////////////////////////////////////////////////
		// Expressway name
		//////////////////////////////////////////////////////////////////////////
		msg += retIR->irmain.ROAD_NAME;
		msg += ";";
		//////////////////////////////////////////////////////////////////////////
		// Direction of Travel
		//////////////////////////////////////////////////////////////////////////
		if(retIR->irmain.LOC_TYPE!=2)
		{
			CString sDir,sRoadName;
			sDir.Format("%d", retIR->irmain.DIR);
			sRoadName = retIR->irmain.ROAD_NAME;
			temp = pApp->pIRHandling->GetDirDesc(sDir, sRoadName);

			temp = temp.Right(temp.GetLength()-7); // Get only the expressway name
			temp.TrimLeft();
			temp.MakeUpper();
			msg+= "(" +temp+ ")";
			msg += ";";

			//////////////////////////////////////////////////////////////////////////
			// Get Landmark
			//////////////////////////////////////////////////////////////////////////

			itransport::StringList_var desc_list;
			pCorbaClient->GetLandmark(pFrame->m_Globe.sCurrentUserID, retIR, desc_list.out());

			// retrieve the values of the two landmark description.
			CString sStartLocation, sCongestionLocation;
			sStartLocation = sCongestionLocation = _T("");
			try{
				sStartLocation = (*desc_list)[0];
				sCongestionLocation = (*desc_list)[1];
			}
			catch (...) {
				CIWErrorLog log;
				log.InsertExceptionError(_T("(*desc_list)[0]"),_T("(*desc_list)[1]"));
			}

			// Main, Ext, Entrance
			int nCode = retIR->irmain.LOC_CODE;
			CString sLocDetail;
			switch(nCode)
			{
				case 0: // Main Carriage way
					msg +="near ";
					msg += sStartLocation;
					break;
				case 1:
					msg += "at ";
					sLocDetail = retIR->irmain.LOC_DETAIL;
					msg += pApp->pIRHandling->GetExitDesc(sLocDetail);
					msg += " EXIT";
					break;
				case 2:
					msg += "at ";
					sLocDetail = retIR->irmain.LOC_DETAIL;
					msg += pApp->pIRHandling->GetEntranceDesc(sLocDetail);
					msg += " ENT";
					break;
			}

			msg += ";";
			// fill in congestion landmark,
			CString sLaneBlockage = retIR->irmain.LANE_BLOCKAGE;
			msg += GetLaneBlockDesc(sLaneBlockage);
			sCongestionLocation.TrimLeft();
			sCongestionLocation.TrimRight();
			// if the IR does contain congestion
			if (sCongestionLocation.CompareNoCase(_T("")) == 0
					||
					sCongestionLocation.CompareNoCase(_T("unknown")) ==0)
			{
			}

			else
			{
				msg +="Jam upto ";
				msg +=sCongestionLocation;
				msg +=";";
			}
		}

		/*--------------------------------------------------------------------------------*/
		/* Arterial Road																  */
		/*--------------------------------------------------------------------------------*/
		else
		{
			// Road Name
			msg = msg + "(";
			msg = msg + retIR->irmain.UP_NODE_DESC;
			msg = msg + " - ";
			msg = msg + retIR->irmain.DN_NODE_DESC;
			msg = msg +")";
			msg = msg +";";

			CString sLaneBlockage = retIR->irmain.LANE_BLOCKAGE;
			msg += GetLaneBlockDesc(sLaneBlockage);
		}

		IRInterpretor = NULL;

		// release IR
		pCorbaClient->ReleaseIR(pFrame->m_Globe.sCurrentUserID, m_nIRID);
	} // End of if

	return msg;
}

/******************************************************************************************/
/*									Reset												  */
/*----------------------------------------------------------------------------------------*/
/*	Reset the variable in the class														  */
/******************************************************************************************/
void CMessagingSvcDlg::Reset()
{
	// For new message
	if(m_MsgType=="NEW")
	{
		m_nIRID=-1;
		m_nTAID="";
	}

	m_MsgLog  = _T("");
	m_Message = _T("");
	m_Recipients.erase(m_Recipients.begin(), m_Recipients.end());
	m_GroupRecipients.erase(m_GroupRecipients.begin(), m_GroupRecipients.end());
}

/******************************************************************************************/
/*									OnMsgAddRecipientButton								  */
/*----------------------------------------------------------------------------------------*/
/*	Add the recipient from the list														  */
/******************************************************************************************/
void CMessagingSvcDlg::OnMsgAddRecipientButton()
{
int i=0;
CString recipient, pageNo;

	// TODO: Add your control notification handler code here
	// Get the selected item
	i = m_RecipientList.GetFirstSelectedItem();

	// Get the information of the recipient and add it to the fax recipient list
	recipient = m_RecipientList.GetItemText(i, 0);
	pageNo = m_RecipientList.GetItemText(i, 1);
	if(recipient!="" || pageNo!="")
		m_MsgRecipientList.InsertItem(1, recipient, pageNo);
	else
		return;

	// Delete the item from the recipient list
	m_RecipientList.DeleteItem(i);
}

/******************************************************************************************/
/*									OnMsgRemoveRecipientButton							  */
/*----------------------------------------------------------------------------------------*/
/*	Remove the recipient from the list													  */
/******************************************************************************************/
void CMessagingSvcDlg::OnMsgRemoveRecipientButton()
{
int i=0;
CString recipient, pageNo;

	// TODO: Add your control notification handler code here
	// Get the selected item
	i=m_MsgRecipientList.GetFirstSelectedItem();

	// Get the information of the fax recipient and add it to the recipient list
	recipient = m_MsgRecipientList.GetItemText(i, 0);
	pageNo = m_MsgRecipientList.GetItemText(i, 1);
	if(recipient!="")
		m_RecipientList.InsertItem(1, recipient, pageNo);
	else
		return;

	// Delete the item from the fax recipient list
	m_MsgRecipientList.DeleteItem(i);
}

/******************************************************************************************/
/* 										GetSenderFaxNo									  */
/*----------------------------------------------------------------------------------------*/
/*	Get the preconfigure sender fax no													  */
/******************************************************************************************/
void CMessagingSvcDlg::GetSenderInfo()
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> *UserList;

	UserList = &(pFrame->m_Globe.aUserList);

	m_Sender = "";

	// To get information from user profile.
	for(int i=0; i<UserList->GetSize();i++)
	{
		if(pFrame->m_Globe.sCurrentUserID==(*UserList)[i].sUSER_ID)
			m_Sender = (*UserList)[i].sUSER_NAME; //+ "," +(*UserList)[i].sUSER_DESC ;
	}
}

/******************************************************************************************/
/*									OnMsgSendButton										  */
/*----------------------------------------------------------------------------------------*/
/*	Sending page message to the selected recipients										  */
/******************************************************************************************/
void CMessagingSvcDlg::OnMsgSendButton()
{
	MemberVector* tmpVector;
	CString RecipientName;
	CString PhoneNumber;
	CString DialParameter="";
	CString MSgCmd="";
	// Message for sending to telalert client
	CString MesssageParameter;

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;
	int nRet(-1);

	UpdateData(true);
	m_Message.Replace("_", "-");
	//MesssageParameter = " -m " +m_Message;
	MesssageParameter = " -m \"" + m_Message + "\"" ;   // yxb 14/07/2005

	m_MsgLog = "";

	// Check if a recipient is selected first
	RecipientName = m_MsgRecipientList.GetItemText(0, 0);
	if(RecipientName=="")
	{
		AfxMessageBox("Please select a recipient first");
		return;
	}

	//Check if alphanumeric characters are more than 3
	CString tempString = m_Message;
	int n = tempString.Remove(' ');
	
	int nSize = tempString.GetLength();
	if (nSize < 3)
	{
		AfxMessageBox("SMS must have a least 3 alphanumeric characters.");
		return;
	}

	// Get the recipient name and handphone no.
	for(int i=0;;i++)
	{
		RecipientName  = m_MsgRecipientList.GetItemText(i, 0);
		PhoneNumber	   = m_MsgRecipientList.GetItemText(i, 1);

		// No more recipient
		if(RecipientName=="") break;

		// For group recipients
		if(PhoneNumber=="")
		{
			for(int x=0; x<m_GroupRecipients.size(); x++)
			{
				if(m_GroupRecipients[x].GetGroupName() == RecipientName)
				{
					tmpVector = m_GroupRecipients[x].GetGroupMembers();
					break;
				}
			}
			CString status = "Status: Sending to group ";
			status += RecipientName;
			status += "...";

			//reset the string for each group
			DialParameter="";

			// Find out recipient in the group
			for(int y=0; y<tmpVector->size(); y++)
			{
				RecipientName	= (*tmpVector)[y];

				for(int z=0; z<m_Recipients.size(); z++)
				{
					if(m_Recipients[z].GetName() == RecipientName)
					{
						PhoneNumber = m_Recipients[z].GetHandphoneNo();

						if(PhoneNumber!="" || PhoneNumber!="0")
							DialParameter += PhoneNumber+ " ";

						m_MsgLog+= RecipientName+ "," + PhoneNumber+ ",";
						break;
					}
				}
			}
#ifndef NEW_FAX_SMS
			//multiple recipient
			MSgCmd		= "C:\\Telalert\\telalert.exe -cpl GSMModem " + DialParameter + MesssageParameter;
			//			nRet = WinExec(MSgCmd, SW_HIDE);
			nRet = system(MSgCmd);
			if (nRet >0 && nRet <=85)
				AfxMessageBox("Failed in sending the message!",MB_ICONSTOP);
			else
				AfxMessageBox("Message sent!");
#endif
#ifdef NEW_FAX_SMS
			m_Status.SetWindowText(status);
			if (SendMultipleRecipients(DialParameter, m_Message) == 0){
				m_Status.SetWindowText("Status: Message sent");
				AfxMessageBox("Message sent");
			}
			else
				m_Status.SetWindowText("Status: Sending failed");
#endif
		}
		else
		{
#ifndef NEW_FAX_SMS
			// single
			m_MsgLog+= RecipientName+ "," + PhoneNumber+ ",";
			DialParameter		= "-pin " +PhoneNumber;
			MSgCmd		= "C:\\Telalert\\telalert.exe -c GSMModem " + DialParameter + MesssageParameter;
			nRet = system(MSgCmd);
			//			nRet = WinExec(MSgCmd, SW_HIDE);

			if (nRet >0 && nRet <=85)
				AfxMessageBox("Failed in sending the message!",MB_ICONSTOP);
			else
				AfxMessageBox("Message sent!");
#endif
#ifdef NEW_FAX_SMS
			// single
			m_MsgLog 		+= RecipientName+ "," + PhoneNumber+ ",";
			CString status = "Status: Sending to ";
			status += RecipientName;
			status += "...";
			m_Status.SetWindowText(status);
			if (SendSingleRecipient(PhoneNumber, m_Message) == 0) {
				m_Status.SetWindowText("Status: Message sent");
				AfxMessageBox("Message sent");
			}
			else
				m_Status.SetWindowText("Status: Sending failed");
#endif
		}
	}

	m_MsgLog = m_MsgLog.Left(m_MsgLog.GetLength()-1);
	m_MsgLog += "|CONTENT-" + m_Message;

	// Log the command into DB
	CorbaResult = pCorbaClient->Cmd_Log(pFrame->m_Globe.sCurrentUserID, "PAGE_SEND", m_MsgLog);

	// Error in CORBA call
	if(CorbaResult==FALSE)
		return;

	if (nRet == 0)
	{
		Reset();
		CDialog::OnOK();
	}
}

/******************************************************************************************/
/*									OnCancel											  */
/*----------------------------------------------------------------------------------------*/
/*	Cancel the page and close the paging service dialog									  */
/******************************************************************************************/
void CMessagingSvcDlg::OnCancel()
{
	Reset();
	CDialog::OnCancel();
}

void CMessagingSvcDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

BOOL CMessagingSvcDlg::OnHelpInfo(HELPINFO* pHelpInfo)
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd =
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd =
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/New SMS/New SMS.htm",
			HH_DISPLAY_TOPIC,
			NULL) ;
	}

	return(TRUE);
}

//////////////////////////////////////////////////////////////////////////
// this function return the landmark description when pass a expressway name
// direction and kilometer mark.
// Added by yinghe 2004/11/29
//////////////////////////////////////////////////////////////////////////

CString CMessagingSvcDlg::GetLandMark(CString sEway, int direction, double kilometer)
{
	CString sLandmark;
	sLandmark = _T("");

	// call the corba function to get the value.

	return sLandmark;
}

CString CMessagingSvcDlg::GetIRType(int nType)
{
	return _T("");
}

CString CMessagingSvcDlg::GetLaneBlockDesc(CString LaneBlockage)
{
	// Define lane blockage symbols
	CString msg;
	msg = _T("");
	CString LaneBlk[] = { "SH", "LS1", "LS2", "RS1", "RS2", "6", "5", "4", "3", "2", "1" };

	CString temp0, temp1;
	temp1="";
	temp0.Format(_T("%s"), LaneBlockage);
	if(temp0!="")
	{
		char cLane;
		for(int i=0; i<11; i++)
		{
			cLane = temp0.GetAt(i);
			if(cLane == '2' ||cLane =='3' || cLane=='4')
				temp1+=LaneBlk[i]+ ",";
		}

		temp0=temp1.Left(temp1.GetLength()-1);
	}

	msg +="Ln";
	msg +=" ";
	msg +=temp0;
	msg +=" Closed";
	msg +=";";

	return msg;
}

void CMessagingSvcDlg::OnChangeMsgmessageEdit()
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.

	UpdateData(TRUE);

	//Disable Send Button if message character count is 0.
	GetDlgItem(ID_MSGSEND_BUTTON)->EnableWindow(FALSE);

	m_sCount.Format("%d/%d",m_Message.GetLength(), LIMIT_TEXT);
	GetDlgItem(IDC_COUNT)->SetWindowText(m_sCount);

	if(m_Message.GetLength() > 0)
	{
		GetDlgItem(ID_MSGSEND_BUTTON)->EnableWindow(TRUE);
	}

//	UpdateData(false);

	// TODO: Add your control notification handler code here
}

int CMessagingSvcDlg::SendSingleRecipient(CString phoneNumber, CString message)
{
	SHELLEXECUTEINFO sei = {0};
	sei.cbSize 	= sizeof(sei);
	sei.fMask 	= 0;
	sei.lpVerb = "open";
	sei.lpFile = "cmd.exe";
	sei.lpDirectory = ".\\curl";
// 	CString args = "/c curl.exe --silent --show-error \"http://" + m_SmsServer +
// 		"/cmd/system/api/sendsms.cgi?tar_num=" + phoneNumber + "&tar_msg=" +
// 		StringUtil::UrlEncode(message) + "&tar_mode=text\" >sms.out 2>sms.err";

	CString args = "/c curl.exe --silent --show-error \"http://" + m_SmsServer + 
		"/sendsms?tar_num=" + phoneNumber + "&tar_msg=" +
		StringUtil::UrlEncode(message) + "\"" + ">sms.out 2>sms.err";

	CIWErrorLog log;
	log.Message("SendSingleRecipient", args);

	sei.lpParameters = args;

	sei.nShow = SW_HIDE;
	sei.fMask |= SEE_MASK_NOCLOSEPROCESS; //Important

	int ret = ShellExecuteEx(&sei);
	if (!ret)
	{
		CString output;
		output.Format("Failed to execute cmd.exe. Pls ensure that cmd.exe is in PATH");
		AfxMessageBox(output, MB_ICONSTOP);
		return -1;
	}
	else
	{
		//Wait until the process terminates
		WaitForSingleObject(sei.hProcess, INFINITE);

		CStdioFile OutFile, ErrFile;
		CFileException FileException1, FileException2;
		UINT nOpenFlags = CFile::modeRead;
		CString s="", err="";

		if (!ErrFile.Open(".\\curl\\sms.err", nOpenFlags, &FileException1)) {
			FileException1.ReportError();
			ErrFile.Close();
			return -1;
		}
		else {
			while (ErrFile.ReadString(s))
				err += s;
			if (err != "") {
				CString output("Sending failed: ");
				output += err;
				AfxMessageBox(output, MB_ICONSTOP);
				ErrFile.Close();
				return -1;
			}
		}
		ErrFile.Close();

		err = "";
		if (!OutFile.Open(".\\curl\\sms.out", nOpenFlags, &FileException2)) {
			FileException2.ReportError();
			OutFile.Close();
			return -1;
		}
		else {
			while (OutFile.ReadString(s))
				err += s;
			if (err.Find("Sent") == -1) {
				CString output("Sending failed: ");
				output += err;
				AfxMessageBox(output, MB_ICONSTOP);
				OutFile.Close();
				return -1;
			}
		}
		OutFile.Close();

		return 0;
	}
	return -1;
}

int CMessagingSvcDlg::SendMultipleRecipients(CString phoneNumbers, CString message)
{
	CStringArray phoneNumberList;
	StringUtil::Split(phoneNumbers, ' ', phoneNumberList);
	int ret = 0;
	for (int i = 0; i < phoneNumberList.GetSize(); ++i) {
		CString phoneNumber = phoneNumberList.GetAt(i);
		if (phoneNumber != "")
			if (SendSingleRecipient(phoneNumber, message) == -1)
				ret = -1;
	}
	return ret;
}
