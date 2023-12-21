// LocDbRsRecipient.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsRecipient.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipient

IMPLEMENT_DYNAMIC(CLocDbRsRecipient, CRecordset)

CLocDbRsRecipient::CLocDbRsRecipient(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsRecipient)
	m_OBJECTID = 0;
	m_NAME = _T("");
	m_SALUTATION = _T("");
	m_ORGANIZATION = _T("");
	m_PGR_NO = 0;
	m_FAX_NO = 0;
	m_PHONE_NO = _T("");
	m_HANDPHONE = _T("");
	m_PHONE_NO = _T("");
	m_nFields = 9;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsRecipient::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsRecipient::GetDefaultSQL()
{
	return _T("[RECIPIENTS]");
}

void CLocDbRsRecipient::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsRecipient)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[NAME]"), m_NAME);
	RFX_Text(pFX, _T("[SALUTATION]"), m_SALUTATION);
	RFX_Text(pFX, _T("[ORGANIZATION]"), m_ORGANIZATION);
	RFX_Long(pFX, _T("[PGR_NO]"), m_PGR_NO);
	RFX_Long(pFX, _T("[FAX_NO]"), m_FAX_NO);
	RFX_Text(pFX, _T("[PHONE_NO]"), m_PHONE_NO);
	RFX_Text(pFX, _T("[HANDPHONE]"), m_HANDPHONE);
	RFX_Text(pFX, _T("[DESIGNATION]"), m_DESIGNATION);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsRecipient diagnostics

#ifdef _DEBUG
void CLocDbRsRecipient::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsRecipient::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
