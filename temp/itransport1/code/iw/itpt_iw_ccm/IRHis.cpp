// IRHis.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "IRHis.h"
#include "CorbaIwClient.h"	//*YL*
#include "MainFrm.h"
#include <PROCESS.H>
#include "ConfirmDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define WM_FILTER_LIST WM_USER+500
/////////////////////////////////////////////////////////////////////////////
// CIRHis
const long TIME_RANGE_THRESHOLD = 30*24*3600; // 30 days limit

IMPLEMENT_DYNCREATE(CIRHis, CResizableFormView)

CIRHis::CIRHis()
	: CResizableFormView(CIRHis::IDD)
{
	//{{AFX_DATA_INIT(CIRHis)
	m_iSearchBy = -1;
	m_lIRID = 0;
	m_sVehID = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CIRHis::~CIRHis()
{
}

void CIRHis::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CIRHis)
	DDX_Control(pDX, IDC_REMOVEFROMWEB, m_bRemoveIR);
	DDX_Control(pDX, IDC_EDIT_VEH_ID, m_cVehID);
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	DDX_Control(pDX, IDC_STATIC_IR_ID_FRM, m_FrmIRID);
	DDX_Control(pDX, IDC_STATIC_TIME_FRM, m_FrmTime);
	DDX_Control(pDX, IDC_STATIC_TO, m_LblTo);
	DDX_Control(pDX, IDC_STATIC_FROM, m_LblFrom);
	DDX_Control(pDX, IDC_EDIT_IR_ID, m_EditIRID);
	DDX_Control(pDX, IDC_IR_START_TIME, m_IrStartTime);
	DDX_Control(pDX, IDC_IR_END_TIME, m_IrEndTime);
	DDX_Control(pDX, IDC_BTN_ET, m_BtnEt);
	DDX_Control(pDX, IDC_BTN_ST, m_BtnSt);
	DDX_Control(pDX, IDC_FILTERLIST, m_IRHisList);
	DDX_Radio(pDX, IDC_RADIO_TIME, m_iSearchBy);
	DDX_Text(pDX, IDC_EDIT_IR_ID, m_lIRID);
	DDV_MinMaxLong(pDX, m_lIRID, 0, 999999999);
	DDX_Text(pDX, IDC_EDIT_VEH_ID, m_sVehID);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CIRHis, CResizableFormView)
	//{{AFX_MSG_MAP(CIRHis)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_BTN_ST, OnBtnSt)
	ON_BN_CLICKED(IDC_BTN_ET, OnBtnEt)
	ON_BN_CLICKED(IDC_IR_START_TIME, OnIrStartTime)
	ON_BN_CLICKED(IDC_IR_END_TIME, OnIrEndTime)
	ON_BN_CLICKED(IDC_CLOSE, OnBtnClose)
	ON_BN_CLICKED(IDC_SEARCH, OnSearch)
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_BN_CLICKED(IDC_SPEC_SORT, OnSpecSort)
	ON_NOTIFY(NM_DBLCLK, IDC_FILTERLIST, OnDblclkFilterlist)
	ON_BN_CLICKED(IDC_RADIO_TIME, OnRadioTime)
	ON_BN_CLICKED(IDC_RADIO_IR_ID, OnRadioIrId)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	ON_BN_CLICKED(IDC_RADIO_VEHICLE, OnRadioVehicle)
	ON_BN_CLICKED(IDC_REMOVEFROMWEB, OnRemovefromweb)
	ON_BN_CLICKED(IDC_DELETE, OnDelete)
	ON_BN_CLICKED(IDC_PRINTPREVIEW, OnHisIrPrintPreview)
	ON_BN_CLICKED(IDC_PRINT, OnHisIrPrint)
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_FILTER_LIST, UpdateFilterList)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIRHis diagnostics

#ifdef _DEBUG
void CIRHis::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CIRHis::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CIRHis message handlers

void CIRHis::OnInitialUpdate()
{
	/////////////////////////////////////////////////////
	AddResizedControl(IDC_FILTERLIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_STATIC_SEARCH_BY, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_STATIC_IR_ID_FRM, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_STATIC_TIME_FRM, TOP_LEFT, TOP_LEFT);

    AddResizedControl(IDC_EDIT_IR_ID, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_STATIC_FROM, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_STATIC_TO, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_IR_START_TIME, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_IR_END_TIME, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_BTN_ST, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_BTN_ET, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

    AddResizedControl(IDC_REMOVEFROMWEB, BOTTOM_RIGHT, BOTTOM_RIGHT);
    AddResizedControl(IDC_DELETE, BOTTOM_RIGHT, BOTTOM_RIGHT);

	AddResizedControl(IDC_PRINTPREVIEW, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_PRINT, BOTTOM_RIGHT, BOTTOM_RIGHT);

	AddResizedControl(IDC_FILTER, BOTTOM_RIGHT, BOTTOM_RIGHT);
    AddResizedControl(IDC_CCTV, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_SPEC_SORT, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_CLOSE, BOTTOM_RIGHT, BOTTOM_RIGHT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

    ResizeParentToFit();
	AnchorControls();

	if (!m_BtnSt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_BtnEt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;

//	OnBtnEt();

	RECT rc;

	rc.top=0;
	rc.bottom=665; ///750;
	rc.left=0;
	rc.right=1090;  	// *1.53226

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("IR History List");
	InitList();

	pFrame->m_pIRHis = pParentFrame;

	//CIRHandling::GetCurrentIRList(this);
	//m_ElsList.Sort("IR ID", FALSE);

	if (pApp->nCurrentWorkMode != FALLBACK_MODE) {
		GetDlgItem(IDC_RADIO_IR_ID)->SetWindowText("IR ID");
		GetDlgItem(IDC_STATIC_IR_ID_FRM)->SetWindowText("IR ID:");
	}
	else {
		GetDlgItem(IDC_RADIO_IR_ID)->SetWindowText("ITS IR ID");
		GetDlgItem(IDC_STATIC_IR_ID_FRM)->SetWindowText("ITS IR ID:");

		///version 6.17
        ///////////////
		m_bRemoveIR.ShowWindow(SW_HIDE);
	}

    ////// version 6,17 ///////////
	CFunctionControl fnctl;
    BOOL bModifyIR(false);
    bModifyIR = fnctl.IsFunctionValid("REMOVE_WEB_IR");
    if (!bModifyIR) 	m_bRemoveIR.ShowWindow(SW_HIDE);
   /////////////////////////////////

	m_iSearchBy = 0;
	UpdateData(FALSE);
	OnRadioTime();
	m_cVehID.ShowWindow(SW_HIDE);
}

void CIRHis::InitList()
{
	CReportCtrl *pList = &m_IRHisList;
	pList->SetGridLines(TRUE);

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pList->SetHeadings(_T("IR ID,74;  ITS IR ID,74; \
		                   Type,130; Start Time,110;\
						   End Time,105; Road Name,170;\
						   IP Status,90; Simulated,80; \
						   Zone,55; Image Captured, 100; Prioritize, 20; VRS Notification Time,150; LTM Notification Time,150; MAX Q Length, 50"));

		break;
	case FALLBACK_MODE:
		pList->SetHeadings(_T("IR ID,74;  ITS IR ID,74; \
		                   Type,130; Start Time,110;\
						   End Time,105; Road Name,170;\
						   AP Status,90; Simulated,80; \
						   Zone,55; Image Captured, 100; Prioritize, 20; VRS Notification Time,150; LTM Notification Time,150; MAX Q Length, 50"));

		pList->HideHeaderColumn("IR ID",TRUE);
		break;
	}

	pList->HideHeaderColumn("Prioritize", TRUE);
	//pList->HideHeaderColumn("End Time", TRUE);

	m_Filter.InitFilter();
}

int CIRHis::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame = (CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CIRHis::OnDestroy()
{
	CResizableFormView::OnDestroy();

	pFrame->m_pIRHis = NULL;
}

void CIRHis::OnBtnSt()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrStartTime.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second
}

void CIRHis::OnBtnEt()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrEndTime.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second
}

void CIRHis::OnIrStartTime()
{
	CTime myTime = lStart_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK)
	{
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CIRHis::OnIrEndTime()
{
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrEndTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CIRHis::OnBtnClose()
{
	pParentFrame = (CMDIChildWnd *)GetParentFrame();
	pParentFrame->PostMessage(WM_CLOSE,0,0);
}

/***********************************
  Search data function
  yang xiaobo
  01/07/2006

************************************/
void CIRHis::OnSearch()
{
	//m_ViewGis.EnableWindow(FALSE);
    CWinThread* pWinThread;

	if (sSearchBy.CompareNoCase("Time") == 0) {
		m_iSearchBy = 0;
		if (CheckTimeValid() == false)
			return;

		ClearList();
		irListDataBuffer.RemoveAll();
	//	_beginthread(GetHistIRThread,0, this);

     pWinThread  = AfxBeginThread(GetHistIRThread, this);
	}

	else if (sSearchBy.CompareNoCase("IRID") == 0) {	//search by IR ID	//*YL*
		irListDataBuffer.RemoveAll();

		ClearList();
		SearchSingleHistIR();
	}

	// search through the vehicle number.
	else
	{
		if (CheckFieldValid() == false)
			return;

		irListDataBuffer.RemoveAll();
		ClearList();
		UpdateData(TRUE);

	//	_beginthread(GetHistIRByVehicleID, 0, this);
	pWinThread  = AfxBeginThread(GetHistIRByVehicleID, this);
	}

	m_IRHisList.SetRedraw(TRUE);
}

void CIRHis::OnFilter()
{
	//m_IRHisList.SetRedraw(FALSE);
	if (m_Filter.DoModal() == IDOK)
	{
		m_IRHisList.SetRedraw(FALSE);
		FilterIRList();
		m_IRHisList.Sort("IR ID", FALSE);
		m_IRHisList.SetRedraw(TRUE);
	}
	//m_IRHisList.SetRedraw(TRUE);
}

void CIRHis::FilterIRList()
{
	PostMessage(WM_FILTER_LIST,NULL, NULL);
}

LRESULT CIRHis::UpdateFilterList(WPARAM wParam, LPARAM lParam)
{
	ClearList();
	int nArrayCount = irListDataBuffer.GetSize();
	int nZone(-1);
	int nCount(0);
	bool bIRType(false), bZone(false),bDispatch(false);

	for (int i = 0; i < nArrayCount; i++) {
		bIRType = SetIncidentTypeFiltering(irListDataBuffer[i]);

		// if zone id is negative
		// 157 = 256 - 99
		// 246 = 256 - 10
		if ((irListDataBuffer[i].Zone >= 157) && (irListDataBuffer[i].Zone <= 246))
		{
			vms::getConnectingEACZone(irListDataBuffer[i].Zone);
		}

		bZone = SetZoneFiltering(irListDataBuffer[i]);
		bDispatch = SetDispatchFiltering(irListDataBuffer[i]);
		bool bJunctionSubIr = irListDataBuffer[i].IsJunctionSubIr();

		if ((bIRType == true) && (bZone == true) && (bDispatch == true)
				&& (!bJunctionSubIr))
		{
			InsertRecord(irListDataBuffer[i]);
			nCount++;
		}
	}

	UpdateCount();
	UpdateData(FALSE);

	return 1L;
}

void CIRHis::InsertRecord(IRListData IrListData)
{
	CReportCtrl *pList = &m_IRHisList;
	short nIP_Status;

	COLORREF bCurColor;

	int nArrayCount = irListDataBuffer.GetSize();
	nArrayCount = nArrayCount - 1;
	int nSel = 0;
	CString strID, strELS_ID, strSimulated, strPlan, strZone, strCAMID, strType, strState, strQLength;

	strID.Format("%d", IrListData.IR_ID);
	strELS_ID.Format("%d", IrListData.ELS_ID);

	strType = pApp->pIRHandling->GetIRTypeDesc(IrListData.Type);

	strState = pApp->pIRHandling->GetVeriStateDesc(IrListData.State);
	if (IrListData.Simulated == 0) {
		strSimulated = "No";
	}
	else {
		strSimulated = "Yes";
	}

	strZone = CMappingBuffer::GetZoneDesc(IrListData.Zone);
	nIP_Status = IrListData.IP_Status;

	strCAMID = IrListData.CAM_ID;

	int nBufferCount = pApp->pIRHandling->IrTemApStatusBuffer.GetSize();
	for (int k=0;k<nBufferCount;k++)
	{
		if (pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_ID == nIP_Status)
		{
			strPlan = pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_DESC;
			break;
		}
	}

	int index(0);
	bool bRes = FoundInIRList(strID, index);

	CTime sSTime, sETime, sDispatch_VRS_time, sDispatch_LTM_time;
	sSTime = IrListData.Start_Time;
	sETime = IrListData.End_Time;

	sDispatch_VRS_time = IrListData.Dispatch_VRS_Time;
	sDispatch_LTM_time = IrListData.Dispatch_LTM_Time;

	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	long nCurTime = CTime::GetCurrentTime().GetTime();
    long nETime = sETime.GetTime();

	if (IrListData.Important)
	      bCurColor = RGB(255,0,0);
	else
          bCurColor = RGB(0,0,0);

	if (IrListData.Max_Q_Length > 0.0)
	{
		strQLength.Format("%3.2f", IrListData.Max_Q_Length);
	} else
		strQLength = _T("");

	pList->InsertItem(
			index,
			bCurColor,
			strID,
			strELS_ID,
			strType,
			CMappingBuffer::ConvertTimeToString(sSTime.GetTime()),
			CMappingBuffer::ConvertTimeToString(sETime.GetTime()),
			IrListData.Road_Name,
			strPlan,
			strSimulated,
			strZone,
			strCAMID,
			CalculatePriority(IrListData)+CMappingBuffer::ConvertIRTimeToString(sSTime.GetTime()),
			CMappingBuffer::ConvertTimeToString(sDispatch_VRS_time.GetTime()),
			CMappingBuffer::ConvertTimeToString(sDispatch_LTM_time.GetTime()),
			strQLength);
}

bool CIRHis::FoundInIRList(CString sID, int &index)
{
	CReportCtrl *pList = &m_IRHisList;
	CString tAlarmID;
	int nRec = pList->GetItemCount();
	if (nRec <= 0)
	{
		return false;
	}

	for (int i = 0; i < nRec; i++)
	{
		tAlarmID = pList->GetItemText(i, 0);
		if (tAlarmID == sID)
		{
			index = i;
			return true;
		}
	}

	return false;
}

CString CIRHis::CalculatePriority(IRListData IrListData)
{
	CString temp;
	// Tunnel, Expressway, Arterial Road
		switch(IrListData.LOC_TYPE)
		{
		case 0:  // Expressway
			IrListData.nLoc_Type = 1;
			break;
		case 1:  // Tunnel
			IrListData.nLoc_Type = 2;
			break;
		case 2:  // Arterial Road
			IrListData.nLoc_Type = 0;
			break;
		}

		switch(IrListData.LOC_CODE)
		{
		case 0: // Main Carriage way
			IrListData.nLoc_Code = 2;
			break;
		case 1: // Exit
			IrListData.nLoc_Code = 1;
			break;
		case 2: // Entrance
			IrListData.nLoc_Code = 0;
			break;
		}

		temp = IrListData.LANE_BLOCKAGE;
		char *pTemp ; //= new char[temp.GetLength()];  yxb 20/08/2005 memory leak
		pTemp = strdup((LPCSTR)temp);
		int nCount(0);
		for (int k= 0; k<temp.GetLength(); k++)
		{
			if (pTemp[k] != '1'&& pTemp[k] != '9')
			{
				nCount++;
			}
		}

		if (temp.GetLength() > 0)
			IrListData.Lane_Ratio = ((double)nCount)/((double)temp.GetLength());
		else
			IrListData.Lane_Ratio = 0;

		IrListData.nSum =
						IrListData.nLoc_Type*100 +
						IrListData.nLoc_Code*10 +
						IrListData.Lane_Ratio;
		//delete pTemp;
		free(pTemp);

		CString sSum;
		if (IrListData.nSum > 1000.0)
			return _T(""); // Wrong value
		if (IrListData.nSum >= 0 && IrListData.nSum <10.0)
			sSum.Format("00%f", IrListData.nSum);
		else if (IrListData.nSum >= 10.0 && IrListData.nSum <100.0)
			sSum.Format("0%f",IrListData.nSum);
		else
			sSum.Format("%f", IrListData.nSum);

		return sSum;
}

void CIRHis::OnSpecSort()
{
	CReportCtrl *pList = &m_IRHisList;
	m_IRHisList.Sort("Prioritize", FALSE);
}

void CIRHis::OnDblclkFilterlist(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_IRHisList;

	// check the maximum window opened
	if (pApp->pIRHandling->active_ir_array.GetSize() >= MAXIMUM_IR_WINDOW)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Maximum 10 IR Windows reached, please close some before proceed.";
		Dlg.DoModal();
		return;
	}

	if (pList->GetSelectedItemCount() <= 0)
	{
		return;
	}

	int nItem = pList->GetFirstSelectedItem(-1);
	if (nItem < 0)
		return;

	CString strIR_ID = pList->GetItemText(nItem, 0);
	long nIR_ID = atoi(strIR_ID);

	//by IRID
	if (sSearchBy.CompareNoCase("IRID") == 0)
	{
		if (IR_His->irmain.IR_ID == nIR_ID)
		{
			itransport::Itpt_IR tempIR = IR_His;

			pApp->pIRHandling->GetIR_His(tempIR, 1);
			LoadHistIP(nIR_ID);
		}
	}
	
	//by Time
	if (sSearchBy.CompareNoCase("Time") == 0)
	{
		for (::CORBA::ULong i = 0; i <IR_His_List->length(); i++)
		{
			if (IR_His_List[i].irmain.IR_ID == nIR_ID)
			{
				itransport::Itpt_IR tempIR = IR_His_List[i];
				pApp->pIRHandling->GetIR_His(tempIR, 1);

				LoadHistIP(nIR_ID);
				break;
			}
		}
	}

	if (sSearchBy.CompareNoCase("Vehicle Number") == 0)
	{
		for (::CORBA::ULong i = 0; i <IR_His_List->length(); i++)
		{
			if (IR_His_List[i].irmain.IR_ID == nIR_ID)
			{
				itransport::Itpt_IR tempIR = IR_His_List[i];
				pApp->pIRHandling->GetIR_His(tempIR, 1);

				LoadHistIP(nIR_ID);
				break;
			}
		}
	}
	//	when double click, pop out the details Dialog Box of the selected IR
	*pResult = 0;
}

void CIRHis::UpdateHistIRComments(long ir_id, CString sComments)
{
	//when receive this event, update the IR
	log.InsertLog(_T("CIRHis"), _T("UpdateHistIRComments"), _T("start"));

	CString sMsg;
	sMsg.Format("IR ID: %d", ir_id);
	log.InsertLog(_T("CIRHis"), _T("GetSingleHistIR start"), sMsg );
	GetSingleHistIR(ir_id);
	log.InsertLog(_T("CIRHis"), _T("GetSingleHistIR end"), sMsg );

	IRListData ir_item;

	//update the IR_Hist_List
	if (IR_His_List == NULL)
		return;

	log.InsertLog(_T("CIRHis"), _T("Update IR_His start"), sMsg );

	for (::CORBA::ULong j = 0; j <IR_His_List->length(); j++)
	{
		if (IR_His_List[j].irmain.IR_ID == ir_id)
		{
			IR_His->irmain.VERI_STATE = 4;	// "Over"
			IR_His_List[j] = IR_His;
			break;
		}
	}

	log.InsertLog(_T("CIRHis"), _T("Update IR_His end"), sMsg );

	log.InsertLog(_T("CIRHis"), _T("ConvertIR start"), sMsg );
	ir_item = ConvertIR(IR_His);
	log.InsertLog(_T("CIRHis"), _T("ConvertIR end"), sMsg );

	int nSize = irListDataBuffer.GetSize();

	log.InsertLog(_T("CIRHis"), _T("Update IrListDataBuffer start"), sMsg );
	for (int i=0; i<nSize; i++)
	{
		if (irListDataBuffer.ElementAt(i).IR_ID == ir_id)
		{
			irListDataBuffer.SetAt(i, ir_item);
			break;
		}
	}
	log.InsertLog(_T("CIRHis"), _T("Update IrListDataBuffer start"), sMsg );

	log.InsertLog(_T("CIRHis"), _T("UpdateHistIRComments"), _T("end"));
}

//*YL*-------------------------------------------------------------
void CIRHis::OnRadioTime()
{
	m_cVehID.ShowWindow(SW_HIDE);

//	m_iSearchBy = 0;
	//clear diplay list
	irListDataBuffer.RemoveAll();

	ClearList();
	//m_IRHisList.SetRedraw(TRUE);

	//switch
	m_FrmTime.EnableWindow(TRUE);
	m_LblFrom.EnableWindow(TRUE);
	m_LblTo.EnableWindow(TRUE);
	m_IrStartTime.EnableWindow(TRUE);
	m_IrEndTime.EnableWindow(TRUE);
	m_BtnSt.EnableWindow(TRUE);
	m_BtnEt.EnableWindow(TRUE);
	m_FrmIRID.EnableWindow(FALSE);
	m_EditIRID.EnableWindow(FALSE);

	sSearchBy = "Time";
//	m_FrmIRID.SetWindowText(_T("Time"));
	m_IrStartTime.SetFocus();

	UpdateCount();
}

void CIRHis::OnRadioIrId()
{
	m_cVehID.ShowWindow(SW_HIDE);
	m_EditIRID.ShowWindow(SW_SHOW);

	//clear diplay list
	irListDataBuffer.RemoveAll();
	ClearList();

	//switch
	m_FrmTime.EnableWindow(FALSE);
	m_LblFrom.EnableWindow(FALSE);
	m_LblTo.EnableWindow(FALSE);
	m_IrStartTime.EnableWindow(FALSE);
	m_IrEndTime.EnableWindow(FALSE);
	m_BtnSt.EnableWindow(FALSE);
	m_BtnEt.EnableWindow(FALSE);
	m_FrmIRID.EnableWindow(TRUE);
	m_EditIRID.EnableWindow(TRUE);

	sSearchBy = "IRID";
	m_FrmIRID.SetWindowText(_T("IR ID"));

	m_EditIRID.SetFocus();

	UpdateCount();
}

void CIRHis::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();
}

BOOL CIRHis::OnPreparePrinting(CPrintInfo* pInfo)
{
	m_PrntReport.SetColumnFont(100);
	m_PrntReport.SetDataFont(75);
	m_PrntReport.SetHeaderFont(100);
	m_PrntReport.SetFooterFont(100);
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CIRHis::OnPrint(CDC* pDC, CPrintInfo* pInfo)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	//header
	m_PrntReport.PrintPageHeader(pDC, pInfo);
	// footer
	m_PrntReport.PrintPageFooter(pDC, pInfo);

	//column
	if (m_PrntReport.bSetListColumn == FALSE) {
		CPrntReport::ST_COLUMN stColumn;
		CArray <CPrntReport::ST_COLUMN, CPrntReport::ST_COLUMN> aColumnList;

		if (pApp->nCurrentWorkMode == PLATFORM_MODE) {
			stColumn.sColumn = "IR ID";
			stColumn.iTab = 30;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "ITS ID";
			stColumn.iTab = 35;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Type";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Start Time";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "End Time";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Road Name";
			stColumn.iTab = 175;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Image";
			stColumn.iTab = 45;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "VRS Time";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "LTM Time";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Max Q";
			stColumn.iTab = 55;
			aColumnList.Add(stColumn);

		}

		if (pApp->nCurrentWorkMode == FALLBACK_MODE) {
			stColumn.sColumn = "ITS IR ID";
			stColumn.iTab = 74;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Type";
			stColumn.iTab = 130;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Start Time";
			stColumn.iTab = 110;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Road Name";
			stColumn.iTab = 170;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "IP Status";
			stColumn.iTab = 90;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Simulated";
			stColumn.iTab = 80;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Zone";
			stColumn.iTab = 55;
			aColumnList.Add(stColumn);
		}

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_IRHisList;

		int i = 0;
		int iStart = m_PrntReport.iLineInPage * (pInfo->m_nCurPage - 1);
		int iEnd = iStart + m_PrntReport.iLineInPage;
		if (iEnd > pList->GetItemCount()) iEnd = pList->GetItemCount();


		CString str;
		CArray <CString, CString> aLine;

		
		//testing
		aLine.RemoveAll();
		aLine.Add("");
		aLine.Add("823599");
		aLine.Add("571026");
		aLine.Add("Unattended Vehicle");
		aLine.Add("2017-06-29 14:00");
		aLine.Add("2017-06-29 14:30");
		aLine.Add("SERVICE ROAD (BETWEEN LORONG 19/21 GEYLANG)");
		aLine.Add("789038");
		aLine.Add("2017-05-29 14:00");
		aLine.Add("2017-05-29 14:00");
		aLine.Add("2.68");
		//m_PrntReport.PrintListData(pDC, pInfo, iStart % m_PrntReport.iLineInPage, &aLine);

		//testing
		aLine.RemoveAll();
		aLine.Add("");
		aLine.Add("823599");
		aLine.Add("571026");
		aLine.Add("Unattended Vehicle");
		aLine.Add("2017-06-29 14:00");
		aLine.Add("2017-06-29 14:30");
		aLine.Add("SERVICE ROAD (BETWEEN LORONG 19/21 GEYLANG)");
		aLine.Add("789038");
		aLine.Add("2017-05-29 14:00");
		aLine.Add("2017-05-29 14:00");
		aLine.Add("2.68");
		//m_PrntReport.PrintListData(pDC, pInfo, (iStart+1) % m_PrntReport.iLineInPage, &aLine);


		for (i = iStart; i < iEnd; i++) {
			aLine.RemoveAll();

			if (pApp->nCurrentWorkMode == PLATFORM_MODE) {
				str = pList->GetItemText(i, 0);
				aLine.Add(str);
				str = pList->GetItemText(i, 1);
				aLine.Add(str);
				str = pList->GetItemText(i, 2);
				aLine.Add(str);
				str = pList->GetItemText(i, 3);
				aLine.Add(str);
				str = pList->GetItemText(i, 4);
				aLine.Add(str);
				str = pList->GetItemText(i, 5);
				aLine.Add(str);
				str = pList->GetItemText(i, 9);
				aLine.Add(str);
				str = pList->GetItemText(i, 11);
				aLine.Add(str);
				str = pList->GetItemText(i, 12);
				aLine.Add(str);
				str = pList->GetItemText(i, 13);
				aLine.Add(str);
			}

			if (pApp->nCurrentWorkMode == FALLBACK_MODE) {
				str = pList->GetItemText(i, 1);
				aLine.Add(str);
				str = pList->GetItemText(i, 2);
				aLine.Add(str);
				str = pList->GetItemText(i, 3);
				aLine.Add(str);
				str = pList->GetItemText(i, 5);
				aLine.Add(str);
				str = pList->GetItemText(i, 6);
				aLine.Add(str);
				str = pList->GetItemText(i, 7);
				aLine.Add(str);
				str = pList->GetItemText(i, 8);
				aLine.Add(str);
			}

			m_PrntReport.PrintListData(pDC, pInfo, i % m_PrntReport.iLineInPage, &aLine);
		}
	}
	else {
		//err msg
		CString str = "Wrong Data !";
		m_PrntReport.PrintErrMsg(pDC, pInfo, str);
	}

	CResizableFormView::OnPrint(pDC, pInfo);
}

void CIRHis::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_IRHisList;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sSt, sEt, sCt, sHeader, sSpc = "                    ";

	if (sSearchBy == "Time") {
		m_IrStartTime.GetWindowText(sSt);
		m_IrEndTime.GetWindowText(sEt);
		m_cCount.GetWindowText(sCt);

		pParentFrame->GetWindowText(sHeader);
		sHeader += sSpc + "Data Range From <";
		sHeader += sSt + "> To <" + sEt + ">";
		sHeader += sSpc + sCt;
	}

	if (sSearchBy == "IRID") {
		pParentFrame->GetWindowText(sHeader);
	}

	m_PrntReport.sHeader = sHeader;

	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}

void CIRHis::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/History/Incident Record/Search Historical Incident Record.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

void CIRHis::OnHelpFinder()
{
	OnHelp();
}

bool CIRHis::SetIncidentTypeFiltering(IRListData ir_item)
{
	CString strType = pApp->pIRHandling->GetIRTypeDesc(ir_item.Type);
	bool bRes(false);
	bRes = m_Filter.SetIRTypeFitler(strType);

	return bRes;
}

bool CIRHis::SetZoneFiltering(IRListData ir_item)
{
	bool bRes(false);
	int ZoneID;
	////////// for KPE IR Zone, <0-1> <0-5>.    01/10/2005

	ZoneID = ir_item.Zone ;

	if( ir_item.Zone >= 10 &&  ir_item.Zone < 20)
	{
		ZoneID= ir_item.Zone - 10 ;
	}

	//////////////////////////////////////
	bRes = m_Filter.SetIRZoneFilter(ZoneID);
	return bRes;
}

bool CIRHis::SetDispatchFiltering(IRListData ir_item)
{
	CString strType;

	if(ir_item.Dispatch_VRS_Time > 0) {
       strType = "Vehicle Recovery System";
    }
	else if(ir_item.Dispatch_LTM_Time > 0 ) {
       strType = "LTA Traffic Marshal";
    }
	else {
       strType = "None";
    }

	bool bRes(false);

	bRes = m_Filter.SetIRDispatchFitler(strType);

	return bRes;
}

bool CIRHis::LoadHistIP(long nIR_ID)
{
	CString sTemp;

	try
	{
		sTemp.Format("ir id: %ld", nIR_ID);

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			if (pApp->pIRHandling->Get_Hist_IP_List(nIR_ID) == FALSE)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg.Format("Failed in retrieving IP List for IR %d", nIR_ID);
				Dlg.DoModal();
				return false;
			}
			break;
		case FALLBACK_MODE:
//			if (CIRHandling::GetAPList(nIR_ID) == FALSE)
//			{
//				IWErrorMsgDlg Dlg;
//				Dlg.m_sMsg.Format("Failed in retrieving Action Plan List for IR %d", nIR_ID);
//				Dlg.DoModal();
//				return false;
//			}
			break;
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CIRHis::OnDblclkFilterlist"),_T("exception occured."));
		return false;
	}

	//////////////////////////////////////////////////////////////////////////

	return true;
}

/****************************************
  Get History IR Thread function

  Yang xiaobo
  01/07/2006

*****************************************/
UINT CIRHis::GetHistIRThread(LPVOID pParam)
{
	CIRHis *pThis = (CIRHis *) pParam;
	CString str;
    BOOL bCorba;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();

	if (pThis->pFrame->m_pIRHis == NULL)
		return 0;

	try{
		pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);

		str.Format("Searching in progress, please wait...");

		pThis->m_cCount.SetWindowText(str);

		bCorba = pCorbaClient->GetHistIRList(pThis->lStart_Time_In_Secs, pThis->lEnd_Time_In_Secs,pThis->IR_His_List.out());

        if (bCorba == FALSE) return 0;

		pThis->m_IRHisList.SetRedraw(FALSE);

		//dispaly
		IRListData ir_item;

		for (::CORBA::ULong i = 0; i <pThis->IR_His_List->length(); i++)
		{
			ir_item.IR_ID = pThis->IR_His_List[i].irmain.IR_ID;
			ir_item.ELS_ID = pThis->IR_His_List[i].irmain.ELS_ID1;
			ir_item.Road_Name = pThis->IR_His_List[i].irmain.ROAD_NAME;
			ir_item.Simulated = pThis->IR_His_List[i].irmain.simulated;
			ir_item.Important = pThis->IR_His_List[i].important;
			ir_item.Start_Time = pThis->IR_His_List[i].irmain.START_TIME/1000;
			ir_item.End_Time = pThis->IR_His_List[i].irmain.END_TIME/1000;
			pThis->IR_His_List[i].irmain.VERI_STATE = 4;	// "Over"
			ir_item.State = pThis->IR_His_List[i].irmain.VERI_STATE;
			ir_item.Zone = pThis->IR_His_List[i].irmain.ZONE_ID;
			ir_item.CAM_ID = pThis->IR_His_List[i].irmain.CAM_ID;
			ir_item.IP_Status = pThis->IR_His_List[i].irmain.TEM_AP_STATUS;
			ir_item.Type = pThis->IR_His_List[i].irmain.TYPE;
			ir_item.LOC_CODE = pThis->IR_His_List[i].irmain.LOC_CODE;
			ir_item.LOC_TYPE = pThis->IR_His_List[i].irmain.LOC_TYPE;
			ir_item.LANE_BLOCKAGE = pThis->IR_His_List[i].irmain.LANE_BLOCKAGE;
			ir_item.Comments = pThis->IR_His_List[i].irmain.COMMENTS;
			ir_item.Dispatch_VRS_Time = pThis->IR_His_List[i].irmain.DISPATCH_VRS_TIME/1000;
			ir_item.Dispatch_LTM_Time = pThis->IR_His_List[i].irmain.DISPATCH_LTM_TIME/1000;

			ir_item.Max_Q_Length = (double) pThis->IR_His_List[i].max_q_end_point;
			pThis->irListDataBuffer.Add(ir_item);
		}

		if (pThis->pFrame->m_pIRHis != NULL)
		{
			pThis->m_IRHisList.Sort("IR ID", FALSE);

			pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
			pThis->FilterIRList();

			pThis->m_IRHisList.SetRedraw(TRUE);
		}

		//_endthread();
	}
	catch(...){
		pThis->log.InsertExceptionError(_T("GetHistIRThread"), _T(""));
		//_endthread();
	}

   return 1;
}

bool CIRHis::CheckTimeValid()
{
	//search by Time	//*YL*
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "Incident Record History";

	if ((lStart_Time_In_Secs == 0) || (lEnd_Time_In_Secs == 0)) {
		ErrorDlg.m_sMsg = "Please choose a date range ! ";
		ErrorDlg.DoModal();
		m_IrStartTime.SetFocus();
		return false;
	}

	long lTimeFrame = lEnd_Time_In_Secs -lStart_Time_In_Secs;
	if (lTimeFrame > TIME_RANGE_THRESHOLD) {
		ErrorDlg.m_sMsg = "Date range selected exceed 30 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();
		m_IrStartTime.SetFocus();
		return false;
	}

	if (lTimeFrame < 0 ) {
		ErrorDlg.m_sMsg = "End Time shall be greater than Start Time! ";
		ErrorDlg.DoModal();
		m_IrStartTime.SetFocus();
		return false;
	}

	return true;
}

bool CIRHis::CheckFieldValid()
{
	UpdateData(TRUE);

	//m_sVehID.TrimLeft();
	//m_sVehID.TrimRight();

	int n = m_sVehID.Remove(' ');

	int nSize = m_sVehID.GetLength();
	if (nSize <= 0)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Incident Record History";

		ErrorDlg.m_sMsg = "Vehicle Number cannot be null, please fill in! ";
		ErrorDlg.DoModal();
		m_cVehID.SetFocus();
		return false;
	}

	return CheckTimeValid();
}

void CIRHis::SearchSingleHistIR()
{
	UpdateData(TRUE);
	long lIRID = m_lIRID;

	// call oie to get the IR contents.
	if (GetSingleHistIR(lIRID) == FALSE)
	{
		UpdateCount();

		return;
	}

	IRListData ir_item;
	ir_item = ConvertIR(IR_His);
	//dispaly
	irListDataBuffer.Add(ir_item);

	FilterIRList();
}

BOOL CIRHis::GetSingleHistIR(long lIRID)
{
	CCorbaIwClient *pIwClient = pApp->pCorbaIW->GetIwCorbaClient();
	CString sUserID = pApp->sUserID;

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		break;
	case FALLBACK_MODE:
		lIRID = pIwClient->GetIRIDbyElsID(sUserID, m_lIRID);
		break;
	}

	//load data from OIE
	return pApp->pIRHandling->GetHistIR(sUserID, lIRID, IR_His);
}

IRListData CIRHis::ConvertIR(itransport::Itpt_IR_var IR_His)
{
	IRListData ir_item;

	ir_item.IR_ID = IR_His->irmain.IR_ID;
	ir_item.ELS_ID = IR_His->irmain.ELS_ID1;
	ir_item.Road_Name = IR_His->irmain.ROAD_NAME;
	ir_item.Simulated = IR_His->irmain.simulated;
	ir_item.Start_Time = IR_His->irmain.START_TIME/1000;
	ir_item.End_Time = IR_His->irmain.END_TIME/1000;
	IR_His->irmain.VERI_STATE = 4;	// "Over"
	ir_item.State = IR_His->irmain.VERI_STATE;
	ir_item.Zone = IR_His->irmain.ZONE_ID;
	ir_item.CAM_ID = IR_His->irmain.CAM_ID;
	ir_item.IP_Status = IR_His->irmain.TEM_AP_STATUS;
	ir_item.Type = IR_His->irmain.TYPE;
	ir_item.LOC_CODE = IR_His->irmain.LOC_CODE;
	ir_item.LOC_TYPE = IR_His->irmain.LOC_TYPE;
	ir_item.LANE_BLOCKAGE = IR_His->irmain.LANE_BLOCKAGE;
	ir_item.Comments = IR_His->irmain.COMMENTS;

	ir_item.Dispatch_VRS_Time = IR_His->irmain.DISPATCH_VRS_TIME/1000;
	ir_item.Dispatch_LTM_Time = IR_His->irmain.DISPATCH_LTM_TIME/1000;

	return ir_item;
}

void CIRHis::OnRadioVehicle()
{
	m_cVehID.ShowWindow(SW_SHOW);
	m_EditIRID.ShowWindow(SW_HIDE);

	irListDataBuffer.RemoveAll();

	ClearList();
	//m_IRHisList.SetRedraw(TRUE);

	//switch
	m_FrmTime.EnableWindow(TRUE);
	m_LblFrom.EnableWindow(TRUE);
	m_LblTo.EnableWindow(TRUE);
	m_IrStartTime.EnableWindow(TRUE);
	m_IrEndTime.EnableWindow(TRUE);
	m_BtnSt.EnableWindow(TRUE);
	m_BtnEt.EnableWindow(TRUE);
	m_FrmIRID.EnableWindow(TRUE);
	m_EditIRID.EnableWindow(TRUE);

	m_FrmIRID.SetWindowText(_T("Vehicle Number"));
	sSearchBy = "Vehicle Number";
	m_IrStartTime.SetFocus();

	UpdateCount();
}

/********************************************
  Get the history data by Vehicle ID
  Yang xiaobo
  01/07/2006 modified

*********************************************/
UINT CIRHis::GetHistIRByVehicleID(LPVOID pParam)
{
	//load data from OIE
	CIRHis *pThis = (CIRHis *) pParam;
	BOOL bCorba;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();

	if (pThis->pFrame->m_pIRHis == NULL)
		return 0;

	try{
		pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);

		CString str;

		str.Format("Searching in progress, please wait...");

		pThis->m_cCount.SetWindowText(str);

		CString strVehID = pThis->m_sVehID;
		int n = strVehID.Remove(' ');
		strVehID.MakeUpper();

		bCorba = pCorbaClient->GetHistIRListByPlatNum(strVehID, pThis->lStart_Time_In_Secs, pThis->lEnd_Time_In_Secs,pThis->IR_His_List.out());

        if (bCorba == FALSE)
		{
			pThis->log.InsertLog(_T("GetHistIRByVehicleID"),_T(""), _T("Corba fuction error"));
            return 0;
        }

		pThis->m_IRHisList.SetRedraw(FALSE);

		//dispaly
		IRListData ir_item;

		for (::CORBA::ULong i = 0; i <pThis->IR_His_List->length(); i++)
		{
			ir_item.IR_ID = pThis->IR_His_List[i].irmain.IR_ID;
			ir_item.ELS_ID = pThis->IR_His_List[i].irmain.ELS_ID1;
			ir_item.Road_Name = pThis->IR_His_List[i].irmain.ROAD_NAME;
			ir_item.Simulated = pThis->IR_His_List[i].irmain.simulated;
			ir_item.Start_Time = pThis->IR_His_List[i].irmain.START_TIME/1000;
			ir_item.End_Time = pThis->IR_His_List[i].irmain.END_TIME/1000;
			pThis->IR_His_List[i].irmain.VERI_STATE = 4;	// "Over"
			ir_item.State = pThis->IR_His_List[i].irmain.VERI_STATE;
			ir_item.Zone = pThis->IR_His_List[i].irmain.ZONE_ID;
			ir_item.CAM_ID = pThis->IR_His_List[i].irmain.CAM_ID;
			ir_item.IP_Status = pThis->IR_His_List[i].irmain.TEM_AP_STATUS;
			ir_item.Type = pThis->IR_His_List[i].irmain.TYPE;
			ir_item.LOC_CODE = pThis->IR_His_List[i].irmain.LOC_CODE;
			ir_item.LOC_TYPE = pThis->IR_His_List[i].irmain.LOC_TYPE;
			ir_item.LANE_BLOCKAGE = pThis->IR_His_List[i].irmain.LANE_BLOCKAGE;
			ir_item.Comments = pThis->IR_His_List[i].irmain.COMMENTS;
			ir_item.Dispatch_VRS_Time = pThis->IR_His_List[i].irmain.DISPATCH_VRS_TIME/1000;
			ir_item.Dispatch_LTM_Time = pThis->IR_His_List[i].irmain.DISPATCH_LTM_TIME/1000;
			pThis->irListDataBuffer.Add(ir_item);
		}

		if (pThis->pFrame->m_pIRHis != NULL)
		{
			pThis->m_IRHisList.Sort("IR ID", FALSE);

			pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
			pThis->FilterIRList();

			pThis->m_IRHisList.SetRedraw(TRUE);
		}

	//	_endthread();
	}
	catch(...){
		pThis->log.InsertExceptionError(_T("GetHistIRByVehicleID"), _T(" "));
	//	_endthread();
	}

   return 1;
}

void CIRHis::UpdateCount()
{
	CString str;
	str.Format("Records: %d", m_IRHisList.GetItemCount());

	m_cCount.SetWindowText(str);
}

void CIRHis::ClearList()
{
	m_IRHisList.SetRedraw(FALSE);
	m_IRHisList.DeleteAllItems();
	m_IRHisList.SetRedraw(TRUE);
}

//version 6.17
void CIRHis::OnRemovefromweb()
{
    CString sIR_ID(-1);

	int nSel = m_IRHisList.GetFirstSelectedItem();
	if (nSel <0)
		return;

	sIR_ID = m_IRHisList.GetItemText(nSel, 0);

	try
	{
		pApp->pIRHandling->IR_RemoveFromWeb(atol((LPSTR)(LPCTSTR)sIR_ID));
	}
	catch(...)
	{
		log.InsertExceptionError(_T("Remove IR from Web"), sIR_ID);
	}
}

void CIRHis::OnDelete()
{
	CIWErrorLog log;
    CString sIR_ID;
	int nSel = m_IRHisList.GetFirstSelectedItem();
	if (nSel <0)
		return;

	sIR_ID = m_IRHisList.GetItemText(nSel, 0);

	try {
		pApp->pIRHandling->IR_Delete(atol((LPSTR)(LPCTSTR)sIR_ID));
		
	}
		catch(...) {
			log.InsertExceptionError(_T("Delete IR"), sIR_ID);
	}
	m_IRHisList.DeleteItem(nSel);
	m_IRHisList.RedrawWindow();
	UpdateCount();
}

void CIRHis::OnHisIrPrintPreview()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	((CIRHis *)currentView)->StartPrintPreview();
}

void CIRHis::OnHisIrPrint()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
		((CIRHis *)currentView)->StartPrint();
}

void CIRHis::StartPrint()
{
	try
	{
		CFormView::OnFilePrint();
	}
	
	catch(...)
	{
		throw;
	}
}

void CIRHis::StartPrintPreview()
{
	try
	{
		UpdateData(true);
		m_PrntReport.SetPrintOrientation(LANDSCAPE);
		CFormView::OnFilePrintPreview();
	}
	
	catch(...)
	{
		throw;
	}
}
