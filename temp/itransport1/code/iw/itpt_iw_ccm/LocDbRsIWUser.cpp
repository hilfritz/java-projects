// LocDbRsIWUser.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIWUser.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWUser

IMPLEMENT_DYNAMIC(CLocDbRsIWUser, CRecordset)

CLocDbRsIWUser::CLocDbRsIWUser(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIWUser)
	m_USER_ID = _T("");
	m_USER_NAME = _T("");
	m_PASS_WORD = _T("");
	m_USER_DESC = _T("");
	m_PROFILE_ID = _T("");
	m_LAST_PWD_DATE = _T("");	//*YL*
	m_Blocked = 0;				//*YL*
	m_nFields = 7;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIWUser::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIWUser::GetDefaultSQL()
{
	return _T("[IWUSER_CONFIG]");
}

void CLocDbRsIWUser::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIWUser)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Text(pFX, _T("[USER_ID]"), m_USER_ID);
	RFX_Text(pFX, _T("[USER_NAME]"), m_USER_NAME);
	RFX_Text(pFX, _T("[PASS_WORD]"), m_PASS_WORD);
	RFX_Text(pFX, _T("[USER_DESC]"), m_USER_DESC);
	RFX_Text(pFX, _T("[PROFILE_ID]"), m_PROFILE_ID);
	//RFX_Date(pFX, _T("[LAST_PWD_DATE]"), m_LAST_PWD_DATE);	//*YL*
	RFX_Text(pFX, _T("[LAST_PWD_DATE]"), m_LAST_PWD_DATE);		//*YL*
	RFX_Int(pFX, _T("[Blocked]"), m_Blocked);					//*YL*
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIWUser diagnostics

#ifdef _DEBUG
void CLocDbRsIWUser::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIWUser::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
