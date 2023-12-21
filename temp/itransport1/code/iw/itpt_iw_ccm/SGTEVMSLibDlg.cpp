// SGTEVMSLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "SGTEVMSLibDlg.h"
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
/////////////////////////////////////////////////////////////////////////////
// CSGTEVMSLibDlg dialog


CSGTEVMSLibDlg::CSGTEVMSLibDlg(CWnd* pParent /*=NULL*/)
	: CSTColorVMSLibDlg(CSGTEVMSLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTEVMSLibDlg)
	//m_iPage = 1;
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CSGTEVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CSTColorVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTEVMSLibDlg)
		//DDX_Text(pDX, IDC_EDIT_PAGE, m_iPage);
		//DDX_Control(pDX, IDC_SPIN_ST_EVMS,m_spin);
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTEVMSLibDlg, CSTColorVMSLibDlg)
	//{{AFX_MSG_MAP(CSGTEVMSLibDlg)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTEVMSLibDlg message handlers

BOOL CSGTEVMSLibDlg::OnInitDialog() 
{
	Log.Trace("CSGTEVMSLibDlg::OnInitDialog() starts", "");
	CSTColorVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromStringSGT(vms::getDefaultSGTEVMS());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromStringSGT(vms::getDefaultSGTEVMS());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		Log.Trace("CSGTEVMSLibDlg::OnInitDialog() starts", ex.getMessage());
		AfxMessageBox(ex.getMessage());
	}

	InitFlash();
	Reset(m_mode);

// 	m_spin.SetRange(1, 10);	
// 	m_spin.SetPos(m_iPage);	

	Log.Trace("CSGTEVMSLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

int CSGTEVMSLibDlg::AddToParentList(CGlobeVar::ST_T_COLORVMS newMsg) const
{
	CIWErrorLog log;
	log.Trace("CSGTEVMSLibDlg::AddToParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	//int selId = pParentWnd->aListSGTEVMS.Add(newMsg) + 1;

	int insertLoc = pParentWnd->iIndex_Bas + pParentWnd->iList_Count;

	pParentWnd->aListSGTEVMS.InsertAt(insertLoc, newMsg);

	int selId = insertLoc + 1;

	pParentWnd->DoAction("Edit", "");

	log.TraceFormat("CSGTEVMSLibDlg::AddToParentList", "end. SGT VMS list count - [%d], SelId - [%d]", pParentWnd->aListSGTEVMS.GetSize(), selId);
	return selId;
}

void CSGTEVMSLibDlg::ModifyParentList(CGlobeVar::ST_T_COLORVMS msg) const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	//pParentWnd->aListSGTVMS[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->aListSGTEVMS[iIndex_Bas + m_lListSelID - 1] = msg;
	pParentWnd->DoAction("Unlock", ""); 
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID)); 
}

void CSGTEVMSLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListSGTEVMS.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", ""); 
}

CGlobeVar::ST_T_COLORVMS CSGTEVMSLibDlg::GetFromParentList()
{
	CIWErrorLog log;
	log.Trace("CSGTEVMSLibDlg::GetFromParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;

	log.TraceFormat("CSGTEVMSLibDlg::GetFromParentList", "Base index - [%d], SelId - [%d], list count - [%d]", iIndex_Bas, m_lListSelID, pParentWnd->aListSGTEVMS.GetSize());
	CGlobeVar::ST_T_COLORVMS sgtVMS = pParentWnd->aListSGTEVMS[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = atoi(sgtVMS.sFlash_Mode);

	return sgtVMS;
}

CString CSGTEVMSLibDlg::GetDefaultTemplateId() const
{
	return vms::getDefaultSGTAVMSTemplateId();
}

CString CSGTEVMSLibDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultSGTEVMSPage();
}

CString CSGTEVMSLibDlg::GetEqtType()
{
	return _T("SGT_EVMS");
}
