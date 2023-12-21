// LocDbRsIRIfmApStatus.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRIfmApStatus.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRIfmApStatus

IMPLEMENT_DYNAMIC(CLocDbRsIRIfmApStatus, CRecordset)

CLocDbRsIRIfmApStatus::CLocDbRsIRIfmApStatus(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRIfmApStatus)
	m_OBJECTID = 0;
	m_TEM_AP_STATUS_ID = 0;
	m_TEM_AP_STATUS_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRIfmApStatus::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRIfmApStatus::GetDefaultSQL()
{
	return _T("[IR_TEM_AP_STATUS]");
}

void CLocDbRsIRIfmApStatus::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRIfmApStatus)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[TEM_AP_STATUS_ID]"), m_TEM_AP_STATUS_ID);
	RFX_Text(pFX, _T("[TEM_AP_STATUS_DESC]"), m_TEM_AP_STATUS_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRIfmApStatus diagnostics

#ifdef _DEBUG
void CLocDbRsIRIfmApStatus::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRIfmApStatus::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
