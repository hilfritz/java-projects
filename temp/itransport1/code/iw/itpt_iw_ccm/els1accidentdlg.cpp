// Els1AccidentDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:20
	filename: 	C:\IW\els1accidentdlg.cpp
	file path:	C:\IW
	file base:	els1accidentdlg
	file ext:	cpp
	author:		ZhouLiang
	modified:   Yinghe
	purpose:	
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "Els1AccidentDlg.h"
//#include "IWDoc.h"
//#include "IWView.h"
#include "IWErrorLog.h" 
#include "MainFrm.h"
#include "SvrConnectedSock.h"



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
// CEls1AccidentDlg dialog


CEls1AccidentDlg::CEls1AccidentDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1AccidentDlg::IDD, pParent)
{
	
	//{{AFX_DATA_INIT(CEls1AccidentDlg)
	m_nSerious = 0;
	m_nFatal = 0;
	m_nSlight = 0;
	m_strComments = _T("");
	m_strDamage = _T("");
	m_sDangerTypeOther = _T("");
	m_sAccidentTypeOther = _T("");

	//m_nVeh = 0; //add 2007-09-07 MJR-62 by H.B.
	//}}AFX_DATA_INIT

	bOver = false;
}

void CEls1AccidentDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1AccidentDlg)
	DDX_Control(pDX, IDC_NB_VEH, m_nbOfVeh);
	DDX_Control(pDX, IDC_ROAD_STATE, m_RoadState);
	DDX_Control(pDX, IDC_STATIC_ARROW_DT, m_static_arrow_dt);
	DDX_Control(pDX, IDC_STATIC_ARROW_AT, m_static_arrow_at);
	DDX_Control(pDX, IDC_DANGER_TYPE_OTHERS, m_danger_type_others);
	DDX_Control(pDX, IDC_ACCIDENT_TYPE_OTHERS, m_accident_type_others);
	DDX_Control(pDX, IDC_CBO_DANGER_TYPE, m_cbo_danger_type);
	DDX_Control(pDX, IDC_CBO_ACCIDENT_TYPE, m_cbo_accident_type);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_SERIOUS, m_nSerious);
	DDV_MinMaxInt(pDX, m_nSerious, 0, 99);
	DDX_Text(pDX, IDC_FATAL, m_nFatal);
	DDV_MinMaxInt(pDX, m_nFatal, 0, 99);
	DDX_Text(pDX, IDC_SLIGHT, m_nSlight);
	DDV_MinMaxInt(pDX, m_nSlight, 0, 99);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	DDX_Text(pDX, IDC_DAMAGE, m_strDamage);
	DDV_MaxChars(pDX, m_strDamage, 50);
	DDX_Text(pDX, IDC_DANGER_TYPE_OTHERS, m_sDangerTypeOther);
	DDV_MaxChars(pDX, m_sDangerTypeOther, 50);
	DDX_Text(pDX, IDC_ACCIDENT_TYPE_OTHERS, m_sAccidentTypeOther);
	DDV_MaxChars(pDX, m_sAccidentTypeOther, 20);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1AccidentDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1AccidentDlg)
	ON_CBN_SELCHANGE(IDC_CBO_ACCIDENT_TYPE, OnSelchangeCboAccidentType)
	ON_CBN_SELCHANGE(IDC_CBO_DANGER_TYPE, OnSelchangeCboDangerType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1AccidentDlg message handlers



BOOL CEls1AccidentDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	//---state of roadway ---------------------------------------------
	int i(-1);
	
	for (i = 0; i<pIWApp->pIRHandling->IrRoadStateBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrRoadStateBuffer.ElementAt(i).DISP_SEQ != -1)
			m_RoadState.AddString(pIWApp->pIRHandling->IrRoadStateBuffer.ElementAt(i).ROAD_STATE_DESC);
	}

	m_RoadState.SetCurSel(0);
	
	for (i=0; i<pIWApp->pIRHandling->IrAccTypeBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrAccTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_accident_type.AddString(pIWApp->pIRHandling->IrAccTypeBuffer.ElementAt(i).ACC_TYPE_DESC);
	}

	m_cbo_accident_type.SetCurSel(0);

	for (i=0;i<pIWApp->pIRHandling->IrDangerTypeBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DISP_SEQ != -1)
			m_cbo_danger_type.AddString(pIWApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC);
	}

	m_cbo_danger_type.SetCurSel(0);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


//*YL*-----------------------------------------------
BOOL CEls1AccidentDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}


void CEls1AccidentDlg::OnSelchangeCboAccidentType() 
{
	CString str;
	m_cbo_accident_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow_at.ShowWindow(SW_SHOWNORMAL);
		m_accident_type_others.EnableWindow(TRUE);
		m_accident_type_others.SetWindowText("");
		m_accident_type_others.SetFocus();
	}
	else {
		m_accident_type_others.SetWindowText("");
		m_accident_type_others.EnableWindow(FALSE);
		m_static_arrow_at.ShowWindow(SW_HIDE);
	}	
}


void CEls1AccidentDlg::OnSelchangeCboDangerType() 
{
	CString str;
	m_cbo_danger_type.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow_dt.ShowWindow(SW_SHOWNORMAL);
		m_danger_type_others.EnableWindow(TRUE);
		m_danger_type_others.SetWindowText("");
		m_danger_type_others.SetFocus();
	}
	else {
		m_danger_type_others.SetWindowText("");
		m_danger_type_others.EnableWindow(FALSE);
		m_static_arrow_dt.ShowWindow(SW_HIDE);
	}	
}

void CEls1AccidentDlg::RetrieveDlgData(CIRDataAccident *pIrAccidentPtr)
{
	UpdateData(TRUE);

	CString sDesc;
	int nSel(-1);
	pIrAccidentPtr->FATAL_NO = m_nFatal;
	pIrAccidentPtr->SERIOUS_NO = m_nSerious;
	pIrAccidentPtr->SLIGHT_NO = m_nSlight;
	//pIrAccidentPtr->VEHICLE_NO = m_nVeh; //add 2007-09-07 MJR-62 by H.B.
	if (m_nbOfVeh.GetCheck() == BST_CHECKED)
		pIrAccidentPtr->NO_OF_VEH = 2;
	else
		pIrAccidentPtr->NO_OF_VEH = 1;

	nSel = m_RoadState.GetCurSel();
	if (nSel >= 0)
	{
		m_RoadState.GetLBText(nSel, sDesc);
		pIrAccidentPtr->ROAD_STATE = GetRoadStateID(sDesc);
	}


	nSel = m_cbo_accident_type.GetCurSel();
	if (nSel >= 0)
	{
		m_cbo_accident_type.GetLBText(nSel, sDesc);
		pIrAccidentPtr->ACC_TYPE = GetAccidentTypeID(sDesc);
	}

	nSel = m_cbo_danger_type.GetCurSel();
	if (nSel >= 0)
	{
		m_cbo_danger_type.GetLBText(nSel, sDesc);
		pIrAccidentPtr->DANGER_TYPE = GetDangerTypeID(sDesc);
	}


	m_accident_type_others.GetWindowText(pIrAccidentPtr->ACC_TYPE_OTH);

	m_danger_type_others.GetWindowText(pIrAccidentPtr->DANGER_TYPE_OTH);
	pIrAccidentPtr->DAMAGE = m_strDamage;
	pIrAccidentPtr->COMMENTS = m_strComments;
}

void CEls1AccidentDlg::SetTextField(CIRDataAccident *pIrAccidentPtr)
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CString sDesc;
	m_nFatal = pIrAccidentPtr->FATAL_NO;
	m_nSerious = pIrAccidentPtr->SERIOUS_NO;
	m_nSlight = pIrAccidentPtr->SLIGHT_NO;
	if (pIrAccidentPtr->NO_OF_VEH == 2)
		m_nbOfVeh.SetCheck(BST_CHECKED);
	else
		m_nbOfVeh.SetCheck(BST_UNCHECKED);

	//m_nVeh = pIrAccidentPtr->VEHICLE_NO; // add 2007-09-07 MJR-62 by H.B.

	/* Set Road State Combo box field */
	int nSize = pApp->pIRHandling->IrRoadStateBuffer.GetSize();
	//if (pIrAccidentPtr->ROAD_STATE >= 0 && pIrAccidentPtr->ROAD_STATE <nSize)/* ver 6.33 - road state */
	if (pIrAccidentPtr->ROAD_STATE >= 0)	
		sDesc = GetRoadStateDesc(pIrAccidentPtr->ROAD_STATE);
	else
		sDesc = _T("");

	m_RoadState.SelectString(0, sDesc); //SetCurSel(pIrAccidentPtr->ROAD_STATE);

	/* Set Accident Type combo box field, set text */
	nSize = pApp->pIRHandling->IrAccTypeBuffer.GetSize();
	//if (pIrAccidentPtr->ACC_TYPE >= 0 && pIrAccidentPtr->ACC_TYPE < nSize) /* ver 6.33 - Acc Type */
	if (pIrAccidentPtr->ACC_TYPE >= 0)
		sDesc = GetAccidentTypeDesc(pIrAccidentPtr->ACC_TYPE);
	else
		sDesc = _T("");
	m_cbo_accident_type.SelectString(0, sDesc); //SetCurSel(pIrAccidentPtr->ACC_TYPE);

	/* Set Danger Type combo box field, set text */
	nSize = pApp->pIRHandling->IrDangerTypeBuffer.GetSize();
	//if(pIrAccidentPtr->DANGER_TYPE >=0 && pIrAccidentPtr->DANGER_TYPE < nSize)/* ver 6.33 -  Danger Type */
	if(pIrAccidentPtr->DANGER_TYPE >=0)
		sDesc = GetDangerTypeDesc(pIrAccidentPtr->DANGER_TYPE);
	else
		sDesc = _T("");

	m_cbo_danger_type.SelectString(0, sDesc); //SetCurSel(pIrAccidentPtr->DANGER_TYPE);
	
	
	m_strComments = pIrAccidentPtr->COMMENTS;
	if (pIrAccidentPtr->ACC_TYPE_OTH.Compare("") != 0)
	{
		m_accident_type_others.SetWindowText(pIrAccidentPtr->ACC_TYPE_OTH);
		if (bOver == false)
		{
			m_accident_type_others.EnableWindow(TRUE);
		}
		else
		{
			m_accident_type_others.EnableWindow(FALSE);
		}
	}
	
	m_strDamage = pIrAccidentPtr->DAMAGE;
	if (pIrAccidentPtr->DANGER_TYPE_OTH.Compare("") != 0)
	{
		m_danger_type_others.SetWindowText(pIrAccidentPtr->DANGER_TYPE_OTH);
		if (bOver == false)
		{
			m_danger_type_others.EnableWindow(TRUE);
		}
		else{
			m_danger_type_others.EnableWindow(FALSE);
		}
	}

	//version 6.37
	m_sDangerTypeOther = pIrAccidentPtr->DANGER_TYPE_OTH;
	//////
	UpdateData(FALSE);

}

void CEls1AccidentDlg::DisableEditFields(BOOL flag)
{
	m_RoadState.EnableWindow(flag);
	m_cbo_accident_type.EnableWindow(flag);
	m_cbo_danger_type.EnableWindow(flag);
	m_accident_type_others.EnableWindow(flag);
	m_danger_type_others.EnableWindow(flag);
	GetDlgItem(IDC_DAMAGE)->EnableWindow(flag);
	GetDlgItem(IDC_SLIGHT)->EnableWindow(flag);
	GetDlgItem(IDC_SERIOUS)->EnableWindow(flag);
	GetDlgItem(IDC_FATAL)->EnableWindow(flag);
	//GetDlgItem(IDC_VEH)->EnableWindow(flag); // add 2007-09-07 MJR-62 by H.B.
}

void CEls1AccidentDlg::DisableComments(BOOL flag)
{ 
    //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	 m_Comments.SetReadOnly(true);
}


int CEls1AccidentDlg::GetRoadStateID(CString sType)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	sType.TrimRight();
	for (int i = 0; i<pIWApp->pIRHandling->IrRoadStateBuffer.GetSize();i++)
	{
		sDesc = pIWApp->pIRHandling->IrRoadStateBuffer.ElementAt(i).ROAD_STATE_DESC;
		sDesc.TrimRight();
		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pIWApp->pIRHandling->IrRoadStateBuffer.ElementAt(i).ROAD_STATE_ID;
			break;
		}
	}
	

	return nSel;
}

int CEls1AccidentDlg::GetAccidentTypeID(CString sType)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	sType.TrimRight();
	
	for (int i=0; i<pIWApp->pIRHandling->IrAccTypeBuffer.GetSize();i++)
	{
		sDesc = pIWApp->pIRHandling->IrAccTypeBuffer.ElementAt(i).ACC_TYPE_DESC;
		sDesc.TrimRight();

		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pIWApp->pIRHandling->IrAccTypeBuffer.ElementAt(i).ACC_TYPE_ID;
			break;
		}
	}

	return nSel;
}

int CEls1AccidentDlg::GetDangerTypeID(CString sType)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	int nSel(-1);
	sType.TrimRight();
	
	for (int i=0;i<pIWApp->pIRHandling->IrDangerTypeBuffer.GetSize();i++)
	{
		sDesc = pIWApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC;
		sDesc.TrimRight();

		if (sDesc.CompareNoCase(sType) == 0)
		{
			nSel = pIWApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_ID;
			break;
		}
	}
	
	return nSel;
}


CString CEls1AccidentDlg::GetAccidentTypeDesc(int nID)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	
	for (int i=0; i<pIWApp->pIRHandling->IrAccTypeBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrAccTypeBuffer.ElementAt(i).ACC_TYPE_ID == nID)
		{
			sDesc = pIWApp->pIRHandling->IrAccTypeBuffer.ElementAt(i).ACC_TYPE_DESC;
			break;
		}
	}

	return sDesc;
}

CString CEls1AccidentDlg::GetDangerTypeDesc(int nID)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	
	for (int i=0;i<pIWApp->pIRHandling->IrDangerTypeBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_ID == nID)
		{
			sDesc = pIWApp->pIRHandling->IrDangerTypeBuffer.ElementAt(i).DANGER_TYPE_DESC;
			break;
		}
	}
	
	return sDesc;
}

CString CEls1AccidentDlg::GetRoadStateDesc(int nID)
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();
	CString sDesc;
	
	for (int i = 0; i<pIWApp->pIRHandling->IrRoadStateBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrRoadStateBuffer.ElementAt(i).ROAD_STATE_ID == nID)
		{
			sDesc = pIWApp->pIRHandling->IrRoadStateBuffer.ElementAt(i).ROAD_STATE_DESC;
			break;
		}
	}

	return sDesc;
}

//added by XS
int CEls1AccidentDlg::CreateContent(CDC *pDC, int YCoor){	
	
	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "State Of Road Way" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetStateOfRoadWay() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Accident Type" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetAccidentType() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Type Of Danger" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetTypeOfDanger() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Damage To Govt" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetDamageToGovt() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Severity Slight" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetSeveritySlight() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Severity Serious" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetSeveritySerious() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Severity Fatal" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetSeverityFatal() );

	// add 2007-09-07 MJR-62 by H.B.
	//YCoor -= NEXTLINE;
	//pDC->TextOut( XSTART, YCoor, "Vehicle Involved" );
	//pDC->TextOut( XEVENT1COL, YCoor, ": " + 
	//			  GetVehicleInvolved() );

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

CString CEls1AccidentDlg::GetStateOfRoadWay(){
	CString stateOfRoadWay;
	this->GetDlgItem(IDC_ROAD_STATE)->GetWindowText(stateOfRoadWay);
	return stateOfRoadWay;
}

CString CEls1AccidentDlg::GetAccidentType(){
	CString accidentType;
	
	this->GetDlgItem(IDC_CBO_ACCIDENT_TYPE)->GetWindowText(accidentType);
	if(accidentType == "Others")
		this->GetDlgItem(IDC_ACCIDENT_TYPE_OTHERS)->GetWindowText(accidentType);

	return accidentType;
}

CString CEls1AccidentDlg::GetTypeOfDanger(){
	CString typeOfDanager;

	this->GetDlgItem(IDC_CBO_DANGER_TYPE)->GetWindowText(typeOfDanager);

	if(typeOfDanager == "Others")
		this->GetDlgItem(IDC_DANGER_TYPE_OTHERS)->GetWindowText(typeOfDanager);

	return typeOfDanager;
}

CString CEls1AccidentDlg::GetSeveritySlight(){
	CString slight;

	this->GetDlgItem(IDC_SLIGHT)->GetWindowText(slight);

	return slight;
}

CString CEls1AccidentDlg::GetSeveritySerious(){
	CString serious;

	this->GetDlgItem(IDC_SERIOUS)->GetWindowText(serious);

	return serious;
}

CString CEls1AccidentDlg::GetSeverityFatal(){
	CString fatal;

	this->GetDlgItem(IDC_FATAL)->GetWindowText(fatal);

	return fatal;
}

CString CEls1AccidentDlg::GetComments(){
	CString comments ;

	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);
	
	return comments;
}

CString CEls1AccidentDlg::GetDamageToGovt(){
	CString damageToGovt ;

	this->GetDlgItem(IDC_DAMAGE)->GetWindowText(damageToGovt);

	return damageToGovt;
}

CString CEls1AccidentDlg::GetVehicleInvolved(){
	CString veh;

	this->GetDlgItem(IDC_VEH)->GetWindowText(veh);

	return veh;
}





