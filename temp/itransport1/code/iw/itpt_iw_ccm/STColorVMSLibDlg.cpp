// STColorVMSLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STColorVMSLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsLibDlg.h"
#include "EquipmentControlUtil.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTColorVMSLibDlg dialog
CONST long ST_COLOR_AVMS_THREE_LINES_TEMPLATE = 11001;
CONST long ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE = 11002;
CONST long ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE = 11003;
CONST long ST_COLOR_EVMS_THREE_LINES_TEMPLATE = 11004;
CONST long ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE = 11005;

CONST CString ST_COLOR_BLANK_TEXT = "^^``^``";

CSTColorVMSLibDlg::CSTColorVMSLibDlg(UINT nIdTemplate, CWnd* pParent /*= NULL*/)
: CControllableDialog(nIdTemplate, pParent), sMode(""), m_mode(VMSLIB_CONFIGURATION), m_rFlashing(0), m_eqtType("")
{
	m_iPage = 1;
	m_iPageModify = 1;

	m_AVMSDefaultColor = "white";
	m_EVMSDefaultColor = "white";

	stBlankLibStatus.lTemplateId = -1;
	stBlankLibStatus.lExpwayCode = -1;
    stBlankLibStatus.lCategoryLabel = -1;
    stBlankLibStatus.lInhibition = -1;
    stBlankLibStatus.lSeq_No = -1;
	
    stBlankLibStatus.sLine1 = "";
    stBlankLibStatus.sLine2 = "";
    stBlankLibStatus.sLine3 = "";

	stBlankLibStatus.sLineColor1 = "";
	stBlankLibStatus.sLineColor2 = "";
	stBlankLibStatus.sLineColor3 = "";

	stBlankLibStatus.rPicCode1 = 0;

	aCurStatus.RemoveAll();
	stCurLibStatus = stBlankLibStatus;
	
	for (int i =0 ; i< EVMS_MAX_PAGE; i++)  {
		aCurStatus.Add(stCurLibStatus);
    }

	InitPalette("");
	
	m_spin.SetRange(1, 10);
	m_spin.SetPos(m_iPage);
	Reset(m_mode);
}

CSTColorVMSLibDlg::~CSTColorVMSLibDlg()
{
}

BOOL CSTColorVMSLibDlg::OnInitDialog()
{
	try
	{
		log.Message("CSTColorVMSLibDlg::OnInitDialog", "");

		CDialog::OnInitDialog();
		InitPalette("");

		m_spin.SetRange(1, 10);
		m_spin.SetPos(m_iPage);

		return TRUE;
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnInitDialog", "Error occurred");
		return FALSE;
	}
}

void CSTColorVMSLibDlg::InitPalette(CString color)
{
	vms::initSTVmsPalette(m_currVmsCtrl,color);
	vms::initSTVmsPalette(m_propVmsCtrl,color);
}

void CSTColorVMSLibDlg::GetDefaultVMSColor() {
	::CORBA::String_var	colorRefVMS;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();

	if (m_eqtType.CompareNoCase("ST_AVMS") == 0)
	{
		if (pCorbaClient->Get_ST_Default_AVMS_Color(colorRefVMS) == TRUE)
		{
			m_AVMSDefaultColor = colorRefVMS;
		} else {
			log.Error("CSTColorVMSLibDlg::GetDefaultVMSColor", "Failed to get default AVMS color code");
		}
	} else {
		if (pCorbaClient->Get_ST_Default_EVMS_Color(colorRefVMS) == TRUE)
		{
			m_EVMSDefaultColor = colorRefVMS;
		} else {
			log.Error("CSTColorVMSLibDlg::GetDefaultVMSColor", "Failed to get default EVMS color code");
		}
	}
}

/*virtual*/ void CSTColorVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);

	DDX_Control(pDX, IDC_LIB_VMS_FLASHING_LBL2, m_propFlashLbl);
	DDX_Control(pDX, IDC_STATIC_PROPOSED, m_propBorder);
	DDX_Control(pDX, IDC_LIB_VMS_FLASHING_COMBO, m_proposedFlash);
	DDX_Control(pDX, IDC_VMS_MODIFY, m_Modify);
	DDX_Control(pDX, IDC_VMS_DELETE, m_Delete);
	DDX_Control(pDX, IDC_VMS_CONFIRM, m_Confirm);
	DDX_Control(pDX, IDC_VMS_CLEAR, m_Clear);
	DDX_Control(pDX, IDC_VMS_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_ADD, m_Add);
	DDX_Control(pDX, IDC_LIB_VMS_FLASHING_EDIT, m_currFlash);
	DDX_Control(pDX, IDC_LIB_VMS_CUR_VMS, m_currVmsCtrl);
	DDX_Control(pDX, IDC_LIB_VMS_PROP_VMS, m_propVmsCtrl);
	DDX_Text(pDX, IDC_EDIT_PAGE, m_iPage);
	DDX_Control(pDX, IDC_SPIN_ST_VMS,m_spin);
	DDX_Control(pDX, IDC_LIB_VMS_PAGETYPE_COMBO,m_pageType);
	DDX_Control(pDX, IDC_APPLY_PAGE_BUTTON,m_ApplyPage);
	DDX_Control(pDX, IDC_CHK_INHIBITION, m_chk_inhibition);
	DDX_Control(pDX, IDC_CUR_INHIBITION, m_cur_inhibition);

}

void CSTColorVMSLibDlg::DoAction(CString sType, CString sCommand)
{
	try
	{
		SetEqtType();
		GetDefaultVMSColor();

		if (m_eqtType.CompareNoCase("ST_AVMS") == 0)
		{
			InitPalette(m_AVMSDefaultColor);
		} else {
			InitPalette(m_EVMSDefaultColor);
		}

		log.TraceFormat("CSTColorVMSLibDlg::DoAction", "start. Type - [%s], Command - [%s], Equip - [%s]", sType, sCommand, m_eqtType);

		if (sType == "ShowDebugMessage") {
			m_lListSelID = atol(sCommand);
			//AfxMessageBox(GetFromParentList());
		}
		if (sType == "EquipSingleSelection") {
			Reset(m_mode);
			m_lListSelID = atol(sCommand);
			stCurLibVMS = GetFromParentList();
			ShowCurrentStatus(GetCurrentStatus(stCurLibVMS));
			EnableAddModifyDelete(TRUE);
		}
		else if (sType == "EquipNoSelection") {
			if (sCommand == "selection")
				SetMode(VMSLIB_SELECTION);
			else
				SetMode(VMSLIB_CONFIGURATION);
			Reset(m_mode);
		}
		else if (sType == "Shrink") {
			m_Add.ShowWindow(FALSE);
			m_Modify.ShowWindow(FALSE);
			m_Delete.ShowWindow(FALSE);
			m_Confirm.ShowWindow(FALSE);
			m_Cancel.ShowWindow(FALSE);
			m_Clear.ShowWindow(FALSE);
			ResetCurrentVms(VMS_CUSTOM_EDITABLE);

			m_propBorder.ShowWindow(FALSE);
			m_propFlashLbl.ShowWindow(FALSE);
			m_propVmsCtrl.ShowWindow(FALSE);
			m_proposedFlash.ShowWindow(FALSE);
		}
		else if (sType == "Reset") {
			Reset(m_mode);
		}
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::DoAction", "Error occurred");
	}
}

void CSTColorVMSLibDlg::SetEqtType()
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	if (pParentWnd != NULL)
	{
		m_eqtType = pParentWnd->m_sCurrentSelVMS;
		m_eqtLocation = pParentWnd->m_sCurrentSelLocation;
	}

	if ((m_eqtType.CompareNoCase("ST_AVMS")==0)
		&&(m_eqtLocation.CompareNoCase("SGT")==0))
	{
		m_currVmsCtrl.setITS("ST");
		m_currVmsCtrl.setEqtType("SVMS");
		m_propVmsCtrl.setITS("ST");
		m_propVmsCtrl.setEqtType("SVMS");

		stBlankLibStatus.lTemplateId = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;
	}
	else if ((m_eqtType.CompareNoCase("ST_EVMS")==0)
		&&(m_eqtLocation.CompareNoCase("SGT")==0))
	{
		m_currVmsCtrl.setITS("ST");
		m_currVmsCtrl.setEqtType("EVMS");
		m_propVmsCtrl.setITS("ST");
		m_propVmsCtrl.setEqtType("EVMS");

		stBlankLibStatus.lTemplateId = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;
	}
}

void CSTColorVMSLibDlg::ResetCurrentVms(int mode)
{
	m_currVmsCtrl.reset();
	m_currVmsCtrl.setModeAll(mode);
	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
	m_currFlash.SetWindowText(vms::getSTColorVMSFlashName(0));
}

void CSTColorVMSLibDlg::ResetProposedVms(int mode)
{
	log.TraceFormat("CSTColorVMSLibDlg::ResetProposedVms", "start. Mode - [%d]", mode);

// 	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
// 	CString templateName = pParentWnd->m_sCurrentSelTemplate;
// 	CString templateId = vms::getTemplateId(templateName);
// 	if (templateId != "")
// 		m_propVmsCtrl.setTemplateIdCurrentPage(templateId);
// 	else
// 		m_propVmsCtrl.setTemplateIdCurrentPage(GetDefaultTemplateId());
// 	m_propVmsCtrl.reset();
// 	m_propVmsCtrl.setModeAll(mode);
// 	m_propVmsCtrl.Invalidate();
// 	m_propVmsCtrl.UpdateWindow();
// 	m_proposedFlash.SetCurSel(0);
// 	m_chk_inhibition.SetCheck(0);

	CString encodeStr = vms::toString(stBlankLibStatus);
	
	if (encodeStr != "")
	{
		SetProposedPanel(encodeStr);
	}
	
	EnableProposedPanel(FALSE);

	log.Trace("CSTColorVMSLibDlg::ResetProposedVms", "end.");
}

/*virtual*/ void CSTColorVMSLibDlg::Reset(int mode)
{
	m_lListSelID = -1;
	sMode = "Init";
	if (mode == VMSLIB_CONFIGURATION) {
		ResetCurrentVms(VMS_HARD_READ_ONLY);
	}
	if (mode == VMSLIB_SELECTION) {
		ResetCurrentVms(VMS_CUSTOM_EDITABLE);
	}
	ResetProposedVms(VMS_NORMAL_EDITABLE);

	EnableCurrentPanel(FALSE);
	EnableProposedPanel(FALSE);
	EnableAddModifyDelete(FALSE); //disable modify and delete button
	m_Add.EnableWindow(TRUE);     //leave add button enabled
	EnableConfirmCancelClear(FALSE);
}

/*virtual*/ void CSTColorVMSLibDlg::EnableAddModifyDelete(BOOL enable)
{
	m_Add.EnableWindow(enable);
	m_Modify.EnableWindow(enable);
	m_Delete.EnableWindow(enable);
}

/*virtual*/ void CSTColorVMSLibDlg::EnableConfirmCancelClear(BOOL enable)
{
	m_Confirm.EnableWindow(enable);
	m_Cancel.EnableWindow(enable);
	m_Clear.EnableWindow(enable);
}

/*virtual*/ void CSTColorVMSLibDlg::EnableCurrentPanel(BOOL bEnable)
{
	m_currFlash.EnableWindow(bEnable);
	m_currVmsCtrl.EnableWindow(bEnable);
}

/*virtual*/ void CSTColorVMSLibDlg::EnableProposedPanel(BOOL bEnable)
{
	m_proposedFlash.EnableWindow(bEnable);
	m_propVmsCtrl.EnableWindow(bEnable);
	m_ApplyPage.EnableWindow(bEnable);
	m_pageType.EnableWindow(bEnable);
	m_chk_inhibition.SetCheck(0);
	m_chk_inhibition.EnableWindow(bEnable);
}

/*virtual*/ void CSTColorVMSLibDlg::SetCurrentPanel(CString encodedStr)
{
	m_currVmsCtrl.setContentFromStringSGT(encodedStr);
	if (m_mode == VMSLIB_CONFIGURATION)
		m_currVmsCtrl.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_currVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
	m_currFlash.SetWindowText(vms::getSTColorVMSFlashName(atoi(stCurLibStatus.sFlash_Mode)));

	CString sNoYes;
	
	if (stCurLibVMS.lInhibition == 1) {
		sNoYes = "Yes";
	}
	else {
		sNoYes = "No";
	}
	m_cur_inhibition.SetWindowText(sNoYes);


	m_currVmsCtrl.Invalidate();
	m_currVmsCtrl.UpdateWindow();
}

/*virtual*/ void CSTColorVMSLibDlg::SetProposedPanel(CString encodedStr)
{
	m_propVmsCtrl.setContentFromStringSGT(encodedStr);

	if (m_mode == VMSLIB_CONFIGURATION)
		m_propVmsCtrl.setModeAll(VMS_WIRE_READ_ONLY);
	if (m_mode == VMSLIB_SELECTION)
		m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);

	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

void CSTColorVMSLibDlg::ShowErrorDialog(CString sItemText)
{
	IWErrorMsgDlg Dlg;
	Dlg.m_sMsg = sItemText;
	Dlg.m_sTitle = "VMS Library";
	Dlg.DoModal();
}

void CSTColorVMSLibDlg::ClearCurStatus(int size)
{
	int i;
	
	aCurStatus.RemoveAll();
	
	stCurLibStatus = stBlankLibStatus;
	
	for (i =0 ; i< size; i++)  {
		aCurStatus.Add(stCurLibStatus);
    }
	
	ShowCurrentStatus(stCurLibStatus);
}

void CSTColorVMSLibDlg::GetCurrentPage(CGlobeVar::ST_T_COLORVMS stColorVMS)
{
	try
	{
		int i;
		CString sPage_flag,sFlash_mode,sPage_msg;
		
		sPage_flag = stColorVMS.sPage_Flag;
		sFlash_mode = stColorVMS.sFlash_Mode;
		sPage_msg = stColorVMS.sPage_Msg;
		
		CStringArray aPage_Flag,aFlash_mode,aPage_msg;
		CStringArray aMsg;
		CGlobeVar::ST_T_COLORVMS_PAGE page;
		
		StringUtil::Split(sPage_flag,'/',aPage_Flag, false);
		StringUtil::Split(sFlash_mode,'/',aFlash_mode, false);
		StringUtil::Split(sPage_msg,'/',aPage_msg, false);

		if (aPage_Flag.GetSize() != aFlash_mode.GetSize() || aPage_Flag.GetSize() != aPage_msg.GetSize())
		{
			log.WarningFormat(
				"CSTColorVMSLibDlg::GetCurrentPage",
				"Inconsistent token size. PageFlag - [%s] FlashMode - [%s] PageMsg - [%s]",
				sPage_flag,
				sFlash_mode,
				sPage_msg);
			return;
		}

		ClearCurStatus(aPage_Flag.GetSize());

		bool isAVMSEquipment = m_eqtType.CompareNoCase("ST_AVMS")==0;
		
		for (i=0; i< aPage_Flag.GetSize(); i++) {
			page.lCategoryLabel = stColorVMS.lCategoryLabel;
			page.lExpwayCode = stColorVMS.lExpwayCode;
			page.lInhibition = stColorVMS.lInhibition;
			page.lSeq_No = stColorVMS.lSeq_No;
			page.sPage_Msg = aPage_msg.ElementAt(i);

			if (aPage_Flag.ElementAt(i) == "G") {
				if (isAVMSEquipment)
				{
					page.lTemplateId = ST_COLOR_AVMS_FULL_GRAPHIC_TEMPLATE;
				} else {
					page.lTemplateId = ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE;
				}

				StringUtil::Split(aPage_msg.ElementAt(i),vms::getSTTunnelLineDelimiter(),aMsg, false);

				page.sPage_Flag = "G";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.rPicCode1 = atoi(aMsg.ElementAt(0));

				page.sLine1 = "";
				page.sLine2 = "";
				page.sLine3 = "";

				page.sLineColor1 = "";
				page.sLineColor2 = "";
				page.sLineColor3 = "";
			} else if(aPage_Flag.ElementAt(i) == "T") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);

				if (isAVMSEquipment)
				{
					page.lTemplateId = ST_COLOR_AVMS_THREE_LINES_TEMPLATE;

					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_AVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_AVMSDefaultColor);
				} else {
					page.lTemplateId = ST_COLOR_EVMS_THREE_LINES_TEMPLATE;

					vms::GetSGTLineMSGContentAndColorCode(aMsg[0], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
					vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
				}

				page.sPage_Flag = "T";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.rPicCode1 = -1;

			} else if(aPage_Flag.ElementAt(i) == "C") {
				int pageInfo = StringUtil::Split(aPage_msg.ElementAt(i), vms::getSTTunnelLineDelimiter(), aMsg);
				
				if (isAVMSEquipment)
				{
					log.Error("CSTColorVMSLibDlg::GetCurrentPage", "No page flag C for ST Color AVMS");
					continue;
				}

				if (pageInfo != 4) {
					log.Error("CSTColorVMSLibDlg::GetCurrentPage", "ST Color EMVS message with page flag C should have 4 elements");
					continue;
				}

				page.sPage_Flag = "C";
				page.sFlash_Mode = aFlash_mode.ElementAt(i);
				page.rPicCode1 = atoi(aMsg.ElementAt(0));
				page.lTemplateId = ST_COLOR_EVMS_THREE_LINES_ONE_PIC_TEMPLATE;

				vms::GetSGTLineMSGContentAndColorCode(aMsg[1], page.sLine1, page.sLineColor1, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[2], page.sLine2, page.sLineColor2, m_EVMSDefaultColor);
				vms::GetSGTLineMSGContentAndColorCode(aMsg[3], page.sLine3, page.sLineColor3, m_EVMSDefaultColor);
			} else {
				log.ErrorFormat("CSTColorVMSLibDlg::GetCurrentPage", "Wrong page flag- [%s]", aPage_Flag.ElementAt(i));
				continue;;
			}
			
			aCurStatus.SetAt(i,page);
		}
	}
	catch (...)
	{
		log.InsertExceptionError("CSTColorVMSLibDlg::GetCurrentPage()", "Exception occurs.");
		ShowErrorDialog("Failed retrieving equipment current message.");
	}
}

CGlobeVar::ST_T_COLORVMS_PAGE CSTColorVMSLibDlg::GetCurrentStatus(CGlobeVar::ST_T_COLORVMS status)
{
	GetCurrentPage(stCurLibVMS);
	
    if(aCurStatus.GetSize() > 0) {
		stCurLibStatus = aCurStatus.ElementAt(0);
		m_iPage =1 ;
		
		//CSpinButtonCtrl* pSpin = (CSpinButtonCtrl*) GetDlgItem(IDC_SPIN);
		
		m_spin.SetPos(m_iPage);
	   }
	else
       	AfxMessageBox("No message data !");

	return stCurLibStatus;
}

/*virtual*/ void CSTColorVMSLibDlg::ShowCurrentStatus(CGlobeVar::ST_T_COLORVMS_PAGE status)
{
	CString encodedStr = vms::toString(status);

	if (encodedStr != "") {
		SetCurrentPanel(encodedStr);
		m_currVmsCtrl.EnableWindow(TRUE);
	}
	else
		AfxMessageBox("VMS lib item's content is empty");
}

CGlobeVar::ST_T_COLORVMS CSTColorVMSLibDlg::GetCurrentMessage()
{
	return stCurLibVMS;
}

/**
 * @brief set m_currVmsCtrl the same as m_propVmsCtrl and enable it
 */
void CSTColorVMSLibDlg::SetCurrentVms()
{
	CString content = m_propVmsCtrl.exportToString();
	SetCurrentPanel(content);
	m_currVmsCtrl.EnableWindow(TRUE);
}

void CSTColorVMSLibDlg::InitFlash()
{
	m_proposedFlash.ResetContent();
	for (int i = 0; i < 2; ++i)
		m_proposedFlash.AddString(vms::getSTColorVMSFlashName(i));
}

void CSTColorVMSLibDlg::ConfirmProposedVms()
{
	m_propVmsCtrl.setModeAll(VMS_HARD_READ_ONLY);
	m_propVmsCtrl.Invalidate();
	m_propVmsCtrl.UpdateWindow();
}

BEGIN_MESSAGE_MAP(CSTColorVMSLibDlg, CDialog)
	//{{AFX_MSG_MAP(CSTColorVMSLibDlg)
	ON_BN_CLICKED(IDC_VMS_ADD, OnAdd)
	ON_BN_CLICKED(IDC_VMS_CLEAR, OnClear)
	ON_BN_CLICKED(IDC_VMS_CONFIRM, OnConfirm)
	ON_BN_CLICKED(IDC_VMS_DELETE, OnDelete)
	ON_BN_CLICKED(IDC_VMS_MODIFY, OnModify)
	ON_BN_CLICKED(IDC_VMS_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_APPLY_PAGE_BUTTON, OnPageApply)
	ON_CBN_SELCHANGE(IDC_LIB_VMS_FLASHING_COMBO, OnSelchangeFlash)
	ON_CBN_SELCHANGE(IDC_LIB_VMS_PAGETYPE_COMBO, OnSelchangePageType)
	ON_WM_VSCROLL()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

void CSTColorVMSLibDlg::OnVScroll(UINT nSBCode, UINT nPos, CScrollBar* pScrollBar) 
{
	int nLower, nUpper;
	m_spin.GetRange(nLower, nUpper);

    if (nSBCode == SB_ENDSCROLL) {
        return; // Reject spurious messages
    }
    // Process scroll messages from IDC_SPIN1 only
    if (pScrollBar->GetDlgCtrlID() == IDC_SPIN_ST_VMS) {
        CString strValue;
        strValue.Format("%d", nPos );
        ((CSpinButtonCtrl*) pScrollBar)->GetBuddy()
			->SetWindowText(strValue);
		if ((aCurStatus.GetSize() >= nPos) && (nPos > 0)){
			m_iPage = nPos;
			stCurLibStatus = aCurStatus.ElementAt(m_iPage-1);
			ShowCurrentStatus(stCurLibStatus);
		} else {
			stCurLibStatus = stBlankLibStatus;
			ShowCurrentStatus(stCurLibStatus);
			EnableCurrentPanel(FALSE);
		}
    }
}

void CSTColorVMSLibDlg::OnAdd()
{
	m_iPageModify = 1;
	ClearCurStatus(0);

	m_pageType.ResetContent();

	if (m_eqtType.CompareNoCase("ST_AVMS") == 0)
	{
		m_pageType.AddString("Text");
		m_pageType.AddString("Graphic");
	} else {
		m_pageType.AddString("Mix");
		m_pageType.AddString("Text");
		m_pageType.AddString("Graphic");
	}

	m_pageType.SetCurSel(0);

	try
	{
		ASSERT(sMode == "Init");
		sMode = "Add";

		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Lock", "");

		ResetCurrentVms(VMS_HARD_READ_ONLY);
		EnableCurrentPanel(FALSE);

		if (m_mode == VMSLIB_CONFIGURATION) {
			m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
		}
		else if (m_mode == VMSLIB_SELECTION) {
			//m_propVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
			m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
		}
		EnableProposedPanel(TRUE);

		EnableAddModifyDelete(FALSE);
		EnableConfirmCancelClear(TRUE);
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnAdd", "Error occurred");
	}
}

BOOL CSTColorVMSLibDlg::CollectNewInput()
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sTmp, str, sMsg;
	CString selPageType, selPageFlashing;

	stCurLibStatus.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibStatus.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibStatus.lInhibition = (long)m_chk_inhibition.GetCheck();
    stCurLibStatus.lSeq_No = 0;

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

	stCurLibStatus.lTemplateId = atoi(templateField);
	stCurLibStatus.rPicCode1 = atoi(picField);

	if (colorList.GetSize() == 3)
	{
		stCurLibStatus.sLineColor1 = colorList.ElementAt(0);
		stCurLibStatus.sLineColor2 = colorList.ElementAt(1);
		stCurLibStatus.sLineColor3 = colorList.ElementAt(2);
	} else {
		stCurLibStatus.sLineColor1 = "";
		stCurLibStatus.sLineColor2 = "";
		stCurLibStatus.sLineColor3 = "";
	}

	if (textList.GetSize() == 3)
	{
		stCurLibStatus.sLine1 = textList.ElementAt(0);
		stCurLibStatus.sLine2 = textList.ElementAt(1);
		stCurLibStatus.sLine3 = textList.ElementAt(2);
	} else {
		stCurLibStatus.sLine1 = "";
		stCurLibStatus.sLine2 = "";
		stCurLibStatus.sLine3 = "";
	}

	stCurLibStatus.sPage_Msg = vms::FormSTColorVMSPageMsg(proposedStr);


	m_pageType.GetLBText(m_pageType.GetCurSel(), selPageType);
	m_proposedFlash.GetLBText(m_proposedFlash.GetCurSel(), selPageFlashing);

	if (selPageType.CompareNoCase("Mix") == 0)
		stCurLibStatus.sPage_Flag = "C";
	else if (selPageType.CompareNoCase("Text") == 0)
		stCurLibStatus.sPage_Flag = "T";
	else
		stCurLibStatus.sPage_Flag = "G";

	if (selPageFlashing.CompareNoCase("No Flashing") == 0)
		stCurLibStatus.sFlash_Mode = "0";
	else
		stCurLibStatus.sFlash_Mode = "1";
	
	return TRUE;
}

void CSTColorVMSLibDlg::OnPageApply()
{
	if ( CollectNewInput()) {
		if (m_iPageModify <= aCurStatus.GetSize())
		{
			aCurStatus.SetAt( m_iPageModify-1, stCurLibStatus);
		} else {
			aCurStatus.Add(stCurLibStatus);
		}

		//aCurStatus.SetAt( m_iPageModify-1, stCurLibStatus);
		ShowCurrentStatus(stCurLibStatus);
	}
	else
     ShowErrorDialog(_T("Data input failed !"));
}

void CSTColorVMSLibDlg::OnSelchangePageType()
{
	CString encodeStr = "";
	CString selType;
	long proposedTemplate;

	EnableProposedPanel(FALSE);

	m_pageType.GetLBText(m_pageType.GetCurSel(), selType);


	if (m_eqtType.CompareNoCase("ST_AVMS") == 0)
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

	if (stCurLibStatus.lTemplateId == proposedTemplate)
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
		//m_propVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
		m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
	}
	EnableProposedPanel(TRUE);
}

void CSTColorVMSLibDlg::OnCancel()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
		sMode = "Init";

		CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
		pParentWnd->DoAction("Unlock", "");

		m_currVmsCtrl.EnableWindow(TRUE);
		EnableAddModifyDelete(TRUE);
		EnableConfirmCancelClear(FALSE);
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnCancel", "Error occurred");
	}
}

void CSTColorVMSLibDlg::OnClear()
{
	try
	{
		ASSERT((sMode == "Add") || (sMode == "Modify"));
		ResetProposedVms(VMS_NORMAL_EDITABLE);
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnClear", "Error occurred");
	}
}

void CSTColorVMSLibDlg::OnModify()
{
	m_iPageModify = m_spin.GetPos();

	m_pageType.ResetContent();

	if (m_eqtType.CompareNoCase("ST_AVMS") == 0)
	{
		m_pageType.AddString("Text");
		m_pageType.AddString("Graphic");

		if (stCurLibStatus.lTemplateId == ST_COLOR_AVMS_THREE_LINES_TEMPLATE)
			m_pageType.SetCurSel(0);
		else
			m_pageType.SetCurSel(1);
	} else {
		m_pageType.AddString("Mix");
		m_pageType.AddString("Text");
		m_pageType.AddString("Graphic");

		if (stCurLibStatus.lTemplateId == ST_COLOR_EVMS_THREE_LINES_TEMPLATE)
			m_pageType.SetCurSel(1);
		else if (stCurLibStatus.lTemplateId == ST_COLOR_EVMS_FULL_GRAPHIC_TEMPLATE)
			m_pageType.SetCurSel(2);
		else
			m_pageType.SetCurSel(0);
	}

	if (stCurLibStatus.sFlash_Mode == "1")
		m_proposedFlash.SetCurSel(1);
	else
		m_proposedFlash.SetCurSel(0);


	try
	{
		ASSERT(sMode == "Init");
		if (m_lListSelID != -1) {
			sMode = "Modify";

			CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
			pParentWnd->DoAction("Lock", "");

			m_currVmsCtrl.EnableWindow(FALSE);
			
			SetProposedPanel(m_currVmsCtrl.exportToString());

			if (m_mode == VMSLIB_CONFIGURATION) {
				m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
			}
			else if (m_mode == VMSLIB_SELECTION) {
				//m_propVmsCtrl.setModeAll(VMS_CUSTOM_EDITABLE);
				m_propVmsCtrl.setModeAll(VMS_NORMAL_EDITABLE);
			}
			EnableProposedPanel(TRUE);

			EnableAddModifyDelete(FALSE);
			EnableConfirmCancelClear(TRUE);
		}
		else {
			AfxMessageBox("Please select an item first");
		}
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnModify", "Error occurred");
	}
}

void CSTColorVMSLibDlg::SetCurrentLib()
{
	CString sPage_Flag ="";
	CString sPage_Msg = "";
	CString sFlash_Mode ="" ;
	CString str;
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();

	int i;

	int nSize = aCurStatus.GetSize();

	if (nSize < 1) {
		AfxMessageBox(" No data in current VMS");
		return;
	}

	/************************************************************************
	  ver 6.31 - block user sending empty string. user have to click "apply page"

	**************************************************************************/
	if ( aCurStatus.ElementAt(0).sPage_Flag != "G" &&
		aCurStatus.ElementAt(0).sPage_Flag != "T" &&
		aCurStatus.ElementAt(0).sPage_Flag != "C"){
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "VMS Library Message cannot be empty!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
   ///////////////////////////////////////////////////

	stCurLibVMS.lExpwayCode = pParentWnd->lCurrentSelExpressway;
    stCurLibVMS.lCategoryLabel = pParentWnd->lCurrentSelCategory;
    stCurLibVMS.lInhibition = (long) m_chk_inhibition.GetCheck();
    stCurLibVMS.lSeq_No = 0;

	for (i =0; i < nSize; i++) {
		BOOL isNotEmptyPage = ((aCurStatus.ElementAt(i).sPage_Flag == "C") 
			|| (aCurStatus.ElementAt(i).sPage_Flag == "T") 
			|| (aCurStatus.ElementAt(i).sPage_Flag == "G"));

		if(isNotEmptyPage) {
			CString curMsg = aCurStatus.ElementAt(i).sPage_Msg;
			CString curFlag = aCurStatus.ElementAt(i).sPage_Flag;
			CString curMode = aCurStatus.ElementAt(i).sFlash_Mode;

			CString preMsg = sPage_Msg;


			CString tstMsg = preMsg + "/" + curMsg;
			int lennnn = tstMsg.GetLength();


			if (i == 0)
			{
				sPage_Msg = aCurStatus.ElementAt(i).sPage_Msg;
				sPage_Flag = aCurStatus.ElementAt(i).sPage_Flag;
				sFlash_Mode = aCurStatus.ElementAt(i).sFlash_Mode;
			} else {
				sPage_Flag = sPage_Flag + "/" + aCurStatus.ElementAt(i).sPage_Flag;
				sPage_Msg = sPage_Msg + "/" + aCurStatus.ElementAt(i).sPage_Msg;
				sFlash_Mode = sFlash_Mode + "/" + aCurStatus.ElementAt(i).sFlash_Mode;
			}
		}
	}

	stCurLibVMS.sPage_Msg = sPage_Msg;
	stCurLibVMS.sPage_Flag = sPage_Flag;
	stCurLibVMS.sFlash_Mode = sFlash_Mode;
}

void CSTColorVMSLibDlg::OnConfirm()
{
	try
	{
		log.TraceFormat("CSTColorVMSLibDlg::OnConfirm", "start. Mode - [%s]", sMode);

		SetCurrentLib();

		ASSERT((sMode == "Add") || (sMode == "Modify"));
		if (sMode == "Add") {
			// warn user for not selecting any pic for ST EVMS with templae 3line-1picto
			CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
			log.TraceFormat("CSTColorVMSLibDlg::OnConfirm", "System-%s, Location-%s, VMS-%s, Template-%s", 
			pParentWnd->m_sCurrentSelSystem,
			pParentWnd->m_sCurrentSelLocation,
			pParentWnd->m_sCurrentSelVMS,
			pParentWnd->m_sCurrentSelTemplate);

			// get selected pic code
			CString picContent = m_propVmsCtrl.getPicCodeString();
			log.TraceFormat("CSTColorVMSLibDlg::OnConfirm", "Pic Code String-%s", picContent);

			CString pageDelimiter = vms::getPageDelimiter();
			CStringArray picContentArray;
			StringUtil::Split(picContent, pageDelimiter, picContentArray);

			// blank piccode ID is 1201
			bool isBlankPic = picContentArray[0].CompareNoCase("1201")==0;
			bool isSGT = pParentWnd->m_sCurrentSelLocation.CompareNoCase("SGT")==0;
			bool isEVMS = pParentWnd->m_sCurrentSelVMS.CompareNoCase("ST_EVMS")==0;
			bool isPicTemplate = pParentWnd->m_sCurrentSelTemplate.Find("picto")!= -1;

			if (isBlankPic && isSGT && isEVMS && isPicTemplate)
			{
				log.TraceFormat("CSTColorVMSLibDlg::OnConfirm", "Warn user for no pic for sgt evms");

				CString sMsg = "Must choose one picto for ST color EVMS";
				AfxMessageBox(sMsg);

				return;
			}

			SetCurrentVms();

			m_lListSelID = AddToParentList(stCurLibVMS);

			ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
			EnableProposedPanel(FALSE);
		}
		else if (sMode == "Modify") {
			//SetCurrentVms();

			ModifyParentList(stCurLibVMS);

			ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
			EnableProposedPanel(FALSE);
		}
		else {
			AfxMessageBox("VMS library must be in Add or Modify mode to confirm change");
			ResetProposedVms(VMS_HARD_READ_ONLY); //Don't allow editing
			return;
		}

		sMode = "Init";
		UnlockParentList();
		EnableAddModifyDelete(TRUE);
		EnableConfirmCancelClear(FALSE);

		log.Trace("CSTColorVMSLibDlg::OnConfirm", "end.");
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnConfirm", "Error occurred");
	}
}

void CSTColorVMSLibDlg::OnDelete()
{
	try
	{
		if (m_lListSelID != -1) {
			DeleteFromParentList();
			m_lListSelID = -1;

			ResetCurrentVms(VMS_HARD_READ_ONLY);
			ResetProposedVms(VMS_HARD_READ_ONLY);
			EnableAddModifyDelete(FALSE);
			m_Add.EnableWindow(TRUE);
		}
		else {
			AfxMessageBox("Please select an item first");
		}
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnDelete", "Error occurred");
	}
}

void CSTColorVMSLibDlg::OnSelchangeFlash()
{
	try
	{
		int i = m_proposedFlash.GetCurSel();
		CString flashName;
		m_proposedFlash.GetLBText(i, flashName);
		m_rFlashing = vms::getSTColorVMSFlashCode(flashName);
	}
	catch (...)
	{
		log.Error("CSTColorVMSLibDlg::OnSelchangeFlash", "Error occurred");
	}
}

void CSTColorVMSLibDlg::UnlockParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CString sSel;
	sSel.Format("%d", m_lListSelID);
	pParentWnd->DoAction("Unlock", sSel);
}

