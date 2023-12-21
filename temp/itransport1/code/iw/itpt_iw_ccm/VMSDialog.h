// VMSDialog.h: interface for the CVMSDialog class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSDIALOG_H__AE1C22BF_4243_4B88_A163_BD0E24E9A71D__INCLUDED_)
#define AFX_VMSDIALOG_H__AE1C22BF_4243_4B88_A163_BD0E24E9A71D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "ControllableDialog.h"
#include "ITSEquipCtrl.h"

class CVMSDialog : public CControllableDialog  
{
public:
	bool GetCurIPStatus();
	CVMSDialog(UINT nIDTemplate, CWnd* pParent = NULL);   // standard constructor
	virtual ~CVMSDialog();
protected:
	void SetCurIPStatus(bool bStatus);
	void UncheckRadioBtn();
	void DisableRadioBtn();
	void DisableDimControls();
	void ClearDimControls();
	
	void EnableButton(BOOL bEnable);
    void EnableButton_ST(BOOL bEnable);
	
	void OnCancel();
	void OnDefault();

	//Controls
	CButton m_VmsLib;
	CButton m_Default;
	CButton m_Cancel;
	CButton m_Apply;
	CButton m_ViewGIS;
	//Variables
	BOOL bDisableVMSLibButton;
	BOOL bReSendCommand;
	unsigned int nApplyBehavior; // 0:SINGLE_SELECT_NOPP, 1:SINGLE_SELECT_PP, 2:MULTIPLE_SELECT_NOPP, 3:MULTIPLE_SELECT_PP
    
	void DelayAwhile();


private:
	bool bCurIPStatus;
};

#endif // !defined(AFX_VMSDIALOG_H__AE1C22BF_4243_4B88_A163_BD0E24E9A71D__INCLUDED_)
