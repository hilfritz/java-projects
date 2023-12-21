// Els2Dlg.cpp : implementation file
//
/********************************************************************
created:	2003/10/28
created:	28:10:2003   18:12
filename: 	C:\IW\Els2Dlg.cpp
file path:	C:\IW
file base:	Els2Dlg
file ext:	cpp
author:		Yinghe

purpose:	
 *********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els2Dlg.h"
#include "TowInfoDlg.h"
#include "PartnerDlg.h" 
#include "ElsAllView.h"
#include "IRHandling.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif
//added by XS
#define XSTART		150
#define XEVENT1COL	XSTART + 600
#define YSTART      -120
#define YEND		-2400
#define NEXTLINE	45

#define SINGLE_VEHICLE   1
#define MULTIPLE_VEHICLE 2
/////////////////////////////////////////////////////////////////////////////
// CEls2Dlg dialog

bool CEls2Dlg::isItemModificable = false;

CEls2Dlg::CEls2Dlg(CWnd* pParent /*=NULL*/)
: CDialog(CEls2Dlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls2Dlg)
	// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	bPartnerField = true;
	bTowField = true;
}


void CEls2Dlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls2Dlg)
	DDX_Control(pDX, IDC_TOW_LIST, m_TowList);
	DDX_Control(pDX, IDC_PARTNER_LIST, m_PartnerList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls2Dlg, CDialog)
	//{{AFX_MSG_MAP(CEls2Dlg)
	ON_BN_CLICKED(IDC_PARTNER_ADD, OnPartnerAdd)
	ON_BN_CLICKED(IDC_TOW_ADD, OnTowAdd)
	ON_BN_CLICKED(IDC_PARTNER_EDIT, OnPartnerEdit)
	ON_BN_CLICKED(IDC_TOW_EDIT, OnTowEdit)
	ON_BN_CLICKED(IDC_PARTNER_DEL, OnPartnerDelete)
	ON_BN_CLICKED(IDC_TOW_DEL, OnTowDelete)
	ON_NOTIFY(NM_DBLCLK, IDC_PARTNER_LIST, OnDblclkPartnerList)
	ON_NOTIFY(NM_CLICK, IDC_PARTNER_LIST, OnClickPartnerList)
	ON_NOTIFY(NM_DBLCLK, IDC_TOW_LIST, OnDblclkTowList)
ON_WM_PAINT()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CEls2Dlg message handlers

void CEls2Dlg::OnPartnerAdd() 
{
	// Create and show the dialog box
	CPartnerDlg partnerDlg;
	partnerDlg.strStatus = "add";

	int nRet = -1;
	nRet = partnerDlg.DoModal();

	if (nRet == IDOK) {
		//store the data into array first
		TablePartnerData.Add(partnerDlg.stPartnerData);
		//then diaplay in the list
		DisplayPartnerList();
	}
}

long CEls2Dlg::PartnerAddVRS() 
{
	long notificationTime = 0;

	if (isDuplicate("VRS")) 
		return getFirstVRSNotificationTime();

	CPartnerDlg partnerDlg;
	partnerDlg.strStatus = "add";
	partnerDlg.stPartnerData.strPartnerType = "VRS";
	CTime myTime = CTime::GetCurrentTime();

	partnerDlg.stPartnerData.Partner_Notification_Time =  myTime.GetTime() - myTime.GetSecond();
	notificationTime = myTime.GetTime() - myTime.GetSecond();

	TablePartnerData.Add(partnerDlg.stPartnerData);
	//then diaplay in the list
	DisplayPartnerList();

	return notificationTime;
}

long CEls2Dlg::PartnerAddLTM() 
{
	long notificationTime = 0;

	if (isDuplicate("LTM")) 
		return getFirstLTMNotificationTime();

	CPartnerDlg partnerDlg;
	partnerDlg.strStatus = "add";
	partnerDlg.stPartnerData.strPartnerType = "LTM";
	CTime myTime = CTime::GetCurrentTime();

	partnerDlg.stPartnerData.Partner_Notification_Time =  myTime.GetTime() - myTime.GetSecond();
	notificationTime = myTime.GetTime() - myTime.GetSecond();

	TablePartnerData.Add(partnerDlg.stPartnerData);
	//then diaplay in the list
	DisplayPartnerList();

	return notificationTime;
}

bool CEls2Dlg::isDuplicate(CString sType) {

	bool bDup = false;	
	CString strType;
	for (int i = 0; i < TablePartnerData.GetSize(); i++) {

		strType = TablePartnerData[i].strPartnerType;

		if (sType == strType) bDup = true;
	}

	return bDup;

}

long CEls2Dlg::getFirstLTMNotificationTime() {
	for (int i = 0; i < TablePartnerData.GetSize(); i++)
	{
		if (TablePartnerData[i].strPartnerType.CompareNoCase("LTM") == 0)
		{
			return TablePartnerData[i].Partner_Notification_Time;
		}
	}
	return 0;
}

long CEls2Dlg::getFirstVRSNotificationTime() {
	for (int i = 0; i < TablePartnerData.GetSize(); i++)
	{
		if (TablePartnerData[i].strPartnerType.CompareNoCase("VRS") == 0)
		{
			return TablePartnerData[i].Partner_Notification_Time;
		}
	}
	return 0;
}

void CEls2Dlg::OnTowAdd() 
{
	// Create and show the dialog box
	CTowInfoDlg towInfoDlg;
	towInfoDlg.strStatus = "add";

	int nRet = -1;
	nRet = towInfoDlg.DoModal();

	if (nRet == IDOK) {
		//store the data into array first
		TableTowData.Add(towInfoDlg.stTowData);
		//then diaplay in the list
		DisplayTowList();
	}
}

void CEls2Dlg::OnPartnerEdit() 
{
	CReportCtrl *pList = &m_PartnerList;
	int nSel = m_PartnerList.GetFirstSelectedItem();
	if (nSel < 0)
		return;

	if (pList->GetSelectedItemCount() > 0) {
		int idx = pList->GetSelectionMark();
		CString strNo = pList->GetItemText(idx, 0);

		// read data from list
		// Create and show the dialog box
		CPartnerDlg partnerDlg;
		partnerDlg.strStatus = "edit";

		partnerDlg.stPartnerData = TablePartnerData[nSel];

		int nRet = -1;
		partnerDlg.SetFlag(GetPartnerField());

		nRet = partnerDlg.DoModal();

		if (nRet == IDOK) {
			// replace the old one
			TablePartnerData.SetAt(nSel, partnerDlg.stPartnerData);
			//then display in the list
			DisplayPartnerList();
		}
	}	
}

void CEls2Dlg::OnTowEdit() 
{
	CReportCtrl *pList = &m_TowList;

	int nSel = m_TowList.GetFirstSelectedItem();
	if (nSel < 0)
		return;

	if (pList->GetSelectedItemCount() > 0) {
		int idx = pList->GetSelectionMark();
		CString strNo = pList->GetItemText(idx, 0);

		// read data from list
		// Create and show the dialog box
		CTowInfoDlg towInfoDlg;
		towInfoDlg.strStatus = "edit";
		towInfoDlg.stTowData = TableTowData[nSel];

		int nRet = -1;

		towInfoDlg.SetFlag(GetTowField());

		nRet = towInfoDlg.DoModal();


		if (nRet == IDOK) {
			// replace the old one
			TableTowData.SetAt(nSel, towInfoDlg.stTowData);
			//then display in the list
			DisplayTowList();
		}
	}	
}

BOOL CEls2Dlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	InitPartnerList();
	InitTowList();

	if (bTowAvailable == false)
	{
		GetDlgItem(IDC_TOW_ADD)->EnableWindow(FALSE);
		GetDlgItem(IDC_TOW_EDIT)->EnableWindow(FALSE);
		GetDlgItem(IDC_TOW_DEL)->EnableWindow(FALSE);
	}

	else
	{
		GetDlgItem(IDC_TOW_ADD)->EnableWindow(TRUE);
		GetDlgItem(IDC_TOW_EDIT)->EnableWindow(TRUE);
		GetDlgItem(IDC_TOW_DEL)->EnableWindow(TRUE);

	}
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CEls2Dlg::InitPartnerList()
{
	CReportCtrl *pList=&m_PartnerList;
	pList->SetGridLines(TRUE);
	//*YL*
	pList->SetHeadings(_T("ID,60;Type,100;Vehicle No.,100;Officer Name/ID,160;Notify Time,120;Arrival Time,120;Departure Time,120"));

	pList->DeleteAllItems();

}

void CEls2Dlg::InitTowList()
{
	CReportCtrl *pList=&m_TowList;
	pList->SetGridLines(TRUE);
	//*YL*
	pList->SetHeadings(_T("No,30;Incident Vehicle No.,130;Towed Veh Cat,130;\
				Status, 80;Towing Vehicle No,125;Towing Veh Cat,68;\
				Company Name,105;Notify Time,120;Arrival Time,120;Departure Time, 120"));
	pList->HideHeaderColumn("Towing Vehicle No", TRUE);
	pList->HideHeaderColumn("Towing Veh Cat", TRUE);
	pList->HideHeaderColumn("Company Name", TRUE);
}

void CEls2Dlg::OnCancel() 
{
}

void CEls2Dlg::DisplayPartnerList()
{
	// display in the list
	CReportCtrl *pList = &m_PartnerList;
	CString strNo, strType, strVehNo, strPIC, strNT, strAT, strDT;	

	if (pList->GetItemCount() > 0) pList->DeleteAllItems(); 

	for (int i = 0; i < TablePartnerData.GetSize(); i++) {

		int iNo = i+1;
		strNo.Format("%d", iNo);

		strType = TablePartnerData[i].strPartnerType;
		strVehNo = TablePartnerData[i].strVehNo;
		strPIC = TablePartnerData[i].strPersonInCharge;

#if FALSE		
		CString str; 
		str.Format("%ld", TablePartnerData[i].Partner_Arrival_Time);
		AfxMessageBox(str);
#endif
		pList->InsertItem(
				iNo,
				strNo,
				strType, 
				strVehNo,
				strPIC, 
				CMappingBuffer::ConvertTimeToString(TablePartnerData[i].Partner_Notification_Time), 
				CMappingBuffer::ConvertTimeToString(TablePartnerData[i].Partner_Arrival_Time), 
				CMappingBuffer::ConvertTimeToString(TablePartnerData[i].Partner_Departure_Time));
	}
}

void CEls2Dlg::DisplayTowList()
{
	// display in the list
	CReportCtrl *pList = &m_TowList;
	CString strNo, strStatus, strIncidentVehNo, strIncidentVehType, strCarParkArea,
			strCarParkBlock, strCarParkLot, strTowVehNo, strTowVehType, strCompanyName,
			strPersonInCharge, strTCReportNo, strNT, strAT, strDT;

	if (pList->GetItemCount() > 0) pList->DeleteAllItems(); 

	for (int i = 0; i < TableTowData.GetSize(); i++) {

		int iNo = i+1;
		strNo.Format("%d", iNo);

		strIncidentVehNo = TableTowData[i].strIncidentVehNo;
		strIncidentVehType = TableTowData[i].strIncidentVehType;
		strStatus = TableTowData[i].strStatus;
		strCarParkArea = TableTowData[i].strCarParkArea;
		strCarParkBlock = TableTowData[i].strCarParkBlock;
		strCarParkLot = TableTowData[i].strCarParkLot;
		strTowVehNo = TableTowData[i].strTowVehNo;
		strTowVehType = TableTowData[i].strTowVehType;
		strCompanyName = TableTowData[i].strCompanyName;
		strPersonInCharge = TableTowData[i].strPersonInCharge;
		strTCReportNo = TableTowData[i].strTCReportNo;


		pList->InsertItem(
				iNo,
				strNo, 
				strIncidentVehNo, 
				strIncidentVehType, 
				strStatus,
				strTowVehNo,
				strTowVehType,
				strCompanyName,
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Notification_Time),
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Arrival_Time),
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Departure_Time)
				);
	}

	//version 6.17 , Avoid when Enter key was stuck to input many of dummy records. 
	pList->SetFocus(); 
}

void CEls2Dlg::OnPartnerDelete() 
{
	CReportCtrl *pList = &m_PartnerList;
	if (pList->GetSelectedItemCount() > 0) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Warning";
		ErrorDlg.m_sMsg = "This action will erase the record! Continue? ";
		ErrorDlg.nType = 2;
		int iAnswer = ErrorDlg.DoModal();

		if (iAnswer == IDYES) {
			int idx = pList->GetSelectionMark();
			CString strNo = pList->GetItemText(idx, 0);
			int nSel = m_PartnerList.GetFirstSelectedItem();
			if (nSel < 0)
				return;

			TablePartnerData.RemoveAt(nSel);
			DisplayPartnerList();
		}
	}
}

void CEls2Dlg::OnTowDelete() 
{
	CReportCtrl *pList = &m_TowList;
	if (pList->GetSelectedItemCount() > 0) {		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Warning";
		ErrorDlg.m_sMsg = "This action will erase the record! Continue? ";
		ErrorDlg.nType = 2;
		int iAnswer = ErrorDlg.DoModal();

		if (iAnswer == IDYES) {
			int idx = pList->GetSelectionMark();
			CString strNo = pList->GetItemText(idx, 0);
			int nSel = m_TowList.GetFirstSelectedItem();
			if (nSel < 0)
				return;

			TableTowData.RemoveAt(nSel);
			DisplayTowList();
		}
	}	
}


int CEls2Dlg::ConvertStr2Int(CString str) 
{
	return atoi(str);
}

void CEls2Dlg::OnClickPartnerList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	// Disable delete button for system-added vrs/ltm item
	int nSel = m_PartnerList.GetFirstSelectedItem();
	if (nSel < 0)
		return;

	isItemModificable = CheckItemModificable(nSel);

	if (!isItemModificable)
	{
		GetDlgItem(IDC_PARTNER_DEL)->EnableWindow(false);
	}
	else
	{
		GetDlgItem(IDC_PARTNER_DEL)->EnableWindow(true);
	}
	
	*pResult = 0;
}

void CEls2Dlg::OnDblclkPartnerList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	int nSel = m_PartnerList.GetFirstSelectedItem();
	if (nSel < 0)
		return;

	isItemModificable = CheckItemModificable(nSel);

	if (GetDlgItem(IDC_PARTNER_EDIT)->IsWindowEnabled()== TRUE)
	{
	}

	else
	{
		DisablePartnerField();
	}

	OnPartnerEdit();
	*pResult = 0;
}

bool CEls2Dlg::CheckItemModificable(int index)
{
	CIWErrorLog log;

	CElsAllView *pParent = (CElsAllView*)GetParent();
	int elsType = pParent->eElsType;

	bool isVRSChecked = false;
	bool isLTMChecked = false;
	bool isVRSPartner = false;
	bool isLTMPartner = false;
	bool isFirstVRSItem = true;
	bool isFirstLTMItem = true;
	bool notModificableForVRS = false;
	bool notModificableForLTM = false;

	if (TablePartnerData[index].strPartnerType.CompareNoCase("VRS") == 0)
	{
		log.TraceFormat("CEls2Dlg::OnClickPartnerList","VRS item");
		isVRSPartner = true;
	}
	else if (isLTMPartner = TablePartnerData[index].strPartnerType.CompareNoCase("LTM") == 0)
	{
		log.TraceFormat("CEls2Dlg::OnClickPartnerList","LTM item");
		isLTMPartner = true;
	}
	
	if (CIRHandling::IsIrArterial(elsType))
	{
		log.TraceFormat("CEls2Dlg::OnClickPartnerList","Arterial IR");
		
		if(pParent->m_ElsArterialBaseDlg.m_cDispatchVRS.GetCheck() == 1)
		{
			isVRSChecked = true;
			log.TraceFormat("CEls2Dlg::OnClickPartnerList","VRS checked");
		}
		
		if(pParent->m_ElsArterialBaseDlg.m_cDispatchLTM.GetCheck() == 1)
		{
			isLTMChecked = true;
			log.TraceFormat("CEls2Dlg::OnClickPartnerList","LTM checked");
		}
	}
	else
	{
		log.TraceFormat("CEls2Dlg::OnClickPartnerList","Expressway IR");
		
		if(pParent->m_ElsExpressBaseDlg.m_cDispatchVRS.GetCheck() == 1)
		{
			isVRSChecked = true;
			log.TraceFormat("CEls2Dlg::OnClickPartnerList","VRS checked");
		}
		
		if(pParent->m_ElsExpressBaseDlg.m_cDispatchLTM.GetCheck() == 1)
		{
			isLTMChecked = true;
			log.TraceFormat("CEls2Dlg::OnClickPartnerList","LTM checked");
		}
	}
	
	if (isVRSPartner)
	{
		for (int i=0;i<index;i++)
		{
			if (TablePartnerData[i].strPartnerType.CompareNoCase("VRS")==0)
			{
				log.TraceFormat("CEls2Dlg::OnClickPartnerList","Not first VRS item");
				isFirstVRSItem = false;
				break;
			}
		}
	}
	else if (isLTMPartner)
	{
		for (int i=0;i<index;i++)
		{
			if (TablePartnerData[i].strPartnerType.CompareNoCase("LTM")==0)
			{
				log.TraceFormat("CEls2Dlg::OnClickPartnerList","Not first LTM item");
				isFirstLTMItem = false;
				break;
			}
		}
	}
	
	notModificableForVRS = isVRSPartner && isVRSChecked && isFirstVRSItem;
	notModificableForLTM = isLTMPartner && isLTMChecked && isFirstLTMItem;

	if (notModificableForVRS || notModificableForLTM)
	{
		log.TraceFormat("CEls2Dlg::CheckItemModificable","Not modificable");
		return false;
	}
	else
	{
		log.TraceFormat("CEls2Dlg::CheckItemModificable","Modificable");
		return true;
	}
}

void CEls2Dlg::OnDblclkTowList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	if (GetDlgItem(IDC_TOW_EDIT)->IsWindowEnabled()== TRUE)
	{
	}
	else
	{
		DisableTowField();
	}

	OnTowEdit();
	*pResult = 0;
}

void CEls2Dlg::OnPaint() 
{
	CPaintDC dc(this); // device context for painting

	m_PartnerList.RedrawWindow();	
	m_TowList.RedrawWindow();

	// Do not call CDialog::OnPaint() for painting messages
}


BOOL CEls2Dlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}

void  CEls2Dlg::RetrieveData(CIRDataBase *pIrIncident)
{
	UpdateData(TRUE);

	CString sCarNo;
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	// These four types include IR_TOW, others do not have.
	CIRDataAccident *pAccident;
	CIRDataObstacle *pObstacle;
	CIRDataUnattendedVehicle *pUnattended;
	CIRDataVehicleBreakdown *pBreakdown;
	CIRDataMiscellaneous *pMisc; 
	CIRDataRoadWork  *pRoadwork; 
	bool bFlag(false);

	pIrIncident->Partner.RemoveAll();

	int nItem = TablePartnerData.GetSize();
	if (nItem > 0)
	{
		CIRDataBase::IR_Partner tempPartner;

		for (int i=0;i<nItem;i++)
		{
			tempPartner.TYPE = (BYTE)GetPartnerTypeID(TablePartnerData[i].strPartnerType);
			tempPartner.VEH_NUM = TablePartnerData[i].strVehNo;
			tempPartner.OFFICER_NAME = TablePartnerData[i].strPersonInCharge;
			tempPartner.NOTIFY_DATE = TablePartnerData[i].Partner_Notification_Time;
			tempPartner.ARRI_DATE = TablePartnerData[i].Partner_Arrival_Time;
			tempPartner.DEPART_DATE = TablePartnerData[i].Partner_Departure_Time;

			pIrIncident->Partner.Add(tempPartner);
		}
	}

	if( (pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
			||
			(pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
			||
			( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
			||
			(pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
			||
			(pMisc = dynamic_cast<CIRDataMiscellaneous*> (pIrIncident))
			||
			(pRoadwork = dynamic_cast<CIRDataRoadWork*> (pIrIncident) )
	  )
	{
		bFlag = true;
	}

	if (bFlag)
	{
		nItem = TableTowData.GetSize();

		IR_Tow tempIrTow;

		if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
			pAccident->irtow.RemoveAll();

		if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
			pObstacle->irtow.RemoveAll();

		if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
			pUnattended->irtow.RemoveAll();

		if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
			pBreakdown->irtow.RemoveAll();

		if (pMisc = dynamic_cast<CIRDataMiscellaneous*>(pIrIncident))
			pMisc->irtow.RemoveAll(); 

		if (pRoadwork = dynamic_cast<CIRDataRoadWork*> (pIrIncident))
			pRoadwork->irtow.RemoveAll(); 

		if (nItem > 0)
		{
			for (int i=0; i<nItem;i++)
			{
				tempIrTow.NOTIFY_DATE= TableTowData[i].Tow_Notification_Time;
				tempIrTow.ARRI_DATE= TableTowData[i].Tow_Arrival_Time;
				tempIrTow.DEPART_DATE= TableTowData[i].Tow_Departure_Time;
				tempIrTow.OFFICER_NAME= TableTowData[i].strPersonInCharge;
				tempIrTow.TOWING_VEH_NO= TableTowData[i].strTowVehNo;
				tempIrTow.TOWED_VEH_NO= TableTowData[i].strIncidentVehNo;
				tempIrTow.TC_REPORT_NO = TableTowData[i].strTCReportNo;
				tempIrTow.TOWING_COMPANY= TableTowData[i].strCompanyName;

				sCarNo = TableTowData[i].strCarParkArea+",";
				sCarNo = sCarNo + TableTowData[i].strCarParkBlock;
				sCarNo = sCarNo +",";
				sCarNo = sCarNo + TableTowData[i].strCarParkLot;
				tempIrTow.CAR_PARK_NO = sCarNo;

				CString sStatus, sTowDesc;
				// ------------Status ----------------
				for (int m= 0; m<pIWApp->pIRHandling->IrTowingTypeBuffer.GetSize(); m++)
				{
					sStatus = TableTowData[i].strStatus;
					sTowDesc = pIWApp->pIRHandling->IrTowingTypeBuffer[m].TOWING_TYPE_DESC;
					sTowDesc.TrimRight();
					sStatus.TrimRight();
					if (sStatus.CompareNoCase(sTowDesc) == 0)
					{
						tempIrTow.TOWING_TYPE = pIWApp->pIRHandling->IrTowingTypeBuffer[m].TOWING_TYPE_ID;
						break;
					}
				}


				// -------------Towed/ Incident Veh cat
				for (int j= 0; j<pIWApp->pIRHandling->IrVehCatBuffer.GetSize(); j++)
				{
					if (TableTowData[i].strIncidentVehType.CompareNoCase(pIWApp->pIRHandling->IrVehCatBuffer[j].VEH_CATE_DESC) == 0)
					{
						tempIrTow.TOWED_VEH_CAT = pIWApp->pIRHandling->IrVehCatBuffer[j].VEH_CATE_ID;
						break;
					}
				}

				// -----------------Towing Veh Cat
				CString sCat;
				CString tempDesc;
				for (int k=0; k<pIWApp->pIRHandling->IrVehCatBuffer.GetSize(); k++)
				{
					tempDesc = pIWApp->pIRHandling->IrVehCatBuffer[k].VEH_CATE_DESC;
					tempDesc.TrimLeft();

					if (tempDesc!= _T("")) // if Description Not Null
						sCat.Format("C%d",pIWApp->pIRHandling->IrVehCatBuffer[k].VEH_CATE_ID);
					else
						sCat = _T("");

					if (TableTowData[i].strTowVehType.CompareNoCase(sCat) == 0)
					{
						tempIrTow.TOWING_VEH_CAT = pIWApp->pIRHandling->IrVehCatBuffer[k].VEH_CATE_ID;
						break;
					}
				}

				if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
					pAccident->irtow.Add(tempIrTow);

				if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
					pObstacle->irtow.Add(tempIrTow);

				if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
					pUnattended->irtow.Add(tempIrTow);

				if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
					pBreakdown->irtow.Add(tempIrTow);

				if (pMisc = dynamic_cast<CIRDataMiscellaneous*> (pIrIncident))
					pMisc->irtow.Add(tempIrTow);

				if (pRoadwork = dynamic_cast<CIRDataRoadWork*> (pIrIncident))
					pRoadwork->irtow.Add(tempIrTow);
			}
		}
	}
}

void CEls2Dlg::InsertTowRecord(CIRDataBase *pIrIncident)
{
	CIRDataAccident *pAccident;
	CIRDataObstacle *pObstacle;
	CIRDataUnattendedVehicle *pUnattended;
	CIRDataVehicleBreakdown *pBreakdown;
	CIRDataMiscellaneous* pMisc;
	CIRDataRoadWork* pRoadwork; 

	CString sNotify, sArrive, sDepart, sID, sTowingDesc,sTowedDesc, sStatusDesc;
	CTime notify_date, arrive_date, depart_date;

	CString sCarNo;
	int nPos(-1);

	CTowInfoDlg::TowData tempTowData;
	if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
	{
		int nTowSize = pAccident->irtow.GetSize();


		for (int i=0;i<nTowSize; i++)
		{
			notify_date = pAccident->irtow[i].NOTIFY_DATE;
			arrive_date = pAccident->irtow[i].ARRI_DATE;
			depart_date = pAccident->irtow[i].DEPART_DATE;
			sID.Format("%d", i+1);
			sTowingDesc = GetTowingTypeDesc(pAccident->irtow[i].TOWING_VEH_CAT);
			sTowedDesc  = GetTowedTypeDesc(pAccident->irtow[i].TOWED_VEH_CAT);
			sStatusDesc = GetStatusTypeDesc(pAccident->irtow[i].TOWING_TYPE);
			if (notify_date >0)
				sNotify = CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
			else
				sNotify = _T("");

			if (arrive_date >0)
				sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
			else
				sArrive = _T("");

			if (depart_date > 0)
				sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
			else
				sDepart = _T("");

			m_TowList.InsertItem(i, sID,
					pAccident->irtow[i].TOWED_VEH_NO,
					sTowedDesc,
					sStatusDesc,
					pAccident->irtow[i].TOWING_VEH_NO,
					sTowingDesc,
					pAccident->irtow[i].TOWING_COMPANY,
					sNotify,
					sArrive,
					sDepart
					);

			tempTowData.Tow_Notification_Time = notify_date.GetTime();
			tempTowData.Tow_Arrival_Time = arrive_date.GetTime();
			tempTowData.Tow_Departure_Time = depart_date.GetTime();
			tempTowData.strTowVehType = sTowingDesc;
			tempTowData.strTowVehNo = pAccident->irtow[i].TOWING_VEH_NO;
			tempTowData.strStatus = sStatusDesc;
			tempTowData.strCompanyName = pAccident->irtow[i].TOWING_COMPANY;
			tempTowData.strIncidentVehNo = pAccident->irtow[i].TOWED_VEH_NO;
			tempTowData.strIncidentVehType = sTowedDesc;
			tempTowData.strPersonInCharge = pAccident->irtow[i].OFFICER_NAME;
			sCarNo = pAccident->irtow[i].CAR_PARK_NO;
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkArea = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkBlock = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			tempTowData.strCarParkLot = sCarNo;
			tempTowData.strTCReportNo  = pAccident->irtow[i].TC_REPORT_NO;

			TableTowData.Add(tempTowData);
		}
	}

	if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
	{
		int nTowSize = pBreakdown->irtow.GetSize();


		for (int i=0;i<nTowSize; i++)
		{
			notify_date = pBreakdown->irtow[i].NOTIFY_DATE;
			arrive_date = pBreakdown->irtow[i].ARRI_DATE;
			depart_date = pBreakdown->irtow[i].DEPART_DATE;
			sID.Format("%d",i+1);
			sTowingDesc = GetTowingTypeDesc(pBreakdown->irtow[i].TOWING_VEH_CAT);
			sTowedDesc  = GetTowedTypeDesc(pBreakdown->irtow[i].TOWED_VEH_CAT);
			sStatusDesc = GetStatusTypeDesc(pBreakdown->irtow[i].TOWING_TYPE);

			if (notify_date >0)
				sNotify = CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
			else
				sNotify = _T("");
			if (arrive_date >0)
				sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
			else
				sArrive = _T("");
			if (depart_date > 0)
				sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
			else
				sDepart = _T("");

			m_TowList.InsertItem(i, sID,
					pBreakdown->irtow[i].TOWED_VEH_NO,
					sTowedDesc,
					sStatusDesc,
					pBreakdown->irtow[i].TOWING_VEH_NO,
					sTowingDesc,
					pBreakdown->irtow[i].TOWING_COMPANY,
					sNotify,
					sArrive,
					sDepart
					);


			tempTowData.Tow_Notification_Time = notify_date.GetTime();
			tempTowData.Tow_Arrival_Time = arrive_date.GetTime();
			tempTowData.Tow_Departure_Time = depart_date.GetTime();
			tempTowData.strTowVehType = sTowingDesc;
			tempTowData.strTowVehNo = pBreakdown->irtow[i].TOWING_VEH_NO;
			tempTowData.strStatus = sStatusDesc;
			tempTowData.strCompanyName = pBreakdown->irtow[i].TOWING_COMPANY;
			tempTowData.strIncidentVehNo = pBreakdown->irtow[i].TOWED_VEH_NO;
			tempTowData.strIncidentVehType = sTowedDesc;
			tempTowData.strPersonInCharge = pBreakdown->irtow[i].OFFICER_NAME;
			sCarNo = pBreakdown->irtow[i].CAR_PARK_NO;
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkArea = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkBlock = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			tempTowData.strCarParkLot = sCarNo;
			tempTowData.strTCReportNo  = pBreakdown->irtow[i].TC_REPORT_NO;

			TableTowData.Add(tempTowData);
		}

	}


	// Obstacle
	if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
	{
		int nTowSize = pObstacle->irtow.GetSize();


		for (int i=0;i<nTowSize; i++)
		{
			notify_date = pObstacle->irtow[i].NOTIFY_DATE;
			arrive_date = pObstacle->irtow[i].ARRI_DATE;
			depart_date = pObstacle->irtow[i].DEPART_DATE;
			sID.Format("%d",i+1);
			sTowingDesc = GetTowingTypeDesc(pObstacle->irtow[i].TOWING_VEH_CAT);
			sTowedDesc  = GetTowedTypeDesc(pObstacle->irtow[i].TOWED_VEH_CAT);
			sStatusDesc = GetStatusTypeDesc(pObstacle->irtow[i].TOWING_TYPE);

			if (notify_date >0)
				sNotify = CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
			else
				sNotify = _T("");
			if (arrive_date >0)
				sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
			else
				sArrive = _T("");
			if (depart_date > 0)
				sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
			else
				sDepart = _T("");

			m_TowList.InsertItem(i, sID,
					pObstacle->irtow[i].TOWED_VEH_NO,
					sTowedDesc,
					sStatusDesc,
					pObstacle->irtow[i].TOWING_VEH_NO,
					sTowingDesc,
					pObstacle->irtow[i].TOWING_COMPANY,
					sNotify,
					sArrive,
					sDepart
					);

			tempTowData.Tow_Notification_Time = notify_date.GetTime();
			tempTowData.Tow_Arrival_Time = arrive_date.GetTime();
			tempTowData.Tow_Departure_Time = depart_date.GetTime();
			tempTowData.strTowVehType = sTowingDesc;
			tempTowData.strTowVehNo = pObstacle->irtow[i].TOWING_VEH_NO;
			tempTowData.strStatus = sStatusDesc;
			tempTowData.strCompanyName = pObstacle->irtow[i].TOWING_COMPANY;
			tempTowData.strIncidentVehNo = pObstacle->irtow[i].TOWED_VEH_NO;
			tempTowData.strIncidentVehType = sTowedDesc;
			tempTowData.strPersonInCharge = pObstacle->irtow[i].OFFICER_NAME;
			sCarNo = pObstacle->irtow[i].CAR_PARK_NO;
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkArea = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkBlock = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			tempTowData.strCarParkLot = sCarNo;
			tempTowData.strTCReportNo  = pObstacle->irtow[i].TC_REPORT_NO;

			TableTowData.Add(tempTowData);

		}

	}

	// Unattneded vehicle.
	if (pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
	{
		int nTowSize = pUnattended->irtow.GetSize();


		for (int i=0;i<nTowSize; i++)
		{
			notify_date = pUnattended->irtow[i].NOTIFY_DATE;
			arrive_date = pUnattended->irtow[i].ARRI_DATE;
			depart_date = pUnattended->irtow[i].DEPART_DATE;
			sID.Format("%d",i+1);
			sTowingDesc = GetTowingTypeDesc(pUnattended->irtow[i].TOWING_VEH_CAT);
			sTowedDesc  = GetTowedTypeDesc(pUnattended->irtow[i].TOWED_VEH_CAT);
			sStatusDesc = GetStatusTypeDesc(pUnattended->irtow[i].TOWING_TYPE);

			if (notify_date >0)
				sNotify = CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
			else
				sNotify = _T("");
			if (arrive_date >0)
				sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
			else
				sArrive = _T("");
			if (depart_date > 0)
				sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
			else
				sDepart = _T("");

			m_TowList.InsertItem(i, sID,
					pUnattended->irtow[i].TOWED_VEH_NO,
					sTowedDesc,
					sStatusDesc,
					pUnattended->irtow[i].TOWING_VEH_NO,
					sTowingDesc,
					pUnattended->irtow[i].TOWING_COMPANY,
					sNotify,
					sArrive,
					sDepart
					);

			tempTowData.Tow_Notification_Time = notify_date.GetTime();
			tempTowData.Tow_Arrival_Time = arrive_date.GetTime();
			tempTowData.Tow_Departure_Time = depart_date.GetTime();
			tempTowData.strTowVehType = sTowingDesc;
			tempTowData.strTowVehNo = pUnattended->irtow[i].TOWING_VEH_NO;
			tempTowData.strStatus = sStatusDesc;
			tempTowData.strCompanyName = pUnattended->irtow[i].TOWING_COMPANY;
			tempTowData.strIncidentVehNo = pUnattended->irtow[i].TOWED_VEH_NO;
			tempTowData.strIncidentVehType = sTowedDesc;
			tempTowData.strPersonInCharge = pUnattended->irtow[i].OFFICER_NAME;
			sCarNo = pUnattended->irtow[i].CAR_PARK_NO;
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkArea = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkBlock = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			tempTowData.strCarParkLot = sCarNo;
			tempTowData.strTCReportNo  = pUnattended->irtow[i].TC_REPORT_NO;

			TableTowData.Add(tempTowData);

		}

	}

	// Miscellaneous
	if (pMisc = dynamic_cast<CIRDataMiscellaneous*>(pIrIncident))
	{
		int nTowSize = pMisc->irtow.GetSize();


		for (int i=0;i<nTowSize; i++)
		{
			notify_date = pMisc->irtow[i].NOTIFY_DATE;
			arrive_date = pMisc->irtow[i].ARRI_DATE;
			depart_date = pMisc->irtow[i].DEPART_DATE;
			sID.Format("%d",i+1);
			sTowingDesc = GetTowingTypeDesc(pMisc->irtow[i].TOWING_VEH_CAT);
			sTowedDesc  = GetTowedTypeDesc(pMisc->irtow[i].TOWED_VEH_CAT);
			sStatusDesc = GetStatusTypeDesc(pMisc->irtow[i].TOWING_TYPE);

			if (notify_date >0)
				sNotify =CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
			else
				sNotify = _T("");
			if (arrive_date >0)
				sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
			else
				sArrive = _T("");
			if (depart_date > 0)
				sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
			else
				sDepart = _T("");

			m_TowList.InsertItem(i, sID,
					pMisc->irtow[i].TOWED_VEH_NO,
					sTowedDesc,
					sStatusDesc,
					pMisc->irtow[i].TOWING_VEH_NO,
					sTowingDesc,
					pMisc->irtow[i].TOWING_COMPANY,
					sNotify,
					sArrive,
					sDepart
					);

			tempTowData.Tow_Notification_Time = notify_date.GetTime();
			tempTowData.Tow_Arrival_Time = arrive_date.GetTime();
			tempTowData.Tow_Departure_Time = depart_date.GetTime();
			tempTowData.strTowVehType = sTowingDesc;
			tempTowData.strTowVehNo = pMisc->irtow[i].TOWING_VEH_NO;
			tempTowData.strStatus = sStatusDesc;
			tempTowData.strCompanyName = pMisc->irtow[i].TOWING_COMPANY;
			tempTowData.strIncidentVehNo = pMisc->irtow[i].TOWED_VEH_NO;
			tempTowData.strIncidentVehType = sTowedDesc;
			tempTowData.strPersonInCharge = pMisc->irtow[i].OFFICER_NAME;
			sCarNo = pMisc->irtow[i].CAR_PARK_NO;
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkArea = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkBlock = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			tempTowData.strCarParkLot = sCarNo;
			tempTowData.strTCReportNo  = pMisc->irtow[i].TC_REPORT_NO;

			TableTowData.Add(tempTowData);

		}

	}

	// Roadworks
	if (pRoadwork = dynamic_cast<CIRDataRoadWork*>(pIrIncident))
	{
		int nTowSize = pRoadwork->irtow.GetSize();


		for (int i=0;i<nTowSize; i++)
		{
			notify_date = pRoadwork->irtow[i].NOTIFY_DATE;
			arrive_date = pRoadwork->irtow[i].ARRI_DATE;
			depart_date = pRoadwork->irtow[i].DEPART_DATE;
			sID.Format("%d",i+1);
			sTowingDesc = GetTowingTypeDesc(pRoadwork->irtow[i].TOWING_VEH_CAT);
			sTowedDesc  = GetTowedTypeDesc(pRoadwork->irtow[i].TOWED_VEH_CAT);
			sStatusDesc = GetStatusTypeDesc(pRoadwork->irtow[i].TOWING_TYPE);

			if (notify_date >0)
				sNotify = CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
			else
				sNotify = _T("");
			if (arrive_date >0)
				sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
			else
				sArrive = _T("");
			if (depart_date > 0)
				sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
			else
				sDepart = _T("");

			m_TowList.InsertItem(i, sID,
					pRoadwork->irtow[i].TOWED_VEH_NO,
					sTowedDesc,
					sStatusDesc,
					pRoadwork->irtow[i].TOWING_VEH_NO,
					sTowingDesc,
					pRoadwork->irtow[i].TOWING_COMPANY,
					sNotify,
					sArrive,
					sDepart
					);

			tempTowData.Tow_Notification_Time = notify_date.GetTime();
			tempTowData.Tow_Arrival_Time = arrive_date.GetTime();
			tempTowData.Tow_Departure_Time = depart_date.GetTime();
			tempTowData.strTowVehType = sTowingDesc;
			tempTowData.strTowVehNo = pRoadwork->irtow[i].TOWING_VEH_NO;
			tempTowData.strStatus = sStatusDesc;
			tempTowData.strCompanyName = pRoadwork->irtow[i].TOWING_COMPANY;
			tempTowData.strIncidentVehNo = pRoadwork->irtow[i].TOWED_VEH_NO;
			tempTowData.strIncidentVehType = sTowedDesc;
			tempTowData.strPersonInCharge = pRoadwork->irtow[i].OFFICER_NAME;
			sCarNo = pRoadwork->irtow[i].CAR_PARK_NO;
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkArea = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			nPos = sCarNo.Find(",");
			tempTowData.strCarParkBlock = sCarNo.Left(nPos);
			sCarNo = sCarNo.Right(sCarNo.GetLength() -nPos -1);
			tempTowData.strCarParkLot = sCarNo;
			tempTowData.strTCReportNo  = pRoadwork->irtow[i].TC_REPORT_NO;

			TableTowData.Add(tempTowData);

		}

	}


}
void CEls2Dlg::InsertPartnerRecord(CIRDataBase *pIrIncident)
{

	CTime notify_date, arrive_date, depart_date;
	CString sNotify, sArrive, sDepart, sTypeDesc;
	int nPartnerSize = pIrIncident->Partner.GetSize();
	CString sID, sType;
	CPartnerDlg::PartnerData tempPartner;
	//	TablePartnerData.SetSize(nPartnerSize);
	for (int i=0; i<nPartnerSize;i++)
	{
		sID.Format("%d", i+1);
		//	sIR_ID.Format("%d", pIrIncident->Partner[i].IR_ID);
		sType.Format("%d", pIrIncident->Partner[i].TYPE);

		notify_date = pIrIncident->Partner[i].NOTIFY_DATE;
		arrive_date = pIrIncident->Partner[i].ARRI_DATE;
		depart_date = pIrIncident->Partner[i].DEPART_DATE;
		if (notify_date >0)
			sNotify = CMappingBuffer::ConvertTimeToString(notify_date.GetTime());
		else
			sNotify = _T("");
		if (arrive_date >0)
			sArrive = CMappingBuffer::ConvertTimeToString(arrive_date.GetTime());
		else
			sArrive = _T("");
		if (depart_date > 0)
			sDepart = CMappingBuffer::ConvertTimeToString(depart_date.GetTime());
		else
			sDepart = _T("");

		sTypeDesc = GetPartnerTypeDesc(pIrIncident->Partner[i].TYPE);

		m_PartnerList.InsertItem(i, sID, sTypeDesc, pIrIncident->Partner[i].VEH_NUM, \
				pIrIncident->Partner[i].OFFICER_NAME,
				sNotify, 
				sArrive,
				sDepart
				);


		tempPartner.strPartnerType = sTypeDesc;
		tempPartner.strVehNo = pIrIncident->Partner[i].VEH_NUM;
		tempPartner.strPersonInCharge = pIrIncident->Partner[i].OFFICER_NAME;
		tempPartner.Partner_Notification_Time = notify_date.GetTime();
		tempPartner.Partner_Arrival_Time = arrive_date.GetTime();
		tempPartner.Partner_Departure_Time = depart_date.GetTime();

		TablePartnerData.Add(tempPartner);


	}


}

CString CEls2Dlg::GetPartnerTypeDesc(unsigned short partner_type_id)
{
	CString  sIRTypeDesc;
	for (int i=0; i<(((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer.GetSize());i++)
	{
		if (((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer[i].PARTNER_TYPE_ID == partner_type_id)
		{
			sIRTypeDesc = ((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer[i].PARTNER_TYPE_DESC;
			break;
		}
	}

	return sIRTypeDesc;
}

/* ver 6.34 - bug fixed - assign default value */
unsigned short CEls2Dlg::GetPartnerTypeID(CString sDesc)
{
	unsigned short nID = ((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer[0].PARTNER_TYPE_ID;

	for (int i=0; i<(((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer.GetSize());i++)
	{
		if (((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer[i].PARTNER_TYPE_DESC == sDesc)
		{
			nID = ((CIWApp*)AfxGetApp())->pIRHandling->IrPartnerTypeBuffer[i].PARTNER_TYPE_ID;
			break;
		}
	}

	return nID;
}

CString CEls2Dlg::GetTowingTypeDesc(unsigned short towing_type_id)
{
	CString  sTowingTypeDesc;
	for (int i=0; i<(((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer.GetSize());i++)
	{
		if (((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].TOW_FLAG == 3)
		{
			if (((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].VEH_CATE_ID == towing_type_id)
			{
				//WangDa modified to fix bug
				if (towing_type_id != 7){
					//	sTowingTypeDesc = ((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].VEH_CATE_DESC;
					sTowingTypeDesc.Format("C%d",((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].VEH_CATE_ID);
				}
				else{
					sTowingTypeDesc = _T("");
				}

				break;
			}
		}
	}

	return sTowingTypeDesc;
}

CString CEls2Dlg::GetTowedTypeDesc(unsigned short towed_type_id)
{
	CString  sTowedTypeDesc;
	for (int i=0; i<(((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer.GetSize());i++)
	{
		if (((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].VEH_CATE_ID == towed_type_id)
		{
			sTowedTypeDesc = ((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].VEH_CATE_DESC;
			break;
		}
	}

	return sTowedTypeDesc;
}

CString CEls2Dlg::GetStatusTypeDesc(unsigned short status_type_id)
{
	CString  sStatusTypeDesc;
	for (int i=0; i<(((CIWApp*)AfxGetApp())->pIRHandling->IrTowingTypeBuffer.GetSize());i++)
	{
		if (((CIWApp*)AfxGetApp())->pIRHandling->IrTowingTypeBuffer[i].TOWING_TYPE_ID == status_type_id)
		{
			sStatusTypeDesc = ((CIWApp*)AfxGetApp())->pIRHandling->IrTowingTypeBuffer[i].TOWING_TYPE_DESC;
			break;
		}
	}
	return sStatusTypeDesc;

}

void CEls2Dlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_PARTNER_ADD)->EnableWindow(flag);
	GetDlgItem(IDC_PARTNER_EDIT)->EnableWindow(flag);
	GetDlgItem(IDC_PARTNER_DEL)->EnableWindow(flag);


	GetDlgItem(IDC_TOW_ADD)->EnableWindow(flag);
	GetDlgItem(IDC_TOW_EDIT)->EnableWindow(flag);
	GetDlgItem(IDC_TOW_DEL)->EnableWindow(flag);
}

void CEls2Dlg::DisablePartnerField()
{

	bPartnerField = false;
}

void CEls2Dlg::DisableTowField()
{
	bTowField = false;
}


bool CEls2Dlg::GetTowField()
{

	return bTowField;
}

bool CEls2Dlg::GetPartnerField()
{
	return bPartnerField;
}

//added by XS

void CEls2Dlg::CreateContent(CDC *pDC, int YCoor){

	YCoor = CreatePartnerContent(pDC, YCoor);
	CreateTowContent(pDC, YCoor);
}

int CEls2Dlg::CreatePartnerContent(CDC *pDC, int YCoor){

	int i ;
	int index = TablePartnerData.GetSize();

	//YCoor -= 4 * NEXTLINE; /* ver 6.33 - IR Printing */


	/* ver 6.33 - IR Printing */
	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));       
	lf2.lfHeight = 40; 
	strcpy(lf2.lfFaceName, "Arial");       
	VERIFY(NormalFont.CreateFontIndirect(&lf2)); 

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));       
	lf8.lfHeight = 40; 
	lf8.lfWeight = FW_BOLD; 
	strcpy(lf8.lfFaceName, "Arial");       
	VERIFY(TitleFont.CreateFontIndirect(&lf8)); 

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);
	/****************************************/


	pDC->TextOut(XSTART, YCoor, "Partner Description");
	YCoor -= NEXTLINE;

	pDC->SelectObject(&NormalFont); /* ver 6.33 - IR Printing */

	for(i = 0; i < index; i++){	

		YCoor -= NEXTLINE;	
		pDC->TextOut(XSTART, YCoor, "Partner Type");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TablePartnerData[i].strPartnerType);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Notification Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TablePartnerData[i].Partner_Notification_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Arrival Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TablePartnerData[i].Partner_Arrival_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Departure Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TablePartnerData[i].Partner_Departure_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Vehicle No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TablePartnerData[i].strVehNo);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Person In Charge");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TablePartnerData[i].strPersonInCharge);

		/* ver 6.33 - IR Printing */
		YCoor -= NEXTLINE; 
		//YCoor -= 2 * NEXTLINE;
		/* ********************** */
	}

	return YCoor;
}

int CEls2Dlg::CreateTowContent(CDC *pDC, int YCoor){


	int i ;
	int index = TableTowData.GetSize();

	/* ver 6.33 - IR Printing */

	//if(TablePartnerData.GetSize() >  0)
	//	YCoor -= 2 * NEXTLINE;	
	//else
	//	YCoor -= 4 * NEXTLINE;

	if(TablePartnerData.GetSize() >  0)
		YCoor -=  NEXTLINE;	
	else
		YCoor -= 2 * NEXTLINE;


	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));       
	lf2.lfHeight = 40; 
	strcpy(lf2.lfFaceName, "Arial");       
	VERIFY(NormalFont.CreateFontIndirect(&lf2)); 

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));       
	lf8.lfHeight = 40; 
	lf8.lfWeight = FW_BOLD; 
	strcpy(lf8.lfFaceName, "Arial");       
	VERIFY(TitleFont.CreateFontIndirect(&lf8)); 

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	/**********************************/

	pDC->TextOut(XSTART, YCoor, "Vehicles Involved Details");
	YCoor -= NEXTLINE;

	pDC->SelectObject(&NormalFont); /* ver 6.33 - IR Printing */
	if(index > 3) index = 3; /* ver 6.33 - IR Printing */



	for(i = 0; i < index; i++){	

		//YCoor -= NEXTLINE;  /* ver 6.33 - IR Printing */
		pDC->TextOut(XSTART, YCoor, "Status");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strStatus);

		//YCoor -= NEXTLINE;
		//pDC->TextOut(XSTART, YCoor, "Incident Vehicle Information");		

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Vehicle No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strIncidentVehNo);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Vehicle Cat/Type");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strIncidentVehType);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Car Park Information"); 

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Area");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCarParkArea);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Block");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCarParkBlock);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Lot");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCarParkLot);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Towing Vehicle Information");

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Tow Vehicle No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strTowVehNo);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Tow Vehicle Type");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strTowVehType);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Company Name");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCompanyName);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Person In Charge");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strPersonInCharge);	

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Notification Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Notification_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Arrival Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Arrival_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Departure Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Departure_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "TC Report No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strTCReportNo);

		YCoor -= 2 * NEXTLINE;
	}

	return YCoor;
}


/*ver 6.33 - IR Printing : when Tow Veh data >3*/
int CEls2Dlg::CreateTowContent_Ext(CDC *pDC, int YCoor){


	int i ;
	int index = TableTowData.GetSize();


	if(TablePartnerData.GetSize() >  0)
		YCoor -=  NEXTLINE;	
	else
		YCoor -= 2 * NEXTLINE;


	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));       
	lf2.lfHeight = 40; 
	strcpy(lf2.lfFaceName, "Arial");       
	VERIFY(NormalFont.CreateFontIndirect(&lf2)); 

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));       
	lf8.lfHeight = 40; 
	lf8.lfWeight = FW_BOLD; 
	strcpy(lf8.lfFaceName, "Arial");       
	VERIFY(TitleFont.CreateFontIndirect(&lf8)); 

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	/**********************************/

	pDC->TextOut(XSTART, YCoor, "Vehicles Involved Details");
	YCoor -= NEXTLINE;

	pDC->SelectObject(&NormalFont); /* ver 6.33 - IR Printing */

	for(i = 3; i < index; i++){	

		//YCoor -= NEXTLINE;  /* ver 6.33 - IR Printing */
		pDC->TextOut(XSTART, YCoor, "Status");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strStatus);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Incident Vehicle Information");		

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Vehicle No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strIncidentVehNo);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Vehicle Cat/Type");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strIncidentVehType);

		//YCoor -= NEXTLINE;
		//pDC->TextOut(XSTART, YCoor, "Car Park Information"); /* ver 6.33 - IR Printing */

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Area");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCarParkArea);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Block");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCarParkBlock);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Lot");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCarParkLot);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Towing Vehicle Information");

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Tow Vehicle No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strTowVehNo);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Tow Vehicle Type");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strTowVehType);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Company Name");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strCompanyName);

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Person In Charge");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strPersonInCharge);	

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Notification Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Notification_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Arrival Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Arrival_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Departure Time");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				CMappingBuffer::ConvertTimeToString(TableTowData[i].Tow_Departure_Time));

		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "TC Report No.");
		pDC->TextOut(XEVENT1COL, YCoor, ": " +
				TableTowData[i].strTCReportNo);

		YCoor -= 2 * NEXTLINE;
	}

	return YCoor;
}
