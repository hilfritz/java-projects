// LocDbRsIRSource.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRSource.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRSource

IMPLEMENT_DYNAMIC(CLocDbRsIRSource, CRecordset)

CLocDbRsIRSource::CLocDbRsIRSource(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRSource)
	m_OBJECTID = 0;
	m_SOURCE_ID = 0;
	m_SOURCE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRSource::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRSource::GetDefaultSQL()
{
	return _T("[IR_SOURCE]");
}

void CLocDbRsIRSource::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRSource)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[SOURCE_ID]"), m_SOURCE_ID);
	RFX_Text(pFX, _T("[SOURCE_DESC]"), m_SOURCE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRSource diagnostics

#ifdef _DEBUG
void CLocDbRsIRSource::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRSource::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
