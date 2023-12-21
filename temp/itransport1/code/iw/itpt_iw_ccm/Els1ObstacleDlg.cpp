// Els1ObstacleDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:20
	filename: 	C:\IW\Els1ObstacleDlg.cpp
	file path:	C:\IW
	file base:	Els1ObstacleDlg
	file ext:	cpp
	author:		ZhouLiang
	modified:   Yinghe
	purpose:
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els1ObstacleDlg.h"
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
// CEls1ObstacleDlg dialog

CEls1ObstacleDlg::CEls1ObstacleDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1ObstacleDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1ObstacleDlg)
	m_strComments = _T("");
	m_strObstacle_Other = _T("");
	//}}AFX_DATA_INIT

	bOver = false;
}

void CEls1ObstacleDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1ObstacleDlg)
	DDX_Control(pDX, IDC_STATIC_ARROW, m_static_arrow);
	DDX_Control(pDX, IDC_OBSTACLE_TYPE_OTHERS, m_obstacle_type_others);
	DDX_Control(pDX, IDC_CBO_OBSTACLE_TYPE, m_cbo_obstacle_type);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	DDX_Text(pDX, IDC_OBSTACLE_TYPE_OTHERS, m_strObstacle_Other);
	DDV_MaxChars(pDX, m_strObstacle_Other, 50);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEls1ObstacleDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1ObstacleDlg)
	ON_CBN_SELCHANGE(IDC_CBO_OBSTACLE_TYPE, OnSelchangeCboObstacleType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1ObstacleDlg message handlers

//*YL*-----------------------------------------------
BOOL CEls1ObstacleDlg::OnCommand(WPARAM wParam, LPARAM lParam)
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}

void CEls1ObstacleDlg::OnSelchangeCboObstacleType()
{
	CString str;
	m_cbo_obstacle_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow.ShowWindow(SW_SHOWNORMAL);
		m_obstacle_type_others.EnableWindow(TRUE);
		m_obstacle_type_others.SetWindowText("");
		m_obstacle_type_others.SetFocus();
	}
	else {
		m_obstacle_type_others.SetWindowText("");
		m_obstacle_type_others.EnableWindow(FALSE);
		m_static_arrow.ShowWindow(SW_HIDE);
	}
}

//*YL*-----------------------------------------------

void CEls1ObstacleDlg::RetrieveDlgData(CIRDataObstacle *pIrObst)
{
	UpdateData(TRUE);
	int nSel(-1);
	CString sDesc;
	pIrObst->COMMENTS = m_strComments;
	nSel = m_cbo_obstacle_type.GetCurSel();
	m_cbo_obstacle_type.GetLBText(nSel, sDesc);
	pIrObst->OBSTACLE_TYPE = GetObstacleTypeID(sDesc);
	pIrObst->OBSTACLE_TYPE_OTH = m_strObstacle_Other;
}

void CEls1ObstacleDlg::SetTextField(CIRDataObstacle *pIrObst)
{
	CString sDesc;
	CIWApp *pApp = (CIWApp*) AfxGetApp();

	/* Set Obstacle Combo box Type */
	if (pIrObst->OBSTACLE_TYPE >= 0)
		sDesc = GetObstacleTypeDesc(pIrObst->OBSTACLE_TYPE);
	else
		sDesc = _T("");

	m_cbo_obstacle_type.SelectString(0, sDesc);//SetCurSel(pIrObst->OBSTACLE_TYPE);

	m_strComments = pIrObst->COMMENTS;

	if (pIrObst->OBSTACLE_TYPE_OTH.Compare("") != 0)
	{
		m_obstacle_type_others.SetWindowText(pIrObst->OBSTACLE_TYPE_OTH);
		if (bOver == false)
		{
			m_obstacle_type_others.EnableWindow(TRUE);
		}

		else
		{
			m_obstacle_type_others.EnableWindow(FALSE);
		}
	}

	m_strObstacle_Other = pIrObst->OBSTACLE_TYPE_OTH;
	UpdateData(FALSE);
}

void CEls1ObstacleDlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_CBO_OBSTACLE_TYPE)->EnableWindow(flag);
	GetDlgItem(IDC_OBSTACLE_TYPE_OTHERS)->EnableWindow(flag);
}

BOOL CEls1ObstacleDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	// TODO: Add extra initialization here
	CIWApp *pApp = (CIWApp*)AfxGetApp();

	m_cbo_obstacle_type.ResetContent();

	int nSize = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrObstacleTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_obstacle_type.AddString(pApp->pIRHandling->IrObstacleTypeBuffer.ElementAt(i).OBSTACLE_TYPE_DESC);
	}

	m_cbo_obstacle_type.SetCurSel(0);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

int CEls1ObstacleDlg::GetObstacleTypeID(CString sType)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	int nSize = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		sDesc = pApp->pIRHandling->IrObstacleTypeBuffer.ElementAt(i).OBSTACLE_TYPE_DESC;
		sDesc.TrimRight();
		sType.TrimRight();
		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pApp->pIRHandling->IrObstacleTypeBuffer.ElementAt(i).OBSTACLE_TYPE_ID;
			break;
		}
	}

	return nSel;
}

CString CEls1ObstacleDlg::GetObstacleTypeDesc(int nID)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	int nSize = pApp->pIRHandling->IrObstacleTypeBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->IrObstacleTypeBuffer.ElementAt(i).OBSTACLE_TYPE_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrObstacleTypeBuffer.ElementAt(i).OBSTACLE_TYPE_DESC;
			break;
		}
	}

	return sDesc;
}

int CEls1ObstacleDlg::CreateContent(CDC *pDC, int YCoor){
	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Obstacle Type" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
				  GetObstacleType() );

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

CString CEls1ObstacleDlg::GetObstacleType(){
	CString obstacle ;
	this->GetDlgItem(IDC_CBO_OBSTACLE_TYPE)->GetWindowText(obstacle);

	if(obstacle == "Others")
		this->GetDlgItem(IDC_OBSTACLE_TYPE_OTHERS)->GetWindowText(obstacle);

	return obstacle;
}

CString CEls1ObstacleDlg::GetComments(){
	CString comments;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);

	return comments;
}

void CEls1ObstacleDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}
