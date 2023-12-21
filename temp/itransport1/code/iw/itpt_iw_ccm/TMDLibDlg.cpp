// TMDLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TMDLibDlg.h"
#include "IWErrorLog.h"


#include "VmsLibDlg.h"	//*YL*


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CTMDLibDlg dialog


CTMDLibDlg::CTMDLibDlg(CWnd* pParent /*=NULL*/)
	: CVMSLibControlDialog(CTMDLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTMDLibDlg)
	m_sEdit1 = _T("");
	m_sEdit2 = _T("");
	m_sEdit3 = _T("");
	m_sEdit4 = _T("");
	//}}AFX_DATA_INIT

	sFlashingDesc[0] = "Text and Pic no flashing";
	sFlashingDesc[1] = "Text flashing";
	sFlashingDesc[2] = "Pic flashing";
	sFlashingDesc[3] = "Both flashing";

}


void CTMDLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTMDLibDlg)
	DDX_Control(pDX, IDC_FLASHING_LABEL, m_FlashingLabel);
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_StaticProposed);
	DDX_Control(pDX, IDC_STATIC_LINE2A, m_StaticLine2a);
	DDX_Control(pDX, IDC_STATIC_LINE2, m_StaticLine2);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
	DDX_Control(pDX, IDC_STATIC_ICON, m_StaticIcon);
	DDX_Control(pDX, IDC_TMD_MODIFY, m_TmdModify);
	DDX_Control(pDX, IDC_TMD_DELETE, m_TmdDelete);
	DDX_Control(pDX, IDC_TMD_CONFIRM, m_TmdConfirm);
	DDX_Control(pDX, IDC_TMD_CLEAR, m_TmdClear);
	DDX_Control(pDX, IDC_TMD_CANCEL, m_TmdCancel);
	DDX_Control(pDX, IDC_TMD_ADD, m_TmdAdd);
	DDX_Control(pDX, IDC_STATIC_INHIBITION, m_StaticInhibition);
	DDX_Control(pDX, IDC_EDIT4, m_Edit4);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_LIST_PICLIB_TMD, m_ListPiclibTmd);
	DDX_Control(pDX, IDC_CUR_TMD_INHIBITION, m_cur_tmd_inhibition);
	DDX_Control(pDX, IDC_CUR_TMD_FLASHING, m_cur_tmd_flashing);
	DDX_Control(pDX, IDC_CHK_TMD_INHIBITION, m_chk_tmd_inhibition);
	DDX_Control(pDX, IDC_CHK_TMD_FLASHING, m_chk_tmd_flashing);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_EDIT1, m_sEdit1);
	DDV_MaxChars(pDX, m_sEdit1, 18);
	DDX_Text(pDX, IDC_EDIT2, m_sEdit2);
	DDV_MaxChars(pDX, m_sEdit2, 18);
	DDX_Text(pDX, IDC_EDIT3, m_sEdit3);
	DDV_MaxChars(pDX, m_sEdit3, 18);
	DDX_Text(pDX, IDC_EDIT4, m_sEdit4);
	DDV_MaxChars(pDX, m_sEdit4, 18);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTMDLibDlg, CDialog)
	//{{AFX_MSG_MAP(CTMDLibDlg)
	ON_BN_CLICKED(IDC_TMD_CLEAR, OnTmdClear)
	ON_BN_CLICKED(IDC_TMD_DELETE, OnTmdDelete)
	ON_BN_CLICKED(IDC_TMD_MODIFY, OnTmdModify)
	ON_BN_CLICKED(IDC_TMD_ADD, OnTmdAdd)
	ON_BN_CLICKED(IDC_TMD_CONFIRM, OnTmdConfirm)
	ON_BN_CLICKED(IDC_TMD_CANCEL, OnTmdCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTMDLibDlg message handlers


void CTMDLibDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Shrink")==0)
	{
		m_StaticInhibition.ShowWindow(FALSE);	//*YL*
		m_cur_tmd_inhibition.ShowWindow(FALSE);	//*YL*
		m_TmdAdd.ShowWindow(FALSE);				//*YL*
		m_TmdModify.ShowWindow(FALSE);			//*YL*
		m_TmdDelete.ShowWindow(FALSE);			//*YL*
		ShrinkDialog();
		return;
	}


	if(sType.Compare("EquipSingleSelection") == 0)
	{
		//*YL*------------------------------------
		/*
		ShowCurrentStatus(GetCurrentStatus());
		return;
		*/
		sListSelID = sCommand;
		lListSelID = atol(sCommand);
		ShowCurrentStatus(GetCurrentStatus(lListSelID));
		m_TmdModify.EnableWindow(TRUE);
		m_TmdDelete.EnableWindow(TRUE);
		//*YL*------------------------------------
	}


	if(sType.Compare("EquipMultiSelections")==0)
	{
	//	HideCurrentStatus(TRUE);
	//	HideNewStatus(FALSE);
		return;	
	}
	if(sType.Compare("EquipNoSelection")==0)
	{
		lListSelID = -1;					//*YL*
		m_TmdModify.EnableWindow(FALSE);	//*YL*
		m_TmdDelete.EnableWindow(FALSE);	//*YL*
		HideCurrentStatus(TRUE);
		return;	
	}
	//*YL*
	if(sType.Compare("EnableOperation") == 0) {
		if (sCommand == "TRUE") {
			//enable OP
			m_TmdAdd.EnableWindow(TRUE);
			m_TmdModify.EnableWindow(FALSE);
			m_TmdDelete.EnableWindow(FALSE);
		}
		else {
			//disable OP
			m_TmdAdd.EnableWindow(FALSE);
			m_TmdModify.EnableWindow(FALSE);
			m_TmdDelete.EnableWindow(FALSE);
		}
	}
}


BOOL CTMDLibDlg::ShrinkDialog() 
{
	RECT rc1,rc2;
	m_Mark.GetWindowRect(&rc1);
	GetWindowRect(&rc2);
	SetWindowPos(NULL,rc2.left, rc2.top, rc2.right-rc2.left,rc1.bottom-rc2.top ,SWP_SHOWWINDOW);
	m_TmdAdd.EnableWindow(FALSE);		//*YL*
	m_TmdModify.EnableWindow(FALSE);	//*YL*
	m_TmdDelete.EnableWindow(FALSE);	//*YL*
	return TRUE;
}


//*YL*---------------------------------------------------------
/*
void CTMDLibDlg::ShowCurrentStatus(CGlobeVar::ST_TMD stTid) 
{
	int	iShow=SW_SHOW;
	

	m_CurIcon.SetWindowText(stTid.sGraphicCode);
	m_CurLine1.SetWindowText(stTid.sLine1);
	m_CurLine2.SetWindowText(stTid.sLine2);
	
	m_CurAltLine1.SetWindowText(stTid.sLine1a);
	m_CurAltLine2.SetWindowText(stTid.sLine2a);

//	m_CurFlash.SetWindowText(pFrame->m_Globe.VMS_FlashMode[stTid.iFlashMode]);	
//	m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);

	HideCurrentStatus(FALSE);

//	m_Default.EnableWindow(TRUE);
//	m_VmsLib.EnableWindow(TRUE);
//	EnableButton(FALSE);

}
*/

void CTMDLibDlg::ShowCurrentStatus(CGlobeVar::ST_T_TMD stTTmd) 
{
	CString sNoYes;
	
	if (stTTmd.lInhibition == 1) {
		sNoYes = "Yes";
	}
	else {
		sNoYes = "No";
	}
	m_cur_tmd_inhibition.SetWindowText(sNoYes);

	if ((stTTmd.rFlashing >= 0) && (stTTmd.rFlashing <4)) {
		// ok
	}
	else {

		ShowErrorMsg(_T("Value of Flashing Mode is out of range !"));
		stTTmd.rFlashing = 0;
	}


	m_cur_tmd_flashing.SetWindowText(sFlashingDesc[stTTmd.rFlashing]);

	m_CurIcon.SetWindowText(GetPctgmName(stTTmd.rGraphicCode));
	
	m_CurLine1.SetWindowText(stTTmd.sLine1);
	m_CurLine2.SetWindowText(stTTmd.sLine2);
	m_CurAltLine1.SetWindowText(stTTmd.sLine1a);
	m_CurAltLine2.SetWindowText(stTTmd.sLine2a);

	rCurGraphicCode = stTTmd.rGraphicCode;

	HideCurrentStatus(FALSE);
}



CGlobeVar::ST_T_TMD CTMDLibDlg::GetCurrentStatus(long idx) 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	stCurLibStatus = pParentWnd->aListTMD[iIndex_Bas + idx - 1];
	return stCurLibStatus;
}



void CTMDLibDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;
		
		m_CurIcon.SetWindowText("");

		m_cur_tmd_flashing.SetWindowText("");
		m_cur_tmd_inhibition.SetWindowText("");

		m_CurLine1.SetWindowText("");
		m_CurLine2.SetWindowText("");
		m_CurAltLine1.SetWindowText("");
		m_CurAltLine2.SetWindowText("");
	}
	else {
		iShow=SW_SHOW;
	}

	//m_CurLine1.ShowWindow(iShow);
	//m_CurLine2.ShowWindow(iShow);
	//m_CurAltLine1.ShowWindow(iShow);
	//m_CurAltLine2.ShowWindow(iShow);
}


CString CTMDLibDlg::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";
	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aPictogramData[i].rID) {
			sResult = aPictogramData[i].sPath; 
			break;
		}
	}
	return sResult;
}


BOOL CTMDLibDlg::OnInitDialog() 
{
	Log.Trace("CTMDLibDlg::OnInitDialog() starts ", "");
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();

	aPictogramData.Copy(pParentWnd->aPictogramData);

	m_ListPiclibTmd.SetImageList(&pParentWnd->m_ImageList, LVSIL_SMALL);
	m_ListPiclibTmd.SetGridLines(TRUE);
	m_ListPiclibTmd.SetHeadings(_T("Icon & Description, 230"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclibTmd.GetItemCount() > 0) {
		m_ListPiclibTmd.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
	}

	// no selection in upper text List
	lListSelID = -1;
	
	//disable OP
	m_TmdAdd.EnableWindow(FALSE);
	m_TmdModify.EnableWindow(FALSE);
	m_TmdDelete.EnableWindow(FALSE);

	//disable input area
	EnableInputArea(FALSE);

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("UPDATE_VMS_LIB") == FALSE) {
		DoAction("Shrink", "");
	}

	Log.Trace("CTMDLibDlg::OnInitDialog() ends ", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void  CTMDLibDlg::DrawImgList()
{
	int iImageNumber = aPictogramData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclibTmd.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclibTmd.GetItemCount() != 0)
		m_ListPiclibTmd.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		m_ListPiclibTmd.InsertItem(i, aPictogramData[i].sDescription, i);
	}

	//show the new thumbnails
	m_ListPiclibTmd.SetRedraw(TRUE); 
}


void CTMDLibDlg::OnTmdClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
	m_Edit4.SetWindowText("");
	m_chk_tmd_flashing.SetCheck(0);
	m_chk_tmd_inhibition.SetCheck(0);	
}


void CTMDLibDlg::OnTmdDelete() 
{
	if (lListSelID != -1) {
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		int iIndex_Bas = pParentWnd->iIndex_Bas;
		pParentWnd->aListTMD.RemoveAt(iIndex_Bas + lListSelID - 1, 1);
		pParentWnd->DoAction("Edit", ""); 
	}	
	else {

		ShowErrorMsg(_T("Pleases select one item first..."));
	}
}


void CTMDLibDlg::OnTmdModify() 
{
	if (lListSelID != -1) {
		sMode = "Mod";
	
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", ""); 

		EnableInputArea(TRUE);
		m_TmdAdd.EnableWindow(FALSE);
		m_TmdDelete.EnableWindow(FALSE);
		CopyDataToInputArea();
	}	
	else {
		ShowErrorMsg(_T("Pleases select one item first..."));
	}
}


void CTMDLibDlg::OnTmdAdd() 
{
	sMode = "Add";

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", ""); 

	EnableInputArea(TRUE);
	m_TmdModify.EnableWindow(FALSE);
	m_TmdDelete.EnableWindow(FALSE);
}


void CTMDLibDlg::AddModHandler(CString sCmd)
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	if ((pParentWnd->lCurrentSelCategory != -1) &&
		(pParentWnd->lCurrentSelExpressway != 255)) {
		if (CollectNewInput() == TRUE) {
			int iIndex_Bas = pParentWnd->iIndex_Bas;
			if (sCmd.Compare("Add") == 0) {
				if (lListSelID != -1) {
					pParentWnd->aListTMD.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
				else {
					lListSelID = pParentWnd->m_VmsList.GetItemCount() + 1;
					sListSelID.Format("%d", lListSelID);
					pParentWnd->aListTMD.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
			}
			if (sCmd.Compare("Mod") == 0) {
				pParentWnd->aListTMD[iIndex_Bas + lListSelID - 1] = stCurLibStatus;
			}
			OnTmdCancel();
			pParentWnd->DoAction("Edit", sListSelID); 
		}
	}
	else {
		ShowErrorMsg(_T("Pleases select Expressway & Category type !"));
	}
}


BOOL CTMDLibDlg::CollectNewInput() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, str;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibStatus.lInhibition = (long)m_chk_tmd_inhibition.GetCheck();
    stCurLibStatus.lSeq_No = 0;
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	str = sTmp;
	str.TrimLeft();


	if (sTmp.GetLength() > MESSAGE_LENGTH_TMD) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1 = sTmp;
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TMD) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2 = sTmp;
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TMD) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1a = sTmp;
	m_Edit4.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TMD) {
		MsgTooLong();
		m_Edit4.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2a = sTmp;
	stCurLibStatus.rGraphicCode = aPictogramData[m_ListPiclibTmd.GetSelectionMark()].rID;
//    stCurLibStatus.rFlashing = (unsigned short)m_chk_tmd_flashing.GetCheck();
	stCurLibStatus.rFlashing = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->GetCurSel();

	return TRUE;
}


void CTMDLibDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TMD);
	str = "The maximal message length is " + str + " !";
	ShowErrorMsg(str);
}


void CTMDLibDlg::EnableInputArea(BOOL bStatus)
{
	m_StaticProposed.EnableWindow(bStatus);
	m_StaticLine1.EnableWindow(bStatus);
	m_StaticLine1a.EnableWindow(bStatus);
	m_StaticLine2.EnableWindow(bStatus);
	m_StaticLine2a.EnableWindow(bStatus);
	m_StaticIcon.EnableWindow(bStatus);
	m_ListPiclibTmd.EnableWindow(bStatus);
	m_Edit1.EnableWindow(bStatus);
	m_Edit2.EnableWindow(bStatus);
	m_Edit3.EnableWindow(bStatus);
	m_Edit4.EnableWindow(bStatus);
	m_chk_tmd_inhibition.EnableWindow(bStatus);
	m_chk_tmd_flashing.EnableWindow(bStatus);
	m_FlashingLabel.EnableWindow(bStatus);
	m_TmdConfirm.EnableWindow(bStatus);
	m_TmdClear.EnableWindow(bStatus);
	m_TmdCancel.EnableWindow(bStatus);

	((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->EnableWindow(bStatus);
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->SetCurSel(0);
}


void CTMDLibDlg::CopyDataToInputArea()
{
	CString str;
	
	m_cur_tmd_inhibition.GetWindowText(str);
	m_chk_tmd_inhibition.SetCheck(0);
	if (str == "Yes") m_chk_tmd_inhibition.SetCheck(1);

	m_cur_tmd_flashing.GetWindowText(str);
/*	m_chk_tmd_flashing.SetCheck(0);
	if (str == "Yes") m_chk_tmd_flashing.SetCheck(1);
*/
	((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->SelectString(0,str);

	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aPictogramData[i].rID == rCurGraphicCode) {
			if (m_ListPiclibTmd.GetItemCount() > 0) {
				m_ListPiclibTmd.EnsureVisible(i, TRUE);
				m_ListPiclibTmd.SetSelectionMark(i);
				m_ListPiclibTmd.SetItemState(i, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
			}
			break;
		}
	}
			
	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurLine2.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurAltLine1.GetWindowText(str);
	m_Edit3.SetWindowText(str);
	m_CurAltLine2.GetWindowText(str);
	m_Edit4.SetWindowText(str);
}


void CTMDLibDlg::OnTmdConfirm() 
{
	AddModHandler(sMode);		
}


void CTMDLibDlg::OnTmdCancel() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	//OnTmdClear();
	//m_TmdAdd.EnableWindow(TRUE);
	//m_TmdModify.EnableWindow(TRUE);
	//m_TmdDelete.EnableWindow(TRUE);	
	EnableInputArea(FALSE);	
}
//*YL*---------------------------------------------------------
