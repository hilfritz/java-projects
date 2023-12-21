// LocDbRsFaxTempl.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsFaxTempl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsFaxTempl

IMPLEMENT_DYNAMIC(CLocDbRsFaxTempl, CRecordset)

CLocDbRsFaxTempl::CLocDbRsFaxTempl(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsFaxTempl)
	m_OBJECTID = 0;
	m_IR_FIELDS = _T("");
	m_DISP_SEQ = 0;
	m_FIELD_DESC = _T("");
	m_TEMPL_TYPE = _T("");
	m_nFields = 5;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsFaxTempl::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsFaxTempl::GetDefaultSQL()
{
	return _T("[FAX_TEMPLATE]");
}

void CLocDbRsFaxTempl::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsFaxTempl)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[IR_FIELDS]"), m_IR_FIELDS);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	RFX_Text(pFX, _T("[FIELD_DESC]"), m_FIELD_DESC);
	RFX_Text(pFX, _T("[TEMPL_TYPE]"), m_TEMPL_TYPE);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsFaxTempl diagnostics

#ifdef _DEBUG
void CLocDbRsFaxTempl::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsFaxTempl::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
