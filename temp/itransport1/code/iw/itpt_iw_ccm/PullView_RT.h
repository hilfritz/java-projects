// PullView_RT.h: interface for the PullView_RT class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PULLVIEW_RT_H__F6C498E4_D0BB_425B_AAD9_E34492A9A748__INCLUDED_)
#define AFX_PULLVIEW_RT_H__F6C498E4_D0BB_425B_AAD9_E34492A9A748__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "UseUntypedPull.h"

extern "C" _declspec(dllimport) StartRT();
extern "C" _declspec(dllimport) bool Pull_RT(CORBA::Any_var &data);

class PullView_RT : public UseUntypedPull  
{
public:
	PullView_RT();
	virtual ~PullView_RT();
    void DispatchMessageQue(itransport::OIEventObject _val);
	bool pull(CORBA::Any_var &data);
private:
	void startService();
};

#endif // !defined(AFX_PULLVIEW_RT_H__F6C498E4_D0BB_425B_AAD9_E34492A9A748__INCLUDED_)
