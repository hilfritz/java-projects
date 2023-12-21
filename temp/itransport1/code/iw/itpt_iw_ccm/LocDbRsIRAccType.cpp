// LocDbRsIRAccType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRAccType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRAccType

IMPLEMENT_DYNAMIC(CLocDbRsIRAccType, CRecordset)

CLocDbRsIRAccType::CLocDbRsIRAccType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRAccType)
	m_OBJECTID = 0;
	m_ACC_TYPE_ID = 0;
	m_ACC_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRAccType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRAccType::GetDefaultSQL()
{
	return _T("[IR_ACCIDENT_TYPE]");
}

void CLocDbRsIRAccType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRAccType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[ACC_TYPE_ID]"), m_ACC_TYPE_ID);
	RFX_Text(pFX, _T("[ACC_TYPE_DESC]"), m_ACC_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRAccType diagnostics

#ifdef _DEBUG
void CLocDbRsIRAccType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRAccType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
