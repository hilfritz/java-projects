// PullView_PMCS.h: interface for the PullView_PMCS class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PULLVIEW_PMCS_H__7F7DBE1B_DF20_4EAF_9CB0_2EF22240E19D__INCLUDED_)
#define AFX_PULLVIEW_PMCS_H__7F7DBE1B_DF20_4EAF_9CB0_2EF22240E19D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "UseUntypedPull.h"

extern "C" _declspec(dllimport) StartPMCS();
extern "C" _declspec(dllimport) bool Pull_PMCS(CORBA::Any_var &data);

class PullView_PMCS : public UseUntypedPull  
{
public:
	PullView_PMCS();
	virtual ~PullView_PMCS();
    void DispatchMessageQue(itransport::OIEventObject _val);
	bool pull(CORBA::Any_var &data);
private:
	void startService();
};

#endif // !defined(AFX_PULLVIEW_PMCS_H__7F7DBE1B_DF20_4EAF_9CB0_2EF22240E19D__INCLUDED_)
