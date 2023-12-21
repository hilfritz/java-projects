// LocDbRsIRLocCode.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRLocCode.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLocCode

IMPLEMENT_DYNAMIC(CLocDbRsIRLocCode, CRecordset)

CLocDbRsIRLocCode::CLocDbRsIRLocCode(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRLocCode)
	m_OBJECTID = 0;
	m_LOC_TYPE_ID = 0;
	m_LOC_CODE_ID = 0;
	m_LOC_CODE_DESC = _T("");
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRLocCode::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRLocCode::GetDefaultSQL()
{
	return _T("[IR_LOC_CODE]");
}

void CLocDbRsIRLocCode::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRLocCode)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[LOC_TYPE_ID]"), m_LOC_TYPE_ID);
	RFX_Int(pFX, _T("[LOC_CODE_ID]"), m_LOC_CODE_ID);
	RFX_Text(pFX, _T("[LOC_CODE_DESC]"), m_LOC_CODE_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLocCode diagnostics

#ifdef _DEBUG
void CLocDbRsIRLocCode::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRLocCode::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
