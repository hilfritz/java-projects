// LocDbRsVmsCate.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsVmsCate.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsVmsCate

IMPLEMENT_DYNAMIC(CLocDbRsVmsCate, CRecordset)

CLocDbRsVmsCate::CLocDbRsVmsCate(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsVmsCate)
	m_CATEGORY_LABEL = 0;
	m_CATEGORY_NAME = _T("");
	m_nFields = 2;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsVmsCate::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsVmsCate::GetDefaultSQL()
{
	return _T("[VMS_MSG_CATEGORY]");
}

void CLocDbRsVmsCate::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsVmsCate)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[CATEGORY_LABEL]"), m_CATEGORY_LABEL);
	RFX_Text(pFX, _T("[CATEGORY_NAME]"), m_CATEGORY_NAME);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsVmsCate diagnostics

#ifdef _DEBUG
void CLocDbRsVmsCate::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsVmsCate::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
