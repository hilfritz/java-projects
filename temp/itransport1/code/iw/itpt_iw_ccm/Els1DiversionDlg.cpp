// Els1DiversionDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:17
	filename: 	C:\IW\Els1DiversionDlg.cpp
	file path:	C:\IW
	file base:	Els1DiversionDlg
	file ext:	cpp
	author:		Zhou Liang
	modified:   Yinghe
	purpose:	
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els1DiversionDlg.h"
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
// CEls1DiversionDlg dialog


CEls1DiversionDlg::CEls1DiversionDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1DiversionDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1DiversionDlg)
	m_strComments = _T("");
	//}}AFX_DATA_INIT
}


void CEls1DiversionDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1DiversionDlg)
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1DiversionDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1DiversionDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1DiversionDlg message handlers

BOOL CEls1DiversionDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	//*YL*-----------------------------------------------
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
	//*YL*-----------------------------------------------
}

void CEls1DiversionDlg::RetrieveDlgData(CIRDataDiversion *pIrDiv)
{
	UpdateData(TRUE);
	pIrDiv->COMMENTS = m_strComments;
}

void CEls1DiversionDlg::SetTextField(CIRDataDiversion *pIrDiv)
{
	 m_strComments = pIrDiv->COMMENTS;
	 UpdateData(FALSE);
}

int CEls1DiversionDlg::CreateContent(CDC *pDC, int YCoor){
	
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

CString CEls1DiversionDlg::GetComments(){
	CString comments;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);

	return comments;
}

void CEls1DiversionDlg::DisableComments(BOOL flag)
{
    //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
    m_Comments.SetReadOnly(true);
}
