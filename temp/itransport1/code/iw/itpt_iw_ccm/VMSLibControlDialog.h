// VMSLibControlDialog.h: interface for the CVMSLibControlDialog class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSLIBCONTROLDIALOG_H__84920F70_21B0_4178_A4B2_951F94E13D1A__INCLUDED_)
#define AFX_VMSLIBCONTROLDIALOG_H__84920F70_21B0_4178_A4B2_951F94E13D1A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "ControllableDialog.h"

class CVMSLibControlDialog : public CControllableDialog  
{
public:
	CVMSLibControlDialog(UINT nIDTemplate, CWnd* pParent = NULL);
	virtual ~CVMSLibControlDialog();
    	

protected:
	void ShowErrorMsg(CString sMsg);
};

#endif // !defined(AFX_VMSLIBCONTROLDIALOG_H__84920F70_21B0_4178_A4B2_951F94E13D1A__INCLUDED_)
