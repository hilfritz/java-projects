// LocDbRsIREntrance.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIREntrance.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIREntrance

IMPLEMENT_DYNAMIC(CLocDbRsIREntrance, CRecordset)

CLocDbRsIREntrance::CLocDbRsIREntrance(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIREntrance)
	m_OBJECTID = 0;
	m_ENTRANCE_CODE = _T("");
	m_ENTRANCE_NAME = _T("");
	m_EWAY_LAB = _T("");
	m_DIR = 0;
	m_KM_MARK = 0.0;
	m_nFields = 6;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIREntrance::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIREntrance::GetDefaultSQL()
{
	return _T("[IR_ENTRANCE]");
}

void CLocDbRsIREntrance::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIREntrance)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[ENTRANCE_CODE]"), m_ENTRANCE_CODE);
	RFX_Text(pFX, _T("[ENTRANCE_NAME]"), m_ENTRANCE_NAME);
	RFX_Text(pFX, _T("[EWAY_LAB]"), m_EWAY_LAB);
	RFX_Int(pFX, _T("[DIR]"), m_DIR);
	RFX_Double(pFX, _T("[KM_MARK]"), m_KM_MARK);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIREntrance diagnostics

#ifdef _DEBUG
void CLocDbRsIREntrance::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIREntrance::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
