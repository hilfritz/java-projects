// LocDbRsIRVeriState.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRVeriState.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVeriState

IMPLEMENT_DYNAMIC(CLocDbRsIRVeriState, CRecordset)

CLocDbRsIRVeriState::CLocDbRsIRVeriState(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRVeriState)
	m_OBJECTID = 0;
	m_VERI_STATE_ID = 0;
	m_VERI_STATE_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRVeriState::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRVeriState::GetDefaultSQL()
{
	return _T("[IR_VERI_STATE]");
}

void CLocDbRsIRVeriState::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRVeriState)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[VERI_STATE_ID]"), m_VERI_STATE_ID);
	RFX_Text(pFX, _T("[VERI_STATE_DESC]"), m_VERI_STATE_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVeriState diagnostics

#ifdef _DEBUG
void CLocDbRsIRVeriState::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRVeriState::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
