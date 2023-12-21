// STPreviewRBIW.cpp : implementation file
//
/*-----------------------WangDa created for WVT version--------------------*/
#include "stdafx.h"
#include "iw.h"
#include "STPreviewRBIW.h"
#include "mmsystem.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBIW dialog


CSTPreviewRBIW::CSTPreviewRBIW(CWnd* pParent /*=NULL*/)
	: CDialog(CSTPreviewRBIW::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTPreviewRBIW)
	bFCT = false;
	bWVT = false;
	bSGT = false;
	//}}AFX_DATA_INIT
}


void CSTPreviewRBIW::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTPreviewRBIW)
	DDX_Control(pDX, IDC_RBBI_AUDIO_LIST, m_RBBIAudioList);// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTPreviewRBIW, CDialog)
	//{{AFX_MSG_MAP(CSTPreviewRBIW)
	ON_BN_CLICKED(IDC_PLAY, OnPlay)// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBIW message handlers
BOOL CSTPreviewRBIW::OnInitDialog() 
{
	CDialog::OnInitDialog();
	CString strFileTitle;
	CFileFind finder; 
	// TODO: Add extra initialization here
	CReportCtrl *pList = &m_RBBIAudioList;
	pList->SetGridLines(TRUE);

	if(bFCT)
	{
		pList->SetHeadings(_T("FCT RBBI Audio, 300"));
		
		BOOL bWorking = finder.FindFile("C:\\tt0103\\CCM\\Audio\\FCT RBBI\\*.wav"); 
		while(bWorking) 
		{ 
			bWorking=finder.FindNextFile(); 
			strFileTitle=finder.GetFileTitle(); 
			pList->InsertItem(0,strFileTitle,strFileTitle);
			
		} 
	}
	
	if(bWVT)
	{
		pList->SetHeadings(_T("WVT RBIW Audio, 300"));
		
		BOOL bWorking = finder.FindFile("C:\\tt0103\\CCM\\Audio\\WVT RBIW\\*.wav"); 
		while(bWorking) 
		{ 
			bWorking=finder.FindNextFile(); 
			strFileTitle=finder.GetFileTitle(); 
			pList->InsertItem(0,strFileTitle,strFileTitle);
			
		}
	}
	
	if(bSGT)
	{
		pList->SetHeadings(_T("SGT RBBI Audio, 300"));
		
		BOOL bWorking = finder.FindFile("C:\\tt0103\\CCM\\Audio\\SGT RBBI\\*.wav"); 
		while(bWorking) 
		{ 
			bWorking=finder.FindNextFile(); 
			strFileTitle=finder.GetFileTitle(); 
			pList->InsertItem(0,strFileTitle,strFileTitle);
			
		}
	}
	
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CSTPreviewRBIW::DoAction(CString sType)
{
	if(sType == "FCT")
		bFCT = true;
	if(sType == "WVT")
		bWVT = true;
	if(sType == "SGT")
		bSGT = true;
}

void CSTPreviewRBIW::OnPlay() 
{
	
	// TODO: Add extra initialization here
	CReportCtrl *pList = &m_RBBIAudioList;
	CString lpName;
	
	int nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;
	
    
    CString sFileName;
	
	sFileName = pList->GetItemText(nSelected, 0 );
	
	if(bFCT)
		lpName = "C:\\tt0103\\CCM\\Audio\\FCT RBBI\\" + sFileName + ".wav";
	if(bWVT)
		lpName = "C:\\tt0103\\CCM\\Audio\\WVT RBIW\\" + sFileName + ".wav";
	if(bSGT)
		lpName = "C:\\tt0103\\CCM\\Audio\\SGT RBBI\\" + sFileName + ".wav";

	sndPlaySound(lpName,SND_SYNC);
}