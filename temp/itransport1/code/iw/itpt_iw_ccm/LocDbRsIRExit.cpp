// LocDbRsIRExit.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRExit.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRExit

IMPLEMENT_DYNAMIC(CLocDbRsIRExit, CRecordset)

CLocDbRsIRExit::CLocDbRsIRExit(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRExit)
	m_OBJECTID = 0;
	m_EXIT_CODE = _T("");
	m_EXIT_NAME = _T("");
	m_EWAY_LAB = _T("");
	m_DIR = 0;
	m_KM_MARK = 0.0;
	m_nFields = 6;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRExit::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRExit::GetDefaultSQL()
{
	return _T("[IR_EXIT]");
}

void CLocDbRsIRExit::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRExit)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[EXIT_CODE]"), m_EXIT_CODE);
	RFX_Text(pFX, _T("[EXIT_NAME]"), m_EXIT_NAME);
	RFX_Text(pFX, _T("[EWAY_LAB]"), m_EWAY_LAB);
	RFX_Int(pFX, _T("[DIR]"), m_DIR);
	RFX_Double(pFX, _T("[KM_MARK]"), m_KM_MARK);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRExit diagnostics

#ifdef _DEBUG
void CLocDbRsIRExit::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRExit::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
