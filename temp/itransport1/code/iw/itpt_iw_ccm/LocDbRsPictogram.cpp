// LocDbRsPictogram.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsPictogram.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsPictogram

IMPLEMENT_DYNAMIC(CLocDbRsPictogram, CRecordset)

CLocDbRsPictogram::CLocDbRsPictogram(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsPictogram)
	m_OBJECTID = 0;
	m_CODE_ID = 0;
	m_CODE_DESC = _T("");
	m_PIC_FILE_NAME = _T("");
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsPictogram::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsPictogram::GetDefaultSQL()
{
	return _T("[PIC_CODE]");
}

void CLocDbRsPictogram::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsPictogram)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[CODE_ID]"), m_CODE_ID);
	RFX_Text(pFX, _T("[CODE_DESC]"), m_CODE_DESC);
	RFX_Text(pFX, _T("[PIC_FILE_NAME]"), m_PIC_FILE_NAME);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsPictogram diagnostics

#ifdef _DEBUG
void CLocDbRsPictogram::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsPictogram::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
