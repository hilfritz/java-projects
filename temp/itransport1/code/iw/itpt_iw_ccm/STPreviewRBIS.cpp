// STPreviewRBIS.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STPreviewRBIS.h"
#include "mmsystem.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBIS dialog


CSTPreviewRBIS::CSTPreviewRBIS(CWnd* pParent /*=NULL*/)
	: CDialog(CSTPreviewRBIS::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTPreviewRBIS)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CSTPreviewRBIS::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTPreviewRBIS)
	DDX_Control(pDX, IDC_RBIS_AUDIO_LIST, m_RBISAudioList);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTPreviewRBIS, CDialog)
	//{{AFX_MSG_MAP(CSTPreviewRBIS)
	ON_BN_CLICKED(IDC_PLAY, OnPlay)// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTPreviewRBIS message handlers
BOOL CSTPreviewRBIS::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	CReportCtrl *pList = &m_RBISAudioList;
    
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("SGT RBIS Audio, 300"));
	
	
	CString strFileTitle; 
	
	CFileFind finder; 
    BOOL bWorking = finder.FindFile("C:\\tt0103\\CCM\\Audio\\SGT RBIS\\*.wav"); 
	while(bWorking) 
	{ 
		bWorking=finder.FindNextFile(); 
		strFileTitle=finder.GetFileTitle(); 
        pList->InsertItem(0,strFileTitle,strFileTitle);
		
	} 
	
	
	
	
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}


void CSTPreviewRBIS::OnPlay() 
{
	
	
	// TODO: Add extra initialization here
	CReportCtrl *pList = &m_RBISAudioList;
	
	int nSelected = pList->GetFirstSelectedItem(-1);
	// if selected an invalid item
	if (nSelected == -1)
		return;
	
    
    CString sFileName;
	
	sFileName = pList->GetItemText(nSelected, 0 );
	
    CString lpName = "C:\\tt0103\\CCM\\Audio\\SGT RBIS\\" + sFileName + ".wav";
	sndPlaySound(lpName,SND_SYNC);
}