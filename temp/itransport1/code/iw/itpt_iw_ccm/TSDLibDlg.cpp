// TSDLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TSDLibDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTSDLibDlg dialog


CTSDLibDlg::CTSDLibDlg(CWnd* pParent /*=NULL*/)
	: CVMSLibControlDialog(CTSDLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTSDLibDlg)
	//}}AFX_DATA_INIT
}


void CTSDLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTSDLibDlg)
	DDX_Control(pDX, IDC_CUR_FLASH, m_CurFlash);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTSDLibDlg, CDialog)
	//{{AFX_MSG_MAP(CTSDLibDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTSDLibDlg message handlers


void CTSDLibDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Shrink")==0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}

	if(sType.Compare("EquipSingleSelection") == 0)
	{
		ShowCurrentStatus(GetCurrentStatus());
		return;
	}


	if(sType.Compare("EquipMultiSelections")==0)
	{
	//	HideCurrentStatus(TRUE);
	//	HideNewStatus(FALSE);
		return;	
	}
	if(sType.Compare("EquipNoSelection")==0)
	{
		HideCurrentStatus(TRUE);
		return;	
	}

}


void CTSDLibDlg::ShowCurrentStatus(CGlobeVar::ST_TSD stTsd) 
{
	int	iShow=SW_SHOW;
	

	m_CurIcon.SetWindowText(stTsd.sGraphicCode);

	HideCurrentStatus(FALSE);


}

void CTSDLibDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;
		
		stCurLibStatus.sGraphicCode= _T("");
		stCurLibStatus.iFlashMode= NULL;
		stCurLibStatus.iBrightness=NULL;

		m_CurIcon.SetWindowText(stCurLibStatus.sGraphicCode);
		m_CurFlash.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
	}
	else
		iShow=SW_SHOW;

	m_CurIcon.ShowWindow(iShow);
	m_CurFlash.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);

}

CGlobeVar::ST_TSD CTSDLibDlg::GetCurrentStatus() 
{
	stCurLibStatus.sGraphicCode=CGlobeVar::CCM_PATH + "EMASicons\\03 Recommended Speed 70kmh.bmp";
	stCurLibStatus.iFlashMode=0;
	stCurLibStatus.iBrightness=0;
	 return stCurLibStatus;
}
