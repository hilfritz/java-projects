// PushView.h: interface for the PushView class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PUSHVIEW_H__9D158D1D_D5E3_4363_BD43_D9275AE3F15D__INCLUDED_)
#define AFX_PUSHVIEW_H__9D158D1D_D5E3_4363_BD43_D9275AE3F15D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "PushViewBase.h"

class PushView : public PushViewBase
{
public:
	PushView();
	virtual ~PushView();

private:
	void DispatchMessageQue(itransport::OIEventObject _val);

private: //member variables
	CMainFrame *pFrame;
};

#endif // !defined(AFX_PUSHVIEW_H__9D158D1D_D5E3_4363_BD43_D9275AE3F15D__INCLUDED_)
