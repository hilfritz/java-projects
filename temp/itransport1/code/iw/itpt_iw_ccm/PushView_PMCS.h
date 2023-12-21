// PushView_PMCS.h: interface for the PushView_PMCS class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PUSHVIEW_PMCS_H__D09D8D93_C3A1_4DEA_8E02_137E0F0AD28F__INCLUDED_)
#define AFX_PUSHVIEW_PMCS_H__D09D8D93_C3A1_4DEA_8E02_137E0F0AD28F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "PushViewBase.h"

class PushView_PMCS : public PushViewBase
{
public:
	PushView_PMCS();
	virtual ~PushView_PMCS();

private:
	void DispatchMessageQue(itransport::OIEventObject _val);
	std::vector<CString> typeVec;
};

#endif // !defined(AFX_PUSHVIEW_PMCS_H__D09D8D93_C3A1_4DEA_8E02_137E0F0AD28F__INCLUDED_)
