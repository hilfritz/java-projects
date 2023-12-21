// StrobeLightsDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "StrobeLightsDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CStrobeLightsDlg dialog


CStrobeLightsDlg::CStrobeLightsDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CStrobeLightsDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CStrobeLightsDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CStrobeLightsDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);

	//{{AFX_DATA_MAP(CStrobeLightsDlg)
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CStrobeLightsDlg, CDialog)
	//{{AFX_MSG_MAP(CStrobeLightsDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CStrobeLightsDlg message handlers

void CStrobeLightsDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Shrink")==0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}

	if( (sType.Compare("EquipSingleSelection")==0 )&& (bAddEquipPPlan == FALSE))
	{
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		nApplyBehavior = 0;

		HideCurrentStatus(FALSE);
		EnableButton(TRUE);
		return;	
	}

	if( (sType.Compare("EquipSingleSelection")==0 )&& (bAddEquipPPlan == TRUE))
	{
		HideCurrentStatus(TRUE);
		nApplyBehavior = 1;

		EnableButton(TRUE);
		return;	
	}

	if(sType.Compare("EquipMultiSelections")==0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(FALSE);
		return;	
	}
	if(sType.Compare("EquipNoSelection")==0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
		return;	
	}

	if(sType.Compare("PPViewEdit")==0)
	{
		return;	
	}

	if (sType.Compare("ImplementViewOnly") == 0)
	{
		return;
	}

}



CGlobeVar::ST_SLS CStrobeLightsDlg::GetCurrentStatus() 
{

//	stCurStatus.iGraphicCode=0;
//	CGlobeVar::ST_AIR airStatus;
    
	//CO_GetAIRStatus
	stCurStatus.Panel_Power = 0;
    
	if (stCurStatus.Panel_Power == 0)
	{
		m_strCurStatus = "Off";
	}

	else
	{
		m_strCurStatus = "On";
	}

	return stCurStatus;
}

void CStrobeLightsDlg::ShowCurrentStatus(CGlobeVar::ST_SLS stSls) 
{
	int	iShow=SW_SHOW;
	UpdateData(FALSE);
	GetDlgItem(IDC_CUR_STS)->SetWindowText(m_strCurStatus);
	HideCurrentStatus(FALSE);
	EnableButton(FALSE);
}

void CStrobeLightsDlg::HideCurrentStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	
	if(bHide)
	{
		iShow=SW_HIDE;
		GetDlgItem(IDC_CUR_STS)->SetWindowText(_T(""));
	}
	else
	{
		iShow=SW_SHOW;
	}

}


void CStrobeLightsDlg::HideNewStatus(BOOL bHide) 
{
	int	iShow=SW_HIDE;
	BOOL	bEnableButton;
	
	if(bHide)
	{
		iShow=SW_HIDE;
		bEnableButton=FALSE;
	}
	else
	{
		iShow=SW_SHOW;
		bEnableButton=TRUE;
	}

	GetDlgItem(IDC_ENABLE)->ShowWindow(iShow);
	GetDlgItem(IDC_DISABLE)->ShowWindow(iShow);
	EnableButton(bEnableButton);

}


// same as OnApply in other functions.
void CStrobeLightsDlg::OnOK() 
{
	CString sMsgValue;
	switch (nApplyBehavior)
	{
	case 0:
	
		// TODO: Add your control notification handler code here
		EnableButton(FALSE);
		HideNewStatus(TRUE);
		break;
	case 1:
		if (pResponseDlg!=NULL)
		pResponseDlg->DoAction("Close Window", sMsgValue);
		break;
	default: 
		break;
	}


}

void CStrobeLightsDlg::OnCancel() 
{
	// TODO: Add extra cleanup here
	EnableButton(FALSE);
	HideNewStatus(TRUE);
//	CDialog::OnCancel();
}

