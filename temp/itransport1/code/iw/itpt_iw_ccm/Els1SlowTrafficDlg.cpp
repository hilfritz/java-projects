// Els1SlowTrafficDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:19
	filename: 	C:\IW\Els1SlowTrafficDlg.cpp
	file path:	C:\IW
	file base:	Els1SlowTrafficDlg
	file ext:	cpp
	author:		ZhouLiang
	modified:   Yinghe
	purpose:	
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els1SlowTrafficDlg.h"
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
// CEls1SlowTrafficDlg dialog


CEls1SlowTrafficDlg::CEls1SlowTrafficDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1SlowTrafficDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1SlowTrafficDlg)
	m_strComments = _T("");
	//}}AFX_DATA_INIT
}


void CEls1SlowTrafficDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1SlowTrafficDlg)
	DDX_Control(pDX, IDC_TRAFFIC_STATE, m_TrafficState);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1SlowTrafficDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1SlowTrafficDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1SlowTrafficDlg message handlers

BOOL CEls1SlowTrafficDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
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

void CEls1SlowTrafficDlg::RetrieveDlgData(CIRDataSlowTraffic *pIrSlowPtr)
{
	UpdateData(TRUE);

	pIrSlowPtr->COMMENTS = m_strComments;
	//pIrSlowPtr->TRAFFIC_STATE = m_TrafficState.GetCurSel();
	////////////////////ver 6.30//////////////
	int nSel(-1), nSize(-1);
	CString sDesc;
	nSel = m_TrafficState.GetCurSel();
	nSize = pApp->pIRHandling->IrTrafficStateBuffer.GetSize();

	if (nSel >=0 && nSel< nSize)
	{
		m_TrafficState.GetLBText(nSel, sDesc);
		pIrSlowPtr->TRAFFIC_STATE = GetTrafficStateID(sDesc);
	}
	////////////////////////////////////////////
}

BOOL CEls1SlowTrafficDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	int i(-1);
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	for (i = 0; i<pIWApp->pIRHandling->IrTrafficStateBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrTrafficStateBuffer.ElementAt(i).DISP_SEQ != -1)
			m_TrafficState.AddString(pIWApp->pIRHandling->IrTrafficStateBuffer.ElementAt(i).TRAFFIC_STATE_DESC);
		
	}	

	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CEls1SlowTrafficDlg::SetTextField(CIRDataSlowTraffic *pIrSlowPtr)
{
	m_strComments = pIrSlowPtr->COMMENTS;
	
    ///////////////////////ver 6.31 -> display correct traffic state /////////// 
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pIWApp->pIRHandling->IrTrafficStateBuffer.GetSize();
	if (pIrSlowPtr->TRAFFIC_STATE >= 0 && pIrSlowPtr->TRAFFIC_STATE <nSize)
		sDesc = GetTrafficStateDesc(pIrSlowPtr->TRAFFIC_STATE); 
	else
		sDesc = _T("");

	m_TrafficState.SelectString(0, sDesc);
	////////////////////////////////////////////////////////////////////////////

	//m_TrafficState.SetCurSel(pIrSlowPtr->TRAFFIC_STATE);
	UpdateData(FALSE);

}

void CEls1SlowTrafficDlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_TRAFFIC_STATE)->EnableWindow(flag);
}

int CEls1SlowTrafficDlg::CreateContent(CDC *pDC, int YCoor){

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "State Of Traffic" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetStateOfTraffic() );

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

CString CEls1SlowTrafficDlg::GetStateOfTraffic(){
	CString stateOfTraffic;	
	this->GetDlgItem(IDC_TRAFFIC_STATE)->GetWindowText(stateOfTraffic);
	return stateOfTraffic;
}

CString CEls1SlowTrafficDlg::GetComments(){
	CString comments;
	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);
	return comments;
}

void CEls1SlowTrafficDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}

///////////////////////////////ver 6.30////////////////////////////
int CEls1SlowTrafficDlg::GetTrafficStateID(CString sState)
{

	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	int nSize = pApp->pIRHandling->IrTrafficStateBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		sDesc = pApp->pIRHandling->IrTrafficStateBuffer.ElementAt(i).TRAFFIC_STATE_DESC;
		sDesc.TrimRight();
		sState.TrimRight();
		if (sDesc.CompareNoCase(sState) == 0)
		{
			nSel = pApp->pIRHandling->IrTrafficStateBuffer.ElementAt(i).TRAFFIC_STATE_ID;
			break;
		}
	}

	return nSel;
}
////////////////////////////////////////////////////////////////

///////////////////////ver 6.31 to display correct traffic state /////////// 
CString CEls1SlowTrafficDlg::GetTrafficStateDesc(int nID)
{
	CString sDesc;
	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrTrafficStateBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrTrafficStateBuffer.ElementAt(i).TRAFFIC_STATE_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrTrafficStateBuffer.ElementAt(i).TRAFFIC_STATE_DESC;
			break;
		}
	}

	return sDesc;
}
////////////////////////////////////////////////
