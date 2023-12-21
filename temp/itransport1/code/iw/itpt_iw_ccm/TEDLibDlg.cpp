// TEDLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TEDLibDlg.h"
#include "IWErrorLog.h"


#include "VmsLibDlg.h"	//*YL*


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;
/////////////////////////////////////////////////////////////////////////////
// CTEDLibDlg dialog


CTEDLibDlg::CTEDLibDlg(CWnd* pParent /*=NULL*/)
	: CVMSLibControlDialog(CTEDLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTEDLibDlg)
	m_sEdit1 = _T("");
	m_sEdit2 = _T("");
	m_sEdit3 = _T("");
	m_sEdit1a = _T("");
	m_sEdit2a = _T("");
	m_sEdit3a = _T("");
	//}}AFX_DATA_INIT
}


void CTEDLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTEDLibDlg)
	DDX_Control(pDX, IDC_STATIC_FRM1, m_StaticFrm1);
	DDX_Control(pDX, IDC_STATIC_FRM2, m_StaticFrm2);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_LINE2, m_StaticLine2);
	DDX_Control(pDX, IDC_STATIC_LINE2A, m_StaticLine2a);
	DDX_Control(pDX, IDC_STATIC_LINE3, m_StaticLine3);
	DDX_Control(pDX, IDC_STATIC_LINE3A, m_StaticLine3a);
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_StaticProposed);
	DDX_Control(pDX, IDC_TED_MODIFY, m_TedModify);
	DDX_Control(pDX, IDC_TED_DELETE, m_TedDelete);
	DDX_Control(pDX, IDC_TED_CONFIRM, m_TedConfirm);
	DDX_Control(pDX, IDC_TED_CLEAR, m_TedClear);
	DDX_Control(pDX, IDC_TED_CANCEL, m_TedCancel);
	DDX_Control(pDX, IDC_TED_ADD, m_TedAdd);
	DDX_Control(pDX, IDC_STATIC_INHIBITION, m_StaticInhibition);
	DDX_Control(pDX, IDC_EDIT3A, m_Edit3a);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_EDIT2A, m_Edit2a);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT1A, m_Edit1a);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_CHK_TED_INHIBITION, m_chk_ted_inhibition);
	DDX_Control(pDX, IDC_CUR_TED_INHIBITION, m_cur_ted_inhibition);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE3, m_CurLine3);
	DDX_Control(pDX, IDC_CUR_ALT_LINE3, m_CurAltLine3);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Text(pDX, IDC_EDIT1, m_sEdit1);
	DDV_MaxChars(pDX, m_sEdit1, 6);
	DDX_Text(pDX, IDC_EDIT2, m_sEdit2);
	DDV_MaxChars(pDX, m_sEdit2, 6);
	DDX_Text(pDX, IDC_EDIT3, m_sEdit3);
	DDV_MaxChars(pDX, m_sEdit3, 6);
	DDX_Text(pDX, IDC_EDIT1A, m_sEdit1a);
	DDV_MaxChars(pDX, m_sEdit1a, 6);
	DDX_Text(pDX, IDC_EDIT2A, m_sEdit2a);
	DDV_MaxChars(pDX, m_sEdit2a, 6);
	DDX_Text(pDX, IDC_EDIT3A, m_sEdit3a);
	DDV_MaxChars(pDX, m_sEdit3a, 6);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTEDLibDlg, CDialog)
	//{{AFX_MSG_MAP(CTEDLibDlg)
	ON_BN_CLICKED(IDC_TED_CLEAR, OnTedClear)
	ON_BN_CLICKED(IDC_TED_DELETE, OnTedDelete)
	ON_BN_CLICKED(IDC_TED_MODIFY, OnTedModify)
	ON_BN_CLICKED(IDC_TED_ADD, OnTedAdd)
	ON_BN_CLICKED(IDC_TED_CONFIRM, OnTedConfirm)
	ON_BN_CLICKED(IDC_TED_CANCEL, OnTedCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTEDLibDlg message handlers


void CTEDLibDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Shrink")==0)
	{
		m_StaticInhibition.ShowWindow(FALSE);	//*YL*
		m_cur_ted_inhibition.ShowWindow(FALSE);	//*YL*
		m_TedAdd.ShowWindow(FALSE);				//*YL*
		m_TedModify.ShowWindow(FALSE);			//*YL*
		m_TedDelete.ShowWindow(FALSE);			//*YL*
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
		m_TedModify.EnableWindow(TRUE);
		m_TedDelete.EnableWindow(TRUE);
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
		m_TedModify.EnableWindow(FALSE);	//*YL*
		m_TedDelete.EnableWindow(FALSE);	//*YL*
		HideCurrentStatus(TRUE);
	//	HideNewStatus(TRUE);
		return;	
	}
	//*YL*
	if(sType.Compare("EnableOperation") == 0) {
		if (sCommand == "TRUE") {
			//enable OP
			m_TedAdd.EnableWindow(TRUE);
			m_TedModify.EnableWindow(FALSE);
			m_TedDelete.EnableWindow(FALSE);
		}
		else {
			//disable OP
			m_TedAdd.EnableWindow(FALSE);
			m_TedModify.EnableWindow(FALSE);
			m_TedDelete.EnableWindow(FALSE);
		}
	}
}


BOOL CTEDLibDlg::ShrinkDialog() 
{
	RECT rc1,rc2;
	m_Mark.GetWindowRect(&rc1);
	GetWindowRect(&rc2);
	SetWindowPos(NULL,rc2.left, rc2.top, rc2.right-rc2.left,rc1.bottom-rc2.top ,SWP_SHOWWINDOW);
	m_TedAdd.EnableWindow(FALSE);		//*YL*
	m_TedModify.EnableWindow(FALSE);	//*YL*
	m_TedDelete.EnableWindow(FALSE);	//*YL*
	return TRUE;
}


//*YL*-----------------------------------------------------
/*
CGlobeVar::ST_TED CTEDLibDlg::GetCurrentStatus() 
{

	 //stCurStatus.Eqt_Id;
     //stCurStatus.Status;
     //stCurStatus.Type;
     //stCurStatus.Flashing_Mode;

     stCurLibStatus.iBrightness=0;
     stCurLibStatus.sLine1=_T("exit3");
     stCurLibStatus.sLine2=_T("closed");
     stCurLibStatus.sLine3=_T("to");
     
	 stCurLibStatus.sLine1a=_T("PIE");
	 stCurLibStatus.sLine2a=_T("tunnel");
     stCurLibStatus.sLine3a=_T("tunnel");

     //stCurStatus->Ds1;
     //stCurStatus->Ds2;
     //stCurStatus->Ds3;

	 return stCurLibStatus;
}
*/

CGlobeVar::ST_T_TED CTEDLibDlg::GetCurrentStatus(long idx) 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	stCurLibStatus = pParentWnd->aListTED[iIndex_Bas + idx - 1];
	return stCurLibStatus;
}


/*
void CTEDLibDlg::ShowCurrentStatus(CGlobeVar::ST_TED stTed) 
{
	int	iShow=SW_SHOW;
		
	m_CurLine1.SetWindowText(stTed.sLine1);
	m_CurLine2.SetWindowText(stTed.sLine2);
	m_CurLine3.SetWindowText(stTed.sLine3);
	
	m_CurAltLine1.SetWindowText(stTed.sLine1a);
	m_CurAltLine2.SetWindowText(stTed.sLine2a);
	m_CurAltLine3.SetWindowText(stTed.sLine3a);

	HideCurrentStatus(FALSE);

//	EnableButton(FALSE);

//	m_Default.EnableWindow(TRUE);
//	m_VmsLib.EnableWindow(TRUE);
}
*/

void CTEDLibDlg::ShowCurrentStatus(CGlobeVar::ST_T_TED stTTed) 
{		
	CString sNoYes;
	
	if (stTTed.lInhibition == 1) {
		sNoYes = "Yes";
	}
	else {
		sNoYes = "No";
	}
	m_cur_ted_inhibition.SetWindowText(sNoYes);

	m_CurLine1.SetWindowText(stTTed.sLine1);
	m_CurLine2.SetWindowText(stTTed.sLine2);
	m_CurLine3.SetWindowText(stTTed.sLine3);
	
	m_CurAltLine1.SetWindowText(stTTed.sLine1a);
	m_CurAltLine2.SetWindowText(stTTed.sLine2a);
	m_CurAltLine3.SetWindowText(stTTed.sLine3a);

	HideCurrentStatus(FALSE);
}


/*
void CTEDLibDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;

		stCurLibStatus.sLine1 = _T("");
		stCurLibStatus.sLine2 = _T("");
		stCurLibStatus.sLine3 = _T("");

		stCurLibStatus.sLine1a = _T("");
		stCurLibStatus.sLine1a = _T("");
		stCurLibStatus.sLine1a = _T("");

		m_CurLine1.SetWindowText(stCurLibStatus.sLine1);
		m_CurLine2.SetWindowText(stCurLibStatus.sLine2);
		m_CurLine3.SetWindowText(stCurLibStatus.sLine3);
	
		m_CurAltLine1.SetWindowText(stCurLibStatus.sLine1a);
		m_CurAltLine2.SetWindowText(stCurLibStatus.sLine2a);
		m_CurAltLine3.SetWindowText(stCurLibStatus.sLine3a);
	}
	else
		iShow=SW_SHOW;

		m_CurBright.ShowWindow(iShow);
		m_CurLine1.ShowWindow(iShow);
		m_CurLine2.ShowWindow(iShow);
		m_CurLine3.ShowWindow(iShow);
		m_CurAltLine1.ShowWindow(iShow);
		m_CurAltLine2.ShowWindow(iShow);
		m_CurAltLine3.ShowWindow(iShow);

//	EnableButton(FALSE);
}
*/

void CTEDLibDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;

		m_CurLine1.SetWindowText("");
		m_CurLine2.SetWindowText("");
		m_CurLine3.SetWindowText("");
	
		m_CurAltLine1.SetWindowText("");
		m_CurAltLine2.SetWindowText("");
		m_CurAltLine3.SetWindowText("");

		m_cur_ted_inhibition.SetWindowText("");
	}
	else {
		iShow=SW_SHOW;
	}

	//m_cur_ted_inhibition.ShowWindow(iShow);
	//m_CurLine1.ShowWindow(iShow);
	//m_CurLine2.ShowWindow(iShow);
	//m_CurLine3.ShowWindow(iShow);
	//m_CurAltLine1.ShowWindow(iShow);
	//m_CurAltLine2.ShowWindow(iShow);
	//m_CurAltLine3.ShowWindow(iShow);
}


void CTEDLibDlg::OnTedClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
	m_Edit1a.SetWindowText("");
	m_Edit2a.SetWindowText("");
	m_Edit3a.SetWindowText("");
	m_chk_ted_inhibition.SetCheck(0);	
}


void CTEDLibDlg::OnTedDelete() 
{
	if (lListSelID != -1) {
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		int iIndex_Bas = pParentWnd->iIndex_Bas;
		pParentWnd->aListTED.RemoveAt(iIndex_Bas + lListSelID - 1, 1);
		pParentWnd->DoAction("Edit", ""); 
	}
	else {
		ShowErrorMsg(_T("Pleases select one item first..."));
	}	
}


void CTEDLibDlg::OnTedModify() 
{
	if (lListSelID != -1) {
		sMode = "Mod";
	
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", ""); 

		EnableInputArea(TRUE);
		m_TedAdd.EnableWindow(FALSE);
		m_TedDelete.EnableWindow(FALSE);
		CopyDataToInputArea();
	}	
	else {
		ShowErrorMsg(_T("Pleases select one item first..."));
	}
}


void CTEDLibDlg::OnTedAdd() 
{
	sMode = "Add";

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", ""); 

	EnableInputArea(TRUE);
	m_TedModify.EnableWindow(FALSE);
	m_TedDelete.EnableWindow(FALSE);
}


void CTEDLibDlg::AddModHandler(CString sCmd)
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	if ((pParentWnd->lCurrentSelCategory != -1) &&
		(pParentWnd->lCurrentSelExpressway != 255)) {
		if (CollectNewInput() == TRUE) {
			int iIndex_Bas = pParentWnd->iIndex_Bas;
			if (sCmd.Compare("Add") == 0) {
				if (lListSelID != -1) {
					pParentWnd->aListTED.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
				else {
					lListSelID = pParentWnd->m_VmsList.GetItemCount() + 1;
					sListSelID.Format("%d", lListSelID);
					pParentWnd->aListTED.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
			}
			if (sCmd.Compare("Mod") == 0) {
				pParentWnd->aListTED[iIndex_Bas + lListSelID - 1] = stCurLibStatus;
			}
			OnTedCancel();
			pParentWnd->DoAction("Edit", sListSelID); 
		}
	}
	else {
		ShowErrorMsg(_T("Pleases select Expressway & Category type !"));
	}
}


BOOL CTEDLibDlg::CollectNewInput() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, str;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibStatus.lInhibition = (long)m_chk_ted_inhibition.GetCheck();
    stCurLibStatus.lSeq_No = 0;
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	str = sTmp;
	str.TrimLeft();


	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1 = sTmp;
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2 = sTmp;
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine3 = sTmp;
	m_Edit1a.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit1a.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1a = sTmp;
	m_Edit2a.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit2a.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2a = sTmp;
	m_Edit3a.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_TED) {
		MsgTooLong();
		m_Edit3a.SetFocus(); 
		return FALSE;
	}
	stCurLibStatus.sLine3a = sTmp;

	return TRUE;
}


void CTEDLibDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TED);
	str = "The maximal message length is " + str + " !";

	ShowErrorMsg(str);
}


BOOL CTEDLibDlg::OnInitDialog() 
{
	Log.Trace("CTEDLibDlg::OnInitDialog() starts", "");
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here

	// no selection in upper text List
	lListSelID = -1;

	//disable OP
	m_TedAdd.EnableWindow(FALSE);
	m_TedModify.EnableWindow(FALSE);
	m_TedDelete.EnableWindow(FALSE);

	//disable input area
	EnableInputArea(FALSE);
	
	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("UPDATE_VMS_LIB") == FALSE) {
		DoAction("Shrink", "");
	}

	Log.Trace("CTEDLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CTEDLibDlg::EnableInputArea(BOOL bStatus)
{
	m_StaticProposed.EnableWindow(bStatus);
	m_StaticFrm1.EnableWindow(bStatus);
	m_StaticFrm2.EnableWindow(bStatus);
	m_StaticLine1.EnableWindow(bStatus);
	m_StaticLine1a.EnableWindow(bStatus);
	m_StaticLine2.EnableWindow(bStatus);
	m_StaticLine2a.EnableWindow(bStatus);
	m_StaticLine3.EnableWindow(bStatus);
	m_StaticLine3a.EnableWindow(bStatus);
	m_Edit1.EnableWindow(bStatus);	
	m_Edit1a.EnableWindow(bStatus);
	m_Edit2.EnableWindow(bStatus);
	m_Edit2a.EnableWindow(bStatus);
	m_Edit3.EnableWindow(bStatus);
	m_Edit3a.EnableWindow(bStatus);
	m_chk_ted_inhibition.EnableWindow(bStatus);
	m_TedConfirm.EnableWindow(bStatus);
	m_TedClear.EnableWindow(bStatus);
	m_TedCancel.EnableWindow(bStatus);
}


void CTEDLibDlg::CopyDataToInputArea()
{
	CString str;
	
	m_cur_ted_inhibition.GetWindowText(str);
	m_chk_ted_inhibition.SetCheck(0);
	if (str == "Yes") m_chk_ted_inhibition.SetCheck(1);
		
	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurLine2.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurLine3.GetWindowText(str);
	m_Edit3.SetWindowText(str);
	m_CurAltLine1.GetWindowText(str);
	m_Edit1a.SetWindowText(str);
	m_CurAltLine2.GetWindowText(str);
	m_Edit2a.SetWindowText(str);
	m_CurAltLine3.GetWindowText(str);
	m_Edit3a.SetWindowText(str);
}


void CTEDLibDlg::OnTedConfirm() 
{
	AddModHandler(sMode);		
}


void CTEDLibDlg::OnTedCancel() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	//OnTedClear();
	//m_TedAdd.EnableWindow(TRUE);
	//m_TedModify.EnableWindow(TRUE);
	//m_TedDelete.EnableWindow(TRUE);	
	EnableInputArea(FALSE);	
}

