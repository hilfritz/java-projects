// Els1WeatherDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "Els1WeatherDlg.h"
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
// CEls1WeatherDlg dialog


CEls1WeatherDlg::CEls1WeatherDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CEls1WeatherDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls1WeatherDlg)
	m_strComments = _T("");
	//}}AFX_DATA_INIT
}


void CEls1WeatherDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls1WeatherDlg)
	DDX_Control(pDX, IDC_VISIBILITY, m_Visibility);
	DDX_Control(pDX, IDC_OPINION, m_Opinion);
	DDX_Control(pDX, IDC_WEATHER_EVENT, m_WeatherEvent);
	DDX_Control(pDX, IDC_WEATHER_DETAIL, m_WeatherDetail);
	DDX_Control(pDX, IDC_COMMENTS, m_Comments);
	DDX_Text(pDX, IDC_COMMENTS, m_strComments);
	DDV_MaxChars(pDX, m_strComments, 4000);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEls1WeatherDlg, CDialog)
	//{{AFX_MSG_MAP(CEls1WeatherDlg)
	ON_CBN_SELCHANGE(IDC_WEATHER_EVENT, OnSelchangeWeatherEvent)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls1WeatherDlg message handlers

BOOL CEls1WeatherDlg::OnCommand(WPARAM wParam, LPARAM lParam) 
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

void CEls1WeatherDlg::RetrieveDlgData(CIRDataWeather *pIrWeatherPtr)
{
	UpdateData(TRUE);
	int nSel(-1);
	CString sDesc;
	pIrWeatherPtr->COMMENTS = m_strComments;
	nSel = m_WeatherEvent.GetCurSel();
	m_WeatherEvent.GetLBText(nSel, sDesc);
	pIrWeatherPtr->WEATHER_EVENT = GetWeatherEventID(sDesc);

	nSel = m_WeatherDetail.GetCurSel();
	if (nSel >=0 )
	{
		m_WeatherDetail.GetLBText(nSel, sDesc);
		pIrWeatherPtr->WEATHER_DETAIL = GetWeatherDetailID(sDesc);
	}


	nSel = m_Opinion.GetCurSel();
	m_Opinion.GetLBText(nSel, sDesc);
	pIrWeatherPtr->OPINION = GetOpinionID(sDesc);

	nSel = m_Visibility.GetCurSel();
	m_Visibility.GetLBText(nSel, sDesc);
	pIrWeatherPtr->VISIBILITY = GetVisbilityID(sDesc);
}

BOOL CEls1WeatherDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	//////////Clear contents first before insert,
	m_WeatherEvent.ResetContent();
	m_Opinion.ResetContent();
	m_Visibility.ResetContent();


	int i(-1);
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	for (i = 0; i<pIWApp->pIRHandling->IrWeatherEventBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).DISP_SEQ != -1)
			m_WeatherEvent.AddString(pIWApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_DESC);
	}	

	m_WeatherEvent.SetCurSel(0);
	
	for (int j = 0; j<pIWApp->pIRHandling->IrWeatherDetailBuffer.GetSize();j++)
	{
		if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_EVENT_ID == 0)
		{
			if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).DISP_SEQ != -1)
			{
				m_WeatherDetail.AddString(pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_DETAIL_DESC);
			}
		}
	}
	
	m_WeatherDetail.SetCurSel(0);
	
	for (i = 0; i<pIWApp->pIRHandling->IrOpinionBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrOpinionBuffer.ElementAt(i).DISP_SEQ != -1)
			m_Opinion.AddString(pIWApp->pIRHandling->IrOpinionBuffer.ElementAt(i).OPINION_DESC);
	}	

	m_Opinion.SetCurSel(0);

	for (i = 0; i<pIWApp->pIRHandling->IrVisibilityBuffer.GetSize();i++)
	{
		if (pIWApp->pIRHandling->IrVisibilityBuffer.ElementAt(i).DISP_SEQ != -1)
			m_Visibility.AddString(pIWApp->pIRHandling->IrVisibilityBuffer.ElementAt(i).VISIBILITY_DESC);
	}	

	m_Visibility.SetCurSel(0);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CEls1WeatherDlg::OnSelchangeWeatherEvent() 
{
	CString sTemp;
	int nSel(-1);
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();

	int nCount (0);
	m_WeatherEvent.GetWindowText(sTemp);

	m_WeatherDetail.ResetContent();
	
	for (int i = 0; i<pIWApp->pIRHandling->IrWeatherEventBuffer.GetSize();i++)
	{
		if (sTemp.CompareNoCase(pIWApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_DESC) == 0)
		{
			nSel = pIWApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_ID; 
			break;
		}
	}
	
	for (int j = 0; j<pIWApp->pIRHandling->IrWeatherDetailBuffer.GetSize();j++)
	{
		if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_EVENT_ID == nSel)
		{
			if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).DISP_SEQ != -1)
			{
				nCount++;
		//		m_WeatherDetail.AddString(pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_DETAIL_DESC);
			}
		}
	}

	if (nCount ==0 ) // no detail record available for the selected weather event
	{
		m_WeatherDetail.EnableWindow(FALSE);
	}

	else
	{
		m_WeatherDetail.EnableWindow(TRUE);
		for ( j = 0; j<pIWApp->pIRHandling->IrWeatherDetailBuffer.GetSize();j++)
		{
			if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_EVENT_ID == nSel)
			{
				if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).DISP_SEQ != -1)
				{
					m_WeatherDetail.AddString(pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_DETAIL_DESC);
				}
			}
		}

		m_WeatherDetail.SetCurSel(0);
		
	}
	
}

void CEls1WeatherDlg::SetTextField(CIRDataWeather *pIrWeatherPtr)
{
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CString sDesc;

	m_strComments = pIrWeatherPtr->COMMENTS;

	/* Set Weather event combo box, */
	int nSize = pIWApp->pIRHandling->IrWeatherEventBuffer.GetSize();
	if (pIrWeatherPtr->WEATHER_EVENT >= 0 && pIrWeatherPtr->WEATHER_EVENT <nSize)
		sDesc = GetWeatherEventDesc(pIrWeatherPtr->WEATHER_EVENT); //pIWApp->pIRHandling->IrWeatherEventBuffer[pIrWeatherPtr->WEATHER_EVENT].WEATHER_EVENT_DESC;
	else
		sDesc = _T("");

	m_WeatherEvent.SelectString(0, sDesc);

	/* Load the weather detail combo box accordingly */
	m_WeatherDetail.ResetContent();
	int nCount(0);
	
	for (int i = 0; i<pIWApp->pIRHandling->IrWeatherEventBuffer.GetSize();i++)
	{
		if (sDesc.Compare(pIWApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_DESC) == 0)
		{
			for (int j = 0; j<pIWApp->pIRHandling->IrWeatherDetailBuffer.GetSize();j++)
			{
				if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_EVENT_ID == pIWApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_ID )
				{
					if (pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).DISP_SEQ != -1)
					{
						m_WeatherDetail.AddString(pIWApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(j).WEATHER_DETAIL_DESC);
						nCount++;
					}
				}
			}

			break;
		}
	}
	
	/* Set Weather detail Combo box */
	nSize = pIWApp->pIRHandling->IrWeatherDetailBuffer.GetSize();
	if (pIrWeatherPtr->WEATHER_DETAIL >= 0 && pIrWeatherPtr->WEATHER_DETAIL <nSize)
		sDesc = GetWeatherDetailDesc(pIrWeatherPtr->WEATHER_EVENT, pIrWeatherPtr->WEATHER_DETAIL);
	m_WeatherDetail.SelectString(0, sDesc);

	if (nCount == 0)
	{
		m_WeatherDetail.EnableWindow(FALSE);
	}

	
	/* Set Opinion Combo box */
	nSize = pIWApp->pIRHandling->IrOpinionBuffer.GetSize();
	if (pIrWeatherPtr->OPINION >= 0 && pIrWeatherPtr->OPINION <nSize)
		sDesc = GetOpinionDesc(pIrWeatherPtr->OPINION);
	else
		sDesc = _T("");

	m_Opinion.SelectString(0, sDesc);


	/* Set Visibility Combo Box, */
	nSize = pIWApp->pIRHandling->IrVisibilityBuffer.GetSize();
	if (pIrWeatherPtr->VISIBILITY >= 0 && pIrWeatherPtr->VISIBILITY <nSize)
		sDesc = GetVisibilityDesc(pIrWeatherPtr->VISIBILITY);
	else
		sDesc = _T("");
	
	m_Visibility.SelectString(0, sDesc);

//////////////////////////////////////////////////////////////////////////

	UpdateData(FALSE);

}

void CEls1WeatherDlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_WEATHER_EVENT)->EnableWindow(flag);
	GetDlgItem(IDC_WEATHER_DETAIL)->EnableWindow(flag);
	GetDlgItem(IDC_OPINION)->EnableWindow(flag);
	GetDlgItem(IDC_VISIBILITY)->EnableWindow(flag);

}



int CEls1WeatherDlg::GetWeatherEventID(CString sDesc)
{
	int nSelID(-1);
	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrWeatherEventBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_DESC.CompareNoCase(sDesc) == 0)
		{
			nSelID = pApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_ID;
			break;
		}
	}

	return nSelID;
}


int CEls1WeatherDlg::GetWeatherDetailID(CString sDesc)
{
	int nSelID(-1);

	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrWeatherDetailBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(i).WEATHER_DETAIL_DESC.CompareNoCase(sDesc) == 0)
		{
			nSelID = pApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(i).WEATHER_DETAIL_ID;
			break;
		}
	}

	return nSelID;

}


int CEls1WeatherDlg::GetOpinionID(CString sDesc)
{
	int nSelID(-1);

	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrOpinionBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrOpinionBuffer.ElementAt(i).OPINION_DESC.CompareNoCase(sDesc) == 0)
		{
			nSelID = pApp->pIRHandling->IrOpinionBuffer.ElementAt(i).OPINION_ID;
			break;
		}
	}

	return nSelID;

}

int CEls1WeatherDlg::GetVisbilityID(CString sDesc)
{
	int nSelID(-1);

	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrVisibilityBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrVisibilityBuffer.ElementAt(i).VISIBILITY_DESC.CompareNoCase(sDesc) == 0)
		{
			nSelID = pApp->pIRHandling->IrVisibilityBuffer.ElementAt(i).VISIBILITY_ID;
			break;
		}
	}

	return nSelID;
}

CString CEls1WeatherDlg::GetWeatherDetailDesc(int nEventID,int nID)
{
	CString sDesc;

	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrWeatherDetailBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(i).WEATHER_EVENT_ID == nEventID )
		{
		
			if (pApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(i).WEATHER_DETAIL_ID == nID)
			{
				sDesc = pApp->pIRHandling->IrWeatherDetailBuffer.ElementAt(i).WEATHER_DETAIL_DESC;
				break;
			}
		}

	}

	return sDesc;
}

CString CEls1WeatherDlg::GetWeatherEventDesc(int nID)
{
	CString sDesc;
	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrWeatherEventBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrWeatherEventBuffer.ElementAt(i).WEATHER_EVENT_DESC;
			break;
		}
	}

	return sDesc;
}

CString CEls1WeatherDlg::GetOpinionDesc(int nID)
{
	CIWApp *pApp = (CIWApp *)AfxGetApp();
	CString sDesc;

	for (int i=0; i<pApp->pIRHandling->IrOpinionBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrOpinionBuffer.ElementAt(i).OPINION_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrOpinionBuffer.ElementAt(i).OPINION_DESC;
			break;
		}
	}

	return sDesc;
}

CString CEls1WeatherDlg::GetVisibilityDesc(int nID)
{
	CString sDesc;

	CIWApp *pApp = (CIWApp *)AfxGetApp();
	for (int i=0; i<pApp->pIRHandling->IrVisibilityBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrVisibilityBuffer.ElementAt(i).VISIBILITY_ID == nID)
		{
			sDesc = pApp->pIRHandling->IrVisibilityBuffer.ElementAt(i).VISIBILITY_DESC;
			break;
		}
	}

	return sDesc;
}

int CEls1WeatherDlg::CreateContent(CDC *pDC, int YCoor){

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Weather Event" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetWeatherEvent() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Weather" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetWeather() );	

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Opinion" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetOpinion() );

	YCoor -= 2 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Visibility" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " + 
				  GetVisibility() );

	/* ver 6.36 double space in ir print*/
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

CString CEls1WeatherDlg::GetWeather(){
	CString weather;
	this->GetDlgItem(IDC_WEATHER_DETAIL)->GetWindowText(weather);
	
	return weather;
}

CString CEls1WeatherDlg::GetWeatherEvent(){
	CString weatherEvent;
	this->GetDlgItem(IDC_WEATHER_EVENT)->GetWindowText(weatherEvent);
	
	return weatherEvent;
}

CString CEls1WeatherDlg::GetOpinion(){
	CString opinion;
	this->GetDlgItem(IDC_OPINION)->GetWindowText(opinion);
	
	return opinion;
}

CString CEls1WeatherDlg::GetVisibility(){
	CString visibility;
	this->GetDlgItem(IDC_VISIBILITY)->GetWindowText(visibility);
	
	return visibility;
}

CString CEls1WeatherDlg::GetComments(){
	CString comments;
	this->GetDlgItem(IDC_COMMENTS)->GetWindowText(comments);
	
	return comments;
}

void CEls1WeatherDlg::DisableComments(BOOL flag)
{
  //GetDlgItem(IDC_COMMENTS)->EnableWindow(flag);
	m_Comments.SetReadOnly(true);
}
