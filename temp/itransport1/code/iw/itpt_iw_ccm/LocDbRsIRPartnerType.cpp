// LocDbRsIRPartnerType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRPartnerType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRPartnerType

IMPLEMENT_DYNAMIC(CLocDbRsIRPartnerType, CRecordset)

CLocDbRsIRPartnerType::CLocDbRsIRPartnerType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRPartnerType)
	m_OBJECTID = 0;
	m_PARTNER_TYPE_ID = 0;
	m_PARTNER_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRPartnerType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRPartnerType::GetDefaultSQL()
{
	return _T("[IR_PARTNER_TYPE]");
}

void CLocDbRsIRPartnerType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRPartnerType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[PARTNER_TYPE_ID]"), m_PARTNER_TYPE_ID);
	RFX_Text(pFX, _T("[PARTNER_TYPE_DESC]"), m_PARTNER_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRPartnerType diagnostics

#ifdef _DEBUG
void CLocDbRsIRPartnerType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRPartnerType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
