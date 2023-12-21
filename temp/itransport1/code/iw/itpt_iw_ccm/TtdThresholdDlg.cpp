/******************************************************************************************/
/* 										TtdThresholdDlg.cpp								  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement EMAS TTD equipment travel time threshold					  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors : KokWee																		  */
/* Created :																			  */
/******************************************************************************************/
#include "stdafx.h"
#include "iw.h"
#include "TtdThresholdDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTtdThresholdDlg dialog

/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/

CTtdThresholdDlg::CTtdThresholdDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTtdThresholdDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTtdThresholdDlg)
	m_MaxThreshold1 = 0;
	m_MaxThreshold2 = 0;
	m_MaxThreshold3 = 0;
	m_MinThreshold1 = 0;
	m_MinThreshold2 = 0;
	m_MinThreshold3 = 0;
	m_Threshold1 = 0;
	m_Threshold2 = 0;
	m_Threshold3 = 0;
	m_Destination3 = _T("");
	m_Destination1 = _T("");
	m_Destination2 = _T("");
	m_Destination4 = _T("");
	m_Destination5 = _T("");
	m_Destination6 = _T("");
	m_MaxThreshold4 = 0;
	m_MaxThreshold5 = 0;
	m_MaxThreshold6 = 0;
	m_MinThreshold4 = 0;
	m_MinThreshold5 = 0;
	m_MinThreshold6 = 0;
	m_Threshold4 = 0;
	m_Threshold5 = 0;
	m_Threshold6 = 0;
	m_sRecords =_T("0");
	//}}AFX_DATA_INIT
	max_factor = 1; //added ver 6.29 by H.B,
	min_factor = 0.5;//added ver 6.29 by H.B,
}


void CTtdThresholdDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTtdThresholdDlg)
	DDX_Control(pDX, IDC_TTDEQT_LIST, m_TTDEqtList);
	DDX_Text(pDX, IDC_MAXTHRESHOLD1_EDIT, m_MaxThreshold1);
	DDX_Text(pDX, IDC_MAXTHRESHOLD2_EDIT, m_MaxThreshold2);
	DDX_Text(pDX, IDC_MAXTHRESHOLD3_EDIT, m_MaxThreshold3);
	DDX_Text(pDX, IDC_MINDESTINATION1_EDIT, m_MinThreshold1);
	DDX_Text(pDX, IDC_MINDESTINATION2_EDIT, m_MinThreshold2);
	DDX_Text(pDX, IDC_MINDESTINATION3_EDIT, m_MinThreshold3);
	DDX_Text(pDX, IDC_THRESHOLD1_EDIT, m_Threshold1);
	DDX_Text(pDX, IDC_THRESHOLD2_EDIT, m_Threshold2);
	DDX_Text(pDX, IDC_THRESHOLD3_EDIT, m_Threshold3);
	DDX_Text(pDX, IDC_DESTINATION3_EDIT, m_Destination3);
	DDX_Text(pDX, IDC_DESTINATION1_EDIT, m_Destination1);
	DDX_Text(pDX, IDC_DESTINATION2_EDIT, m_Destination2);
	DDX_Text(pDX, IDC_DESTINATION4_EDIT, m_Destination4);
	DDX_Text(pDX, IDC_DESTINATION5_EDIT, m_Destination5);
	DDX_Text(pDX, IDC_DESTINATION6_EDIT, m_Destination6);
	DDX_Text(pDX, IDC_MAXTHRESHOLD4_EDIT, m_MaxThreshold4);
	DDX_Text(pDX, IDC_MAXTHRESHOLD5_EDIT, m_MaxThreshold5);
	DDX_Text(pDX, IDC_MAXTHRESHOLD6_EDIT, m_MaxThreshold6);
	DDX_Text(pDX, IDC_MINDESTINATION4_EDIT, m_MinThreshold4);
	DDX_Text(pDX, IDC_MINDESTINATION5_EDIT, m_MinThreshold5);
	DDX_Text(pDX, IDC_MINDESTINATION6_EDIT, m_MinThreshold6);
	DDX_Text(pDX, IDC_THRESHOLD4_EDIT, m_Threshold4);
	DDX_Text(pDX, IDC_THRESHOLD5_EDIT, m_Threshold5);
	DDX_Text(pDX, IDC_THRESHOLD6_EDIT, m_Threshold6);
	DDX_Text(pDX, IDC_COUNT, m_sRecords);
	
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTtdThresholdDlg, CDialog)
	//{{AFX_MSG_MAP(CTtdThresholdDlg)
	ON_NOTIFY(NM_CLICK, IDC_TTDEQT_LIST, OnClickTtdEqtList)
	ON_BN_CLICKED(IDC_THRESHOLD_APPLY, OnThresholdApply)
	ON_EN_CHANGE(IDC_THRESHOLD1_EDIT, OnChangeThreshold1Edit)
	ON_EN_CHANGE(IDC_THRESHOLD2_EDIT, OnChangeThreshold2Edit)
	ON_EN_CHANGE(IDC_THRESHOLD3_EDIT, OnChangeThreshold3Edit)
	ON_WM_SYSCOMMAND()
	ON_EN_CHANGE(IDC_THRESHOLD4_EDIT, OnChangeThreshold4Edit)
	ON_EN_CHANGE(IDC_THRESHOLD5_EDIT, OnChangeThreshold5Edit)
	ON_EN_CHANGE(IDC_THRESHOLD6_EDIT, OnChangeThreshold6Edit)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_TTDEQT_LIST, OnItemchangedTtdeqtList)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTtdThresholdDlg message handlers


/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/ 
/*				Set the necessary parameter before the dialog is displayed				  */
/******************************************************************************************/
BOOL CTtdThresholdDlg::OnInitDialog() 
{
RECT r;

	CControllableDialog::OnInitDialog();		//*YL*
	
	// TODO: Add extra initialization here

	// Create a spin control for the threshold minutes
	r.left=r.top =10;
	r.right=r.bottom =50;
	m_ThresholdSpin1.Create(WS_VISIBLE | WS_CHILD | WS_BORDER | 
						   UDS_SETBUDDYINT | UDS_ALIGNRIGHT | UDS_ARROWKEYS,
							r, this, IDC_SPIN);
	m_ThresholdSpin1.SetRange(0, 180);
	m_ThresholdSpin1.SetBuddy(GetDlgItem(IDC_THRESHOLD1_EDIT));

	m_ThresholdSpin2.Create(WS_VISIBLE | WS_CHILD | WS_BORDER | 
						   UDS_SETBUDDYINT | UDS_ALIGNRIGHT | UDS_ARROWKEYS,
							r, this, IDC_SPIN);
	m_ThresholdSpin2.SetRange(0, 180);
	m_ThresholdSpin2.SetBuddy(GetDlgItem(IDC_THRESHOLD2_EDIT));

	m_ThresholdSpin3.Create(WS_VISIBLE | WS_CHILD | WS_BORDER | 
						   UDS_SETBUDDYINT | UDS_ALIGNRIGHT | UDS_ARROWKEYS,
							r, this, IDC_SPIN);
	m_ThresholdSpin3.SetRange(0, 180);
	m_ThresholdSpin3.SetBuddy(GetDlgItem(IDC_THRESHOLD3_EDIT));


	m_ThresholdSpin4.Create(WS_VISIBLE | WS_CHILD | WS_BORDER | 
						   UDS_SETBUDDYINT | UDS_ALIGNRIGHT | UDS_ARROWKEYS,
							r, this, IDC_SPIN);
	m_ThresholdSpin4.SetRange(0, 180);
	m_ThresholdSpin4.SetBuddy(GetDlgItem(IDC_THRESHOLD4_EDIT));

	m_ThresholdSpin5.Create(WS_VISIBLE | WS_CHILD | WS_BORDER | 
						   UDS_SETBUDDYINT | UDS_ALIGNRIGHT | UDS_ARROWKEYS,
							r, this, IDC_SPIN);
	m_ThresholdSpin5.SetRange(0, 180);
	m_ThresholdSpin5.SetBuddy(GetDlgItem(IDC_THRESHOLD5_EDIT));

	m_ThresholdSpin6.Create(WS_VISIBLE | WS_CHILD | WS_BORDER | 
						   UDS_SETBUDDYINT | UDS_ALIGNRIGHT | UDS_ARROWKEYS,
							r, this, IDC_SPIN);
	m_ThresholdSpin6.SetRange(0, 180);
	m_ThresholdSpin6.SetBuddy(GetDlgItem(IDC_THRESHOLD6_EDIT));



	// Setting the header for the list control object
//m_TTDEqtList.SetGridLines(TRUE);
	//m_TTDEqtList.SetHeadings(_T("Zone ID, 80; Equipment ID,180; Location, 250"));	//*YL*
   //	m_TTDEqtList.SetHeadings(_T("Equipment ID,110; Location,380"));					//*YL*

	GetThresholdFactor(); //add ver 6.29 by H.B.

	GetTTDEqtList();

	GetDlgItem(IDC_THRESHOLD_APPLY)->EnableWindow(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 										ResetThresholdEditBox							  */
/*----------------------------------------------------------------------------------------*/ 
/*								Reset all the TTD threshold information					  */
/******************************************************************************************/
void CTtdThresholdDlg::ResetThresholdEditBox()
{
	m_Threshold1 = 0;
	m_Threshold2 = 0;
	m_Threshold3 = 0;
	m_Threshold4 = 0;
	m_Threshold5 = 0;
	m_Threshold6 = 0;

	m_MaxThreshold1 = 0;
	m_MaxThreshold2 = 0;
	m_MaxThreshold3 = 0;
	m_MaxThreshold4 = 0;
	m_MaxThreshold5 = 0;
	m_MaxThreshold6 = 0;


	m_MinThreshold1 = 0;
	m_MinThreshold2 = 0;
	m_MinThreshold3 = 0;
	m_MinThreshold4 = 0;
	m_MinThreshold5 = 0;
	m_MinThreshold6 = 0;

	m_Destination3 = _T("");
	m_Destination1 = _T("");
	m_Destination2 = _T("");
	m_Destination4 = _T("");
	m_Destination5 = _T("");
	m_Destination6 = _T("");


	GetDlgItem(IDC_THRESHOLD1_EDIT)->EnableWindow(false);
	GetDlgItem(IDC_THRESHOLD2_EDIT)->EnableWindow(false);
	GetDlgItem(IDC_THRESHOLD3_EDIT)->EnableWindow(false);

	GetDlgItem(IDC_THRESHOLD4_EDIT)->EnableWindow(false);
	GetDlgItem(IDC_THRESHOLD5_EDIT)->EnableWindow(false);
	GetDlgItem(IDC_THRESHOLD6_EDIT)->EnableWindow(false);


	//*YL*--------------------------------------------------------
	m_ThresholdSpin1.EnableWindow(false);
	m_ThresholdSpin2.EnableWindow(false);
	m_ThresholdSpin3.EnableWindow(false);

	m_ThresholdSpin4.EnableWindow(false);
	m_ThresholdSpin5.EnableWindow(false);
	m_ThresholdSpin6.EnableWindow(false);

	UpdateData(false);
	//*YL*--------------------------------------------------------

}

//added ver 6.29 by H.B.
void CTtdThresholdDlg::GetThresholdFactor()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	

	
	if (pFrame->m_COITtdThresholdCfg.GetFactor_TTDThreshold(max_factor,min_factor) == FALSE) {		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "TTD Threshold Factor";
		ErrorDlg.m_sMsg = "TTD Threshold Factor load failed ! ";
		ErrorDlg.DoModal();
	}
}
/******************************************************************************************/
/* 										GetTTDEqtList									  */
/*----------------------------------------------------------------------------------------*/ 
/*								Getting the List of EMAS TTD equipment					  */


// Yang xiaobo
// Change to new TTD listing for Location KM... information 
//
// 01/06/2006 
/******************************************************************************************/
void CTtdThresholdDlg::GetTTDEqtList()
{
	int i, iSize;
	bool bFound;

	iDataBufIdx = -1; //no selection
	aTTDThresholdList.RemoveAll();

	// read TTD data from database via OIE
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	// Entao TODO: whether the TTPs are required to be returned, whole list is retrieved from database TTD_THRESHOLD
	if (pFrame->m_COITtdThresholdCfg.GetConfig_TTDThreshold(&aTTDThresholdList) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "TTD Threshold Configuration";
		ErrorDlg.m_sMsg = "TTD Threshold data load failed ! ";
		ErrorDlg.DoModal();
	}

	iSize = aTTDThresholdList.GetSize();

//	for (i = 0; i <iSize; i++) {
//		m_TTDEqtList.InsertItem(i, aTTDThresholdList[i].sEQT_ID, aTTDThresholdList[i].sLOC_DESC); 
//	}

//	ResetThresholdEditBox();

   //////////////////////////////////////////////////////////////////////////////
	CString sEQT_ID,sEQT_Name,sEwayName,sDIR , sKM_MARK, sTTD_ID;

	CArray <CGlobeVar::ST_EMASEqtInfoStruct, CGlobeVar::ST_EMASEqtInfoStruct> aEMASEqtInfo;
	CGlobeVar::ST_EMASEqtInfoStruct stEMASEqtInfo;

	// Entao TODO: TTP list needs to be retrieved if TTPs are required for "TTD Threshold"
	if (pApp->pITSEquipCtrl->Get_EqtListITS("TTD", "EMAS", &aEMASEqtInfo) == FALSE) {		//WangDa modified for WVT version
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Equipment list Type: TTD load failed ! ";
		Dlg.m_sTitle = "TTDThreshold Control";
		Dlg.DoModal();
	}
	else {
		m_TTDEqtList.DeleteAllColumns();
		m_TTDEqtList.SetGridLines(TRUE);
		m_TTDEqtList.SetHeadings(_T("ID,90; Location,100; Eway Name, 100; Dir,120; Km, 58"));	//*YL*

		for (i = 0; i <iSize; i++) 
		{
			bFound =false;
			sTTD_ID = aTTDThresholdList[i].sEQT_ID;

			sTTD_ID.TrimRight();
			sTTD_ID.TrimLeft(); 

			for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) 
			{
				stEMASEqtInfo = aEMASEqtInfo[j];
				sEQT_ID = stEMASEqtInfo.sEQT_ID;

				sEQT_ID.TrimRight();
				sEQT_ID.TrimLeft();

				if ( sEQT_ID.CompareNoCase(sTTD_ID) == 0)
				{
					sEQT_Name = stEMASEqtInfo.sEQT_Name;
					sEwayName = pApp->pITSEquipCtrl->GetExpresswayName(stEMASEqtInfo.rEWAY_CODE);

					if (stEMASEqtInfo.rDIR >0 && stEMASEqtInfo.rDIR <255)
						sDIR.Format("%d", stEMASEqtInfo.rDIR);

					if (stEMASEqtInfo.fKM_MARK >= 0.0)
						sKM_MARK.Format("%3.2f", stEMASEqtInfo.fKM_MARK);

					bFound = true;
					break;
				}
			}

			if (bFound)
				m_TTDEqtList.InsertItem(i,aTTDThresholdList[i].sEQT_ID, sEQT_Name, sEwayName,
				pApp->pIRHandling->GetDirDesc(sDIR, sEwayName), sKM_MARK);
			else
				m_TTDEqtList.InsertItem(i, aTTDThresholdList[i].sEQT_ID, "", "","","");
		}
	}

	int nRec =	m_TTDEqtList.GetItemCount();
	m_sRecords.Format("%d", nRec);
	UpdateData(FALSE);
	ResetThresholdEditBox();
}

/******************************************************************************************/
/* 									GetTTDDestinations									  */
/*----------------------------------------------------------------------------------------*/ 
/*							Getting the EMAS TTD equipment destination					  */
/******************************************************************************************/
void CTtdThresholdDlg::GetTTDDestinations(CString eqtID)
{
	ResetThresholdEditBox();



	iDataBufIdx = -1;
	int i, k, iSize = aTTDThresholdList.GetSize();

	for (i = 0; i < iSize; i++) {
		if (eqtID.Compare(aTTDThresholdList[i].sEQT_ID) == 0) {
			
			iDataBufIdx = i;
			k = aTTDThresholdList[i].iItemCount;

			if(k >= 1)
			{
				m_Destination1 = aTTDThresholdList[i].aTTT_LIST[0].sDESTINATION;
				m_Threshold1   = aTTDThresholdList[i].aTTT_LIST[0].rTHRESHOLD;
				GetDlgItem(IDC_THRESHOLD1_EDIT)->EnableWindow(true);
				m_ThresholdSpin1.EnableWindow(true); 
			}

			if(k >= 2)
			{
				m_Destination2 = aTTDThresholdList[i].aTTT_LIST[1].sDESTINATION;
				m_Threshold2   = aTTDThresholdList[i].aTTT_LIST[1].rTHRESHOLD;
				GetDlgItem(IDC_THRESHOLD2_EDIT)->EnableWindow(true);
				m_ThresholdSpin2.EnableWindow(true);
			}

			if(k >= 3)
			{
				m_Destination3 = aTTDThresholdList[i].aTTT_LIST[2].sDESTINATION;
				m_Threshold3   = aTTDThresholdList[i].aTTT_LIST[2].rTHRESHOLD;
				GetDlgItem(IDC_THRESHOLD3_EDIT)->EnableWindow(true);
				m_ThresholdSpin3.EnableWindow(true);
			}

			if(k >= 4)
			{
				m_Destination4 = aTTDThresholdList[i].aTTT_LIST[3].sDESTINATION;
				m_Threshold4   = aTTDThresholdList[i].aTTT_LIST[3].rTHRESHOLD;
				GetDlgItem(IDC_THRESHOLD4_EDIT)->EnableWindow(true);
				m_ThresholdSpin4.EnableWindow(true);
			}

			if(k >= 5)
			{
				m_Destination5 = aTTDThresholdList[i].aTTT_LIST[4].sDESTINATION;
				m_Threshold5   = aTTDThresholdList[i].aTTT_LIST[4].rTHRESHOLD;
				GetDlgItem(IDC_THRESHOLD5_EDIT)->EnableWindow(true);
				m_ThresholdSpin5.EnableWindow(true);
			}

			if(k >= 6)
			{
				m_Destination6 = aTTDThresholdList[i].aTTT_LIST[5].sDESTINATION;
				m_Threshold6   = aTTDThresholdList[i].aTTT_LIST[5].rTHRESHOLD;
				GetDlgItem(IDC_THRESHOLD6_EDIT)->EnableWindow(true);
				m_ThresholdSpin6.EnableWindow(true);
			}
			break;
		}
	}
//*YL*--------------------------------------------------------------------


	// Get the threshold value base on the first destination
	ComputeThreshold();
}

/******************************************************************************************/
/* 									ComputeThreshold									  */
/*----------------------------------------------------------------------------------------*/ 
/*						Compute Min and Max of the set TTD threshold					  */
/******************************************************************************************/
void CTtdThresholdDlg::ComputeThreshold()
{	
	/*
	m_MaxThreshold1 = m_Threshold1 + (int)(m_Threshold1*0.5);
	m_MinThreshold1 = m_Threshold1 - (int)(m_Threshold1*0.5);

	m_MaxThreshold2 = m_Threshold2 + (int)(m_Threshold2*0.5);
	m_MinThreshold2 = m_Threshold2 - (int)(m_Threshold2*0.5);

	m_MaxThreshold3 = m_Threshold3 + (int)(m_Threshold3*0.5);
	m_MinThreshold3 = m_Threshold3 - (int)(m_Threshold3*0.5);

	m_MaxThreshold4 = m_Threshold4 + (int)(m_Threshold4*0.5);
	m_MinThreshold4 = m_Threshold4 - (int)(m_Threshold4*0.5);

	m_MaxThreshold5 = m_Threshold5 + (int)(m_Threshold5*0.5);
	m_MinThreshold5 = m_Threshold5 - (int)(m_Threshold5*0.5);

	m_MaxThreshold6 = m_Threshold6 + (int)(m_Threshold6*0.5);
	m_MinThreshold6 = m_Threshold6 - (int)(m_Threshold6*0.5);
	*/

	//added ver 6.29 by H.B.
	m_MaxThreshold1 = (int) m_Threshold1 * max_factor;
	m_MinThreshold1 = (int) m_Threshold1 * min_factor;

	m_MaxThreshold2 = (int) m_Threshold2 * max_factor;
	m_MinThreshold2 = (int) m_Threshold2 * min_factor;

	m_MaxThreshold3 = (int) m_Threshold3 * max_factor;
	m_MinThreshold3 = (int) m_Threshold3 * min_factor;

	m_MaxThreshold4 = (int) m_Threshold4 * max_factor;
	m_MinThreshold4 = (int) m_Threshold4 * min_factor;

	m_MaxThreshold5 = (int) m_Threshold5 * max_factor;
	m_MinThreshold5 = (int) m_Threshold5 * min_factor;

	m_MaxThreshold6 = (int) m_Threshold6 * max_factor;
	m_MinThreshold6 = (int) m_Threshold6 * min_factor;

	// Update the threshold value in the dialog box
	UpdateData(false);

	//*YL*--------------------------------------------------------------------
	// Update the threshold value in the local data buffer
	if(iDataBufIdx != -1) {
		int k = aTTDThresholdList[iDataBufIdx].iItemCount;
		if(k >= 1)	aTTDThresholdList[iDataBufIdx].aTTT_LIST[0].rTHRESHOLD = m_Threshold1;
		if(k >= 2)	aTTDThresholdList[iDataBufIdx].aTTT_LIST[1].rTHRESHOLD = m_Threshold2;
		if(k >= 3)	aTTDThresholdList[iDataBufIdx].aTTT_LIST[2].rTHRESHOLD = m_Threshold3;
		if(k >= 4)	aTTDThresholdList[iDataBufIdx].aTTT_LIST[3].rTHRESHOLD = m_Threshold4;
		if(k >= 5)	aTTDThresholdList[iDataBufIdx].aTTT_LIST[4].rTHRESHOLD = m_Threshold5;
		if(k >= 6)	aTTDThresholdList[iDataBufIdx].aTTT_LIST[5].rTHRESHOLD = m_Threshold6;

		aTTDThresholdList[iDataBufIdx].bModified = TRUE;
		GetDlgItem(IDC_THRESHOLD_APPLY)->EnableWindow(TRUE);
	}
	//*YL*--------------------------------------------------------------------
}

/******************************************************************************************/
/* 										OnClickTtdEqtList								  */
/*----------------------------------------------------------------------------------------*/ 
/*				Window function for selecting different TTD equipment 					  */
/******************************************************************************************/
void CTtdThresholdDlg::OnClickTtdEqtList(NMHDR* pNMHDR, LRESULT* pResult) 
{
//*YL*----------------------------------------------------------
/*
int i;
int column=1;
CString TTDID;

	// TODO: Add your control notification handler code here

	// Get the selected item
	i = m_TTDEqtList.GetFirstSelectedItem();

	// Get the TTD equipment ID of the selected item
	TTDID = m_TTDEqtList.GetItemText(i, column);

	GetTTDDestinations(TTDID);
*/
	UpdateSelection();
	*pResult = 0;
}

/******************************************************************************************/
/* 									OnChangeThreshold1Edit								  */
/*----------------------------------------------------------------------------------------*/ 
/*					Compute new Max and Min threshold when threshold valuechange		  */
/******************************************************************************************/
void CTtdThresholdDlg::OnChangeThreshold1Edit() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	UpdateData(true);
	ComputeThreshold();
	
}

/******************************************************************************************/
/* 									OnChangeThreshold3Edit								  */
/*----------------------------------------------------------------------------------------*/ 
/*					Compute new Max and Min threshold when threshold valuechange		  */
/******************************************************************************************/
void CTtdThresholdDlg::OnChangeThreshold2Edit() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	UpdateData(true);
	ComputeThreshold();
	
}

/******************************************************************************************/
/* 									OnChangeThreshold3Edit								  */
/*----------------------------------------------------------------------------------------*/ 
/*					Compute new Max and Min threshold when threshold valuechange		  */
/******************************************************************************************/
void CTtdThresholdDlg::OnChangeThreshold3Edit() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	UpdateData(true);
	ComputeThreshold();
	
}

/******************************************************************************************/
/* 									OnThresholdApply									  */
/*----------------------------------------------------------------------------------------*/ 
/*						Window function for applying new threshold value				  */
/******************************************************************************************/
void CTtdThresholdDlg::OnThresholdApply() 
{
	//Get the latest threshold value
	UpdateData(TRUE);

	//*YL*--------------------------------------------------------------------
	/*
	CString	tmp;
	//Sample Code for testing can be removed
	// To add code for sending information from EMAS.
	tmp.Format( "New threshold value: %d-%d-%d", m_Threshold1, m_Threshold2, m_Threshold3);
	//	sprintf(tmp, "New threshold value: %d-%d-%d", m_Threshold1, m_Threshold2, m_Threshold3);
	MessageBox(tmp);
	*/

	int i, iSize = aTTDThresholdList.GetSize();
	CString sUserName, sEqtID;
	CGlobeVar::ST_TTDThresholdStruct stTmpTTD;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	


	sUserName = pFrame->m_Globe.sCurrentUserID; 

	for (i = 0; i < iSize; i++) {
		stTmpTTD = aTTDThresholdList[i];
		if (stTmpTTD.bModified == TRUE) {
			sEqtID = stTmpTTD.sEQT_ID;
			
			if (pFrame->m_COITtdThresholdCfg.Modify_TTDThreshold(sUserName, sEqtID, &stTmpTTD) == FALSE) {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "TTD Threshold Configuration";
				ErrorDlg.m_sMsg = "TTD Threshold data set failed ! ";
				ErrorDlg.DoModal();
				break;
			}
		}
	}

	OnOK();
	//*YL*--------------------------------------------------------------------
}


void CTtdThresholdDlg::OnCancel() 
{	
	CDialog::OnCancel();	//*YL*
}


void CTtdThresholdDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}


void CTtdThresholdDlg::OnChangeThreshold4Edit() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	UpdateData(true);
	ComputeThreshold();
}

void CTtdThresholdDlg::OnChangeThreshold5Edit() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	UpdateData(true);
	ComputeThreshold();	
}

void CTtdThresholdDlg::OnChangeThreshold6Edit() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	
	// TODO: Add your control notification handler code here
	UpdateData(true);
	ComputeThreshold();
}

void CTtdThresholdDlg::OnItemchangedTtdeqtList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;
	// TODO: Add your control notification handler code here
	UpdateSelection();

	*pResult = 0;
}

void CTtdThresholdDlg::UpdateSelection()
{
	if (m_TTDEqtList.GetSelectedItemCount() > 0) {
		int iSelListIdx = m_TTDEqtList.GetFirstSelectedItem();
		// Get the TTD equipment ID of the selected item
		sTTDID = m_TTDEqtList.GetItemText(iSelListIdx, 0);
		// display Destinations info and get the TTD data index in local data buffer
		GetTTDDestinations(sTTDID);
	}
	else {
		iDataBufIdx = -1; //no selection
		ResetThresholdEditBox();
	}

}


