// VMSLibControlDialog.cpp: implementation of the CVMSLibControlDialog class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VMSLibControlDialog.h"
#include "IWErrorMsgDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CVMSLibControlDialog::CVMSLibControlDialog(UINT nIDTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIDTemplate, pParent)
{

}

CVMSLibControlDialog::~CVMSLibControlDialog()
{

}

void CVMSLibControlDialog::ShowErrorMsg(CString sMsg)
{
	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sTitle = "VMS Library Configuration";
	ErrorDlg.m_sMsg = sMsg;
	ErrorDlg.DoModal();
}


