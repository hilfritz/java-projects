// LocDbRsIRBreakdown.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRBreakdown.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRBreakdown

IMPLEMENT_DYNAMIC(CLocDbRsIRBreakdown, CRecordset)

CLocDbRsIRBreakdown::CLocDbRsIRBreakdown(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRBreakdown)
	m_OBJECTID = 0;
	m_IR_ID = 0;
	m_DAMAGE = _T("");
	m_DANGER_TYPE = 0;
	m_DANGER_TYPE_OTH = _T("");
	m_BREAKDOWN_TYPE = 0;
	m_BREAKDOWN_TYPE_OTH = _T("");
	m_nFields = 8;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRBreakdown::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRBreakdown::GetDefaultSQL()
{
	return _T("[IR_BREAKDOWN]");
}

void CLocDbRsIRBreakdown::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRBreakdown)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Long(pFX, _T("[IR_ID]"), m_IR_ID);
	RFX_Date(pFX, _T("[TIME_OF_REMOVAL]"), m_TIME_OF_REMOVAL);
	RFX_Text(pFX, _T("[DAMAGE]"), m_DAMAGE);
	RFX_Int(pFX, _T("[DANGER_TYPE]"), m_DANGER_TYPE);
	RFX_Text(pFX, _T("[DANGER_TYPE_OTH]"), m_DANGER_TYPE_OTH);
	RFX_Int(pFX, _T("[BREAKDOWN_TYPE]"), m_BREAKDOWN_TYPE);
	RFX_Text(pFX, _T("[BREAKDOWN_TYPE_OTH]"), m_BREAKDOWN_TYPE_OTH);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRBreakdown diagnostics

#ifdef _DEBUG
void CLocDbRsIRBreakdown::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRBreakdown::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
