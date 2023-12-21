// NoRTStatusView.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "NoRTStatusView.h"
#include "MainFrm.h"

#include "SvrConnectedSock.h"
#include "MessagingSvcDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

enum LIST_POS
{
    CTRL_TIME_POS = 0,
    CTRL_TYPE_POS,
    EQT_ID_POS,
	ZONE_POS,
	IW_ID_POS,
	CTRL_VALUE_POS,
	CTRL_CODE_POS,
	RT_CODE_POS
};

/*ver 6.37 - new class */
/////////////////////////////////////////////////////////////////////////////
// CNoRTStatusView
IMPLEMENT_DYNCREATE(CNoRTStatusView, CResizableFormView)

CNoRTStatusView::CNoRTStatusView()
	: CResizableFormView(CNoRTStatusView::IDD)
{
	//{{AFX_DATA_INIT(CNoRTStatusView)
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
    pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CNoRTStatusView::~CNoRTStatusView()
{
	noRTAttrData.RemoveAll();
}

void CNoRTStatusView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CNoRTStatusView)
	DDX_Control(pDX, IDC_NO_RT_LIST, m_NoRTList);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CNoRTStatusView, CResizableFormView)
	//{{AFX_MSG_MAP(CNoRTStatusView)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_BUTTON_NORT_ACK, OnButtonNoRTAck)
	ON_BN_CLICKED(IDC_BUTTON_NORT_VIEWGIS, OnButtonNoRTViewGIS)
	ON_BN_CLICKED(IDC_BUTTON_NORT_REFRESH, OnButtonNoRTRefresh)
	ON_NOTIFY(NM_DBLCLK, IDC_NO_RT_LIST, OnDblclkNoRtList)
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CNoRTStatusView diagnostics

#ifdef _DEBUG
void CNoRTStatusView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CNoRTStatusView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CNoRTStatusView message handlers

void CNoRTStatusView::OnInitialUpdate()
{
	////////////////////////////////////////////
    AddResizedControl(IDC_NO_RT_LIST, TOP_LEFT, BOTTOM_RIGHT);
	AddResizedControl(IDC_STATIC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);
	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

    AddResizedControl(IDC_BUTTON_NORT_ACK , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_NORT_VIEWGIS , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_NORT_REFRESH, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);
	//////////////////////////////////////////////////////////////////////

	CResizableFormView::OnInitialUpdate();

	GetParentFrame()->RecalcLayout();
    ResizeParentToFit();
	AnchorControls();


	/*
	RECT rc;

	rc.top=0;
	rc.bottom=442+18;
	rc.left=640;
	rc.right=640;

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
*/

	pParentFrame->SetWindowText("EMAS Equipment No Attribute List");

	// set the initial filter value.
	m_Filter.InitFilter();

	pFrame->m_pOPEStatusViewNoRT= pParentFrame;

	InitList();

	m_NoRTList.SetRedraw(FALSE);

	GetCurrentNoAttrList();

	m_NoRTList.SetRedraw(TRUE);
}

int CNoRTStatusView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CNoRTStatusView::OnDestroy()
{
	CResizableFormView::OnDestroy();

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	pFrame->m_pOPEStatusViewNoRT = NULL;
}

void CNoRTStatusView::InitList()
{
	CReportCtrl *pList=&m_NoRTList;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(("Command Send Time,150; Equipment Type,120; Equipment ID,120; Zone,100; IW ID,50;  Message Send,300; Control Code,20; RT Code,20 "));

    pList->HideHeaderColumn("Control Code", TRUE);
	pList->HideHeaderColumn("RT Code", TRUE);
}

void CNoRTStatusView::OnButtonNoRTAck()
{
	//GisTriggerEquipControl
	CReportCtrl *pList=&m_NoRTList;
	CString sEqtID, sEqtType,sCtrlCode, sCtrlValue,strCombined;

	int nSel = pList->GetFirstSelectedItem();
	if (nSel < 0)
	{
		return;
	}
	sEqtID = pList->GetItemText(nSel, EQT_ID_POS);
	sCtrlCode = pList->GetItemText(nSel, CTRL_CODE_POS);
	sCtrlValue = pList->GetItemText(nSel, CTRL_VALUE_POS);
	int len = sEqtID.GetLength();
	sEqtType = sEqtID.Right(len - 2);
	sEqtType = sEqtType.Left(3);
	sEqtType.MakeUpper();

	//////////////////display popup message///////////////////////
	IWErrorMsgDlg	PromptMsgDlg;
	PromptMsgDlg.nType = 4;
	PromptMsgDlg.m_sTitle.Format("Alert");

	PromptMsgDlg.m_sMsg.Format("Do you want to re-send \"%s\" control?", sEqtID);

  strCombined = sEqtType + "|" + sEqtID + "|" + sCtrlCode + sCtrlValue;

	if (PromptMsgDlg.DoModal() == IDYES) {
		pFrame->ReSendEquipControl(sEqtID,sEqtType,strCombined);
	}

	//remove item from list
    CCorbaIwClient *pCorbaClient;
	BOOL bResult(FALSE);
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	//CString attrCode = pList->GetItemText(nSel, RT_CODE_POS);
	//attrCode = attrCode.Left(3);

	//version 6.39 change to ctrl_code
    CString ctrlCode = pList->GetItemText(nSel, CTRL_CODE_POS);
	bResult = pCorbaClient->EMASNoRTAck(sEqtID,ctrlCode);
	//bResult = pCorbaClient->EMASNoRTAck(sEqtID,attrCode);

	UpdateCount();
	UpdateData(FALSE);
}

void CNoRTStatusView::OnButtonNoRTViewGIS()
{
	bool bFound(false);
	CReportCtrl *pList=&m_NoRTList;
	GisProtocol::SendGisTAlarmPos stSendGisTAPos;
	//int i(-1);
	int nSel = pList->GetFirstSelectedItem();
	if (nSel < 0)
	{
		return;
	}

	CString sEqtID = pList->GetItemText(nSel, EQT_ID_POS);

	if (sEqtID.GetLength() > 0)
	{
		stSendGisTAPos.sEqtID = sEqtID;

		if ( pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS", stSendGisTAPos);
	}
}

void CNoRTStatusView::OnButtonNoRTRefresh()
{
	GetCurrentNoAttrList();
}

void CNoRTStatusView::GetCurrentNoAttrList()
{
  	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	BOOL bResult(FALSE);

	if (pFrame == NULL)
		return;

	CNoRTStatusView* view =
		(CNoRTStatusView*)((pFrame->m_pOPEStatusViewNoRT)->GetActiveView());

	if (view == NULL)
		return;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	noRTAttrData.RemoveAll();
	m_NoRTList.DeleteAllItems();

	itransport::EMAS_NoRT_StructSeq_var  seqvar;

	try {
		bResult = pCorbaClient->GetEMASNoRTStatus(seqvar.out());

		if (bResult)
		{
			itransport::EMAS_NoRT_Struct temp;

			for (::CORBA::ULong i=0; i<seqvar->length(); i++)
			{
				temp.eqt_id = seqvar[i].eqt_id;
				temp.attr_code = seqvar[i].attr_code;
				temp.iw_id = seqvar[i].iw_id;
				temp.ctrl_code = seqvar[i].ctrl_code;
				temp.ctrl_value = seqvar[i].ctrl_value;
				temp.zone_id = seqvar[i].zone_id;
				temp.ack_time = seqvar[i].ack_time;

				noRTAttrData.Add(temp);
				FilterListItem(temp);
			}// end for
		}//end if

		UpdateCount();
	}

	catch(...)
	{
		log.InsertExceptionError(_T(""), "Failed in loading EMAS No RT Attribute buffer.");
	}
}

void CNoRTStatusView::InsertRecord(itransport::EMAS_NoRT_Struct _struct)
{
	CReportCtrl *pList = &m_NoRTList;
	CString sEqt_code = _struct.eqt_id;
	CString sAttr_code = _struct.attr_code;
	CString sCrtl_code = _struct.ctrl_code;
	CString sCrtl_value = _struct.ctrl_value;

	CString sIW_id = _struct.iw_id;

	CString sZone = CMappingBuffer::GetZoneDesc( _struct.zone_id);

	//get eqt type
	CString sEqtType;
	int len = sEqt_code.GetLength();
	sEqtType = sEqt_code.Right(len - 2);
	sEqtType = sEqtType.Left(3);
	////////////////////////

	//get desc
	CString type_display = GetCodeDescription(sEqtType);

	pList->InsertItem(0,
		     RGB(0,0,0),
            CMappingBuffer::ConvertTimeToString(_struct.ack_time/1000),
			type_display,
			sEqt_code,
			sZone,
			sIW_id,
		    sCrtl_value,
			sCrtl_code,
			sAttr_code
			);
	UpdateData(FALSE);
}

void CNoRTStatusView::UpdateCount()
{
	CString str;
	int nRec = m_NoRTList.GetItemCount();
	str.Format("%d", nRec);
	GetDlgItem(IDC_COUNT)->SetWindowText(str);
}

CString CNoRTStatusView::GetCodeDescription(CString sTemp)
{
	if (sTemp.CompareNoCase("VMS") == 0)
		return _T("TID") ;
	else if (sTemp.CompareNoCase("ASI") == 0)
		return _T("TSD");
	else {
		sTemp.MakeUpper() ;

		return sTemp;
	}
}

void CNoRTStatusView::OnDblclkNoRtList(NMHDR* pNMHDR, LRESULT* pResult)
{

	CReportCtrl *pList=&m_NoRTList;
	CString sEqtID, sEqtType,sCtrlCode, sCtrlValue,strCombined;

	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return ;
	}

	sEqtID = pList->GetItemText(nSel, EQT_ID_POS);
	sCtrlCode = pList->GetItemText(nSel, CTRL_CODE_POS);
	sCtrlValue = pList->GetItemText(nSel, CTRL_VALUE_POS);
	int len = sEqtID.GetLength();
	sEqtType = sEqtID.Right(len - 2);
	sEqtType = sEqtType.Left(3);
	sEqtType.MakeUpper();

    strCombined = sEqtType + "|" + sEqtID + "|" + sCtrlCode + sCtrlValue;

	pFrame->ReSendEquipControl(sEqtID,sEqtType,strCombined);

	////////////////////////////////////////////////////
	*pResult = 0;
}

void CNoRTStatusView::OnFilter()
{
	CString sHeadInfo=m_NoRTList.GetColumnInfo();
	CString strType, strID, strState, strPlan, strZone;
	int nArrayCount = noRTAttrData.GetSize();

	int nCount(0);
	int nZone(-1);

	if (m_Filter.DoModal() == IDOK)
	{
		nCount = 0;
		m_NoRTList.SetRedraw(FALSE);
		m_NoRTList.DeleteAllItems();

		for (int i=0; i<nArrayCount; i++)
		{
			if (FilterListItem(noRTAttrData[i]) == true)
				nCount++;
		}

		m_NoRTList.SetRedraw(TRUE);

		UpdateCount();

    	UpdateData(FALSE);
	}
}

bool CNoRTStatusView::FilterListItem(itransport::EMAS_NoRT_Struct _struct)
{
	bool bRes(false);
	bool bType(false), bZone(false);

	/* Set eqpt type Filtering */
	bType = SetEqptTypeFiltering(_struct);

	/* Set Zone Filtering */
	bZone = SetZoneFiltering(_struct);

	if ((bType == true) && (bZone == true))
	{
		InsertRecord(_struct);
		bRes = true;
	}

	return bRes;
}

bool CNoRTStatusView::SetEqptTypeFiltering(itransport::EMAS_NoRT_Struct _struct)
{
	CString sAttr_code = _struct.attr_code;
	CString sEqt_code = _struct.eqt_id;

	//get eqt type
	CString sEqtType;
	int len = sEqt_code.GetLength();
	sEqtType = sEqt_code.Right(len - 2);
	sEqtType = sEqtType.Left(3);

	CString strType =  GetCodeDescription(sEqtType);

	bool bRes(false);
	bRes = m_Filter.SetEqptTypeFitler(strType);

	return bRes;
}

bool CNoRTStatusView::SetZoneFiltering(itransport::EMAS_NoRT_Struct _struct)
{
	bool bRes(false);
	int ZoneID;

	ZoneID = _struct.zone_id ;

	bRes = m_Filter.SetZoneFilter(ZoneID);

	return bRes;
}
