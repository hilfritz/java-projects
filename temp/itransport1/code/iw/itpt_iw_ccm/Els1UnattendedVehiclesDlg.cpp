// Els1UnattendedVehiclesDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:18
	filename: 	C:\IW\Els1UnattendedVehiclesDlg.cpp
	file path:	C:\IW
	file base:	Els1UnattendedVehiclesDlg
	file ext:	cpp
	author:		Zhou liang
	modified:   Yinghe
	purpose:	
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els1UnattendedVehiclesDlg.h"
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
// CEls1UnattendedVehiclesDlg dialog


CEls1UnattendedVehiclesDlg::CEls1UnattendedVehiclesDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1UnattendedVehiclesDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1UnattendedVehiclesDlg)
	m_strComments = _T("");
	m_strDamage = _T("");
	m_strDangerOther = _T("");
	m_strValuable = _T("");
	m_strTPID = _T("");
	m_strOthers = _T("");
	//}}AFX_DATA_INIT

	bOver = false;
}




void CEls1UnattendedVehiclesDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1UnattendedVehiclesDlg)
	DDX_Control(pDX, IDC_CLEARANCE, m_cClearance);
	DDX_Control(pDX, IDC_STATIC_ARROW, m_static_arrow);
	DDX_Control(pDX, IDC_DANGER_TYPE_OTHERS, m_danger_type_others);
	DDX_Control(pDX, IDC_CBO_DANGER_TYPE, m_cbo_danger_type);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	DDX_Text(pDX, IDC_DAMAGE, m_strDamage);
	DDV_MaxChars(pDX, m_strDamage, 50);
	DDX_Text(pDX, IDC_DANGER_TYPE_OTHERS, m_strDangerOther);
	DDV_MaxChars(pDX, m_strDangerOther, 50);
	DDX_Text(pDX, IDC_VALUABLES, m_strValuable);
	DDV_MaxChars(pDX, m_strValuable, 50);
	DDX_Text(pDX, IDC_TP_ID, m_strTPID);
	DDV_MaxChars(pDX, m_strTPID, 50);
	DDX_Text(pDX, IDC_OTHERS, m_strOthers);
	DDV_MaxChars(pDX, m_strOthers, 50);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1UnattendedVehiclesDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1UnattendedVehiclesDlg)
	ON_CBN_SELCHANGE(IDC_CBO_DANGER_TYPE, OnSelchangeCboDangerType)
	ON_BN_CLICKED(IDC_CLEARANCE, OnClearance)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1UnattendedVehiclesDlg message handlers


//*YL*-----------------------------------------------
BOOL CEls1UnattendedVehiclesDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}


void CEls1UnattendedVehiclesDlg::OnSelchangeCboDangerType() 
{
	CString str;
	m_cbo_danger_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow.ShowWindow(SW_SHOWNORMAL);
		m_danger_type_others.EnableWindow(TRUE);
		m_danger_type_others.SetWindowText("");
		m_danger_type_others.SetFocus();
	}
	else {
		m_danger_type_others.SetWindowText("");
		m_danger_type_others.EnableWindow(FALSE);
		m_static_arrow.ShowWindow(SW_HIDE);
	}	
}

//*YL*-----------------------------------------------

void CEls1UnattendedVehiclesDlg::RetrieveDlgData(CIRDataUnattendedVehicle *pIrUnattended)
{
	UpdateData(TRUE);
	CString sDesc;
	int nSel(-1);

	pIrUnattended->COMMENTS = m_strComments;
	pIrUnattended->DAMAGE = m_strDamage;

	nSel = m_cbo_danger_type.GetCurSel();
	if (nSel >=0)
	{
		m_cbo_danger_type.GetLBText(nSel, sDesc);
		pIrUnattended->DANGER_TYPE = GetDangerTypeID(sDesc);
	}


//	pIrUnattended->DANGER_TYPE = m_cbo_danger_type.GetCurSel();
	pIrUnattended->DANGER_TYPE_OTH = m_strDangerOther;
	pIrUnattended->VALUABLE = m_strValuable;
	pIrUnattended->CL_TP_OFFICER = m_strTPID;
	pIrUnattended->OTH = m_strOthers;
	if (bClearance)
		pIrUnattended->CL_BY_TP = 1;
	else
		pIrUnattended->CL_BY_TP = 0;
 

}

void CEls1UnattendedVehiclesDlg::SetTextField(CIRDataUnattendedVehicle *pIrUnattended)
{

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	if (pIrUnattended->DANGER_TYPE >= 0 && pIrUnattended->DANGER_TYPE <pApp->pIRHandling->IrDangerTypeBuffer.GetSize())
		sDesc = GetDangerTypeDesc(pIrUnattended->DANGER_TYPE);
	else
		sDesc = _T("");

	m_cbo_danger_type.SelectString(0, sDesc);//SetCurSel(pIrVehBreakdown->DANGER_TYPE);

	m_strComments = pIrUnattended->COMMENTS;
	m_strDamage = pIrUnattended->DAMAGE;
	
	
	 ////////////// version 6.18 /////////////////////////
	//m_cbo_danger_type.SetCurSel(pIrUnattended->DANGER_TYPE) ;
    m_strOthers = pIrUnattended->OTH;
       ////////////////////

	m_strDangerOther = pIrUnattended->DANGER_TYPE_OTH;
	m_strValuable = pIrUnattended->VALUABLE;
	m_strTPID = pIrUnattended->CL_TP_OFFICER;
	
	if (pIrUnattended->DANGER_TYPE_OTH.Compare("") != 0)
	{
		m_danger_type_others.SetWindowText(pIrUnattended->DANGER_TYPE_OTH);
		if (bOver == false)
		{
			m_danger_type_others.EnableWindow(TRUE);
		}
		else
		{
			m_danger_type_others.EnableWindow(FALSE);
		}
	}

	
	if (pIrUnattended->CL_BY_TP == 0)
	{
	//m_cClearance.Detach();
		m_cClearance.SetBitmap(green_ball.operator HBITMAP());
		bClearance = false;
	}

	if (pIrUnattended->CL_BY_TP == 1)
	{
		m_cClearance.SetBitmap(red_ball.operator HBITMAP());
		bClearance = true;
	}
	UpdateData(FALSE);
}

void CEls1UnattendedVehiclesDlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_CBO_DANGER_TYPE)->EnableWindow(flag);
	GetDlgItem(IDC_CLEARANCE)->EnableWindow(flag);
	GetDlgItem(IDC_DANGER_TYPE_OTHERS)->EnableWindow(flag);
	GetDlgItem(IDC_VALUABLES)->EnableWindow(flag);

	GetDlgItem(IDC_DAMAGE)->EnableWindow(flag);
	GetDlgItem(IDC_OTHERS)->EnableWindow(flag);
	GetDlgItem(IDC_TP_ID)->EnableWindow(flag);

}

void CEls1UnattendedVehiclesDlg::OnClearance() 
{

	bClearance = !bClearance;
	if (bClearance == true)
	{
		m_cClearance.SetBitmap(red_ball.operator HBITMAP());
	}
	else
	{   
	//	m_cClearance.Detach();
		m_cClearance.SetBitmap(green_ball.operator HBITMAP());
	}
		// TODO: Add your control notification handler code here
//	UpdateData(FALSE);
}

BOOL CEls1UnattendedVehiclesDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	red_ball.LoadBitmap(IDB_BM_RED_BALL);
	green_ball.LoadBitmap(IDB_BM_GREEN_BALL);

		// TODO: Add extra initialization here
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	
	m_cbo_danger_type.ResetContent();
	
	int nSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_danger_type.AddString(pApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC);
	}

	m_cbo_danger_type.SetCurSel(0);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

int CEls1UnattendedVehiclesDlg::GetDangerTypeID(CString sType)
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

CString CEls1UnattendedVehiclesDlg::GetDangerTypeDesc(int nID)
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

// Added by XS

int CEls1UnattendedVehiclesDlg::CreateContent(CDC *pDC, int YCoor){

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Type Of Danger" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetTypeOfDanger() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Valuables" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetValuables() );	

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Damage To Govt" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetDamageToGovt() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Clearance By TP" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetClearanceByTP() );	

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Others" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetOthers() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "TP ID" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetTP_ID() );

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

CString CEls1UnattendedVehiclesDlg::GetTypeOfDanger(){
	CString typeOfDanger;

	this->GetDlgItem(IDC_CBO_DANGER_TYPE)->GetWindowText(typeOfDanger);

	if(typeOfDanger == "Others")
		this->GetDlgItem(IDC_DANGER_TYPE_OTHERS)->GetWindowText(typeOfDanger);

	return typeOfDanger;
}

CString CEls1UnattendedVehiclesDlg::GetValuables(){
	CString valuables;

	this->GetDlgItem(IDC_VALUABLES)->GetWindowText(valuables);
	return valuables;
}

CString CEls1UnattendedVehiclesDlg::GetDamageToGovt(){
	CString damageToGovt;

	this->GetDlgItem(IDC_DAMAGE)->GetWindowText(damageToGovt);
	return damageToGovt;
}

CString CEls1UnattendedVehiclesDlg::GetClearanceByTP(){
	CString clearanceByTP;

	this->GetDlgItem(IDC_CLEARANCE)->GetWindowText(clearanceByTP);
	return clearanceByTP;
}

CString CEls1UnattendedVehiclesDlg::GetOthers(){
	CString others;
	this->GetDlgItem(IDC_OTHERS)->GetWindowText(others);
	return others;
}

CString CEls1UnattendedVehiclesDlg::GetTP_ID(){
	CString tpID;
	this->GetDlgItem(IDC_TP_ID)->GetWindowText(tpID);
	return tpID;
}

CString CEls1UnattendedVehiclesDlg::GetComments(){
	CString comments;
	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);
	return comments;
}

void CEls1UnattendedVehiclesDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}
