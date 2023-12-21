// STColorVMSDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "STColorVMSDefaultDlg.h"
#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSDefaultDlg dialog

CONST long ST_COLOR_AVMS_THREE_LINES_TEMPLATE = 11001;
CONST long ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE = 11002;
CONST long ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE = 11003;
CONST long ST_COLOR_EVMS_THREE_LINES_TEMPLATE = 11004;
CONST long ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE = 11005;

CONST CString ST_COLOR_BLANK_TEXT = "^^``^``";

CSTColorVMSDefaultDlg::CSTColorVMSDefaultDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CSTColorVMSDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTColorVMSDefaultDlg)
	//}}AFX_DATA_INIT

	m_iPage = 1;
	m_iPageModify = 1;
	m_EquipType = "";
	m_mode = 1;

	m_AVMSDefaultColor = "white";
	m_EVMSDefaultColor = "white";
	
	stBlankDefStatus.Eqt_Id = "";
	stBlankDefStatus.Status = "";
	stBlankDefStatus.Type = "";
	stBlankDefStatus.iBrightness = 0;
	stBlankDefStatus.sPage_Flag = "";
	stBlankDefStatus.sPage_Msg = "";
	stBlankDefStatus.sFlash_Mode = "";
	stBlankDefStatus.iTemplateId = -1;
    stBlankDefStatus.sLine1 = "";
    stBlankDefStatus.sLine2 = "";
    stBlankDefStatus.sLine3 = "";
	stBlankDefStatus.sLineColor1 = "";
	stBlankDefStatus.sLineColor2 = "";
	stBlankDefStatus.sLineColor3 = "";
	stBlankDefStatus.iPicCode = 0;
}


void CSTColorVMSDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTColorVMSDefaultDlg)
	DDX_Control(pDX, IDC_VMS_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_VMS_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_VMS_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_SPIN_ST_VMS, m_spin);
	DDX_Control(pDX, IDC_VMS_PAGETYPE_COMBO, m_pageType);
	DDX_Control(pDX, IDC_VMS_FLASHING_COMBO, m_proposedFlash);
	DDX_Control(pDX, IDC_VMS_FLASHING_EDIT, m_currFlash);
	DDX_Control(pDX, IDC_APPLY_PAGE_BUTTON, m_ApplyPage);
	DDX_Control(pDX, IDC_VMS_CUR_VMS, m_currVmsCtrl);
	DDX_Control(pDX, IDC_VMS_PROP_VMS, m_propVmsCtrl);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTColorVMSDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CSTColorVMSDefaultDlg)
	ON_BN_CLICKED(IDC_VMS_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_VMS_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_VMS_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_VMS_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_APPLY_PAGE_BUTTON, OnPageApply)
	ON_CBN_SELCHANGE(IDC_VMS_FLASHING_COMBO, OnSelchangeFlash)
	ON_CBN_SELCHANGE(IDC_VMS_PAGETYPE_COMBO, OnSelchangePageType)
	ON_WM_VSCROLL()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSDefaultDlg message handlers

BOOL CSTColorVMSDefaultDlg::OnInitDialog()
{
	try
	{
		log.Message("CSTColorVMSDefaultDlg::OnInitDialog", "");
		
		CDialog::OnInitDialog();
		InitPalette("");
		InitFlash();

		GetDefaultVMSColor();
		EnableConfirmCancelClear(FALSE);
		ResetVMS();
		EnableConfirmCancelClear(FALSE);
		
		m_spin.SetRange(1, 10);
		m_spin.SetPos(m_iPage);
		
		return TRUE;
	}
	catch (...)
	{
		log.Error("CSTColorVMSDefaultDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CSTColorVMSDefaultDlg::DoAction(CString sType, CString sCommand)
{
	log.Trace("CSTColorVMSDefaultDlg::DoAction", sCommand);

	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	m_EquipType = pParentWnd->m_Equip_Type;

	try
	{
		SetEqtType();
		GetDefaultVMSColor();

		if (m_EquipType.CompareNoCase("ST_AVMS") == 0)
		{
			InitPalette(m_AVMSDefaultColor);
		} 
		if (m_EquipType.CompareNoCase("ST_EVMS") == 0)
		{
			InitPalette(m_EVMSDefaultColor);
		}

		if(sType.Compare("EquipSingleSelection") == 0)
		{
			ShowCurrentStatus(GetCurrentStatus(sCommand));
			m_Modify.EnableWindow(TRUE);
			EnableConfirmCancelClear(FALSE);
			return;
		}
		
		if(sType.Compare("EquipNoSelection") == 0)
		{
			if (sCommand == "selection")
				m_mode = VMSLIB_SELECTION;
			else 
				m_mode = VMSLIB_CONFIGURATION;
			
			ResetVMS();
			EnableConfirmCancelClear(FALSE);

			//HideCurrentStatus();
			m_Modify.EnableWindow(FALSE);
			return;	
		}
	}
	catch (...)
	{
		log.Error("CEMASVMSDefaultDlg::DoAction", "Error occurred");
	}
}

void CSTColorVMSDefaultDlg::SetEqtType() 
{
	if (m_EquipType.CompareNoCase("ST_AVMS")==0)
	{
		m_currVmsCtrl.setITS("ST");
		m_currVmsCtrl.setEqtType("SVMS");
		m_propVmsCtrl.setITS("ST");
		m_propVmsCtrl.setEqtType("SVMS");
	}
	else if (m_EquipType.CompareNoCase("ST_EVMS")==0)
	{
		m_currVmsCtrl.setITS("ST");
		m_currVmsCtrl.setEqtType("EVMS");
		m_propVmsCtrl.setITS("ST");
		m_propVmsCtrl.setEqtType("EVMS");
	}
}

CGlobeVar::ST_COLORVMS_PAGE CSTColorVMSDefaultDlg::GetCurrentStatus(CString stColorVMS)
{
	GetCurrentPage(stColorVMS); 
	
    if(aCurDefStatus.GetSize() > 0) {
		stCurDefStatus = aCurDefStatus.ElementAt(0);
		m_iPage =1 ;
		
		CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN_ST_VMS);
		
		pSpin->SetPos(m_iPage);
		
	   }
	else
       	AfxMessageBox("No message data !");

	return stCurDefStatus;
}

void CSTColorVMSDefaultDlg::GetCurrentPage(CString stColorVMS)
{
	int i = 0;
	int j = 0;
	CString typeContent;
	CString pageContent;
	CString flashContent;
	CStringArray fieldTokens;
	CStringArray typeTokens;
	CStringArray pageTokens;
	CStringArray flashTokens;
	CGlobeVar::ST_COLORVMS_PAGE page;
	CStringArray aMsg;

	StringUtil::Split(stColorVMS, getSTColorVMSDimDelimiter(), fieldTokens);

	//Page type tokens
	typeContent = fieldTokens.GetAt(i++);
	StringUtil::Split(typeContent, getSTTunnelPageDelimiter(), typeTokens);

	//Page content tokens
	pageContent = fieldTokens.GetAt(i++);
	StringUtil::Split(pageContent, getSTTunnelPageDelimiter(), pageTokens);

	//Page flash tokens
	flashContent = fieldTokens.GetAt(i++);
	StringUtil::Split(flashContent, getSTTunnelPageDelimiter(), flashTokens);

	try{
		if (typeTokens.GetSize() != pageTokens.GetSize() || typeTokens.GetSize() != flashTokens.GetSize())
		{
			log.WarningFormat(
				"CSTColorVMSDefaultDlg::GetCurrentPage",
				"Inconsistent token size. PageFlag - [%s] FlashMode - [%s] PageMsg - [%s]",
				typeContent,
				flashContent,
				pageContent);
			return;
		}

		ClearCurStatus(typeTokens.GetSize());

		BOOL isAVMSEquipment = m_EquipType.Find("AVMS")!=-1;

		for (j=0; j<typeTokens.GetSize(); j++) {
			page.sPage_Flag = typeTokens.ElementAt(j);
			page.sFlash_Mode = flashTokens.ElementAt(j);
			page.sPage_Msg = pageTokens.ElementAt(j);

			if (typeTokens.ElementAt(j) == "G") {
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
				} else {
					page.iTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
				}
				
				StringUtil::Split(pageTokens.ElementAt(j),vms::getSTTunnelLineDelimiter(),aMsg, false);
				
				page.iPicCode = atoi(aMsg.ElementAt(0));
				
				page.sLine1 = "";
				page.sLine2 = "";
				page.sLine3 = "";
				
				page.sLineColor1 = "";
				page.sLineColor2 = "";
				page.sLineColor3 = "";
			} else if(typeTokens.ElementAt(j) == "T") {
				StringUtil::Split(pageTokens.ElementAt(j), vms::getSTTunnelLineDelimiter(), aMsg, false);
				
				if (isAVMSEquipment)
				{
					page.iTemplateId = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;
					
					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_AVMSDefaultColor);
				} else {
					page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_TEMPLATE;
					
					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
				}
				
				page.iPicCode = -1;
			} else if(typeTokens.ElementAt(j) == "C") {
				StringUtil::Split(pageTokens.ElementAt(j), vms::getSTTunnelLineDelimiter(), aMsg, false);
				
				if (isAVMSEquipment)
				{
					log.Error("CSTColorVMSCtlDlg::GetCurrentPage", "No page flag C for ST Color AVMS");
					continue;
				}
				
				page.iPicCode = atoi(aMsg.ElementAt(0));
				page.iTemplateId = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;
				
				vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[3], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
			} else {
				log.ErrorFormat("CSTColorVMSCtlDlg::GetCurrentPage", "Wrong page flag- [%s]", typeTokens.ElementAt(i));
				continue;;
			}
			
			aCurDefStatus.SetAt(j,page);
		}
	}
	catch (...)
	{
		log.InsertExceptionError("CSTColorVMSDefaultDlg::GetCurrentPage()", "Exception occurs.");
		AfxMessageBox("Failed retrieving equipment current message.");
	}
}

void CSTColorVMSDefaultDlg::ClearCurStatus(int size)
{
	int i;
	
	aCurDefStatus.RemoveAll();
	
	stCurDefStatus = stBlankDefStatus;
	
	for (i =0 ; i< size; i++)  {
		aCurDefStatus.Add(stCurDefStatus);
    }
	
	ShowCurrentStatus(stCurDefStatus);
}

void CSTColorVMSDefaultDlg::GetDefaultVMSColor() {
	::CORBA::String_var	colorRefVMS;
	
	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	if (m_EquipType.CompareNoCase("ST_AVMS") == 0)
	{
		if (pCorbaClient->Get_ST_Default_AVMS_Color(colorRefVMS) == TRUE)
		{
			m_AVMSDefaultColor = colorRefVMS;
		} else {
			log.Error("CSTColorVMSDefaultDlg::GetDefaultVMSColor", "Failed to get default AVMS color code");

		}

		stBlankDefStatus.iTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
	} else if (m_EquipType.CompareNoCase("ST_EVMS") == 0) {
		if (pCorbaClient->Get_ST_Default_EVMS_Color(colorRefVMS) == TRUE)
		{
			m_EVMSDefaultColor = colorRefVMS;
		} else {
			log.Error("CSTColorVMSDefaultDlg::GetDefaultVMSColor", "Failed to get default EVMS color code");
		}

		stBlankDefStatus.iTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
	}
}

void CSTColorVMSDefaultDlg::InitFlash()
{
	m_proposedFlash.ResetContent();
	for (int i = 0; i < 2; ++i)
		m_proposedFlash.AddString(vms::getSTColorVMSFlashName(i));
}

void CSTColorVMSDefaultDlg::InitPalette(CString color)
{
	vms::initSTVmsPalette(m_currVmsCtrl,color);
	vms::initSTVmsPalette(m_propVmsCtrl,color);
}

void CSTColorVMSDefaultDlg::UpdateProposedFlash()
{
	if (stCurDefStatus.sFlash_Mode == "1")
		m_proposedFlash.SetCurSel(1);
	else
		m_proposedFlash.SetCurSel(0);
}

void CSTColorVMSDefaultDlg::UpdateProposedPageType()
{
	m_pageType.ResetContent();

	if (m_EquipType.CompareNoCase("ST_AVMS") == 0)
	{
		m_pageType.AddString("Text");
		m_pageType.AddString("Graphic");
		
		if (stCurDefStatus.iTemplateId == ST_COLOR_AVMS_THREE_LINES_TEMPLATE)
			m_pageType.SetCurSel(0);
		else
			m_pageType.SetCurSel(1);
	} else {
		m_pageType.AddString("Mix");
		m_pageType.AddString("Text");
		m_pageType.AddString("Graphic");
		
		if (stCurDefStatus.iTemplateId == ST_COLOR_EVMS_THREE_LINES_TEMPLATE)
			m_pageType.SetCurSel(1);
		else if (stCurDefStatus.iTemplateId == ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE)
			m_pageType.SetCurSel(2);
		else
			m_pageType.SetCurSel(0);
	}
}

void CSTColorVMSDefaultDlg::OnModify() 
{
	m_iPageModify = m_spin.GetPos();

	UpdateProposedPageType();
	UpdateProposedFlash();

	try
	{	
		CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", "");
		
		//m_currVmsCtrl.EnableWindow(FALSE);
		
		SetProposedPanel(m_currVmsCtrl.exportToString());
		
// 		if (m_mode == VMSLIB_CONFIGURATION) {
// 			m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
// 		}
// 		else if (m_mode == VMSLIB_SELECTION) {
// 			//m_propVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
// 			m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
// 		}

		EnableProposedPanel(TRUE);
		EnableConfirmCancelClear(TRUE);
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnModify", "Error occurred");
	}
}

void CSTColorVMSDefaultDlg::EnableConfirmCancelClear(BOOL bEnable)
{
	m_Confirm.EnableWindow(bEnable);
	m_Cancel.EnableWindow(bEnable);
	m_Clear.EnableWindow(bEnable);
}

void CSTColorVMSDefaultDlg::OnConfirm() 
{
	CString joiner = vms::getSTColorVMSDimDelimiter();

	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	
	SetCurrentLib();
	
    CString stCurVMSMsg =  stCurDefVMS.page_flag + joiner + stCurDefVMS.page_msg + joiner +  stCurDefVMS.flash_mode;
	
	pParentWnd->DoAction("Edit", stCurVMSMsg); 

	OnCancel();
}

void CSTColorVMSDefaultDlg::OnCancel() 
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	pParentWnd->DoAction("Unlock", ""); 

	ResetVMS();
	EnableConfirmCancelClear(FALSE);
}

void CSTColorVMSDefaultDlg::OnClear() 
{
	long templateID = stBlankDefStatus.iTemplateId;
	
	stBlankDefStatus.iTemplateId = stCurDefStatus.iTemplateId;

	CString encodeStr = vms::toString(stBlankDefStatus);
	
	if (encodeStr != "")
	{
		SetProposedPanel(encodeStr);
	}

	UpdateProposedPageType();
	m_proposedFlash.SetCurSel(0);

	stBlankDefStatus.iTemplateId = templateID;
}

void CSTColorVMSDefaultDlg::OnPageApply() 
{	
	if ( CollectNewInput()){
		if (m_iPageModify <= aCurDefStatus.GetSize())
		{
			aCurDefStatus.SetAt( m_iPageModify-1, stCurDefStatus);
		} else {
			aCurDefStatus.Add(stCurDefStatus);
		}

		ShowCurrentStatus(stCurDefStatus);
	}
	else
		ShowErrorDialog(_T("Data input failed !"));
}


void CSTColorVMSDefaultDlg::OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar) 
{
    if (nSBCode == SB_ENDSCROLL) {
        return; // Reject spurious messages
    }
    // Process scroll messages from IDC_SPIN1 only
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN_ST_VMS) {
        CString strValue;
        strValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
			->SetWindowText(strValue);
		if (aCurDefStatus.GetSize() >= nPos) {
			m_iPage = nPos;
			stCurDefStatus = aCurDefStatus.ElementAt(m_iPage-1);

			ShowCurrentStatus(stCurDefStatus);
		} else {
			stCurDefStatus = stBlankDefStatus;
			ShowCurrentStatus(stCurDefStatus);
			EnableCurrentPanel(FALSE);
		}
    }
}

BOOL CSTColorVMSDefaultDlg::CollectNewInput()
{
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();
	CString sTmp, str, sMsg;
	CString selPageType, selPageFlashing;
	
	CString proposedStr = m_propVmsCtrl.exportToString();
	
	CStringArray fieldTokens;
	StringUtil::Split(proposedStr, getTokenDelimiter(), fieldTokens);
	
	int i = 0;
	CString templateField = fieldTokens.GetAt(i++);
	CString picField = fieldTokens.GetAt(i++);
	CString colorCodeField = fieldTokens.GetAt(i++);
	CString textField = fieldTokens.GetAt(i++);
	
	CStringArray colorList;
	StringUtil::Split(colorCodeField, getLineDelimiter(), colorList);
	CStringArray textList;
	StringUtil::Split(textField, getLineDelimiter(), textList);
	
	BOOL isTemplateWithPic = ((atoi(templateField) == ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE) 
		|| (atoi(templateField) == ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE)
		||(atoi(templateField) == ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE));
	
	BOOL isNoPicSelected = ((atoi(picField) == 0) || (atoi(picField) == -1));
	
	if (isTemplateWithPic && isNoPicSelected)
	{		   
		sMsg = "Must select one picture!";
		ShowErrorDialog(sMsg);
		return false;
	}
	
	stCurDefStatus.iTemplateId = atoi(templateField);
	stCurDefStatus.iPicCode = atoi(picField);
	
	if (colorList.GetSize() == 3)
	{
		stCurDefStatus.sLineColor1 = colorList.ElementAt(0);
		stCurDefStatus.sLineColor2 = colorList.ElementAt(1);
		stCurDefStatus.sLineColor3 = colorList.ElementAt(2);
	} else {
		stCurDefStatus.sLineColor1 = "";
		stCurDefStatus.sLineColor2 = "";
		stCurDefStatus.sLineColor3 = "";
	}
	
	if (textList.GetSize() == 3)
	{
		stCurDefStatus.sLine1 = textList.ElementAt(0);
		stCurDefStatus.sLine2 = textList.ElementAt(1);
		stCurDefStatus.sLine3 = textList.ElementAt(2);
	} else {
		stCurDefStatus.sLine1 = "";
		stCurDefStatus.sLine2 = "";
		stCurDefStatus.sLine3 = "";
	}
	
	stCurDefStatus.sPage_Msg = vms::FormSTColorVMSPageMsg(proposedStr);
	
	
	m_pageType.GetLBText(m_pageType.GetCurSel(), selPageType);
	m_proposedFlash.GetLBText(m_proposedFlash.GetCurSel(), selPageFlashing);
	
	if (selPageType.CompareNoCase("Mix") == 0)
		stCurDefStatus.sPage_Flag = "C";
	else if (selPageType.CompareNoCase("Text") == 0)
		stCurDefStatus.sPage_Flag = "T";
	else
		stCurDefStatus.sPage_Flag = "G";
	
	if (selPageFlashing.CompareNoCase("No Flashing") == 0)
		stCurDefStatus.sFlash_Mode = "0";
	else
		stCurDefStatus.sFlash_Mode = "1";
	
	return TRUE;
}

void CSTColorVMSDefaultDlg::ShowErrorDialog(CString sItemText)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = sItemText;
	Dlg.m_sTitle = "VMS Default Message";
	Dlg.DoModal();
}

void CSTColorVMSDefaultDlg::SetCurrentLib()
{
	CString sPage_Flag ="";
	CString sPage_Msg = "";
	CString sFlash_Mode ="" ;
	CString str;
	CVmsDefaultDlg *pParentWnd = (CVmsDefaultDlg*)this->GetParent();

	CString joiner = vms::getSTTunnelPageDelimiter();
	
	int i;
	
	int nSize = aCurDefStatus.GetSize();
	
	if (nSize < 1) {
		AfxMessageBox(" No data in current VMS");
		return;
	}

	if ( aCurDefStatus.ElementAt(0).sPage_Flag != "G" &&
		aCurDefStatus.ElementAt(0).sPage_Flag != "T" &&
		aCurDefStatus.ElementAt(0).sPage_Flag != "C"){
		CString msg = "VMS Library Message cannot be empty!";
		ShowErrorDialog(msg);

		return;
	}

	for (i =0; i < nSize; i++) {
		BOOL isNotEmptyPage = ((aCurDefStatus.ElementAt(i).sPage_Flag == "C") 
			|| (aCurDefStatus.ElementAt(i).sPage_Flag == "T") 
			|| (aCurDefStatus.ElementAt(i).sPage_Flag == "G"));
		
		if(isNotEmptyPage) {
			CString curMsg = aCurDefStatus.ElementAt(i).sPage_Msg;
			CString curFlag = aCurDefStatus.ElementAt(i).sPage_Flag;
			CString curMode = aCurDefStatus.ElementAt(i).sFlash_Mode;
			
			CString preMsg = sPage_Msg;
			
			
			CString tstMsg = preMsg + "/" + curMsg;
			int lennnn = tstMsg.GetLength();
			
			
			if (i == 0)
			{
				sPage_Msg = aCurDefStatus.ElementAt(i).sPage_Msg;
				sPage_Flag = aCurDefStatus.ElementAt(i).sPage_Flag;
				sFlash_Mode = aCurDefStatus.ElementAt(i).sFlash_Mode;
			} else {
				sPage_Flag = sPage_Flag + joiner + aCurDefStatus.ElementAt(i).sPage_Flag;
				sPage_Msg = sPage_Msg + joiner + aCurDefStatus.ElementAt(i).sPage_Msg;
				sFlash_Mode = sFlash_Mode + joiner + aCurDefStatus.ElementAt(i).sFlash_Mode;
			}
		}
	}

	CString test1 = sPage_Msg;
	CString test2 = sPage_Flag;
	CString test3 = sFlash_Mode;
	
	
	stCurDefVMS.page_msg = sPage_Msg;
	stCurDefVMS.page_flag = sPage_Flag;
	stCurDefVMS.flash_mode = sFlash_Mode;
}

void CSTColorVMSDefaultDlg::OnSelchangeFlash()
{

}

void CSTColorVMSDefaultDlg::OnSelchangePageType()
{
	CString encodeStr = "";
	CString selType;
	long proposedTemplate;
	
	EnableProposedPanel(FALSE);
	
	m_pageType.GetLBText(m_pageType.GetCurSel(), selType);
	
	
	if (m_EquipType.CompareNoCase("ST_AVMS") == 0)
	{		
		if (selType.CompareNoCase("Text")==0)
			proposedTemplate = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;
		else
			proposedTemplate = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
	} else {
		if (selType.CompareNoCase("Mix")==0)
			proposedTemplate = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;
		else if (selType.CompareNoCase("Text")==0)
			proposedTemplate = ST_COLOR_EVMS_THREE_LINES_TEMPLATE;
		else
			proposedTemplate = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
	}
	
	CString proposedTemplateStr;
	proposedTemplateStr.Format("%ld", proposedTemplate);
	
	if (stCurDefStatus.iTemplateId == proposedTemplate)
	{
		encodeStr = m_currVmsCtrl.exportToString();
	} else {
		encodeStr = proposedTemplateStr + ST_COLOR_BLANK_TEXT;
	}
	
	SetProposedPanel(encodeStr);
	if (m_mode == VMSLIB_CONFIGURATION) {
		m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
	}
	else if (m_mode == VMSLIB_SELECTION) {
		m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
	}

	EnableProposedPanel(TRUE);
}

void CSTColorVMSDefaultDlg::ShowCurrentStatus(CGlobeVar::ST_COLORVMS_PAGE status)
{
	CString encodedStr = vms::toString(status);
	
	if (encodedStr != "") {
		SetCurrentPanel(encodedStr);
		m_currVmsCtrl.EnableWindow(TRUE);
	}
	else
		AfxMessageBox("VMS lib item's content is empty");
}

void CSTColorVMSDefaultDlg::ShowWindowTL(BOOL bShow)
{
	m_currVmsCtrl.ShowWindow(bShow);
}

void CSTColorVMSDefaultDlg::ShowWindowBL(BOOL bShow)
{
	m_propVmsCtrl.ShowWindow(bShow);
}

void CSTColorVMSDefaultDlg::ResetVMS()
{
	ShowWindowTL(TRUE);
	ShowWindowBL(TRUE);
	
	ResetCurrentVms();
	ResetProposedVms();
}

void CSTColorVMSDefaultDlg::ResetCurrentVms()
{
	CString encodeStr = vms::toString(stBlankDefStatus);
	
	if (encodeStr != "")
	{
		SetCurrentPanel(encodeStr);
	}
	
	EnableCurrentPanel(FALSE);
}

void CSTColorVMSDefaultDlg::ResetProposedVms()
{
	CString encodeStr = vms::toString(stBlankDefStatus);
	
	if (encodeStr != "")
	{
		SetProposedPanel(encodeStr);
	}
	
	EnableProposedPanel(FALSE);
}

void CSTColorVMSDefaultDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_currFlash.EnableWindow(bEnable);
	m_currVmsCtrl.EnableWindow(bEnable);
}

void CSTColorVMSDefaultDlg::EnableProposedPanel(BOOL bEnable)
{
	m_proposedFlash.EnableWindow(bEnable);
	m_propVmsCtrl.EnableWindow(bEnable);
	m_pageType.EnableWindow(bEnable);
	m_ApplyPage.EnableWindow(bEnable);
}

void CSTColorVMSDefaultDlg::SetCurrentPanel(CString encodedStr)
{
	//m_currVmsCtrl.setContentFromStringSGT(encodedStr, GetDefaultVmsPage());
	m_currVmsCtrl.setContentFromStringSGT(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_currVmsCtrl.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_currVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
	
	m_currFlash.SetWindowText(vms::getSTColorVMSFlashName(atoi(stCurDefStatus.sFlash_Mode)));
	
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
}

void CSTColorVMSDefaultDlg::SetProposedPanel(CString encodedStr)
{
	//m_propVmsCtrl.setContentFromStringSGT(encodedStr, GetDefaultVmsPage());
	m_propVmsCtrl.setContentFromStringSGT(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_propVmsCtrl.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
		
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

CString CSTColorVMSDefaultDlg::GetDefaultVmsPage()
{
	CString result;
	
	if (m_EquipType.Find("AVMS") != -1)
	{
		result = vms::getDefaultSGTAVMSPage();
	}
	else if (m_EquipType.Find("EVMS") != -1)
	{
		result = vms::getDefaultSGTEVMSPage();
	}
	
	return result;
}
