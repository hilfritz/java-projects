/********************************************************************
created:	2003/10/28
created:	28:10:2003   18:22
filename: 	C:\IW\TechAlarmView.cpp
file path:	C:\IW
file base:	TechAlarmView
file ext:	cpp
Company:    CET Technologies Pte Ltd
author:		ZhouLiang
modified:   Yinghe
Modified by  Yang xiaobo 2005 -2006
Modified by	 WangDa(Steria Asia Pte Ltd) --- For WVT version
purpose:
 *********************************************************************/

#include "stdafx.h"
#include "afxtempl.h"
#include "IW.h"
#include "TechAlarmView.h"
#include "TechAlarmCfgDlg.h"
#include "TrafficAlertCfgDlg.h"
#include "MainFrm.h"
#include "FaxTemplateForm.h"
#include "TechnicalAlarmHandling.h"
#include "SvrConnectedSock.h"
#include "MessagingSvcDlg.h"
#include "TechAlarmShareData.h"
#include "EquipIdParser.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define T_COLUMN_TECH_ALARM_ID   2

enum FilterType
{
	ALL,
	EMAS,
	EA,
	GLIDE,
	RIMS,
	CI,
	NOSOURCE
};

enum LIST_POS
{
	START_TIME_POS = 0,
	END_TIME_POS,
	ALARM_ID_POS,
	DESCRIPTION_POS,
	SOURCE_POS,
	ZONE_POS,
	STATUS_POS,
	FLAG_POS,
	DUP_POS,
	TH_POS
};

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmView

IMPLEMENT_DYNCREATE(CTechAlarmView, CResizableFormView)

CTechAlarmView::CTechAlarmView()
: CResizableFormView(CTechAlarmView::IDD)//	: CResizableFormView(CTechAlarmView::IDD)
{
	//{{AFX_DATA_INIT(CTechAlarmView)
	m_sCount = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp*) AfxGetApp();
	pFrame = (CMainFrame *)(pApp->m_pMainWnd);
}

CTechAlarmView::~CTechAlarmView()
{
}

void CTechAlarmView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTechAlarmView)
	DDX_Control(pDX, IDC_FALSE_ALARM, m_techAlarmFalseBtn);
	DDX_Control(pDX, IDC_CLEAR, m_techAlarmClearBtn);
	DDX_Control(pDX, IDC_FILTER, m_BtnFilter);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_ACK, m_techAlarmAckBtn);
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_TechAlarmList);
	DDX_Text(pDX, IDC_COUNT, m_sCount);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTechAlarmView, CResizableFormView)
	//{{AFX_MSG_MAP(CTechAlarmView)
	ON_WM_CREATE()
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_NOTIFY(NM_RCLICK, IDC_TECH_ALARM_LIST, OnRclickTechAlarmList)
	ON_NOTIFY(NM_DBLCLK, IDC_TECH_ALARM_LIST, OnDblclkTechAlarmList)
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_ACK, OnAlarmAcknowledge)
	ON_NOTIFY(NM_CLICK, IDC_TECH_ALARM_LIST, OnClickTechAlarmList)
	ON_BN_CLICKED(IDC_CLEAR, OnClrTechAlarm)
	//	ON_COMMAND(ID_TECHALARM_SENDTOTSM, OnTechalarmSendtotsm)
	ON_COMMAND(ID_TECHALARM_FAX, OnTechalarmFax)
	ON_BN_CLICKED(IDC_FALSE_ALARM, OnFalseAlarm)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_COMMAND(ID_TECHALARM_PAGE, OnTechalarmPage)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	ON_COMMAND(ID_CONTEXT_HELP, OnContextHelp)

	ON_BN_CLICKED(IDC_REMOVE_SENDING, OnRemoveSending)
	ON_COMMAND(ID_TECHALARM_SENDTO_UMH, OnTechalarmSendtoUMH)
	ON_UPDATE_COMMAND_UI(ID_TECHALARM_SENDTO_UMH, OnUpdateTechalarmSendtoUMH)

	//}}AFX_MSG_MAP

END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CTechAlarmView diagnostics

#ifdef _DEBUG
void CTechAlarmView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CTechAlarmView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmView message handlers

void CTechAlarmView::OnInitialUpdate()
{
	AddResizedControl(IDC_TECH_ALARM_LIST, TOP_LEFT,    BOTTOM_RIGHT);
	AddResizedControl(IDC_GROUP_BOX,       BOTTOM_LEFT, BOTTOM_RIGHT);
	AddResizedControl(IDC_VIEW_GIS,        BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_STATIC,          BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT,           BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_ACK,             BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_FALSE_ALARM,     BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_CLEAR,           BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_REMOVE_SENDING,  BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_FILTER,          BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

	ResizeParentToFit();
	AnchorControls();

	pParentFrame->SetWindowPos(NULL, RightTop.left, RightTop.top, RightTop.right, RightTop.bottom, SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Technical Alarm List");

	pFrame->m_pTechAlarmView=pParentFrame;
	InitList();

	m_Filter.Initialize();
	cur_filter.SetParent(this);

	m_TechAlarmList.SetRedraw(FALSE);

	pApp->pTechAlarmHandling->GetCurrentTechnicalAlarm();

	m_TechAlarmList.SetRedraw(TRUE);

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

int CTechAlarmView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CTechAlarmView::OnFilter()
{
	CTechAlarmCfgDlg techAlarmCfgDlg;
	CString sHeader, sEqType;

	techAlarmCfgDlg.SetParent(this);
	techAlarmCfgDlg.SetFilter(m_Filter);

	if (techAlarmCfgDlg.DoModal() == IDOK)
	{
		m_Filter = techAlarmCfgDlg.GetFilter();
		OnFilterTechAlarm();
	}
}

void CTechAlarmView::OnFilterTechAlarm()
{
	CReportCtrl *pList = &m_TechAlarmList;
	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();

	FilterEMASBuffer();
	FilterEABuffer();
	FilterItptBuffer();
	FilterGLIDEBuffer();
	FilterTTDBuffer();

	FilterJEYEBuffer();
	FilterERSBuffer();
	FilterSTBuffer();

	pList->SetRedraw(TRUE);

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

/*
   Yang xiaobo April 2006
   "TH" New Call in TTD Threshold indentifying column (hide);
   */
void CTechAlarmView::InitList()
{
	CReportCtrl *pList=&m_TechAlarmList;
	pList->SetGridLines(TRUE);

	pList->SetHeadings(("Start Time, 90;   End Time, 90;   Alarm ID, 90;   Description, 140;   Source, 60; Zone, 70; Status, 80; Flag, 30; Dup, 10; TH, 10"));
	GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);

	pList->HideHeaderColumn("TH", TRUE);  // hide the Call in TTD Threshold indentifying column;

	pList->HideHeaderColumn("Segment_ID", TRUE);
	m_techAlarmAckBtn.EnableWindow(FALSE);
	m_ViewGIS.EnableWindow(FALSE);
	m_techAlarmFalseBtn.EnableWindow(FALSE);
	m_techAlarmClearBtn.EnableWindow(FALSE);
}

void CTechAlarmView::OnRclickTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList=&m_TechAlarmList;

	CPoint ptCursor;
	GetCursorPos(&ptCursor);
	CMenu oPupUpMenu;
	bool bCondition(false);

	oPupUpMenu.LoadMenu(IDR_TECH_ALARM_LIST_POPUP);
	oPupUpMenu.EnableMenuItem(ID_TECHALARM_SENDTO_UMH, MF_GRAYED);
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
		return;

	// check whether disable or enable UMH menu
	bCondition = CheckSentToUMHMenu(nSel);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if (bCondition)
			{
				oPupUpMenu.EnableMenuItem(ID_TECHALARM_SENDTO_UMH, MF_ENABLED);
			}
			break;
		case FALLBACK_MODE:
			oPupUpMenu.EnableMenuItem(ID_TECHALARM_SENDTO_UMH, MF_DISABLED);
			// fallback mode, this function has been grayed out
			oPupUpMenu.EnableMenuItem(ID_TECHALARM_SENDTO_UMH, MF_GRAYED);
			break;
	}

	int nCount = 0;
	nCount = pList->GetSelectedCount();
	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

	// if operator is not zone valid, or multiple select equipments
	if ( (IsZoneOperatorValid(tAlarmID) == false) ||(nCount > 1) )
	{
		oPupUpMenu.EnableMenuItem(ID_TECHALARM_FAX, MF_GRAYED);
		oPupUpMenu.EnableMenuItem(ID_TECHALARM_PAGE, MF_GRAYED);
		oPupUpMenu.EnableMenuItem(ID_TECHALARM_SENDTO_UMH, MF_GRAYED);
	}

	//check whether disable or enable the FAX, SMS menu
	CFunctionControl mFunctionControl;
	BOOL bTA = mFunctionControl.IsFunctionValid("SEND_TA_FAX_PAGING");
	if (!bTA) {
		oPupUpMenu.EnableMenuItem(ID_TECHALARM_FAX, MF_GRAYED);
		oPupUpMenu.EnableMenuItem(ID_TECHALARM_PAGE, MF_GRAYED);
	}

	CMenu * pmnuContext = oPupUpMenu.GetSubMenu(0);
	if(pmnuContext)
		pmnuContext->TrackPopupMenu(
				TPM_LEFTALIGN|TPM_RIGHTBUTTON,
				ptCursor.x, ptCursor.y,
				this,
				NULL);

	*pResult = 0;
}

void CTechAlarmView::OnDblclkTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return ;
	}

	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);
	CString sSource = pList->GetItemText(nSel, SOURCE_POS);

	CString sTHFlag = pList->GetItemText(nSel, TH_POS);

	CString sLeft2Chars = tAlarmID.Left(2);
	CString sLeft3Chars = tAlarmID.Left(3);

	// emas technical alarm
	if (sSource.CompareNoCase("EMAS") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("EM")) == 0)
		{
			ShowEMASAlarmDetail(UMH_EMAS, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			if (sTHFlag.CompareNoCase("Y")==0)
				ShowTTDThresholdDetail(UMH_CALLIN_TTD_THRESHOLD, tAlarmID);
			else
				ShowEMASAlarmDetail(UMH_CALLIN_EMAS, tAlarmID);

			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("TH")) == 0)
		{
			ShowTTDThresholdDetail(TTD_THRESHOLD, tAlarmID);
			return;
		}
	}

	if (sSource.CompareNoCase("EA") == 0)
	{
		if ((sLeft2Chars.CompareNoCase(_T("EA")) == 0)
				|| sLeft3Chars.CompareNoCase(_T("PGS")) == 0
				|| sLeft3Chars.CompareNoCase(_T("RCS")) == 0) //WangDa modified for RCS
		{
			ShowEAAlarmDetail(UMH_EA, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowEAAlarmDetail(UMH_CALLIN_EA, tAlarmID);
			return;
		}
	}

	if (sSource.CompareNoCase("ITPT") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowItptAlarmDetail(UMH_CALLIN_ITPT, tAlarmID);
			return;
		}
	}

	// glide technical alarm
	if (sSource.CompareNoCase("GLIDE") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("GL")) == 0)
		{
			ShowGLIDEAlarmDetail(UMH_GLIDE, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowGLIDEAlarmDetail(UMH_CALLIN_GLIDE, tAlarmID);
			return;
		}
	}

	if (sSource.CompareNoCase("JEYE") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("JE")) == 0)
		{
			ShowJEYEAlarmDetail(UMH_JEYE, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowJEYEAlarmDetail(UMH_CALLIN_JEYE, tAlarmID);
			return;
		}
	}

	if (sSource.CompareNoCase("ST") == 0) //Zhenbiao modified for SGT version
	{
		if (sLeft3Chars.CompareNoCase(_T("FCT")) || sLeft3Chars.CompareNoCase(_T("WVT")) == 0 || sLeft3Chars.CompareNoCase(_T("SGT")) == 0)//WangDa modified for WVT version//zhenbiao modified for SGT version
		{
			ShowSTAlarmDetail(UMH_ST, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowSTAlarmDetail(UMH_CALLIN_ST, tAlarmID);
			return;
		}
	}

	/* ver ERS */
	if (sSource.CompareNoCase("ERS") == 0)
	{
		ShowERSAlarmDetail(UMH_ERS, tAlarmID);
		return;
	}

	*pResult = 0;
}

void CTechAlarmView::OnDestroy()
{
	CResizableFormView::OnDestroy();
	pFrame->m_pTechAlarmView=NULL;

	pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.RemoveAll();
	pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.RemoveAll();
	pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.RemoveAll();

	/* ver ERS */
	pApp->pTechAlarmHandling->sTechAlarmERSBuffer.RemoveAll();
	pApp->pTechAlarmHandling->sTechAlarmSTBuffer.RemoveAll();
}

void CTechAlarmView::OnAlarmAcknowledge()
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString sAlarmID;

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0)
	{
		return;
	}

	int nCount = pList->GetSelectedCount();
	if (nCount > pApp->GetMaximumTechAlarmSel())
	{
		CString sMsg;
		sMsg.Format("Maximum technical alarms allowed for one time is: %d, please select less alarms!", pApp->GetMaximumTechAlarmSel());

		IWErrorMsgDlg dlg;
		dlg.m_sMsg = sMsg;
		dlg.DoModal();

		return;
	}

	/*ver 6.36 */
	m_techAlarmAckBtn.EnableWindow(FALSE);
	m_techAlarmFalseBtn.EnableWindow(TRUE);
	m_techAlarmClearBtn.EnableWindow(TRUE);

	SendMultiAlarmAck();

	return;
}

void CTechAlarmView::OnClickTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList=&m_TechAlarmList;

	m_techAlarmAckBtn.EnableWindow(FALSE);
	m_techAlarmFalseBtn.EnableWindow(FALSE);
	m_techAlarmClearBtn.EnableWindow(FALSE);
	m_ViewGIS.EnableWindow(FALSE);				//*YL* 041020

	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	/* Non-Selection, */
	if (nSel < 0)
	{
		GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);

		return;
	}

	SetRemoveSendingButtonStatus();
	SetViewGisButtonStatus();
	SetAckButtonStatus();
	SetFalseButtonStatus();
	SetClearButtonStatus();

	return;

	*pResult = 0;
}

void CTechAlarmView::OnClrTechAlarm()
{
	IWErrorMsgDlg ErrorDlg;
	CReportCtrl *pList=&m_TechAlarmList;
	CString m_ClrTechAlarmRec="";

	// confirm whether to clear this technical alarm.
	ErrorDlg.m_sMsg = "Are you sure to clear this technical alarm? ";
	ErrorDlg.m_sTitle = "IW Confirm";
	ErrorDlg.nType = 2;
	ErrorDlg.DoModal();

	if (ErrorDlg.m_iReturn == IDYES)
	{
		int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

		if (nSel < 0)
		{
			return;
		}

		int nCount = pList->GetSelectedCount();
		if (nCount > pApp->GetMaximumTechAlarmSel())
		{
			CString sMsg;
			sMsg.Format("Maximum technical alarms allowed for one time is: %d, please select less alarms!", pApp->GetMaximumTechAlarmSel());

			IWErrorMsgDlg dlg;
			dlg.m_sMsg = sMsg;
			dlg.DoModal();

			return;
		}

		SendMultiClear();
		return;
	}
}

//send the current technical alarm to UMH
void CTechAlarmView::OnTechalarmSendtoUMH()
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	CReportCtrl *pList=&m_TechAlarmList;

	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return ;
	}

	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);
	CString sSource = pList->GetItemText(nSel, SOURCE_POS);

	// emas technical alarm
	if (sSource.CompareNoCase("EMAS") == 0)
	{
		if (tAlarmID.Left(2).CompareNoCase(_T("EM")) == 0)
		{
			pdlg->SetType(SEND_EMAS_UMH);
		}
		if (tAlarmID.Left(2).CompareNoCase(_T("CI")) == 0)
		{
			pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
			pdlg->SetType(SEND_EMAS_CI_UMH);
		}

		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].alarm_id == tAlarmID)
			{
				pdlg->tech_alarm_emas = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i];
				pdlg->SetFailureClass(pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].reported_failure_class);

				break;
			}
		}

		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
	}

	if (sSource.CompareNoCase("EA") == 0)
	{
		if ((tAlarmID.Left(2).CompareNoCase(_T("EA")) == 0) ||
		   (tAlarmID.Left(3).CompareNoCase(_T("PGS")) == 0)	||
		   (tAlarmID.Left(3).CompareNoCase(_T("RCS")) == 0))			//WangDa modified for RCS
		{
			pdlg->SetType(SEND_EA_UMH);
		}

		if (tAlarmID.Left(2).CompareNoCase(_T("CI")) == 0)
		{
			pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
			pdlg->SetType(SEND_EA_CI_UMH);
		}

		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].alarm_id == tAlarmID)
			{
				pdlg->tech_alarm_ea = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i];
				pdlg->SetFailureClass(pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].reported_failure_class);

				break;
			}
		}
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
	}

	if (sSource.CompareNoCase("ITPT") == 0)
	{
		if (tAlarmID.Left(2).CompareNoCase(_T("CI")) == 0)
		{
			pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
			pdlg->SetType(SEND_ITPT_CI_UMH);
		}
		else
		{
			AfxMessageBox("ITPT tech alarm must be call-in alarm");
			return;
		}

		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmItptBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmItptBuffer[i].alarm_id == tAlarmID)
			{
				pdlg->tech_alarm_itpt = pApp->pTechAlarmHandling->sTechAlarmItptBuffer[i];
				pdlg->SetFailureClass(pApp->pTechAlarmHandling->sTechAlarmItptBuffer[i].reported_failure_class);

				break;
			}
		}
		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
	}

	//01/12/2005  jeye technical alarm
	if (sSource.CompareNoCase("JEYE") == 0)
	{
		if (tAlarmID.Left(2).CompareNoCase(_T("JE")) == 0)
		{
			pdlg->SetType(SEND_JEYE_UMH);
		}

		if (tAlarmID.Left(2).CompareNoCase(_T("CI")) == 0)
		{
			pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
			pdlg->SetType(SEND_JEYE_CI_UMH);
		}

		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].alarm_id == tAlarmID)
			{
				pdlg->tech_alarm_jeye = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i];
				pdlg->SetFailureClass(pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].reported_failure_class);

				break;
			}
		}

		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
	}

	// glide technical alarm
	if (sSource.CompareNoCase("GLIDE") == 0)
	{
		if (tAlarmID.Left(2).CompareNoCase(_T("GL")) == 0)
		{
			pdlg->SetType(SEND_GLIDE_UMH);
		}
		if (tAlarmID.Left(2).CompareNoCase(_T("CI")) == 0)
		{
			pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
			pdlg->SetType(SEND_GLIDE_CI_UMH);
		}
		for (int i=0; i<(pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize());i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].alarm_id == tAlarmID)
			{
				pdlg->tech_alarm_glide = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i];
				pdlg->SetFailureClass(pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].reported_failure_class);

				break;
			}
		}

		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
	}
	
	if (sSource.CompareNoCase("ST") == 0)   //WangDa modified for WVT version //Zhenbiao modified for SGT version
	{
		if (tAlarmID.Left(3).CompareNoCase(_T("FCT")) == 0 || tAlarmID.Left(3).CompareNoCase(_T("WVT")) == 0 || tAlarmID.Left(3).CompareNoCase(_T("ST")) == 0 || tAlarmID.Left(3).CompareNoCase(_T("SGT")) == 0)   //WangDa modified for WVT version
		{
			pdlg->SetType(SEND_ST_UMH);
		}

		if (tAlarmID.Left(2).CompareNoCase(_T("CI")) == 0)
		{
			pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
			pdlg->SetType(SEND_ST_CI_UMH);
		}

		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].alarm_id == tAlarmID)
			{
				pdlg->tech_alarm_ST = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i];
				pdlg->SetFailureClass(pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].reported_failure_class);
				break;
			}
		}

		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
	}

	/* ver ERS */
	if (sSource.CompareNoCase("ERS") == 0){
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "ERS Techincal Alarm can not be sent to UMH !";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
}

void CTechAlarmView::OnUpdateTechalarmSendtoUMH(CCmdUI* pCmdUI)
{
	CFunctionControl m_FunctionControl;
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pCmdUI->Enable(m_FunctionControl.IsFunctionValid("MANAGE_TECH_ALARM"));
			break;
		case FALLBACK_MODE:
			pCmdUI->Enable(FALSE);
			break;
	}
}

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_EMAS tech_alarm_emas)
{
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = 0;
	COLORREF bCurColor;
	// Search current tech alarm list,
	int index(-1);

	CString m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_emas.zoneId);

	bool bRes = SearchTechAlarmViewList(tech_alarm_emas.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if( (tech_alarm_emas.status == "OPEN")  && (tech_alarm_emas.clearDate == 0) )
	{
		bCurColor = RGB(255, 0, 0);
		pFrame->SetAlarm(true);
	}
	else
	{
		bCurColor = RGB(0, 0, 0);
	}

	pList->InsertItem(nSel,
			bCurColor,
			CMappingBuffer::ConvertTimeToString(tech_alarm_emas.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_emas.clearDate),
			tech_alarm_emas.alarm_id,
			tech_alarm_emas.desc,
			tech_alarm_emas.source,
			m_sZone,
			tech_alarm_emas.status,
			tech_alarm_emas.UMH_send_flag,
			tech_alarm_emas.sDup,
			_T(""));

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_EA tech_alarm_ea)
{
	log.Message("CTechAlarmView::InsertRecord() starts", "Alarm = " + tech_alarm_ea.toString());
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = 0;
	COLORREF bCurColor;
	// Search current tech alarm list,
	int index(-1);

	CString m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ea.zoneId);

	bool bRes = SearchTechAlarmViewList(tech_alarm_ea.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if( (tech_alarm_ea.status == "OPEN")  && (tech_alarm_ea.clearDate == 0) )
	{
		bCurColor = RGB(255, 0, 0);
		pFrame->SetAlarm(true);
	}
	else
	{
		bCurColor = RGB(0, 0, 0);
	}

	pList->InsertItem(nSel,
			bCurColor,
			CMappingBuffer::ConvertTimeToString(tech_alarm_ea.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ea.clearDate),
			tech_alarm_ea.alarm_id,
			tech_alarm_ea.desc,
			tech_alarm_ea.source,
			m_sZone,
			tech_alarm_ea.status,
			tech_alarm_ea.UMH_send_flag,
			tech_alarm_ea.sDup,
			_T(""));

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
	log.Message("CTechAlarmView::InsertRecord() ends", "");
}

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_Itpt tech_alarm_itpt)
{
	log.Message("CTechAlarmView::InsertRecord() starts", "Alarm = " + tech_alarm_itpt.toString());
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = 0;
	COLORREF bCurColor;
	// Search current tech alarm list,
	int index(-1);

	CString m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_itpt.zoneId);

	bool bRes = SearchTechAlarmViewList(tech_alarm_itpt.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if( (tech_alarm_itpt.status == "OPEN")  && (tech_alarm_itpt.clearDate == 0) )
	{
		bCurColor = RGB(255, 0, 0);
		pFrame->SetAlarm(true);
	}
	else
	{
		bCurColor = RGB(0, 0, 0);
	}

	pList->InsertItem(nSel,
			bCurColor,
			CMappingBuffer::ConvertTimeToString(tech_alarm_itpt.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_itpt.clearDate),
			tech_alarm_itpt.alarm_id,
			tech_alarm_itpt.desc,
			tech_alarm_itpt.source,
			m_sZone,
			tech_alarm_itpt.status,
			tech_alarm_itpt.UMH_send_flag,
			tech_alarm_itpt.sDup,
			_T(""));

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
	log.Message("CTechAlarmView::InsertRecord() ends", "");
}

//jeye3 01/12/2005
void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_JEYE tech_alarm_jeye)
{
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = 0;
	CString m_sZone;
	COLORREF bCurColor;
	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_jeye.zoneId);

	bool bRes = SearchTechAlarmViewList(tech_alarm_jeye.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if( (tech_alarm_jeye.status == "OPEN")  && (tech_alarm_jeye.clearDate == 0) )
	{
		bCurColor = RGB(255, 0, 0);
		pFrame->SetAlarm(true);
	}
	else
	{
		bCurColor = RGB(0, 0, 0);
	}

	pList->InsertItem(nSel,
			bCurColor,
			CMappingBuffer::ConvertTimeToString(tech_alarm_jeye.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_jeye.clearDate),
			tech_alarm_jeye.alarm_id,
			tech_alarm_jeye.desc,
			tech_alarm_jeye.source,
			m_sZone,
			tech_alarm_jeye.status,
			tech_alarm_jeye.UMH_send_flag,
			tech_alarm_jeye.sDup,
			_T(""));

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_TTDThreshold ttd_alarm)
{
	CReportCtrl *pList=&m_TechAlarmList;

	int nSel = 0;
	CString m_sZone, sTemp;
	CString source = "EMAS";
	CString desc = CMappingBuffer::TTD_Desc(ttd_alarm);

	// Search current tech alarm list,
	int index(-1);
	bool bRes = SearchTechAlarmViewList(ttd_alarm.alarm_id, index);

	m_sZone = CMappingBuffer::GetZoneDesc(ttd_alarm.zoneId);

	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if ((ttd_alarm.status == "OPEN") && (ttd_alarm.clearDate == 0) )
	{
		pList->InsertItem(nSel,
				RGB(255, 0, 0),
				CMappingBuffer::ConvertTimeToString(ttd_alarm.detectDate),
				CMappingBuffer::ConvertTimeToString(ttd_alarm.clearDate),
				ttd_alarm.alarm_id,
				desc,
				source,
				m_sZone,
				ttd_alarm.status,
				_T(""), // ttd threshold does not have umh related field
				_T(""),
				_T("Y"));

		pFrame->SetAlarm(true);
	}

	else
	{
		pList->InsertItem(nSel,
				RGB(0, 0, 0),
				CMappingBuffer::ConvertTimeToString(ttd_alarm.detectDate),
				CMappingBuffer::ConvertTimeToString(ttd_alarm.clearDate),
				ttd_alarm.alarm_id,
				desc,
				source,
				m_sZone,
				ttd_alarm.status,
				_T(""),
				_T(""),
				_T("Y"));
	}
	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_GLIDE tech_alarm_glide)
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString m_sZone;

	int nSel = 0;

	CString sSource = "GLIDE";
	// Search current tech alarm list,
	int index(-1);
	bool bRes = SearchTechAlarmViewList(tech_alarm_glide.alarm_id, index);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_glide.zoneId);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if ((tech_alarm_glide.status == "OPEN") && (tech_alarm_glide.clearDate ==0))
	{
		pList->InsertItem(nSel,
				RGB(255, 0, 0),
				CMappingBuffer::ConvertTimeToString(tech_alarm_glide.detectDate),
				CMappingBuffer::ConvertTimeToString(tech_alarm_glide.clearDate),
				tech_alarm_glide.alarm_id,
				tech_alarm_glide.desc,
				sSource,
				m_sZone,
				tech_alarm_glide.status,
				tech_alarm_glide.UMH_send_flag,
				tech_alarm_glide.sDup,
				_T(""));

		pFrame->SetAlarm(true);
	}

	else
	{
		pList->InsertItem(nSel,
				RGB(0, 0, 0),
				CMappingBuffer::ConvertTimeToString(tech_alarm_glide.detectDate),
				CMappingBuffer::ConvertTimeToString(tech_alarm_glide.clearDate),
				tech_alarm_glide.alarm_id,
				tech_alarm_glide.desc,
				sSource,
				m_sZone,
				tech_alarm_glide.status,
				tech_alarm_glide.UMH_send_flag,
				tech_alarm_glide.sDup,
				_T(""));
	}

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CTechAlarmView::RectifyRecord(CString alarm_id,
		long start_time,
		long end_time,
		CString status)
{
	CString tAlarmID, tStatus;
	CReportCtrl *pList=&m_TechAlarmList;

	int nRec = pList->GetItemCount();
	if (nRec <=0)
	{
		return;
	}

	for (int i=0;i<nRec; i++)
	{
		tAlarmID = pList->GetItemText(i, ALARM_ID_POS);
		if (tAlarmID == alarm_id)
		{
			pList->SetItemText(i, START_TIME_POS, CMappingBuffer::ConvertTimeToString(start_time));
			pList->SetItemText(i, END_TIME_POS, CMappingBuffer::ConvertTimeToString(end_time));
			pList->SetItemText(i, STATUS_POS, status);
			pList->SetItemColor(i, RGB(255, 0, 255));
			break;
		}
	}
}

// Change the EMAS tech Alarm Status  Without ACK
void CTechAlarmView::StatusWithoutAck(const char *alarm_id, long clear_date, const char * status)
{
	CReportCtrl *pList=&m_TechAlarmList;

	int nListCount = pList->GetItemCount();
	if (nListCount <= 0)
	{
		return;
	}
	for (int nItem=0;nItem<nListCount;nItem++)
	{
		if (pList->GetItemText(nItem, ALARM_ID_POS) == alarm_id)
		{
			pList->SetItemColor(nItem, RGB(0, 0, 0));
			pList->SetItemText(nItem, END_TIME_POS, CMappingBuffer::ConvertTimeToString(clear_date));
			pList->SetItemText(nItem, STATUS_POS, status);
			break;
		}
	}

	CheckOpenTechAlarm();

	UpdateButtonStatus();
}

// Common GUI Status To Ack
void CTechAlarmView::StatusToAck(const char *alarm_id, long ack_date, const char * status)
{
	CReportCtrl *pList=&m_TechAlarmList;

	int nListCount = pList->GetItemCount();
	if (nListCount <= 0)
	{
		return;
	}
	for (int nItem=0;nItem<nListCount;nItem++)
	{
		if (pList->GetItemText(nItem, ALARM_ID_POS) == alarm_id)
		{
			pList->SetItemColor(nItem, RGB(0, 0, 0));
			pList->SetItemText(nItem, STATUS_POS, status);
			break;
		}
	}

	CheckOpenTechAlarm();
	UpdateButtonStatus();
}

// Only for GUI status change
void CTechAlarmView::StatusToClose(const char *alarm_id, long clear_time, const char *status)
{
	log.Trace("CTechAlarmView::StatusToClose() starts, alarm_id = " + CString(alarm_id), "Clear time = " + StringUtil::toString(clear_time) + "; Status = " + CString(status));

	CReportCtrl *pList=&m_TechAlarmList;

	int nArrayCount=pList->GetItemCount();

	if (nArrayCount <= 0)
	{
		return;
	}
	for (int nItem=0;nItem<nArrayCount;nItem++)
	{
		if (pList->GetItemText(nItem, ALARM_ID_POS) == alarm_id)
		{
			pList->SetItemText(nItem, END_TIME_POS, CMappingBuffer::ConvertTimeToString(clear_time));
			pList->SetItemText(nItem, STATUS_POS, status);
			break;
		}
	}

	UpdateButtonStatus();
	log.Trace("CTechAlarmView::StatusToClose() ends, alarm_id = " + CString(alarm_id), "");
}

void CTechAlarmView::DeleteFalseAlarm(const char *alarm_id)
{
	try
	{
		bool bRes = RemoveFromBuffer(alarm_id);
		if (bRes == false)
		{
			/* Faile in removing false alarm from buffer */
		}

		DeleteFromList(alarm_id);
	}

	catch(...)
	{
		CString sMsg;
		sMsg.Format("alarm id: %s", alarm_id);
		log.InsertExceptionError(_T("CTechAlarmView::DeleteFalseAlarm\t"), sMsg);
	}
}

void CTechAlarmView::OnTechalarmFax()
{
	int i=0;

	i = m_TechAlarmList.GetFirstSelectedItem();
	CFaxTemplateForm::m_nTAID = m_TechAlarmList.GetItemText(i, ALARM_ID_POS);
	CFaxTemplateForm::m_FaxType="TA";
	CFaxTemplateForm::m_sSource = m_TechAlarmList.GetItemText(i, SOURCE_POS);

	CFaxTemplateForm::m_bDirectSend = false;

	if(pFrame->m_pFaxTemplateForm==NULL)
	{
		pApp->LaunchView("FaxTemplate");
	}
	else
	{
		pFrame->MDIActivate(pFrame->m_pFaxTemplateForm);
		pFrame->m_pFaxTemplateForm->ShowWindow(SW_RESTORE);
	}
}

void CTechAlarmView::OnTechalarmPage()
{
	int i=0;
	CMessagingSvcDlg dlg;

	// Get the technical alarm ID
	i = m_TechAlarmList.GetFirstSelectedItem();
	CMessagingSvcDlg::m_nTAID = m_TechAlarmList.GetItemText(i, ALARM_ID_POS);
	CMessagingSvcDlg::m_MsgType = "TA";
	dlg.DoModal();
}

void CTechAlarmView::OnFalseAlarm()
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString m_ClrTechAlarmRec="";
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return;
	}

	int nCount = pList->GetSelectedCount();
	if (nCount > pApp->GetMaximumTechAlarmSel())
	{
		CString sMsg;
		sMsg.Format("Maximum technical alarms allowed for one time is: %d, please select less alarms!", pApp->GetMaximumTechAlarmSel());

		IWErrorMsgDlg dlg;
		dlg.m_sMsg = sMsg;
		dlg.DoModal();

		return;
	}

	SendMultiFalse();
	return;
}

bool CTechAlarmView::SearchTechAlarmViewList(CString sID, int &index)
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString tAlarmID;
	int nRec = pList->GetItemCount();
	if (nRec <=0)
	{
		return false;
	}

	for (int i=0;i<nRec; i++)
	{
		tAlarmID = pList->GetItemText(i, ALARM_ID_POS);
		if (tAlarmID == sID)
		{
			index = i;
			return true;
		}
	}

	return false;
}

void CTechAlarmView::OnViewGis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		CReportCtrl *pList=&m_TechAlarmList;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		int i(-1);
		int nSel = pList->GetFirstSelectedItem();
		if (nSel < 0)
		{
			return;
		}
		
		CString sAlarm_ID = pList->GetItemText(nSel, ALARM_ID_POS);
		
		CString sSource = sAlarm_ID.Left(2);
		CString sEqtID, its_id;
		
		sSource.MakeUpper();
		
		CString sAlarmCode = " "; /* ver 6.35 */
		
		//////////////////////////////////////// //////////////////////////
		//                       ver 6.31 -   call in alarm              //
		///////////////////////////////////////////////////////////////////
		CString sAlarm_Source = pList->GetItemText(nSel, SOURCE_POS);
		sSource = sAlarm_Source.Left(2);
		///////////////////////////////////////////////////////////////////
		
		// EMAS TA
		if (sSource.Compare("EM") == 0)
		{
			its_id = "EMAS";
			for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].equipmentId;
					sAlarmCode = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].alarmCode;
					break;
				}
			}
		}
		
		if (sSource.Compare("EA") == 0)
		{
			its_id = "EA";
			for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].equipmentId;
					sAlarmCode = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].alarmCode;
					break;
				}
			}
		}
		
		if (sSource.Compare("GL") == 0)
		{
			its_id = "GLIDE";
			for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID.Format("%d", pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].source_id);
					break;
				}
			}
		}
		
		////////////////////// ST Alarm /////////////////////////////////
		/* WangDa added for WVT version*/
		/* Zhenbiao added for SGT version*/
		if (sSource.Compare("ST") == 0)
		{
			CString sSubSource = sAlarm_ID.Left(2);

			if (sSubSource.Compare("FC") == 0)
			{
				its_id = "FCT";
				
				for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize(); i++)
				{
					if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].alarm_id == sAlarm_ID)
					{
						sEqtID = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].equipmentId;
						break;
					}
				}
			}

			if (sSubSource.Compare("WV") == 0)
			{
				its_id = "WVT";
				
				for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize(); i++)
				{
					if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].alarm_id == sAlarm_ID)
					{
						sEqtID = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].equipmentId;
						break;
					}
				}
			}

			if (sSubSource.Compare("SG") == 0)
			{
				its_id = "SGT";
				
				for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize(); i++)
				{
					if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].alarm_id == sAlarm_ID)
					{
						sEqtID = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].equipmentId;
						break;
					}
				}
			}
		}
		
		/* ver ERS */
		if (sSource.Compare("ER") == 0)
		{
			its_id = "ERS";
			
			for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmERSBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sTechAlarmERSBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sTechAlarmERSBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		// for TTD Threshold Alarm by yxb 11/09/2005
		if (sSource.Compare("TH") == 0)
		{
			its_id = "EMAS";
			for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		// JEYE technical Alarm
		if (sSource.Compare("JE") == 0)
		{
			its_id = "JEYE";
			for (i=0; i<pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		if (sEqtID.GetLength() > 0)
		{
			stSendGisTAPos.sEqtID = sEqtID;
			
			/*ver 6.35 - new fels DSM*/
			if(sAlarmCode.CompareNoCase("dsm")==0)
			{
				its_id = its_id = "EMAS_N";
			}
			///////////////////////////////////////////////
			
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos(its_id, stSendGisTAPos);
		}
		}
		else
			AfxMessageBox("GIS is not ready!");
}

void CTechAlarmView::CheckOpenTechAlarm()
{
	bool bAvail(false);
	int nCount = m_TechAlarmList.GetItemCount();

	if (nCount > 0) // more than one record in the list
	{
		for (int i=0; i<nCount; i++)
		{
			if (m_TechAlarmList.GetItemText(i, STATUS_POS).Compare("OPEN") ==0) // there is any un-ack alarm
			{
				bAvail = true;
				break;
			}
		}
	}

	pFrame->SetAlarm(bAvail);
}

bool CTechAlarmView::IsZoneOperatorValid(CString alarm_id)
{
	CFunctionControl func_ctrl;
	CString sHeader;
	bool bRes(false);

	/* judge Zone based first */
	if (func_ctrl.IsZoneBased() == FALSE) // Not Zone based
	{
		return true;
	}

	else // if zone based
	{
		int nZoneID = GetZoneID(alarm_id);
		if (nZoneID < 0) /* suppose no zone id is found for the alarm_id, return -1*/
			return false;
		else
			bRes = func_ctrl.IsZoneMatched(nZoneID);
	}

	return bRes;
}

int CTechAlarmView::GetZoneID(CString alarm_id)
{
	/*
	   EMAS tech alarm, search through the
	   EMAS tech Alarm buffer
	   */
	int ZoneID(-1); /* returned zone*/

	if (alarm_id.Left(2).Compare("EM") == 0)
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].alarm_id == alarm_id)
			{
				ZoneID = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].zoneId;
				break;
			}
		}
	}

	if (alarm_id.Left(2).Compare("EA") == 0)
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].alarm_id == alarm_id)
			{
				ZoneID = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].zoneId;
				break;
			}
		}
	}

	/*
	   if this is a glide technical alarm,
	   search through the Glide buffer, to get the
	   zone id
	   */
	if (alarm_id.Left(2).Compare("GL") == 0)
	{
		for (int i=0; i<pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize();i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].alarm_id == alarm_id)
			{
				ZoneID =pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].zoneId;
				break;
			}
		}
	}

	// ST Alarm

	if (alarm_id.Left(3).Compare("FCT") == 0 || alarm_id.Left(3).CompareNoCase("WVT") == 0 || alarm_id.Left(3).CompareNoCase("SGT") == 0)    //WangDa modified for WVT version //Zhenbiao modified for SGT version
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].alarm_id == alarm_id)
			{
				ZoneID = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].zoneId;
				break;
			}
		}
	}
	
	/* ver ERS */
	if (alarm_id.Left(3).Compare("ERS") == 0)
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmERSBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmERSBuffer[i].alarm_id == alarm_id)
			{
				ZoneID = pApp->pTechAlarmHandling->sTechAlarmERSBuffer[i].zoneId;
				break;
			}
		}
	}

	/*
	   TTD Threshold tech alarm, search through the
	   TTD tech Alarm buffer   by yxb  11/09/2005
	   */

	if (alarm_id.Left(2).Compare("TH") == 0)
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[i].alarm_id == alarm_id)
			{
				ZoneID = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[i].zoneId;
				break;
			}
		}
	}

	/*
	   JEYE tech alarm, search through the
	   JEYE tech Alarm buffer
	   */

	if (alarm_id.Left(2).Compare("JE") == 0)
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].alarm_id == alarm_id)
			{
				ZoneID = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].zoneId;
				break;
			}
		}
	}

	return ZoneID;
}

void CTechAlarmView::DeleteDueAlarmFromEMASBuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return ;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			sFlag = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].UMH_send_flag;

			// delete immediately
			if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].status == "CLOSED"
					&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0))
			{
				{
#ifdef ENABLE_LOG
					//remove the alarm record in local buffer

					long clrDate = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].clearDate;
					sMsg.Format("DeleteDueAlarmFromEMASBuffer--> EMAS Tech Alarm: %s, Clear Time: %s, Zone ID: %d",
							pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].alarm_id,
							CMappingBuffer::ConvertTimeToString(clrDate),
							pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].zoneId);
					//log.InsertLog(_T("alarm"), sMsg, _T("\n"));
					log.InsertLog(_T("alarm"), sMsg, _T(""));
#endif

					alarm_id = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].alarm_id;
					pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.RemoveAt(nItem);

					//remove the alert record in report list
					DeleteFromList(alarm_id);
				}
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromEMASBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

void CTechAlarmView::DeleteDueAlarmFromEABuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return ;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			// delete immediately
			if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer[nItem].status == "CLOSED")
			{
				{
#ifdef ENABLE_LOG
					//remove the alarm record in local buffer
					long clrDate = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[nItem].clearDate;
					sMsg.Format("DeleteDueAlarmFromEABuffer--> EA Tech Alarm: %s, Clear Time: %s, Zone ID: %d",
							pApp->pTechAlarmHandling->sTechAlarmEaBuffer[nItem].alarm_id,
							CMappingBuffer::ConvertTimeToString(clrDate),
							pApp->pTechAlarmHandling->sTechAlarmEaBuffer[nItem].zoneId);
					log.InsertLog(_T("alarm"), sMsg, _T(""));
#endif

					alarm_id = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[nItem].alarm_id;
					pApp->pTechAlarmHandling->sTechAlarmEaBuffer.RemoveAt(nItem);

					//remove the alert record in report list
					DeleteFromList(alarm_id);
				}
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromEABuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

void CTechAlarmView::DeleteDueAlarmFromItptBuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return ;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmItptBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			// delete immediately
			if (pApp->pTechAlarmHandling->sTechAlarmItptBuffer[nItem].status == "CLOSED")
			{
				{
#ifdef ENABLE_LOG
					//remove the alarm record in local buffer
					long clrDate = pApp->pTechAlarmHandling->sTechAlarmItptBuffer[nItem].clearDate;
					sMsg.Format("DeleteDueAlarmFromItptBuffer--> Itpt Tech Alarm: %s, Clear Time: %s, Zone ID: %d",
							pApp->pTechAlarmHandling->sTechAlarmItptBuffer[nItem].alarm_id,
							CMappingBuffer::ConvertTimeToString(clrDate),
							pApp->pTechAlarmHandling->sTechAlarmItptBuffer[nItem].zoneId);
					log.InsertLog(_T("alarm"), sMsg, _T(""));
#endif

					alarm_id = pApp->pTechAlarmHandling->sTechAlarmItptBuffer[nItem].alarm_id;
					pApp->pTechAlarmHandling->sTechAlarmItptBuffer.RemoveAt(nItem);

					//remove the alert record in report list
					DeleteFromList(alarm_id);
				}
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromItptBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

void CTechAlarmView::DeleteDueAlarmFromJEYEBuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			sFlag = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].UMH_send_flag;
			// delete immediately
			if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].status == "CLOSED"
					&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0) )
			{
				{
#ifdef ENABLE_LOG
					//remove the alarm record in local buffer

					long clrDate = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].clearDate;
					sMsg.Format("DeleteDueAlarmFromJEYEBuffer--> JEYE Tech Alarm: %s, Clear Time: %s, Zone ID: %d",
							pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].alarm_id,
							CMappingBuffer::ConvertTimeToString(clrDate),
							pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].zoneId);
					log.InsertLog(_T("alarm"), sMsg, _T("\n"));
#endif

					alarm_id = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].alarm_id;
					pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.RemoveAt(nItem);
					//remove the alert record in report list
					DeleteFromList(alarm_id);
				}
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromJEYEBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

void CTechAlarmView::DeleteDueAlarmFromGlideBuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			sFlag = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].UMH_send_flag;
			if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].status == "CLOSED"
					&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0))
			{
				{
#ifdef ENABLE_LOG

					long clrDate = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].clearDate;
					sMsg.Format("DeleteDueAlarmFromGlideBuffer--> GLIDE Tech Alarm :%s, Clear Time: %s, Zone ID: %d",
							pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].alarm_id,
							CMappingBuffer::ConvertTimeToString(clrDate),
							pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].zoneId);
					log.InsertLog(_T("alarm"), sMsg, _T("\n"));
#endif

					alarm_id = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].alarm_id;
					//remove the alarm record in local buffer
					pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.RemoveAt(nItem);

					//remove the alert record in report list
					DeleteFromList(alarm_id);
				}
			}
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromGlideBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

/*
   Delete alarm from buffer
   01/06/2006
   catch expcetion added

   version function and subFunction changed for bug fixed

*/
void CTechAlarmView::DeleteClosedAlarms()
{
	try{
		DeleteDueAlarmFromEMASBuffer();
		DeleteDueAlarmFromEABuffer();
		DeleteDueAlarmFromItptBuffer();
		DeleteDueAlarmFromGlideBuffer();
		DeleteDueAlarmFromERSBuffer(); /* ver ERS */
		DeleteDueAlarmFromSTBuffer();     //WangDa WVT version
		DeleteDueAlarmFromTTDThresholdBuffer();
		DeleteDueAlarmFromJEYEBuffer();
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CTechAlarmView::DeleteClosedAlarms()"), _T("Exception occur"));
	}
}

/*
   Version 6.15, Bug fixed
   */
bool CTechAlarmView::RemoveFromBuffer(CString sAlarm_ID)
{
	CString sHeader;
	sHeader = sAlarm_ID.Left(2);

	bool bRes = false;

	try
	{
		if (sHeader.CompareNoCase("EM") == 0) /* EMAS Tech Alarm */
		{
			bRes = RemoveFromEMASBuffer(sAlarm_ID);
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromEMASBuffer\t"), sAlarm_ID);
	}

	try
	{
		if (sHeader.CompareNoCase("EA") == 0) /* EA tech alarm */
		{
			bRes = RemoveFromEABuffer(sAlarm_ID);
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromEABuffer\t"), sAlarm_ID);
	}

	try
	{
		if (sHeader.CompareNoCase("PGS") == 0)  /* PGS tech alarm */
		{
			bRes = RemoveFromEABuffer(sAlarm_ID);
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromPGSBuffer\t"), sAlarm_ID);
	}

	try						//WangDa added for RCS
	{
		if (sHeader.CompareNoCase("RCS") == 0)  /* RCS tech alarm */
		{
			bRes = RemoveFromEABuffer(sAlarm_ID);
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromRCSBuffer\t"), sAlarm_ID);
	}

	try{
		if (sHeader.CompareNoCase("GL") == 0) /* Glide Tech Alarm */
		{
			bRes = RemoveFromGlideBuffer(sAlarm_ID);
		}
	}
	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromGlideBuffer\t"), sAlarm_ID);
	}

	try //Zhenbiao modified for SGT version
	{
		if (sAlarm_ID.Left(3).CompareNoCase("FCT") == 0 || sAlarm_ID.Left(3).CompareNoCase("WVT") == 0 || sAlarm_ID.Left(3).CompareNoCase("SGT") == 0) //WangDa modified for WVT version
		{
			bRes = RemoveFromSTBuffer(sAlarm_ID);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromSTBuffer\t"), sAlarm_ID);
	}

	try   //////// yxb 11/09/2005
	{
		if (sHeader.CompareNoCase("TH") == 0) /* TTD Threshold Tech Alarm */
		{
			bRes = RemoveFromTTDThresholdBuffer(sAlarm_ID);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromTTDThresholdBuffer\t"), sAlarm_ID);
	}

	try
	{
		if (sHeader.CompareNoCase("JE") == 0) /* JEYE Tech Alarm */
		{
			bRes = RemoveFromJEYEBuffer(sAlarm_ID);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromJEYEBuffer\t"), sAlarm_ID);
	}

	/* ver ERS */
	try
	{
		if (sHeader.CompareNoCase("ERS") == 0) /* ERS Tech Alarm */
		{
			bRes = RemoveFromERSBuffer(sAlarm_ID);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromERSBuffer\t"), sAlarm_ID);
	}

	///////////////////// Call in ///////////////////////////////////
	try
	{
		if (sHeader.CompareNoCase("CI") == 0) /* Call in Tech Alarm */
		{
			bRes = RemoveFromEMASBuffer(sAlarm_ID);
			bRes = RemoveFromGlideBuffer(sAlarm_ID);
			bRes = RemoveFromJEYEBuffer(sAlarm_ID);

			bRes = RemoveFromSTBuffer(sAlarm_ID);
		}
	}

	catch(...)
	{
		log.InsertExceptionError(_T("RemoveFromJEYEBuffer\t"), sAlarm_ID);
	}
	/////////////////////////////////////////////////////////////////////////

	////////////////////////////////
	return bRes;
}

/* remove alarm from the current EMAS buffer */
bool CTechAlarmView::RemoveFromEMASBuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[nItem].alarm_id == alarm_id)
		{
			//remove the alarm record in local buffer
			pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	if (nSel >=0 )
	{
		return true;
	}

	else
	{
		return false;
	}
}

bool CTechAlarmView::RemoveFromEABuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer[nItem].alarm_id == alarm_id)
		{
			//remove the alarm record in local buffer
			pApp->pTechAlarmHandling->sTechAlarmEaBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	if (nSel >=0 )
	{
		return true;
	}

	else
	{
		return false;
	}
}

//jeye3 01/12/2005
/* remove alarm from the current JEYE buffer */
bool CTechAlarmView::RemoveFromJEYEBuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[nItem].alarm_id == alarm_id)
		{
			//remove the alarm record in local buffer
			pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	if (nSel >=0 )
	{
		return true;
	}

	else
	{
		return false;
	}
}

/* remove alarm from current Glide Buffer */
bool CTechAlarmView::RemoveFromGlideBuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[nItem].alarm_id == alarm_id)
		{
			pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	if (nSel >=0 )
	{
		return true; /* successfully delete the alarm from the buffer */
	}

	else
	{
		return false; /* the alarm is not found in the buffer */
	}
}

/* remove alarm from the current TTD Theshold buffer */  //yxb 11/09/2005
bool CTechAlarmView::RemoveFromTTDThresholdBuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].alarm_id == alarm_id)
		{
			//remove the alarm record in local buffer
			pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	if (nSel >=0 )
	{
		return true;
	}

	else
	{
		return false;
	}
}

void CTechAlarmView::EMASBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(TRUE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}

	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(TRUE);
		m_techAlarmClearBtn.EnableWindow(TRUE);
		return;
	}

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}
}

void CTechAlarmView::STBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(TRUE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}

	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(TRUE);
		m_techAlarmClearBtn.EnableWindow(TRUE);
		return;
	}

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}
}

void CTechAlarmView::JEYEBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(TRUE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}

	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(TRUE);
		m_techAlarmClearBtn.EnableWindow(TRUE);
		return;
	}

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}
}

void CTechAlarmView::GLIDEBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(TRUE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
	}

	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(TRUE);
		m_techAlarmClearBtn.EnableWindow(TRUE);
	}

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}
}

bool CTechAlarmView::SetEMASSourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceEmas== TRUE)
	{
		bRes = true;
	}

	return bRes;
}

bool CTechAlarmView::SetEASourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceEA == TRUE)
	{
		bRes = true;
	}

	return bRes;
}

bool CTechAlarmView::SetItptSourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceItpt == TRUE)
	{
		bRes = true;
	}

	return bRes;
}

bool CTechAlarmView::SetJEYESourceFilter()
{
	bool bRes(false);
	CString sEqtName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sEqtName = m_Filter.aAllEquipType.ElementAt(k).sName;
		if (sEqtName.CompareNoCase(_T("Junction Eyes")) == 0)
		{
			if ( m_Filter.bSourceAll == TRUE || m_Filter.bSourceJeye== TRUE)
			{
				if (m_Filter.aAllEquipType.ElementAt(k).nStatus == 1) // if this option is selected
					bRes = true;
				else
					bRes = false;
			}
			
			break;
		}
	}
	
	return bRes;
}

void CTechAlarmView::FilterEABuffer()
{
	int nEA_Size(-1);

	nEA_Size = pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize();

	for (int i=0; i<nEA_Size; i++)
	{
		FilterEAItem(pApp->pTechAlarmHandling->sTechAlarmEaBuffer.ElementAt(i));
	}
}

void CTechAlarmView::FilterItptBuffer()
{
	int nItpt_Size(-1);

	nItpt_Size = pApp->pTechAlarmHandling->sTechAlarmItptBuffer.GetSize();

	for (int i=0; i<nItpt_Size; i++)
	{
		FilterItptItem(pApp->pTechAlarmHandling->sTechAlarmItptBuffer.ElementAt(i));
	}
}

void CTechAlarmView::FilterEMASBuffer()
{
	int nEMAS_Size(-1);

	nEMAS_Size = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

	for (int i=0; i<nEMAS_Size; i++)
	{
		FilterEMASItem(pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.ElementAt(i));
	}
}

//jeye 01/12/2005
void CTechAlarmView::FilterJEYEBuffer()
{
	int nJEYE_Size(-1);

	nJEYE_Size = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();

	for (int i=0; i<nJEYE_Size; i++)
	{
		FilterJEYEItem(pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.ElementAt(i));
	}
}

void CTechAlarmView::FilterGLIDEBuffer()
{
	int nGLIDE_Size(-1);
	nGLIDE_Size = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize();

	for (int i=0; i<nGLIDE_Size; i++)
	{
		FilterGLIDEItem(pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.ElementAt(i));
	}
}

void CTechAlarmView::FilterTTDBuffer()
{
	int nSize(-1);
	nSize = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		FilterTTDThresholdItem(pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.ElementAt(i));
	}
}

void CTechAlarmView::SetEMASEquipFilter(CCM_Tech_Alarm_EMAS& stTechAlarm)
{
	CString sEqType, sAbbrev;

	if (stTechAlarm.alarm_id.GetLength() > 10)
	{
		sEqType = stTechAlarm.alarm_id;
		sEqType = sEqType.Mid(5, 3);

		for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
		{
			if (m_Filter.aAllEquipType[k].sSrc.CompareNoCase("EMAS") !=0)
				continue;
				
			if (m_Filter.aAllEquipType[k].nStatus == 1)
			{
				sAbbrev = m_Filter.aAllEquipType[k].sAbbrev;
				if (sAbbrev.Compare(sEqType) == 0) {
					stTechAlarm.bEquip = true;
					break;
				}
				else {
					stTechAlarm.bEquip = false;
				}
			}
			else
			{
				stTechAlarm.bEquip = false;
			}
		}
	}
}

/**
 * @brief Set bEquip flag for CCM_Tech_Alarm_EA struct
 *
 * @param stTechAlarm
 */
void CTechAlarmView::SetEAEquipFilter(CCM_Tech_Alarm_EA& stTechAlarm)
{
	CString sEqType, sAbbrev;
	bool isRCS(false);

	CString sTemp = stTechAlarm.alarm_id;

	//Extract alarm_id's system
	int nPos = sTemp.Find("_");
	if (nPos == -1)
	{
		log.Error("CTechAlarmView::SetEAEquipFilter()", "Invalid alarm_id: " + stTechAlarm.alarm_id);
		return;
	}
	if ((sTemp.Left(nPos) != "EA") && (sTemp.Left(nPos) != "PGS") && (sTemp.Left(nPos) != "RCS")) //WangDa modified for RCS
	{
		log.Error("CTechAlarmView::SetEAEquipFilter()", "Not EA alarm_id: " + stTechAlarm.alarm_id);
		return;
	}

	if (sTemp.Left(nPos) == "RCS"){				//WangDa added for RCS
// 		stTechAlarm.bEquip = true;
// 		return;
		isRCS = true;
	}

	sTemp = sTemp.Right(sTemp.GetLength()-nPos-1);

	//Extract alarm_id's equipment id
	nPos = sTemp.Find("_");
	if (nPos == -1)
	{
		log.Error("CTechAlarmView::SetEAEquipFilter()", "Invalid alarm_id: " + stTechAlarm.alarm_id);
		return;
	}
	nPos = sTemp.Find("_");
	if (nPos == -1)
	{
		log.Error("CTechAlarmView::SetEAEquipFilter()", "Invalid alarm_id: " + stTechAlarm.alarm_id);
		return;
	}
	sEqType = sTemp.Left(nPos);

	if (isRCS){
		sEqType = "REIF";
	}
	
	log.Message("CTechAlarmView::SetEAEquipFilter()", "Eqt type = " + sEqType);

	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		if (m_Filter.aAllEquipType[k].sSrc.CompareNoCase("EA") != 0)
			continue;

		if (m_Filter.aAllEquipType[k].nStatus == 1)
		{
			sAbbrev = m_Filter.aAllEquipType[k].sAbbrev;
			if (sAbbrev.CompareNoCase(sEqType) == 0) {
				stTechAlarm.bEquip = true;
				break;
			}
			else {
				stTechAlarm.bEquip = false;
			}
		}
		else
		{
			stTechAlarm.bEquip = false;
		}
	}
	//if (!stTechAlarm.bEquip)
	//{
		//log.Error("CTechAlarmView::SetEAEquipFilter()", "Equip type not found:" + sEqType);
	//}
}

bool CTechAlarmView::SetGLIDESourceFilter()
{
	bool bRes(false);
	CString sEqtName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sEqtName = m_Filter.aAllEquipType.ElementAt(k).sName;
		if ((sEqtName.CompareNoCase(_T("Junction Controller")) == 0)||(sEqtName.CompareNoCase(_T("Green Man Plus")) == 0))
		{
			if ( m_Filter.bSourceAll == TRUE || m_Filter.bSourceGlide== TRUE)
			{
				if (m_Filter.aAllEquipType.ElementAt(k).nStatus == 1) // if this option is selected
					bRes = true;
				else
					bRes = false;
			}

			break;
		}
	}

	return bRes;
}

void CTechAlarmView::FilterEMASItem(CCM_Tech_Alarm_EMAS &tech_alarm_emas)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_emas.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_emas.detectDate);
	if (!bTime)
		return;

	CString sID = tech_alarm_emas.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in emas alarm
	{
		if (m_Filter.bSourceAll == TRUE ||
			m_Filter.bSourcePublic== TRUE)
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInEmasFlag();
		if (!bEquip)
			return;
		InsertRecord(tech_alarm_emas);
	}
	else
	{
		/* Set Equip Flag */
		SetEMASEquipFilter(tech_alarm_emas);
		if (!tech_alarm_emas.bEquip)
			return;

		bSource = SetEMASSourceFilter();
		if (!bSource)
			return;
		InsertRecord(tech_alarm_emas);
	}
}

void CTechAlarmView::FilterEAItem(CCM_Tech_Alarm_EA &tech_alarm_ea)
{
	log.Trace("CTechAlarmView::FilterEAItem() starts", "tech_alarm = " + tech_alarm_ea.toString());
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_ea.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_ea.detectDate);
	if (!bTime)
		return;

	CString sID = tech_alarm_ea.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in ea alarm
	{
		//log.Message("CTechAlarmView::FilterEAItem()", "Call in alarm");
		if (m_Filter.bSourceAll == TRUE ||
			m_Filter.bSourcePublic== TRUE)
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInEaFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_ea);
	}
	else
	{
		//log.Message("CTechAlarmView::FilterEAItem()", "Normal alarm");
		/* Set Equip Flag */
		SetEAEquipFilter(tech_alarm_ea);
		if (!tech_alarm_ea.bEquip)
			return;

		bSource = SetEASourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_ea);
	}
	log.Trace("CTechAlarmView::FilterEAItem() ends", "");
}

void CTechAlarmView::FilterItptItem(CCM_Tech_Alarm_Itpt &tech_alarm_itpt)
{
	log.Trace("CTechAlarmView::FilterItptItem() starts", "tech_alarm = " + tech_alarm_itpt.toString());
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_itpt.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_itpt.detectDate);
	if (!bTime)
		return;

	CString sID = tech_alarm_itpt.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in itpt alarm
	{
		//log.Message("CTechAlarmView::FilterEAItem()", "Call in alarm");
		if (m_Filter.bSourceAll == TRUE ||
			m_Filter.bSourcePublic== TRUE)
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInEaFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_itpt);
	}
	log.Trace("CTechAlarmView::FilterItptItem() ends", "");
}

void CTechAlarmView::FilterJEYEItem(CCM_Tech_Alarm_JEYE& tech_alarm_jeye)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_jeye.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_jeye.detectDate);
	if (!bTime)
		return;

	CString sID = tech_alarm_jeye.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in jeye alarm
	{
		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE
		   )
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInJeyeFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_jeye);
	}
	else
	{
		bSource = SetJEYESourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_jeye);
	}
}

void CTechAlarmView::FilterGLIDEItem(CCM_Tech_Alarm_GLIDE& tech_alarm_glide)
{
	bool bFilter(false), bSource(false), bEquip(false);

	bool bTime(false);

	/* Set Zone Flag */
	bFilter = IsZoneMatched(tech_alarm_glide.zoneId);

	if (!bFilter)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_glide.detectDate);
	if (!bTime)
		return;

	CString sID = tech_alarm_glide.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in glide alarm
	{
		bEquip = GetCallInGlideFlag();

		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE

		   )
		{
			if (bEquip == true)
				bSource = true;
		}
	}

	else
	{
		/* Set Source Flag*/
		bSource = SetGLIDESourceFilter();
	}

	if (!bSource)
		return;

	InsertRecord(tech_alarm_glide);
}

void CTechAlarmView::FilterTTDThresholdItem(CCM_Tech_Alarm_TTDThreshold &tech_alarm_ttdThreshold)
{
	bool bZone(false), bSource(false), bTime(false), bEquip(false);

	bSource = IsSourceMatched();
	if (!bSource)
		return;

	bZone = IsZoneMatched(tech_alarm_ttdThreshold.zoneId);
	if (!bZone)
		return;

	bTime = IsAlarmStartTimeMatch(tech_alarm_ttdThreshold.detectDate);
	if (!bTime)
		return;

	bEquip = IsTTDThresholdEquipMatched();
	if (!bEquip)
		return;

	InsertRecord(tech_alarm_ttdThreshold);
}

void CTechAlarmView::DeleteFromList(CString alarm_id)
{
	CReportCtrl *pList = &m_TechAlarmList;
	CString temp_id;

	int nRecSize = pList->GetItemCount();

	for (int i=0; i<nRecSize; i++)
	{
		temp_id = pList->GetItemText(i, ALARM_ID_POS);
		if (temp_id.CompareNoCase(alarm_id) == 0)
		{
			pList->DeleteItem(i);
			break;
		}
	}

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

bool CTechAlarmView::ReloadTechAlarm()
{
	long res(0);
	CReportCtrl *pList=&m_TechAlarmList;

	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();
	int sortedCol = pList->m_wndHeader.GetSortedColumn();
	BOOL ascending = pList->m_wndHeader.IsSortAscending();

	res = pApp->pTechAlarmHandling->GetCurrentTechnicalAlarm();

	pList->Sort(sortedCol, ascending);
	pList->SetRedraw(TRUE);

	if (res == 1)
		return true;
	else
		return false;
	//	Invalidate(TRUE);
}

bool CTechAlarmView::IsZoneMatched(BYTE zoneID)
{
	bool bRes(false);
	if ((m_Filter.bZoneAll == TRUE) && (m_Filter.bEACAll == TRUE))
	{
		bRes = true;
	}
	else
	{
		if (m_Filter.bZone1 == TRUE)
		{
			if (zoneID == 1)
				bRes = true;
		}

		if (m_Filter.bZone2 == TRUE)
		{
			if (zoneID == 2)
				bRes = true;
		}

		if (m_Filter.bZone3 == TRUE)
		{
			if (zoneID == 3)
				bRes = true;
		}

		if (m_Filter.bZone4 == TRUE)
		{
			if (zoneID == 4)
				bRes = true;
		}

		if (m_Filter.bZone5 == TRUE)
		{
			if (zoneID == 5)
				bRes = true;
		}

		if (m_Filter.bZone6 == TRUE)
		{
			if (zoneID == 6)
				bRes = true;
		}

		if (m_Filter.bZoneTunnel == TRUE)
		{
			if (zoneID == TUNNEL_ZONE)
				bRes = true;
		}

		if (m_Filter.bZoneCtlRoom == TRUE)
		{
			if (zoneID == CONTROL_ROOM)
				bRes = true;
		}

		if (m_Filter.bZoneFCT == TRUE)
		{
			if (zoneID == FCT_ZONE)
				bRes = true;
		}
		if (m_Filter.bZoneWVT == TRUE){
			if (zoneID == WVT_ZONE)
				bRes = true;
		}
		if (m_Filter.bZoneSGT == TRUE){
			if (zoneID == SGT_ZONE)
				bRes = true;
		}

		if (m_Filter.bEAC50 == TRUE){
			if (zoneID == EAC_50)
				bRes = true;
		}
		
		if (m_Filter.bEAC51 == TRUE){
			if (zoneID == EAC_51)
				bRes = true;
		}
		
		if (m_Filter.bEAC52 == TRUE){
			if (zoneID == EAC_52)
				bRes = true;
		}
		
		if (m_Filter.bEAC53 == TRUE){
			if (zoneID == EAC_53)
				bRes = true;
		}
		
		if (m_Filter.bEAC54 == TRUE){
			if (zoneID == EAC_54)
				bRes = true;
		}
		
		if (m_Filter.bEAC55 == TRUE){
			if (zoneID == EAC_55)
				bRes = true;
		}
		
		if (m_Filter.bEAC56 == TRUE){
			if (zoneID == EAC_56)
				bRes = true;
		}
		
		if (m_Filter.bEAC57 == TRUE){
			if (zoneID == EAC_57)
				bRes = true;
		}
		
		if (m_Filter.bEAC58 == TRUE){
			if (zoneID == EAC_58)
				bRes = true;
		}
		
		if (m_Filter.bEAC59 == TRUE){
			if (zoneID == EAC_59)
				bRes = true;
		}
	}

	return bRes;
}

void CTechAlarmView::DeleteDueAlarmFromTTDThresholdBuffer()
{
	CString sMsg, sFlag, alarm_id;

	if (pApp->pTechAlarmHandling == NULL)
		return;

	try
	{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			sFlag = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].UMH_send_flag;
			// delete immediately
			if (pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].status == "CLOSED"
					&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0 || sFlag.CompareNoCase("") == 0) )
			{
#ifdef ENABLE_LOG
				long clrDate = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].clearDate;
				sMsg.Format("DeleteDueAlarmFromTTDThresholdBuffer--> TTDThreadhold Alarm :%s, Clear Time: %s, Zone ID: %d",
						pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].alarm_id,
						CMappingBuffer::ConvertTimeToString(clrDate),
						pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].zoneId);
				log.InsertLog(_T("alarm"), sMsg, _T("\n"));
#endif
				alarm_id = pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[nItem].alarm_id;
				pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.RemoveAt(nItem);

				//remove the alert record in report list
				DeleteFromList(alarm_id);
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromTTDThresholdBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

void CTechAlarmView::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();
}

BOOL CTechAlarmView::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CTechAlarmView::OnPrint(CDC* pDC, CPrintInfo* pInfo)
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

		stColumn.sColumn = "Start Time";
		stColumn.iTab = 90;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "End Time";
		stColumn.iTab = 90;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Alarm ID";
		stColumn.iTab = 90;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Description";
		stColumn.iTab = 140;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Source";
		stColumn.iTab = 60;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Zone";
		stColumn.iTab = 30;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Status";
		stColumn.iTab = 80;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_TechAlarmList;

		int i = 0;
		int iStart = m_PrntReport.iLineInPage * (pInfo->m_nCurPage - 1);
		int iEnd = iStart + m_PrntReport.iLineInPage;
		if (iEnd > pList->GetItemCount()) iEnd = pList->GetItemCount();

		CString str;
		CArray <CString, CString> aLine;
		for (i = iStart; i < iEnd; i++) {
			aLine.RemoveAll();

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
			str = pList->GetItemText(i, 6);
			aLine.Add(str);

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

void CTechAlarmView::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_TechAlarmList;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sHeader, sTime, sSpc = "                    ";
	CTime myTime = CTime::GetCurrentTime();
	sTime = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "<" + sTime + ">";
	sHeader += sSpc + "Records: " + m_sCount;

	m_PrntReport.sHeader = sHeader;

	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}

void CTechAlarmView::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/tech_alarm.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

void CTechAlarmView::OnHelpFinder()
{
	OnHelp();
}

void CTechAlarmView::OnContextHelp()
{
	OnHelp();
}

void CTechAlarmView::OnRemoveSending()
{
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0)
		return;

	int nCount = pList->GetSelectedCount();
	if (nCount > pApp->GetMaximumTechAlarmSel())
	{
		CString sMsg;
		sMsg.Format("Maximum number of technical alarms allowed for one time is: %d, please select less alarms!", pApp->GetMaximumTechAlarmSel());

		IWErrorMsgDlg dlg;
		dlg.m_sMsg = sMsg;
		dlg.DoModal();

		return;
	}

	SendMultitiRemoveSending();
}

void CTechAlarmView::SetRemoveSendingButtonStatus()
{
	CReportCtrl *pList=&m_TechAlarmList;

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("REMOVE_UMH_SEND") == FALSE)
	{
		GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);
		return;
	}

	CString alarm_flag;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(TRUE);

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);
		alarm_flag = pList->GetItemText(nSel, FLAG_POS);

		if (alarm_flag.CompareNoCase("E") != 0)
		{
			GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);
			break;
		}
	}
}

void CTechAlarmView::SetViewGisButtonStatus()
{
	int nCount = m_TechAlarmList.GetSelectedItemCount();
	if (nCount == 1) // one item selected
	{
		int pos = m_TechAlarmList.GetFirstSelectedItem();
		CString alarmId = m_TechAlarmList.GetItemText(pos, ALARM_ID_POS);
		int pos2 = alarmId.Find("_");
		
		//Specical handling for EA
		if ((alarmId.Left(pos2).CompareNoCase("EA") == 0) ||
				(alarmId.Left(pos2).CompareNoCase("PGS") == 0) ||
				(alarmId.Left(pos2).CompareNoCase("RCS") == 0)){
			CArray<CCM_Tech_Alarm_EA, CCM_Tech_Alarm_EA>& buffer = pApp->pTechAlarmHandling->sTechAlarmEaBuffer;
			int nEA_Size = buffer.GetSize();
			for (int i =0; i < nEA_Size; ++i)
			{
				if (alarmId == buffer.ElementAt(i).alarm_id) {
					CString equipType = EquipIdParser::GetEaEquipType(buffer.ElementAt(i).equipmentId);
					//Only Detection camera and surveillance camera can be shown
					if ((equipType == "DCAM") || (equipType == "SURV") ||
							(equipType == "RVMS") || (equipType == "CVMS") ||
							(equipType == "VMS1") || (equipType == "VMS2"))
						m_ViewGIS.EnableWindow(TRUE);
					else
						m_ViewGIS.EnableWindow(FALSE);
				}
			}
		}
		else											//WangDa fixed bug for ViewGIS for technical alarm
		{
			m_ViewGIS.EnableWindow(TRUE);
		}
	}
	else // more than one item is selected
	{
		GetDlgItem(IDC_VIEW_GIS)->EnableWindow(FALSE);
		return;
	}
}

void CTechAlarmView::SetAckButtonStatus()
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString status_flag;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	GetDlgItem(IDC_ACK)->EnableWindow(TRUE);

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("MANAGE_TECH_ALARM") == FALSE)
	{
		GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
		return;
	}

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

		// User Profile Verification, If Not the Zone Operator,
		// shall disable all the function button.
		if (IsZoneOperatorValid(tAlarmID) == false)
		{
			GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
			break;
		}

		if (tAlarmID.Left(2).Compare("EM") == 0)
		{
			if (pFrame->bCurrentEmas_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}

		/*Glide Link Down, don't allow GLIDE control */
		if (tAlarmID.Left(2).Compare("GL") == 0)
		{
			if (pFrame->bCurrentGlide_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}

		if (tAlarmID.Left(2).Compare("JE") == 0 && tAlarmID.Compare("JE_JE_IT_CLNK_JE_LF") != 0)
		{
			if (pFrame->bCurrentJeye_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}

		if (tAlarmID.Left(2).Compare("ST") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0 )	
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}
		if (tAlarmID.Left(3).Compare("WVT") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0)    //WangDa added for WVT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}
		if (tAlarmID.Left(3).Compare("SGT") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0)    //Zhenbiao added for SGT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}
		/* ver ERS */
		if (tAlarmID.Left(3).Compare("ERS") == 0 && tAlarmID.Compare("ERS_ERS_IT_CLNK_ERS_LNK") != 0)
		{
			if (pFrame->bCurrentERS_Status == false)
			{
				GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
				break;
			}
		}

		status_flag = pList->GetItemText(nSel, STATUS_POS);

		if (status_flag.CompareNoCase("OPEN") != 0)
		{
			GetDlgItem(IDC_ACK)->EnableWindow(FALSE);
			break;
		}
	}
}

void CTechAlarmView::SetFalseButtonStatus()
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString status_flag;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(TRUE);

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("MANAGE_TECH_ALARM") == FALSE)
	{
		GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
		return;
	}

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

		// User Profile Verification, If Not the Zone Operator,
		// shall disable all the function button.
		if (IsZoneOperatorValid(tAlarmID) == false)
		{
			GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
			break;
		}

		if (tAlarmID.Left(2).Compare("EM") == 0)
		{
			if (pFrame->bCurrentEmas_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}

		/*Glide Link Down, don't allow GLIDE control */
		if (tAlarmID.Left(2).Compare("GL") == 0)
		{
			if (pFrame->bCurrentGlide_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}

		/*Jeye Link Down, don't allow JEYE control */
		if (tAlarmID.Left(2).Compare("JE") == 0 && tAlarmID.Compare("JE_JE_IT_CLNK_JE_LF") != 0)
		{
			if (pFrame->bCurrentJeye_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}

		if (tAlarmID.Left(2).Compare("ST") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0) {			
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}
		
		if (tAlarmID.Left(3).Compare("WVT") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0)//WangDa added for WVT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}

		if (tAlarmID.Left(3).Compare("SGT") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0)//Zhenbiao added for SGT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}
		/* ver ERS */
		if (tAlarmID.Left(3).Compare("ERS") == 0 && tAlarmID.Compare("ERS_ERS_IT_CLNK_ERS_LNK") != 0) {
			if (pFrame->bCurrentERS_Status == false)
			{
				GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
				break;
			}
		}

		status_flag = pList->GetItemText(nSel, STATUS_POS);

		if (status_flag.CompareNoCase("ACK") != 0)
		{
			GetDlgItem(IDC_FALSE_ALARM)->EnableWindow(FALSE);
			break;
		}
	}
}

void CTechAlarmView::SetClearButtonStatus()
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString status_flag;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	GetDlgItem(IDC_CLEAR)->EnableWindow(TRUE);

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("MANAGE_TECH_ALARM") == FALSE)
	{
		GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
		return;
	}

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

		// User Profile Verification, If Not the Zone Operator,
		// shall disable all the function button.
		if (IsZoneOperatorValid(tAlarmID) == false)
		{
			GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
			break;
		}

		if (tAlarmID.Left(2).Compare("EM") == 0)
		{
			if (pFrame->bCurrentEmas_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}

		/*Glide Link Down, don't allow GLIDE control */
		if (tAlarmID.Left(2).Compare("GL") == 0)
		{
			if (pFrame->bCurrentGlide_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}

		/*Jeye Link Down, don't allow JEYE control */
		if (tAlarmID.Left(2).Compare("JE") == 0 && tAlarmID.Compare("JE_JE_IT_CLNK_JE_LF") != 0)
		{
			if (pFrame->bCurrentJeye_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}

		if ((tAlarmID.Left(2).Compare("ST") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0) )
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}
		if ( tAlarmID.Left(3).Compare("WVT") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0)   //WangDa added for WVT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}

		if ( tAlarmID.Left(3).Compare("SGT") == 0 && tAlarmID.Compare("ST_ST_IT_CLNK_ST_LNK") != 0)   //Zhenbiao added for SGT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}
		/* ver ERS */
		if (tAlarmID.Left(3).Compare("ERS") == 0 && tAlarmID.Compare("ERS_ERS_IT_CLNK_ERS_LNK") != 0)
		{
			if (pFrame->bCurrentERS_Status == false)
			{
				GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
				break;
			}
		}

		status_flag = pList->GetItemText(nSel, STATUS_POS);

		if (status_flag.CompareNoCase("ACK") != 0)
		{
			GetDlgItem(IDC_CLEAR)->EnableWindow(FALSE);
			break;
		}
	}
}

void CTechAlarmView::SendMultiAlarmAck()
{
	CString sAlarmID;
	CReportCtrl *pList=&m_TechAlarmList;
	POSITION pos = pList->GetFirstSelectedItemPosition();
	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);
		sAlarmID=pList->GetItemText(nSel, ALARM_ID_POS);

		try{
			pApp->pTechAlarmHandling->SendAckTechAlarm(sAlarmID);
		}
		catch(...)
		{
			log.InsertExceptionError("CTechAlarmView::SendMultiAlarmAck", sAlarmID);
		}
	}

	m_techAlarmAckBtn.EnableWindow(FALSE);
	m_techAlarmFalseBtn.EnableWindow(TRUE);
	m_techAlarmClearBtn.EnableWindow(TRUE);
}

void CTechAlarmView::SendMultitiRemoveSending()
{
	CString m_ClrTechAlarmRec="";
	CReportCtrl *pList=&m_TechAlarmList;
	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	POSITION pos = pList->GetFirstSelectedItemPosition();

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		CString temp = pList->GetItemText(nSel, ALARM_ID_POS);

		try{
			pClient->UMH_CancelSending(pApp->sUserID, temp);
		}

		catch(...)
		{
			CString sMsg;
			sMsg.Format("alarm id: %s", temp);
			log.InsertExceptionError(_T("CTechAlarmView::SendMultitiRemoveSending"), sMsg);
		}
	}

	/* After clear is pressed, disable the clear button */
	m_techAlarmClearBtn.EnableWindow(FALSE);
}

void CTechAlarmView::SendMultiFalse()
{
	CString m_ClrTechAlarmRec="";
	CReportCtrl *pList=&m_TechAlarmList;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		m_ClrTechAlarmRec=pList->GetItemText(nSel, ALARM_ID_POS);

		try{
			pApp->pTechAlarmHandling->TechAlarm_False(m_ClrTechAlarmRec);
		}

		catch(...)
		{
			log.InsertExceptionError("CTechAlarmView::SendMultiFalse", m_ClrTechAlarmRec);
		}
	}
}

void CTechAlarmView::SendMultiClear()
{
	CString m_ClrTechAlarmRec="";
	CReportCtrl *pList=&m_TechAlarmList;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		m_ClrTechAlarmRec=pList->GetItemText(nSel, ALARM_ID_POS);

		try{
			pApp->pTechAlarmHandling->ClearTechnicalAlarm(m_ClrTechAlarmRec);
		}

		catch(...)
		{
			CString sMsg;
			sMsg.Format("alarm id: %s", m_ClrTechAlarmRec);
			log.InsertExceptionError(_T("CTechAlarmView::SendMultiClear"), sMsg);
		}
	}

	/* After clear is pressed, disable the clear button */
	m_techAlarmClearBtn.EnableWindow(FALSE);
}

bool CTechAlarmView::GetCallInEmasFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(EMAS)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmView::GetCallInEaFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(EA)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmView::GetCallInItptFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(ITPT)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

// jeye3 01/12/2005
bool CTechAlarmView::GetCallInJeyeFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(JEYE)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmView::GetCallInGlideFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(GLIDE)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

// update the Tech Alarm List from UMH,
// State can be "N" not sent, "W" wating for ack, "S" Sent, "E" exception

void CTechAlarmView::UpdateTechAlarmListFromUMH(CString alarm_id, CString sState)
{
	int nSize = m_TechAlarmList.GetItemCount();
	CString list_alarm_id;
	for (int i=0; i<nSize; i++)
	{
		list_alarm_id = m_TechAlarmList.GetItemText(i, ALARM_ID_POS);

		if (list_alarm_id.CompareNoCase(alarm_id) == 0)
		{
			m_TechAlarmList.SetItemText(i, FLAG_POS, sState);
			break;
		}
	}
}

void CTechAlarmView::SetUMHFlag(CString sCur, CString sNew)
{
	// update the buffer first
	log.InsertLog(_T("UMH"), _T("CTechAlarmView::SetUMHFlag"), _T("start"));
	int nSize;
	CString sTemp;
	sTemp.Format("current status: %s, new status: %s", sCur, sNew);
	log.InsertLog(_T("UMH"), _T("CTechAlarmView::SetUMHFlag"), sTemp);
	nSize = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

	// update the EMAS Buffer
	for (int i=0; i<nSize; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
		{
			pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.ElementAt(i).UMH_send_flag = sNew;
		}
	}

	// update the EA Buffer
	for (i=0; i<nSize; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
		{
			pApp->pTechAlarmHandling->sTechAlarmEaBuffer.ElementAt(i).UMH_send_flag = sNew;
		}
	}

	// update the GLIDE Buffer
	nSize = pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize();

	for (i=0; i<nSize; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
		{
			pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.ElementAt(i).UMH_send_flag = sNew;
		}
	}

	// update the JEYE Buffer
	nSize = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();
	for (i=0; i<nSize; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
		{
			pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.ElementAt(i).UMH_send_flag = sNew;
		}
	}

	// update the ST Buffer
	nSize = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();
	for (i=0; i<nSize; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
		{
			pApp->pTechAlarmHandling->sTechAlarmSTBuffer.ElementAt(i).UMH_send_flag = sNew;
		}
	}

	// update the List
	nSize = m_TechAlarmList.GetItemCount();
	CString sFlag;
	for (i = 0; i<nSize; i++)
	{
		sFlag = m_TechAlarmList.GetItemText(i, FLAG_POS);

		if (sFlag.CompareNoCase(sCur) == 0)
		{
			m_TechAlarmList.SetItemText(i, FLAG_POS, sNew);
		}
	}

	log.InsertLog(_T("UMH"), _T("CTechAlarmView::SetUMHFlag"), _T("end"));
}

BOOL CTechAlarmView::IsItemAllowSaveAgain(int nSel)
{
	CReportCtrl *pList=&m_TechAlarmList;

	CString status = pList->GetItemText(nSel, STATUS_POS);
	CString flag = pList->GetItemText(nSel, FLAG_POS);

	if(
			(status.CompareNoCase("Ack") == 0)
			&&
			(flag.CompareNoCase("N") == 0)
	  )
		return TRUE;
	else
		return FALSE;
}

bool CTechAlarmView::IsAlarmStartTimeMatch(long nStartTime)
{
	// from time --> to time both empty.
	if (
			(m_Filter.start_time == 0)
			&&
			(m_Filter.end_time == 0)
	   )
	{
		return true;
	}

	else {
		if(
				(nStartTime >= m_Filter.start_time)
				&&
				(nStartTime <= m_Filter.end_time)
		  )
			return true;
		else
			return false;
	}
}

bool CTechAlarmView::CheckSentToUMHMenu(int nSel)
{
	CReportCtrl *pList=&m_TechAlarmList;
	CString alarm_state = pList->GetItemText(nSel, STATUS_POS);
	CString alarm_flag = pList->GetItemText(nSel, FLAG_POS);
	CString alarm_id = pList->GetItemText(nSel, ALARM_ID_POS);

	bool res(false);

	//check profile
	CFunctionControl m_FunctionControl;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if (m_FunctionControl.IsFunctionValid("MANAGE_TECH_ALARM") == FALSE)
				return false;
			break;
		case FALLBACK_MODE:
			return false;
			break;
	}

	// check the combined status and flag.
	if(
			(alarm_state.CompareNoCase("ACK") == 0 && alarm_flag.CompareNoCase("N") == 0 )
			||
			(alarm_state.CompareNoCase("CLOSED") == 0 && alarm_flag.CompareNoCase("N") == 0 )
	  )
	{
		res = true;
	}

	if((alarm_id.CompareNoCase("JE_JE_IT_CLNK_JE_LF") ==0 && !pFrame->m_Link_Send_Status.JEYE_Link_Status )
			||
			(alarm_id.CompareNoCase("FCT_FCT_IT_CLNK_FCT_LNK") ==0 && !pFrame->m_Link_Send_Status.FCT_Link_Status )
			||
			(alarm_id.CompareNoCase("WVT_WVT_IT_CLNK_WVT_LNK") ==0 && !pFrame->m_Link_Send_Status.FCT_Link_Status ) 
			||
			(alarm_id.CompareNoCase("ST_ST_IT_CLNK_ST_LNK") ==0 && !pFrame->m_Link_Send_Status.FCT_Link_Status )		//WangDa modified for WVT version 
			||
			(alarm_id.CompareNoCase("SGT_SGT_IT_CLNK_SGT_LNK") ==0 && !pFrame->m_Link_Send_Status.FCT_Link_Status )		//Zhenbiao modified for SGT version 
			||
			(alarm_id.Left(3).CompareNoCase("ERS") == 0)/* ver ERS */

	  ) res = false ;

	return res;
}

void CTechAlarmView::ShowEMASAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_emas = pApp->pTechAlarmHandling->sTechAlarmEmasBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::ShowEAAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmEaBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_ea = pApp->pTechAlarmHandling->sTechAlarmEaBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::ShowItptAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmItptBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmItptBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_itpt = pApp->pTechAlarmHandling->sTechAlarmItptBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::ShowJEYEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_jeye =
				pApp->pTechAlarmHandling->sTechAlarmJeyeBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::ShowGLIDEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);
	pdlg->SetType(type);
	for (int i=0; i<(pApp->pTechAlarmHandling->sTechAlarmGlideBuffer.GetSize());i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_glide =
				pApp->pTechAlarmHandling->sTechAlarmGlideBuffer[i];
			break;
		}
	}

	//if (m_pdlg->GetSafeHwnd() == 0)
	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);

	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::ShowTTDThresholdDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);
	pdlg->SetType(type);

	for (int i=0; i<(pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer.GetSize());i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[i].alarm_id
				== tAlarmID)
		{
			pdlg->tech_alarm_ttdthreshold =
				pApp->pTechAlarmHandling->sTechAlarmTTDThresholdBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

bool CTechAlarmView::IsSourceMatched()
{
	if (m_Filter.bSourceAll == TRUE)
		return true;

	if (m_Filter.bSourceEmas == TRUE)
	{
		return true;
	}

	return false;
}

// this is to check whether ttd threshold is selected
bool CTechAlarmView::IsTTDThresholdEquipMatched()
{
	CString sName;
	int res;

	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("TTD Threshold") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

/**
  Update the Button Status when Alarm status changed
  01/06/2006
  Yang xiaobo
*/
void CTechAlarmView::UpdateButtonStatus()
{
	SetRemoveSendingButtonStatus();
	SetViewGisButtonStatus();
	SetAckButtonStatus();
	SetFalseButtonStatus();
	SetClearButtonStatus();
}

/////////////////////// Short Tunnel function start ///////////////////////////////

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_ST tech_alarm_ST)
{
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = 0;
	CString m_sZone;
	COLORREF bCurColor;
	bool bRes = false;
	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ST.zoneId);
	if(tech_alarm_ST.alarm_id.Left(2) == "ST"){						//WangDa added for WVT version
		m_sZone = "ST";
	}
	bRes = SearchTechAlarmViewList(tech_alarm_ST.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if( (tech_alarm_ST.status == "OPEN")  && (tech_alarm_ST.clearDate == 0) )
	{
		bCurColor = RGB(255, 0, 0);
		pFrame->SetAlarm(true);
	}

	else
	{
		bCurColor = RGB(0, 0, 0);
	}

	pList->InsertItem(nSel,
			bCurColor,
			CMappingBuffer::ConvertTimeToString(tech_alarm_ST.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ST.clearDate),
			tech_alarm_ST.alarm_id,
			tech_alarm_ST.desc,
			tech_alarm_ST.source,
			m_sZone,
			tech_alarm_ST.status,
			tech_alarm_ST.UMH_send_flag,
			tech_alarm_ST.sDup,
			_T(""));

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

bool CTechAlarmView::RemoveFromSTBuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].alarm_id == alarm_id)
		{
			//remove the alarm record in local buffer
			pApp->pTechAlarmHandling->sTechAlarmSTBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	if (nSel >=0 )
	{
		return true;
	}

	else
	{
		return false;
	}
}

void CTechAlarmView::SetSTBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(TRUE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}

	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(TRUE);
		m_techAlarmClearBtn.EnableWindow(TRUE);
		return;
	}

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}
}

bool CTechAlarmView::SetSTSourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceST == TRUE)
	{
		bRes = true;
	}

	return bRes;
}

void CTechAlarmView::FilterSTBuffer()
{
	int nST_Size(-1);

	nST_Size = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();

	for (int i=0; i<nST_Size; i++)
	{
		FilterSTItem(pApp->pTechAlarmHandling->sTechAlarmSTBuffer.ElementAt(i));
	}
}

//Zhenbiao updated for SGT
void CTechAlarmView::SetSTEquipFilter(CCM_Tech_Alarm_ST& stTechAlarm)        //WangDa added for WVT version
{
	CString sEqType, sEqtSrc, sAbbrev, sSource;
	bool isFCTSource(false), isWVTSource(false), isSGTSource(false);

	if (stTechAlarm.alarm_id.GetLength() > 10)
	{
		sEqType = stTechAlarm.alarm_id;

		//Extract alarm_id's equipment id
		int nPos = stTechAlarm.alarm_id.Find("_");
		sEqtSrc = stTechAlarm.alarm_id.Left(nPos);

		if (sEqtSrc.CompareNoCase("ST") == 0)
		{
			stTechAlarm.bEquip = true;
			return;
		}

		CString withoutSrc = sEqType.Right(stTechAlarm.alarm_id.GetLength() - nPos -1);
		nPos = withoutSrc.Find("_");
		sEqType = withoutSrc.Left(nPos);

		for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
		{
			isFCTSource = m_Filter.aAllEquipType[k].sSrc.CompareNoCase("FCT") == 0;
			isWVTSource = m_Filter.aAllEquipType[k].sSrc.CompareNoCase("WVT") == 0;
			isSGTSource = m_Filter.aAllEquipType[k].sSrc.CompareNoCase("SGT") == 0;

			if (!(isFCTSource || isWVTSource || isSGTSource))
				continue;

			if (m_Filter.aAllEquipType[k].nStatus == 1)
			{
				if(m_Filter.aAllEquipType[k].sAbbrev.GetLength()>4)
					sAbbrev = m_Filter.aAllEquipType[k].sAbbrev.Left(4);
				else
					sAbbrev = m_Filter.aAllEquipType[k].sAbbrev;

				sSource = m_Filter.aAllEquipType[k].sSrc;

				if (sEqType.Right(1) =="_" ) //in case of "TS_"
				{
					sEqType = sEqType.Left(3);
				}
				if (sEqType.Mid(2,1) == "_") //in case of "JFN_"
				{
					CString aa = sEqType;
					sEqType = sEqType.Left(2);
				}
				if ((sAbbrev.Compare(sEqType) == 0) && (sSource.CompareNoCase(sEqtSrc) == 0)) {
					stTechAlarm.bEquip = true;
					break;
				}
				else {
					stTechAlarm.bEquip = false;
				}
			}
			else
			{
				stTechAlarm.bEquip = false;
			}
		}
	}
}

void CTechAlarmView::FilterSTItem(CCM_Tech_Alarm_ST &tech_alarm_ST)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_ST.zoneId);
	if (!bZone)
		return;
	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_ST.detectDate);
	if (!bTime)
		return;
	CString sID = tech_alarm_ST.alarm_id;
	sID = sID.Left(2);
	if (sID == "ST")
	{
		InsertRecord(tech_alarm_ST);
	}
	if (sID == "CI") //  call in ST alarm
	{
		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE
		   )
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInSTFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_ST);
	}
	else
	{	
		SetSTEquipFilter(tech_alarm_ST);
		if (!tech_alarm_ST.bEquip)						//WangDa added for WVT
			return;

		bSource = SetSTSourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_ST);
	}
}

bool CTechAlarmView::GetCallInSTFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(FCT)") == 0 || sName.CompareNoCase("CALL IN(WVT)") || sName.CompareNoCase("CALL IN(SGT)"))//Zhenbiao modified for SGT version
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	return (res != 0);
}

void CTechAlarmView::ShowSTAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_ST = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::DeleteDueAlarmFromSTBuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmSTBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			// delete immediately
			sFlag = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].UMH_send_flag;

			if (pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].status == "CLOSED"
					&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0) )
			{
				{
#ifdef ENABLE_LOG
					//remove the alarm record in local buffer

					long clrDate = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].clearDate;
					sMsg.Format("DeleteDueAlarmFromSTBuffer--> ST Tech Alarm: %s, Clear Time: %s, Zone ID: %d",
							pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].alarm_id,
							CMappingBuffer::ConvertTimeToString(clrDate),
							pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].zoneId);
					log.InsertLog(_T("alarm"), sMsg, _T("\n"));
#endif

					alarm_id = pApp->pTechAlarmHandling->sTechAlarmSTBuffer[nItem].alarm_id;
					pApp->pTechAlarmHandling->sTechAlarmSTBuffer.RemoveAt(nItem);

					//remove the alert record in report list
					DeleteFromList(alarm_id);
					UpdateData(FALSE);
				}
			}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromSTBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

/////////////////////// Short Tunnel function end ////////////////////////

///////////////////////// /////////////////////////////////////////////////////
//                          /* ver ERS * /                                   //
///////////////////////////////////////////////////////////////////////////////

void CTechAlarmView::InsertRecord(CCM_Tech_Alarm_ERS tech_alarm_ers)
{
	CReportCtrl *pList=&m_TechAlarmList;
	int nSel = 0;
	CString m_sZone;
	COLORREF bCurColor;
	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ers.zoneId);

	bool bRes = SearchTechAlarmViewList(tech_alarm_ers.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if( (tech_alarm_ers.status == "OPEN")  && (tech_alarm_ers.clearDate == 0) )
	{
		bCurColor = RGB(255, 0, 0);
		pFrame->SetAlarm(true);
	}

	else
	{
		bCurColor = RGB(0, 0, 0);
	}

	pList->InsertItem(nSel,
			bCurColor,
			CMappingBuffer::ConvertTimeToString(tech_alarm_ers.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ers.clearDate),
			tech_alarm_ers.alarm_id,
			tech_alarm_ers.desc,
			tech_alarm_ers.source,
			m_sZone,
			tech_alarm_ers.status,
			tech_alarm_ers.UMH_send_flag,
			tech_alarm_ers.sDup,
			_T(""));

	int nRec = m_TechAlarmList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

bool CTechAlarmView::RemoveFromERSBuffer(CString alarm_id)
{
	int nSel(-1);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmERSBuffer.GetSize();

	for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		time_t tm;
		time(&tm);
		if (pApp->pTechAlarmHandling->sTechAlarmERSBuffer[nItem].alarm_id == alarm_id)
		{
			//remove the alarm record in local buffer
			pApp->pTechAlarmHandling->sTechAlarmERSBuffer.RemoveAt(nItem);
			nSel = nItem;
			break;
		}
	}

	return (nSel >= 0);
}

void CTechAlarmView::DeleteDueAlarmFromERSBuffer()
{
	CString sMsg, sFlag, alarm_id;
	if (pApp->pTechAlarmHandling == NULL)
		return;

	try{
		int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmERSBuffer.GetSize();

		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			time_t tm;
			time(&tm);

			if (pApp->pTechAlarmHandling->sTechAlarmERSBuffer[nItem].status == "CLOSED"
				)
				{
					{
#ifdef ENABLE_LOG
						//remove the alarm record in local buffer
						long clrDate = pApp->pTechAlarmHandling->sTechAlarmERSBuffer[nItem].clearDate;
						sMsg.Format("DeleteDueAlarmFromERSBuffer--> ERS Tech Alarm: %s, Clear Time: %s, Zone ID: %d",
								pApp->pTechAlarmHandling->sTechAlarmERSBuffer[nItem].alarm_id,
								CMappingBuffer::ConvertTimeToString(clrDate),
								pApp->pTechAlarmHandling->sTechAlarmERSBuffer[nItem].zoneId);
						log.InsertLog(_T("alarm"), sMsg, _T("\n"));
#endif
						alarm_id = pApp->pTechAlarmHandling->sTechAlarmERSBuffer[nItem].alarm_id;
						pApp->pTechAlarmHandling->sTechAlarmERSBuffer.RemoveAt(nItem);
						//remove the alert record in report list
						DeleteFromList(alarm_id);
					}
				}
		}
	}
	catch(...){
		log.InsertExceptionError(_T("CTechAlarmView::DeleteDueAlarmFromSTBuffer()"), _T("Exception occur"));
		log.InsertLog(_T("Exception"), sMsg, _T("\n"));
	}
}

void CTechAlarmView::FilterERSBuffer()
{
	int nST_Size(-1);

	nST_Size = pApp->pTechAlarmHandling->sTechAlarmERSBuffer.GetSize();

	for (int i=0; i<nST_Size; i++)
	{
		FilterERSItem(pApp->pTechAlarmHandling->sTechAlarmERSBuffer.ElementAt(i));
	}
}

void CTechAlarmView::FilterERSItem(CCM_Tech_Alarm_ERS &tech_alarm_ERS)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_ERS.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_ERS.detectDate);
	if (!bTime)
		return;

	bSource = SetERSSourceFilter();
	if (!bSource)
		return;

	InsertRecord(tech_alarm_ERS);
}

bool CTechAlarmView::SetERSSourceFilter()
{
	bool bRes(false);
	CString sEqtName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sEqtName = m_Filter.aAllEquipType.ElementAt(k).sName;
		if (sEqtName.CompareNoCase(_T("ERS Equipments")) == 0)
		{
			if ( m_Filter.bSourceAll == TRUE || m_Filter.bSourceERS== TRUE)
			{
				if (m_Filter.aAllEquipType.ElementAt(k).nStatus == 1) // if this option is selected
					bRes = true;
				else
					bRes = false;
			}
			
			break;
		}
	}
		
	return bRes;
}

void CTechAlarmView::ShowERSAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sTechAlarmERSBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sTechAlarmERSBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_ERS = pApp->pTechAlarmHandling->sTechAlarmERSBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmView::SetERSBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(TRUE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}

	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(TRUE);
		m_techAlarmClearBtn.EnableWindow(TRUE);
		return;
	}

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_techAlarmAckBtn.EnableWindow(FALSE);
		m_techAlarmFalseBtn.EnableWindow(FALSE);
		m_techAlarmClearBtn.EnableWindow(FALSE);
		return;
	}
}
