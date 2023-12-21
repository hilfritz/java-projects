// LocDbRsIWFunc.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIWFunc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWFunc

IMPLEMENT_DYNAMIC(CLocDbRsIWFunc, CRecordset)

CLocDbRsIWFunc::CLocDbRsIWFunc(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIWFunc)
	m_FUNC_ID = _T("");
	m_FUNC_DESC = _T("");
	m_nFields = 2;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIWFunc::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIWFunc::GetDefaultSQL()
{
	return _T("[IWFUNC_CONFIG]");
}

void CLocDbRsIWFunc::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIWFunc)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Text(pFX, _T("[FUNC_ID]"), m_FUNC_ID);
	RFX_Text(pFX, _T("[FUNC_DESC]"), m_FUNC_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWFunc diagnostics

#ifdef _DEBUG
void CLocDbRsIWFunc::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIWFunc::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
