// LocDbRsIRType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRType

IMPLEMENT_DYNAMIC(CLocDbRsIRType, CRecordset)

CLocDbRsIRType::CLocDbRsIRType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRType)
	m_OBJECTID = 0;
	m_TYPE_ID = 0;
	m_TYPE_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRType::GetDefaultSQL()
{
	return _T("[IR_TYPE]");
}

void CLocDbRsIRType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[TYPE_ID]"), m_TYPE_ID);
	RFX_Text(pFX, _T("[TYPE_DESC]"), m_TYPE_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRType diagnostics

#ifdef _DEBUG
void CLocDbRsIRType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
