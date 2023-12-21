// LocDbRsIWProfile.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIWProfile.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWProfile

IMPLEMENT_DYNAMIC(CLocDbRsIWProfile, CRecordset)

CLocDbRsIWProfile::CLocDbRsIWProfile(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIWProfile)
	m_PROFILE_ID = _T("");
	m_PROFILE_DESC = _T("");
	m_ZONE_BASED = 0;
	m_TRAINING_FLAG = 0;
	m_CONTROL_MODE = _T("");
	m_nFields = 5;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIWProfile::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIWProfile::GetDefaultSQL()
{
	return _T("[IWUSER_PROFILE_CONFIG]");
}

void CLocDbRsIWProfile::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIWProfile)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Text(pFX, _T("[PROFILE_ID]"), m_PROFILE_ID);
	RFX_Text(pFX, _T("[PROFILE_DESC]"), m_PROFILE_DESC);
	RFX_Long(pFX, _T("[ZONE_BASED]"), m_ZONE_BASED);
	RFX_Long(pFX, _T("[TRAINING_FLAG]"), m_TRAINING_FLAG);
	RFX_Text(pFX, _T("[CONTROL_MODE]"), m_CONTROL_MODE);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWProfile diagnostics

#ifdef _DEBUG
void CLocDbRsIWProfile::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIWProfile::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
