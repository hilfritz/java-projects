// LocDbRsIRDir.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRDir.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRDir

IMPLEMENT_DYNAMIC(CLocDbRsIRDir, CRecordset)

CLocDbRsIRDir::CLocDbRsIRDir(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRDir)
	m_OBJECTID = 0;
	m_DIR_ID = 0;
	m_EWAY_NAME = _T("");
	m_DIR_DESC = _T("");
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRDir::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRDir::GetDefaultSQL()
{
	return _T("[IR_DIR]");
}

void CLocDbRsIRDir::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRDir)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[DIR_ID]"), m_DIR_ID);
	RFX_Text(pFX, _T("[EWAY_NAME]"), m_EWAY_NAME);
	RFX_Text(pFX, _T("[DIR_DESC]"), m_DIR_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRDir diagnostics

#ifdef _DEBUG
void CLocDbRsIRDir::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRDir::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
