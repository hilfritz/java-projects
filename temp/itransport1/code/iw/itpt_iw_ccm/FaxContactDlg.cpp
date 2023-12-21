/******************************************************************************************/
/* 								FaxContactDlg.cpp										  */
/*----------------------------------------------------------------------------------------*/ 
/*			This class is to implement IW Fax address book contact properties			  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 11/08/2003														  */
/* Last modified	: 11/08/2003														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "FaxContactDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// CFaxContactDlg dialog


/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/
CFaxContactDlg::CFaxContactDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CFaxContactDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CFaxContactDlg)
	m_Name = _T("");
	m_Organisation = _T("");
	m_Salutation = _T("");
	m_Designation = _T("");
	m_FaxNo = _T("");
	m_HandphoneNo = _T("");
	m_PagerNo = _T("");
	m_PhoneNo = _T("");
	//}}AFX_DATA_INIT
	m_NewContactF=FALSE;
}


void CFaxContactDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CFaxContactDlg)
	DDX_Text(pDX, IDC_FAXCONTACTNAME_EDIT, m_Name);
	DDV_MaxChars(pDX, m_Name, 50);
	DDX_Text(pDX, IDC_FAXCONTACTORGANISATION_EDIT, m_Organisation);
	DDV_MaxChars(pDX, m_Organisation, 50);
	DDX_Text(pDX, IDC_FAXCONTACTSALUTATION_EDIT, m_Salutation);
	DDV_MaxChars(pDX, m_Salutation, 4);
	DDX_Text(pDX, IDC_FAXCONTACTDESIGNATION_EDIT, m_Designation);
	DDV_MaxChars(pDX, m_Designation, 50);
	DDX_Text(pDX, IDC_FAXCONTACTFAXNO_EDIT, m_FaxNo);
	DDV_MaxChars(pDX, m_FaxNo, 9);
	DDX_Text(pDX, IDC_FAXCONTACTHANDPHONENO_EDIT, m_HandphoneNo);
	DDV_MaxChars(pDX, m_HandphoneNo, 20);
	DDX_Text(pDX, IDC_FAXCONTACTPAGERNO_EDIT, m_PagerNo);
	DDV_MaxChars(pDX, m_PagerNo, 9);
	DDX_Text(pDX, IDC_FAXCONTACTPHONENO_EDIT, m_PhoneNo);
	DDV_MaxChars(pDX, m_PhoneNo, 20);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CFaxContactDlg, CDialog)
	//{{AFX_MSG_MAP(CFaxContactDlg)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxContactDlg message handlers

/******************************************************************************************/
/* 										OnInitDialog									  */
/*----------------------------------------------------------------------------------------*/ 
/*				Set the necessary parameter before the dialog is displayed				  */
/******************************************************************************************/
BOOL CFaxContactDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();		//*YL*
	
	// TODO: Add extra initialization here	
	//Set dialog position
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

	if(m_NewContactF==FALSE)
		((CEdit*)GetDlgItem(IDC_FAXCONTACTNAME_EDIT))->SetReadOnly();
	else
		((CEdit*)GetDlgItem(IDC_FAXCONTACTNAME_EDIT))->SetReadOnly(FALSE);


	UpdateData(true);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/******************************************************************************************/
/* 										InsertData										  */
/*----------------------------------------------------------------------------------------*/ 
/*							 Insert data into the contact dialog						  */
/******************************************************************************************/
void CFaxContactDlg::InsertData(CString name, CString salutation, CString designation, CString organisation, CString hp, CString phone, CString pager, CString fax)
{
	m_Name = name;
	m_Salutation = salutation;
	m_Designation = designation;
	m_Organisation = organisation;
	m_FaxNo = fax;
	m_PagerNo = pager;
	m_PhoneNo = phone;
	m_HandphoneNo = hp;
}


/******************************************************************************************/
/* 										ResetData										  */
/*----------------------------------------------------------------------------------------*/ 
/*					Reset all contact properties to empty string						  */
/******************************************************************************************/
void CFaxContactDlg::ResetData()
{
	m_Name = _T("");
	m_Salutation = _T("");
	m_Designation = _T("");
	m_Organisation = _T("");
	m_PagerNo = _T("0");
	m_FaxNo = _T("0");
	m_PhoneNo = _T("0");
	m_HandphoneNo = _T("0");
	m_NewContactF = FALSE;
}

/******************************************************************************************/
/* 										SetNewContact									  */
/*----------------------------------------------------------------------------------------*/ 
/*	Determine if it is a new recipient contact											  */
/******************************************************************************************/
void CFaxContactDlg::SetNewContact(BOOL flag)
{
	ResetData();
	m_NewContactF = flag;
}

/******************************************************************************************/
/* 										OnOK											  */
/*----------------------------------------------------------------------------------------*/ 
/*							Get the updated contact information							  */
/******************************************************************************************/
void CFaxContactDlg::OnOK() 
{
	// TODO: Add extra validation here
	UpdateData(true);

	//*YL*-----------------------------------------------------------------

	//commented by yinghe, 2005/05/09
/*
	if (m_Name.GetLength() > 50) {
		MsgTooLong("Name", 50);
		return;
	}
	if (m_Salutation.GetLength() > 4) {
		MsgTooLong("Salutation", 4);
		return;
	}
	if (m_Designation.GetLength() > 50) {
		MsgTooLong("Designation", 50);
		return;
	}
	if (m_Organisation.GetLength() > 50) {
		MsgTooLong("Organisation", 50);
		return;
	}
	if (m_PagerNo.GetLength() > 9) { 
		MsgTooLong("PagerNo", 9);
		return;
	}
	if (m_FaxNo.GetLength() > 9) {
		MsgTooLong("FaxNo", 9);
		return;
	}
	if (m_PhoneNo.GetLength() > 20) {
		MsgTooLong("PhoneNo", 20);
		return;
	}
	if (m_HandphoneNo.GetLength() > 20) {
		MsgTooLong("HandphoneNo", 20);
		return;
	}	
	//*YL*-----------------------------------------------------------------

*/		// Ignore entries if these fields are empty

	CString sTemp;
	IWErrorMsgDlg Dlg;

	sTemp = GetName();
	sTemp.TrimLeft();
	sTemp.TrimRight();
	if(sTemp == "")
	{
		Dlg.m_sMsg = "Please filled in the field for Name";
		Dlg.DoModal();
		GetDlgItem(IDC_FAXCONTACTNAME_EDIT)->SetFocus();
		return;
	}

	//*YL* 041026 --------------------------------------------------------
	sTemp = GetOrganisation();
	sTemp.TrimLeft();
	sTemp.TrimRight();

	if(sTemp == "")
	{
		Dlg.m_sMsg = "Please filled in the field for Organisation";
		Dlg.DoModal();

		GetDlgItem(IDC_FAXCONTACTORGANISATION_EDIT)->SetFocus();
		return ;
	}

	// check Salutation.
	sTemp = GetSalutation();
	sTemp.TrimLeft();
	sTemp.TrimRight();

	if (sTemp == "")
	{
		Dlg.m_sMsg = "Please filled in the field for Salutation";
		Dlg.DoModal();

		GetDlgItem(IDC_FAXCONTACTSALUTATION_EDIT)->SetFocus();
		return ;

	}
	//at least one contact number should be filled
	if ((GetHandphoneNo() == "0") && 
		   (GetPhoneNo() == "0") &&
		   (GetPagerNo() == "0") && 
		   (GetFaxNo() == "0"))
	{
		Dlg.m_sMsg = "Please filled in the field for Contact Number";
		Dlg.DoModal();

		GetDlgItem(IDC_FAXCONTACTHANDPHONENO_EDIT)->SetFocus();

		return ;
	}

	CDialog::OnOK();
}


//*YL*-----------------------------------------------------------------
void CFaxContactDlg::MsgTooLong(CString sField, int iLen)
{
	CString str = "";
	str.Format("%d", iLen);
	str = "The maximal length of <" + sField + "> is " + str + " !";
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "FAX Contact Configuration";
	ErrorDlg.m_sMsg = str;
	ErrorDlg.DoModal();
}


void CFaxContactDlg::OnCancel() 
{	
	CDialog::OnCancel();
}


void CFaxContactDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);
}
//*YL*-----------------------------------------------------------------

