/********************************************************************
created:	2003/10/28
created:	28:10:2003   18:24
filename: 	C:\IW\VMSDialog.cpp
file path:	C:\IW
file base:	VMSDialog
file ext:	cpp
Company:    CET Technologies Pte Ltd
author:		Yinghe
modified:   Yinghe
purpose:	
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "VMSDialog.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CVMSDialog::CVMSDialog(UINT nIDTemplate, CWnd* pParent /*=NULL*/)
: CControllableDialog(nIDTemplate, pParent)
{
	bDisableVMSLibButton = FALSE;

	bCurIPStatus = false;
}

CVMSDialog::~CVMSDialog()
{

}

void CVMSDialog::EnableButton(BOOL bEnable) 
{
	//CIWErrorLog log;
	//log.Trace("CVMSDialog::EnableButton", "Enable - [%s]", StringUtil::toString(bEnable));
	if ( pFrame->bCurrentEmas_Status == true)
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(bEnable);

		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(bEnable);
	}

	else
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(FALSE);

		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(FALSE);
	}
}

void CVMSDialog::OnCancel() 
{
	EnableButton(FALSE);
	if (pResponseDlg!=NULL)
		pResponseDlg->DoAction("Close Window", "");
}

void CVMSDialog::OnDefault() 
{
	if(pResponseDlg!=NULL)
		pResponseDlg->DoAction("Init","");
}

void CVMSDialog::ClearDimControls()
{
	((CComboBox*)GetDlgItem(IDC_NEW_DIMMD_COMBO))->SetCurSel(-1);
	((CComboBox*)GetDlgItem(IDC_NEW_DIMLV_COMBO))->SetCurSel(-1);
}

void CVMSDialog::DisableDimControls()
{
	GetDlgItem(IDC_NEW_DIMMD_COMBO)->EnableWindow(FALSE);
	GetDlgItem(IDC_NEW_DIMLV_COMBO)->EnableWindow(FALSE);
}

void CVMSDialog::DisableRadioBtn()
{
	GetDlgItem(IDC_RADIO1)->EnableWindow(FALSE);
	GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);
	GetDlgItem(IDC_RADIO3)->EnableWindow(FALSE);
}

void CVMSDialog::UncheckRadioBtn()
{
	((CButton*)GetDlgItem(IDC_RADIO1))->SetCheck(0);
	((CButton*)GetDlgItem(IDC_RADIO2))->SetCheck(0);
	((CButton*)GetDlgItem(IDC_RADIO3))->SetCheck(0);
}

void CVMSDialog::SetCurIPStatus(bool bStatus)
{
	bCurIPStatus = bStatus;
}

bool CVMSDialog::GetCurIPStatus()
{
	return bCurIPStatus;
}


void CVMSDialog::EnableButton_ST(BOOL bEnable) 
{
	if (pFrame->bCurrentST_Status == true)
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(bEnable);

		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(bEnable);

	}

	else
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(FALSE);

		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(FALSE);
	}
}

// version 6.40 ///////////
////////////////////////////////////////
void CVMSDialog::DelayAwhile()
{ 
	CIWApp *pApp = (CIWApp *) AfxGetApp();   
	Sleep(1000*pApp->GetApplyInterval());
}
