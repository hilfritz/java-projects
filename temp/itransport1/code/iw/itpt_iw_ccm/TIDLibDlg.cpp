// TIDLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TIDLibDlg.h"
#include "MainFrm.h"
#include "IWErrorLog.h"


#include "VmsLibDlg.h"	//*YL*


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;
/////////////////////////////////////////////////////////////////////////////
// CTIDLibDlg dialog


CTIDLibDlg::CTIDLibDlg(CWnd* pParent /*=NULL*/)
	: CVMSLibControlDialog(CTIDLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIDLibDlg)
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

void CTIDLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTIDLibDlg)
	DDX_Control(pDX, IDC_FLASHING_LABEL, m_FlashingLabel);
	DDX_Control(pDX, IDC_STATIC_ICON, m_StaticIcon);
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_StaticProposed);
	DDX_Control(pDX, IDC_TID_MODIFY, m_TidModify);
	DDX_Control(pDX, IDC_TID_DELETE, m_TidDelete);
	DDX_Control(pDX, IDC_TID_CONFIRM, m_TidConfirm);
	DDX_Control(pDX, IDC_TID_CLEAR, m_TidClear);
	DDX_Control(pDX, IDC_TID_CANCEL, m_TidCancel);
	DDX_Control(pDX, IDC_TID_ADD, m_TidAdd);
	DDX_Control(pDX, IDC_STATIC_INHIBITION, m_StaticInhibition);
	DDX_Control(pDX, IDC_EDIT4, m_Edit4);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_LIST_PICLIB_TID, m_ListPiclibTid);
	DDX_Control(pDX, IDC_CHK_TID_INHIBITION, m_chk_tid_inhibition);
	DDX_Control(pDX, IDC_CHK_TID_FLASHING, m_chk_tid_flashing);
	DDX_Control(pDX, IDC_CUR_TID_FLASHING, m_cur_tid_flashing);
	DDX_Control(pDX, IDC_CUR_TID_INHIBITION, m_cur_tid_inhibition);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_STATIC_LINE2A, m_StaticLine2a);
	DDX_Control(pDX, IDC_STATIC_LINE2, m_StaticLine2);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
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

BEGIN_MESSAGE_MAP(CTIDLibDlg, CDialog)
	//{{AFX_MSG_MAP(CTIDLibDlg)
	ON_BN_CLICKED(IDC_TID_MODIFY, OnTidModify)
	ON_BN_CLICKED(IDC_TID_DELETE, OnTidDelete)
	ON_BN_CLICKED(IDC_TID_ADD, OnTidAdd)
	ON_BN_CLICKED(IDC_TID_CLEAR, OnTidClear)
	ON_BN_CLICKED(IDC_TID_CONFIRM, OnTidConfirm)
	ON_BN_CLICKED(IDC_TID_CANCEL, OnTidCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTIDLibDlg message handlers


void CTIDLibDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Shrink")==0)
	{
		m_StaticInhibition.ShowWindow(FALSE);	//*YL*
		m_cur_tid_inhibition.ShowWindow(FALSE);	//*YL*
		m_TidAdd.ShowWindow(FALSE);				//*YL*
		m_TidModify.ShowWindow(FALSE);			//*YL*
		m_TidDelete.ShowWindow(FALSE);			//*YL*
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
		m_TidModify.EnableWindow(TRUE);
		m_TidDelete.EnableWindow(TRUE);
		//*YL*------------------------------------
	}


	if(sType.Compare("EquipMultiSelections")==0)
	{
		return;	
	}
	if(sType.Compare("EquipNoSelection")==0)
	{
		lListSelID = -1;					//*YL*
		m_TidModify.EnableWindow(FALSE);	//*YL*
		m_TidDelete.EnableWindow(FALSE);	//*YL*
		HideCurrentStatus(TRUE);
	//	HideNewStatus(TRUE);
		return;	
	}
	//*YL*
	if(sType.Compare("EnableOperation") == 0) {
		if (sCommand == "TRUE") {
			//enable OP
			m_TidAdd.EnableWindow(TRUE);
			m_TidModify.EnableWindow(FALSE);
			m_TidDelete.EnableWindow(FALSE);
		}
		else {
			//disable OP
			m_TidAdd.EnableWindow(FALSE);
			m_TidModify.EnableWindow(FALSE);
			m_TidDelete.EnableWindow(FALSE);
		}
	}
}


BOOL CTIDLibDlg::ShrinkDialog() 
{
	RECT rc1,rc2;
	m_Mark.GetWindowRect(&rc1);
	GetWindowRect(&rc2);
	SetWindowPos(NULL,rc2.left, rc2.top, rc2.right-rc2.left,rc1.bottom-rc2.top ,SWP_SHOWWINDOW);
	m_TidAdd.EnableWindow(FALSE);		//*YL*
	m_TidModify.EnableWindow(FALSE);	//*YL*
	m_TidDelete.EnableWindow(FALSE);	//*YL*
	return TRUE;
}

void CTIDLibDlg::HideCurrentStatus(BOOL bHide)
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;

		m_CurIcon.SetWindowText("");

		m_cur_tid_flashing.SetWindowText("");
		m_cur_tid_inhibition.SetWindowText("");
		
		m_CurLine1.SetWindowText("");
		m_CurLine2.SetWindowText("");
		m_CurAltLine1.SetWindowText("");
		m_CurAltLine2.SetWindowText("");

		UpdateData(FALSE);	
	}
	else {
		iShow=SW_SHOW;
	}

}

CGlobeVar::ST_T_TID CTIDLibDlg::GetCurrentStatus(long idx)  
{	
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	stCurLibStatus = pParentWnd->aListTID[iIndex_Bas + idx - 1];
	return stCurLibStatus;
}



void CTIDLibDlg::ShowCurrentStatus(CGlobeVar::ST_T_TID stTTid) 
{	
	CString sNoYes;
	
	if (stTTid.lInhibition == 1) {
		sNoYes = "Yes";
	}
	else {
		sNoYes = "No";
	}
	m_cur_tid_inhibition.SetWindowText(sNoYes);

	if ((stTTid.rFlashing >= 0) && (stTTid.rFlashing <4)) {
		// ok
	}
	else {
		ShowErrorMsg(_T("Value of Flashing Mode is out of range !"));
		stTTid.rFlashing = 0;
	}
	m_cur_tid_flashing.SetWindowText(sFlashingDesc[stTTid.rFlashing]);
	
	m_CurIcon.SetWindowText(GetPctgmName(stTTid.rGraphicCode));
		
	m_CurLine1.SetWindowText(stTTid.sLine1);
	m_CurLine2.SetWindowText(stTTid.sLine2);
	m_CurAltLine1.SetWindowText(stTTid.sLine1a);
	m_CurAltLine2.SetWindowText(stTTid.sLine2a);

	rCurGraphicCode = stTTid.rGraphicCode;

	HideCurrentStatus(FALSE);
}


CString CTIDLibDlg::GetPctgmName(unsigned short rCode)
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


BOOL CTIDLibDlg::OnInitDialog() 
{
	Log.Trace("CTIDLibDlg::OnInitDialog() starts", "");
	CDialog::OnInitDialog();

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();

	//aPictogramData.Copy(pParentWnd->aPictogramData);
	aPictogramData.Copy(*(pFrame->m_Globe.RetrievePictogramData("EMAS", "VMS")));

	m_ListPiclibTid.SetImageList(&pParentWnd->m_ImageList, LVSIL_SMALL);
	m_ListPiclibTid.SetGridLines(TRUE);
	m_ListPiclibTid.SetHeadings(_T("Icon & Description, 230"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclibTid.GetItemCount() > 0) {
		m_ListPiclibTid.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
	}

	//no selection in upper text List
	lListSelID = -1;

	//disable OP
	m_TidAdd.EnableWindow(FALSE);
	m_TidModify.EnableWindow(FALSE);
	m_TidDelete.EnableWindow(FALSE);
	
	//disable input area
	EnableInputArea(FALSE);

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("UPDATE_VMS_LIB") == FALSE) {
		DoAction("Shrink", "");
	}

	Log.Trace("CTIDLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void  CTIDLibDlg::DrawImgList()
{
	int iImageNumber = aPictogramData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclibTid.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclibTid.GetItemCount() != 0)
		m_ListPiclibTid.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		m_ListPiclibTid.InsertItem(i, aPictogramData[i].sDescription, i);
	}

	//show the new thumbnails
	m_ListPiclibTid.SetRedraw(TRUE); 
}


void CTIDLibDlg::OnTidClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
	m_Edit4.SetWindowText("");
	m_chk_tid_flashing.SetCheck(0);
	m_chk_tid_inhibition.SetCheck(0);
}


void CTIDLibDlg::OnTidDelete() 
{
	if (lListSelID != -1) {
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		int iIndex_Bas = pParentWnd->iIndex_Bas;
		pParentWnd->aListTID.RemoveAt(iIndex_Bas + lListSelID - 1, 1);
		pParentWnd->DoAction("Edit", ""); 
	}
	else {
		ShowErrorMsg(_T("Pleases select one item first..."));
	}
}

void CTIDLibDlg::OnTidModify() 
{
	if (lListSelID != -1) {
		sMode = "Mod";
	
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", ""); 

		EnableInputArea(TRUE);
		m_TidAdd.EnableWindow(FALSE);
		m_TidDelete.EnableWindow(FALSE);
		CopyDataToInputArea();
	}	
	else {

		ShowErrorMsg(_T("Pleases select one item first..."));
	}
}


void CTIDLibDlg::OnTidAdd() 
{
	sMode = "Add";

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", ""); 

	EnableInputArea(TRUE);
	m_TidModify.EnableWindow(FALSE);
	m_TidDelete.EnableWindow(FALSE);
}


void CTIDLibDlg::AddModHandler(CString sCmd)
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	if ((pParentWnd->lCurrentSelCategory != -1) &&
		(pParentWnd->lCurrentSelExpressway != 255)) {
		if (CollectNewInput() == TRUE) {
			int iIndex_Bas = pParentWnd->iIndex_Bas;
			if (sCmd.Compare("Add") == 0) {
				if (lListSelID != -1) {
					pParentWnd->aListTID.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
				else {
					lListSelID = pParentWnd->m_VmsList.GetItemCount() + 1;
					sListSelID.Format("%d", lListSelID);
					pParentWnd->aListTID.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
			}
			if (sCmd.Compare("Mod") == 0) {
				pParentWnd->aListTID[iIndex_Bas + lListSelID - 1] = stCurLibStatus;
			}
			OnTidCancel();
			pParentWnd->DoAction("Edit", sListSelID); 
		}
	}
	else {
		ShowErrorMsg(_T("Pleases select Expressway & Category type !"));
	}
}


BOOL CTIDLibDlg::CollectNewInput() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, str;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibStatus.lInhibition = (long)m_chk_tid_inhibition.GetCheck();
    stCurLibStatus.lSeq_No = 0;
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	str = sTmp;
	str.TrimLeft();

	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1 = sTmp;
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2 = sTmp;
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1a = sTmp;
	m_Edit4.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TID) {
		MsgTooLong();
		m_Edit4.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2a = sTmp;
	stCurLibStatus.rGraphicCode = aPictogramData[m_ListPiclibTid.GetSelectionMark()].rID;
//  stCurLibStatus.rFlashing = (unsigned short)m_chk_tid_flashing.GetCheck();
	stCurLibStatus.rFlashing = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->GetCurSel();

	return TRUE;
}


void CTIDLibDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TID);
	str = "The maximal message length is " + str + " !";
	ShowErrorMsg(str);
}


void CTIDLibDlg::EnableInputArea(BOOL bStatus)
{
	m_StaticProposed.EnableWindow(bStatus);
	m_StaticLine1.EnableWindow(bStatus);
	m_StaticLine1a.EnableWindow(bStatus);
	m_StaticLine2.EnableWindow(bStatus);
	m_StaticLine2a.EnableWindow(bStatus);
	m_StaticIcon.EnableWindow(bStatus);
	m_ListPiclibTid.EnableWindow(bStatus);
	m_Edit1.EnableWindow(bStatus);
	m_Edit2.EnableWindow(bStatus);
	m_Edit3.EnableWindow(bStatus);
	m_Edit4.EnableWindow(bStatus);
	m_chk_tid_inhibition.EnableWindow(bStatus);
	m_chk_tid_flashing.EnableWindow(bStatus);
	m_FlashingLabel.EnableWindow(bStatus);

	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->EnableWindow(bStatus);
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->SetCurSel(0);
	m_TidConfirm.EnableWindow(bStatus);
	m_TidClear.EnableWindow(bStatus);
	m_TidCancel.EnableWindow(bStatus);
}

void CTIDLibDlg::CopyDataToInputArea()
{
	CString str;
	
	m_cur_tid_inhibition.GetWindowText(str);
	m_chk_tid_inhibition.SetCheck(0);
	if (str == "Yes") m_chk_tid_inhibition.SetCheck(1);

	m_cur_tid_flashing.GetWindowText(str);

	((CComboBox *)GetDlgItem(IDC_COMB_FLASHING))->SelectString(0, str);

	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aPictogramData[i].rID == rCurGraphicCode) {
			if (m_ListPiclibTid.GetItemCount() > 0) {
				m_ListPiclibTid.EnsureVisible(i, TRUE);
				m_ListPiclibTid.SetSelectionMark(i);
				m_ListPiclibTid.SetItemState(i, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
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

void CTIDLibDlg::OnTidConfirm() 
{
	AddModHandler(sMode);	
}

void CTIDLibDlg::OnTidCancel() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	EnableInputArea(FALSE);
}

