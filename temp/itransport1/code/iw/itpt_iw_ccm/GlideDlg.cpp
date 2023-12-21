// GlideDlg.cpp: implementation of the CGlideDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "GlideDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CGlideDlg::CGlideDlg(UINT nIDTemplate, CWnd* pParent /*=NULL*/)
	: CControllableDialog(nIDTemplate, pParent)
{

	// default not Inference plan
	IsIP = false;
}

CGlideDlg::~CGlideDlg()
{

}

void CGlideDlg::SetIPStatus(bool bIP)
{
	IsIP = bIP;
}

bool CGlideDlg::GetIPStatus()
{

	return IsIP;
}

void CGlideDlg::ShowErrorMsg(int nRes)
{
	CString sMsgStr;
	switch(nRes)
	{
		case -1:
			sMsgStr = "CORBA Error.";
			break;
		case 0:
			sMsgStr = "Success";
			break;
		case 3:
			sMsgStr = "Site ID not found";
			break;
		case 4:
			sMsgStr = "Insufficient user privilege";
			break;
		case 5:
			sMsgStr = "Invalid phaseId";
			break;
		case 6:
			sMsgStr = "Invalid lock time";
			break;
		case 7:
			sMsgStr = "Invalid splitChange";
			break;
		case 8:
			sMsgStr = "Invalid changeType";
			break;
		case 9:
			sMsgStr = "Undefined error";
			break;

		case 32764:
			sMsgStr = "Time out";
			break;
	}
	
	IWErrorMsgDlg	ErrMsgDlg;
	ErrMsgDlg.nType = 1;
	ErrMsgDlg.m_sTitle.Format("Error");
	ErrMsgDlg.m_sMsg.Format(",error in sending GLIDE command!");
	ErrMsgDlg.m_sMsg = sMsgStr +ErrMsgDlg.m_sMsg;
	ErrMsgDlg.DoModal();
}
