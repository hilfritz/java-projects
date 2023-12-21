// IRLabelCfg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: ActionPlanView.cpp
//
// Objective: This class implements the IR Configuration
// Author	: Wong SY
// Created	: August 2003
// Modified : Chen Yinghe	- Sep 2003
//			  Leong HC		- Oct 2003
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "afxtempl.h"
#include "afx.h"
#include "iw.h"
#include "IRLabelCfg.h"
#include "IWErrorMsgDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIRLabelCfg dialog

CIRLabelCfg::CIRLabelCfg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CIRLabelCfg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CIRLabelCfg)
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*)( pApp->m_pMainWnd);
}

void CIRLabelCfg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CIRLabelCfg)
	DDX_Control(pDX, IDC_IRCFG_LABELID_DROPDWN, m_LabelID_List);
	DDX_Control(pDX, IDC_DOWN_BTN, m_IR_DownBtn);
	DDX_Control(pDX, IDC_UP_BTN, m_IR_UpBtn);
	DDX_Control(pDX, IDC_IR_DESC_NAME, m_Label_DescName);
	DDX_Control(pDX, IDC_IR_DISPSEQ, m_Label_DispSeq);
	DDX_Control(pDX, IDC_IR_EVENTID_TF, m_Label_EventIDTF);
	DDX_Control(pDX, IDC_IR_ID, m_Label_ID);
	DDX_Control(pDX, IDC_EDIT_DESC, m_IR_DescName);
	DDX_Control(pDX, IDC_EDIT_DISPSEQ, m_IR_DispSeq);
	DDX_Control(pDX, IDC_EDIT_EVENTIDTF, m_IR_DetailTF);
	DDX_Control(pDX, IDC_EDIT_ID, m_IR_ID);
	DDX_Control(pDX, IDC_BTN_APPLY, m_IR_ApplyBtn);
	DDX_Control(pDX, IDC_LABEL_DISPLAY, m_IRLblDisplay);
	DDX_Control(pDX, IDC_LBL_LIST, m_IRLblFields);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CIRLabelCfg, CDialog)
	//{{AFX_MSG_MAP(CIRLabelCfg)
	ON_CBN_SELCHANGE(IDC_LBL_LIST, OnSelchangeLblList)
	ON_BN_CLICKED(IDC_BTN_APPLY, OnBtnApply)
	ON_BN_CLICKED(IDC_ADDBTN, OnAddIRLabel)
	ON_BN_CLICKED(IDC_EDITBTN, OnEditIRLabel)
	ON_BN_CLICKED(IDC_DELBTN, OnDelLabelBtn)
	ON_NOTIFY(NM_CLICK, IDC_LABEL_DISPLAY, OnClickLabelDisplay)
	ON_BN_CLICKED(IDC_UP_BTN, OnClickUpBtn)
	ON_BN_CLICKED(IDC_DOWN_BTN, OnClickDownBtn)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_LABEL_DISPLAY, OnItemchangedLabelDisplay)
	ON_CBN_SELCHANGE(IDC_IRCFG_LABELID_DROPDWN, OnSelchangeIrcfgLabelidDropdwn)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIRLabelCfg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CIRLabelCfg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();	//*YL*

	cSelection		= 0;
	m_iFormStatus	= 0;
	m_bDialogStatus	= false;
	m_bAddInProgress	= false;
	m_bEditInProgress	= false;

	
	

	if (!m_IR_UpBtn.LoadBitmaps(IDB_BT_UP_DOWN, IDB_BT_UP,IDB_BT_UP_FOCUS)
			||!m_IR_DownBtn.LoadBitmaps(IDB_BT_DOWN_UP,IDB_BT_DOWN,IDB_BT_DOWN_FOCUS) )
	{
			TRACE0("Failed to load bitmaps for buttons\n");
			AfxThrowResourceException();
	}
	//HICON	m_icon_up, m_icon_down;
	//m_IR_UpBtn.SetIcon(m_icon_up);

	//m_IR_DownBtn.SetIcon(m_icon_down);

	CReportCtrl *pList = &m_IRLblDisplay;
	pList->ShowWindow(TRUE);
	pList->SetGridLines(TRUE);
	pList->SetHeadings(("Label ID,85; Description,450;"));

	case3HideWindow();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

// ------------------------------------------------------------------------- //
//       Implementation Functions for User Actions
// ------------------------------------------------------------------------- //
// --------------- Select from IR Type Dropdown List ----------------------- //
void CIRLabelCfg::OnSelchangeLblList() 
{
	int		nItem(0), nArrayCount(0);
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->ShowWindow(TRUE);
	pList->SetGridLines(TRUE);

	m_bDialogStatus	= false;
	case3HideWindow();

	if (m_bAddInProgress)
		OnAddIRLabel();
	if (m_bEditInProgress) {
		m_bEditInProgress = false;
		m_bDialogStatus = false;
		m_iFormStatus = 0;
		GetDlgItem(IDC_ADDBTN)->EnableWindow(TRUE);
		GetDlgItem(IDC_EDITBTN)->SetWindowText("Edit");
		GetDlgItem(IDC_DELBTN)->EnableWindow(TRUE);

		case3HideWindow();
	}

	m_IrSourceBuffer.RemoveAll();
	m_IrAccTypeBuffer.RemoveAll();
	m_IrRoadStateBuffer.RemoveAll();
	m_IrTowingTypeBuffer.RemoveAll();
	m_IrDangerTypeBuffer.RemoveAll();
	m_IrPartnerTypeBuffer.RemoveAll();
	m_IrRdwkTypeBuffer.RemoveAll();
	m_IrObstacleTypeBuffer.RemoveAll();
	m_IrTrafficStateBuffer.RemoveAll();
	m_IrBrkdnTypeBuffer.RemoveAll();
	m_IrVisibilityBuffer.RemoveAll();
	m_IrOpinionBuffer.RemoveAll();
	m_IrWeatherEventBuffer.RemoveAll();
	m_IrWeatherDetailBuffer.RemoveAll();
	m_IrVehCatBuffer.RemoveAll();

	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "Source") 
	{
		nArrayCount = pApp->pIRHandling->IrSourceBuffer.GetSize();
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrSourceBuffer.Add(pApp->pIRHandling->IrSourceBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewSourceStruct();
	}
	else if (szEdit == "Accident Type") 
	{
		nArrayCount = pApp->pIRHandling->IrAccTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrAccTypeBuffer.Add(pApp->pIRHandling->IrAccTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewAccType();
	}
	else if (szEdit == "Road State") 
	{
		nArrayCount = pApp->pIRHandling->IrRoadStateBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrRoadStateBuffer.Add(pApp->pIRHandling->IrRoadStateBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewRoadStateStruct();
	}
	else if (szEdit == "Towing Type") 
	{
		nArrayCount = pApp->pIRHandling->IrTowingTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrTowingTypeBuffer.Add(pApp->pIRHandling->IrTowingTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewTowingTypeStruct();
	}
	else if (szEdit == "Danger Type") 
	{
		nArrayCount = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrDangerTypeBuffer.Add(pApp->pIRHandling->IrDangerTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewDangerTypeStruct();
	}
	else if (szEdit == "Partner Type") 
	{
		nArrayCount = pApp->pIRHandling->IrPartnerTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrPartnerTypeBuffer.Add(pApp->pIRHandling->IrPartnerTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewPartnerTypeStruct();
	}
	else if (szEdit == "Roadwork Type") 
	{
		nArrayCount = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrRdwkTypeBuffer.Add(pApp->pIRHandling->IrRdwkTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewRwTypeStruct();
	}
	else if (szEdit == "Obstacle Type") 
	{
		nArrayCount = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrObstacleTypeBuffer.Add(pApp->pIRHandling->IrObstacleTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewObstacleTypeStruct();
	}
	else if (szEdit == "Traffic State") 
	{
		nArrayCount = pApp->pIRHandling->IrTrafficStateBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrTrafficStateBuffer.Add(pApp->pIRHandling->IrTrafficStateBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewTrafficStateStruct();
	}
	else if (szEdit == "Breakdown Type") 
	{
		nArrayCount = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrBrkdnTypeBuffer.Add(pApp->pIRHandling->IrBrkdnTypeBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewBreakdnTypeStruct();
	}
	else if (szEdit == "Visibility") 
	{
		nArrayCount = pApp->pIRHandling->IrVisibilityBuffer.GetSize();							
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrVisibilityBuffer.Add(pApp->pIRHandling->IrVisibilityBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispVisibilityStruct();
	}
	else if (szEdit == "Opinion") 
	{
		nArrayCount = pApp->pIRHandling->IrOpinionBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrOpinionBuffer.Add(pApp->pIRHandling->IrOpinionBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewOpinionStruct();
	}
	else if (szEdit == "Weather Event") 
	{
		nArrayCount = pApp->pIRHandling->IrWeatherEventBuffer.GetSize();					
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrWeatherEventBuffer.Add(pApp->pIRHandling->IrWeatherEventBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,85; Description,450;"));
		displayIRLabel(1);
		dispViewWeatherEventStruct();
	}
	else if (szEdit == "Weather Detail") 
	{
		nArrayCount = pApp->pIRHandling->IrWeatherDetailBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrWeatherDetailBuffer.Add(pApp->pIRHandling->IrWeatherDetailBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Event ID,80; Detail ID,80; Description,360;"));
		displayIRLabel(2);
		dispViewWeatherDetailStruct();
	}
	else if (szEdit == "Vehicle Category") 
	{
		nArrayCount = pApp->pIRHandling->IrVehCatBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) 
			m_IrVehCatBuffer.Add(pApp->pIRHandling->IrVehCatBuffer[nItem]);

		pList->DeleteAllColumns();
		pList->SetHeadings(("Label ID,80; Tow Flag,80; Description,360;"));
		displayIRLabel(3);
		dispViewVehCateStruct();
	}
}
// --------------- Select from Existing List ------------------------------- //
void CIRLabelCfg::OnClickLabelDisplay(NMHDR* pNMHDR, LRESULT* pResult) 
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	refreshView();
	*pResult = 0;
}

void CIRLabelCfg::OnItemchangedLabelDisplay(NMHDR* pNMHDR, LRESULT* pResult) 
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	refreshView();
	*pResult = 0;
}

// --------------- Add a new IR Label -------------------------------------- //
void CIRLabelCfg::OnAddIRLabel() 
{
	// Check for a selected IR Label Type
	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "")
	{
		IWErrorMsgDlg	dlg;
		dlg.nType = 1;
		dlg.m_sMsg.Format("Please select an IR Label Type to add.");
		dlg.DoModal();
		return;
	}

	m_bAddInProgress = !m_bAddInProgress;

	if (m_bAddInProgress)
	{
		int		nItem, nRecSize(0), nDispSize(0), nSelPos;
		CString str_ID, str_DispSeq;

		CReportCtrl *pList = &m_IRLblDisplay;
		nDispSize = pList->GetFirstSelectedItem(-1);
		if (nDispSize == -1)
			nDispSize = pList->GetItemCount();

		m_iFormStatus = 1;
		GetDlgItem(IDC_ADDBTN)->SetWindowText("Cancel Add");
		GetDlgItem(IDC_EDITBTN)->EnableWindow(FALSE);
		GetDlgItem(IDC_DELBTN)->EnableWindow(FALSE);
		GetDlgItem(IDC_UP_BTN)->EnableWindow(FALSE);
		GetDlgItem(IDC_DOWN_BTN)->EnableWindow(FALSE);
		m_IR_DescName.SetWindowText("");

		if (szEdit == "Source")				
		{
			nRecSize = pApp->pIRHandling->IrSourceBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrSourceBuffer[i].SOURCE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Accident Type")		
		{
			nRecSize = pApp->pIRHandling->IrAccTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrAccTypeBuffer[i].ACC_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Road State")		
		{
			nRecSize = pApp->pIRHandling->IrRoadStateBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrRoadStateBuffer[i].ROAD_STATE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Towing Type")		
		{
			nRecSize = pApp->pIRHandling->IrTowingTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrTowingTypeBuffer[i].TOWING_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Danger Type")		
		{
			nRecSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrDangerTypeBuffer[i].DANGER_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Partner Type")	
		{	
			nRecSize = pApp->pIRHandling->IrPartnerTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrPartnerTypeBuffer[i].PARTNER_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Roadwork Type")		
		{
			nRecSize = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrRdwkTypeBuffer[i].RDWK_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Obstacle Type")	
		{
			nRecSize = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Traffic State")	
		{
			nRecSize = pApp->pIRHandling->IrTrafficStateBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrTrafficStateBuffer[i].TRAFFIC_STATE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Breakdown Type")	
		{
			nRecSize = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrBrkdnTypeBuffer[i].BREAKDOWN_TYPE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Visibility")		
		{
			nRecSize = pApp->pIRHandling->IrVisibilityBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrVisibilityBuffer[i].VISIBILITY_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Opinion")			
		{
			nRecSize = pApp->pIRHandling->IrOpinionBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrOpinionBuffer[i].OPINION_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Weather Event")	
		{
			nRecSize = pApp->pIRHandling->IrWeatherEventBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrWeatherEventBuffer[i].WEATHER_EVENT_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case1ShowWindow();
		}
		else if (szEdit == "Weather Detail")	
		{
			//*YL*-----------------------------------------------------------------------------
			/*
			nRecSize = pApp->pIRHandling->IrWeatherDetailBuffer.GetSize();
			str_ID.Format("%d", (nRecSize - 1));	//*YL*
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case2ShowWindow();
			*/

			int iEventID = 0;
			int iSel = pList->GetFirstSelectedItem(-1);
			if (iSel != -1) {
				iEventID = atoi(pList->GetItemText(iSel, 0));	// Event ID
			}

			m_IrWeatherEventBuffer.Copy(pApp->pIRHandling->IrWeatherEventBuffer);
     		m_IrWeatherDetailBuffer.Copy(pApp->pIRHandling->IrWeatherDetailBuffer);
			m_LabelID_List.ResetContent();

			CString sDesc = "";
			int i, j;
			int iSizeEvent = m_IrWeatherEventBuffer.GetSize();
			int iSizeDetail = m_IrWeatherDetailBuffer.GetSize();
			int iTmp, iBID = -1;

			for (i = 0; i < iSizeEvent; i++) {	
				str_ID.Format("%d", m_IrWeatherEventBuffer[i].WEATHER_EVENT_ID);
				m_LabelID_List.AddString(str_ID + " - " + m_IrWeatherEventBuffer[i].WEATHER_EVENT_DESC);
				if (m_IrWeatherEventBuffer[i].WEATHER_EVENT_ID == iEventID) {
					m_LabelID_List.SetCurSel(m_LabelID_List.GetCount() - 1);
				}
			}

			for (j = 0; j < iSizeDetail; j++) {
				if (m_IrWeatherDetailBuffer[j].WEATHER_EVENT_ID == iEventID) {
					iTmp = m_IrWeatherDetailBuffer[j].WEATHER_DETAIL_ID;
					if (iTmp > iBID) iBID = iTmp;
				}
			}
			
			str_ID.Format("%d", (iBID + 1));
			m_IR_DetailTF.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize + 1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);

			case2ShowWindow();
			//*YL*-----------------------------------------------------------------------------
		}
		else if (szEdit == "Vehicle Category")	
		{
			nRecSize = pApp->pIRHandling->IrVehCatBuffer.GetSize();
			
			//*YL*------------------------------------------------------------------------
			//str_ID.Format("%d", (nRecSize+1)); // Temporary nRecSize+1; will add algo to find largest index later	//*YL*

			int iTmp, iBID = -1;
			for (int i = 0; i < nRecSize; i++) {
				iTmp = pApp->pIRHandling->IrVehCatBuffer[i].VEH_CATE_ID;
				if (iTmp > iBID) iBID = iTmp;
			}
			str_ID.Format("%d", (iBID + 1));
			m_IR_DetailTF.SetWindowText("");
			//*YL*------------------------------------------------------------------------
			
			m_IR_ID.SetWindowText(str_ID);

			str_DispSeq.Format("%d", (nDispSize+1));
			m_IR_DispSeq.SetWindowText(str_DispSeq);
			case2ShowWindow();
		}
		pList->SetFocus();
	}
	else
	{
		m_iFormStatus = 0;
		GetDlgItem(IDC_ADDBTN)->SetWindowText("Add");
		GetDlgItem(IDC_EDITBTN)->EnableWindow(TRUE);
		GetDlgItem(IDC_DELBTN)->EnableWindow(TRUE);
		GetDlgItem(IDC_UP_BTN)->EnableWindow(TRUE);
		GetDlgItem(IDC_DOWN_BTN)->EnableWindow(TRUE);
		case3HideWindow();
	}
}

// --------------- Edit an IR Label ---------------------------------------- //
void CIRLabelCfg::OnEditIRLabel() 
{
	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "")
	{
		IWErrorMsgDlg	dlg;
		dlg.nType = 1;
		dlg.m_sMsg.Format("Please select an IR Label Type to edit.");
		dlg.DoModal();
		return;
	}

	CReportCtrl *pList = &m_IRLblDisplay;
	if (m_bEditInProgress == false) {
		int nSel= pList->GetNextItem(-1, LVNI_SELECTED);
		if (nSel == -1)
		{
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Please select a label to edit.");
			ErrMsgDlg.DoModal();
			return;
		}
	}

	m_bEditInProgress = !m_bEditInProgress;

	if (m_bEditInProgress)
	{
		m_bDialogStatus = true;
		m_iFormStatus = 2;
		GetDlgItem(IDC_ADDBTN)->EnableWindow(FALSE);
		GetDlgItem(IDC_EDITBTN)->SetWindowText("Cancel Edit");
		GetDlgItem(IDC_DELBTN)->EnableWindow(FALSE);
		refreshView();
		pList->SetFocus();
	}
	else
	{
		m_bDialogStatus = false;
		m_iFormStatus = 0;
		GetDlgItem(IDC_ADDBTN)->EnableWindow(TRUE);
		GetDlgItem(IDC_EDITBTN)->SetWindowText("Edit");
		GetDlgItem(IDC_DELBTN)->EnableWindow(TRUE);

		OnSelchangeLblList();
		case3HideWindow();
	}
}
// --------------- Delete an IR Label -------------------------------------- //
void CIRLabelCfg::OnDelLabelBtn() 
{
	try {
		m_IRLblFields.GetWindowText(szEdit);
		if (szEdit == "")
		{
			IWErrorMsgDlg	dlg;
			dlg.nType = 1;
			dlg.m_sMsg.Format("Please select an IR Label Type.");
			dlg.DoModal();
			return;
		}

		CReportCtrl *pList = &m_IRLblDisplay;
		int nSel= pList->GetNextItem(-1, LVNI_SELECTED);
		if (nSel == -1)
		{
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Please select a label to delete.");
			ErrMsgDlg.DoModal();
			return;
		}
		else
		{
			IWErrorMsgDlg	QnsMsgDlg;
			IWErrorMsgDlg	ErrMsgDlg;

			QnsMsgDlg.nType = 2;
			QnsMsgDlg.m_sTitle.Format("Confirm Delete");
			QnsMsgDlg.m_sMsg.Format("Do you want to delete the selected label?");
			QnsMsgDlg.DoModal();
			if (QnsMsgDlg.m_iReturn == IDNO)
				return;

			int		nItem(0), nArrayCount(0);
			short	iCurrDispSeq(0);
			bool	bLabelExist = false;
			CString	str_Lbl, str_ID;

			if (szEdit == "Source")
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrSourceBuffer.GetSize();
				m_IrSourceBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrSourceBuffer.Add(pApp->pIRHandling->IrSourceBuffer[nItem]);
					str_Lbl.Format("%d", m_IrSourceBuffer[nItem].SOURCE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrSourceBuffer[nItem].DISP_SEQ;
						m_IrSourceBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrSourceBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrSourceBuffer[nItem].DISP_SEQ = m_IrSourceBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_source;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteSourceType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrSourceBuffer.GetSize();
						pApp->pIRHandling->IrSourceBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrSourceBuffer.Add(m_IrSourceBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Accident Type")
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrAccTypeBuffer.GetSize();
				m_IrAccTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrAccTypeBuffer.Add(pApp->pIRHandling->IrAccTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrAccTypeBuffer[nItem].ACC_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrAccTypeBuffer[nItem].DISP_SEQ;
						m_IrAccTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrAccTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrAccTypeBuffer[nItem].DISP_SEQ = m_IrAccTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_acc_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteAccidentType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrAccTypeBuffer.GetSize();
						pApp->pIRHandling->IrAccTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrAccTypeBuffer.Add(m_IrAccTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Road State")
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrRoadStateBuffer.GetSize();
				m_IrRoadStateBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrRoadStateBuffer.Add(pApp->pIRHandling->IrRoadStateBuffer[nItem]);
					str_Lbl.Format("%d", m_IrRoadStateBuffer[nItem].ROAD_STATE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrRoadStateBuffer[nItem].DISP_SEQ;
						m_IrRoadStateBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrRoadStateBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrRoadStateBuffer[nItem].DISP_SEQ = m_IrRoadStateBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_road_state;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteRoadStateType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrRoadStateBuffer.GetSize();
						pApp->pIRHandling->IrRoadStateBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrRoadStateBuffer.Add(m_IrRoadStateBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Towing Type")
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrTowingTypeBuffer.GetSize();
				m_IrTowingTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrTowingTypeBuffer.Add(pApp->pIRHandling->IrTowingTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrTowingTypeBuffer[nItem].TOWING_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrTowingTypeBuffer[nItem].DISP_SEQ;
						m_IrTowingTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrTowingTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrTowingTypeBuffer[nItem].DISP_SEQ = m_IrTowingTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_towing_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteTowingType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrTowingTypeBuffer.GetSize();
						pApp->pIRHandling->IrTowingTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrTowingTypeBuffer.Add(m_IrTowingTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Danger Type")
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();
				m_IrDangerTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrDangerTypeBuffer.Add(pApp->pIRHandling->IrDangerTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrDangerTypeBuffer[nItem].DANGER_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrDangerTypeBuffer[nItem].DISP_SEQ;
						m_IrDangerTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrDangerTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrDangerTypeBuffer[nItem].DISP_SEQ = m_IrDangerTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_danger_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteDangerType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrDangerTypeBuffer.GetSize();
						pApp->pIRHandling->IrDangerTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrDangerTypeBuffer.Add(m_IrDangerTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Partner Type")
			{	
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrPartnerTypeBuffer.GetSize();
				m_IrPartnerTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrPartnerTypeBuffer.Add(pApp->pIRHandling->IrPartnerTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrPartnerTypeBuffer[nItem].PARTNER_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrPartnerTypeBuffer[nItem].DISP_SEQ;
						m_IrPartnerTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrPartnerTypeBuffer[nItem].DISP_SEQ = m_IrPartnerTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_partner_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WritePartnerType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrPartnerTypeBuffer.GetSize();
						pApp->pIRHandling->IrPartnerTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrPartnerTypeBuffer.Add(m_IrPartnerTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Roadwork Type")
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();
				m_IrRdwkTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrRdwkTypeBuffer.Add(pApp->pIRHandling->IrRdwkTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrRdwkTypeBuffer[nItem].RDWK_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrRdwkTypeBuffer[nItem].DISP_SEQ;
						m_IrRdwkTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrRdwkTypeBuffer[nItem].DISP_SEQ = m_IrRdwkTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_rdwk_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteRoadWorkType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrRdwkTypeBuffer.GetSize();
						pApp->pIRHandling->IrRdwkTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrRdwkTypeBuffer.Add(m_IrRdwkTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Obstacle Type") 
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();
				m_IrObstacleTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrObstacleTypeBuffer.Add(pApp->pIRHandling->IrObstacleTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrObstacleTypeBuffer[nItem].OBSTACLE_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrObstacleTypeBuffer[nItem].DISP_SEQ;
						m_IrObstacleTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrObstacleTypeBuffer[nItem].DISP_SEQ = m_IrObstacleTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_obstacle_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteObstacleType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrObstacleTypeBuffer.GetSize();
						pApp->pIRHandling->IrObstacleTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrObstacleTypeBuffer.Add(m_IrObstacleTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Traffic State")			
			{			
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrTrafficStateBuffer.GetSize();
				m_IrTrafficStateBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrTrafficStateBuffer.Add(pApp->pIRHandling->IrTrafficStateBuffer[nItem]);
					str_Lbl.Format("%d", m_IrTrafficStateBuffer[nItem].TRAFFIC_STATE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrTrafficStateBuffer[nItem].DISP_SEQ;
						m_IrTrafficStateBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrTrafficStateBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrTrafficStateBuffer[nItem].DISP_SEQ = m_IrTrafficStateBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_traffic_state;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteTrafficStateType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrTrafficStateBuffer.GetSize();
						pApp->pIRHandling->IrTrafficStateBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrTrafficStateBuffer.Add(m_IrTrafficStateBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Breakdown Type") 
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();
				m_IrBrkdnTypeBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrBrkdnTypeBuffer.Add(pApp->pIRHandling->IrBrkdnTypeBuffer[nItem]);
					str_Lbl.Format("%d", m_IrBrkdnTypeBuffer[nItem].BREAKDOWN_TYPE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrBrkdnTypeBuffer[nItem].DISP_SEQ;
						m_IrBrkdnTypeBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrBrkdnTypeBuffer[nItem].DISP_SEQ = m_IrBrkdnTypeBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_brkdn_type;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteBreakdnType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrBrkdnTypeBuffer.GetSize();
						pApp->pIRHandling->IrBrkdnTypeBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrBrkdnTypeBuffer.Add(m_IrBrkdnTypeBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Visibility") 
			{	
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrVisibilityBuffer.GetSize();
				m_IrVisibilityBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrVisibilityBuffer.Add(pApp->pIRHandling->IrVisibilityBuffer[nItem]);
					str_Lbl.Format("%d", m_IrVisibilityBuffer[nItem].VISIBILITY_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrVisibilityBuffer[nItem].DISP_SEQ;
						m_IrVisibilityBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrVisibilityBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrVisibilityBuffer[nItem].DISP_SEQ = m_IrVisibilityBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_visibility;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteVisibilityType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrVisibilityBuffer.GetSize();
						pApp->pIRHandling->IrVisibilityBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrVisibilityBuffer.Add(m_IrVisibilityBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Opinion") 
			{		
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrOpinionBuffer.GetSize();
				m_IrOpinionBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrOpinionBuffer.Add(pApp->pIRHandling->IrOpinionBuffer[nItem]);
					str_Lbl.Format("%d", m_IrOpinionBuffer[nItem].OPINION_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrOpinionBuffer[nItem].DISP_SEQ;
						m_IrOpinionBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrOpinionBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrOpinionBuffer[nItem].DISP_SEQ = m_IrOpinionBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_opinion;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteOpinionType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrOpinionBuffer.GetSize();
						pApp->pIRHandling->IrOpinionBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrOpinionBuffer.Add(m_IrOpinionBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Weather Event") 
			{	
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrWeatherEventBuffer.GetSize();
				m_IrWeatherEventBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrWeatherEventBuffer.Add(pApp->pIRHandling->IrWeatherEventBuffer[nItem]);
					str_Lbl.Format("%d", m_IrWeatherEventBuffer[nItem].WEATHER_EVENT_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrWeatherEventBuffer[nItem].DISP_SEQ;
						m_IrWeatherEventBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrWeatherEventBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrWeatherEventBuffer[nItem].DISP_SEQ = m_IrWeatherEventBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;

				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_weather_event;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteWeatherEventType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrWeatherEventBuffer.GetSize();
						pApp->pIRHandling->IrWeatherEventBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrWeatherEventBuffer.Add(m_IrWeatherEventBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Weather Detail") 
			{
				CString	str_Det, str_Detail;
				str_ID	= pList->GetItemText(nSel, 0);	// Event ID
				str_Det	= pList->GetItemText(nSel, 1);	// Detail ID

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrWeatherDetailBuffer.GetSize();
				m_IrWeatherDetailBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrWeatherDetailBuffer.Add(pApp->pIRHandling->IrWeatherDetailBuffer[nItem]);
					str_Lbl.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_EVENT_ID);
					str_Detail.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_DETAIL_ID);
					if ((str_Lbl == str_ID) && (str_Detail == str_Det)) {
						iCurrDispSeq = m_IrWeatherDetailBuffer[nItem].DISP_SEQ;
						m_IrWeatherDetailBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrWeatherDetailBuffer[nItem].DISP_SEQ = m_IrWeatherDetailBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_weather_detail;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteWeatherDetailType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrWeatherDetailBuffer.GetSize();
						pApp->pIRHandling->IrWeatherDetailBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrWeatherDetailBuffer.Add(m_IrWeatherDetailBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Vehicle Category") 
			{
				str_ID = pList->GetItemText(nSel, 0);

				// Load the Global Buffer to the local buffer
				nArrayCount = pApp->pIRHandling->IrVehCatBuffer.GetSize();
				m_IrVehCatBuffer.RemoveAll();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					m_IrVehCatBuffer.Add(pApp->pIRHandling->IrVehCatBuffer[nItem]);
					str_Lbl.Format("%d", m_IrVehCatBuffer[nItem].VEH_CATE_ID);
					if (str_Lbl == str_ID) {
						iCurrDispSeq = m_IrVehCatBuffer[nItem].DISP_SEQ;
						m_IrVehCatBuffer[nItem].DISP_SEQ = -1;
						bLabelExist = true;
					}
				}
				if (!bLabelExist)
					return;

				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrVehCatBuffer[nItem].DISP_SEQ > iCurrDispSeq)
						m_IrVehCatBuffer[nItem].DISP_SEQ = m_IrVehCatBuffer[nItem].DISP_SEQ - 1;
				}

				CWinThread		*tDeleteIRThread;


				m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();
				m_irLabel		= itransport::ir_veh_cate;

				tDeleteIRThread = AfxBeginThread(pApp->pIRHandling->WriteVehCategoryType, this);
				if (tDeleteIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tDeleteIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tDeleteIRThread != NULL) {
							//TerminateThread(tDeleteIRThread->m_hThread, 0); 
							//CloseHandle(tDeleteIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in deleting IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						pList->DeleteItem(nSel);
						nArrayCount = m_IrVehCatBuffer.GetSize();
						pApp->pIRHandling->IrVehCatBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrVehCatBuffer.Add(m_IrVehCatBuffer[nItem]);
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Delete failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
		}
	}
	catch (...)
	{
		AfxMessageBox("Deleting IR label failed");
	}
}	

void CIRLabelCfg::OnBtnApply() 
{
	int nItem(0), nArrayCount(0), response;
	CReportCtrl *pList = &m_IRLblDisplay;
	IWErrorMsgDlg	ErrMsgDlg;

	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "Source")					response = validateCase(1);
	else if (szEdit == "Accident Type")		response = validateCase(1);
	else if (szEdit == "Road State")		response = validateCase(1);
	else if (szEdit == "Towing Type")		response = validateCase(1);
	else if (szEdit == "Danger Type")		response = validateCase(1);
	else if (szEdit == "Partner Type")		response = validateCase(1);
	else if (szEdit == "Roadwork Type")		response = validateCase(1);
	else if (szEdit == "Obstacle Type")		response = validateCase(1);
	else if (szEdit == "Traffic State")		response = validateCase(1);
	else if (szEdit == "Breakdown Type")	response = validateCase(1);
	else if (szEdit == "Visibility")		response = validateCase(1);
	else if (szEdit == "Opinion")			response = validateCase(1);
	else if (szEdit == "Weather Event")		response = validateCase(1);
	else if (szEdit == "Weather Detail")	response = validateCase(2);
	else if (szEdit == "Vehicle Category")	response = validateCase(3);

	if (response == 0)
	{	
		switch(m_iFormStatus)
		{
		// ------- Add IR Display ------------------------------------------ //
		case 1:
		{
			CWinThread		*tAddIRThread;
			

			m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();

			int		int_ID, int_DisSeq, nDisItem(0);
			CString cstr_ID, cstr_DispSeq;
			m_IR_ID.GetWindowText(cstr_ID);
			m_IR_DispSeq.GetWindowText(cstr_DispSeq);	
			int_ID		= atoi(cstr_ID);
			int_DisSeq	= atoi(cstr_DispSeq);

			if (szEdit == "Source")	
			{
				CIRHandling::IrSourceStruct SourceBuffer;
 				SourceBuffer.SOURCE_ID	= (short) int_ID;
 				SourceBuffer.DISP_SEQ	= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(SourceBuffer.SOURCE_DESC);

				nArrayCount = pApp->pIRHandling->IrSourceBuffer.GetSize();
				m_IrSourceBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrSourceBuffer.Add(pApp->pIRHandling->IrSourceBuffer[nItem]);
					if (pApp->pIRHandling->IrSourceBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrSourceBuffer.Add(SourceBuffer);
				while (nItem < nArrayCount) {
					m_IrSourceBuffer.Add(pApp->pIRHandling->IrSourceBuffer[nItem]);
					if (m_IrSourceBuffer[nItem+1].DISP_SEQ > -1)
						m_IrSourceBuffer[nItem+1].DISP_SEQ = m_IrSourceBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_source;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteSourceType, this);
					if (tAddIRThread != NULL) {
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					CIWErrorLog log;
					log.InsertLog("IRLabelCfg","onApply","source - value of m_iThreadRetVal = "+StringUtil::toString(m_iThreadRetVal));
					nArrayCount = m_IrSourceBuffer.GetSize();
					pApp->pIRHandling->IrSourceBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrSourceBuffer.Add(m_IrSourceBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewSourceStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
					}
			}
			else if (szEdit == "Accident Type")			
			{
				CIRHandling::IrAccidentStruct AccidentTypeBuffer;
 				AccidentTypeBuffer.ACC_TYPE_ID	= (short) int_ID;
				AccidentTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(AccidentTypeBuffer.ACC_TYPE_DESC);	

				nArrayCount = pApp->pIRHandling->IrAccTypeBuffer.GetSize();
				m_IrAccTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrAccTypeBuffer.Add(pApp->pIRHandling->IrAccTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrAccTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrAccTypeBuffer.Add(AccidentTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrAccTypeBuffer.Add(pApp->pIRHandling->IrAccTypeBuffer[nItem]);
					if (m_IrAccTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrAccTypeBuffer[nItem+1].DISP_SEQ = m_IrAccTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_acc_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteAccidentType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrAccTypeBuffer.GetSize();
					pApp->pIRHandling->IrAccTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrAccTypeBuffer.Add(m_IrAccTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewAccType();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Road State")				
			{
				CIRHandling::IrRoadStateStruct RoadStateBuffer;
 				RoadStateBuffer.ROAD_STATE_ID	= (short) int_ID;
 				RoadStateBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(RoadStateBuffer.ROAD_STATE_DESC);

				nArrayCount = pApp->pIRHandling->IrRoadStateBuffer.GetSize();
				m_IrRoadStateBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrRoadStateBuffer.Add(pApp->pIRHandling->IrRoadStateBuffer[nItem]);
					if (pApp->pIRHandling->IrRoadStateBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrRoadStateBuffer.Add(RoadStateBuffer);
				while (nItem < nArrayCount) {
					m_IrRoadStateBuffer.Add(pApp->pIRHandling->IrRoadStateBuffer[nItem]);
					if (m_IrRoadStateBuffer[nItem+1].DISP_SEQ > -1)
						m_IrRoadStateBuffer[nItem+1].DISP_SEQ = m_IrRoadStateBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_road_state;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteRoadStateType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrRoadStateBuffer.GetSize();
					pApp->pIRHandling->IrRoadStateBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrRoadStateBuffer.Add(m_IrRoadStateBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewRoadStateStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Towing Type")	
			{
				CIRHandling::IrTowingTypeStruct TowingTypeBuffer;
 				TowingTypeBuffer.TOWING_TYPE_ID	= (short)int_ID;
 				TowingTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(TowingTypeBuffer.TOWING_TYPE_DESC);

				nArrayCount = pApp->pIRHandling->IrTowingTypeBuffer.GetSize();
				m_IrTowingTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrTowingTypeBuffer.Add(pApp->pIRHandling->IrTowingTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrTowingTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrTowingTypeBuffer.Add(TowingTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrTowingTypeBuffer.Add(pApp->pIRHandling->IrTowingTypeBuffer[nItem]);
					if (m_IrTowingTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrTowingTypeBuffer[nItem+1].DISP_SEQ = m_IrTowingTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_towing_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteTowingType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrTowingTypeBuffer.GetSize();
					pApp->pIRHandling->IrTowingTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrTowingTypeBuffer.Add(m_IrTowingTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewTowingTypeStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Danger Type")		
			{				
				CIRHandling::IrDangerTypeStruct DangerTypeBuffer;
				DangerTypeBuffer.DANGER_TYPE_ID	= (short) int_ID;
 				DangerTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(DangerTypeBuffer.DANGER_TYPE_DESC);

				nArrayCount = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();
				m_IrDangerTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrDangerTypeBuffer.Add(pApp->pIRHandling->IrDangerTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrDangerTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrDangerTypeBuffer.Add(DangerTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrDangerTypeBuffer.Add(pApp->pIRHandling->IrDangerTypeBuffer[nItem]);
					if (m_IrDangerTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrDangerTypeBuffer[nItem+1].DISP_SEQ = m_IrDangerTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_danger_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteDangerType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrDangerTypeBuffer.GetSize();
					pApp->pIRHandling->IrDangerTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrDangerTypeBuffer.Add(m_IrDangerTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewDangerTypeStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Partner Type")		
			{
				CIRHandling::IrPartnerTypeStruct PartnerTypeBuffer;
				PartnerTypeBuffer.PARTNER_TYPE_ID	= (short) int_ID;
  				PartnerTypeBuffer.DISP_SEQ			= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(PartnerTypeBuffer.PARTNER_TYPE_DESC);

				nArrayCount = pApp->pIRHandling->IrPartnerTypeBuffer.GetSize();
				m_IrPartnerTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrPartnerTypeBuffer.Add(pApp->pIRHandling->IrPartnerTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrPartnerTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrPartnerTypeBuffer.Add(PartnerTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrPartnerTypeBuffer.Add(pApp->pIRHandling->IrPartnerTypeBuffer[nItem]);
					if (m_IrPartnerTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrPartnerTypeBuffer[nItem+1].DISP_SEQ = m_IrPartnerTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_partner_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WritePartnerType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrPartnerTypeBuffer.GetSize();
					pApp->pIRHandling->IrPartnerTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrPartnerTypeBuffer.Add(m_IrPartnerTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewPartnerTypeStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Roadwork Type")			
			{
				CIRHandling::IrRdwkTypeStruct RdwkTypeBuffer;
 				RdwkTypeBuffer.RDWK_TYPE_ID	= (short) int_ID;
 				RdwkTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(RdwkTypeBuffer.RDWK_TYPE_DESC);	

				nArrayCount = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();
				m_IrRdwkTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrRdwkTypeBuffer.Add(pApp->pIRHandling->IrRdwkTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrRdwkTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrRdwkTypeBuffer.Add(RdwkTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrRdwkTypeBuffer.Add(pApp->pIRHandling->IrRdwkTypeBuffer[nItem]);
					if (m_IrRdwkTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrRdwkTypeBuffer[nItem+1].DISP_SEQ = m_IrRdwkTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_rdwk_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteRoadWorkType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrRdwkTypeBuffer.GetSize();
					pApp->pIRHandling->IrRdwkTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrRdwkTypeBuffer.Add(m_IrRdwkTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewRwTypeStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Obstacle Type")		
			{
				CIRHandling::IrObstacleTypeStruct ObstacleTypeBuffer;
 				ObstacleTypeBuffer.OBSTACLE_TYPE_ID	= (short) int_ID;
				ObstacleTypeBuffer.DISP_SEQ			= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(ObstacleTypeBuffer.OBSTACLE_TYPE_DESC);

				nArrayCount = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();
				m_IrObstacleTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrObstacleTypeBuffer.Add(pApp->pIRHandling->IrObstacleTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrObstacleTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrObstacleTypeBuffer.Add(ObstacleTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrObstacleTypeBuffer.Add(pApp->pIRHandling->IrObstacleTypeBuffer[nItem]);
					if (m_IrObstacleTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrObstacleTypeBuffer[nItem+1].DISP_SEQ = m_IrObstacleTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_obstacle_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteObstacleType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrObstacleTypeBuffer.GetSize();
					pApp->pIRHandling->IrObstacleTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrObstacleTypeBuffer.Add(m_IrObstacleTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewObstacleTypeStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Traffic State")		
			{
				CIRHandling::IrTrafficStateStruct TrafficStateBuffer;
				TrafficStateBuffer.TRAFFIC_STATE_ID	= (short) int_ID;
  				TrafficStateBuffer.DISP_SEQ			= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(TrafficStateBuffer.TRAFFIC_STATE_DESC);

				nArrayCount = pApp->pIRHandling->IrTrafficStateBuffer.GetSize();
				m_IrTrafficStateBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrTrafficStateBuffer.Add(pApp->pIRHandling->IrTrafficStateBuffer[nItem]);
					if (pApp->pIRHandling->IrTrafficStateBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrTrafficStateBuffer.Add(TrafficStateBuffer);
				while (nItem < nArrayCount) {
					m_IrTrafficStateBuffer.Add(pApp->pIRHandling->IrTrafficStateBuffer[nItem]);
					if (m_IrTrafficStateBuffer[nItem+1].DISP_SEQ > -1)
						m_IrTrafficStateBuffer[nItem+1].DISP_SEQ = m_IrTrafficStateBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_traffic_state;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteTrafficStateType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrTrafficStateBuffer.GetSize();
					pApp->pIRHandling->IrTrafficStateBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrTrafficStateBuffer.Add(m_IrTrafficStateBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewTrafficStateStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Breakdown Type")		
			{
				CIRHandling::IrBrkdnTypeStruct BrkdnTypeBuffer;
				BrkdnTypeBuffer.BREAKDOWN_TYPE_ID	= (short) int_ID;
				BrkdnTypeBuffer.DISP_SEQ			= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(BrkdnTypeBuffer.BREAKDOWN_TYPE_DESC);	

				nArrayCount = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();
				m_IrBrkdnTypeBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrBrkdnTypeBuffer.Add(pApp->pIRHandling->IrBrkdnTypeBuffer[nItem]);
					if (pApp->pIRHandling->IrBrkdnTypeBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrBrkdnTypeBuffer.Add(BrkdnTypeBuffer);
				while (nItem < nArrayCount) {
					m_IrBrkdnTypeBuffer.Add(pApp->pIRHandling->IrBrkdnTypeBuffer[nItem]);
					if (m_IrBrkdnTypeBuffer[nItem+1].DISP_SEQ > -1)
						m_IrBrkdnTypeBuffer[nItem+1].DISP_SEQ = m_IrBrkdnTypeBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_brkdn_type;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteBreakdnType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrBrkdnTypeBuffer.GetSize();
					pApp->pIRHandling->IrBrkdnTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrBrkdnTypeBuffer.Add(m_IrBrkdnTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewBreakdnTypeStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Visibility")	
			{
				CIRHandling::IrVisibilityStruct VisibilityBuffer;
				VisibilityBuffer.VISIBILITY_ID	= (short) int_ID;
				VisibilityBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(VisibilityBuffer.VISIBILITY_DESC);

				nArrayCount = pApp->pIRHandling->IrVisibilityBuffer.GetSize();
				m_IrVisibilityBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrVisibilityBuffer.Add(pApp->pIRHandling->IrVisibilityBuffer[nItem]);
					if (pApp->pIRHandling->IrVisibilityBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrVisibilityBuffer.Add(VisibilityBuffer);
				while (nItem < nArrayCount) {
					m_IrVisibilityBuffer.Add(pApp->pIRHandling->IrVisibilityBuffer[nItem]);
					if (m_IrVisibilityBuffer[nItem+1].DISP_SEQ > -1)
						m_IrVisibilityBuffer[nItem+1].DISP_SEQ = m_IrVisibilityBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_visibility;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteVisibilityType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrVisibilityBuffer.GetSize();
					pApp->pIRHandling->IrVisibilityBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrVisibilityBuffer.Add(m_IrVisibilityBuffer[nItem]);

					pList->DeleteAllItems();
					dispVisibilityStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Opinion")			
			{
				CIRHandling::IrOpinionStruct OpinionStructBuffer;
 				OpinionStructBuffer.OPINION_ID	= (short) int_ID;
  				OpinionStructBuffer.DISP_SEQ	= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(OpinionStructBuffer.OPINION_DESC);

				nArrayCount = pApp->pIRHandling->IrOpinionBuffer.GetSize();
				m_IrOpinionBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrOpinionBuffer.Add(pApp->pIRHandling->IrOpinionBuffer[nItem]);
					if (pApp->pIRHandling->IrOpinionBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrOpinionBuffer.Add(OpinionStructBuffer);
				while (nItem < nArrayCount) {
					m_IrOpinionBuffer.Add(pApp->pIRHandling->IrOpinionBuffer[nItem]);
					if (m_IrOpinionBuffer[nItem+1].DISP_SEQ > -1)
						m_IrOpinionBuffer[nItem+1].DISP_SEQ = m_IrOpinionBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_opinion;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteOpinionType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrOpinionBuffer.GetSize();
					pApp->pIRHandling->IrOpinionBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrOpinionBuffer.Add(m_IrOpinionBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewOpinionStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Weather Event")
			{
				CIRHandling::IrWeatherEventStruct WeatherEventBuffer;
 				WeatherEventBuffer.WEATHER_EVENT_ID	= (short) int_ID;
 				WeatherEventBuffer.DISP_SEQ			= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(WeatherEventBuffer.WEATHER_EVENT_DESC);

				nArrayCount = pApp->pIRHandling->IrWeatherEventBuffer.GetSize();
				m_IrWeatherEventBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrWeatherEventBuffer.Add(pApp->pIRHandling->IrWeatherEventBuffer[nItem]);
					if (pApp->pIRHandling->IrWeatherEventBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrWeatherEventBuffer.Add(WeatherEventBuffer);
				while (nItem < nArrayCount) {
					m_IrWeatherEventBuffer.Add(pApp->pIRHandling->IrWeatherEventBuffer[nItem]);
					if (m_IrWeatherEventBuffer[nItem+1].DISP_SEQ > -1)
						m_IrWeatherEventBuffer[nItem+1].DISP_SEQ = m_IrWeatherEventBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_weather_event;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteWeatherEventType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrWeatherEventBuffer.GetSize();
					pApp->pIRHandling->IrWeatherEventBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrWeatherEventBuffer.Add(m_IrWeatherEventBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewWeatherEventStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Weather Detail")	
			{
				int_ID = GetEventID();	//*YL*

				CString cstr_EventID;
				m_IR_DetailTF.GetWindowText(cstr_EventID);
				int int_EventID	= atoi(cstr_EventID);

				if ((int_ID < 0) || (int_EventID < 0)) {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("The values selected for the ID fields are not valid!");
					ErrMsgDlg.DoModal();
					return;
				}

				CIRHandling::IrWeatherDetailStruct WeatherDetailBuffer;
 				WeatherDetailBuffer.WEATHER_EVENT_ID	= (short) int_ID;
 				WeatherDetailBuffer.WEATHER_DETAIL_ID	= (short) int_EventID;
 				WeatherDetailBuffer.DISP_SEQ			= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(WeatherDetailBuffer.WEATHER_DETAIL_DESC);	

				nArrayCount = pApp->pIRHandling->IrWeatherDetailBuffer.GetSize();
				m_IrWeatherDetailBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrWeatherDetailBuffer.Add(pApp->pIRHandling->IrWeatherDetailBuffer[nItem]);
					if (pApp->pIRHandling->IrWeatherDetailBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrWeatherDetailBuffer.Add(WeatherDetailBuffer);
				while (nItem < nArrayCount) {
					m_IrWeatherDetailBuffer.Add(pApp->pIRHandling->IrWeatherDetailBuffer[nItem]);
					if (m_IrWeatherDetailBuffer[nItem+1].DISP_SEQ > -1)
						m_IrWeatherDetailBuffer[nItem+1].DISP_SEQ = m_IrWeatherDetailBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_weather_detail;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteWeatherDetailType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrWeatherDetailBuffer.GetSize();
					pApp->pIRHandling->IrWeatherDetailBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrWeatherDetailBuffer.Add(m_IrWeatherDetailBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewWeatherDetailStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Vehicle Category")
			{
				CString cstr_TowFlag;
				m_IR_DetailTF.GetWindowText(cstr_TowFlag);
				int int_TowFlag	= atoi(cstr_TowFlag);

				if ((int_TowFlag < 0) || (int_TowFlag > 3)) {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("The range of value for the Tow Flag field is 0 ~ 3!");
					ErrMsgDlg.DoModal();
					return;
				}

				CIRHandling::IrVehCateStruct VehicleCatBuffer;
 				VehicleCatBuffer.VEH_CATE_ID	= (short) int_ID;
 				VehicleCatBuffer.TOW_FLAG		= (short) int_TowFlag;
 				VehicleCatBuffer.DISP_SEQ		= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(VehicleCatBuffer.VEH_CATE_DESC);
 
				nArrayCount = pApp->pIRHandling->IrVehCatBuffer.GetSize();
				m_IrVehCatBuffer.RemoveAll();
				nItem = 0;
				nDisItem = 0;
				while (nDisItem < (int_DisSeq-1)) {
					m_IrVehCatBuffer.Add(pApp->pIRHandling->IrVehCatBuffer[nItem]);
					if (pApp->pIRHandling->IrVehCatBuffer[nItem].DISP_SEQ > -1)
						nDisItem++;
					nItem++;
				}
				m_IrVehCatBuffer.Add(VehicleCatBuffer);
				while (nItem < nArrayCount) {
					m_IrVehCatBuffer.Add(pApp->pIRHandling->IrVehCatBuffer[nItem]);
					if (m_IrVehCatBuffer[nItem+1].DISP_SEQ > -1)
						m_IrVehCatBuffer[nItem+1].DISP_SEQ = m_IrVehCatBuffer[nItem+1].DISP_SEQ + 1;
					nItem++;
				}

				m_irLabel	= itransport::ir_veh_cate;
				tAddIRThread = AfxBeginThread(pApp->pIRHandling->WriteVehCategoryType, this);
				DWORD rt = WaitForSingleObject(tAddIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tAddIRThread != NULL) {
						//TerminateThread(tAddIRThread->m_hThread, 0); 
						//CloseHandle(tAddIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in adding IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrVehCatBuffer.GetSize();
					pApp->pIRHandling->IrVehCatBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrVehCatBuffer.Add(m_IrVehCatBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewVehCateStruct();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Add failed!");
					ErrMsgDlg.DoModal();
				}
			}

			if (m_bAddInProgress)	OnAddIRLabel();
			case3HideWindow();
			break;
		}
		// ------- Edit IR Display ----------------------------------------- //
		case 2:
		{
			CWinThread		*tEditIRThread;
			
			m_pCorbaClient	= pApp->pCorbaIW->GetIwCorbaClient();

			int		int_ID, int_DisSeq, nDisItem(0), nSelectedItem(0);
			CString cstr_ID, cstr_DispSeq;

			m_IR_ID.GetWindowText(cstr_ID);
			m_IR_DispSeq.GetWindowText(cstr_DispSeq);	
			int_ID		= atoi(cstr_ID);
			int_DisSeq	= atoi(cstr_DispSeq);

			if (szEdit == "Source") 
			{
				CIRHandling::IrSourceStruct SourceBuffer;
//				CArray<CIRHandling::IrSourceStruct, CIRHandling::IrSourceStruct> tempSourceBuffer;

 				SourceBuffer.SOURCE_ID	= (short) int_ID;
 				SourceBuffer.DISP_SEQ	= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(SourceBuffer.SOURCE_DESC);

				nArrayCount = m_IrSourceBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrSourceBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrSourceBuffer[nSelectedItem] = SourceBuffer;

//				nArrayCount = m_IrSourceBuffer.GetSize();
//				tempSourceBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempSourceBuffer.Add(m_IrSourceBuffer[nItem]);
//					if (m_IrSourceBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempSourceBuffer.Add(SourceBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempSourceBuffer.Add(m_IrSourceBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrSourceBuffer.RemoveAll();
//				for (nItem=0; nItem<tempSourceBuffer.GetSize(); nItem++)
//					m_IrSourceBuffer.Add(tempSourceBuffer[nItem]);
//				tempSourceBuffer.RemoveAll();

				m_irLabel	= itransport::ir_source;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteSourceType, this);
				if (tEditIRThread != NULL) {
					DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
					if (rt == WAIT_TIMEOUT) {
						if (tEditIRThread != NULL) {
							//TerminateThread(tEditIRThread->m_hThread, 0); 
							//CloseHandle(tEditIRThread->m_hThread);
						}
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
						ErrMsgDlg.DoModal();
					}

					if (m_iThreadRetVal == 1) {
						nArrayCount = m_IrSourceBuffer.GetSize();
						pApp->pIRHandling->IrSourceBuffer.RemoveAll();
						for (nItem=0; nItem<nArrayCount; nItem++)
							pApp->pIRHandling->IrSourceBuffer.Add(m_IrSourceBuffer[nItem]);

						pList->DeleteAllItems();
						dispViewSourceStruct();	
					}
					else {
						ErrMsgDlg.nType = 1;
						ErrMsgDlg.m_sTitle.Format("Error");
						ErrMsgDlg.m_sMsg.Format("Edit failed!");
						ErrMsgDlg.DoModal();
					}
				}
			}
			else if (szEdit == "Accident Type") 
			{
				CIRHandling::IrAccidentStruct AccidentTypeBuffer;
//				CArray<CIRHandling::IrAccidentStruct, CIRHandling::IrAccidentStruct> tempAccTypeBuffer;

 				AccidentTypeBuffer.ACC_TYPE_ID	= (short) int_ID;
 				AccidentTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(AccidentTypeBuffer.ACC_TYPE_DESC);

				nArrayCount = m_IrAccTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrAccTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrAccTypeBuffer[nSelectedItem] = AccidentTypeBuffer;

//				nArrayCount = m_IrAccTypeBuffer.GetSize();
//				tempAccTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempAccTypeBuffer.Add(m_IrAccTypeBuffer[nItem]);
//					if (m_IrAccTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempAccTypeBuffer.Add(AccidentTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempAccTypeBuffer.Add(m_IrAccTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrAccTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempAccTypeBuffer.GetSize(); nItem++)
//					m_IrAccTypeBuffer.Add(tempAccTypeBuffer[nItem]);
//				tempAccTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_acc_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteAccidentType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrAccTypeBuffer.GetSize();
					pApp->pIRHandling->IrAccTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrAccTypeBuffer.Add(m_IrAccTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewAccType();	
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}		
			else if (szEdit == "Road State") 
			{
				CIRHandling::IrRoadStateStruct RoadStateBuffer;
//				CArray<CIRHandling::IrRoadStateStruct, CIRHandling::IrRoadStateStruct> tempRoadStateBuffer;

 				RoadStateBuffer.ROAD_STATE_ID	= (short) int_ID;
 				RoadStateBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(RoadStateBuffer.ROAD_STATE_DESC);

				nArrayCount = m_IrRoadStateBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrRoadStateBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrRoadStateBuffer[nSelectedItem] = RoadStateBuffer;

//				nArrayCount = m_IrRoadStateBuffer.GetSize();
//				tempRoadStateBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempRoadStateBuffer.Add(m_IrRoadStateBuffer[nItem]);
//					if (m_IrRoadStateBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempRoadStateBuffer.Add(RoadStateBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempRoadStateBuffer.Add(m_IrRoadStateBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrRoadStateBuffer.RemoveAll();
//				for (nItem=0; nItem<tempRoadStateBuffer.GetSize(); nItem++)
//					m_IrRoadStateBuffer.Add(tempRoadStateBuffer[nItem]);
//				tempRoadStateBuffer.RemoveAll();

				m_irLabel	= itransport::ir_road_state;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteRoadStateType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrRoadStateBuffer.GetSize();
					pApp->pIRHandling->IrRoadStateBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrRoadStateBuffer.Add(m_IrRoadStateBuffer[nItem]);

					pList->DeleteAllItems();				
					dispViewRoadStateStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Towing Type") 
			{
				CIRHandling::IrTowingTypeStruct TowingTypeBuffer;
// 				CArray<CIRHandling::IrTowingTypeStruct, CIRHandling::IrTowingTypeStruct> tempTowingTypeBuffer;

				TowingTypeBuffer.TOWING_TYPE_ID	= (short)int_ID;
 				TowingTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(TowingTypeBuffer.TOWING_TYPE_DESC);

				nArrayCount = m_IrTowingTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrTowingTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrTowingTypeBuffer[nSelectedItem] = TowingTypeBuffer;

//				nArrayCount = m_IrTowingTypeBuffer.GetSize();
//				tempTowingTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempTowingTypeBuffer.Add(m_IrTowingTypeBuffer[nItem]);
//					if (m_IrTowingTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempTowingTypeBuffer.Add(TowingTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempTowingTypeBuffer.Add(m_IrTowingTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrTowingTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempTowingTypeBuffer.GetSize(); nItem++)
//					m_IrTowingTypeBuffer.Add(tempTowingTypeBuffer[nItem]);
//				tempTowingTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_towing_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteTowingType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrTowingTypeBuffer.GetSize();
					pApp->pIRHandling->IrTowingTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrTowingTypeBuffer.Add(m_IrTowingTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewTowingTypeStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Danger Type") 
			{
				CIRHandling::IrDangerTypeStruct DangerTypeBuffer;
// 				CArray<CIRHandling::IrDangerTypeStruct, CIRHandling::IrDangerTypeStruct> tempDangerTypeBuffer;

				DangerTypeBuffer.DANGER_TYPE_ID	= (short) int_ID;
 				DangerTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(DangerTypeBuffer.DANGER_TYPE_DESC);

				nArrayCount = m_IrDangerTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrDangerTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrDangerTypeBuffer[nSelectedItem] = DangerTypeBuffer;

//				nArrayCount = m_IrDangerTypeBuffer.GetSize();
//				tempDangerTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempDangerTypeBuffer.Add(m_IrDangerTypeBuffer[nItem]);
//					if (m_IrDangerTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempDangerTypeBuffer.Add(DangerTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempDangerTypeBuffer.Add(m_IrDangerTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrDangerTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempDangerTypeBuffer.GetSize(); nItem++)
//					m_IrDangerTypeBuffer.Add(tempDangerTypeBuffer[nItem]);
//				tempDangerTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_danger_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteDangerType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrDangerTypeBuffer.GetSize();
					pApp->pIRHandling->IrDangerTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrDangerTypeBuffer.Add(m_IrDangerTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewDangerTypeStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Partner Type") 
			{
				CIRHandling::IrPartnerTypeStruct PartnerTypeBuffer;
// 				CArray<CIRHandling::IrPartnerTypeStruct, CIRHandling::IrPartnerTypeStruct> tempPartnerTypeBuffer;

				PartnerTypeBuffer.PARTNER_TYPE_ID	= (short) int_ID;
  				PartnerTypeBuffer.DISP_SEQ			= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(PartnerTypeBuffer.PARTNER_TYPE_DESC);

				nArrayCount = m_IrPartnerTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrPartnerTypeBuffer[nSelectedItem] = PartnerTypeBuffer;

//				nArrayCount = m_IrPartnerTypeBuffer.GetSize();
//				tempPartnerTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempPartnerTypeBuffer.Add(m_IrPartnerTypeBuffer[nItem]);
//					if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempPartnerTypeBuffer.Add(PartnerTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempPartnerTypeBuffer.Add(m_IrPartnerTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrPartnerTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempPartnerTypeBuffer.GetSize(); nItem++)
//					m_IrPartnerTypeBuffer.Add(tempPartnerTypeBuffer[nItem]);
//				tempPartnerTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_partner_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WritePartnerType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrPartnerTypeBuffer.GetSize();
					pApp->pIRHandling->IrPartnerTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrPartnerTypeBuffer.Add(m_IrPartnerTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewPartnerTypeStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Roadwork Type") 
			{
				CIRHandling::IrRdwkTypeStruct RdwkTypeBuffer;
// 				CArray<CIRHandling::IrRdwkTypeStruct, CIRHandling::IrRdwkTypeStruct> tempRdwkTypeBuffer;

				RdwkTypeBuffer.RDWK_TYPE_ID	= (short) int_ID;
 				RdwkTypeBuffer.DISP_SEQ		= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(RdwkTypeBuffer.RDWK_TYPE_DESC);	

				nArrayCount = m_IrRdwkTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrRdwkTypeBuffer[nSelectedItem] = RdwkTypeBuffer;

//				nArrayCount = m_IrRdwkTypeBuffer.GetSize();
//				tempRdwkTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempRdwkTypeBuffer.Add(m_IrRdwkTypeBuffer[nItem]);
//					if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempRdwkTypeBuffer.Add(RdwkTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempRdwkTypeBuffer.Add(m_IrRdwkTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrRdwkTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempRdwkTypeBuffer.GetSize(); nItem++)
//					m_IrRdwkTypeBuffer.Add(tempRdwkTypeBuffer[nItem]);
//				tempRdwkTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_rdwk_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteRoadWorkType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrRdwkTypeBuffer.GetSize();
					pApp->pIRHandling->IrRdwkTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrRdwkTypeBuffer.Add(m_IrRdwkTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewRwTypeStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Obstacle Type") 
			{		
				CIRHandling::IrObstacleTypeStruct ObstacleTypeBuffer;
// 				CArray<CIRHandling::IrObstacleTypeStruct, CIRHandling::IrObstacleTypeStruct> tempObstacleTypeBuffer;

				ObstacleTypeBuffer.OBSTACLE_TYPE_ID	= (short) int_ID;
				ObstacleTypeBuffer.DISP_SEQ			= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(ObstacleTypeBuffer.OBSTACLE_TYPE_DESC);

				nArrayCount = m_IrObstacleTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrObstacleTypeBuffer[nSelectedItem] = ObstacleTypeBuffer;

//				nArrayCount = m_IrObstacleTypeBuffer.GetSize();
//				tempObstacleTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempObstacleTypeBuffer.Add(m_IrObstacleTypeBuffer[nItem]);
//					if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempObstacleTypeBuffer.Add(ObstacleTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempObstacleTypeBuffer.Add(m_IrObstacleTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrObstacleTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempObstacleTypeBuffer.GetSize(); nItem++)
//					m_IrObstacleTypeBuffer.Add(tempObstacleTypeBuffer[nItem]);
//				tempObstacleTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_obstacle_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteObstacleType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrObstacleTypeBuffer.GetSize();
					pApp->pIRHandling->IrObstacleTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrObstacleTypeBuffer.Add(m_IrObstacleTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewObstacleTypeStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Traffic State") 
			{
				CIRHandling::IrTrafficStateStruct TrafficStateBuffer;
// 				CArray<CIRHandling::IrTrafficStateStruct, CIRHandling::IrTrafficStateStruct> tempTrafficStateBuffer;

				TrafficStateBuffer.TRAFFIC_STATE_ID	= (short) int_ID;
  				TrafficStateBuffer.DISP_SEQ			= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(TrafficStateBuffer.TRAFFIC_STATE_DESC);

				nArrayCount = m_IrTrafficStateBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrTrafficStateBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrTrafficStateBuffer[nSelectedItem] = TrafficStateBuffer;

//				nArrayCount = m_IrTrafficStateBuffer.GetSize();
//				tempTrafficStateBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempTrafficStateBuffer.Add(m_IrTrafficStateBuffer[nItem]);
//					if (m_IrTrafficStateBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempTrafficStateBuffer.Add(TrafficStateBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempTrafficStateBuffer.Add(m_IrTrafficStateBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrTrafficStateBuffer.RemoveAll();
//				for (nItem=0; nItem<tempTrafficStateBuffer.GetSize(); nItem++)
//					m_IrTrafficStateBuffer.Add(tempTrafficStateBuffer[nItem]);
//				tempTrafficStateBuffer.RemoveAll();

				m_irLabel	= itransport::ir_traffic_state;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteTrafficStateType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrTrafficStateBuffer.GetSize();
					pApp->pIRHandling->IrTrafficStateBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrTrafficStateBuffer.Add(m_IrTrafficStateBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewTrafficStateStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Breakdown Type") 
			{
				CIRHandling::IrBrkdnTypeStruct BrkdnTypeBuffer;
// 				CArray<CIRHandling::IrBrkdnTypeStruct, CIRHandling::IrBrkdnTypeStruct> tempBrkdnTypeBuffer;

				BrkdnTypeBuffer.BREAKDOWN_TYPE_ID	= (short) int_ID;
				BrkdnTypeBuffer.DISP_SEQ			= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(BrkdnTypeBuffer.BREAKDOWN_TYPE_DESC);	

				nArrayCount = m_IrBrkdnTypeBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrBrkdnTypeBuffer[nSelectedItem] = BrkdnTypeBuffer;

//				nArrayCount = m_IrBrkdnTypeBuffer.GetSize();
//				tempBrkdnTypeBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempBrkdnTypeBuffer.Add(m_IrBrkdnTypeBuffer[nItem]);
//					if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempBrkdnTypeBuffer.Add(BrkdnTypeBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempBrkdnTypeBuffer.Add(m_IrBrkdnTypeBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrBrkdnTypeBuffer.RemoveAll();
//				for (nItem=0; nItem<tempBrkdnTypeBuffer.GetSize(); nItem++)
//					m_IrBrkdnTypeBuffer.Add(tempBrkdnTypeBuffer[nItem]);
//				tempBrkdnTypeBuffer.RemoveAll();

				m_irLabel	= itransport::ir_brkdn_type;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteBreakdnType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrBrkdnTypeBuffer.GetSize();
					pApp->pIRHandling->IrBrkdnTypeBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrBrkdnTypeBuffer.Add(m_IrBrkdnTypeBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewBreakdnTypeStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Visibility") 
			{
				CIRHandling::IrVisibilityStruct VisibilityBuffer;
// 				CArray<CIRHandling::IrVisibilityStruct, CIRHandling::IrVisibilityStruct> tempVisibilityBuffer;

				VisibilityBuffer.VISIBILITY_ID	= (short) int_ID;
				VisibilityBuffer.DISP_SEQ		= (short) int_DisSeq;
 				m_IR_DescName.GetWindowText(VisibilityBuffer.VISIBILITY_DESC);

				nArrayCount = m_IrVisibilityBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrVisibilityBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrVisibilityBuffer[nSelectedItem] = VisibilityBuffer;

//				nArrayCount = m_IrVisibilityBuffer.GetSize();
//				tempVisibilityBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempVisibilityBuffer.Add(m_IrVisibilityBuffer[nItem]);
//					if (m_IrVisibilityBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempVisibilityBuffer.Add(VisibilityBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempVisibilityBuffer.Add(m_IrVisibilityBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrVisibilityBuffer.RemoveAll();
//				for (nItem=0; nItem<tempVisibilityBuffer.GetSize(); nItem++)
//					m_IrVisibilityBuffer.Add(tempVisibilityBuffer[nItem]);
//				tempVisibilityBuffer.RemoveAll();

				m_irLabel	= itransport::ir_visibility;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteVisibilityType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrVisibilityBuffer.GetSize();
					pApp->pIRHandling->IrVisibilityBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrVisibilityBuffer.Add(m_IrVisibilityBuffer[nItem]);

					pList->DeleteAllItems();
					dispVisibilityStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Opinion") 
			{	
				CIRHandling::IrOpinionStruct OpinionStructBuffer;
// 				CArray<CIRHandling::IrOpinionStruct, CIRHandling::IrOpinionStruct> tempOpinionBuffer;

				OpinionStructBuffer.OPINION_ID	= (short) int_ID;
  				OpinionStructBuffer.DISP_SEQ	= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(OpinionStructBuffer.OPINION_DESC);

				nArrayCount = m_IrOpinionBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrOpinionBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrOpinionBuffer[nSelectedItem] = OpinionStructBuffer;

//				nArrayCount = m_IrOpinionBuffer.GetSize();
//				tempOpinionBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempOpinionBuffer.Add(m_IrOpinionBuffer[nItem]);
//					if (m_IrOpinionBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempOpinionBuffer.Add(OpinionStructBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempOpinionBuffer.Add(m_IrOpinionBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrOpinionBuffer.RemoveAll();
//				for (nItem=0; nItem<tempOpinionBuffer.GetSize(); nItem++)
//					m_IrOpinionBuffer.Add(tempOpinionBuffer[nItem]);
//				tempOpinionBuffer.RemoveAll();

				m_irLabel	= itransport::ir_opinion;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteOpinionType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrOpinionBuffer.GetSize();
					pApp->pIRHandling->IrOpinionBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrOpinionBuffer.Add(m_IrOpinionBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewOpinionStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Weather Event") 
			{
				CIRHandling::IrWeatherEventStruct WeatherEventBuffer;
//				CArray<CIRHandling::IrWeatherEventStruct, CIRHandling::IrWeatherEventStruct> tempWeatherEventBuffer;

				WeatherEventBuffer.WEATHER_EVENT_ID	= (short) int_ID;
 				WeatherEventBuffer.DISP_SEQ			= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(WeatherEventBuffer.WEATHER_EVENT_DESC);

				nArrayCount = m_IrWeatherEventBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrWeatherEventBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrWeatherEventBuffer[nSelectedItem] = WeatherEventBuffer;

//				nArrayCount = m_IrWeatherEventBuffer.GetSize();
//				tempWeatherEventBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempWeatherEventBuffer.Add(m_IrWeatherEventBuffer[nItem]);
//					if (m_IrWeatherEventBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempWeatherEventBuffer.Add(WeatherEventBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempWeatherEventBuffer.Add(m_IrWeatherEventBuffer[nItem]);
//					nItem++;
//				}
//
//				m_IrWeatherEventBuffer.RemoveAll();
//				for (nItem=0; nItem<tempWeatherEventBuffer.GetSize(); nItem++)
//					m_IrWeatherEventBuffer.Add(tempWeatherEventBuffer[nItem]);
//				tempWeatherEventBuffer.RemoveAll();

				m_irLabel	= itransport::ir_weather_event;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteWeatherEventType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrWeatherEventBuffer.GetSize();
					pApp->pIRHandling->IrWeatherEventBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrWeatherEventBuffer.Add(m_IrWeatherEventBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewWeatherEventStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Weather Detail") 
			{
				int_ID = GetEventID();	//*YL*

				CString cstr_EventID;
				m_IR_DetailTF.GetWindowText(cstr_EventID);
				int int_EventID	= atoi(cstr_EventID);

				if ((int_ID < 0) || (int_EventID < 0)) {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("The values selected for the ID fields are not valid!");
					ErrMsgDlg.DoModal();
					return;
				}

				CIRHandling::IrWeatherDetailStruct WeatherDetailBuffer;
//				CArray<CIRHandling::IrWeatherDetailStruct, CIRHandling::IrWeatherDetailStruct> tempWeatherDetailBuffer;

				WeatherDetailBuffer.WEATHER_EVENT_ID	= (short) int_ID;
 				WeatherDetailBuffer.WEATHER_DETAIL_ID	= (short) int_EventID;
 				WeatherDetailBuffer.DISP_SEQ			= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(WeatherDetailBuffer.WEATHER_DETAIL_DESC);	

				nArrayCount = m_IrWeatherDetailBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrWeatherDetailBuffer[nSelectedItem] = WeatherDetailBuffer;

//				nArrayCount = m_IrWeatherDetailBuffer.GetSize();
//				tempWeatherDetailBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempWeatherDetailBuffer.Add(m_IrWeatherDetailBuffer[nItem]);
//					if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempWeatherDetailBuffer.Add(WeatherDetailBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempWeatherDetailBuffer.Add(m_IrWeatherDetailBuffer[nItem]);
//					nItem++;
//				}
//
//				tempWeatherDetailBuffer.RemoveAll();
//				for (nItem=0; nItem<tempWeatherDetailBuffer.GetSize(); nItem++)
//					m_IrWeatherDetailBuffer.Add(tempWeatherDetailBuffer[nItem]);
//				tempWeatherDetailBuffer.RemoveAll();

				m_irLabel	= itransport::ir_weather_detail;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteWeatherDetailType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrWeatherDetailBuffer.GetSize();
					pApp->pIRHandling->IrWeatherDetailBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrWeatherDetailBuffer.Add(m_IrWeatherDetailBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewWeatherDetailStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			else if (szEdit == "Vehicle Category") 
			{
				CString cstr_TowFlag;
				m_IR_DetailTF.GetWindowText(cstr_TowFlag);
				int int_TowFlag	= atoi(cstr_TowFlag);

				if ((int_TowFlag < 0) || (int_TowFlag > 3)) {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("The range of value for the Tow Flag field is 0 ~ 3!");
					ErrMsgDlg.DoModal();
					return;
				}

				CIRHandling::IrVehCateStruct VehicleCatBuffer;
// 				CArray<CIRHandling::IrVehCateStruct, CIRHandling::IrVehCateStruct> tempVehicleCatBuffer;

				VehicleCatBuffer.VEH_CATE_ID	= (short) int_ID;
 				VehicleCatBuffer.TOW_FLAG		= (short) int_TowFlag;
 				VehicleCatBuffer.DISP_SEQ		= (short) int_DisSeq;
				m_IR_DescName.GetWindowText(VehicleCatBuffer.VEH_CATE_DESC);

				nArrayCount = m_IrVehCatBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) {
					if (m_IrVehCatBuffer[nItem].DISP_SEQ == int_DisSeq) {
						nSelectedItem = nItem;
						break;
					}
				}
				m_IrVehCatBuffer[nSelectedItem] = VehicleCatBuffer;

//				nArrayCount = m_IrVehCatBuffer.GetSize();
//				tempVehicleCatBuffer.RemoveAll();
//				nItem = 0;
//				nDisItem = 0;
//				while (nDisItem < (int_DisSeq-1)) {
//					tempVehicleCatBuffer.Add(m_IrVehCatBuffer[nItem]);
//					if (m_IrVehCatBuffer[nItem].DISP_SEQ > -1)
//						nDisItem++;
//					nItem++;
//				}
//				tempVehicleCatBuffer.Add(VehicleCatBuffer);
//				nItem++;
//				while (nItem < nArrayCount) {
//					tempVehicleCatBuffer.Add(m_IrVehCatBuffer[nItem]);
//					nItem++;
//				}
//
//				tempVehicleCatBuffer.RemoveAll();
//				for (nItem=0; nItem<tempVehicleCatBuffer.GetSize(); nItem++)
//					m_IrVehCatBuffer.Add(tempVehicleCatBuffer[nItem]);
//				tempVehicleCatBuffer.RemoveAll();

				m_irLabel	= itransport::ir_veh_cate;
				tEditIRThread = AfxBeginThread(pApp->pIRHandling->WriteVehCategoryType, this);
				DWORD rt = WaitForSingleObject(tEditIRThread->m_hThread, IR_TIMEOUT_INTERVAL);
				if (rt == WAIT_TIMEOUT) {
					if (tEditIRThread != NULL) {
						//TerminateThread(tEditIRThread->m_hThread, 0); 
						//CloseHandle(tEditIRThread->m_hThread);
					}
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Time out in modifying IR Label.");
					ErrMsgDlg.DoModal();
				}

				if (m_iThreadRetVal == 1) {
					nArrayCount = m_IrVehCatBuffer.GetSize();
					pApp->pIRHandling->IrVehCatBuffer.RemoveAll();
					for (nItem=0; nItem<nArrayCount; nItem++)
						pApp->pIRHandling->IrVehCatBuffer.Add(m_IrVehCatBuffer[nItem]);

					pList->DeleteAllItems();
					dispViewVehCateStruct();
				}
				else {
					ErrMsgDlg.nType = 1;
					ErrMsgDlg.m_sTitle.Format("Error");
					ErrMsgDlg.m_sMsg.Format("Edit failed!");
					ErrMsgDlg.DoModal();
				}
			}
			
			if (m_bEditInProgress) {
				m_bEditInProgress = false;
				m_bDialogStatus = false;
				m_iFormStatus = 0;
				GetDlgItem(IDC_ADDBTN)->EnableWindow(TRUE);
				GetDlgItem(IDC_EDITBTN)->SetWindowText("Edit");
				GetDlgItem(IDC_DELBTN)->EnableWindow(TRUE);
			}
			case3HideWindow();
			break;
		}
		default:
				break;
		}
	}
}	

void CIRLabelCfg::OnClickUpBtn() 
{
	CReportCtrl *pList = &m_IRLblDisplay;
	int	nSel = pList->GetFirstSelectedItem(-1);
	if (nSel > 0)		
	{
		pList->MoveUp(nSel, 1);
		pList->SetFocus();
		pList->UnSelectAllItems();
		pList->SelectItem(nSel-1, FALSE);

		exchangeUpList(nSel);
		
		CString str_DispCounter;
		nSel = pList->GetFirstSelectedItem(-1);
		str_DispCounter.Format("%d", (nSel+1));
		m_IR_DispSeq.SetWindowText(str_DispCounter);
	}
	else
	{
		pList->SetFocus();
	}
}

void CIRLabelCfg::OnClickDownBtn() 
{
	CReportCtrl *pList = &m_IRLblDisplay;
	int	nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	int nRec = pList->GetItemCount();
	int nSeq = nSel +1;
	if ((nSel>=0) && (nSel<nRec-1))
	{
		pList->MoveDown(nSel, 1);
		pList->SetFocus();
		pList->UnSelectAllItems();
		pList->SelectItem(nSel+1, FALSE);

		exchangeDownList(nSel);

		CString str_DispCounter;
		str_DispCounter.Format("%d", nSeq+1);
		m_IR_DispSeq.SetWindowText(str_DispCounter);
	}	
	else
	{
		pList->SetFocus();
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Display Controls
// ------------------------------------------------------------------------- //
void CIRLabelCfg::case1ShowWindow()
{
	m_Label_ID.ShowWindow(SW_SHOW);
	m_Label_EventIDTF.ShowWindow(SW_HIDE);
	m_Label_DispSeq.ShowWindow(SW_SHOW);
	m_Label_DescName.ShowWindow(SW_SHOW);
	m_IR_ID.ShowWindow(SW_SHOW);
	m_LabelID_List.ShowWindow(SW_HIDE);	//*YL*
	m_IR_DetailTF.ShowWindow(SW_HIDE);
	m_IR_DispSeq.ShowWindow(SW_SHOW);
	m_IR_UpBtn.ShowWindow(SW_SHOW);
	m_IR_DownBtn.ShowWindow(SW_SHOW);
	m_IR_DescName.ShowWindow(SW_SHOW);
	m_IR_ApplyBtn.ShowWindow(SW_SHOW);

	m_IR_ID.EnableWindow(FALSE);
}

void CIRLabelCfg::case2ShowWindow()
{
	m_Label_ID.ShowWindow(SW_SHOW);
	m_Label_EventIDTF.ShowWindow(SW_SHOW);
	m_Label_DispSeq.ShowWindow(SW_SHOW);
	m_Label_DescName.ShowWindow(SW_SHOW);
	m_IR_ID.ShowWindow(SW_SHOW);
	m_LabelID_List.ShowWindow(SW_HIDE);	//*YL*
	m_IR_DetailTF.ShowWindow(SW_SHOW);
	m_IR_DispSeq.ShowWindow(SW_SHOW);
	m_IR_UpBtn.ShowWindow(SW_SHOW);
	m_IR_DownBtn.ShowWindow(SW_SHOW);
	m_IR_DescName.ShowWindow(SW_SHOW);
	m_IR_ApplyBtn.ShowWindow(SW_SHOW);

	//*YL*-----------------------------------------------------------------
	//m_IRLblFields.GetWindowText(szEdit);
	//if (szEdit == "Weather Detail")	
	//	m_IR_ID.EnableWindow(TRUE);		
	//else								
	//	m_IR_ID.EnableWindow(FALSE);	


	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "Weather Detail") {
		m_IR_ID.ShowWindow(SW_HIDE);
		m_LabelID_List.ShowWindow(SW_SHOW);
		m_LabelID_List.EnableWindow(m_bAddInProgress);
		m_IR_DetailTF.EnableWindow(FALSE);
	}

	if (szEdit == "Vehicle Category") {
		m_IR_ID.ShowWindow(SW_SHOW);
		m_IR_ID.EnableWindow(FALSE);
		m_LabelID_List.ShowWindow(SW_HIDE);
		m_IR_DetailTF.EnableWindow(m_bAddInProgress);
	}
	//*YL*-----------------------------------------------------------------
}

void CIRLabelCfg::case3HideWindow()
{
	m_Label_ID.ShowWindow(SW_HIDE);
	m_Label_EventIDTF.ShowWindow(SW_HIDE);
	m_Label_DispSeq.ShowWindow(SW_HIDE);
	m_Label_DescName.ShowWindow(SW_HIDE);
	m_IR_ID.ShowWindow(SW_HIDE);
	m_LabelID_List.ShowWindow(SW_HIDE);	//*YL*
	m_IR_DetailTF.ShowWindow(SW_HIDE);
	m_IR_DispSeq.ShowWindow(SW_HIDE);
	m_IR_UpBtn.ShowWindow(SW_HIDE);
	m_IR_DownBtn.ShowWindow(SW_HIDE);
	m_IR_DescName.ShowWindow(SW_HIDE);
	m_IR_ApplyBtn.ShowWindow(SW_HIDE);
}

void CIRLabelCfg::displayIRLabel(int caseNo)
{
	switch(caseNo)
	{
	case 1:	
		m_Label_ID.SetWindowText("Label ID:");
		break;
	case 2:	
		m_Label_ID.SetWindowText("Event ID");
		m_Label_EventIDTF.SetWindowText("Detail ID:");
		break;
	case 3:	
		m_Label_ID.SetWindowText("Label ID");
		m_Label_EventIDTF.SetWindowText("Tow Flag:");
		break;
	default:
		break;
	}
}
// --------------- Refresh View of Edit Label Fields ----------------------- //
void CIRLabelCfg::refreshView()
{
	if (m_bDialogStatus)
	{
		CReportCtrl *pList = &m_IRLblDisplay;
		int	nSel = pList->GetNextItem(-1, LVNI_SELECTED);
		if (nSel != -1)		
		{
			int		nItem(0), nArrayCount(0);
			CString str_Lbl;
			CString str_ID, str_DispSeq;

			m_IRLblFields.GetWindowText(szEdit);
			if (szEdit == "Source")
			{
				nArrayCount = m_IrSourceBuffer.GetSize();
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrSourceBuffer[nItem].SOURCE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0))
					{	
						cSelection = nItem;
						str_ID.Format("%d", m_IrSourceBuffer[nItem].SOURCE_ID);
						str_DispSeq.Format("%d", m_IrSourceBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrSourceBuffer[nItem].SOURCE_DESC);		
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Accident Type") 
			{
				nArrayCount = m_IrAccTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrAccTypeBuffer[nItem].ACC_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrAccTypeBuffer[nItem].ACC_TYPE_ID);
						str_DispSeq.Format("%d", m_IrAccTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrAccTypeBuffer[nItem].ACC_TYPE_DESC);		
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Road State") 
			{
				nArrayCount = m_IrRoadStateBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrRoadStateBuffer[nItem].ROAD_STATE_ID);	
					if (str_Lbl == pList->GetItemText(nSel,0))						
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrRoadStateBuffer[nItem].ROAD_STATE_ID);
						str_DispSeq.Format("%d", m_IrRoadStateBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrRoadStateBuffer[nItem].ROAD_STATE_DESC);	
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Towing Type")
			{
				nArrayCount = m_IrTowingTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrTowingTypeBuffer[nItem].TOWING_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrTowingTypeBuffer[nItem].TOWING_TYPE_ID);
						str_DispSeq.Format("%d", m_IrTowingTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrTowingTypeBuffer[nItem].TOWING_TYPE_DESC);		
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Danger Type")
			{
				nArrayCount = m_IrDangerTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrDangerTypeBuffer[nItem].DANGER_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrDangerTypeBuffer[nItem].DANGER_TYPE_ID);
						str_DispSeq.Format("%d", m_IrDangerTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrDangerTypeBuffer[nItem].DANGER_TYPE_DESC);		
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Partner Type")
			{
				nArrayCount = m_IrPartnerTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrPartnerTypeBuffer[nItem].PARTNER_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrPartnerTypeBuffer[nItem].PARTNER_TYPE_ID);
						str_DispSeq.Format("%d", m_IrPartnerTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrPartnerTypeBuffer[nItem].PARTNER_TYPE_DESC);
						case1ShowWindow();
					}
				}	
			}
			else if (szEdit == "Roadwork Type")
			{
				nArrayCount = m_IrRdwkTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrRdwkTypeBuffer[nItem].RDWK_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrRdwkTypeBuffer[nItem].RDWK_TYPE_ID);
						str_DispSeq.Format("%d", m_IrRdwkTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrRdwkTypeBuffer[nItem].RDWK_TYPE_DESC);
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Obstacle Type") 
			{
				nArrayCount = m_IrObstacleTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrObstacleTypeBuffer[nItem].OBSTACLE_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrObstacleTypeBuffer[nItem].OBSTACLE_TYPE_ID);
						str_DispSeq.Format("%d", m_IrObstacleTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrObstacleTypeBuffer[nItem].OBSTACLE_TYPE_DESC);
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Traffic State") 
			{
				nArrayCount = m_IrTrafficStateBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrTrafficStateBuffer[nItem].TRAFFIC_STATE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrTrafficStateBuffer[nItem].TRAFFIC_STATE_ID);
						str_DispSeq.Format("%d", m_IrTrafficStateBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrTrafficStateBuffer[nItem].TRAFFIC_STATE_DESC);
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Breakdown Type") 
			{
				nArrayCount = m_IrBrkdnTypeBuffer.GetSize();				
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrBrkdnTypeBuffer[nItem].BREAKDOWN_TYPE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0))
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrBrkdnTypeBuffer[nItem].BREAKDOWN_TYPE_ID);
						str_DispSeq.Format("%d", m_IrBrkdnTypeBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrBrkdnTypeBuffer[nItem].BREAKDOWN_TYPE_DESC);
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Visibility") 
			{
				nArrayCount = m_IrVisibilityBuffer.GetSize();							
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrVisibilityBuffer[nItem].VISIBILITY_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						str_ID.Format("%d", m_IrVisibilityBuffer[nItem].VISIBILITY_ID);
						str_DispSeq.Format("%d", m_IrVisibilityBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrVisibilityBuffer[nItem].VISIBILITY_DESC);
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Opinion") 
			{
				nArrayCount = m_IrOpinionBuffer.GetSize();			
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrOpinionBuffer[nItem].OPINION_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{	
						cSelection = nItem;
						str_ID.Format("%d", m_IrOpinionBuffer[nItem].OPINION_ID);
						str_DispSeq.Format("%d", m_IrOpinionBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrOpinionBuffer[nItem].OPINION_DESC);
						case1ShowWindow();
					}
				}
			}
			else if (szEdit == "Weather Event") 
			{
				nArrayCount = m_IrWeatherEventBuffer.GetSize();					
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrWeatherEventBuffer[nItem].WEATHER_EVENT_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{	
						cSelection = nItem;
						str_ID.Format("%d", m_IrWeatherEventBuffer[nItem].WEATHER_EVENT_ID);
						str_DispSeq.Format("%d", m_IrWeatherEventBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrWeatherEventBuffer[nItem].WEATHER_EVENT_DESC);
						case1ShowWindow();				
					}
				}
			}
			else if (szEdit == "Weather Detail") 
			{
				CString	str_DetailID;
				nArrayCount = m_IrWeatherDetailBuffer.GetSize();			
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_EVENT_ID);
					str_DetailID.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_DETAIL_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						if (str_DetailID == pList->GetItemText(nSel, 1)) {
							//*YL*--------------------------------------------------------------
							/*
							cSelection = nItem;
							CString str_EventID;
							str_ID.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_EVENT_ID);
							str_EventID.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_DETAIL_ID);
							str_DispSeq.Format("%d", m_IrWeatherDetailBuffer[nItem].DISP_SEQ);					
							m_IR_ID.SetWindowText(str_ID);
							m_IR_DetailTF.SetWindowText(str_EventID);
							m_IR_DispSeq.SetWindowText(str_DispSeq);
							m_IR_DescName.SetWindowText(m_IrWeatherDetailBuffer[nItem].WEATHER_DETAIL_DESC);
							case2ShowWindow();
							*/

							cSelection = nItem;
							CString str_EventID, sDesc = "";
							str_ID.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_EVENT_ID);
							str_EventID.Format("%d", m_IrWeatherDetailBuffer[nItem].WEATHER_DETAIL_ID);
							str_DispSeq.Format("%d", m_IrWeatherDetailBuffer[nItem].DISP_SEQ);	

							m_IrWeatherEventBuffer.Copy(pApp->pIRHandling->IrWeatherEventBuffer);
							int i, iSize = m_IrWeatherEventBuffer.GetSize();			
							for (i = 0; i < iSize; i++) { 
								if (m_IrWeatherDetailBuffer[nItem].WEATHER_EVENT_ID == m_IrWeatherEventBuffer[i].WEATHER_EVENT_ID) {
									sDesc = m_IrWeatherEventBuffer[i].WEATHER_EVENT_DESC;
									break;
								}
							}

							m_LabelID_List.ResetContent();
							m_LabelID_List.AddString(str_ID + " - " + sDesc);
							m_LabelID_List.SetCurSel(0);
							m_IR_DetailTF.SetWindowText(str_EventID);
							m_IR_DispSeq.SetWindowText(str_DispSeq);
							m_IR_DescName.SetWindowText(m_IrWeatherDetailBuffer[nItem].WEATHER_DETAIL_DESC);
							case2ShowWindow();
							//*YL*--------------------------------------------------------------
						}
					}
				}
			}
			else if (szEdit == "Vehicle Category") 
			{
				nArrayCount = m_IrVehCatBuffer.GetSize();			
				for (nItem=0; nItem<nArrayCount; nItem++) 
				{
					str_Lbl.Format("%d", m_IrVehCatBuffer[nItem].VEH_CATE_ID);
					if (str_Lbl == pList->GetItemText(nSel, 0)) 
					{
						cSelection = nItem;
						CString str_TowFlag;
						str_ID.Format("%d", m_IrVehCatBuffer[cSelection].VEH_CATE_ID);
						str_TowFlag.Format("%d", m_IrVehCatBuffer[nItem].TOW_FLAG);
						str_DispSeq.Format("%d", m_IrVehCatBuffer[nItem].DISP_SEQ);					
						m_IR_ID.SetWindowText(str_ID);
						m_IR_DetailTF.SetWindowText(str_TowFlag);
						m_IR_DispSeq.SetWindowText(str_DispSeq);
						m_IR_DescName.SetWindowText(m_IrVehCatBuffer[nItem].VEH_CATE_DESC);
						case2ShowWindow();	
					}
				}
			}	
		}
	}
}
void CIRLabelCfg::dispViewSourceStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrSourceBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrSourceBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrSourceBuffer[nRec].SOURCE_ID);
			str_DispSeq.Format("%d", m_IrSourceBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrSourceBuffer[nRec].SOURCE_DESC); 
		}
	}
}

void CIRLabelCfg::dispViewAccType()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrAccTypeBuffer.GetSize();
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrAccTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrAccTypeBuffer[nRec].ACC_TYPE_ID);
			str_DispSeq.Format("%d", m_IrAccTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrAccTypeBuffer[nRec].ACC_TYPE_DESC); 
		}
	}
}

void CIRLabelCfg::dispViewRoadStateStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrRoadStateBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{	
		if (m_IrRoadStateBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrRoadStateBuffer[nRec].ROAD_STATE_ID);
			str_DispSeq.Format("%d", m_IrRoadStateBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrRoadStateBuffer[nRec].ROAD_STATE_DESC);
		}
	}
}

void CIRLabelCfg::dispViewTowingTypeStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrTowingTypeBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrTowingTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrTowingTypeBuffer[nRec].TOWING_TYPE_ID);
			str_DispSeq.Format("%d", m_IrTowingTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrTowingTypeBuffer[nRec].TOWING_TYPE_DESC);
		}
	}
}

void CIRLabelCfg::dispViewDangerTypeStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrDangerTypeBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrDangerTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrDangerTypeBuffer[nRec].DANGER_TYPE_ID);
			str_DispSeq.Format("%d", m_IrDangerTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrDangerTypeBuffer[nRec].DANGER_TYPE_DESC);
		}
	}
}
  
void CIRLabelCfg::dispViewPartnerTypeStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrPartnerTypeBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrPartnerTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrPartnerTypeBuffer[nRec].PARTNER_TYPE_ID);
			str_DispSeq.Format("%d", m_IrPartnerTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrPartnerTypeBuffer[nRec].PARTNER_TYPE_DESC);
		}
	}
 }

void CIRLabelCfg::dispViewRwTypeStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrRdwkTypeBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrRdwkTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrRdwkTypeBuffer[nRec].RDWK_TYPE_ID);
			str_DispSeq.Format("%d", m_IrRdwkTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrRdwkTypeBuffer[nRec].RDWK_TYPE_DESC);
		}
	}
}

void CIRLabelCfg::dispViewObstacleTypeStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrObstacleTypeBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrObstacleTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrObstacleTypeBuffer[nRec].OBSTACLE_TYPE_ID);
			str_DispSeq.Format("%d", m_IrObstacleTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrObstacleTypeBuffer[nRec].OBSTACLE_TYPE_DESC);
		}
	}
 }

void CIRLabelCfg::dispViewTrafficStateStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrTrafficStateBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrTrafficStateBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrTrafficStateBuffer[nRec].TRAFFIC_STATE_ID);
			str_DispSeq.Format("%d", m_IrTrafficStateBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrTrafficStateBuffer[nRec].TRAFFIC_STATE_DESC);
		}
	}
}

void CIRLabelCfg::dispViewBreakdnTypeStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrBrkdnTypeBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrBrkdnTypeBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrBrkdnTypeBuffer[nRec].BREAKDOWN_TYPE_ID);
			str_DispSeq.Format("%d", m_IrBrkdnTypeBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrBrkdnTypeBuffer[nRec].BREAKDOWN_TYPE_DESC);
		}
	}
 }

void CIRLabelCfg::dispVisibilityStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrVisibilityBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrVisibilityBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrVisibilityBuffer[nRec].VISIBILITY_ID);
			str_DispSeq.Format("%d", m_IrVisibilityBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrVisibilityBuffer[nRec].VISIBILITY_DESC);
		}
	}
}

void CIRLabelCfg::dispViewOpinionStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrOpinionBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrOpinionBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrOpinionBuffer[nRec].OPINION_ID);
			str_DispSeq.Format("%d", m_IrOpinionBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrOpinionBuffer[nRec].OPINION_DESC);
		}
	}
}

void CIRLabelCfg::dispViewWeatherEventStruct()
{
	CString str_DispSeq, str_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrWeatherEventBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{		
		if (m_IrWeatherEventBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrWeatherEventBuffer[nRec].WEATHER_EVENT_ID);
			str_DispSeq.Format("%d", m_IrWeatherEventBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, m_IrWeatherEventBuffer[nRec].WEATHER_EVENT_DESC);
		}
	}
}

void CIRLabelCfg::dispViewWeatherDetailStruct()
{
	CString str_DispSeq, str_ID, str_Event_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrWeatherDetailBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrWeatherDetailBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrWeatherDetailBuffer[nRec].WEATHER_EVENT_ID);
			str_Event_ID.Format("%d", m_IrWeatherDetailBuffer[nRec].WEATHER_DETAIL_ID);
			str_DispSeq.Format("%d", m_IrWeatherDetailBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, str_Event_ID, m_IrWeatherDetailBuffer[nRec].WEATHER_DETAIL_DESC);
		}
	}
}

void CIRLabelCfg::dispViewVehCateStruct()
{
	CString str_DispSeq, str_ID, str_Event_ID;
	CReportCtrl *pList = &m_IRLblDisplay;
	pList->DeleteAllItems();
	int nArrayCount = m_IrVehCatBuffer.GetSize();	
	for (int nRec=0; nRec<nArrayCount; nRec++)
	{
		if (m_IrVehCatBuffer[nRec].DISP_SEQ >= 0)
		{
			str_ID.Format("%d", m_IrVehCatBuffer[nRec].VEH_CATE_ID);
			str_Event_ID.Format("%d", m_IrVehCatBuffer[nRec].TOW_FLAG);
			str_DispSeq.Format("%d", m_IrVehCatBuffer[nRec].DISP_SEQ);
			pList->InsertItem(nRec, str_ID, str_Event_ID, m_IrVehCatBuffer[nRec].VEH_CATE_DESC);
		}
	}
}

// ------------------------------------------------------------------------- //
//       General Functions for Validating Data, Re-arrangement of Data
// ------------------------------------------------------------------------- //
int CIRLabelCfg::validateCase(int statusFlag)
{
	CString	validateDescription, validateDispSeq;
	CString	validateID, validateDetailTF, validateTowFlag;
	IWErrorMsgDlg dlg;

	int nChoice = 0;
	validateDescription = "";
	validateDispSeq = "";
	validateID = "";
	validateDetailTF = "";
	validateTowFlag = "";

	switch(statusFlag)
	{
	case 1:
		m_IR_DispSeq.GetWindowText(validateDispSeq);
		m_IR_ID.GetWindowText(validateID);		
		m_IR_DescName.GetWindowText(validateDescription);

		if ((validateDispSeq.Compare("")==0) || (validateID.Compare("")==0) || (validateDescription.Compare("")==0))	
		{	
			nChoice = 1;
			dlg.nType = 1;
			dlg.m_sTitle.Format("Error");
			dlg.m_sMsg.Format("One or more options are incomplete! Please check again.");
			dlg.DoModal();
		}
		if ((validateDispSeq.GetLength()>2) || (validateID.GetLength()>2) || (validateDescription.GetLength()>50))	
		{	
			nChoice = 1;
			dlg.nType = 1;
			dlg.m_sTitle.Format("Error");
			dlg.m_sMsg.Format("One or more options exceeded their field length! Please check again.");
			dlg.DoModal();
		}
		if (nChoice == 1)	m_IR_DescName.SetFocus();
		break;
	case 2:
		//m_IR_ID.GetWindowText(validateID);		//*YL*
		validateID.Format("%d", GetEventID());		//*YL*
		m_IR_DispSeq.GetWindowText(validateDispSeq);
		m_IR_DetailTF.GetWindowText(validateDetailTF);
		m_IR_DescName.GetWindowText(validateDescription);

		if ((validateDispSeq.Compare("")==0) || (validateID.Compare("")==0) || (validateDescription.Compare("")==0) ||(validateDetailTF.Compare("")==0) )	
		{	
			nChoice = 1;
			dlg.nType = 1;
			dlg.m_sTitle.Format("Error");
			dlg.m_sMsg.Format("One or more options are incomplete! Please check again.");
			dlg.DoModal();
		}
		if ((validateDispSeq.GetLength()>2) || (validateID.GetLength()>2) || (validateDescription.GetLength()>50) || (validateDetailTF.GetLength()>2))	
		{	
			nChoice = 1;
			dlg.nType = 1;
			dlg.m_sTitle.Format("Error");
			dlg.m_sMsg.Format("One or more options exceeded their field length! Please check again.");
			dlg.DoModal();
		}
		if (nChoice == 1)	m_IR_DescName.SetFocus();
		break;
	case 3:
		m_IR_ID.GetWindowText(validateID);
		m_IR_DispSeq.GetWindowText(validateDispSeq);
		m_IR_DetailTF.GetWindowText(validateTowFlag);
		m_IR_DescName.GetWindowText(validateDescription);

		if ((validateDispSeq.Compare("")==0) || (validateID.Compare("")==0) ||(validateDescription.Compare("")==0) ||(validateTowFlag.Compare("")==0) )	
		{	
			nChoice = 1;
			dlg.nType = 1;
			dlg.m_sTitle.Format("Error");
			dlg.m_sMsg.Format("One or more options are incomplete! Please check again.");
			dlg.DoModal();
		}
		if ((validateDispSeq.GetLength()>2) || (validateID.GetLength()>2) || (validateDescription.GetLength()>50) || (validateTowFlag.GetLength()>1))	
		{	
			nChoice = 1;
			dlg.nType = 1;
			dlg.m_sTitle.Format("Error");
			dlg.m_sMsg.Format("One or more options exceeded their field length! Please check again.");
			dlg.DoModal();
		}
		if (nChoice == 1)	m_IR_DescName.SetFocus();
		break;
	}
	return nChoice;
}

void CIRLabelCfg::exchangeUpList(int nSel)
{
	int		nItem(0), nArrayCount(0), nSelectedItem(0);

	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "Source")
	{
		CIRHandling::IrSourceStruct		tempHolder;
		nArrayCount = m_IrSourceBuffer.GetSize();
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrSourceBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrSourceBuffer[nItem].DISP_SEQ != -1) {
				m_IrSourceBuffer[nItem].DISP_SEQ = m_IrSourceBuffer[nItem].DISP_SEQ + 1;
				m_IrSourceBuffer[nSelectedItem].DISP_SEQ = m_IrSourceBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder						= m_IrSourceBuffer[nItem];
				m_IrSourceBuffer[nItem]			= m_IrSourceBuffer[nSelectedItem];
				m_IrSourceBuffer[nSelectedItem] = tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Accident Type") 
	{
		CIRHandling::IrAccidentStruct	tempHolder;
		nArrayCount = m_IrAccTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrAccTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrAccTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrAccTypeBuffer[nItem].DISP_SEQ = m_IrAccTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrAccTypeBuffer[nSelectedItem].DISP_SEQ = m_IrAccTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder						= m_IrAccTypeBuffer[nItem];
				m_IrAccTypeBuffer[nItem]		= m_IrAccTypeBuffer[nSelectedItem];
				m_IrAccTypeBuffer[nSelectedItem]= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Road State") 
	{
		CIRHandling::IrRoadStateStruct	tempHolder;
		nArrayCount = m_IrRoadStateBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrRoadStateBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrRoadStateBuffer[nItem].DISP_SEQ != -1) {
				m_IrRoadStateBuffer[nItem].DISP_SEQ = m_IrRoadStateBuffer[nItem].DISP_SEQ + 1;
				m_IrRoadStateBuffer[nSelectedItem].DISP_SEQ = m_IrRoadStateBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrRoadStateBuffer[nItem];
				m_IrRoadStateBuffer[nItem]			= m_IrRoadStateBuffer[nSelectedItem];
				m_IrRoadStateBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Towing Type")
	{
		CIRHandling::IrTowingTypeStruct		tempHolder;
		nArrayCount = m_IrTowingTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrTowingTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrTowingTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrTowingTypeBuffer[nItem].DISP_SEQ = m_IrTowingTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrTowingTypeBuffer[nSelectedItem].DISP_SEQ = m_IrTowingTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrTowingTypeBuffer[nItem];
				m_IrTowingTypeBuffer[nItem]			= m_IrTowingTypeBuffer[nSelectedItem];
				m_IrTowingTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Danger Type")
	{
		CIRHandling::IrDangerTypeStruct	tempHolder;
		nArrayCount = m_IrDangerTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrDangerTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrDangerTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrDangerTypeBuffer[nItem].DISP_SEQ = m_IrDangerTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrDangerTypeBuffer[nSelectedItem].DISP_SEQ = m_IrDangerTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrDangerTypeBuffer[nItem];
				m_IrDangerTypeBuffer[nItem]			= m_IrDangerTypeBuffer[nSelectedItem];
				m_IrDangerTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Partner Type")
	{
		CIRHandling::IrPartnerTypeStruct	tempHolder;
		nArrayCount = m_IrPartnerTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrPartnerTypeBuffer[nItem].DISP_SEQ = m_IrPartnerTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrPartnerTypeBuffer[nSelectedItem].DISP_SEQ = m_IrPartnerTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrPartnerTypeBuffer[nItem];
				m_IrPartnerTypeBuffer[nItem]		= m_IrPartnerTypeBuffer[nSelectedItem];
				m_IrPartnerTypeBuffer[nSelectedItem]= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Roadwork Type")
	{
		CIRHandling::IrRdwkTypeStruct	tempHolder;
		nArrayCount = m_IrRdwkTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrRdwkTypeBuffer[nItem].DISP_SEQ = m_IrRdwkTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrRdwkTypeBuffer[nSelectedItem].DISP_SEQ = m_IrRdwkTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrRdwkTypeBuffer[nItem];
				m_IrRdwkTypeBuffer[nItem]			= m_IrRdwkTypeBuffer[nSelectedItem];
				m_IrRdwkTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Obstacle Type") 
	{
		CIRHandling::IrObstacleTypeStruct	tempHolder;
		nArrayCount = m_IrObstacleTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrObstacleTypeBuffer[nItem].DISP_SEQ = m_IrObstacleTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrObstacleTypeBuffer[nSelectedItem].DISP_SEQ = m_IrObstacleTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder								= m_IrObstacleTypeBuffer[nItem];
				m_IrObstacleTypeBuffer[nItem]			= m_IrObstacleTypeBuffer[nSelectedItem];
				m_IrObstacleTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Traffic State") 
	{
		CIRHandling::IrTrafficStateStruct	tempHolder;
		nArrayCount = m_IrTrafficStateBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrTrafficStateBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrTrafficStateBuffer[nItem].DISP_SEQ != -1) {
				m_IrTrafficStateBuffer[nItem].DISP_SEQ = m_IrTrafficStateBuffer[nItem].DISP_SEQ + 1;
				m_IrTrafficStateBuffer[nSelectedItem].DISP_SEQ = m_IrTrafficStateBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder								= m_IrTrafficStateBuffer[nItem];
				m_IrTrafficStateBuffer[nItem]			= m_IrTrafficStateBuffer[nSelectedItem];
				m_IrTrafficStateBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Breakdown Type") 
	{
		CIRHandling::IrBrkdnTypeStruct	tempHolder;
		nArrayCount = m_IrBrkdnTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrBrkdnTypeBuffer[nItem].DISP_SEQ = m_IrBrkdnTypeBuffer[nItem].DISP_SEQ + 1;
				m_IrBrkdnTypeBuffer[nSelectedItem].DISP_SEQ = m_IrBrkdnTypeBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrBrkdnTypeBuffer[nItem];
				m_IrBrkdnTypeBuffer[nItem]			= m_IrBrkdnTypeBuffer[nSelectedItem];
				m_IrBrkdnTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Visibility") 
	{
		CIRHandling::IrVisibilityStruct		tempHolder;
		nArrayCount = m_IrVisibilityBuffer.GetSize();							
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrVisibilityBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrVisibilityBuffer[nItem].DISP_SEQ != -1) {
				m_IrVisibilityBuffer[nItem].DISP_SEQ = m_IrVisibilityBuffer[nItem].DISP_SEQ + 1;
				m_IrVisibilityBuffer[nSelectedItem].DISP_SEQ = m_IrVisibilityBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrVisibilityBuffer[nItem];
				m_IrVisibilityBuffer[nItem]			= m_IrVisibilityBuffer[nSelectedItem];
				m_IrVisibilityBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Opinion") 
	{
		CIRHandling::IrOpinionStruct	tempHolder;
		nArrayCount = m_IrOpinionBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrOpinionBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrOpinionBuffer[nItem].DISP_SEQ != -1) {
				m_IrOpinionBuffer[nItem].DISP_SEQ = m_IrOpinionBuffer[nItem].DISP_SEQ + 1;
				m_IrOpinionBuffer[nSelectedItem].DISP_SEQ = m_IrOpinionBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder							= m_IrOpinionBuffer[nItem];
				m_IrOpinionBuffer[nItem]			= m_IrOpinionBuffer[nSelectedItem];
				m_IrOpinionBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Weather Event") 
	{
		CIRHandling::IrWeatherEventStruct	tempHolder;
		nArrayCount = m_IrWeatherEventBuffer.GetSize();					
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrWeatherEventBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrWeatherEventBuffer[nItem].DISP_SEQ != -1) {
				m_IrWeatherEventBuffer[nItem].DISP_SEQ = m_IrWeatherEventBuffer[nItem].DISP_SEQ + 1;
				m_IrWeatherEventBuffer[nSelectedItem].DISP_SEQ = m_IrWeatherEventBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder								= m_IrWeatherEventBuffer[nItem];
				m_IrWeatherEventBuffer[nItem]			= m_IrWeatherEventBuffer[nSelectedItem];
				m_IrWeatherEventBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Weather Detail") 
	{
		CIRHandling::IrWeatherDetailStruct	tempHolder;
		nArrayCount = m_IrWeatherDetailBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ != -1) {
				m_IrWeatherDetailBuffer[nItem].DISP_SEQ = m_IrWeatherDetailBuffer[nItem].DISP_SEQ + 1;
				m_IrWeatherDetailBuffer[nSelectedItem].DISP_SEQ = m_IrWeatherDetailBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder								= m_IrWeatherDetailBuffer[nItem];
				m_IrWeatherDetailBuffer[nItem]			= m_IrWeatherDetailBuffer[nSelectedItem];
				m_IrWeatherDetailBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Vehicle Category") 
	{
		CIRHandling::IrVehCateStruct	tempHolder;
		nArrayCount = m_IrVehCatBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrVehCatBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		nItem = nSelectedItem;
		while (nItem > 0) {
			nItem--;
			if (m_IrVehCatBuffer[nItem].DISP_SEQ != -1) {
				m_IrVehCatBuffer[nItem].DISP_SEQ = m_IrVehCatBuffer[nItem].DISP_SEQ + 1;
				m_IrVehCatBuffer[nSelectedItem].DISP_SEQ = m_IrVehCatBuffer[nSelectedItem].DISP_SEQ - 1;
				// Swap contents within array
				tempHolder						= m_IrVehCatBuffer[nItem];
				m_IrVehCatBuffer[nItem]			= m_IrVehCatBuffer[nSelectedItem];
				m_IrVehCatBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
}

void CIRLabelCfg::exchangeDownList(int nSel)
{
	int		nItem(0), nArrayCount(0), nSelectedItem(0);

	m_IRLblFields.GetWindowText(szEdit);
	if (szEdit == "Source")
	{
		CIRHandling::IrSourceStruct		tempHolder;
		nArrayCount = m_IrSourceBuffer.GetSize();
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrSourceBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrSourceBuffer[nItem].DISP_SEQ != -1) {
				m_IrSourceBuffer[nItem].DISP_SEQ = m_IrSourceBuffer[nItem].DISP_SEQ - 1;
				m_IrSourceBuffer[nSelectedItem].DISP_SEQ = m_IrSourceBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder						= m_IrSourceBuffer[nItem];
				m_IrSourceBuffer[nItem]			= m_IrSourceBuffer[nSelectedItem];
				m_IrSourceBuffer[nSelectedItem] = tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Accident Type") 
	{
		CIRHandling::IrAccidentStruct	tempHolder;
		nArrayCount = m_IrAccTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrAccTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrAccTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrAccTypeBuffer[nItem].DISP_SEQ = m_IrAccTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrAccTypeBuffer[nSelectedItem].DISP_SEQ = m_IrAccTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder						= m_IrAccTypeBuffer[nItem];
				m_IrAccTypeBuffer[nItem]		= m_IrAccTypeBuffer[nSelectedItem];
				m_IrAccTypeBuffer[nSelectedItem]= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Road State") 
	{
		CIRHandling::IrRoadStateStruct	tempHolder;
		nArrayCount = m_IrRoadStateBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrRoadStateBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrRoadStateBuffer[nItem].DISP_SEQ != -1) {
				m_IrRoadStateBuffer[nItem].DISP_SEQ = m_IrRoadStateBuffer[nItem].DISP_SEQ - 1;
				m_IrRoadStateBuffer[nSelectedItem].DISP_SEQ = m_IrRoadStateBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrRoadStateBuffer[nItem];
				m_IrRoadStateBuffer[nItem]			= m_IrRoadStateBuffer[nSelectedItem];
				m_IrRoadStateBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Towing Type")
	{
		CIRHandling::IrTowingTypeStruct		tempHolder;
		nArrayCount = m_IrTowingTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrTowingTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrTowingTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrTowingTypeBuffer[nItem].DISP_SEQ = m_IrTowingTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrTowingTypeBuffer[nSelectedItem].DISP_SEQ = m_IrTowingTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrTowingTypeBuffer[nItem];
				m_IrTowingTypeBuffer[nItem]			= m_IrTowingTypeBuffer[nSelectedItem];
				m_IrTowingTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Danger Type")
	{
		CIRHandling::IrDangerTypeStruct	tempHolder;
		nArrayCount = m_IrDangerTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrDangerTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrDangerTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrDangerTypeBuffer[nItem].DISP_SEQ = m_IrDangerTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrDangerTypeBuffer[nSelectedItem].DISP_SEQ = m_IrDangerTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrDangerTypeBuffer[nItem];
				m_IrDangerTypeBuffer[nItem]			= m_IrDangerTypeBuffer[nSelectedItem];
				m_IrDangerTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Partner Type")
	{
		CIRHandling::IrPartnerTypeStruct	tempHolder;
		nArrayCount = m_IrPartnerTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrPartnerTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrPartnerTypeBuffer[nItem].DISP_SEQ = m_IrPartnerTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrPartnerTypeBuffer[nSelectedItem].DISP_SEQ = m_IrPartnerTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrPartnerTypeBuffer[nItem];
				m_IrPartnerTypeBuffer[nItem]		= m_IrPartnerTypeBuffer[nSelectedItem];
				m_IrPartnerTypeBuffer[nSelectedItem]= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Roadwork Type")
	{
		CIRHandling::IrRdwkTypeStruct	tempHolder;
		nArrayCount = m_IrRdwkTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrRdwkTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrRdwkTypeBuffer[nItem].DISP_SEQ = m_IrRdwkTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrRdwkTypeBuffer[nSelectedItem].DISP_SEQ = m_IrRdwkTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrRdwkTypeBuffer[nItem];
				m_IrRdwkTypeBuffer[nItem]			= m_IrRdwkTypeBuffer[nSelectedItem];
				m_IrRdwkTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Obstacle Type") 
	{
		CIRHandling::IrObstacleTypeStruct	tempHolder;
		nArrayCount = m_IrObstacleTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrObstacleTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrObstacleTypeBuffer[nItem].DISP_SEQ = m_IrObstacleTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrObstacleTypeBuffer[nSelectedItem].DISP_SEQ = m_IrObstacleTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder								= m_IrObstacleTypeBuffer[nItem];
				m_IrObstacleTypeBuffer[nItem]			= m_IrObstacleTypeBuffer[nSelectedItem];
				m_IrObstacleTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Traffic State") 
	{
		CIRHandling::IrTrafficStateStruct	tempHolder;
		nArrayCount = m_IrTrafficStateBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrTrafficStateBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrTrafficStateBuffer[nItem].DISP_SEQ != -1) {
				m_IrTrafficStateBuffer[nItem].DISP_SEQ = m_IrTrafficStateBuffer[nItem].DISP_SEQ - 1;
				m_IrTrafficStateBuffer[nSelectedItem].DISP_SEQ = m_IrTrafficStateBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder								= m_IrTrafficStateBuffer[nItem];
				m_IrTrafficStateBuffer[nItem]			= m_IrTrafficStateBuffer[nSelectedItem];
				m_IrTrafficStateBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Breakdown Type") 
	{
		CIRHandling::IrBrkdnTypeStruct	tempHolder;
		nArrayCount = m_IrBrkdnTypeBuffer.GetSize();				
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrBrkdnTypeBuffer[nItem].DISP_SEQ != -1) {
				m_IrBrkdnTypeBuffer[nItem].DISP_SEQ = m_IrBrkdnTypeBuffer[nItem].DISP_SEQ - 1;
				m_IrBrkdnTypeBuffer[nSelectedItem].DISP_SEQ = m_IrBrkdnTypeBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrBrkdnTypeBuffer[nItem];
				m_IrBrkdnTypeBuffer[nItem]			= m_IrBrkdnTypeBuffer[nSelectedItem];
				m_IrBrkdnTypeBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Visibility") 
	{
		CIRHandling::IrVisibilityStruct		tempHolder;
		nArrayCount = m_IrVisibilityBuffer.GetSize();							
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrVisibilityBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrVisibilityBuffer[nItem].DISP_SEQ != -1) {
				m_IrVisibilityBuffer[nItem].DISP_SEQ = m_IrVisibilityBuffer[nItem].DISP_SEQ - 1;
				m_IrVisibilityBuffer[nSelectedItem].DISP_SEQ = m_IrVisibilityBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrVisibilityBuffer[nItem];
				m_IrVisibilityBuffer[nItem]			= m_IrVisibilityBuffer[nSelectedItem];
				m_IrVisibilityBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Opinion") 
	{
		CIRHandling::IrOpinionStruct	tempHolder;
		nArrayCount = m_IrOpinionBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrOpinionBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrOpinionBuffer[nItem].DISP_SEQ != -1) {
				m_IrOpinionBuffer[nItem].DISP_SEQ = m_IrOpinionBuffer[nItem].DISP_SEQ - 1;
				m_IrOpinionBuffer[nSelectedItem].DISP_SEQ = m_IrOpinionBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder							= m_IrOpinionBuffer[nItem];
				m_IrOpinionBuffer[nItem]			= m_IrOpinionBuffer[nSelectedItem];
				m_IrOpinionBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Weather Event") 
	{
		CIRHandling::IrWeatherEventStruct	tempHolder;
		nArrayCount = m_IrWeatherEventBuffer.GetSize();					
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrWeatherEventBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrWeatherEventBuffer[nItem].DISP_SEQ != -1) {
				m_IrWeatherEventBuffer[nItem].DISP_SEQ = m_IrWeatherEventBuffer[nItem].DISP_SEQ - 1;
				m_IrWeatherEventBuffer[nSelectedItem].DISP_SEQ = m_IrWeatherEventBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder								= m_IrWeatherEventBuffer[nItem];
				m_IrWeatherEventBuffer[nItem]			= m_IrWeatherEventBuffer[nSelectedItem];
				m_IrWeatherEventBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Weather Detail") 
	{
		CIRHandling::IrWeatherDetailStruct	tempHolder;
		nArrayCount = m_IrWeatherDetailBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrWeatherDetailBuffer[nItem].DISP_SEQ != -1) {
				m_IrWeatherDetailBuffer[nItem].DISP_SEQ = m_IrWeatherDetailBuffer[nItem].DISP_SEQ - 1;
				m_IrWeatherDetailBuffer[nSelectedItem].DISP_SEQ = m_IrWeatherDetailBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder								= m_IrWeatherDetailBuffer[nItem];
				m_IrWeatherDetailBuffer[nItem]			= m_IrWeatherDetailBuffer[nSelectedItem];
				m_IrWeatherDetailBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
	else if (szEdit == "Vehicle Category") 
	{
		CIRHandling::IrVehCateStruct	tempHolder;
		nArrayCount = m_IrVehCatBuffer.GetSize();			
		for (nItem=0; nItem<nArrayCount; nItem++) {
			if (m_IrVehCatBuffer[nItem].DISP_SEQ == (nSel+1)) {
				nSelectedItem = nItem;
				break;
			}
		}
		for (nItem=(nSelectedItem+1); nItem<nArrayCount; nItem++) {
			if (m_IrVehCatBuffer[nItem].DISP_SEQ != -1) {
				m_IrVehCatBuffer[nItem].DISP_SEQ = m_IrVehCatBuffer[nItem].DISP_SEQ - 1;
				m_IrVehCatBuffer[nSelectedItem].DISP_SEQ = m_IrVehCatBuffer[nSelectedItem].DISP_SEQ + 1;
				// Swap contents within array
				tempHolder						= m_IrVehCatBuffer[nItem];
				m_IrVehCatBuffer[nItem]			= m_IrVehCatBuffer[nSelectedItem];
				m_IrVehCatBuffer[nSelectedItem]	= tempHolder;
				break;
			}
		}
	}
}


//*YL*--------------------------------------------------------
int CIRLabelCfg::GetEventDetailNumber(int iEventID)
{
	int iRet = 0;
	int i, iSize = m_IrWeatherDetailBuffer.GetSize();

	for (i = 0; i < iSize; i++) {
		if (iEventID == m_IrWeatherDetailBuffer[i].WEATHER_EVENT_ID) iRet++;
	}

	return iRet;
}


int CIRLabelCfg::GetEventID()
{
	int iRet = -2;
	CString sVal = "";
	int iSel = m_LabelID_List.GetCurSel();

	if (iSel >= 0) {
		m_LabelID_List.GetLBText(iSel, sVal);
		sVal = sVal.Left(sVal.Find('-'));
		iRet = atoi(sVal);
	}

	return iRet;
}


void CIRLabelCfg::OnSelchangeIrcfgLabelidDropdwn() 
{
	CString sTmp = "";
	int iEventID = GetEventID();	
	if (iEventID >= 0) {
		int iSize = GetEventDetailNumber(iEventID);
		sTmp.Format("%d", iSize);
		m_IR_DetailTF.SetWindowText(sTmp);
	}
}


void CIRLabelCfg::OnCancel() 
{	
	CDialog::OnCancel();
}


void CIRLabelCfg::OnSysCommand(UINT nID, LPARAM lParam) 
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

BOOL CIRLabelCfg::OnHelpInfo(HELPINFO* pHelpInfo) 
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH,
			HH_DISPLAY_TOPIC,
			NULL);
		hwnd = 
			HtmlHelp(::GetDesktopWindow(),
			CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/IR label/IR label.htm",		
			HH_DISPLAY_TOPIC,
			NULL) ;		
	}
	
	return(TRUE);
}
