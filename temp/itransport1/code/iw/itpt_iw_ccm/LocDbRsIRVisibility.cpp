// LocDbRsIRVisibility.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRVisibility.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVisibility

IMPLEMENT_DYNAMIC(CLocDbRsIRVisibility, CRecordset)

CLocDbRsIRVisibility::CLocDbRsIRVisibility(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRVisibility)
	m_OBJECTID = 0;
	m_VISIBILITY_ID = 0;
	m_VISIBILITY_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRVisibility::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRVisibility::GetDefaultSQL()
{
	return _T("[IR_VISIBILITY]");
}

void CLocDbRsIRVisibility::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRVisibility)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[VISIBILITY_ID]"), m_VISIBILITY_ID);
	RFX_Text(pFX, _T("[VISIBILITY_DESC]"), m_VISIBILITY_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVisibility diagnostics

#ifdef _DEBUG
void CLocDbRsIRVisibility::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRVisibility::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
