// LocDbRsIRTrafficState.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRTrafficState.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTrafficState

IMPLEMENT_DYNAMIC(CLocDbRsIRTrafficState, CRecordset)

CLocDbRsIRTrafficState::CLocDbRsIRTrafficState(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRTrafficState)
	m_OBJECTID = 0;
	m_TRAFFIC_STATE_ID = 0;
	m_TRAFFIC_STATE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRTrafficState::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRTrafficState::GetDefaultSQL()
{
	return _T("[IR_TRAFFIC_STATE]");
}

void CLocDbRsIRTrafficState::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRTrafficState)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[TRAFFIC_STATE_ID]"), m_TRAFFIC_STATE_ID);
	RFX_Text(pFX, _T("[TRAFFIC_STATE_DESC]"), m_TRAFFIC_STATE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTrafficState diagnostics

#ifdef _DEBUG
void CLocDbRsIRTrafficState::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRTrafficState::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
