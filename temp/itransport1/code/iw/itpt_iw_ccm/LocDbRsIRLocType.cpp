// LocDbRsIRLocType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRLocType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLocType

IMPLEMENT_DYNAMIC(CLocDbRsIRLocType, CRecordset)

CLocDbRsIRLocType::CLocDbRsIRLocType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRLocType)
	m_OBJECTID = 0;
	m_LOC_TYPE_ID = 0;
	m_LOC_TYPE_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRLocType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRLocType::GetDefaultSQL()
{
	return _T("[IR_LOC_TYPE]");
}

void CLocDbRsIRLocType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRLocType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[LOC_TYPE_ID]"), m_LOC_TYPE_ID);
	RFX_Text(pFX, _T("[LOC_TYPE_DESC]"), m_LOC_TYPE_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLocType diagnostics

#ifdef _DEBUG
void CLocDbRsIRLocType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRLocType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
