// LocDbRsIRRoadState.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRRoadState.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRRoadState

IMPLEMENT_DYNAMIC(CLocDbRsIRRoadState, CRecordset)

CLocDbRsIRRoadState::CLocDbRsIRRoadState(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRRoadState)
	m_OBJECTID = 0;
	m_ROAD_STATE_ID = 0;
	m_ROAD_STATE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRRoadState::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRRoadState::GetDefaultSQL()
{
	return _T("[IR_ROAD_STATE]");
}

void CLocDbRsIRRoadState::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRRoadState)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[ROAD_STATE_ID]"), m_ROAD_STATE_ID);
	RFX_Text(pFX, _T("[ROAD_STATE_DESC]"), m_ROAD_STATE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRRoadState diagnostics

#ifdef _DEBUG
void CLocDbRsIRRoadState::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRRoadState::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
