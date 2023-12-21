// TTDLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TTDLibDlg.h"
#include "IWErrorLog.h"


#include "VmsLibDlg.h"	//*YL*


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;
/////////////////////////////////////////////////////////////////////////////
// CTTDLibDlg dialog


CTTDLibDlg::CTTDLibDlg(CWnd* pParent /*=NULL*/)
	: CVMSLibControlDialog(CTTDLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTDLibDlg)
	m_sEdit1 = _T("");
	m_sEdit2 = _T("");
	m_sEdit3 = _T("");
	//}}AFX_DATA_INIT
}


void CTTDLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTTDLibDlg)
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_StaticProposed);
	DDX_Control(pDX, IDC_STATIC_LINEB, m_StaticLine1b);
	DDX_Control(pDX, IDC_STATIC_LINE1A, m_StaticLine1a);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
	DDX_Control(pDX, IDC_TTD_MODIFY, m_TtdModify);
	DDX_Control(pDX, IDC_TTD_DELETE, m_TtdDelete);
	DDX_Control(pDX, IDC_TTD_CONFIRM, m_Ttd_Confirm);
	DDX_Control(pDX, IDC_TTD_CLEAR, m_TtdClear);
	DDX_Control(pDX, IDC_TTD_CANCEL, m_TtdCancel);
	DDX_Control(pDX, IDC_TTD_ADD, m_TtdAdd);
	DDX_Control(pDX, IDC_CHK_TTD_INHIBITION, m_chk_ttd_inhibition);
	DDX_Control(pDX, IDC_STATIC_INHIBITION, m_StaticInhibition);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_CUR_TTD_INHIBITION, m_cur_ttd_inhibition);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_ALT2, m_CurAlt2);
	DDX_Control(pDX, IDC_CUR_ALT1, m_CurAlt1);
	DDX_Text(pDX, IDC_EDIT1, m_sEdit1);
	DDV_MaxChars(pDX, m_sEdit1, 15);
	DDX_Text(pDX, IDC_EDIT2, m_sEdit2);
	DDV_MaxChars(pDX, m_sEdit2, 15);
	DDX_Text(pDX, IDC_EDIT3, m_sEdit3);
	DDV_MaxChars(pDX, m_sEdit3, 15);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTTDLibDlg, CDialog)
	//{{AFX_MSG_MAP(CTTDLibDlg)
	ON_BN_CLICKED(IDC_TTD_CLEAR, OnTtdClear)
	ON_BN_CLICKED(IDC_TTD_DELETE, OnTtdDelete)
	ON_BN_CLICKED(IDC_TTD_MODIFY, OnTtdModify)
	ON_BN_CLICKED(IDC_TTD_ADD, OnTtdAdd)
	ON_BN_CLICKED(IDC_TTD_CONFIRM, OnTtdConfirm)
	ON_BN_CLICKED(IDC_TTD_CANCEL, OnTtdCancel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTTDLibDlg message handlers


void CTTDLibDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Shrink")==0)
	{
		m_StaticInhibition.ShowWindow(FALSE);	//*YL*
		m_cur_ttd_inhibition.ShowWindow(FALSE);	//*YL* 
		m_TtdAdd.ShowWindow(FALSE);				//*YL*
		m_TtdModify.ShowWindow(FALSE);			//*YL*
		m_TtdDelete.ShowWindow(FALSE);			//*YL*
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
		m_TtdModify.EnableWindow(TRUE);
		m_TtdDelete.EnableWindow(TRUE);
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
		m_TtdModify.EnableWindow(FALSE);	//*YL*
		m_TtdDelete.EnableWindow(FALSE);	//*YL*
		HideCurrentStatus(TRUE);
		return;	
	}
	//*YL*
	if(sType.Compare("EnableOperation") == 0) {
		if (sCommand == "TRUE") {
			//enable OP
			m_TtdAdd.EnableWindow(TRUE);
			m_TtdModify.EnableWindow(FALSE);
			m_TtdDelete.EnableWindow(FALSE);
		}
		else {
			//disable OP
			m_TtdAdd.EnableWindow(FALSE);
			m_TtdModify.EnableWindow(FALSE);
			m_TtdDelete.EnableWindow(FALSE);
		}
	}
}


BOOL CTTDLibDlg::ShrinkDialog() 
{
	RECT rc1,rc2;
	m_Mark.GetWindowRect(&rc1);
	GetWindowRect(&rc2);
	SetWindowPos(NULL,rc2.left, rc2.top, rc2.right-rc2.left,rc1.bottom-rc2.top ,SWP_SHOWWINDOW);
	m_TtdAdd.EnableWindow(FALSE);		//*YL*
	m_TtdModify.EnableWindow(FALSE);	//*YL*
	m_TtdDelete.EnableWindow(FALSE);	//*YL*
	return TRUE;
}


//*YL*-----------------------------------------------------------
/*
void CTTDLibDlg::ShowCurrentStatus(CGlobeVar::ST_TTD stTtd) 
{
	int	iShow=SW_SHOW;
	
	m_CurLine1.SetWindowText(stTtd.sLine1);
	m_CurAlt1.SetWindowText(stTtd.sLine1a);
	m_CurAlt2.SetWindowText(stTtd.sLine2a);


	HideCurrentStatus(FALSE);


}
*/


void CTTDLibDlg::ShowCurrentStatus(CGlobeVar::ST_T_TTD stTTtd) 
{
	CString sNoYes;
	
	if (stTTtd.lInhibition == 1) {
		sNoYes = "Yes";
	}
	else {
		sNoYes = "No";
	}
	m_cur_ttd_inhibition.SetWindowText(sNoYes);
	
	m_CurLine1.SetWindowText(stTTtd.sLine1);
	m_CurAlt1.SetWindowText(stTTtd.sLine1a);
	m_CurAlt2.SetWindowText(stTTtd.sLine1b);

	HideCurrentStatus(FALSE);
}


/*
void CTTDLibDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;
		
		stCurLibStatus.sGraphicCode= _T("");
		stCurLibStatus.iFlashMode=0;
		stCurLibStatus.iBrightness=0;
		stCurLibStatus.sLine1=_T("");
		stCurLibStatus.sLine1a=_T("");
		stCurLibStatus.sLine2a=_T("");

		m_CurFlash.SetWindowText(stCurLibStatus.sGraphicCode);
		m_CurBright.SetWindowText(_T(""));
		m_CurLine1.SetWindowText(_T(""));
		m_CurAlt1.SetWindowText(stCurLibStatus.sLine1a);
		m_CurAlt2.SetWindowText(stCurLibStatus.sLine2a);
	}
	else
		iShow=SW_SHOW;

	m_CurFlash.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);
	m_CurLine1.ShowWindow(iShow);
	m_CurAlt1.ShowWindow(iShow);
	m_CurAlt2.ShowWindow(iShow);

}
*/

void CTTDLibDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;

		m_cur_ttd_inhibition.SetWindowText("");

		m_CurLine1.SetWindowText("");
		m_CurAlt1.SetWindowText("");
		m_CurAlt2.SetWindowText("");
	}
	else { 
		iShow=SW_SHOW;
	}

	//m_CurFlash.ShowWindow(iShow);
	//m_CurBright.ShowWindow(iShow);
	//m_CurLine1.ShowWindow(iShow);
	//m_CurAlt1.ShowWindow(iShow);
	//m_CurAlt2.ShowWindow(iShow);
}



CGlobeVar::ST_T_TTD CTTDLibDlg::GetCurrentStatus(long idx) 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	stCurLibStatus = pParentWnd->aListTTD[iIndex_Bas + idx - 1];
	return stCurLibStatus;
}


void CTTDLibDlg::OnTtdClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
	m_chk_ttd_inhibition.SetCheck(0);		
}


void CTTDLibDlg::OnTtdDelete() 
{
	if (lListSelID != -1) {
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		int iIndex_Bas = pParentWnd->iIndex_Bas;
		pParentWnd->aListTTD.RemoveAt(iIndex_Bas + lListSelID - 1, 1);
		pParentWnd->DoAction("Edit", ""); 
	}
	else {
		ShowErrorMsg(_T("Pleases select one item first..."));
	}		
}


void CTTDLibDlg::OnTtdModify() 
{
	if (lListSelID != -1) {
		sMode = "Mod";
	
		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", ""); 

		EnableInputArea(TRUE);
		m_TtdAdd.EnableWindow(FALSE);
		m_TtdDelete.EnableWindow(FALSE);
		CopyDataToInputArea();
	}	
	else {

		ShowErrorMsg(_T("Pleases select one item first..."));
	}
}


void CTTDLibDlg::OnTtdAdd() 
{
	sMode = "Add";

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", ""); 

	EnableInputArea(TRUE);
	m_TtdModify.EnableWindow(FALSE);
	m_TtdDelete.EnableWindow(FALSE);
}


void CTTDLibDlg::AddModHandler(CString sCmd)
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	if ((pParentWnd->lCurrentSelCategory != -1) &&
		(pParentWnd->lCurrentSelExpressway != 255)) {
		if (CollectNewInput() == TRUE) {
			int iIndex_Bas = pParentWnd->iIndex_Bas;
			if (sCmd.Compare("Add") == 0) {
				if (lListSelID != -1) {
					pParentWnd->aListTTD.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
				else {
					lListSelID = pParentWnd->m_VmsList.GetItemCount() + 1;
					sListSelID.Format("%d", lListSelID);
					pParentWnd->aListTTD.InsertAt(iIndex_Bas + lListSelID - 1, stCurLibStatus);
				}
			}
			if (sCmd.Compare("Mod") == 0) {
				pParentWnd->aListTTD[iIndex_Bas + lListSelID - 1] = stCurLibStatus;
			}
			OnTtdCancel();
			pParentWnd->DoAction("Edit", sListSelID); 
		}
	}
	else {
		ShowErrorMsg(_T("Pleases select Expressway & Category type !"));
	}
}


BOOL CTTDLibDlg::CollectNewInput() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, sTmp1, sTmp2;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibStatus.lInhibition = (long)m_chk_ttd_inhibition.GetCheck();
    stCurLibStatus.lSeq_No = 0;

	//line1
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();

	if (sTmp.GetLength() > MESSAGE_LENGTH_TTD) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1 = sTmp;

	//line1a
	m_Edit2.GetWindowText(sTmp1);
	sTmp1.TrimRight();
	if ((sTmp1.GetLength() > 0) && (sTmp.GetLength() <= 0)) {
		ShowErrorMsg(_T("Please fill up the text line !"));
		m_Edit1.SetFocus(); 
		return FALSE;
	}
	if (sTmp1.GetLength() > MESSAGE_LENGTH_TTD) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1a = sTmp1;

	//line1b
	m_Edit3.GetWindowText(sTmp2);
	sTmp2.TrimRight();
	if ((sTmp2.GetLength() > 0) && (sTmp1.GetLength() <= 0)) {
		ShowErrorMsg(_T("Please fill up the text line !"));
		m_Edit2.SetFocus(); 
		return FALSE;
	}
	if (sTmp2.GetLength() > MESSAGE_LENGTH_TTD) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1b = sTmp2;

	return TRUE;
}


void CTTDLibDlg::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_TTD);
	str = "The maximal message length is " + str + " !";
	ShowErrorMsg(str);
}


BOOL CTTDLibDlg::OnInitDialog() 
{
	Log.Trace("CTTDLibDlg::OnInitDialog() starts", "");
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here

	// no selection in upper text List
	lListSelID = -1;
	
	//disable OP
	m_TtdAdd.EnableWindow(FALSE);
	m_TtdModify.EnableWindow(FALSE);
	m_TtdDelete.EnableWindow(FALSE);

	//disable input area
	EnableInputArea(FALSE);

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("UPDATE_VMS_LIB") == FALSE) {
		DoAction("Shrink", "");
	}

	Log.Trace("CTTDLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CTTDLibDlg::EnableInputArea(BOOL bStatus)
{
	m_StaticProposed.EnableWindow(bStatus);
	m_StaticLine1.EnableWindow(bStatus);
	m_StaticLine1a.EnableWindow(bStatus);
	m_StaticLine1b.EnableWindow(bStatus);
	m_chk_ttd_inhibition.EnableWindow(bStatus);
	m_Edit1.EnableWindow(bStatus);
	m_Edit2.EnableWindow(bStatus);
	m_Edit3.EnableWindow(bStatus);
	m_Ttd_Confirm.EnableWindow(bStatus);
	m_TtdClear.EnableWindow(bStatus);
	m_TtdCancel.EnableWindow(bStatus);
}


void CTTDLibDlg::CopyDataToInputArea()
{
	CString str;
	
	m_cur_ttd_inhibition.GetWindowText(str);
	m_chk_ttd_inhibition.SetCheck(0);
	if (str == "Yes") m_chk_ttd_inhibition.SetCheck(1);
			
	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurAlt1.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurAlt2.GetWindowText(str);
	m_Edit3.SetWindowText(str);
}


void CTTDLibDlg::OnTtdConfirm() 
{
	AddModHandler(sMode);		
}


void CTTDLibDlg::OnTtdCancel() 
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	//OnTtdClear();
	//m_TtdAdd.EnableWindow(TRUE);
	//m_TtdModify.EnableWindow(TRUE);
	//m_TtdDelete.EnableWindow(TRUE);	
	EnableInputArea(FALSE);	
}
//*YL*----------------------------------------------------------
