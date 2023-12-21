// Els1MiscellaneousDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:20
	filename: 	C:\IW\Els1MiscellaneousDlg.cpp
	file path:	C:\IW
	file base:	Els1MiscellaneousDlg
	file ext:	cpp
	author:		ZhouLiang
	modified:   Yinghe
	purpose:	
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els1MiscellaneousDlg.h"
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
// CEls1MiscellaneousDlg dialog


CEls1MiscellaneousDlg::CEls1MiscellaneousDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1MiscellaneousDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1MiscellaneousDlg)
	m_strComments = _T("");
	m_strSituation = _T("");
	//}}AFX_DATA_INIT
}


void CEls1MiscellaneousDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1MiscellaneousDlg)
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	DDX_Text(pDX, IDC_SITUATION, m_strSituation);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1MiscellaneousDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1MiscellaneousDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1MiscellaneousDlg message handlers

BOOL CEls1MiscellaneousDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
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

void CEls1MiscellaneousDlg::RetrieveDlgData(CIRDataMiscellaneous *pIrMisc)
{
	UpdateData(TRUE);

	pIrMisc->COMMENTS = m_strComments;
	pIrMisc->SITUATION = strtoul(m_strSituation,NULL,0);			//WangDa added for Misc IR for MCE version

}

void CEls1MiscellaneousDlg::SetTextField(CIRDataMiscellaneous *pIrMisc)
{
	m_strComments =pIrMisc->COMMENTS;
	m_strSituation = getSituationDescription(pIrMisc->SITUATION);			//WangDa added for Misc IR for MCE version
	UpdateData(FALSE);

}

CString CEls1MiscellaneousDlg::getSituationDescription(short situation){		//WangDa added for MCE version
	CString desc = " ";
	for (int i=0;i<pApp->pIRHandling->IrMiscSituationBuffer.GetSize();i++)
	{
		if (pApp->pIRHandling->IrMiscSituationBuffer.ElementAt(i).SOURCE_ID == situation)
			desc = pApp->pIRHandling->IrMiscSituationBuffer.ElementAt(i).SOURCE_DESC;
	}
	return desc;

}

int CEls1MiscellaneousDlg::CreateContent(CDC *pDC, int YCoor){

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

CString CEls1MiscellaneousDlg::GetComments(){
	CString comments;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);

	return comments;
}

void  CEls1MiscellaneousDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
  m_Comments.SetReadOnly(true);
}


