/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:24
	filename: 	C:\IW\PMCSDialog.cpp
	file path:	C:\IW
	file base:	PMCSDialog
	file ext:	cpp
	Company:    CET Technologies Pte Ltd
	author:		ZhouLiang
	modified:   Yinghe
	purpose:	
*********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "PMCSDialog.h"
#include "MainFrm.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CPMCSDialog::CPMCSDialog(UINT nIDTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIDTemplate, pParent)
{
}

CPMCSDialog::~CPMCSDialog()
{

}





void CPMCSDialog::EnableButton(BOOL bEnable) 
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	if ( pFrame->bCurrentEmas_Status == true)
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(bEnable);
		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(bEnable);
		if (m_BtnDefault.GetSafeHwnd() != NULL)
			m_BtnDefault.EnableWindow(bEnable);
	}

	else
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(FALSE);
		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(FALSE);
		if (m_BtnDefault.GetSafeHwnd() != NULL)
			m_BtnDefault.EnableWindow(FALSE);
	}
}

void CPMCSDialog::EnableButton_ST(BOOL bEnable) 
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	if ( pFrame->bCurrentST_Status == true)
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(bEnable);
		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(bEnable);
		if (m_BtnDefault.GetSafeHwnd() != NULL)
			m_BtnDefault.EnableWindow(bEnable);
	}

	else
	{
		if (m_Cancel.GetSafeHwnd() !=NULL)
			m_Cancel.EnableWindow(FALSE);
		if (m_Apply.GetSafeHwnd() != NULL)
			m_Apply.EnableWindow(FALSE);
		if (m_BtnDefault.GetSafeHwnd() != NULL)
			m_BtnDefault.EnableWindow(FALSE);
	}
}


CString CPMCSDialog::GetTaggingDesc(int iMode)
{
	CString str = "Unknown";						
	if (iMode == 1) str = "1 - The plant is controlled and monitored";		
	if (iMode == 2) str = "2 - The plant is only monitored";		
	if (iMode == 3) str = "3 - The plant is neither controlled nor monitored";		
	return str;			
}

// version 6.40 ///////////
////////////////////////////////////////
void CPMCSDialog::DelayAwhile()
{ 
   CIWApp *pApp = (CIWApp *) AfxGetApp();   
   Sleep(1000*pApp->GetApplyInterval());
}
					


					


