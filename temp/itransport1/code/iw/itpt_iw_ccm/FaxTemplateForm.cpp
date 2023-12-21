/******************************************************************************************/
/* 								FaxTemplateForm.cpp										  */
/*----------------------------------------------------------------------------------------*/
/*					This class is to implement IW Fax template form						  */
/*----------------------------------------------------------------------------------------*/
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/* Modified         : Yinghe 															  */
/* Date:            :26/02/2004 														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "FaxTemplateForm.h"
#include "FaxEventEditDlg.h"
#include "FaxHTTPManager.h"
#include "MainFrm.h"
#include "GlobeVar.h"
#include "ConfigFile.h"
#include "TechnicalAlarmHandling.h"
#include "ReadingAlarmHandling.h"
//#include <winfax.h>
#include <winspool.h>

using namespace std;

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateForm

IMPLEMENT_DYNCREATE(CFaxTemplateForm, CFormView)

	// Static Variables
	int		CFaxTemplateForm::m_nIRID	= -1;
	CString	CFaxTemplateForm::m_nTAID	= "";
	CString CFaxTemplateForm::m_FaxType = "NEW";
	CString CFaxTemplateForm::sParentType = "Current";
	CString CFaxTemplateForm::m_sSource   = "";

	bool  CFaxTemplateForm::m_bDirectSend = false;
	/******************************************************************************************/
	/* 										Constructor									      */
	/******************************************************************************************/
	CFaxTemplateForm::CFaxTemplateForm()
: CFormView(CFaxTemplateForm::IDD)
{
	//{{AFX_DATA_INIT(CFaxTemplateForm)
	m_Remark = _T("");
	m_EventStatus = _T("CONFIRMED");
	m_ReferenceNo = _T("00001");
	m_RemarkChk = TRUE;
	m_SelectedType = 0;
	//}}AFX_DATA_INIT
	m_FaxServer = _T("");
	m_FaxLog	= _T("");

	m_Sender = _T("");
	m_SenderNo = _T("");

	m_IRLabels=NULL;
	m_TALabels=NULL;
}

/******************************************************************************************/
/* 										Destructor									      */
/******************************************************************************************/
CFaxTemplateForm::~CFaxTemplateForm()
{
	Reset();
}

/******************************************************************************************/
/* 										DoDataExchange								      */
/******************************************************************************************/
void CFaxTemplateForm::DoDataExchange(CDataExchange* pDX)
{
	CFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxTemplateForm)
	DDX_Control(pDX, IDC_FAX_STATUS, m_Status);
	DDX_Control(pDX, IDC_FAXSELRECIPIENTS_LIST, m_FaxRecipientList);
	DDX_Control(pDX, IDC_FAXALLRECIPIENTS_LIST, m_RecipientList);
	DDX_Control(pDX, IDC_FAXEVENT_LIST, m_EventList);
	DDX_Text(pDX, IDC_FAXREMARK_EDIT, m_Remark);
	DDV_MaxChars(pDX, m_Remark, 1000);
	DDX_Text(pDX, IDC_FAXEVENTSTATUS_EDIT, m_EventStatus);
	DDX_Text(pDX, IDC_FAXREFERENCENO_EDIT, m_ReferenceNo);
	DDX_Check(pDX, IDC_FAXREMARK_CHECK, m_RemarkChk);
	DDX_Radio(pDX, IDC_FAXTEMPLATEIRTYPE_RADIO, m_SelectedType);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CFaxTemplateForm, CFormView)
	//{{AFX_MSG_MAP(CFaxTemplateForm)
	ON_BN_CLICKED(ID_FAXSEND_BUTTON, OnFaxSendButton)
	ON_BN_CLICKED(IDC_FAXPREVIEW_BUTTON, OnFaxPreviewButton)
	ON_BN_CLICKED(IDC_FAXADDRECIPIENT_BUTTON, OnFaxAddRecipientButton)
	ON_BN_CLICKED(IDC_FAXREMOVERECIPIENT_BUTTON, OnFaxRemoveRecipientButton)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_FAXCANCEL_BUTTON, OnFaxCancelButton)
	ON_NOTIFY(NM_DBLCLK, IDC_FAXEVENT_LIST, OnDblClkFaxEventList)
	ON_BN_CLICKED(IDC_FAXREMARK_CHECK, OnFaxRemarkCheck)
	ON_BN_CLICKED(IDC_FAXTEMPLATEIRTYPE_RADIO, OnFaxTemplateIRTypeRadio)
	ON_BN_CLICKED(IDC_FAXTEMPLATETATYPE_RADIO, OnFaxTemplateTATypeRadio)
ON_COMMAND(ID_HELP, OnHelp)
	//}}AFX_MSG_MAP
	ON_COMMAND(ID_FILE_PRINT, CFormView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CFormView::OnFilePrint)
ON_COMMAND(ID_FILE_PRINT_PREVIEW, CFormView::OnFilePrintPreview)

END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CFaxTemplateForm diagnostics

#ifdef _DEBUG
	/******************************************************************************************/
	/* 										AssertValid									      */
	/******************************************************************************************/
	void CFaxTemplateForm::AssertValid() const
{
	CFormView::AssertValid();
}

/******************************************************************************************/
/* 											Dump									      */
/******************************************************************************************/
void CFaxTemplateForm::Dump(CDumpContext& dc) const
{
	CFormView::Dump(dc);
}

/******************************************************************************************/
/* 											GetDocument								      */
/******************************************************************************************/

CFaxTemplateDoc* CFaxTemplateForm::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CFaxTemplateDoc)));
	return (CFaxTemplateDoc*)m_pDocument;
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateForm message handlers
/******************************************************************************************/
/* 										OnCreate										  */
/*----------------------------------------------------------------------------------------*/
/*	Executed before the creation of window												  */
/******************************************************************************************/
int CFaxTemplateForm::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	// TODO: Add your specialized creation code here
	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	GetFaxRefNo();
	return 0;
}

/******************************************************************************************/
/* 										OnDestroy										  */
/*----------------------------------------------------------------------------------------*/
/*	Executed before the destrunction of window											  */
/******************************************************************************************/
void CFaxTemplateForm::OnDestroy()
{
	CFormView::OnDestroy();

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pFaxTemplateForm=NULL;
}

/******************************************************************************************/
/*	 									OnPrint											  */
/*----------------------------------------------------------------------------------------*/
/*	Call by window when doing printing and print preview								  */
/******************************************************************************************/
void CFaxTemplateForm::OnPrint(CDC* pDC, CPrintInfo* pInfo)
{
	CreateFaxContent(pDC);

	char sDefaultPrinterName[512];
	DWORD printer_size = 512;
	GetDefaultPrinter(sDefaultPrinterName, &printer_size);

	SetDefaultPrinter(_T("NetPrintQueue2Fax"));

	CFormView::OnPrint(pDC, pInfo);

	SetDefaultPrinter(sDefaultPrinterName);
}

/******************************************************************************************/
/*	 								OnPreparePrinting									  */
/*----------------------------------------------------------------------------------------*/
/*	Call by window before doing printing and print preview								  */
/******************************************************************************************/
BOOL CFaxTemplateForm::OnPreparePrinting(CPrintInfo* pInfo)
{
	//////////////////////////////////////////////////////////////////////////
	// The following is the original code
	BOOL bRet = FALSE;
	//	CPrintDialog *obj = new CPrintDialog(FALSE,PD_PRINTTOFILE ,NULL);
	//	pInfo->m_pPD = obj;
	pInfo->m_bDirect = FALSE;

	if( ! pInfo->m_bPreview )
	{
		pInfo->m_bPreview = TRUE;
		bRet = DoPreparePrinting( pInfo );
	}
	else
	{
		DoPreparePrinting(pInfo);
		bRet = CFormView::OnPreparePrinting( pInfo );
	}
	return bRet;
}

/******************************************************************************************/
/*	 								OnEndPrinting										  */
/*----------------------------------------------------------------------------------------*/
/*	Call by window when finishing printing and print preview							  */
/******************************************************************************************/
void CFaxTemplateForm::OnEndPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CFormView::OnEndPrinting(pDC, pInfo);
}

/******************************************************************************************/
/*	 								OnBeginPrinting										  */
/*----------------------------------------------------------------------------------------*/
/*	Call by window when begining printing and print preview								  */
/******************************************************************************************/
void CFaxTemplateForm::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CFormView::OnBeginPrinting(pDC, pInfo);
}

/******************************************************************************************/
/*	 								OnFaxCancelButton									  */
/*----------------------------------------------------------------------------------------*/
/* Close of the template form															  */
/******************************************************************************************/
void CFaxTemplateForm::OnFaxCancelButton()
{
	GetDocument()->OnCloseDocument();
}

/******************************************************************************************/
/* 										OnInitialUpdate									  */
/*----------------------------------------------------------------------------------------*/
/*	Set the necessary parameter before the dialog is displayed							  */
/******************************************************************************************/
void CFaxTemplateForm::OnInitialUpdate()
{
	int counter=0;
	RECT rc;
	CString str;

	CFormView::OnInitialUpdate();

	// Get the fax server name and sender fax no from file
	CConfigFile ConfigFile;
	_bstr_t faxserver, itscno;

	CString ParamFile = CGlobeVar::CCM_PATH + "Setting.cfg";

	if (!ConfigFile.SetConfigFile(ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Config File";
		Dlg.DoModal();
		return;
	}

	if (!ConfigFile.GetTagValue("[Fax Server]", faxserver))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get Fax server";
		Dlg.DoModal();
	}
	m_FaxServer = (char*)faxserver;

	if (!ConfigFile.GetTagValue("[ITSC Fax No]", itscno))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get ITSC Fax No";
		Dlg.DoModal();
	}
	m_SenderNo = (char*)itscno;

	// Set windows position
	rc.top=0;
	rc.bottom=876;
	rc.left=0;
	rc.right=860;
	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Fax Template");

	SetSelection();

	// Check if it is a new fax
	if(m_FaxType=="NEW")
	{
		Reset();
		((CEdit*)GetDlgItem(IDC_FAXEVENTSTATUS_EDIT))->SetReadOnly(FALSE);
		//		GetDlgItem(IDC_FAXTEMPLATEIRTYPE_RADIO)->EnableWindow(true);
		//		GetDlgItem(IDC_FAXTEMPLATETATYPE_RADIO)->EnableWindow(true);
	}
	else
	{
		((CEdit*)GetDlgItem(IDC_FAXEVENTSTATUS_EDIT))->SetReadOnly();
		//		GetDlgItem(IDC_FAXTEMPLATEIRTYPE_RADIO)->EnableWindow(false);
		//		GetDlgItem(IDC_FAXTEMPLATETATYPE_RADIO)->EnableWindow(false);
	}

	// Initial event vector list
	if(m_IRLabels==NULL) m_IRLabels = new EventLabelVector;
	if(m_TALabels==NULL) m_TALabels = new EventLabelVector;

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pFaxTemplateForm=pParentFrame;

	// Setup the list box for the fax template
	m_RecipientList.SetGridLines(TRUE);
	m_RecipientList.SetHeadings(_T("Recipient,200; Fax No.,80"));
	m_FaxRecipientList.SetGridLines(TRUE);
	m_FaxRecipientList.SetHeadings(_T("Recipient,200; Fax No.,80"));

	m_EventList.SetGridLines(TRUE);
	m_EventList.SetHeadings(_T("Event Label,378; Event Content,380"));

	//Get the initial value
	InitrecipientList();
	InitEventList();
	GetSenderInfo();
	CFunctionControl m_FunctionControl;
	BOOL bIR = m_FunctionControl.IsFunctionValid("SEND_IR_FAX_PAGING");
	BOOL bTA = m_FunctionControl.IsFunctionValid("SEND_TA_FAX_PAGING");

	if (!bIR) m_SelectedType = 1;
	if (!bTA) m_SelectedType = 0;

	m_Status.SetWindowText(_T("Status: Ready"));

	//	GetDlgItem(IDC_FAXTEMPLATEIRTYPE_RADIO)->EnableWindow(bIR);
	//	GetDlgItem(IDC_FAXTEMPLATETATYPE_RADIO)->EnableWindow(bTA);
	UpdateData(FALSE);
	//*YL*------------------------------------------------------------------
}

/******************************************************************************************/
/*								InitrecipientList										  */
/*----------------------------------------------------------------------------------------*/
/*	Get the initial recipients from DB													  */
/******************************************************************************************/
void CFaxTemplateForm::InitrecipientList()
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

	// Only include those with valid fax no.
	for(int b=0; b<m_Recipients.size(); b++)
	{
		if(m_Recipients[b].GetFaxNo()!="0" || m_Recipients[b].GetFaxNo()!="")
			m_RecipientList.InsertItem(0, m_Recipients[b].GetName(), m_Recipients[b].GetFaxNo());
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
/* 										InitEventList									  */
/*----------------------------------------------------------------------------------------*/
/*	Get initial event list from selected template IR data								  */
/******************************************************************************************/
void CFaxTemplateForm::InitEventList()
{
	CFaxEventLabel*		 tmpEvent;
	EventLabelVector*	 tmpEventVector;

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;
	::itransport::FaxIrItemStructSeq_var IrItemList;

	if(m_SelectedType==1)
	{
		if(m_TALabels->empty())
		{
			/*----------------------------------------------------------------------------*/
			/* CORBA function to retrieve selected TA FIELD from DB						  */
			/*----------------------------------------------------------------------------*/
			CorbaResult = pCorbaClient->Get_FaxTempl("TA", IrItemList.out());

			// Error in CORBA call
			if(CorbaResult==FALSE)
				return;

			for (::CORBA::ULong w = 0; w < IrItemList->length(); w++)
			{
				// Not Selected IR field ignore
				if(IrItemList[w].DISP_SEQ < 0) continue;

				tmpEvent =  new CFaxEventLabel(CString(IrItemList[w].FIELD_DESC),
						CString(IrItemList[w].IR_FIELD), "",
						IrItemList[w].DISP_SEQ);
				m_TALabels->push_back(*tmpEvent);
			}
		}
	}
	else
	{
		if(m_IRLabels->empty())
		{
			/*----------------------------------------------------------------------------*/
			/* CORBA function to retrieve selected IR FIELD from DB						  */
			/*----------------------------------------------------------------------------*/
			CorbaResult = pCorbaClient->Get_FaxTempl("IR", IrItemList.out());

			// Error in CORBA call
			if(CorbaResult==FALSE)
				return;

			for (::CORBA::ULong w = 0; w < IrItemList->length(); w++)
			{
				// Not Selected IR field ignore
				if(IrItemList[w].DISP_SEQ < 0) continue;

				tmpEvent =  new CFaxEventLabel(CString(IrItemList[w].FIELD_DESC),
						CString(IrItemList[w].IR_FIELD), "",
						IrItemList[w].DISP_SEQ);
				m_IRLabels->push_back(*tmpEvent);
			}
		}
	}

	// Clear content of the even list
	m_EventList.DeleteAllItems();

	// Interpret IR or TA
	if(m_SelectedType==1)
		tmpEventVector = InterpretTA();
	else
		tmpEventVector = InterpretIR();

	// ignore if return is null from interpretor
	if(tmpEventVector==NULL) return;

	// Insert value into the list
	for(int z=tmpEventVector->size()-1; z>=0; z--)
	{
		// Display only Selected IR type
		if((*tmpEventVector)[z].GetEventSeqNo()>=0)
		{
			// Check if it is a new fax
			if(m_FaxType!="NEW")
				m_EventList.InsertItem(0, (*tmpEventVector)[z].GetEventLabel(), (*tmpEventVector)[z].GetEventValue());
			else
			{
				// To handle label separator
				if((*tmpEventVector)[z].GetEventType()!="")
					m_EventList.InsertItem(0, (*tmpEventVector)[z].GetEventLabel(), "N.A.");
				else
					m_EventList.InsertItem(0, (*tmpEventVector)[z].GetEventLabel(), "");
			}
		}
	}

	UpdateData(false);
}

/******************************************************************************************/
/* 										ConvertDateTime									  */
/*----------------------------------------------------------------------------------------*/
/*	Convert a unix long time into a date/time string format								  */
/******************************************************************************************/
CString CFaxTemplateForm::ConvertDateTime(long sec)
{
	CTime *TTime=NULL;
	CString temp = "";

	TTime = new CTime(sec);
	temp  = TTime->Format("%d-%m-%Y / %H%M hrs");
	delete TTime; //yxb 20/08/2005 memory leak
	return temp;
}

/******************************************************************************************/
/* 										InterpretIR										  */
/*----------------------------------------------------------------------------------------*/
/*	Interpret IR data from the selected IR fields										  */
/******************************************************************************************/
EventLabelVector* CFaxTemplateForm::InterpretIR()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	int nSize0=0;
	int nSize1=0;

	int DangerType=-1;

	long timeInSec=0;

	CString IRField;
	CString temp0, temp1;

	// Define lane blockage symbols
	CString LaneBlk[] = { "SH", "LS1", "LS2", "RS1", "RS2", "6", "5", "4", "3", "2", "1" };

	// For interpreting IR fields
	CIRHandling*		 IRInterpretor;

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;
	::itransport::Itpt_IR_var retIR;

	// Different IR structure
	itransport::IR_Accident				_accidentval;
	itransport::IR_RoadWork				_roadworkval;
	itransport::IR_VehicleBreakdown		_vehbrkdnval;
	itransport::IR_Weather				_weatherval;
	itransport::IR_Obstacle				_obstval;
	itransport::IR_SlowTraffic			_slowtraffval;
	itransport::IR_UnattendedVehicle	_unattendval;

	/*------------------------------------------------------------------------------------*/
	/* Incident Record																	  */
	/*------------------------------------------------------------------------------------*/
	// If don't process IR if IR number is negative
	if(m_nIRID < 0 && m_FaxType=="IR")
	{
		AfxMessageBox("Invalid IR number");
		return NULL;
	}

	if(m_nIRID >= 0 && m_FaxType=="IR")
	{
		/*--------------------------------------------------------------------------------*/
		/* CORBA function to retrieve selected IR data from DB							  */
		/*--------------------------------------------------------------------------------*/
		// Modified by Yinghe 2003/10/19
		unsigned char bEditable;
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

		if (sParentType.CompareNoCase("Current") == 0)
		{
			CorbaResult = pCorbaClient->GetIR(pFrame->m_Globe.sCurrentUserID, m_nIRID, retIR.out(), bEditable);
		}

		if (sParentType.CompareNoCase("History") == 0)
		{
			CorbaResult = pCorbaClient->GetHistIR(pFrame->m_Globe.sCurrentUserID,
					m_nIRID, retIR.out());
			retIR->irmain.VERI_STATE = 4; //hard code here, because OIE does not keep this value in
			// historical IR
		}

		// Error in CORBA call
		if(CorbaResult==FALSE)
		{
			AfxMessageBox("CORBA Error: Not able to retrieve IR	information");
			return NULL;
		}

		//version 6.25
		m_Remark = retIR->irmain.FAX_COMMENTS;

		// Get IR pointer from IW class
		IRInterpretor = pApp->pIRHandling;

		// Interpret Event status
		m_EventStatus = "Undefined";
		nSize0=IRInterpretor->IrVeriStateBuffer.GetSize();

		for (int x=0; x<nSize0; x++)
		{
			if(retIR->irmain.VERI_STATE==IRInterpretor->IrVeriStateBuffer[x].VERI_STATE_ID)
			{
				m_EventStatus = IRInterpretor->IrVeriStateBuffer[x].VERI_STATE_DESC;
				break;
			}
		}

		// Extract the IR data structure
		switch(retIR->irmain.TYPE)
		{
			case ACCIDENT:
				itransport::_extract_from_any(retIR->irtype, _accidentval);
				break;
			case ROADWORK:
				itransport::_extract_from_any(retIR->irtype, _roadworkval);
				break;
			case VEHICLEBREAKDOWN:
				itransport::_extract_from_any(retIR->irtype, _vehbrkdnval);
				break;
			case WEATHER:
				itransport::_extract_from_any(retIR->irtype, _weatherval);
				break;
			case OBSTACLE:
				itransport::_extract_from_any(retIR->irtype, _obstval);
				break;
			case SLOWTRAFFIC:
				itransport::_extract_from_any(retIR->irtype, _slowtraffval);
				break;
			case UNATTENDEDVEHICLE:
				itransport::_extract_from_any(retIR->irtype, _unattendval);
				break;
		}

		// Reference Number = fax reference no + IR ID
		temp0.Format(_T("%d"), retIR->irmain.IR_ID);

		m_ReferenceNo = sCurFaxRefNo + "/IR"+ temp0;

		/*--------------------------------------------------------------------------------*/
		/* Main loop to interpret IR field type											  */
		/*--------------------------------------------------------------------------------*/
		for(int y=0; y<m_IRLabels->size(); y++)
		{
			// Ignore label
			if((*m_IRLabels)[y].GetEventType()=="") continue;

			// Reset values
			nSize0 = nSize1 = 0;
			temp0  = temp1  = "N.A";
			timeInSec = 0;

			IRField = (*m_IRLabels)[y].GetEventType();

			// Handle base IR fields
			if(IRField=="EVENT_TYPE")
			{
				// Interpret IR type
				/*
				   nSize0=IRInterpretor->IrTypeBuffer.GetSize();
				   for (int i=0; i<nSize0; i++)
				   {
				   if(retIR->irmain.TYPE==IRInterpretor->IrTypeBuffer[i].TYPE_ID)
				   {
				   temp0 = IRInterpretor->IrTypeBuffer[i].TYPE_DESC;
				   break;
				   }
				   }
				   *////////////////////////////////// version 6.23 //////////////////
				temp0 =pApp->pIRHandling->GetIRTypeDesc(retIR->irmain.TYPE);
			}
			else if(IRField=="ELS_ID1")
				temp0.Format(_T("%ld"), retIR->irmain.ELS_ID1);

			else if(IRField=="ELS_ID2")
				temp0.Format(_T("%ld"), retIR->irmain.ELS_ID2);

			else if(IRField=="ZONE_ID")
				temp0.Format(_T("%d"), retIR->irmain.ZONE_ID);

			else if(IRField=="START_TIME")
			{
				if(retIR->irmain.START_TIME!=0)
				{
					timeInSec = retIR->irmain.START_TIME/1000;
					temp0 = ConvertDateTime(timeInSec);
				}
			}
			else if(IRField=="END_TIME")
			{
				if(retIR->irmain.END_TIME!=0)
				{
					timeInSec = retIR->irmain.END_TIME/1000;
					temp0 = ConvertDateTime(timeInSec);
				}
			}
			else if(IRField=="ROAD_NAME")
				temp0 = retIR->irmain.ROAD_NAME;

			else if(IRField=="UP_POINT")
			{
				temp0.Format(_T("%.2f"), retIR->irmain.DN_POINT);
			}

			else if(IRField=="DN_POINT")
			{
				temp0.Format(_T("%.2f"), retIR->irmain.UP_POINT);
			}

			/*
			   else if(IRField=="UP_POINT")
			   {
			   temp0.Format(_T("%.2f"), retIR->irmain.UP_POINT);
			   }

			   else if(IRField=="DN_POINT")
			   {
			   temp0.Format(_T("%.2f"), retIR->irmain.DN_POINT);
			   }
			   */
			else if(IRField=="UP_LINK_ID")
				temp0.Format(_T("%.ld"), retIR->irmain.UP_LINK_ID);

			else if(IRField=="DN_LINK_ID")
				temp0.Format(_T("%.ld"), retIR->irmain.DN_LINK_ID);

			else if(IRField=="DISTANCE_TO_LINK_UPNODE")
				temp0.Format(_T("%.2f"), retIR->irmain.DIST_TO_LINK_UPNODE);

			else if(IRField=="START_X_COORDINATE")
				temp0.Format(_T("%.3f"), retIR->irmain.START_X_COOR);

			else if(IRField=="START_Y_COORDINATE")
				temp0.Format(_T("%.3f"), retIR->irmain.START_Y_COOR);

			else if(IRField=="END_X_COORDINATE")
				temp0.Format(_T("%.3f"), retIR->irmain.END_X_COOR);

			else if(IRField=="END_Y_COORDINATE")
				temp0.Format(_T("%.3f"), retIR->irmain.END_Y_COOR);

			/*----------------------------------------------------------------------------*/
			/* IR Location fields														  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="LOCATION_TYPE")
			{
				// Interpret location type
				nSize0=IRInterpretor->IrLocTypeBuffer.GetSize();
				for (int i=0; i<nSize0; i++)
				{
					if(retIR->irmain.LOC_TYPE==IRInterpretor->IrLocTypeBuffer[i].LOC_TYPE_ID)
					{
						temp0 = IRInterpretor->IrLocTypeBuffer[i].LOC_TYPE_DESC;
						break;
					}
				}
			}

			else if(IRField=="LOCATION_CODE")
			{
				// Interpret location code
				nSize0=IRInterpretor->IrLocCodeBuffer.GetSize();
				for (int i=0; i<nSize0; i++)
				{
					if(retIR->irmain.LOC_CODE==IRInterpretor->IrLocCodeBuffer[i].LOC_CODE_ID)
					{
						temp0 = IRInterpretor->IrLocCodeBuffer[i].LOC_CODE_DESC;
						break;
					}
				}
			}

			else if(IRField=="LOCATION") // **Reserve**
			{
				// Interpret Location
				nSize0=IRInterpretor->IrLocTypeBuffer.GetSize();
				for (int i=0; i<nSize0; i++)
				{
					if(retIR->irmain.LOC_TYPE==IRInterpretor->IrLocTypeBuffer[i].LOC_TYPE_ID)
					{
						temp0 = IRInterpretor->IrLocTypeBuffer[i].LOC_TYPE_DESC;

						// Interpret location detail
						nSize1=IRInterpretor->IrLocCodeBuffer.GetSize();
						for (int j=0; j<nSize1; j++)
						{
							if(retIR->irmain.LOC_CODE==IRInterpretor->IrLocCodeBuffer[j].LOC_CODE_ID)
							{
								temp0 += "(" +IRInterpretor->IrLocCodeBuffer[j].LOC_CODE_DESC+ ")";
								break;
							}
						}
						break;
					}
				}
			}
			else if(IRField=="LOCATION_DETAIL")
			{
				// Interpret exit location detail
				if(retIR->irmain.LOC_CODE==1)
				{
					nSize0=IRInterpretor->IrExitBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(retIR->irmain.LOC_DETAIL==IRInterpretor->IrExitBuffer[i].EXIT_CODE)
						{
							temp0 = IRInterpretor->IrExitBuffer[i].EXIT_NAME;
							break;
						}
					}
				}
				// Interpret entrance location detail
				else
				{
					nSize0=IRInterpretor->IrEntBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(retIR->irmain.LOC_DETAIL==IRInterpretor->IrEntBuffer[i].ENTRANCE_CODE)
						{
							temp0 = IRInterpretor->IrEntBuffer[i].ENTRANCE_NAME;
							break;
						}
					}
				}
			}
			else if(IRField=="LANE_BLOCKAGE")
			{
				// Interpret lane blockage
				temp1="";
				temp0.Format(_T("%s"), retIR->irmain.LANE_BLOCKAGE);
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
			}
			else if(IRField=="CAMERA_ID")
				temp0.Format(_T("%d"), retIR->irmain.CAM_ID);

			else if(IRField=="SOURCE")
			{
				// Interpret Source type
				nSize0=IRInterpretor->IrSourceBuffer.GetSize();
				for (int i=0; i<nSize0; i++)
				{
					if(retIR->irmain.SOURCE==IRInterpretor->IrSourceBuffer[i].SOURCE_ID)
					{
						temp0 = IRInterpretor->IrSourceBuffer[i].SOURCE_DESC;
						break;
					}
				}
			}
			else if(IRField=="SOURCE_OTHERS")
				temp0=retIR->irmain.SOURCE_OTH;

			else if(IRField=="COMMENTS")
				temp0=retIR->irmain.COMMENTS;

			else if(IRField=="DIRECTION")
			{
				// Interpret direction type
				nSize0=IRInterpretor->IrDirBuffer.GetSize();
				for (int i=0; i<nSize0; i++)
				{
					if(retIR->irmain.DIR==IRInterpretor->IrDirBuffer[i].DIR_ID &&
							retIR->irmain.ROAD_NAME == IRInterpretor->IrDirBuffer[i].EWAY_NAME)
					{
						temp0 = IRInterpretor->IrDirBuffer[i].DIR_DESC;
						break;
					}
				}
			}

			else if(IRField=="CAUSE")
				temp0.Format(_T("%ld"), retIR->irmain.CAUSE);

			else if(IRField=="UP_NODE_ID")
				temp0.Format(_T("%ld"), retIR->irmain.UP_NODE_ID);

			else if(IRField=="DN_NODE_ID")
				temp0.Format(_T("%ld"), retIR->irmain.DN_NODE_ID);

			else if(IRField=="UP_NODE_DESC")
				temp0 = retIR->irmain.UP_NODE_DESC;

			else if(IRField=="DN_NODE_DESC")
				temp0 = retIR->irmain.DN_NODE_DESC;

			else if(IRField=="UP_NODE_SITE_ID")
				temp0.Format(_T("%ld"), retIR->irmain.UP_NODE_SITE_ID);

			else if(IRField=="DN_NODE_SITE_ID")
				temp0.Format(_T("%ld"), retIR->irmain.DN_NODE_SITE_ID);

			else if(IRField=="DISTANCE_TO_UPNODE")
				temp0.Format(_T("%d"), retIR->irmain.DIST_TO_UPNODE);

			// Congestion information
			else if(IRField=="CONGESTION_STATUS")
				temp0.Format(_T("%d"), retIR->irmain.CONGT_STATUS);

			else if(IRField=="CONGESTION_START_TIME")
			{
				if(retIR->irmain.CONGT_START_TIME!=0)
				{
					timeInSec = retIR->irmain.CONGT_START_TIME/1000;
					temp0 = ConvertDateTime(timeInSec);
				}
			}
			else if(IRField=="CONGESTION_END_TIME")
			{
				if(retIR->irmain.CONGT_END_TIME!=0)
				{
					timeInSec = retIR->irmain.CONGT_END_TIME/1000;
					temp0 = ConvertDateTime(timeInSec);
				}
			}
			else if(IRField=="QUEUE_END_POINT")
				temp0.Format(_T("%.2f"), retIR->irmain.Q_END_POINT);

			else if(IRField=="QUEUE_END_X_COORDINATE")
				temp0.Format(_T("%.3f"), retIR->irmain.Q_END_X_COOR);

			else if(IRField=="QUEUE_END_Y_COORDINATE")
				temp0.Format(_T("%.3f"), retIR->irmain.Q_END_Y_COOR);

			/*----------------------------------------------------------------------------*/
			/* Handle general sub IR fields												  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="TIME_OF_REMOVAL")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
				{
					if(_accidentval.TIME_OF_REMOVAL!=0)
					{
						timeInSec = _accidentval.TIME_OF_REMOVAL/1000;
						temp0 = ConvertDateTime(timeInSec);
					}
				}
				else if (retIR->irmain.TYPE==VEHICLEBREAKDOWN)
				{
					if(_vehbrkdnval.TIME_OF_REMOVAL!=0)
					{
						timeInSec = _vehbrkdnval.TIME_OF_REMOVAL/1000;
						temp0 = ConvertDateTime(timeInSec);
					}
				}
				else if(retIR->irmain.TYPE==OBSTACLE)
				{
					if(_obstval.TIME_OF_REMOVAL!=0)
					{
						timeInSec = _obstval.TIME_OF_REMOVAL/1000;
						temp0 = ConvertDateTime(timeInSec);
					}
				}
				else if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
				{
					if(_unattendval.TIME_OF_REMOVAL!=0)
					{
						timeInSec = _unattendval.TIME_OF_REMOVAL/1000;
						temp0 = ConvertDateTime(timeInSec);
					}
				}
			}
			else if(IRField=="DAMAGE")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					temp0 =_accidentval.DAMAGE;

				else if (retIR->irmain.TYPE==VEHICLEBREAKDOWN)
					temp0 = _vehbrkdnval.DAMAGE;

				else if (retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					temp0 = _unattendval.DAMAGE;
			}
			else if(IRField=="DANGER_TYPE")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					DangerType = _accidentval.DANGER_TYPE;
				else if (retIR->irmain.TYPE==VEHICLEBREAKDOWN)
					DangerType = _vehbrkdnval.DANGER_TYPE;
				else if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					DangerType = _unattendval.DANGER_TYPE;

				// Interpret danger type
				nSize0=IRInterpretor->IrDangerTypeBuffer.GetSize();
				for (int i=0; i<nSize0; i++)
				{
					if(DangerType==IRInterpretor->IrDangerTypeBuffer[i].DANGER_TYPE_ID)
					{
						temp0 = IRInterpretor->IrDangerTypeBuffer[i].DANGER_TYPE_DESC;
						break;
					}
				}
			}
			else if(IRField=="DANGER_TYPE_OTHERS")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					temp0 =_accidentval.DANGER_TYPE_OTH;

				else if (retIR->irmain.TYPE==VEHICLEBREAKDOWN)
					temp0 = _vehbrkdnval.DANGER_TYPE_OTH;

				else if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					temp0 = _unattendval.DANGER_TYPE_OTH;
			}

			/*----------------------------------------------------------------------------*/
			/* Handle Accident IR fields												  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="ACCIDENT_TYPE")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
				{
					// Interpret Accident Type
					nSize0=IRInterpretor->IrAccTypeBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_accidentval.ACC_TYPE==IRInterpretor->IrAccTypeBuffer[i].ACC_TYPE_ID)
						{
							temp0 = IRInterpretor->IrAccTypeBuffer[i].ACC_TYPE_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="ACCIDENT_TYPE_OTHERS")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					temp0 = _accidentval.ACC_TYPE_OTH;
			}
			else if(IRField=="ROAD_STATE")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
				{
					// Interpret Road state
					nSize0=IRInterpretor->IrRoadStateBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_accidentval.ROAD_STATE==IRInterpretor->IrRoadStateBuffer[i].ROAD_STATE_ID)
						{
							temp0 = IRInterpretor->IrRoadStateBuffer[i].ROAD_STATE_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="FATAL_INJURY_NO")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					temp0.Format(_T("%d"), _accidentval.FATAL_NO);
			}
			else if(IRField=="SERIOUS_INJURY_NO")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					temp0.Format(_T("%d"), _accidentval.SERIOUS_NO);
			}
			else if(IRField=="SLIGHT_INJURY_NO")
			{
				if(retIR->irmain.TYPE==ACCIDENT)
					temp0.Format(_T("%d"), _accidentval.SLIGHT_NO);
			}

			/*----------------------------------------------------------------------------*/
			/* Handle Road Work IR fields												  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="WORK_PERMIT_NO")
			{
				if(retIR->irmain.TYPE==ROADWORK)
					temp0 = _roadworkval.WK_PERMIT_NO;
			}
			else if(IRField=="CONTRACT_COMPANY")
			{
				if(retIR->irmain.TYPE==ROADWORK)
					temp0 = _roadworkval.CONTRACT_COMPANY;
			}
			else if(IRField=="SITE_SUPERVISOR_NAME")
			{
				if(retIR->irmain.TYPE==ROADWORK)
					temp0 = _roadworkval.SITE_SUPER_NAME;
			}
			else if(IRField=="SITE_SUPERVISOR_NO")
			{
				if(retIR->irmain.TYPE==ROADWORK)
					temp0 = _roadworkval.SITE_SUPER_NO;
			}
			else if(IRField=="RDWK_TYPE")
			{
				if(retIR->irmain.TYPE==ROADWORK)
				{
					// Interpret Road Work Type
					nSize0=IRInterpretor->IrRdwkTypeBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_roadworkval.RD_WK_TYPE==IRInterpretor->IrRdwkTypeBuffer[i].RDWK_TYPE_ID)
							temp0 = IRInterpretor->IrRdwkTypeBuffer[i].RDWK_TYPE_DESC;
					}
				}
			}
			else if(IRField=="RDWK_TYPE_DESC")
			{
				if(retIR->irmain.TYPE==ROADWORK)
					temp0 = _roadworkval.RD_WK_TYPE_DESC;
			}

			/*----------------------------------------------------------------------------*/
			/* Handle Unattended Vehicle IR fields										  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="VALUABLE")
			{
				if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					temp0 = _unattendval.VALUABLE;
			}
			else if(IRField=="CLEAR_BY_TP")
			{
				if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					temp0.Format(_T("%d"), _unattendval.CL_BY_TP);
			}
			else if(IRField=="CLEAR_TP_OFFICER")
			{
				if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					temp0 = _unattendval.CL_TP_OFFICER;
			}
			else if(IRField=="UNATTENDED_VEHICLE_OTHERS")
			{
				if(retIR->irmain.TYPE==UNATTENDEDVEHICLE)
					temp0 = _unattendval.OTH;
			}
			/*----------------------------------------------------------------------------*/
			/* Handle Vehicle Breakdown IR fields										  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="BREAKDOWN_TYPE")
			{
				if(retIR->irmain.TYPE==VEHICLEBREAKDOWN)
				{
					// Interpret Vehicle breakdown Type
					nSize0=IRInterpretor->IrBrkdnTypeBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_vehbrkdnval.BREAKDOWN_TYPE==IRInterpretor->IrBrkdnTypeBuffer[i].BREAKDOWN_TYPE_ID)
						{
							temp0 = IRInterpretor->IrBrkdnTypeBuffer[i].BREAKDOWN_TYPE_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="BREAKDOWN_TYPE_OTHERS")
			{
				if(retIR->irmain.TYPE==VEHICLEBREAKDOWN)
					temp0 =  _vehbrkdnval.BREAKDOWN_TYPE_OTH;
			}
			/*----------------------------------------------------------------------------*/
			/* Handle Obstacle IR fields												  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="OBSTACLE_TYPE")
			{
				if(retIR->irmain.TYPE==OBSTACLE)
				{
					// Interpret Obstaclet Type
					nSize0=IRInterpretor->IrObstacleTypeBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_obstval.OBSTACLE_TYPE==IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_ID)
						{
							temp0 = IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="OBSTACLE_TYPE_OTHERS")
			{
				if(retIR->irmain.TYPE==OBSTACLE)
					temp0 =  _obstval.OBSTACLE_TYPE_OTH;
			}
			/*----------------------------------------------------------------------------*/
			/* Handle Slow traffic IR fields											  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="TRAFFIC_STATE")
			{
				if(retIR->irmain.TYPE==SLOWTRAFFIC)
				{
					// Interpret Traffic State Type
					nSize0=IRInterpretor->IrTrafficStateBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_slowtraffval.TRAFFIC_STATE==IRInterpretor->IrTrafficStateBuffer[i].TRAFFIC_STATE_ID)
						{
							temp0 = IRInterpretor->IrTrafficStateBuffer[i].TRAFFIC_STATE_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="CUMULATED_LENGTH")
			{
				if(retIR->irmain.TYPE==SLOWTRAFFIC)
					temp0.Format(_T("%d"), _slowtraffval.CUMU_CONGT);
			}

			/*----------------------------------------------------------------------------*/
			/* Handle Weather IR fields													  */
			/*----------------------------------------------------------------------------*/
			else if(IRField=="WEATHER_EVENT")
			{
				if(retIR->irmain.TYPE==WEATHER)
				{
					// Interpret Weather Event
					nSize0=IRInterpretor->IrWeatherEventBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_weatherval.WEATHER_EVENT==IRInterpretor->IrWeatherEventBuffer[i].WEATHER_EVENT_ID)
						{
							temp0 = IRInterpretor->IrWeatherEventBuffer[i].WEATHER_EVENT_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="WEATHER_DETAIL")
			{
				if(retIR->irmain.TYPE==WEATHER)
				{
					// Interpret Weather Detail
					nSize0=IRInterpretor->IrWeatherDetailBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_weatherval.WEATHER_DETAIL==IRInterpretor->IrWeatherDetailBuffer[i].WEATHER_DETAIL_ID)
						{
							temp0 = IRInterpretor->IrWeatherDetailBuffer[i].WEATHER_DETAIL_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="WEATHER")	// **Reserve**
			{
				if(retIR->irmain.TYPE==WEATHER)
				{
					// Interpret Weather Type
					nSize0=IRInterpretor->IrWeatherEventBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_weatherval.WEATHER_EVENT==IRInterpretor->IrWeatherEventBuffer[i].WEATHER_EVENT_ID)
						{
							temp0 = IRInterpretor->IrWeatherEventBuffer[i].WEATHER_EVENT_DESC;

							// Interpret Weather detail
							nSize1=IRInterpretor->IrWeatherDetailBuffer.GetSize();
							for (int j=0; j<nSize1; j++)
							{
								if(_weatherval.WEATHER_DETAIL==IRInterpretor->IrWeatherDetailBuffer[j].WEATHER_DETAIL_ID)
								{
									temp0 += "(" +IRInterpretor->IrWeatherDetailBuffer[j].WEATHER_DETAIL_DESC+ ")";
									break;
								}
							}
							break;
						}
					}
				}
			}
			else if(IRField=="OPINION")
			{
				if(retIR->irmain.TYPE==WEATHER)
				{
					// Interpret opinion on weather condition
					nSize0=IRInterpretor->IrOpinionBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_weatherval.OPINION==IRInterpretor->IrOpinionBuffer[i].OPINION_ID)
						{
							temp0 = IRInterpretor->IrOpinionBuffer[i].OPINION_DESC;
							break;
						}
					}
				}
			}
			else if(IRField=="VISIBILITY")
			{
				if(retIR->irmain.TYPE==WEATHER)
				{
					// Interpret on visibility condition
					nSize0=IRInterpretor->IrVisibilityBuffer.GetSize();
					for (int i=0; i<nSize0; i++)
					{
						if(_weatherval.VISIBILITY==IRInterpretor->IrVisibilityBuffer[i].VISIBILITY_ID)
						{
							temp0 = IRInterpretor->IrVisibilityBuffer[i].VISIBILITY_DESC;
							break;
						}
					}
				}
			}
			/*----------------------------------------------------------------------------*/
			/* Handle value for IR fields if non exist									  */
			/*----------------------------------------------------------------------------*/
			else
				temp0="Undefined";

			if(temp0 == "") temp0="N.A.";
			(*m_IRLabels)[y].SetEventValue(temp0);
		} // End of For loop

		IRInterpretor = NULL;

		// release IR
		pCorbaClient->ReleaseIR(pFrame->m_Globe.sCurrentUserID, m_nIRID);
	} // End of if
	else
	{
		m_ReferenceNo = sCurFaxRefNo + "/IR";
	}

	return m_IRLabels;
}

/******************************************************************************************/
/* 										InterpretTA										  */
/*----------------------------------------------------------------------------------------*/
/*	Interpret TA data from the selected TA fields										  */
/******************************************************************************************/
EventLabelVector* CFaxTemplateForm::InterpretTA()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	int i=0;
	int nSize=0;

	CString AlarmType="";
	CString TAField="";
	CString temp;

	//Technical Alarm Interpretor
	CTechnicalAlarmHandling *TAInterpretor;
	CReadingAlarmHandling   *RAInterpretor;
	CCM_Tech_Alarm_EMAS* 	TAEM;
	CCM_Tech_Alarm_JEYE*	TAJE;
	CCM_Tech_Alarm_GLIDE*	TAGL;

	Reading_Alarm_PMCS* RAEM;
	Reading_Alarm_Fire* RFEM;

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/

	// Get TA pointer from IW class
	TAInterpretor = ((CIWApp*)AfxGetApp())->pTechAlarmHandling;

	RAInterpretor = ((CIWApp*)AfxGetApp())->pReadingAlarmHandling;
	// Error in Alarm ID
	if(m_nTAID=="" && m_FaxType=="TA") return NULL;

	// Get the Alarm type.
	AlarmType = m_nTAID.Left(2);

	// Reference Number = fax reference no + IR ID
	//	GetFaxRefNo();
	m_ReferenceNo = sCurFaxRefNo + "/TA"+ m_nTAID;

	/*------------------------------------------------------------------------------------*/
	/* Technical Alarm																	  */
	/*------------------------------------------------------------------------------------*/
	if(m_nTAID != "" &&( m_FaxType=="TA" || m_FaxType == "RA" || m_FaxType == "RF") )
	{
		// Get the relevant TA structure

		if ((AlarmType == "CI") && (m_sSource == "EMAS"))
		{
			if (m_FaxType == "TA")
			{
				nSize=TAInterpretor->sTechAlarmEmasBuffer.GetSize();
				for(int j=0; j<nSize; j++)
				{
					if(m_nTAID==TAInterpretor->sTechAlarmEmasBuffer[j].alarm_id)
					{
						TAEM = 	&(TAInterpretor->sTechAlarmEmasBuffer[j]);
						break;
					}
				}
			}
		}

		if(AlarmType=="EM")
		{
			if (m_FaxType == "TA")
			{
				nSize=TAInterpretor->sTechAlarmEmasBuffer.GetSize();
				for(int j=0; j<nSize; j++)
				{
					if(m_nTAID==TAInterpretor->sTechAlarmEmasBuffer[j].alarm_id)
					{
						TAEM = 	&(TAInterpretor->sTechAlarmEmasBuffer[j]);
						break;
					}
				}
			}

			if (m_FaxType == "RA")
			{
				nSize=RAInterpretor->sReadingAlarmPMCSBuffer.GetSize();
				for(int j=0; j<nSize; j++)
				{
					if(m_nTAID==RAInterpretor->sReadingAlarmPMCSBuffer[j].alarm_id)
					{
						RAEM = 	&(RAInterpretor->sReadingAlarmPMCSBuffer[j]);
						break;
					}
				}
			}

			if (m_FaxType == "RF")
			{
				nSize=RAInterpretor->sReadingAlarmFireBuffer.GetSize();
				for(int j=0; j<nSize; j++)
				{
					if(m_nTAID==RAInterpretor->sReadingAlarmFireBuffer[j].alarm_id)
					{
						RFEM = 	&(RAInterpretor->sReadingAlarmFireBuffer[j]);
						break;
					}
				}
			}
		}
		else if
			(
			 (AlarmType=="GL")
			 ||
			 ((AlarmType == "CI") && (m_sSource == "GLIDE"))
			)
			{
				nSize=TAInterpretor->sTechAlarmGlideBuffer.GetSize();
				for(int j=0; j<nSize; j++)
				{
					if(m_nTAID==TAInterpretor->sTechAlarmGlideBuffer[j].alarm_id)
					{
						TAGL = 	&(TAInterpretor->sTechAlarmGlideBuffer[j]);
						break;
					}
				}
			}
		else if(AlarmType=="JE")
		{
			nSize=TAInterpretor->sTechAlarmJeyeBuffer.GetSize();
			for(int j=0; j<nSize; j++)
			{
				if(m_nTAID==TAInterpretor->sTechAlarmJeyeBuffer[j].alarm_id)
				{
					TAJE = 	&(TAInterpretor->sTechAlarmJeyeBuffer[j]);
					break;
				}
			}
		}

		for(int k=0; k<m_TALabels->size(); k++)
		{
			// Ignore label
			if((*m_TALabels)[k].GetEventType()=="") continue;

			// Reset values
			nSize = 0;
			temp  = "N.A";

			TAField = (*m_TALabels)[k].GetEventType();

			if(TAField=="ORIGIN")
			{
				if(AlarmType=="EM")
					temp ="EMAS";

				else if(AlarmType=="GL")
					temp ="GLIDE";

				else if(AlarmType=="JE")
					temp ="Jeye";

				else if((AlarmType=="RM") || (AlarmType=="CI"))
					temp ="TSM";
			}
			else if(TAField=="ZONE_ID")
			{
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
						temp.Format(_T("%d"), TAEM->zoneId);
					if (m_FaxType == "RA")
						temp = "Tunnel";
					if (m_FaxType == "RF")
						temp = "Tunnel";
				}

				else if(AlarmType=="GL")
					temp.Format(_T("%d"), TAGL->zoneId);

				else if(AlarmType=="JE")
					temp.Format(_T("%d"), TAJE->zoneId);
			}
			else if(TAField=="EQUIPMENT_ID")
			{
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
						temp.Format(_T("%s"), TAEM->equipmentId);
					if (m_FaxType == "RA")
						temp.Format(_T("%s"), RAEM->equipmentId);
					if (m_FaxType == "RF")
						temp.Format(_T("%s"), RFEM->equipmentId);
				}

				else if(AlarmType=="JE")
					temp.Format(_T("%d"), TAJE->equipmentId); // jeye3 01/12/2005	temp.Format(_T("%d"), TAJE->cameraId);
			}
			else if(TAField=="GLIDE_SOURCE_ID")
			{
				if(AlarmType=="GL")
					temp.Format(_T("%d"), TAGL->source_id);
			}
			else if(TAField=="ALARM_TYPE")
			{
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
						temp = TAEM->alarmCode;
					if (m_FaxType == "RA")
						temp = RAEM->alarmCode;
					if (m_FaxType == "RF")
						temp = RFEM->alarmCode;
				}

				else if(AlarmType=="GL")
					temp.Format(_T("%d"), TAGL->alarm_type);
			}
			else if(TAField=="ALARM_DESC")
			{
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
						temp = TAEM->desc;
					if (m_FaxType == "RA")
						temp = RAEM->alarm_description;
					if (m_FaxType == "RF")
						temp = RFEM->alarm_description;
				}

				else if(AlarmType=="GL")
					temp = TAGL->desc;
			}
			else if(TAField=="START_TIME")
			{
				// Set to empty string if detectDate is 0
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
					{
						if(TAEM->detectDate!=0)
							temp = ConvertDateTime(TAEM->detectDate);
					}

					if (m_FaxType == "RA")
					{
						if(RAEM->detectDate!=0)
							temp = ConvertDateTime(RAEM->detectDate);
					}

					if (m_FaxType == "RF")
					{
						if(RFEM->detectDate!=0)
							temp = ConvertDateTime(RFEM->detectDate);
					}
				}
				else if(AlarmType=="GL")
				{
					if(TAGL->detectDate!=0)
						temp = ConvertDateTime(TAGL->detectDate);
				}
				else if(AlarmType=="JE")
				{
					if(TAJE->detectDate!=0)
						temp = ConvertDateTime(TAJE->detectDate);
				}
			}
			else if(TAField=="ACKNOWLEDGE_TIME")
			{
				// Set to empty string if ackDate is 0
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
					{
						if (TAEM->clearDate != 0)
							temp = ConvertDateTime(TAEM->clearDate);
						//		if(TAEM->ackDate!=0)
						//		temp = ConvertDateTime(TAEM->ackDate);
					}

					if (m_FaxType == "RA")
					{
						if (RAEM->clearTime != 0)
							temp = ConvertDateTime(RAEM->clearTime);
						//	if(RAEM->ackTime!=0)
						//	temp = ConvertDateTime(RAEM->ackTime);
					}

					if (m_FaxType == "RF")
					{
						if (RFEM->clearTime != 0)
							temp = ConvertDateTime(RFEM->clearTime);
						//	if(RFEM->ackTime!=0)
						//	temp = ConvertDateTime(RFEM->ackTime);
					}
				}
				else if(AlarmType=="GL")
				{
					if (TAGL->clearDate != 0)
						temp = ConvertDateTime(TAGL->clearDate);
					//	if(TAGL->ackDate!=0)
					//		temp = ConvertDateTime(TAGL->ackDate);
				}
				else if(AlarmType=="JE")
				{
					if (TAJE->clearDate != 0)
						temp = ConvertDateTime(TAJE->clearDate);
					//	if(TAJE->ackDate!=0)
					//		temp = ConvertDateTime(TAJE->ackDate);
				}
			}

			else if(TAField=="STATUS")
			{
				if(AlarmType=="EM")
				{
					if (m_FaxType == "TA")
						temp = TAEM->status;
					if (m_FaxType == "RA")
						temp = RAEM->status;
					if (m_FaxType == "RF")
						temp = RFEM->status;
				}

				else if(AlarmType=="GL")
					temp = TAGL->status;

				else if(AlarmType=="JE")
					temp = TAJE->status;
			}
			else if(TAField=="REMARK")
			{
				if(AlarmType=="GL" )
					temp = TAGL->remarks;
			}
			else
				temp="Undefined";

			// If no value is given for value
			if(temp == "") temp="N.A.";
			(*m_TALabels)[k].SetEventValue(temp);
		} //End of For Loop

		TAInterpretor=NULL;
	}

	return m_TALabels;
}

/******************************************************************************************/
/* 										Reset											  */
/*----------------------------------------------------------------------------------------*/
/*	Reset variable in the class															  */
/******************************************************************************************/
void CFaxTemplateForm::Reset()
{
	if(m_FaxType = "NEW")
	{
		m_nIRID=-1;
		m_nTAID="";
		m_SelectedType = 0;
	}

	m_Remark = _T("");

	m_Sender = _T("");

	m_EventStatus = _T("UNKNOWN");

	//	m_ReferenceNo = _T("0");

	m_RemarkChk = TRUE;

	m_FaxLog	= _T("");

	m_Remark = _T("");

	delete m_IRLabels;
	m_IRLabels = NULL;
	delete m_TALabels;
	m_TALabels = NULL;

	// Remove the content of the vector
	m_Recipients.erase(m_Recipients.begin(), m_Recipients.end());
	m_GroupRecipients.erase(m_GroupRecipients.begin(), m_GroupRecipients.end());
}

/******************************************************************************************/
/* 										GetSenderFaxNo									  */
/*----------------------------------------------------------------------------------------*/
/*	Get the preconfigure sender fax no													  */
/******************************************************************************************/
void CFaxTemplateForm::GetSenderInfo()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> *UserList;

	UserList = &(pFrame->m_Globe.aUserList);

	m_Sender = "";

	// To get information from user profile.
	for(int i=0; i<UserList->GetSize();i++)
	{
		if(pFrame->m_Globe.sCurrentUserID==(*UserList)[i].sUSER_ID)
			m_Sender = (*UserList)[i].sUSER_NAME; //+ "," +(*UserList)[i].sUSER_DESC ;
	}

	UpdateData(false);
}

/******************************************************************************************/
/* 								OnFaxAddrecipientButton								  */
/*----------------------------------------------------------------------------------------*/
/*							To add the recipient to the Fax list						  */
/******************************************************************************************/
void CFaxTemplateForm::OnFaxAddRecipientButton()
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
void CFaxTemplateForm::OnFaxRemoveRecipientButton()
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
void CFaxTemplateForm::OnFaxSendButton()
{
	UpdateData(true);

#ifndef NEW_FAX_SMS
	if (SendFax())
#endif
#ifdef NEW_FAX_SMS
	if (SendFax2Http())
#endif
	{
		// after sending the fax reset the content
		Reset();

		//Sample Code for testing can be removed
		//	AfxMessageBox("Fax sent");
		GetDocument()->OnCloseDocument();
	}
}

/******************************************************************************************/
/*	 								OnFaxPreviewButton									  */
/*----------------------------------------------------------------------------------------*/
/*	Preview the fax document before sending it to server								  */
/******************************************************************************************/
void CFaxTemplateForm::OnFaxPreviewButton()
{
	CString recipient;

	UpdateData(true);

	recipient = m_FaxRecipientList.GetItemText(0, 0);
	if(recipient=="")
	{
		AfxMessageBox("Please select a reciptient first");
		return;
	}

	CFormView::OnFilePrintPreview();
}

/******************************************************************************************/
/*	 								CreateFaxContent									  */
/*----------------------------------------------------------------------------------------*/
/* Draw out the content from the fax template											  */
/******************************************************************************************/
BOOL CFaxTemplateForm::CreateFaxContent(CDC* pDC)
{
	// Row position indication
	int YCoor = 0;

	CString recipient, faxNo;
	CString label, value;

	// Parameter  for displaying bitmap
	CString LTALogo = CGlobeVar::CCM_PATH + "LTALogo.bmp";
	CBitmap bmpLTALogoFile;
	BITMAP  bi;
	int sizeX = 500;
	int sizeY = 100;

	// For restricting the message display
	RECT rc;

	// Create new pens
	CPen* FacsimilePen = new CPen(PS_SOLID, 5, RGB(0, 0, 0));

	// Facsimile Font
	CFont FacsimileFont;
	LOGFONT lf;
	memset(&lf, 0, sizeof(LOGFONT));
	lf.lfHeight = 60;
	lf.lfWeight = FW_BOLD;
	strcpy(lf.lfFaceName, "Arial");
	VERIFY(FacsimileFont.CreateFontIndirect(&lf));

	// ITSC Address Font
	CFont ITSCAddrFont;
	LOGFONT lf0;
	memset(&lf0, 0, sizeof(LOGFONT));
	lf0.lfHeight = 35;
	strcpy(lf0.lfFaceName, "Arial");
	VERIFY(ITSCAddrFont.CreateFontIndirect(&lf0));

	// Label Font
	CFont LabelFont;
	LOGFONT lf1;
	memset(&lf1, 0, sizeof(LOGFONT));
	lf1.lfHeight = 40;
	lf1.lfWeight = FW_BOLD;
	strcpy(lf1.lfFaceName, "Arial");
	VERIFY(LabelFont.CreateFontIndirect(&lf1));

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Backup DC variables
	CPen* OldPen;
	CFont* OldFont;
	CBitmap *pOldbmp;

	MemberVector* tmpVector;

	// Set device Mapping mode
	pDC->SetMapMode(MM_LOMETRIC);
	pDC->SetViewportOrg(0,0);

	/*---------------------------------------------------------------------------------*/
	/* Facsimile																	   */
	/*---------------------------------------------------------------------------------*/
	// Backup old object and Select header Pen
	OldPen  = pDC->SelectObject(FacsimilePen);
	OldFont = pDC->SelectObject(&FacsimileFont);
	pDC->TextOut( XSTART, YSTART, "FACSIMILE");

	/*---------------------------------------------------------------------------------*/
	/* Load Bitmap																	   */
	/*---------------------------------------------------------------------------------*/
	HBITMAP hBmp = (HBITMAP)::LoadImage(NULL,LTALogo, IMAGE_BITMAP,0,0,
			LR_LOADFROMFILE|LR_CREATEDIBSECTION);

	if (hBmp != NULL) // if load the Logo File successfully.
	{
		bmpLTALogoFile.Attach(hBmp);

		CDC bmDC;
		bmDC.CreateCompatibleDC(pDC);

		// Restore back old bitmap object
		pOldbmp = bmDC.SelectObject(&bmpLTALogoFile);

		// Get bitmap information
		bmpLTALogoFile.GetBitmap(&bi);

		pDC->StretchBlt((XEND-sizeX),YSTART+50, sizeX, -sizeY, &bmDC,
				0, 0, (bi.bmWidth), (bi.bmHeight), SRCCOPY);

		// Restore back old bitmap object
		bmDC.SelectObject(pOldbmp);
	}

	/*---------------------------------------------------------------------------------*/
	/* ITSC Address																	   */
	/*---------------------------------------------------------------------------------*/
	// Line Separator
	pDC->MoveTo(XSTART, YSTART-NEXTLINE-8);
	pDC->LineTo(XEND, YSTART-NEXTLINE-8);

	// Restore Original Pen
	pDC->SelectObject(OldPen);

	// Select new font
	pDC->SelectObject(&ITSCAddrFont);
	/*ver 6.36 - new LTA contact num*/
	pDC->TextOut( XSTART, YSTART-NEXTLINE-10, "181 River Valley Road, ITS Centre, #02-00, Singapore 179034. Tel:(65) 6332 6945");

	// Restore Normal font
	pDC->SelectObject(&NormalFont);

	/*---------------------------------------------------------------------------------*/
	/* Header information															   */
	/*---------------------------------------------------------------------------------*/
	// Reference No.
	YCoor = YSTART-(4*NEXTLINE);
	pDC->TextOut( XSTART, YCoor, "Reference No");
	pDC->TextOut( XHEADER1COL, YCoor, ": " + m_ReferenceNo);

	// Event Status
	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Event Status");
	pDC->TextOut( XHEADER1COL, YCoor, ": " + m_EventStatus);

	YCoor -= NEXTLINE;

	// Sender information
	pDC->TextOut( XSTART, YCoor, "Sender");
	pDC->TextOut( XHEADER1COL, YCoor, ": " + m_Sender);
	pDC->TextOut( XHEADER2COL, YCoor, "Fax from");		//*YL*
	pDC->TextOut( XHEADER3COL, YCoor, ": " + m_SenderNo);

	YCoor -= NEXTLINE;

	pDC->TextOut( XSTART, YCoor, "Recipient");

	// Recipient information
	for(int i=0;;i++)
	{
		recipient = m_FaxRecipientList.GetItemText(i, 0);
		faxNo	   = m_FaxRecipientList.GetItemText(i, 1);

		// No more recipient
		if(recipient=="")
			break;

		// Get the data for the group recipient
		if(faxNo=="")
		{
			// Find the group from the group recipient name
			for(int x=0; x<m_GroupRecipients.size(); x++)
			{
				if(m_GroupRecipients[x].GetGroupName() == recipient)
				{
					tmpVector = m_GroupRecipients[x].GetGroupMembers();
					break;
				}
			}
			// Print out recipient in the group
			for(int y=0; y<tmpVector->size(); y++)
			{
				recipient	= (*tmpVector)[y];

				for(int z=0; z<m_Recipients.size(); z++)
				{
					if(m_Recipients[z].GetName() == recipient)
					{
						pDC->TextOut( XHEADER1COL, YCoor, ": " + recipient);
						pDC->TextOut( XHEADER2COL, YCoor, "Fax to");			//*YL*
						pDC->TextOut( XHEADER3COL, YCoor, ": " + m_Recipients[z].GetFaxNo());
						YCoor -= NEXTLINE;
						break;
					}
				}
			}
			continue;
		}

		pDC->TextOut( XHEADER1COL, YCoor, ": " + recipient);
		pDC->TextOut( XHEADER2COL, YCoor, "Fax to");			//*YL*
		pDC->TextOut( XHEADER3COL, YCoor, ": " + faxNo);
		YCoor -= NEXTLINE;
	}

	// Sender information
	//		pDC->TextOut( XSTART, YCoor, "Sender");
	//		pDC->TextOut( XHEADER1COL, YCoor, ": " + m_Sender);
	//		pDC->TextOut( XHEADER2COL, YCoor, "Fax");
	//		pDC->TextOut( XHEADER3COL, YCoor, ": " + m_SenderNo);

	/*---------------------------------------------------------------------------------*/
	/* Event information															   */
	/*---------------------------------------------------------------------------------*/
	// Line Separator
	YCoor -= 2*NEXTLINE;
	pDC->MoveTo(XSTART, YCoor);
	pDC->LineTo(XEND, YCoor);
	YCoor -= 10;

	// Event Information
	for(int j=0;;j++)
	{
		label = m_EventList.GetItemText(j, 0);
		value = m_EventList.GetItemText(j, 1);

		// Handle empty row.
		if(label=="" && value=="")
			break;

		// Handle separator label
		if(label!="" && value=="")
		{
			// Change to label font
			pDC->SelectObject(&LabelFont);

			YCoor -= NEXTLINE;
			pDC->TextOut( XSTART, YCoor, label);

			// Restore Original font
			pDC->SelectObject(&NormalFont);
		}
		else // Normal event information
		{
			pDC->TextOut( XSTART, YCoor, label);
		}
		// Value empty indicate separator label no value is required to display
		if(value!="")
		{
			// Become two rows if more than 40 characters
			if(value.GetLength()<40)
				pDC->TextOut( XEVENTCOL, YCoor, ": " +value);
			else
			{
				// space out road name
				for(int k=0; k<value.GetLength(); k++)
					if(value[k]== '/')
						value.Insert(k+1, ' ');

				pDC->TextOut( XEVENTCOL, YCoor, ": ");
				// Set Rectangle position
				rc.top=YCoor;
				rc.bottom=YCoor-(((int)(value.GetLength()/40)+1)*NEXTLINE);
				rc.left=XEVENTCOL+20;
				rc.right=XEND;

				// Get the required rectangle size
				pDC->DrawText(value, &rc, DT_CALCRECT|DT_LEFT|DT_WORDBREAK);
				// Draw the text
				pDC->DrawText(value, &rc, DT_LEFT|DT_WORDBREAK);
				YCoor = rc.bottom + NEXTLINE;
			}
		}

		YCoor -= NEXTLINE;

		// Prevent from overflow to next page
		if(YCoor<=YEND) return TRUE;
	}

	/*---------------------------------------------------------------------------------*/
	/* Remark information															   */
	/*---------------------------------------------------------------------------------*/
	if(m_RemarkChk==TRUE)
	{
		// Line Separator
		YCoor -= NEXTLINE;

		// Prevent from overflow to next page
		if(YCoor<=YEND) return TRUE;

		pDC->MoveTo(XSTART, YCoor);
		pDC->LineTo(XEND, YCoor);
		YCoor -= 10;

		// Change to label font
		pDC->SelectObject(&LabelFont);
		pDC->TextOut( XSTART, YCoor, "Remarks");

		// Restore Original font
		pDC->SelectObject(&NormalFont);

		// Content of Remark
		YCoor = YCoor-NEXTLINE;

		// Set Rectangle position
		rc.top=YCoor;
		rc.bottom=YCoor-4*NEXTLINE;
		rc.left=XSTART;
		rc.right=XEND;

		pDC->DrawText(m_Remark, &rc, DT_LEFT|DT_WORDBREAK);
	}

	/*---------------------------------------------------------------------------------*/
	/* Restore old Object															   */
	/*---------------------------------------------------------------------------------*/
	pDC->SelectObject(OldPen);
	pDC->SelectObject(OldFont);
	NormalFont.DeleteObject();
	LabelFont.DeleteObject();
	ITSCAddrFont.DeleteObject();
	FacsimileFont.DeleteObject();

	return TRUE;
}

/******************************************************************************************/
/*	 										SendFax										  */
/*----------------------------------------------------------------------------------------*/
/*	Send fax document to server															  */
/******************************************************************************************/
bool CFaxTemplateForm::SendFax()
{
	MemberVector* tmpVector=NULL;
	CString RecipientName;
	CString FaxNumber;
	CString tmpMsg="";

	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	BOOL CorbaResult;
	CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;

	// Check if a recipient is selected first
	RecipientName = m_FaxRecipientList.GetItemText(0, 0);
	if(RecipientName=="")
	{
		AfxMessageBox("Please select a reciptient first!");
		return false;
	}

	FaxNumber = m_FaxRecipientList.GetItemText(0, 1);

	FaxNumber.TrimRight();
	FaxNumber.TrimLeft();

	//	if( (FaxNumber=="") || (FaxNumber == "0"))
	// version 6.24
	if(FaxNumber == "0")
	{
		AfxMessageBox("Fax number is null or invalid, cannot proceed to send fax!");
		return false;
	}

	for(int i=0;;i++)
	{
		RecipientName  = m_FaxRecipientList.GetItemText(i, 0);
		FaxNumber	   = m_FaxRecipientList.GetItemText(i, 1);

		// No more recipient
		if(RecipientName=="") break;

		// For group recipients
		if(FaxNumber=="")
		{
			for(int x=0; x<m_GroupRecipients.size(); x++)
			{
				if(m_GroupRecipients[x].GetGroupName() == RecipientName)
				{
					tmpVector = m_GroupRecipients[x].GetGroupMembers();
					break;
				}
			}
			// Print out recipient in the group
			for(int y=0; y<tmpVector->size(); y++)
			{
				RecipientName	= (*tmpVector)[y];

				for(int z=0; z<m_Recipients.size(); z++)
				{
					if(m_Recipients[z].GetName() == RecipientName)
					{
						FaxNumber = m_Recipients[z].GetFaxNo();
						break;
					}
				}

				//Do nothing if no fax number
				if(FaxNumber=="")continue;

				SendSingleFax(RecipientName, FaxNumber);
				tmpMsg += RecipientName+ "," +FaxNumber+ ",";
			}
		}
		else
		{
			SendSingleFax(RecipientName, FaxNumber);
			tmpMsg += RecipientName+ "," +FaxNumber+ ",";
		}
	}

	// Print the fax to default printer
	CFormView::OnFilePrint();

	// Reset log
	m_FaxLog="";

	// Log the command into DB
	if(tmpMsg != "")
	{
		// Remove last comma
		m_FaxLog = m_ReferenceNo+ ",";

		tmpMsg = tmpMsg.Left(tmpMsg.GetLength()-1);

		m_FaxLog += tmpMsg;
		CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

		/// verision 6.26
		if (m_bDirectSend)
			CorbaResult = pCorbaClient->Cmd_Log(pFrame->m_Globe.sCurrentUserID, "FAX_AUTO_SEND",m_FaxLog);
		else
			CorbaResult = pCorbaClient->Cmd_Log(pFrame->m_Globe.sCurrentUserID, "FAX_SEND",m_FaxLog);

		// Error in CORBA call
		if(CorbaResult==FALSE)
			return false;
	}

	return true;
}

bool CFaxTemplateForm::SendFax2Http()
{
	MemberVector* tmpVector=NULL;
	CString RecipientName;
	CString FaxNumber;
	CString tmpMsg="";
	try
	{
		FaxHTTPManager httpMan(m_FaxServer, this);

		/*------------------------------------------*/
		/* CORBA variables							*/
		/*------------------------------------------*/
		BOOL CorbaResult;
		CCorbaIwClient *pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();;

		// Check if a recipient is selected first
		RecipientName = m_FaxRecipientList.GetItemText(0, 0);
		if(RecipientName=="")
		{
			AfxMessageBox("Please select a reciptient first!");
			return false;
		}

		FaxNumber = m_FaxRecipientList.GetItemText(0, 1);

		FaxNumber.TrimRight();
		FaxNumber.TrimLeft();

		//	if( (FaxNumber=="") || (FaxNumber == "0"))
		// version 6.24
		if(FaxNumber == "0")
		{
			AfxMessageBox("Fax number is null or invalid, cannot proceed to send fax!");
			return false;
		}

		for(int i=0;;i++)
		{
			RecipientName  = m_FaxRecipientList.GetItemText(i, 0);
			FaxNumber	   = m_FaxRecipientList.GetItemText(i, 1);

			// No more recipient
			if(RecipientName=="") break;

			// For group recipients
			if(FaxNumber=="")
			{
				for(int x=0; x<m_GroupRecipients.size(); x++)
				{
					if(m_GroupRecipients[x].GetGroupName() == RecipientName)
					{
						tmpVector = m_GroupRecipients[x].GetGroupMembers();
						break;
					}
				}
				// Print out recipient in the group
				for(int y=0; y<tmpVector->size(); y++)
				{
					RecipientName	= (*tmpVector)[y];

					for(int z=0; z<m_Recipients.size(); z++)
					{
						if(m_Recipients[z].GetName() == RecipientName)
						{
							FaxNumber = m_Recipients[z].GetFaxNo();
							break;
						}
					}

					//Do nothing if no fax number
					if(FaxNumber=="")continue;
					else if (FaxNumber == "0")
					{
						CString warning = RecipientName + "\'s fax number is null or invalid. Fax is not sent to him/her.";
						CString status = "Status: " + RecipientName + "\'s fax number is null or invalid";
						m_Status.SetWindowText(status);
						AfxMessageBox(warning);
						continue;
					}

					CString status = "Status: Sending fax to " + RecipientName;
					m_Status.SetWindowText(status);
					httpMan.SendSingleFax(RecipientName, FaxNumber, "");
					tmpMsg += RecipientName+ "," +FaxNumber+ ",";
				}
			}
			else
			{
				CString status = "Status: Sending fax to " + RecipientName;
				m_Status.SetWindowText(status);
				httpMan.SendSingleFax(RecipientName, FaxNumber, "");
				tmpMsg += RecipientName+ "," +FaxNumber+ ",";
			}
		}

		// Reset log
		m_FaxLog="";

		// Log the command into DB
		if(tmpMsg != "")
		{
			// Remove last comma
			m_FaxLog = m_ReferenceNo+ ",";

			tmpMsg = tmpMsg.Left(tmpMsg.GetLength()-1);

			m_FaxLog += tmpMsg;
			CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

			/// verision 6.26
			if (m_bDirectSend)
				CorbaResult = pCorbaClient->Cmd_Log(pFrame->m_Globe.sCurrentUserID, "FAX_AUTO_SEND",m_FaxLog);
			else
				CorbaResult = pCorbaClient->Cmd_Log(pFrame->m_Globe.sCurrentUserID, "FAX_SEND",m_FaxLog);

			// Error in CORBA call
			if(CorbaResult==FALSE)
				return false;
		}
	}
	catch (CString ex)
	{
		AfxMessageBox(ex);
		return FALSE;
	}

	return true;
}

/******************************************************************************************/
/*	 								SendSingleFax										  */
/*----------------------------------------------------------------------------------------*/
/*	Send single fax document															  */
/******************************************************************************************/
void CFaxTemplateForm::SendSingleFax(CString recipient, CString faxNo)
{
	/*
	   FAX_CONTEXT_INFO FaxContextInfo;
	   FAX_PRINT_INFO FaxPrintInfo = {0};
	   DWORD JobId;
	   CDC faxDC;

	   FaxPrintInfo.RecipientNumber = faxNo.GetBuffer(MAX_PATH);
	   FaxPrintInfo.RecipientName   = recipient.GetBuffer(MAX_PATH);

	   FaxContextInfo.SizeOfStruct	= sizeof(FAX_CONTEXT_INFO);
	   FaxPrintInfo.SizeOfStruct	= sizeof(FAX_PRINT_INFO);
	   FaxPrintInfo.DocName		= m_ReferenceNo.GetBuffer(MAX_PATH);
	   FaxPrintInfo.SenderName		= m_Sender.GetBuffer(MAX_PATH);

	// use the default FAX printer
	if (!FaxStartPrintJob(m_FaxServer,&FaxPrintInfo,&JobId,&FaxContextInfo) )
	{
	CString dbg;
	int ec=GetLastError();

	if(ec=1801)
	dbg = "Invalid fax server name <" +m_FaxServer+ ">";
	else
	dbg.Format(_T("Get device context from fax failed, ec = %d\n"),GetLastError() );

	AfxMessageBox(dbg);

	return;
	}

	// print the document to fax server
	faxDC.Attach(FaxContextInfo.hDC);
	CreateFaxContent(&faxDC);
	faxDC.EndDoc();

*/
}

/******************************************************************************************/
/*	 							OnDblClkFaxEventList									  */
/*----------------------------------------------------------------------------------------*/
/*	Edit event properties on fax template												  */
/******************************************************************************************/
void CFaxTemplateForm::OnDblClkFaxEventList(NMHDR* pNMHDR, LRESULT* pResult)
{
	/*
	   int i=0;
	   CString value;
	   CFaxEventEditDlg EventEdit(this);

	// TODO: Add your control notification handler code here
	i = m_EventList.GetFirstSelectedItem();

	// Ignore the event if it is a label or empty space
	if(m_EventList.GetItemText(i, 0)=="" || m_EventList.GetItemText(i, 1)=="")
	return;

	// Retrieve value for selected event
	value=m_EventList.GetItemText(i, 1);

	// Insert data into the FaxEventEdit class
	EventEdit.SetEventProperty(m_EventList.GetItemText(i, 0), m_EventList.GetItemText(i, 1));

	// Update the new value
	if(EventEdit.DoModal()== IDOK)
	{
	m_EventList.SetItemText(i, 0, EventEdit.GetEventLabel());

	// Event value empty not allow if it is currently contain value
	if(EventEdit.GetEventValue()!="")
	m_EventList.SetItemText(i, 1, EventEdit.GetEventValue());
	else
	m_EventList.SetItemText(i, 1, value);
	}
	*/
	*pResult = 0;
}

/******************************************************************************************/
/*	 								OnFaxRemarkCheck									  */
/*----------------------------------------------------------------------------------------*/
/*	Enable and disable remark for fax document											  */
/******************************************************************************************/
void CFaxTemplateForm::OnFaxRemarkCheck()
{
	// TODO: Add your control notification handler code here
	UpdateData(true);

	if(m_RemarkChk==FALSE)
		GetDlgItem(IDC_FAXREMARK_EDIT)->EnableWindow(false);
	else
		GetDlgItem(IDC_FAXREMARK_EDIT)->EnableWindow(true);
}

/******************************************************************************************/
/*	 						OnFaxTemplateIRTypeRadio									  */
/*----------------------------------------------------------------------------------------*/
/* Base on selected type update the event list											  */
/******************************************************************************************/
void CFaxTemplateForm::OnFaxTemplateIRTypeRadio()
{
	UpdateData(true);
	InitEventList();
}

/******************************************************************************************/
/*	 						OnFaxTemplateTATypeRadio									  */
/*----------------------------------------------------------------------------------------*/
/* Base on selected type update the event list											  */
/******************************************************************************************/
void CFaxTemplateForm::OnFaxTemplateTATypeRadio()
{
	// TODO: Add your control notification handler code here
	UpdateData(true);
	InitEventList();
}

void CFaxTemplateForm::GetFaxRefNo()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	// Retrieve the Fax ref no from OIE
	CCorbaIwClient *pIwClient =  pApp->pCorbaIW->GetIwCorbaClient();

	long FaxRefNo = pIwClient->GenerateFaxNo(pApp->sUserID);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			sCurFaxRefNo.Format("P%ld",FaxRefNo);
			break;
		case FALLBACK_MODE:
			sCurFaxRefNo.Format("F%ld",FaxRefNo);
			break;
	}
}

void CFaxTemplateForm::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);

	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/New Fax/New Fax.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

// set the radio button, whether this is a fax for IR or for Technical Alarm
// disable the other choices
void CFaxTemplateForm::SetSelection()
{
	// Radio button
	if(m_FaxType == "IR")
	{
		m_SelectedType = 0;
		GetDlgItem(IDC_FAXTEMPLATEIRTYPE_RADIO)->EnableWindow(TRUE);
		GetDlgItem(IDC_FAXTEMPLATETATYPE_RADIO)->EnableWindow(FALSE);
	}
	else if(m_FaxType == "TA"|| m_FaxType == "RA" || m_FaxType == "RF")
	{
		m_SelectedType = 1;
		GetDlgItem(IDC_FAXTEMPLATEIRTYPE_RADIO)->EnableWindow(FALSE);
		GetDlgItem(IDC_FAXTEMPLATETATYPE_RADIO)->EnableWindow(TRUE);
	}
	else
	{
		GetDlgItem(IDC_FAXTEMPLATEIRTYPE_RADIO)->EnableWindow(TRUE);
		GetDlgItem(IDC_FAXTEMPLATETATYPE_RADIO)->EnableWindow(TRUE);
	}
}

long CFaxTemplateForm::SendIRFax(CString sRecipient, CString sFaxComments)
{
	bool bGroupValid(false);
	CString st;
	for(int x=0; x<m_GroupRecipients.size(); x++)
	{
		st =m_GroupRecipients[x].GetGroupName();
		if(m_GroupRecipients[x].GetGroupName() == sRecipient)
		{
			bGroupValid = true;
			break;
		}
	}

	if (!sFaxComments.IsEmpty()) {
		m_RemarkChk = true;
		m_Remark = sFaxComments;
		UpdateData(FALSE);
	}

	if(bGroupValid){
		m_FaxRecipientList.InsertItem(1, sRecipient, "");
		OnFaxSendButton();
	}
	return 1;
}
