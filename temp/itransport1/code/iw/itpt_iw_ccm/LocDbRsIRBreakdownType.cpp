// LocDbRsIRBreakdownType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRBreakdownType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRBreakdownType

IMPLEMENT_DYNAMIC(CLocDbRsIRBreakdownType, CRecordset)

CLocDbRsIRBreakdownType::CLocDbRsIRBreakdownType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRBreakdownType)
	m_OBJECTID = 0;
	m_BREAKDOWN_TYPE_ID = 0;
	m_BREAKDOWN_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRBreakdownType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRBreakdownType::GetDefaultSQL()
{
	return _T("[IR_BREAKDOWN_TYPE]");
}

void CLocDbRsIRBreakdownType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRBreakdownType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[BREAKDOWN_TYPE_ID]"), m_BREAKDOWN_TYPE_ID);
	RFX_Text(pFX, _T("[BREAKDOWN_TYPE_DESC]"), m_BREAKDOWN_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRBreakdownType diagnostics

#ifdef _DEBUG
void CLocDbRsIRBreakdownType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRBreakdownType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
