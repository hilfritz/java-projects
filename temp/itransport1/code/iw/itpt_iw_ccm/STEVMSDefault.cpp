// STEVMSDefault.cpp : implementation file
//
/*---------------------WangDa added for WVT version---------------------*/

#include "stdafx.h"
#include "iw.h"
#include "STEVMSDefault.h"
#include "VmsDefaultDlg.h"
#include "StringUtil.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTEVMSDefault dialog


CSTEVMSDefault::CSTEVMSDefault(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CSTEVMSDefault::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTEVMSDefault)
	m_iPage = 1;
	m_sEdit1 = _T("");
	m_sEdit2 = _T("");
	m_sEdit3 = _T("");
	m_bPageType = 0;// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	sFlashingDesc[0] = "No Flashing";
	sFlashingDesc[1] = "Flashing";
	
	
	
	stBlankLibStatus.lExpwayCode = -1;
    stBlankLibStatus.lCategoryLabel = -1;
    stBlankLibStatus.lInhibition = -1;
    stBlankLibStatus.lSeq_No = -1;
	
    stBlankLibStatus.sLine1 = "";
    stBlankLibStatus.sLine2 = "";
    stBlankLibStatus.sLine3 = "";
	
	stBlankLibStatus.sGraphicCode = "" ;
	stBlankLibStatus.iFlashMode = 0;
    stBlankLibStatus.sPage_Flag = "";
	
    ClearCurStatus();
}


void CSTEVMSDefault::DoDataExchange(CDataExchange* pDX)
{
	CControllableDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTEVMSDefault)
	DDX_Control(pDX, IDC_EDIT_PAGETYPE_DEF, m_PageType);
	DDX_Control(pDX, IDC_PAGE_APPLY_DEF, m_PageApply);
	DDX_Control(pDX, IDC_FLASHING_LABEL, m_FlashingLabel);
	DDX_Control(pDX, IDC_STATIC_LINE1, m_StaticLine1);
	DDX_Control(pDX, IDC_STATIC_LINE2, m_StaticLine2);
	DDX_Control(pDX, IDC_STATIC_LINE3, m_StaticLine3);
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_StaticProposed);
	DDX_Control(pDX, IDC_STATIC_ICON, m_StaticIcon);
	DDX_Control(pDX, IDC_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_LIST_PICLIB, m_ListPiclib);
	DDX_Control(pDX, IDC_EDIT3, m_Edit3);
	DDX_Control(pDX, IDC_EDIT2, m_Edit2);
	DDX_Control(pDX, IDC_EDIT1, m_Edit1);
	DDX_Control(pDX, IDC_CUR_LINE3, m_CurLine3);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_CUR_FLASHING, m_cur_flashing);
	DDX_Text(pDX, IDC_EDIT1, m_sEdit1);
	DDV_MaxChars(pDX, m_sEdit1, 11);
	DDX_Text(pDX, IDC_EDIT2, m_sEdit2);
	DDV_MaxChars(pDX, m_sEdit2, 11);
	DDX_Text(pDX, IDC_EDIT3, m_sEdit3);
	DDV_MaxChars(pDX, m_sEdit3, 11);
	DDX_Check(pDX, IDC_CHK_PAGETYPE_DEF, m_bPageType);// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTEVMSDefault, CControllableDialog)
	//{{AFX_MSG_MAP(CSTEVMSDefault)
	ON_BN_CLICKED(IDC_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_CONFIRM, OnConfirm)
	ON_WM_VSCROLL()
	ON_BN_CLICKED(IDC_PAGE_APPLY_DEF, OnPageApply)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_CHK_PAGETYPE_DEF, OnChkPagetype)// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTEVMSDefault message handlers
BOOL CSTEVMSDefault::OnInitDialog() 
{
	CDialog::OnInitDialog();

	// TODO: Add extra initialization here
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();

	aSTPicEVMSData.Copy(pParentWnd->aSTPicEVMSData);

	m_ListPiclib.SetImageList(&pParentWnd->m_ImageList_STEVMS, LVSIL_SMALL);
	m_ListPiclib.SetGridLines(TRUE);
	m_ListPiclib.SetHeadings(_T("Icon & Description, 350"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclib.GetItemCount() > 0) {
		m_ListPiclib.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
	}

	//disable OP
	m_Modify.EnableWindow(FALSE);
	//disable input area
	SetInputAreaEnable(FALSE);
	
	CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_DEF);
	pSpin->SetRange(1, 10);
	pSpin->SetPos(m_iPage);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CSTEVMSDefault::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("EquipSingleSelection") == 0)
	{
		
		ShowCurrentStatus(GetCurrentStatus(sCommand));
		m_Modify.EnableWindow(TRUE);
		return;
	}

	if(sType.Compare("EquipMultiSelections") == 0)
	{
		HideCurrentStatus();
		m_Modify.EnableWindow(TRUE);
		return;	
	}

	if(sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus();
		m_Modify.EnableWindow(FALSE);
		return;	
	}
}





void CSTEVMSDefault::HideCurrentStatus()
{	
	m_CurIcon.SetWindowText("");
	m_cur_flashing.SetWindowText("");

	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");
	m_CurLine3.SetWindowText("");


	UpdateData(FALSE);	
}


void CSTEVMSDefault::SetInputAreaEnable(BOOL bKey)
{
	m_StaticProposed.EnableWindow(bKey);
	m_StaticIcon.EnableWindow(bKey);
	m_ListPiclib.EnableWindow(bKey);
	m_StaticLine1.EnableWindow(bKey);
	m_StaticLine2.EnableWindow(bKey);
	m_StaticLine3.EnableWindow(bKey);
	m_Edit1.EnableWindow(bKey);	
	m_Edit2.EnableWindow(bKey);
	m_Edit3.EnableWindow(bKey);
	m_FlashingLabel.EnableWindow(bKey);		
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING_DEF))->EnableWindow(bKey);
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING_DEF))->SetCurSel(0);		
	
	m_Confirm.EnableWindow(bKey);
	m_Cancel.EnableWindow(bKey);
	m_Clear.EnableWindow(bKey);
   
	m_Modify.EnableWindow(bKey); 
	m_PageApply.EnableWindow(bKey); 

	((CButton*) GetDlgItem(IDC_CHK_PAGETYPE_DEF))->EnableWindow(bKey);
	((CButton*) GetDlgItem(IDC_EDIT_PAGETYPE_DEF))->EnableWindow(bKey);


}


void  CSTEVMSDefault::DrawImgList()
{
	CString sTmp;
	int iImageNumber = aSTPicEVMSData.GetSize();
    
	// hold the window update to avoid flicking
	m_ListPiclib.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclib.GetItemCount() != 0)
		m_ListPiclib.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		sTmp = aSTPicEVMSData[i].sDescription + " - "  + aSTPicEVMSData[i].sDimension;
		m_ListPiclib.InsertItem(i, sTmp, i);
	}

	//show the new thumbnails
	m_ListPiclib.SetRedraw(TRUE); 
}


void CSTEVMSDefault::OnClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");
}


void CSTEVMSDefault::OnModify() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", "");
		
	SetInputAreaEnable(TRUE);
	CopyDataToInputArea();
	ShowMixedPage();
}


BOOL CSTEVMSDefault::CollectNewInput() 
{
    CString sMsg;
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, str;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    
    stCurLibStatus.lSeq_No = 0;

  	
	if (m_bPageType == 1)  {

		if(aSTPicEVMSData[m_ListPiclib.GetSelectionMark()].sDimension != PIC_DIMENSION_EVMS_G)
		{		
		   sMsg = PIC_DIMENSION_EVMS_G;
		   sMsg = "The picture dimension in the graphic only page should be " + sMsg + " !";
	       AfxMessageBox(sMsg);
		   return false;
		}
		

		stCurLibStatus.sPage_Flag = "G"; 
		sTmp.Format("%d", aSTPicEVMSData[m_ListPiclib.GetSelectionMark()].rID);
		stCurLibStatus.sGraphicCode = sTmp ;
		stCurLibStatus.iFlashMode = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING_DEF))->GetCurSel();
		
		stCurLibStatus.sLine1 = "";
		stCurLibStatus.sLine2 = "";
		stCurLibStatus.sLine3 = "";
	}
	
	if(m_bPageType ==2){
	
		stCurLibStatus.sGraphicCode = "" ;
		stCurLibStatus.sPage_Flag = "T"; 
        stCurLibStatus.iFlashMode = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING_DEF))->GetCurSel();
			///////Line1 
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	str = sTmp;
	str.TrimLeft();

	if (sTmp.GetLength() > MESSAGE_LENGTH_EVMS3) {
		MsgTooLong(MESSAGE_LENGTH_EVMS1);
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1 = sTmp;

    /////////// Line2
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_EVMS3) {
		MsgTooLong(MESSAGE_LENGTH_EVMS2);
		m_Edit2.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2 = sTmp;



	////////// Line 3
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_EVMS3) {
		MsgTooLong(MESSAGE_LENGTH_EVMS3);
		m_Edit3.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine3 = sTmp;
		
	}

   
	if(m_bPageType ==0){
	
		if(aSTPicEVMSData[m_ListPiclib.GetSelectionMark()].sDimension != PIC_DIMENSION_EVMS_C)
		{		
		   sMsg = PIC_DIMENSION_EVMS_C;
		   sMsg = "The picture dimension in mixed page should be " + sMsg + " !";
	       AfxMessageBox(sMsg);
		   return false;
		}
		
		stCurLibStatus.sPage_Flag = "C"; 
		sTmp.Format("%d", aSTPicEVMSData[m_ListPiclib.GetSelectionMark()].rID);
		stCurLibStatus.sGraphicCode = sTmp ;
	
        stCurLibStatus.iFlashMode = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING_DEF))->GetCurSel();
			///////Line1 
		m_Edit1.GetWindowText(sTmp);
		sTmp.TrimRight();
		str = sTmp;
		str.TrimLeft();

		if (sTmp.GetLength() > MESSAGE_LENGTH_EVMS1) {
			MsgTooLong(MESSAGE_LENGTH_EVMS1);
			m_Edit1.SetFocus(); 
			return FALSE;
		}
		stCurLibStatus.sLine1 = sTmp;

		/////////// Line2
		m_Edit2.GetWindowText(sTmp);
		sTmp.TrimRight();
		if (sTmp.GetLength() > MESSAGE_LENGTH_EVMS2) {
			MsgTooLong(MESSAGE_LENGTH_EVMS2);
			m_Edit2.SetFocus(); 
			return FALSE;
		}
		stCurLibStatus.sLine2 = sTmp;



	////////// Line 3
		m_Edit3.GetWindowText(sTmp);
		sTmp.TrimRight();
		if (sTmp.GetLength() > MESSAGE_LENGTH_EVMS3) {
			MsgTooLong(MESSAGE_LENGTH_EVMS3);
			m_Edit3.SetFocus(); 
			return FALSE;
		}
		stCurLibStatus.sLine3 = sTmp;
		
		}
	

	return TRUE;
}


void CSTEVMSDefault::MsgTooLong(int len)
{
	CString str = "";
	str.Format("%d", len);
	str = "The maximal message length is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "VMS Default Message Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}


CString CSTEVMSDefault::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";
	int i, iSize = aSTPicEVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aSTPicEVMSData[i].rID) {
			sResult = aSTPicEVMSData[i].sPath; 
			break;
		}
	}
	return sResult;
}


void CSTEVMSDefault::CopyDataToInputArea()
{
	CString str;
	
	m_cur_flashing.GetWindowText(str);


	((CComboBox *)GetDlgItem(IDC_COMB_FLASHING_DEF))->SelectString(0, str);


	int i, iSize = aSTPicEVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aSTPicEVMSData[i].rID == rCurGraphicCode) {
			if (m_ListPiclib.GetItemCount() > 0) {
				m_ListPiclib.EnsureVisible(i, TRUE);
				m_ListPiclib.SetSelectionMark(i);
				m_ListPiclib.SetItemState(i, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
			}
			break;
		}
	}
			
	m_CurLine1.GetWindowText(str);
	m_Edit1.SetWindowText(str);
	m_CurLine2.GetWindowText(str);
	m_Edit2.SetWindowText(str);
	m_CurLine3.GetWindowText(str);
	m_Edit3.SetWindowText(str);

}


void CSTEVMSDefault::OnConfirm() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	
	SetCurrentLib();
	
    stCurVMS =  stCurLibVMS.sPage_Flag + "," + stCurLibVMS.sPage_Msg + "," +  stCurLibVMS.sFlash_Mode;

	int i =stCurVMS.GetLength(); 

	pParentWnd->DoAction("Edit", stCurVMS); 
	OnCancel();
		
}


void CSTEVMSDefault::OnCancel() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	OnClear();
	m_Modify.EnableWindow(TRUE);
	SetInputAreaEnable(FALSE);		
}


void CSTEVMSDefault::OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar) 
{
    if (nSBCode == SB_ENDSCROLL) {
        return; // Reject spurious messages
    }
    // Process scroll messages from IDC_SPIN1 only
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN_DEF) {
        CString strValue;
        strValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
                                       ->SetWindowText(strValue);
		if (aCurStatus.GetSize() >= nPos) {
			m_iPage = nPos;
		   stCurLibStatus = aCurStatus.ElementAt(m_iPage-1);
		   ShowCurrentStatus(stCurLibStatus);
		}
		
                  

    }
}

void CSTEVMSDefault::OnPageApply() 
{
	// TODO: Add your control notification handler code here
	
	
	if ( CollectNewInput()){
	    aCurStatus.SetAt( m_iPage-1, stCurLibStatus);
		ShowCurrentStatus(stCurLibStatus); 

	}
	else
     AfxMessageBox(_T("Data input failed !"));

}


void CSTEVMSDefault::SetCurrentLib()
{ 
	 CString sPage_Flag ="";
     CString sPage_Msg = "";
     CString sFlash_Mode ="" ;
     CString str; 
	int i;
	int nSize = aCurStatus.GetSize(); 
   
	if (nSize < 1) {
		AfxMessageBox(" No data in current VMS");
		return;
	}

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	

	stCurLibVMS.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibVMS.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibVMS.lInhibition = aCurStatus.ElementAt(0).lInhibition;
    stCurLibVMS.lSeq_No = 0;
   

	//////// First Page 
	if ( aCurStatus.ElementAt(0).sPage_Flag == "G") {
		
		sPage_Flag = aCurStatus.ElementAt(0).sPage_Flag;
		sPage_Msg = aCurStatus.ElementAt(0).sGraphicCode ;

		str.Format("%d",aCurStatus.ElementAt(0).iFlashMode);
        sFlash_Mode = str ;
	
		
	}else if(aCurStatus.ElementAt(0).sPage_Flag == "T") {

	    sPage_Flag = aCurStatus.ElementAt(0).sPage_Flag;
		sPage_Msg = aCurStatus.ElementAt(0).sLine1 + "|" 
				        + aCurStatus.ElementAt(0).sLine2 + "|"
						+ aCurStatus.ElementAt(0).sLine3 ;

		str.Format("%d",aCurStatus.ElementAt(0).iFlashMode);
        sFlash_Mode = str ;
    }else if(aCurStatus.ElementAt(0).sPage_Flag == "C") {

	    sPage_Flag = aCurStatus.ElementAt(0).sPage_Flag;
		sPage_Msg =  aCurStatus.ElementAt(0).sGraphicCode + "|"
			         + aCurStatus.ElementAt(0).sLine1 + "|" 
				        + aCurStatus.ElementAt(0).sLine2 + "|"
						+ aCurStatus.ElementAt(0).sLine3 ;

		str.Format("%d",aCurStatus.ElementAt(0).iFlashMode);
        sFlash_Mode = str ;
    }
	else{
		
/*		sPage_Flag = "";
		sPage_Msg = "" ;
        sFlash_Mode = "" ;
		*/
	}

	


    for (i =1; i < nSize; i++) {
        
		if ( aCurStatus.ElementAt(i).sPage_Flag == "G") {
		
		sPage_Flag = sPage_Flag + "/" + aCurStatus.ElementAt(i).sPage_Flag;
		sPage_Msg = sPage_Msg + "/" + aCurStatus.ElementAt(i).sGraphicCode ;
		str.Format("%d",aCurStatus.ElementAt(i).iFlashMode);
        sFlash_Mode = sFlash_Mode + "/" + str ;
	
		
		}else if(aCurStatus.ElementAt(i).sPage_Flag == "T") {

	    sPage_Flag = sPage_Flag + "/" + aCurStatus.ElementAt(i).sPage_Flag;
		sPage_Msg = sPage_Msg + "/" + aCurStatus.ElementAt(i).sLine1 + "|" 
				        + aCurStatus.ElementAt(i).sLine2 + "|"
						+ aCurStatus.ElementAt(i).sLine3;

		str.Format("%d",aCurStatus.ElementAt(i).iFlashMode);
        sFlash_Mode = sFlash_Mode + "/" + str  ;
		}else if(aCurStatus.ElementAt(i).sPage_Flag == "C") {

	    sPage_Flag = sPage_Flag + "/" + aCurStatus.ElementAt(i).sPage_Flag;
		sPage_Msg = sPage_Msg + "/" +  aCurStatus.ElementAt(i).sGraphicCode + "|" + 
			             aCurStatus.ElementAt(i).sLine1 + "|" 
				        + aCurStatus.ElementAt(i).sLine2 + "|"
						+ aCurStatus.ElementAt(i).sLine3;

		str.Format("%d",aCurStatus.ElementAt(i).iFlashMode);
        sFlash_Mode = sFlash_Mode + "/" + str  ;
		}
		else{
		
/*		sPage_Flag = sPage_Flag + "/";
		sPage_Msg = sPage_Msg + "/" ;
        sFlash_Mode = sFlash_Mode + "/" ;
		*/
		}

	}
     
	   stCurLibVMS.sPage_Flag = sPage_Flag;
       stCurLibVMS.sPage_Msg = sPage_Msg;
       stCurLibVMS.sFlash_Mode = sFlash_Mode ;
}

void CSTEVMSDefault::GetCurrentPage(CString stVMS) 
{
	try
	{
		int i, iPos;
		CString sPage_flag,sFlash_mode,sPage_msg;
		CString sMsg;
		
		iPos = stVMS.Find(',');
		if(iPos != -1) {
			sPage_flag = stVMS.Left(iPos); 
			stVMS.Delete(0,iPos+1);
		}
		
		iPos = stVMS.Find(',');
		if(iPos != -1) {
			sPage_msg = stVMS.Left(iPos); 
			stVMS.Delete(0,iPos+1);
			sFlash_mode = stVMS;
		}
		
		CStringArray aPage_Flag,aFlash_mode,aPage_msg;
		CStringArray aMsg;
		CGlobeVar::ST_T_EVMS_PAGE page;
		
		StringUtil::Split(sPage_flag,'/',aPage_Flag, false);
		StringUtil::Split(sFlash_mode,'/',aFlash_mode, false);
		StringUtil::Split(sPage_msg,'/',aPage_msg, false);
		
		if (aPage_Flag.GetSize() != aFlash_mode.GetSize() || aPage_Flag.GetSize() != aPage_msg.GetSize())
		{
			log.WarningFormat(
				"CSTEVMSDefault::GetCurrentPage",
				"Inconsistent token size. PageFlag - [%s] FlashMode - [%s] PageMsg - [%s]",
				sPage_flag,
				sFlash_mode,
				sPage_msg);
			return;
		}
		
		ClearCurStatus();
		
		for (i=0; i< aPage_Flag.GetSize(); i++) {
			if (aPage_Flag.ElementAt(i) == "G") {
				
				page.sPage_Flag = "G";
				
				page.sLine1 ="";
				page.sLine2 ="";
				page.sLine3 ="";
				
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
				
				page.sGraphicCode = aMsg.ElementAt(0);
				
			} else if(aPage_Flag.ElementAt(i) == "T") {
				page.sPage_Flag = "T";
				page.sGraphicCode = "";
				
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
				
				int iSize = aMsg.GetSize();
				int j;
				for( j = iSize; j <4;  j++)  aMsg.Add("");
				
				page.sLine1 =aMsg.ElementAt(0);
				page.sLine2 =aMsg.ElementAt(1);
				page.sLine3 =aMsg.ElementAt(2);
			} else if(aPage_Flag.ElementAt(i) == "C") {
				page.sPage_Flag = "C";
				
				
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				StringUtil::Split(aPage_msg.ElementAt(i),'|',aMsg, false);
				
				page.sGraphicCode = aMsg.ElementAt(0);         
				page.sLine1 =aMsg.ElementAt(1);
				page.sLine2 =aMsg.ElementAt(2);
				page.sLine3 =aMsg.ElementAt(3);
			} else {
				page.sPage_Flag = "";
				page.sLine1 ="";
				page.sLine2 ="";
				page.sLine3 ="";
				page.iFlashMode = atoi(aFlash_mode.ElementAt(i));
				page.sGraphicCode = "";
			}
			
			aCurStatus.SetAt(i,page);
		}
	}
	catch (...)
	{
		log.InsertExceptionError("CSTEVMSDefault::GetCurrentPage()", "Exception occurs.");
		ShowErrorDialog("Failed retrieving equipment current message.");
	}
}

void CSTEVMSDefault::ShowErrorDialog(CString sItemText)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
	Dlg.m_sTitle = "Equipment Control";
	Dlg.DoModal();
}

CGlobeVar::ST_T_EVMS_PAGE CSTEVMSDefault::GetCurrentStatus(CString stVMS)  
{	
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	
	stCurVMS = stVMS ;
	
	GetCurrentPage(stCurVMS); 

    if(aCurStatus.GetSize() > 0) {
	   stCurLibStatus = aCurStatus.ElementAt(0);
       m_iPage =1 ;
	   	
	   CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_DEF);
		
		pSpin->SetPos(m_iPage);

	   }
     else
       	AfxMessageBox("No message data !");
	return stCurLibStatus;
}


void CSTEVMSDefault::ShowCurrentStatus(CGlobeVar::ST_T_EVMS_PAGE stPage) 
{	
	CString sNoYes;
	

	if ((stPage.iFlashMode >= 0) && (stPage.iFlashMode <2)) {
		// ok
	}
	else {

		AfxMessageBox(_T("Value of Flashing Mode is out of range !"));
		stPage.iFlashMode = 0;
	}
	
	m_cur_flashing.SetWindowText(sFlashingDesc[stPage.iFlashMode]);
	
	m_CurIcon.SetWindowText(GetPctgmName(atoi(stPage.sGraphicCode)));
		
	m_CurLine1.SetWindowText(stPage.sLine1);
	m_CurLine2.SetWindowText(stPage.sLine2);
	m_CurLine3.SetWindowText(stPage.sLine3);


	rCurGraphicCode = atoi(stPage.sGraphicCode);


}



void CSTEVMSDefault::ClearCurStatus() 
{	
	int i;
	
	aCurStatus.RemoveAll();

	stCurLibStatus = stBlankLibStatus;


	for (i =0 ; i< EVMS_MAX_PAGE; i++)  {
		aCurStatus.Add(stCurLibStatus); 
    }

	ShowCurrentStatus(stCurLibStatus);

}


void CSTEVMSDefault::ShowGraphicPage()
{
   m_PageType.SetWindowText("Graphic");
   m_ListPiclib.EnableWindow(true);
   m_Edit1.EnableWindow(false);
   m_Edit2.EnableWindow(false);
   m_Edit3.EnableWindow(false);
}


void CSTEVMSDefault::ShowTextPage()
{
   m_PageType.SetWindowText("Text") ;
   m_ListPiclib.EnableWindow(false);
   m_Edit1.EnableWindow(true);
   m_Edit2.EnableWindow(true);
   m_Edit3.EnableWindow(true);
}

void CSTEVMSDefault::ShowMixedPage()
{
   m_PageType.SetWindowText("Mixed") ;
   m_ListPiclib.EnableWindow(true);
   m_Edit1.EnableWindow(true);
   m_Edit2.EnableWindow(true);
   m_Edit3.EnableWindow(true);
}

void CSTEVMSDefault::OnChkPagetype() 
{
	// TODO: Add your control notification handler code here
	if (m_bPageType == 0) {
        
		ShowGraphicPage();
    }
    
	if (m_bPageType == 1) {
        
		ShowTextPage();
	}

	if (m_bPageType == 2) {
       ShowMixedPage();
	}

	UpdateData(TRUE);

}


