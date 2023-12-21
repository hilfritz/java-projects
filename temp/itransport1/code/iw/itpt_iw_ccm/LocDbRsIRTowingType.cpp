// LocDbRsIRTowingType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRTowingType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTowingType

IMPLEMENT_DYNAMIC(CLocDbRsIRTowingType, CRecordset)

CLocDbRsIRTowingType::CLocDbRsIRTowingType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRTowingType)
	m_OBJECTID = 0;
	m_TOWING_TYPE_ID = 0;
	m_TOWING_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRTowingType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRTowingType::GetDefaultSQL()
{
	return _T("[IR_TOWING_TYPE]");
}

void CLocDbRsIRTowingType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRTowingType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[TOWING_TYPE_ID]"), m_TOWING_TYPE_ID);
	RFX_Text(pFX, _T("[TOWING_TYPE_DESC]"), m_TOWING_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTowingType diagnostics

#ifdef _DEBUG
void CLocDbRsIRTowingType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRTowingType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
