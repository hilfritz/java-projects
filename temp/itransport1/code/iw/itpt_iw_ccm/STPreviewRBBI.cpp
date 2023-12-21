// STPreviewRBBI.cpp : implementation file
//
#include "stdafx.h"
#include "iw.h"
#include "STPreviewRBBI.h"
#include "mmsystem.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBBI dialog


CSTPreviewRBBI::CSTPreviewRBBI(CWnd* pParent /*=NULL*/)
	: CDialog(CSTPreviewRBBI::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTPreviewRBBI)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CSTPreviewRBBI::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTPreviewRBBI)
	DDX_Control(pDX, IDC_RBBI_AUDIO_LIST, m_RBBIAudioList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTPreviewRBBI, CDialog)
	//{{AFX_MSG_MAP(CSTPreviewRBBI)
	ON_BN_CLICKED(IDC_PLAY, OnPlay)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBBI message handlers

BOOL CSTPreviewRBBI::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CReportCtrl *pList = &m_RBBIAudioList;
    
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("FCT RBBI Audio, 300"));
  	

	CString strFileTitle; 
   
	CFileFind finder; 
    BOOL bWorking = finder.FindFile("C:\\tt0103\\CCM\\Audio\\FCT RBBI\\*.wav"); 
     while(bWorking) 
	 { 
		bWorking=finder.FindNextFile(); 
		strFileTitle=finder.GetFileTitle(); 
        pList->InsertItem(0,strFileTitle,strFileTitle);

	 } 




	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CSTPreviewRBBI::OnPlay() 
{
	
	
	// TODO: Add extra initialization here
	CReportCtrl *pList = &m_RBBIAudioList;

	int nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;

    
    CString sFileName;

	sFileName = pList->GetItemText(nSelected, 0 );

    CString lpName = "C:\\tt0103\\CCM\\Audio\\FCT RBBI\\" + sFileName + ".wav";
	sndPlaySound(lpName,SND_SYNC);
}
