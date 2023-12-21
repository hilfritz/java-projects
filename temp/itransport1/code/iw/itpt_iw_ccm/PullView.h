// PullView.h: interface for the PullView class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PULLVIEW_H__291CE8A3_5E4E_4ECA_9091_DDA9F160BB25__INCLUDED_)
#define AFX_PULLVIEW_H__291CE8A3_5E4E_4ECA_9091_DDA9F160BB25__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "UseUntypedPull.h"

extern "C" _declspec(dllimport) Start();
extern "C" _declspec(dllimport) bool Pull(CORBA::Any_var &data);

class PullView : public UseUntypedPull  
{
public:

	PullView();
	virtual ~PullView();
    void DispatchMessageQue(itransport::OIEventObject _val);
	bool pull(CORBA::Any_var &data);
private:
	void startService();
};

#endif // !defined(AFX_PULLVIEW_H__291CE8A3_5E4E_4ECA_9091_DDA9F160BB25__INCLUDED_)
