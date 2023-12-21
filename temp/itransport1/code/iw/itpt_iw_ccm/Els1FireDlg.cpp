// Els1FireDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "Els1FireDlg.h"
#include "IRDataAccident.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEls1FireDlg dialog
#define XSTART		150
#define XEVENT1COL	XSTART + 600
#define NEXTLINE	45

CEls1FireDlg::CEls1FireDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEls1FireDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1FireDlg)
	m_strComments = _T("");
	//}}AFX_DATA_INIT
}


void CEls1FireDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1FireDlg)
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1FireDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1FireDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1FireDlg message handlers

BOOL CEls1FireDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	// TODO: Add your specialized code here and/or call the base class
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}


}



void CEls1FireDlg::RetrieveDlgData(CIRDataFire *pIr)
{
	UpdateData(TRUE);
	pIr->COMMENTS = m_strComments;
}

void CEls1FireDlg::SetTextField(CIRDataFire *pIr)
{
	 m_strComments = pIr->COMMENTS;
	 UpdateData(FALSE);
}

int CEls1FireDlg::CreateContent(CDC *pDC, int YCoor){
	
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

CString CEls1FireDlg::GetComments(){
	CString comments;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);

	return comments;
}


void CEls1FireDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
  m_Comments.SetReadOnly(true);
}
