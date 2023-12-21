// Els1Roadworks.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "Els1Roadworks.h"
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
// CEls1Roadworks dialog

CEls1Roadworks::CEls1Roadworks(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1Roadworks::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1Roadworks)
	m_strContractorName = _T("");
	m_strSuperName = _T("");
	m_strSuperNo = _T("");
	m_strWorkPermitNo = _T("");
	m_strComments = _T("");
	m_strRoadWkOthers = _T("");
	//}}AFX_DATA_INIT

	bOver = false;
}

void CEls1Roadworks::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1Roadworks)
	DDX_Control(pDX, IDC_ROADWORK_TYPE_OTHERS, m_roadwork_type_others);
	DDX_Control(pDX, IDC_STATIC_ARROW, m_static_arrow);
	DDX_Control(pDX, IDC_CBO_ROADWORK_TYPE, m_cbo_roadwork_type);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_CONTRACTOR_NAME, m_strContractorName);
	DDV_MaxChars(pDX, m_strContractorName, 50);
	DDX_Text(pDX, IDC_SUPER_NAME, m_strSuperName);
	DDV_MaxChars(pDX, m_strSuperName, 50);
	DDX_Text(pDX, IDC_SUPER_NO, m_strSuperNo);
	DDV_MaxChars(pDX, m_strSuperNo, 10);
	DDX_Text(pDX, IDC_WORK_PERMIT_NO, m_strWorkPermitNo);
	DDV_MaxChars(pDX, m_strWorkPermitNo, 20);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	DDX_Text(pDX, IDC_ROADWORK_TYPE_OTHERS, m_strRoadWkOthers);
	DDV_MaxChars(pDX, m_strRoadWkOthers, 50);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEls1Roadworks, CDialog)
	//{{AFX_MSG_MAP(CEls1Roadworks)
	ON_CBN_SELCHANGE(IDC_CBO_ROADWORK_TYPE, OnSelchangeCboRoadworkType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1Roadworks message handlers

//*YL*-----------------------------------------------
BOOL CEls1Roadworks::OnCommand(WPARAM wParam, LPARAM lParam)
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}

void CEls1Roadworks::OnSelchangeCboRoadworkType()
{
	CString str;
	m_cbo_roadwork_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow.ShowWindow(SW_SHOWNORMAL);
		m_roadwork_type_others.EnableWindow(TRUE);
		m_roadwork_type_others.SetWindowText("");
		m_roadwork_type_others.SetFocus();
	}
	else {
		m_roadwork_type_others.SetWindowText("");
		m_roadwork_type_others.EnableWindow(FALSE);
		m_static_arrow.ShowWindow(SW_HIDE);
	}
}

void CEls1Roadworks::RetrieveDlgData(CIRDataRoadWork *pIrRdWrk)
{
	UpdateData(TRUE);
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	int nSel(-1), nSize(-1);
	CString sDesc;

	pIrRdWrk->COMMENTS = m_strComments;
	pIrRdWrk->CONTRACT_COMPANY = m_strContractorName;
	pIrRdWrk->SITE_SUPER_NAME = m_strSuperName;
	pIrRdWrk->SITE_SUPER_NO = m_strSuperNo;
	pIrRdWrk->WK_PERMIT_NO = m_strWorkPermitNo;
	
	nSel = m_cbo_roadwork_type.GetCurSel();
	nSize = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();

	if (nSel >=0 && nSel< nSize)
	{
		m_cbo_roadwork_type.GetLBText(nSel, sDesc);
		pIrRdWrk->RD_WK_TYPE = GetRdWkTypeID(sDesc);
	} else {
		pIrRdWrk->RD_WK_TYPE = 7;
	}

	pIrRdWrk->RD_WK_TYPE_DESC = m_strRoadWkOthers;
}

void CEls1Roadworks::SetTextField(CIRDataRoadWork *pIrRdWrk)
{
	CString sDesc;
	CIWApp *pApp = (CIWApp*) AfxGetApp();

	m_strComments = pIrRdWrk->COMMENTS;
	m_strContractorName = pIrRdWrk->CONTRACT_COMPANY;
	m_strSuperName = pIrRdWrk->SITE_SUPER_NAME ;
	m_strSuperNo = pIrRdWrk->SITE_SUPER_NO;
	m_strWorkPermitNo = pIrRdWrk->WK_PERMIT_NO;

	int nSize = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();
	if (pIrRdWrk->RD_WK_TYPE >= 0 && pIrRdWrk->RD_WK_TYPE <nSize)
		sDesc = GetRdwkDesc(pIrRdWrk->RD_WK_TYPE);
	else
		sDesc = _T("");

	m_cbo_roadwork_type.SelectString(0, sDesc);//SetCurSel(pIrObst->OBSTACLE_TYPE);

	if (pIrRdWrk->RD_WK_TYPE_DESC.Compare("") != 0)
	{
		m_roadwork_type_others.SetWindowText(pIrRdWrk->RD_WK_TYPE_DESC);
		if (bOver == false)
		{
			m_roadwork_type_others.EnableWindow(TRUE);
		}
		else
		{
			m_roadwork_type_others.EnableWindow(FALSE);
		}
	}

//	m_cbo_roadwork_type.SetCurSel(pIrRdWrk->RD_WK_TYPE);
	m_strRoadWkOthers = pIrRdWrk->RD_WK_TYPE_DESC;

	UpdateData(FALSE);
}

void CEls1Roadworks::DisableEditFields(BOOL flag)
{
	m_cbo_roadwork_type.EnableWindow(flag);
	m_roadwork_type_others.EnableWindow(flag);
	GetDlgItem(IDC_CONTRACTOR_NAME)->EnableWindow(flag);
	GetDlgItem(IDC_SUPER_NAME)->EnableWindow(flag);
	GetDlgItem(IDC_WORK_PERMIT_NO)->EnableWindow(flag);
	GetDlgItem(IDC_SUPER_NO)->EnableWindow(flag);
}

BOOL CEls1Roadworks::OnInitDialog()
{
	CDialog::OnInitDialog();

	// TODO: Add extra initialization here
	CIWApp *pApp = (CIWApp*)AfxGetApp();

	m_cbo_roadwork_type.ResetContent();

	int nSize = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrRdwkTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_roadwork_type.AddString(pApp->pIRHandling->IrRdwkTypeBuffer.ElementAt(i).RDWK_TYPE_DESC);
	}	// TODO: Add extra initialization here

	//m_cbo_roadwork_type.SetCurSel(0);				WangDa modified for bug fix

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

int CEls1Roadworks::GetRdWkTypeID(CString sType)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	int nSize = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		sDesc = pApp->pIRHandling->IrRdwkTypeBuffer.ElementAt(i).RDWK_TYPE_DESC;
		sDesc.TrimRight();
		sType.TrimRight();
		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pApp->pIRHandling->IrRdwkTypeBuffer.ElementAt(i).RDWK_TYPE_ID;
			break;
		}
	}

	return nSel;
}

CString CEls1Roadworks::GetRdwkDesc(int nID)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pApp->pIRHandling->IrRdwkTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrRdwkTypeBuffer.ElementAt(i).RDWK_TYPE_ID == nID)
		{
			sDesc = sDesc = pApp->pIRHandling->IrRdwkTypeBuffer.ElementAt(i).RDWK_TYPE_DESC;;
			break;
		}
	}

	return sDesc;
}

int CEls1Roadworks::CreateContent(CDC *pDC, int YCoor){
	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Roadwork Type" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
				  GetRoadWorkType() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Contractor Name" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
				  GetContractorName() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Work Permit No." );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
				  GetWorkPermitNO() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Supervisor's Name" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
				  GetSupervisorName() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Supervisor's HP No." );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
				  GetSupervisorHPNo() );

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

CString CEls1Roadworks::GetComments(){
	CString comments;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);

	return comments;
}

CString CEls1Roadworks::GetRoadWorkType(){
	CString roadWorkType;

	this->GetDlgItem(IDC_CBO_ROADWORK_TYPE)->GetWindowText(roadWorkType);
	if(roadWorkType == "Others")
		this->GetDlgItem(IDC_ROADWORK_TYPE_OTHERS)->GetWindowText(roadWorkType);
	return roadWorkType;
}

CString CEls1Roadworks::GetContractorName(){
	CString contractorName;
	this->GetDlgItem(IDC_CONTRACTOR_NAME)->GetWindowText(contractorName);

	return contractorName;
}

CString CEls1Roadworks::GetWorkPermitNO(){
	CString workPermitNo;

	this->GetDlgItem(IDC_WORK_PERMIT_NO)->GetWindowText(workPermitNo);
	return workPermitNo;
}

CString CEls1Roadworks::GetSupervisorName(){
	CString name;

	this->GetDlgItem(IDC_SUPER_NAME)->GetWindowText(name);
	return name;
}

CString CEls1Roadworks::GetSupervisorHPNo(){
	CString hpNo;

	this->GetDlgItem(IDC_SUPER_NO)->GetWindowText(hpNo);
	return hpNo;
}

void CEls1Roadworks::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}

