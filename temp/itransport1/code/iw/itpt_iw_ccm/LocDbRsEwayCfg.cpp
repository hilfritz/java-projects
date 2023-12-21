// LocDbRsEwayCfg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsEwayCfg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsEwayCfg

IMPLEMENT_DYNAMIC(CLocDbRsEwayCfg, CRecordset)

CLocDbRsEwayCfg::CLocDbRsEwayCfg(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsEwayCfg)
	m_OBJECTID = 0;
	m_EWAY_CODE = 0;
	m_EWAY_LAB = _T("");
	m_EWAY_SRP = 0.0f;
	m_EWAY_ERP = 0.0f;
	m_EWAY_DUP = _T("");
	m_EWAY_DDO = _T("");
	m_EWAY_IST = 0;
	m_EWAY_NAME = _T("");
	m_nFields = 9;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsEwayCfg::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsEwayCfg::GetDefaultSQL()
{
	return _T("[EWAY_CONFIG]");
}

void CLocDbRsEwayCfg::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsEwayCfg)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[EWAY_CODE]"), m_EWAY_CODE);
	RFX_Text(pFX, _T("[EWAY_LAB]"), m_EWAY_LAB);
	RFX_Single(pFX, _T("[EWAY_SRP]"), m_EWAY_SRP);
	RFX_Single(pFX, _T("[EWAY_ERP]"), m_EWAY_ERP);
	RFX_Text(pFX, _T("[EWAY_DUP]"), m_EWAY_DUP);
	RFX_Text(pFX, _T("[EWAY_DDO]"), m_EWAY_DDO);
	RFX_Int(pFX, _T("[EWAY_IST]"), m_EWAY_IST);
	RFX_Text(pFX, _T("[EWAY_NAME]"), m_EWAY_NAME);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsEwayCfg diagnostics

#ifdef _DEBUG
void CLocDbRsEwayCfg::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsEwayCfg::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
