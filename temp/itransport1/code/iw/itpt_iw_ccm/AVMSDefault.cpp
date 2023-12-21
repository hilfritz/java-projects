// AVMSDefault.cpp : implementation file
/*------------------------------WangDa created for WVT version-----------------------------*/

#include "stdafx.h"
#include "iw.h"
#include "AVMSDefault.h"
#include "StringUtil.h"

#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CAVMSDefault dialog


CAVMSDefault::CAVMSDefault(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CAVMSDefault::IDD, pParent)
{
	//{{AFX_DATA_INIT(CAVMSDefault)
	m_iPage = 1;
	m_sEdit1 = _T("");
	m_sEdit2 = _T("");
	m_sEdit3 = _T("");
	m_bPageType = FALSE;// NOTE: the ClassWizard will add member initialization here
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


void CAVMSDefault::DoDataExchange(CDataExchange* pDX)
{
	CControllableDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAVMSDefault)
	DDX_Control(pDX, IDC_EDIT_PAGETYPE, m_PageType);
	DDX_Control(pDX, IDC_PAGE_APPLY, m_PageApply);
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
	DDX_Check(pDX, IDC_CHK_PAGETYPE, m_bPageType);// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CAVMSDefault, CControllableDialog)
	//{{AFX_MSG_MAP(CAVMSDefault)
	ON_BN_CLICKED(IDC_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_CONFIRM, OnConfirm)
	ON_WM_VSCROLL()
	ON_BN_CLICKED(IDC_PAGE_APPLY, OnPageApply)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_CHK_PAGETYPE, OnChkPagetype)// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CAVMSDefault message handlers
BOOL CAVMSDefault::OnInitDialog() 
{
	CDialog::OnInitDialog();

	// TODO: Add extra initialization here
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();

	aSTPicSVMSData.Copy(pParentWnd->aSTPicSVMSData);

	m_ListPiclib.SetImageList(&pParentWnd->m_ImageList_STSVMS, LVSIL_SMALL);
	m_ListPiclib.SetGridLines(TRUE);
	m_ListPiclib.SetHeadings(_T("Icon & Description, 230"));
	DrawImgList();

	// select 1st picture in pictogram List
	if (m_ListPiclib.GetItemCount() > 0) {
		m_ListPiclib.SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED); 
	}

	//disable OP
	m_Modify.EnableWindow(FALSE);
	//disable input area
	SetInputAreaEnable(FALSE);
	
	CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
	pSpin->SetRange(1, 10);
	pSpin->SetPos(m_iPage);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CAVMSDefault::DoAction(CString sType, CString sCommand)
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





void CAVMSDefault::HideCurrentStatus()
{	
	m_CurIcon.SetWindowText("");
	m_cur_flashing.SetWindowText("");

	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");
	m_CurLine3.SetWindowText("");


	UpdateData(FALSE);	
}


void CAVMSDefault::SetInputAreaEnable(BOOL bKey)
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
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->EnableWindow(bKey);
	((CComboBox*) GetDlgItem(IDC_COMB_FLASHING))->SetCurSel(0);		
	
	m_Confirm.EnableWindow(bKey);
	m_Cancel.EnableWindow(bKey);
	m_Clear.EnableWindow(bKey);
   
	m_Modify.EnableWindow(bKey); 
	m_PageApply.EnableWindow(bKey); 

	((CButton*) GetDlgItem(IDC_CHK_PAGETYPE))->EnableWindow(bKey);
	((CButton*) GetDlgItem(IDC_EDIT_PAGETYPE))->EnableWindow(bKey);


}


void  CAVMSDefault::DrawImgList()
{
	int iImageNumber = aSTPicSVMSData.GetSize();

	// hold the window update to avoid flicking
	m_ListPiclib.SetRedraw(FALSE);

	// remove all items from list view
	if(m_ListPiclib.GetItemCount() != 0)
		m_ListPiclib.DeleteAllItems();

	for (int i = 0; i < iImageNumber; i++) {
		m_ListPiclib.InsertItem(i, aSTPicSVMSData[i].sDescription + "-" + aSTPicSVMSData[i].sDimension  , i);
	}

	//show the new thumbnails
	m_ListPiclib.SetRedraw(TRUE); 
}


void CAVMSDefault::OnClear() 
{
	m_Edit1.SetWindowText("");	
	m_Edit2.SetWindowText("");
	m_Edit3.SetWindowText("");


}


void CAVMSDefault::OnModify() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Lock", "");
		
	SetInputAreaEnable(TRUE);
	CopyDataToInputArea();
	ShowGraphicPage();
}


BOOL CAVMSDefault::CollectNewInput() 
{
    CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, str;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    
    stCurLibStatus.lSeq_No = 0;

  	
	if (!m_bPageType)  {
		stCurLibStatus.sPage_Flag = "G"; 
		sTmp.Format("%d", aSTPicSVMSData[m_ListPiclib.GetSelectionMark()].rID);
		stCurLibStatus.sGraphicCode = sTmp ;
		stCurLibStatus.iFlashMode = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->GetCurSel();
		
		stCurLibStatus.sLine1 = "";
		stCurLibStatus.sLine2 = "";
		stCurLibStatus.sLine3 = "";
	}
	else{
		

            
			stCurLibStatus.sGraphicCode = "" ;
			stCurLibStatus.sPage_Flag = "T"; 
            stCurLibStatus.iFlashMode = ((CComboBox*)GetDlgItem(IDC_COMB_FLASHING))->GetCurSel();
			///////Line1 
	m_Edit1.GetWindowText(sTmp);
	sTmp.TrimRight();
	str = sTmp;
	str.TrimLeft();

	if (sTmp.GetLength() > MESSAGE_LENGTH_SVMS) {
		MsgTooLong();
		m_Edit1.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine1 = sTmp;

    /////////// Line2
	m_Edit2.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_SVMS) {
		MsgTooLong();
		m_Edit2.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine2 = sTmp;



	////////// Line 3
	m_Edit3.GetWindowText(sTmp);
	sTmp.TrimRight();
	if (sTmp.GetLength() > MESSAGE_LENGTH_SVMS) {
		MsgTooLong();
		m_Edit3.SetFocus(); 
		return FALSE;
	}
    stCurLibStatus.sLine3 = sTmp;
		
		

	}

	return TRUE;
}


void CAVMSDefault::MsgTooLong()
{
	CString str = "";
	str.Format("%d", MESSAGE_LENGTH_SVMS);
	str = "The maximal message length is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "VMS Default Message Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}


CString CAVMSDefault::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";
	int i, iSize = aSTPicSVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aSTPicSVMSData[i].rID) {
			sResult = aSTPicSVMSData[i].sPath; 
			break;
		}
	}
	return sResult;
}


void CAVMSDefault::CopyDataToInputArea()
{
	CString str;
	
	m_cur_flashing.GetWindowText(str);


	((CComboBox *)GetDlgItem(IDC_COMB_FLASHING))->SelectString(0, str);


	int i, iSize = aSTPicSVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aSTPicSVMSData[i].rID == rCurGraphicCode) {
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


void CAVMSDefault::OnConfirm() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	
	SetCurrentLib();
	
    stCurVMS =  stCurLibVMS.sPage_Flag + "," + stCurLibVMS.sPage_Msg + "," +  stCurLibVMS.sFlash_Mode;

	int i =stCurVMS.GetLength(); 

	pParentWnd->DoAction("Edit", stCurVMS); 
	OnCancel();
		
}


void CAVMSDefault::OnCancel() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	OnClear();
	m_Modify.EnableWindow(TRUE);
	SetInputAreaEnable(FALSE);		
}


void CAVMSDefault::OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar) 
{
    if (nSBCode == SB_ENDSCROLL) {
        return; // Reject spurious messages
    }
    // Process scroll messages from IDC_SPIN1 only
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN) {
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

void CAVMSDefault::OnPageApply() 
{
	// TODO: Add your control notification handler code here
	
	
	if ( CollectNewInput()){
	    aCurStatus.SetAt( m_iPage-1, stCurLibStatus);
		ShowCurrentStatus(stCurLibStatus); 

	}
	else
     AfxMessageBox(_T("Data input failed !"));

}


void CAVMSDefault::SetCurrentLib()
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
		}
		else{
		
	/*	sPage_Flag = sPage_Flag + "/";
		sPage_Msg = sPage_Msg + "/" ;
        sFlash_Mode = sFlash_Mode + "/" ;
		*/
		}

	}
     
	   stCurLibVMS.sPage_Flag = sPage_Flag;
       stCurLibVMS.sPage_Msg = sPage_Msg;
       stCurLibVMS.sFlash_Mode = sFlash_Mode ;
}

void CAVMSDefault::GetCurrentPage(CString stVMS) 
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
		CGlobeVar::ST_T_SVMS_PAGE page;
		
		StringUtil::Split(sPage_flag,'/',aPage_Flag, false);
		StringUtil::Split(sFlash_mode,'/',aFlash_mode, false);
		StringUtil::Split(sPage_msg,'/',aPage_msg, false);
		
		if (aPage_Flag.GetSize() != aFlash_mode.GetSize() || aPage_Flag.GetSize() != aPage_msg.GetSize())
		{
			log.WarningFormat(
				"CAVMSDefault::GetCurrentPage",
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
				
			}
			else if(aPage_Flag.ElementAt(i) == "T") {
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
			}
			else {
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
		log.InsertExceptionError("CAVMSDefault::GetCurrentPage()", "Exception occurs.");
		ShowErrorDialog("Failed retrieving equipment current message.");
	}
}

void CAVMSDefault::ShowErrorDialog(CString sItemText)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = "Equipment list <Type: " + sItemText + "> load failed ! ";
	Dlg.m_sTitle = "Equipment Control";
	Dlg.DoModal();
}

CGlobeVar::ST_T_SVMS_PAGE CAVMSDefault::GetCurrentStatus(CString stVMS)  
{	
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	
	stCurVMS = stVMS ;
	
	GetCurrentPage(stCurVMS); 

    if(aCurStatus.GetSize() > 0) {
	   stCurLibStatus = aCurStatus.ElementAt(0);
       m_iPage =1 ;
	   	
	   CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
		
		pSpin->SetPos(m_iPage);

	   }
     else
       	AfxMessageBox("No message data !");
	return stCurLibStatus;
}


void CAVMSDefault::ShowCurrentStatus(CGlobeVar::ST_T_SVMS_PAGE stPage) 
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



void CAVMSDefault::ClearCurStatus() 
{	
	int i;
	
	aCurStatus.RemoveAll();

	stCurLibStatus = stBlankLibStatus;


	for (i =0 ; i< SVMS_MAX_PAGE; i++)  {
		aCurStatus.Add(stCurLibStatus); 
    }

	ShowCurrentStatus(stCurLibStatus);

}


void CAVMSDefault::ShowGraphicPage()
{
   m_PageType.SetWindowText("Graphic");
   m_ListPiclib.EnableWindow(true);
   m_Edit1.EnableWindow(false);
   m_Edit2.EnableWindow(false);
   m_Edit3.EnableWindow(false);
}


void CAVMSDefault::ShowTextPage()
{
   m_PageType.SetWindowText("Text") ;
   m_ListPiclib.EnableWindow(false);
   m_Edit1.EnableWindow(true);
   m_Edit2.EnableWindow(true);
   m_Edit3.EnableWindow(true);
}

void CAVMSDefault::OnChkPagetype() 
{
	// TODO: Add your control notification handler code here
	if (m_bPageType) {
        
		ShowGraphicPage();
    }
    else{
        
		ShowTextPage();
	}

	UpdateData(TRUE);

}