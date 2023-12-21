// Els1PlantFailureDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "Els1PlantFailureDlg.h"
#include "IRDataAccident.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEls1PlantFailureDlg dialog
#define XSTART		150
#define XEVENT1COL	XSTART + 600
#define NEXTLINE	45

CEls1PlantFailureDlg::CEls1PlantFailureDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEls1PlantFailureDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1PlantFailureDlg)
	m_strComments = _T("");
	//}}AFX_DATA_INIT
}


void CEls1PlantFailureDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1PlantFailureDlg)
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Control(pDX, IDC_CBO_PLANTFAILURE_TYPE, m_cbo_plantfailure_type);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1PlantFailureDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1PlantFailureDlg)
	ON_CBN_SELCHANGE(IDC_CBO_PLANTFAILURE_TYPE, OnSelchangeCboPlantfailureType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1PlantFailureDlg message handlers

BOOL CEls1PlantFailureDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	// TODO: Add your specialized code here and/or call the base class
	
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}

}



void CEls1PlantFailureDlg::RetrieveDlgData(CIRDataPlantFailure *pIr)
{
	UpdateData(TRUE);
	pIr->COMMENTS = m_strComments;

   
	int nSel(-1);
	CString sDesc;
	
	nSel = m_cbo_plantfailure_type.GetCurSel();
	m_cbo_plantfailure_type.GetLBText(nSel, sDesc);
	pIr->failure_type = GetPlantFailureID(sDesc);



}

void CEls1PlantFailureDlg::SetTextField(CIRDataPlantFailure *pIr)
{     	
	CString sDesc;
	CIWApp *pApp = (CIWApp*) AfxGetApp();

	/* Set Plant Failure Combo box Type */ 
	if (pIr->failure_type >= 0)
		sDesc = GetPlantFailureDesc(pIr->failure_type);
	else
		sDesc = _T("");

	m_cbo_plantfailure_type.SelectString(0, sDesc); 
	  
	 m_strComments = pIr->COMMENTS;
	 UpdateData(FALSE);
}


int CEls1PlantFailureDlg::GetPlantFailureID(CString sType)
{


	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	int nSize = pApp->pIRHandling->IrPlantFailureBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		sDesc = pApp->pIRHandling->IrPlantFailureBuffer.ElementAt(i).TYPE_DESC;
		sDesc.TrimRight();
		sType.TrimRight();
		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pApp->pIRHandling->IrPlantFailureBuffer.ElementAt(i).Failure_TYPE_ID;
			break;
		}
	}

	return nSel;
}


int CEls1PlantFailureDlg::CreateContent(CDC *pDC, int YCoor){
	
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

CString CEls1PlantFailureDlg::GetComments(){
	CString comments;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);

	return comments;
}

BOOL CEls1PlantFailureDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	
	m_cbo_plantfailure_type.ResetContent();
	
	int nSize = pApp->pIRHandling->IrPlantFailureBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		m_cbo_plantfailure_type.AddString(pApp->pIRHandling->IrPlantFailureBuffer.ElementAt(i).TYPE_DESC);
	}

	m_cbo_plantfailure_type.SetCurSel(0);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CEls1PlantFailureDlg::OnSelchangeCboPlantfailureType() 
{
	// TODO: Add your control notification handler code here

}


CString CEls1PlantFailureDlg::GetPlantFailureDesc(int nID)
{

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pApp->pIRHandling->IrPlantFailureBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrPlantFailureBuffer.ElementAt(i).Failure_TYPE_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrPlantFailureBuffer.ElementAt(i).TYPE_DESC;
			break;
		}
	}

	return sDesc;
}

void CEls1PlantFailureDlg::DisableEditFields(BOOL flag)
{

	GetDlgItem(IDC_CBO_PLANTFAILURE_TYPE)->EnableWindow(flag);

}

void CEls1PlantFailureDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}
