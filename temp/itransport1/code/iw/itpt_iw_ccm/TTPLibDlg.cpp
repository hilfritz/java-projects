// TTPLibDlg.cpp: implementation of the TTPLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TTPLibDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "StringUtil.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTTPLibDlg::CTTPLibDlg(CWnd* pParent /*=NULL*/)
: CEMASVMSLibDlg(CTTPLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTPLibDlg)
	//}}AFX_DATA_INIT
}

void CTTPLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CEMASVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTTPLibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTTPLibDlg, CEMASVMSLibDlg)
	//{{AFX_MSG_MAP(CTTPLibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTTPLibDlg::OnInitDialog() 
{
	Log.Trace("CTTPLibDlg::OnInitDialog() starts", "");
	CEMASVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromStringEmas(vms::getDefaultTTP(), vms::getDefaultTTPPage());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromStringEmas(vms::getDefaultTTP(), vms::getDefaultTTPPage());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		Log.Trace("CTTPLibDlg::OnInitDialog() starts", ex.getMessage());
		AfxMessageBox(ex.getMessage());
	}

	InitFlash();
	Reset(m_mode);

	Log.Trace("CTTPLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

/** 
 * @brief Generate a TTP struct from current panel 
 *
 * @depend current expressway code
 * @depend current category code
 * @depend m_currVmsCtrl
 * @depend m_rFlashing
 *
 * @pre SetCurrentVms() must be called before this
 * 
 * @return a TTP struct that contains the data of current TTP panel
 */
CGlobeVar::ST_T_TTP CTTPLibDlg::PrepareData() const
{
	CIWErrorLog log;
	log.Trace("CTTPLibDlg::PrepareData", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_TTP stTTP;
	stTTP.lEacCode = pParentWnd->lCurrentSelExpressway;
	stTTP.lCategoryLabel = pParentWnd->lCurrentSelCategory;

	if (stTTP.lCategoryLabel == -1)
	{
		Log.Warning("CTTPLibDlg::PrepareData()", "category label = -1");
	}

	stTTP.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stTTP);
	stTTP.lSeq_No = 0;
	stTTP.rFlashing = m_rFlashing;
	stTTP.DisplayMode = 0;
	stTTP.ToggleMode = 0;
	Log.TraceFormat("CTTPLibDlg::PrepareData()", "end. Flash mode - [%d]", m_rFlashing);
	return stTTP;
}

int CTTPLibDlg::AddToParentList() const
{
	CIWErrorLog log;
	log.Trace("CTTPLibDlg::AddToParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListTTP.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", "");

	log.TraceFormat("CTTPLibDlg::AddToParentList", "end. TIP list count - [%d], SelId - [%d]", pParentWnd->aListTTP.GetSize(), selId);
	return selId;
}

void CTTPLibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListTTP[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Unlock", ""); 
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID)); 
}

void CTTPLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListTTP.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", ""); 
}

CString CTTPLibDlg::GetFromParentList()
{
	CIWErrorLog log;
	log.Trace("CTTPLibDlg::GetFromParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;

	log.TraceFormat("CTTPLibDlg::GetFromParentList", "Base index - [%d], SelId - [%d], list count - [%d]", iIndex_Bas, m_lListSelID, pParentWnd->aListTTP.GetSize());
	CGlobeVar::ST_T_TTP stTTP = pParentWnd->aListTTP[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = stTTP.rFlashing;

	CString result = vms::toString(stTTP);
	log.TraceFormat("CTTPLibDlg::GetFromParentList", "end. Result string:%s", result);
	return result;
}

CString CTTPLibDlg::GetDefaultTemplateId() const
{
	return vms::getDefaultTTPTemplateId();
}

CString CTTPLibDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultTTPPage();
}

short CTTPLibDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TTP");
}

CString CTTPLibDlg::GetEqtType()
{
	return _T("TTP");
}
