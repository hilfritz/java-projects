// Els1VehBreakdownDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "Els1VehBreakdownDlg.h"
#include "IRDataAccident.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif
//added by XS
#define XSTART		150
#define XEVENT1COL	XSTART + 600
#define NEXTLINE	45
/////////////////////////////////////////////////////////////////////////////
// CEls1VehBreakdownDlg dialog


CEls1VehBreakdownDlg::CEls1VehBreakdownDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1VehBreakdownDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1VehBreakdownDlg)
	m_strComments = _T("");
	m_strDamage = _T("");
	m_strDangerOther = _T("");
	m_strBreakdownOther = _T("");
	//}}AFX_DATA_INIT

	bOver = false;
}


void CEls1VehBreakdownDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1VehBreakdownDlg)
	DDX_Control(pDX, IDC_STATIC_ARROW_DT2, m_static_arrow_dt2);
	DDX_Control(pDX, IDC_STATIC_ARROW_BT, m_static_arrow_bt);
	DDX_Control(pDX, IDC_DANGER_TYPE_OTHERS, m_danger_type_others);
	DDX_Control(pDX, IDC_CBO_DANGER_TYPE, m_cbo_danger_type);
	DDX_Control(pDX, IDC_CBO_BREAKDOWN_TYPE, m_cbo_breakdown_type);
	DDX_Control(pDX, IDC_BREAKDOWN_TYPE_OTHERS, m_breakdown_type_others);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	DDX_Text(pDX, IDC_DAMAGE, m_strDamage);
	DDV_MaxChars(pDX, m_strDamage, 50);
	DDX_Text(pDX, IDC_DANGER_TYPE_OTHERS, m_strDangerOther);
	DDV_MaxChars(pDX, m_strDangerOther, 50);
	DDX_Text(pDX, IDC_BREAKDOWN_TYPE_OTHERS, m_strBreakdownOther);
	DDV_MaxChars(pDX, m_strBreakdownOther, 50);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1VehBreakdownDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1VehBreakdownDlg)
	ON_CBN_SELCHANGE(IDC_CBO_DANGER_TYPE, OnSelchangeCboDangerType)
	ON_CBN_SELCHANGE(IDC_CBO_BREAKDOWN_TYPE, OnSelchangeCboBreakdownType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1VehBreakdownDlg message handlers


//*YL*-----------------------------------------------
BOOL CEls1VehBreakdownDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}


void CEls1VehBreakdownDlg::OnSelchangeCboBreakdownType() 
{
	CString str;
	m_cbo_breakdown_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow_bt.ShowWindow(SW_SHOWNORMAL);
		m_breakdown_type_others.EnableWindow(TRUE);
		m_breakdown_type_others.SetWindowText("");
		m_breakdown_type_others.SetFocus();
	}
	else {
		m_breakdown_type_others.SetWindowText("");
		m_breakdown_type_others.EnableWindow(FALSE);
		m_static_arrow_bt.ShowWindow(SW_HIDE);
	}
}


void CEls1VehBreakdownDlg::OnSelchangeCboDangerType() 
{
	CString str;
	m_cbo_danger_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow_dt2.ShowWindow(SW_SHOWNORMAL);
		m_danger_type_others.EnableWindow(TRUE);
		m_danger_type_others.SetWindowText("");
		m_danger_type_others.SetFocus();
	}
	else {
		m_danger_type_others.SetWindowText("");
		m_danger_type_others.EnableWindow(FALSE);
		m_static_arrow_dt2.ShowWindow(SW_HIDE);
	}
}

//*YL*-----------------------------------------------



void CEls1VehBreakdownDlg::RetrieveDlgData(CIRDataVehicleBreakdown *pIrVehBreakdown)
{
	UpdateData(TRUE);
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	int nSel(-1), nSize(-1);
	pIrVehBreakdown->COMMENTS = m_strComments;
	pIrVehBreakdown->DAMAGE = m_strDamage;
	
	nSel = m_cbo_danger_type.GetCurSel();
	
	nSize =  pApp->pIRHandling->IrDangerTypeBuffer.GetSize();

	if (nSel >=0 && nSel <nSize)
	{
		m_cbo_danger_type.GetLBText(nSel, sDesc);
		pIrVehBreakdown->DANGER_TYPE = GetDangerTypeID(sDesc);
	}
	
	pIrVehBreakdown->DANGER_TYPE_OTH = m_strDangerOther;

	nSel = m_cbo_breakdown_type.GetCurSel();
	nSize = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();

	if (nSel >=0 && nSel <nSize)
	{
		m_cbo_breakdown_type.GetLBText(nSel, sDesc);
		pIrVehBreakdown->BREAKDOWN_TYPE = GetBreakdownTypeID(sDesc);
	}
	

	pIrVehBreakdown->BREAKDOWN_TYPE_OTH = m_strBreakdownOther;


}

void CEls1VehBreakdownDlg::SetTextField(CIRDataVehicleBreakdown *pIrVehBreakdown)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();

	/* Set Danger Type Combo box, */
	if (pIrVehBreakdown->DANGER_TYPE >= 0 && pIrVehBreakdown->DANGER_TYPE <nSize)
		sDesc = GetDangerTypeDesc(pIrVehBreakdown->DANGER_TYPE);
	else
		sDesc = _T("");

	m_cbo_danger_type.SelectString(0, sDesc);//SetCurSel(pIrVehBreakdown->DANGER_TYPE);

	m_strComments = pIrVehBreakdown->COMMENTS;
	m_strDamage = pIrVehBreakdown->DAMAGE;
	


	/* Set Vehicle breakdown combo box, */
	nSize = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();
	if (pIrVehBreakdown->BREAKDOWN_TYPE >= 0 && pIrVehBreakdown->BREAKDOWN_TYPE <nSize)
		sDesc = GetBreakdownTypeDesc(pIrVehBreakdown->BREAKDOWN_TYPE);
	else
		sDesc = _T("");

	m_cbo_breakdown_type.SelectString(0, sDesc); //SetCurSel();

	if (pIrVehBreakdown->BREAKDOWN_TYPE_OTH.Compare("") != 0)
	{
		m_breakdown_type_others.SetWindowText(pIrVehBreakdown->BREAKDOWN_TYPE_OTH);
		if (bOver == false)
		{
			m_breakdown_type_others.EnableWindow(TRUE);
		}
		else
		{
			m_breakdown_type_others.EnableWindow(FALSE);
		}
	}
	
	m_strBreakdownOther = pIrVehBreakdown->BREAKDOWN_TYPE_OTH;

	if (pIrVehBreakdown->DANGER_TYPE_OTH.Compare("") != 0)
	{
		m_danger_type_others.SetWindowText(pIrVehBreakdown->DANGER_TYPE_OTH);
		if (bOver == false)
		{
			m_danger_type_others.EnableWindow(TRUE);
		}
		else
		{
			m_danger_type_others.EnableWindow(FALSE);
		}
	}
	m_strDangerOther = pIrVehBreakdown->DANGER_TYPE_OTH;


	UpdateData(FALSE);

}

void CEls1VehBreakdownDlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_CBO_BREAKDOWN_TYPE)->EnableWindow(flag);
	GetDlgItem(IDC_BREAKDOWN_TYPE_OTHERS)->EnableWindow(flag);
	GetDlgItem(IDC_CBO_DANGER_TYPE)->EnableWindow(flag);
	GetDlgItem(IDC_DANGER_TYPE_OTHERS)->EnableWindow(flag);
	GetDlgItem(IDC_DAMAGE)->EnableWindow(flag);

}

int CEls1VehBreakdownDlg::GetBreakdownTypeID(CString sType)
{

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	int nSize = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		sDesc = pApp->pIRHandling->IrBrkdnTypeBuffer.ElementAt(i).BREAKDOWN_TYPE_DESC;
		sDesc.TrimRight();
		sType.TrimRight();
		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pApp->pIRHandling->IrBrkdnTypeBuffer.ElementAt(i).BREAKDOWN_TYPE_ID;
			break;
		}
	}

	return nSel;
}


int CEls1VehBreakdownDlg::GetDangerTypeID(CString sType)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	int nSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		sDesc = pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC;
		sDesc.TrimRight();
		sType.TrimRight();
		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_ID;
			break;
		}
	}

	return nSel;
}

BOOL CEls1VehBreakdownDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CIWApp *pApp = (CIWApp *)AfxGetApp();
	m_cbo_breakdown_type.ResetContent();
	m_cbo_danger_type.ResetContent();

	int nSize =  pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrBrkdnTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_breakdown_type.AddString(pApp->pIRHandling->IrBrkdnTypeBuffer.ElementAt(i).BREAKDOWN_TYPE_DESC);
	}

	m_cbo_breakdown_type.SetCurSel(0);
	
	
	nSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();
	
	for (i = 0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_danger_type.AddString(pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC);

	}

	m_cbo_danger_type.SetCurSel(0);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

CString CEls1VehBreakdownDlg::GetBreakdownTypeDesc(int nID)
{

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pApp->pIRHandling->IrBrkdnTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		 if (pApp->pIRHandling->IrBrkdnTypeBuffer.ElementAt(i).BREAKDOWN_TYPE_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrBrkdnTypeBuffer.ElementAt(i).BREAKDOWN_TYPE_DESC;
			break;
		}
	}

	return sDesc;
}

CString CEls1VehBreakdownDlg::GetDangerTypeDesc(int nID)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC;
			break;
		}
	}

	return sDesc;
}

int CEls1VehBreakdownDlg::CreateContent(CDC *pDC, int YCoor){

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Breakdown Type" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetBreakdownType() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Type of Danger" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetTypeOfDanger() );	

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Damage To Govt" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetDamageToGovt() );

	YCoor -= 2 * NEXTLINE;
	//pDC->TextOut( XSTART, YCoor, "Comments" );
	/* ver 6.34 - IR Printing */
	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));       
	lf2.lfHeight = 40; 
	strcpy(lf2.lfFaceName, "Arial");       
	VERIFY(NormalFont.CreateFontIndirect(&lf2)); 
	
	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));       
	lf8.lfHeight = 40; 
	lf8.lfWeight = FW_BOLD; 
	strcpy(lf8.lfFaceName, "Arial");       
	VERIFY(TitleFont.CreateFontIndirect(&lf8)); 
	
	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);
	/****************************************/


	pDC->TextOut( XSTART, YCoor, "Comments:" );
	YCoor -= NEXTLINE;
	
	pDC->SelectObject(&NormalFont); /* ver 6.34 - IR Printing */

	/* ver 6.33 - IR Printing*/
	//pDC->TextOut( XEVENT1COL, YCoor, ": " +  GetComments() );

	CString comments = GetComments();
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	CStringArray array;
	pIWApp->pIRHandling->GetSplitStrArray(array,comments,"\n");
	for (int i=0; i< array.GetSize(); i++)
	{
		/*ver 6.36 comments printing*/
		CStringArray arr;
		pIWApp->pIRHandling->GetCommentsArray(arr,array.GetAt(i));
		for(int k = 0; k < arr.GetSize(); k++)
		{
			YCoor -= NEXTLINE;
			pDC->TextOut( XSTART, YCoor,   arr.GetAt(k) );
		}
		/*
		YCoor -= NEXTLINE;
		if(i == 0)
			pDC->TextOut( XSTART, YCoor,   array.GetAt(i) );
		else
			pDC->TextOut( XSTART, YCoor,   array.GetAt(i) );
		*/
	}
	
	/***************************************************/
	return YCoor;
}

CString CEls1VehBreakdownDlg::GetBreakdownType(){
	CString breakdownType;
	this->GetDlgItem(IDC_CBO_BREAKDOWN_TYPE)->GetWindowText(breakdownType);

	if(breakdownType == "Others")
		this->GetDlgItem(IDC_BREAKDOWN_TYPE_OTHERS)->GetWindowText(breakdownType);

	return breakdownType;
}

CString CEls1VehBreakdownDlg::GetTypeOfDanger(){
	CString typeOfDanger;
	this->GetDlgItem(IDC_CBO_DANGER_TYPE)->GetWindowText(typeOfDanger);

	if(typeOfDanger == "Others")
		this->GetDlgItem(IDC_DANGER_TYPE_OTHERS)->GetWindowText(typeOfDanger);

	return typeOfDanger;
}

CString CEls1VehBreakdownDlg::GetDamageToGovt(){
	CString damageToGovt;
	this->GetDlgItem(IDC_DAMAGE)->GetWindowText(damageToGovt);
	return damageToGovt;
}


CString CEls1VehBreakdownDlg::GetComments(){
	CString comments;
	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);
	return comments;
}

void CEls1VehBreakdownDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}

