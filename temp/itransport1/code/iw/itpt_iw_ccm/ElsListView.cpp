// ElsListView.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:23
	filename: 	C:\IW\ElsListView.cpp
	file path:	C:\IW
	file base:	ElsListView
	file ext:	cpp
	Company:    CET Technologies Pte Ltd
	author:		ZhouLiang
	modified:   Yinghe
                Yang xiaobo
	purpose:
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "ElsListView.h"
#include "FaxTemplateForm.h"
#include "MessagingSvcDlg.h"

#include "IRListFilterDlg.h"	//*YL*
#include "FunctionControl.h"	//*YL*
#include "MonitorList.h"
#include "IWErrorLog.h"
#include "IRDataBase.h"
#include "ElsAllView.h"
#include "ConfirmDlg.h"
#include "ZoneManager.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define	IR_PIC_IN_LIST_WIDTH	15
#define	IR_PIC_IN_LIST_HEIGHT	14

enum LIST_POSITION
{
	IR_ID_POS= 0,
	COLOR_CODE_POS,
	ELS_ID_POS,
	TYPE_POS,
    STATE_POS,
	START_TIME_POS,
    END_TIME_POS,
	ROAD_NAME_POS,
	DIR_POS,
	KM_POS,
	IP_STATUS_POS,
	SIMULATED_POS,
    ZONE_POS,
	PRIORITIZE_POS
};

/////////////////////////////////////////////////////////////////////////////
// CElsListView

#define		REQUEST_FAILED				-1
#define     CAM_NOT_FOUND               -10

IMPLEMENT_DYNCREATE(CElsListView, CResizableFormView)

CElsListView::CElsListView()
	: CResizableFormView(CElsListView::IDD)
{
	//{{AFX_DATA_INIT(CElsListView)
	m_sCountIR = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CElsListView::~CElsListView()
{
	pFrame->m_pIRListView = NULL;
}

void CElsListView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CElsListView)
	DDX_Control(pDX, IDC_FINISH_IR, m_BtnFinishIR);
	DDX_Control(pDX, IDC_CCTV, m_BtnCCTV);
	DDX_Control(pDX, IDC_ELS_LIST, m_ElsList);
	DDX_Text(pDX, IDC_COUNT, m_sCountIR);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CElsListView, CResizableFormView)
	//{{AFX_MSG_MAP(CElsListView)
	ON_WM_CREATE()
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_BN_CLICKED(IDC_SPEC_SORT, OnSpecSort)
	ON_NOTIFY(NM_RCLICK, IDC_ELS_LIST, OnRclickElsList)
	ON_NOTIFY(NM_DBLCLK, IDC_ELS_LIST, OnDblclkElsList)
	ON_BN_CLICKED(IDC_FINISH_IR, OnFinishIr)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	ON_BN_CLICKED(IDC_CCTV, OnCctv)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_ELS_LIST, OnItemChangedElsList)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_WM_DESTROY()
	ON_NOTIFY(NM_CLICK, IDC_ELS_LIST, OnClickElsList)
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_SELECT_IR, Select_Anti_IR)
	ON_COMMAND(ID_HELP_FINDER, OnIWHelp)
	ON_COMMAND(ID_HELP, OnIWHelp)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CElsListView diagnostics

#ifdef _DEBUG
void CElsListView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CElsListView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CElsListView message handlers

void CElsListView::OnInitialUpdate()
{
	AddResizedControl(IDC_ELS_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);
	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_CCTV, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_FINISH_IR, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_SPEC_SORT, BOTTOM_LEFT, BOTTOM_LEFT);
    AddResizedControl(IDC_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

    // Here's where the difference lies.  We don't want to call ResizeParentToFit() until
    // AFTER we calculate the true (initial) size of the parent frame.
    //CRect rectFrame;
    //CFrameWnd* pFrame1 = GetParentFrame();
    //ASSERT_VALID(pFrame1);
    //pFrame1->GetWindowRect(rectFrame);
    //CSize size = rectFrame.Size();

    ResizeParentToFit();
	AnchorControls();

    // Finally, to actually resize the frame to its original dimensions.  This
    // allows the anchor code to work  with its existing code.
    //pFrame1->MoveWindow(rectFrame, TRUE);

    ////////////////////////////////////////////////////////////////////

	pParentFrame->SetWindowPos(NULL,LeftTop.left,LeftTop.top,LeftTop.right,LeftTop.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Incident Record List");

	CFunctionControl mFunctionControl;
	bBtnCCTV = mFunctionControl.IsFunctionValid("VIEW_IR_CCTV");
	bBtnFinishIR = mFunctionControl.IsFunctionValid("MANAGE_IR");

	aIRSpeedBandData.Copy(pFrame->m_Globe.aIRSpeedBandData);
	//aIRSpeedPicData.Copy(pFrame->m_Globe.aIRSpeedPicData);

	// InitImgLists();
	// initialize the list header text
	InitList();

	// set the initial filter value.
	m_Filter.InitFilter();

	pFrame->m_pIRListView = pParentFrame;

	m_ElsList.SetRedraw(FALSE);
	int nRec = pApp->pIRHandling->GetCurrentIRList(this);
	m_sCountIR.Format("%d", nRec);
	m_ElsList.SetRedraw(TRUE);

	m_ElsList.Sort("IR ID", FALSE);

	UpdateData(FALSE);
}

int CElsListView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CElsListView::InitList()
{
	CReportCtrl *pList = &m_ElsList;
	pList->SetGridLines(TRUE);

	m_BtnCCTV.EnableWindow(FALSE);
	m_BtnFinishIR.EnableWindow(FALSE);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			pList->SetHeadings(_T("IR ID,75; :, 15; ITS IR ID,75; Type,130;    State,90; \
						Start Time,120;    End Time,120; \
						Road Name,200;   Dir, 90; KM-Mark, 88; Zone,70;   \
						Simulated,81;    IP Status,110; Prioritize, 20"));

			break;
		case FALLBACK_MODE:
			pList->SetHeadings(_T("Item0,10; IR ID,75; :, 15; ITS IR ID,75; Type,130;    State,90; \
						Start Time,120;    End Time,120; \
						Road Name,200; Dir, 90;  KM-Mark, 88; Zone,70;   \
						Simulated,81;    AP Status,110; Prioritize, 20"));

			pList->HideHeaderColumn("IR ID",TRUE);
			break;
	}

	//pList->HideHeaderColumn("Item0", TRUE);
	pList->HideHeaderColumn("Simulated", TRUE);
	pList->HideHeaderColumn("Prioritize", TRUE);
	pList->HideHeaderColumn("End Time", TRUE);
}

void CElsListView::InitImgLists()
{
//	aIRSpeedPicData.Copy(pFrame->m_Globe.aIRSpeedPicData);

	GetPictgmImgList_IRPic(&m_ImageList_IRPic, IR_PIC_IN_LIST_WIDTH, IR_PIC_IN_LIST_HEIGHT);

	m_ElsList.SetExtendedStyle(m_ElsList.GetExtendedStyle() |
		LVS_EX_FULLROWSELECT | LVS_EX_GRIDLINES | LVS_EX_SUBITEMIMAGES);
	m_ElsList.SetImageList(&m_ImageList_IRPic, LVSIL_SMALL);
}

void CElsListView::GetPictgmImgList_IRPic(CImageList* m_ImageListTmp, int iW, int iH)    //WangDa added for WVT version
{
	CBitmap*    pImage = NULL;
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CDib		dib;
	CString		strPath, sDimension ;
	int			nWidth, nHeight;
	int i;
	int iImageNumber;

	aIRSpeedPicData.Copy(pFrame->m_Globe.aIRSpeedPicData);

	iImageNumber = aIRSpeedPicData.GetSize();
	m_ImageListTmp->Create(iW, iH, ILC_COLOR24, 0, 1);
	// set the size of the image list
	m_ImageListTmp->SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
		// load the bitmap
		strPath = aIRSpeedPicData[i].sPath;

		try {
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				ImgFile.Open(strPath, CFile::modeRead);
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				nWidth = dib.m_pBMI->bmiHeader.biWidth;
				nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = iW;
				dib.m_pBMI->bmiHeader.biHeight = iH;

				sDimension.Format("%d x %d", nHeight, nWidth);
				aIRSpeedPicData[i].sDimension = sDimension;

				// create thumbnail bitmap section
				hBitmap = ::CreateDIBSection(NULL,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						NULL,
						NULL,
						0);

				// restore dib header
				dib.m_pBMI->bmiHeader.biWidth = nWidth;
				dib.m_pBMI->bmiHeader.biHeight = nHeight;

				// select thumbnail bitmap into screen dc
				hMemDC = ::CreateCompatibleDC(NULL);
				hOldObj = ::SelectObject(hMemDC, hBitmap);

				// grayscale image, need palette
				if(dib.m_pPalette != NULL)
				{
					hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
					::RealizePalette(hMemDC);
				}

				// set stretch mode
				::SetStretchBltMode(hMemDC, COLORONCOLOR);

				// populate the thumbnail bitmap bits
				::StretchDIBits(hMemDC, 0, 0,
						iW, iH,
						0, 0,
						dib.m_pBMI->bmiHeader.biWidth,
						dib.m_pBMI->bmiHeader.biHeight,
						dib.m_pBits,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						SRCCOPY);

				// restore DC object
				::SelectObject(hMemDC, hOldObj);

				// restore DC palette
				if(dib.m_pPalette != NULL)
					::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

				// clean up
				::DeleteObject(hMemDC);

				// attach the thumbnail bitmap handle to an CBitmap object
				pImage = new CBitmap();
				pImage->Attach(hBitmap);

				// add bitmap to our image list
				m_ImageListTmp->Replace(i, pImage, NULL);

				delete pImage;
			}
			else 
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch (CString& ex)
		{
			log.Error("CVmsLibDlg::GetPictgmImgList_STEVMS()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageListTmp->Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CElsListView::OnFilter()
{
	CString sHeadInfo=m_ElsList.GetColumnInfo();
	CString strType, strID, strState, strPlan, strZone, strSimulated;
	int nArrayCount = irListDataBuffer.GetSize();




	CReportCtrl *pList = &m_ElsList;
	
	// fix filter button issue - 20180919 - start
	int nItem = -1;

	if (pList->GetSelectedItemCount() > 0)
	{
		nItem = pList->GetFirstSelectedItem(-1);
	}

	if (nItem <0 && nArrayCount > 0)
	{
		nItem = 0;
	}
	
	if (nItem <0)
	{
		return;
	}
	// fix filter button issue - 20180919 - end
	
	CString strIR_ID= pList->GetItemText(nItem, IR_ID_POS);

	long nIR_ID = atoi(strIR_ID);
	
	FilterIRItemWithID(nIR_ID);

	int nCount(0);
	int nZone(-1);

	if (m_Filter.DoModal() == IDOK)
	{
		// Add some comments here
		nCount = 0;
		m_ElsList.SetRedraw(FALSE);
		m_ElsList.DeleteAllItems();

		for (int i=0; i<nArrayCount; i++)
		{
			if (FilterIRItem(irListDataBuffer[i]) == true)
				nCount++;
		}

		m_ElsList.SetRedraw(TRUE);
		m_sCountIR.Format("%d", nCount);

		UpdateData(FALSE);
		m_ElsList.Sort("IR ID", FALSE);
	}
}

void CElsListView::OnSpecSort()
{
	// Prioritize the IR
	m_ElsList.Sort("Prioritize", FALSE);
}

void CElsListView::OnRclickElsList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CFunctionControl mFunctionControl;
	BOOL bIR = mFunctionControl.IsFunctionValid("SEND_IR_FAX_PAGING");
    long  nItem;

	CReportCtrl *pList = &m_ElsList;
	nItem=pList->GetFirstSelectedItem(-1);
	if (pList->GetSelectedItemCount() > 0) {
		// Leong HC - 05/12
		if (!IsZoneOperatorValid(nItem)) {
			return;
		}

		int idx = pList->GetSelectionMark();

		CMenu oPupUpMenu;
		CPoint ptCursor;
		GetCursorPos(&ptCursor);
		CString strRoadName= pList->GetItemText(nItem, ROAD_NAME_POS);

		if (pApp->pIRHandling->IsKPEIR(strRoadName))
			oPupUpMenu.LoadMenu(IDR_IR_LIST_POPUP_KPE);
		else
			oPupUpMenu.LoadMenu(IDR_IR_LIST_POPUP);

		if (!bIR) {
			oPupUpMenu.EnableMenuItem(IDS_MENU_ITEM_FAX, MF_GRAYED);
			oPupUpMenu.EnableMenuItem(IDS_MENU_ITEM_PAGER, MF_GRAYED);
		}

		CMenu * pmnuContext = oPupUpMenu.GetSubMenu(0);
		if(pmnuContext)
			pmnuContext->TrackPopupMenu(
					TPM_LEFTALIGN|TPM_RIGHTBUTTON,
					ptCursor.x,ptCursor.y,
					this,
					NULL);
	}

	*pResult = 0;
}

BOOL CElsListView::OnCommand(WPARAM wParam, LPARAM lParam)
{
	int i=0;
	CMessagingSvcDlg dlg;
	i = m_ElsList.GetFirstSelectedItem();

	if (wParam == IDS_MENU_ITEM_FAX)
	{
		CFaxTemplateForm::m_nIRID = atol(m_ElsList.GetItemText(i, IR_ID_POS));
		CFaxTemplateForm::m_FaxType="IR";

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

	if (wParam == IDS_MENU_ITEM_PAGER)
	{
		if ( IsObstacleFieldEmpty())
		{
			AfxMessageBox("Obstacle Type needs to be filled in before you can send out the SMS, please update the obstacle type!");
			return FALSE;
		}

		long ir_id = atol(m_ElsList.GetItemText(i, IR_ID_POS));

		CMessagingSvcDlg::m_nIRID = ir_id;
		CMessagingSvcDlg::m_MsgType = "IR";
		dlg.sParentType = "Current";
		dlg.DoModal();
	}

	if (wParam == ID_EVENTS_ELS_CREATE_ACCIDENT) 	{
			pApp->LaunchElsAllView(ELS_Accident);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_UNATTENDEDVEHICLE){
			pApp->LaunchElsAllView(ELS_UnattendedVeh);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_VEHICLEBREAKDOWN ){
			pApp->LaunchElsAllView(ELS_VehBreakdown);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_OBSTACLES ){
			pApp->LaunchElsAllView(ELS_Obstacles);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
	    if (wParam == ID_EVENTS_ELS_CREATE_SLOWTRAFFIC){
		    pApp->LaunchElsAllView(ELS_SlowTraffic);
            pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		   }
        if (wParam == ID_EVENTS_ELS_CREATE_ROADWORKS){
		   pApp->LaunchElsAllView(ELS_Roadworks);
		   pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_WEATHER){
			pApp->LaunchElsAllView(ELS_Weather);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ROADBLOCK){
			pApp->LaunchElsAllView(ELS_RoadBlock);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_MISCELLANEOUS){
			pApp->LaunchElsAllView(ELS_Miscellaneous);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
		}
		if (wParam == ID_EVENTS_ELS_CREATE_DIVERSION){
			pApp->LaunchElsAllView(ELS_Diversion);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"EXPRESSWAY");
        }

		if (wParam == ID_EVENTS_ELS_CREATE_ART_ACCIDENT)  {
			pApp->LaunchElsAllView(ELS_Art_Accident);
		    pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ART_VEHICLEBREAKDOWN){
			pApp->LaunchElsAllView(ELS_Art_VehBreakdown);
		    pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ART_UNATTENDEDVEHICLE){
			pApp->LaunchElsAllView(ELS_Art_UnattendedVeh);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
        }
		if (wParam == ID_EVENTS_ELS_CREATE_ART_ROADWORKS) {
			pApp->LaunchElsAllView(ELS_Art_Roadworks);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ART_OBSTACLES){
			pApp->LaunchElsAllView(ELS_Art_Obstacles);
            pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
	    if (wParam == ID_EVENTS_ELS_CREATE_ART_SLOWTRAFFIC) {
		    pApp->LaunchElsAllView(ELS_Art_SlowTraffic);
		    pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ART_WEATHER)    {
			pApp->LaunchElsAllView(ELS_Art_Weather);
	    	pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ART_ROADBLOCK)  {
			pApp->LaunchElsAllView(ELS_Art_RoadBlock);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
        }
        if (wParam == ID_EVENTS_ELS_CREATE_ART_MISCELLANEOUS){
			pApp->LaunchElsAllView(ELS_Art_Miscellaneous);
			pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}
		if (wParam == ID_EVENTS_ELS_CREATE_ART_DIVERSION) {
			pApp->LaunchElsAllView(ELS_Art_Diversion);
            pApp->pIRHandling->SetAutoRelatedIR(m_ElsList.GetItemText(i, IR_ID_POS),"ARTERIAL") ;
		}

  	return CResizableFormView::OnCommand(wParam, lParam);
}

void CElsListView::OnClickElsList(NMHDR* pNMHDR, LRESULT* pResult)
{
	*pResult = 0;
}

void CElsListView::OnDblclkElsList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_ElsList;

	if (pList->GetSelectedItemCount() <= 0)
		return;
	int nItem = pList->GetFirstSelectedItem(-1);

	if (nItem <0)
	{
		return;
	}

	CString strIR_ID= pList->GetItemText(nItem, IR_ID_POS);
	long nIR_ID = atoi(strIR_ID);
	CFaxTemplateForm::m_nIRID = nIR_ID;

	CElsAllView * elsAllView= NULL;
	elsAllView = pApp->pIRHandling->FindIRWindow(nIR_ID);

	//If the corresponding window is currently open
	if (elsAllView != NULL) {
		//Open it (name IsIROpened() but it actually opens)
		pApp->pIRHandling->IsIROpened(nIR_ID);
		return;
	}

	if (pApp->pIRHandling->active_ir_array.GetSize() >= MAXIMUM_IR_WINDOW )
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Maximum " + StringUtil::toString(MAXIMUM_IR_WINDOW)+ " IR Windows reached, please close some before proceed.";
		Dlg.DoModal();
		return;
	}

	log.InsertLog(_T("IR"), _T("operator double click opened IR:"), strIR_ID);

	pApp->pIRHandling->CO_Get_IR(nIR_ID);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if (pApp->pIRHandling->Get_IP_List(nIR_ID) == FALSE)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg.Format("Failed in retrieving IP List for IR %d", nIR_ID);
				Dlg.DoModal();
				return;
			}
			break;

		case FALLBACK_MODE:
			if (pApp->pIRHandling->GetAPList(nIR_ID) == FALSE)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg.Format("Failed in retrieving Action Plan List for IR %d", nIR_ID);
				Dlg.DoModal();
				return;
			}
			break;
	}

	//	when double click, pop out the details Dialog Box of the selected IR
	*pResult = 0;
}

void CElsListView::InsertRecord(IRListData IrListData, int index, COLORREF bCurColor, CString colorCode, int irSpeed)
{
	CReportCtrl *pList=&m_ElsList;
	short nIP_Status;
	LVITEM pItem;

	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CElsListView::InsertRecord ",_T("Lock Failed."));
	}

	int nArrayCount = irListDataBuffer.GetSize();

	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString strID, strELS_ID,strSimulated, strPlan, strZone,strType,strState, strKM ;

	strID.Format("%d", IrListData.IR_ID);
	strELS_ID.Format("%d", IrListData.ELS_ID);

	strType = pApp->pIRHandling->GetIRTypeDesc(IrListData.Type);

	strState = pApp->pIRHandling->GetVeriStateDesc(IrListData.State);
	if (IrListData.Simulated == 0)
	{
		strSimulated = "No";
	}

	else
	{
		strSimulated = "Yes";
	}

	strZone = CMappingBuffer::GetZoneDesc(IrListData.Zone);
	nIP_Status = IrListData.IP_Status;

	strPlan = GetIFMAPStatusDesc(nIP_Status);

	CTime sSTime, sETime;
	sSTime = IrListData.Start_Time;
	sETime = IrListData.End_Time;

	strKM.Format("%3.2f", IrListData.DP_KM_MARK);
	CString sDIR;
	sDIR.Format("%d", IrListData.DIR);
	sDIR = pApp->pIRHandling->GetDirDesc(sDIR, IrListData.Road_Name);

	COLORREF temp;

	int picID = 0;

	if (colorCode.CompareNoCase("GREEN") == 0)
	{
		temp = RGB(255,255,255);
		picID = 0;
	} 
	else if (colorCode.CompareNoCase("ORANGE") == 0)
	{
		temp = RGB(255,165,0);
		picID = 1;
	}
	else if (colorCode.CompareNoCase("RED") == 0)
	{
		temp = RGB(255,0,0);
		picID = 2;
	}
	else if (colorCode.CompareNoCase("DARKRED") == 0)
	{
		temp = RGB(139,0,0);
		picID = 3;
	}
	else {
		temp = RGB(255,255,255);
		picID = 0;
	}

	
	//picID = GetPctgmLoc_IRPic(colorCode);
	
	CString strSpeed, strIndex;
	if (irSpeed < 10)
	{
		strSpeed.Format("%d0%d", picID, irSpeed);
	} else {
		strSpeed.Format("%d%d", picID, irSpeed);
	}
	
	strIndex.Format("%d", index);
	log.Message("CElsListView::InsertRecord", strID + "::" + strSpeed + "::" + strIndex + "::" + IrListData.Road_Name);

	pList->InsertIRItem(
			index,
			bCurColor,
			temp,
			strID,
			strSpeed,
			strELS_ID,
			strType,
			strState,
			CMappingBuffer::ConvertTimeToString(sSTime.GetTime()),
			CMappingBuffer::ConvertTimeToString(sETime.GetTime()),
			IrListData.Road_Name,
			sDIR,
			strKM,
			strZone,
			strSimulated,
			strPlan,
			CalculatePriority(IrListData)+CMappingBuffer::ConvertIRTimeToString(sSTime.GetTime())
			);

// 	pItem.mask = LVIF_IMAGE;
// 	pItem.iItem = index;
// 	pItem.iSubItem = 2;
// 	pItem.state = 0;
// 	pItem.stateMask = 0;
// 	pItem.pszText = "";
// 	pItem.cchTextMax = 0;
// 
// 	
// 	pItem.iImage = picID;
// 	pItem.lParam = 0;
// 	pItem.iIndent  = 0;
// 	pList->SetItem(&pItem);

	int nRec = m_ElsList.GetItemCount();
	m_sCountIR.Format("%d", nRec);
	UpdateData(FALSE);

	//pList->SetCellColor(RGB(255,255,0), 0, 2);
	pList->SetRedraw(TRUE);

	CString strIR_ID= pList->GetItemText(index, IR_ID_POS);
	CString strELS_IR_ID= pList->GetItemText(index, ELS_ID_POS);

	if ((strIR_ID.CompareNoCase(strID) !=0) || (strIR_ID.CompareNoCase(strELS_IR_ID) == 0))
	{
		log.MessageFormat(
			"CElsListView::InsertRecord",
			"correct IR ID. IRID - [%s] ELS_IR_ID - [%s]", strID, strELS_ID);
		log.MessageFormat(
			"CElsListView::InsertRecord",
			"Wrong IR ID. IRID - [%s] ELS_IR_ID - [%s]", strIR_ID, strELS_IR_ID);

// 		log.Message("CElsListView::InsertRecord","Reinsert the data start");
// 		pList->DeleteItem(index);
// 		FilterIRItem(IrListData);
// 		log.Message("CElsListView::InsertRecord","Reinsert the data end");
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CElsListView::InsertRecord ",_T("UnLock Failed."));
	}
}

CString CElsListView::GetNewIRColorCode(int index, int speed)
{
	CString colorCode = _T("");
	CString colorType = irSpeedListDataBuffer[index].colorType;

	int iSize = aIRSpeedBandData.GetSize();
	int i;
	for (i = 0; i < iSize; i++) {
		if ((aIRSpeedBandData[i].colorType.CompareNoCase(colorType) == 0)
			&& (speed >= (double)aIRSpeedBandData[i].lowerSpeed)
			&& (speed <= (double)aIRSpeedBandData[i].upperSpeed))
		{
			colorCode = aIRSpeedBandData[i].colourCode;
			break;
		}
	}

	return colorCode;
}

void CElsListView::GetIRColorCodeAndSpeed(long irId, CString &colorCode, int &speed)
{
	colorCode = _T("");
	speed = -99;

	double irSpeed = -99.0;
	CString irColorType;
	bool bFoundIRSpeed = false;
	bool bFoundIRSpeedBand = false;
	CString strMsg;

	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CElsListView::GetIRColorCodeAndSpeed ",_T("Lock Failed."));
	}

	int i, iSize = irSpeedListDataBuffer.GetSize();
	
	for (i = 0; i < iSize; i++) {
		if (irSpeedListDataBuffer[i].irId == irId)
		{
			irSpeed = irSpeedListDataBuffer[i].speed;
			speed = (int)irSpeed;
			irColorType = irSpeedListDataBuffer[i].colorType;
			bFoundIRSpeed = true;
			break;
		}
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CElsListView::GetIRColorCodeAndSpeed ",_T("UnLock Failed."));
	}

	if (!bFoundIRSpeed || (irSpeed < 0))
	{
		strMsg.Format("%d-%.3f", irId, irSpeed); 
		log.Trace("GetIRColorCode-default", strMsg);
		return;
	}

	iSize = aIRSpeedBandData.GetSize();
	for (i = 0; i < iSize; i++) {
		if ((aIRSpeedBandData[i].colorType.CompareNoCase(irColorType) == 0)
			&& (irSpeed >= (double)aIRSpeedBandData[i].lowerSpeed)
			&& (irSpeed <= (double)aIRSpeedBandData[i].upperSpeed))
		{
			colorCode = aIRSpeedBandData[i].colourCode;
			bFoundIRSpeedBand = true;
			break;
		}
	}

	if(!bFoundIRSpeedBand)
	{
		strMsg.Format("%d-%.3f", irId, irSpeed);
		log.Trace("GetIRColorCode-default", strMsg);
	}

	return;
}

int CElsListView::GetPctgmLoc_IRPic(CString sColourCode)
{
	if (sColourCode.CompareNoCase(_T("")) == 0)
	{
		return 0;
	}

	int iResult = 0;
	int i, iSize = aIRSpeedPicData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (sColourCode.CompareNoCase(aIRSpeedPicData[i].sID) == 0) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

void CElsListView::OnDestroy()
{
	CResizableFormView::OnDestroy();

	pFrame->m_pIRListView = NULL;
}

void CElsListView::OnFinishIr()
{
	CString sIR_ID, sStatus,sIPStatus,sRoadName;

	int nSel = m_ElsList.GetFirstSelectedItem();
	if (nSel <0)
		return;

	sIR_ID = m_ElsList.GetItemText(nSel, IR_ID_POS);
	sStatus = m_ElsList.GetItemText(nSel,STATE_POS);
	log.InsertLog("CElsListView","For IR_ID = "+sIR_ID,"Status = "+sStatus);
	if (sStatus.CompareNoCase("Over") != 0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "The Status of selected IR is not Over, cannot be finished.";
		Dlg.DoModal();
		return;
	}

	sIPStatus = m_ElsList.GetItemText(nSel, IP_STATUS_POS);
    sRoadName = m_ElsList.GetItemText(nSel,ROAD_NAME_POS);
	
	log.InsertLog("CElsListView","IP Status = "+sIPStatus,"Road Name = "+sRoadName);
	/*
	if (pApp->pIRHandling->IsKPEIR(sRoadName))
	{
		log.InsertLog("CElsListView","IR is KPE IR","True");
		if ((sIPStatus.CompareNoCase("In Progress")== 0) || (sIPStatus.CompareNoCase("No Request") == 0))
		{
				log.InsertLog("CElsListView","IR is In Progress or","IP status is No Request");
				CConfirmDlg confirmDlg;
				confirmDlg.SetMessage("Currently the KPE IR is requiring Inference Plan or Action Plan.\nDo you want to finish anyway?");
				if (confirmDlg.DoModal() != IDOK)
					return;
		}
	}
	}*/

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			if ((sIPStatus.CompareNoCase("In Progress")== 0) || (sIPStatus.CompareNoCase("Timeout") == 0))
			{
					CConfirmDlg confirmDlg;
					confirmDlg.SetMessage("Currently the IR is requiring Inference Plan or Action Plan.\nDo you want to finish anyway?");
					if (confirmDlg.DoModal() != IDOK)
						return;
			}

			break;
		case FALLBACK_MODE:
			//to do
			break;
	}

	try
	{
		bool opened = pApp->pIRHandling->IsIROpened(atoi(sIR_ID));
		if (opened == true)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "IR Window is active, please close it before finish IR.";
			Dlg.DoModal();
			return;
		}

		pApp->pIRHandling->IR_Finish(atol((LPSTR)(LPCTSTR)sIR_ID));
	}
	catch(...)
	{
		log.InsertExceptionError(_T("Finish IR"), sIR_ID);
	}
}

void CElsListView::DeleteRecord(long ir_id)
{
	CString sIR_ID;
	sIR_ID.Format("%d", ir_id);

	int nArrayCount = irListDataBuffer.GetSize();

	// Update current IR buffer
	for (int i=0; i<nArrayCount; i++)
	{
		if (irListDataBuffer[i].IR_ID == ir_id)
		{
			irListDataBuffer.RemoveAt(i);
			break;
		}
	}

	// Update current IR Speed buffer
	nArrayCount = irSpeedListDataBuffer.GetSize();
	for (i=0; i<nArrayCount; i++)
	{
		if (irSpeedListDataBuffer[i].irId == ir_id)
		{
			irSpeedListDataBuffer.RemoveAt(i);
			break;
		}
	}

	int nRec = m_ElsList.GetItemCount();

	for (i=0; i<nRec; i++)
	{
		if (m_ElsList.GetItemText(i, IR_ID_POS) == sIR_ID)
		{
			m_ElsList.DeleteItem(i);
			break;
		}
	}

	nRec = m_ElsList.GetItemCount();
	m_sCountIR.Format("%d", nRec);
	UpdateData(FALSE);
}

bool CElsListView::FoundInIRList(CString sID, int &index)
{
	CReportCtrl *pList=&m_ElsList;
	CString tAlarmID;
	int nRec = pList->GetItemCount();
	if (nRec <=0)
	{
		return false;
	}

	for (int i=0;i<nRec; i++)
	{
		tAlarmID = pList->GetItemText(i, IR_ID_POS);

		if (tAlarmID == sID)
		{
			index = i;
			return true;
		}
	}
	return false;
}

void CElsListView::OnClose()
{
	pParentFrame->PostMessage(WM_CLOSE,0,0);
}

LRESULT CElsListView::Select_Anti_IR(WPARAM wParam, LPARAM lParam)
{
	CString sIR_ID = lParam;
	CReportCtrl *pList = &m_ElsList;

	int nRec = pList->GetItemCount();
	for (int i=0; i<nRec; i++)
	{
		if ((pList->GetItemText(i, 0))==sIR_ID)
			pList->SelectItem(i, FALSE);

		break;
	}

	return 1L;
}

void CElsListView::SortArray()
{
	BOOL bNotDone = TRUE;

	while (bNotDone)
	{
		bNotDone = FALSE;
		for(int pos = 0;pos < irListDataBuffer.GetUpperBound();pos++)
			bNotDone |= CompareAndSwap(pos);
	}
}

BOOL CElsListView::CompareAndSwap(int pos)
{
	IRListData temp;
	int posFirst = pos;
	int posNext = pos + 1;

	if (irListDataBuffer.GetAt(posFirst).nSum >irListDataBuffer.GetAt(posNext).nSum)
	{
		temp = irListDataBuffer.GetAt(posFirst);
		irListDataBuffer.SetAt(posFirst, irListDataBuffer.GetAt(posNext));
		irListDataBuffer.SetAt(posNext, temp);
		return TRUE;
	}
	return FALSE;
}

CString CElsListView::CalculatePriority(IRListData IrListData)
{
	CString temp;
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
	char *pTemp; // = new char[temp.GetLength()];  //yxb 20/08/2005 memeoty leak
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
		IrListData.nLoc_Code*10  +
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

void CElsListView::OnCctv()
{
	CReportCtrl *pList = &m_ElsList;

	CString sUserID = pFrame->m_Globe.sCurrentUserID;
	CString sIR_ID;
	CString sMonitorID = "";
	CMonitorList m_MonitorList;

	long lRes;
	m_MonitorList.pEqt_ID = &sMonitorID;

	if (m_MonitorList.DoModal() == IDOK) {
		int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
		if ((nSel >= 0) && (sMonitorID.GetLength() > 0)) {
			sIR_ID = pList->GetItemText(nSel,0);

			lRes = pApp->pIRHandling->ViewIR(sUserID, atol(sIR_ID), sMonitorID);
			if (lRes == REQUEST_FAILED)
			{
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "IR Handling";
				ErrorDlg.m_sMsg = "View CCTV failed !";
				ErrorDlg.DoModal();
			}
			else if (lRes == CAM_NOT_FOUND)
			{
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "IR Handling";
				ErrorDlg.m_sMsg = "No PTZ to view Incident!";
				ErrorDlg.DoModal();
			}
			else
			{
				//do nothing
			}
		}
	}
}

bool CElsListView::IsZoneOperatorValid(int nSelected)
{
	CFunctionControl	func_ctrl;
	CReportCtrl	*pList = &m_ElsList;
	CString		strZone = pList->GetItemText(nSelected, ZONE_POS);
	log.Trace("CElsListView::IsZoneOperatorValid() starts", "Zone = " + strZone);

	bool		bRes = false;

	/* judge Zone based first */
	if (func_ctrl.IsZoneBased() == FALSE) // Not Zone based
	{
		log.Trace("CElsListView::IsZoneOperatorValid() ends", "true");
		return true;
	}

	else // if zone based
	{
		int nZoneID = ZoneManager::GetZoneId(strZone);
		bRes = func_ctrl.IsZoneMatched(nZoneID);
	}

	log.Trace("CElsListView::IsZoneOperatorValid() ends", bRes?"true":"false");
	return bRes;
}

void CElsListView::OnItemChangedElsList(NMHDR* pNMHDR, LRESULT* pResult)
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	CReportCtrl *pList = &m_ElsList;
	int iSel = pList->GetFirstSelectedItem(-1);
	if ((iSel >= 0) && (IsZoneOperatorValid(iSel))) {
		m_BtnCCTV.EnableWindow(TRUE && bBtnCCTV);
		m_BtnFinishIR.EnableWindow(TRUE && bBtnFinishIR);
	}
	else {
		m_BtnCCTV.EnableWindow(FALSE);
		m_BtnFinishIR.EnableWindow(FALSE);
	}
	*pResult = 0;
}

void CElsListView::UpdateIRItemColor(long ir_id)
{
	CReportCtrl *pList=&m_ElsList;
	CString strID;
	strID.Format("%d", ir_id);
	int index(0);

	COLORREF dwColor = RGB(0,0,0);

	if (FoundInIRList(strID, index))
		pList->SetItemColor(index,dwColor) ;
}

void CElsListView::FilterIRItemWithID(long ir_id)
{
	int index(-1);
	CString msg;

	msg.Format("%d", ir_id);

	//if (IsIRInLocalBuffer(ir_id, index) && !pApp->pIRHandling->IsIROpened(ir_id))
	if (IsIRInLocalBuffer(ir_id, index))
	{
		msg = msg + "::" + irListDataBuffer.GetAt(index).Road_Name;
		log.Message("FilterIRItemWithID", msg);

		FilterIRItem(irListDataBuffer.GetAt(index));
	}

}

bool CElsListView::FilterIRItem(IRListData ir_item)
{
	if (ir_item.IsJunctionSubIr())
		return false;

	CReportCtrl *pList=&m_ElsList;
	CString strID;
	strID.Format("%d", ir_item.IR_ID);
	int index(0);


	COLORREF dwColor = RGB(0, 0, 0);
	if (FoundInIRList(strID, index))
	{
		dwColor = pList->GetItemColor(index);
		if (!pList->DeleteItem(index))
		{
			log.ErrorFormat("CElsListView::FilterIRItem", "delete IR %s-%d GOT ERROR", strID, index);
		}
		else
			log.MessageFormat("CElsListView::FilterIRItem", "delete IR %s-%d", strID, index);	
	}

	if ((SetIncidentTypeFiltering(ir_item)) && 
			(SetZoneFiltering(ir_item)))
	{
		dwColor = GetFilterColor(ir_item);
		if (pApp->pIRHandling->IsKPEIR(ir_item.Road_Name) &&  ir_item.ELS_ID2 == -10)
		{
			KPEIRUpdated(ir_item.IR_ID);
		}

		CString ir_colorcode;
		int ir_speed;

		GetIRColorCodeAndSpeed(ir_item.IR_ID, ir_colorcode, ir_speed);
		InsertRecord(ir_item, index, dwColor, ir_colorcode, ir_speed);

		return true;
	}
	return false;
}

COLORREF CElsListView::GetFilterColor(IRListData ir_item)
{
	COLORREF dwColor = RGB(0, 0, 0);
	CString sIPState = GetIFMAPStatusDesc(ir_item.IP_Status);
	// if ip is executed
	if (sIPState.CompareNoCase(_T("Executed")) == 0) {
		dwColor = RGB(0, 0, 0);
	}

	if (ir_item.Important)
	{
		dwColor = RGB(255, 0, 0);
	}

	if (pApp->pIRHandling->IsKPEIR(ir_item.Road_Name) &&  ir_item.ELS_ID2 == -10)
	{
		dwColor = RGB(0, 0, 255);
	}
	return dwColor;
}

// To make the Opend KPE IR Window's Validate Button grayed and diable.
void CElsListView::KPEIRUpdated(long ir_id)
{
    CElsAllView * elsAllView= NULL;

	CString sMsg;

	sMsg.Format("ir id: %d",ir_id);

	log.InsertIPLog(_T("CIRHandling::UpdateKPEIP"), sMsg);

	try
	{
		elsAllView = pApp->pIRHandling->FindIRWindow(ir_id);

		if (elsAllView == NULL)
			return;

		elsAllView->bEditEnable =false;
        elsAllView->EnableSaveButton(FALSE);
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CIRHandling::UpdateKPEIR"), sMsg);
	}
}

void CElsListView::UpdateELS_ID(long IR_ID, long ELS_ID)
{
	CString sIR_ID,sELS_ID;
	sIR_ID.Format("%d", IR_ID);
    sELS_ID.Format("%d",ELS_ID);
	// update current GUI contents
	int nRec = m_ElsList.GetItemCount();
	if (nRec <0)
		return;

	for (int i=0; i<nRec;i++)
	{
		if (m_ElsList.GetItemText(i,IR_ID_POS).CompareNoCase(sIR_ID) == 0)
		{
			m_ElsList.SetItemText(i, 1, sELS_ID);
			break;
		}
	}
}

void CElsListView::ReloadIRList()
{
	log.Trace("CElsListView::ReloadIRList()", "starts");
	try {
		m_ElsList.DeleteAllItems();
		int nRec = pApp->pIRHandling->GetCurrentIRList(this);
		m_sCountIR.Format("%d", nRec);

		m_ElsList.Sort("IR ID", FALSE);
	}
	catch(...)
	{
		log.InsertExceptionError(_T("CElsListView::ReloadIRList()"), _T(""));
	}

	UpdateData(FALSE);
	log.Trace("CElsListView::ReloadIRList()", "ends");
}

CString CElsListView::GetIFMAPStatusDesc(short nIP_Status)
{
	CString strPlan = _T("");
	int nBufferCount = pApp->pIRHandling->IrTemApStatusBuffer.GetSize();
	for (int k=0;k<nBufferCount;k++)
	{
		if (pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_ID == nIP_Status)
		{
			strPlan = pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_DESC;
			break;
		}
	}

	return strPlan;
}

//////////////////////////////////////////////////////////////////////////
//  Search if current IR List
//////////////////////////////////////////////////////////////////////////

bool CElsListView::Search_IR_ELS_ID(CString sID, int &index)
{
	CReportCtrl *pList=&m_ElsList;
	CString tAlarmID;
	int nRec = pList->GetItemCount();
	if (nRec <=0)
	{
		return false;
	}

	for (int i=0;i<nRec; i++)
	{
		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			tAlarmID = pList->GetItemText(i, 0);
			break;
		case FALLBACK_MODE:
			tAlarmID = pList->GetItemText(i, 1);
			break;
		}

		if (tAlarmID == sID)
		{
			index = i;
			return true;
		}
	}

	return false;
}

//////////////////////////////////////////////////////////////////////////
// This function is used to find the ir in the local buffer
//////////////////////////////////////////////////////////////////////////

bool CElsListView::IsIRInLocalBuffer(IRListData ir_item, int &Location)
{
	bool bRes(false);

	int nSize = irListDataBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if (ir_item.IR_ID == irListDataBuffer.ElementAt(i).IR_ID)
		{
			Location = i;
			return true;
		}
	}

	return bRes;
}

bool CElsListView::IsIRInLocalBuffer(long ir_id, int &Location)
{
	bool bRes(false);
	
	int nSize = irListDataBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if (ir_id == irListDataBuffer.ElementAt(i).IR_ID)
		{
			Location = i;
			return true;
		}
	}
	
	return bRes;
}

bool CElsListView::IsIRInLocalSpeedBuffer(IRSpeedListData ir_speed_item, int &Location)
{
	bool bRes(false);
	
	int nSize = irSpeedListDataBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if (ir_speed_item.irId == irSpeedListDataBuffer.ElementAt(i).irId)
		{
			Location = i;
			return true;
		}
	}
	
	return bRes;
}

void CElsListView::UpdateIRBuffer(IRListData ir_item)
{
	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CElsListView::UpdateIRBuffer ",_T("Lock Failed."));
	}

	int index(-1);

	if (IsIRInLocalBuffer(ir_item, index))
	{
		irListDataBuffer.SetAt(index, ir_item);
	}
	else
	{
		irListDataBuffer.Add(ir_item);
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CElsListView::UpdateIRBuffer ",_T("UnLock Failed."));
	}
}

void CElsListView::UpdateIRSpeedBuffer(IRSpeedListData ir_speed_item)
{
	int index(-1);
	CString curCode, newCode;
	int curSpeed, newSpeed;
	bool colorCodeChange = false;
	IRListData irData;

	// lock the code within the scope.
	// At the end of the scope the CSingleLock is destroyed and the lock is unlocked.
	CSingleLock sLock(&m_mutex);
	if (!sLock.Lock(5000))
	{
		log.InsertExceptionError("CElsListView::UpdateIRSpeedBuffer ",_T("Lock Failed."));
	}

	
	if (IsIRInLocalSpeedBuffer(ir_speed_item, index))
	{
		GetIRColorCodeAndSpeed(irSpeedListDataBuffer[index].irId, curCode, curSpeed);
		newSpeed = (int)ir_speed_item.speed;
		newCode = GetNewIRColorCode(index, newSpeed);

		if (curCode.CompareNoCase(newCode) != 0)
		{
			colorCodeChange = true;
		}

		irSpeedListDataBuffer.SetAt(index, ir_speed_item);

		if (colorCodeChange)
		{
			CString msg;
			msg.Format("%d-%d-%d", ir_speed_item.irId, curSpeed, newSpeed);
			log.Message("UpdateIRSpeedBuffer-Change", msg);
			FilterIRItemWithID(ir_speed_item.irId);
		}
	}
	else
	{
		newSpeed = (int)ir_speed_item.speed;

		CString msg;
		msg.Format("%d-%d", ir_speed_item.irId, newSpeed);
			log.Message("UpdateIRSpeedBuffer-New", msg);

		irSpeedListDataBuffer.Add(ir_speed_item);
		FilterIRItemWithID(ir_speed_item.irId);
	}

	if (!sLock.Unlock())
	{
		log.InsertExceptionError("CElsListView::UpdateIRSpeedBuffer ",_T("UnLock Failed."));
	}
}

void CElsListView::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();
}

BOOL CElsListView::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CElsListView::OnPrint(CDC* pDC, CPrintInfo* pInfo)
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
			stColumn.iTab = 75;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "ITS IR ID";
			stColumn.iTab = 75;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Type";
			stColumn.iTab = 130;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "State";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Start Time";
			stColumn.iTab = 110;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Road Name";
			stColumn.iTab = 170;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "KM-Mark";
			stColumn.iTab = 100;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "IP Status";
			stColumn.iTab = 90;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Zone";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
		}

		if (pApp->nCurrentWorkMode == FALLBACK_MODE) {
			stColumn.sColumn = "ITS IR ID";
			stColumn.iTab = 75;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Type";
			stColumn.iTab = 130;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "State";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Start Time";
			stColumn.iTab = 110;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Road Name";
			stColumn.iTab = 170;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "KM-Mark";
			stColumn.iTab = 100;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "AP Status";
			stColumn.iTab = 90;
			aColumnList.Add(stColumn);
			stColumn.sColumn = "Zone";
			stColumn.iTab = 60;
			aColumnList.Add(stColumn);
		}

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_ElsList;

		int i = 0;
		int iStart = m_PrntReport.iLineInPage * (pInfo->m_nCurPage - 1);
		int iEnd = iStart + m_PrntReport.iLineInPage;
		if (iEnd > pList->GetItemCount()) iEnd = pList->GetItemCount();

		CString str;
		CArray <CString, CString> aLine;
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
				str = pList->GetItemText(i, 6);
				aLine.Add(str);
				str = pList->GetItemText(i, 7);
				aLine.Add(str);
				str = pList->GetItemText(i, 8);
				aLine.Add(str);
				str = pList->GetItemText(i, 10);
				aLine.Add(str);
			}

			if (pApp->nCurrentWorkMode == FALLBACK_MODE) {
				str = pList->GetItemText(i, 1);
				aLine.Add(str);
				str = pList->GetItemText(i, 2);
				aLine.Add(str);
				str = pList->GetItemText(i, 3);
				aLine.Add(str);
				str = pList->GetItemText(i, 4);
				aLine.Add(str);
				str = pList->GetItemText(i, 6);
				aLine.Add(str);
				str = pList->GetItemText(i, 7);
				aLine.Add(str);
				str = pList->GetItemText(i, 8);
				aLine.Add(str);
				str = pList->GetItemText(i, 10);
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

void CElsListView::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_ElsList;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sHeader, sTime, sSpc = "                    ";
	CTime myTime = CTime::GetCurrentTime();
	sTime = CMappingBuffer::ConvertTimeToString(myTime.GetTime());

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "<" + sTime + ">";
	sHeader += sSpc + "Records: " + m_sCountIR;

	m_PrntReport.sHeader = sHeader;

	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}

void CElsListView::OnIWHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/IR_List.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

void CElsListView::IPwithGlideCmd(long ir_id, long glide_flag)
{
	CReportCtrl *pList=&m_ElsList;
	CString strID;
	strID.Format("%d", ir_id);
	int index(0);

	if (FoundInIRList(strID, index))
	{
		if (glide_flag == 3) // with glide command control and set manual control button
			pList->SetItemColor(index, RGB(0,64,0)); //set the ir to green
		else
			pList->SetItemColor(index, RGB(0,0,0)); //set the ir to black
	}
}

bool CElsListView::SetIncidentTypeFiltering(IRListData ir_item)
{
	CString strType = pApp->pIRHandling->GetIRTypeDesc(ir_item.Type);
	bool bRes(false);
	bRes = m_Filter.SetIRTypeFilter(strType);
	return bRes;
}

bool CElsListView::SetZoneFiltering(IRListData ir_item)
{
	bool bRes(false);

	int ZoneID = ZoneManager::PreProcessZone(ir_item.Zone);

	bRes = m_Filter.SetIRZoneFilter(ZoneID);

	return bRes;
}

CString CElsListView::GetObstacleIRType()
{
	CString msg;
	BOOL CorbaResult;

	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();;
	::itransport::Itpt_IR_var retIR;
	itransport::IR_Obstacle	_obstval;
	CIRHandling* IRInterpretor;

	unsigned char bEditable;

	int ix = m_ElsList.GetFirstSelectedItem();
	long m_nIRID = atol(m_ElsList.GetItemText(ix, IR_ID_POS));

	CorbaResult = pCorbaClient->GetIR(pFrame->m_Globe.sCurrentUserID,
									  m_nIRID, retIR.out(), bEditable);

	// Get IR pointer from IW class
	IRInterpretor = ((CIWApp*)AfxGetApp())->pIRHandling;

	itransport::_extract_from_any(retIR->irtype, _obstval);

	// Interpret Obstaclet Type
	int nSize=IRInterpretor->IrObstacleTypeBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if(_obstval.OBSTACLE_TYPE==IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_ID)
		{
			msg = IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_DESC;
			msg.MakeUpper();
			break;
		}
	}

	pCorbaClient->ReleaseIR(pFrame->m_Globe.sCurrentUserID, m_nIRID);

	return msg;
}

bool CElsListView::IsObstacleFieldEmpty()
{
	CString sTemp;
	int i = m_ElsList.GetFirstSelectedItem();
	CString sType = m_ElsList.GetItemText(i,TYPE_POS);

	if (sType.CompareNoCase("Obstacle") != 0)
	{
		return false;
	}

	// if IR type is obstacle,
	sTemp = GetObstacleIRType();
	sTemp.TrimLeft();
	sTemp.TrimRight();

	if (sTemp == "")
		return true;
	else
		return false;
}

