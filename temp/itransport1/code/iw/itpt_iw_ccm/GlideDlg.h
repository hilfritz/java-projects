// GlideDlg.h: interface for the CGlideDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_GLIDEDLG_H__1E85F5A4_7A34_4CD2_B501_504B9750BE20__INCLUDED_)
#define AFX_GLIDEDLG_H__1E85F5A4_7A34_4CD2_B501_504B9750BE20__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "ControllableDialog.h"

class CGlideDlg : public CControllableDialog  
{
public:
	CGlideDlg(UINT nIDTemplate, CWnd* pParent = NULL);
	virtual ~CGlideDlg();
	void SetIPStatus(bool bIP);

protected:
	void ShowErrorMsg(int nRes);
	bool GetIPStatus();
private:
	bool IsIP;
};

#endif // !defined(AFX_GLIDEDLG_H__1E85F5A4_7A34_4CD2_B501_504B9750BE20__INCLUDED_)
