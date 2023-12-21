// LocDbRsIRVehCat.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRVehCat.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVehCat

IMPLEMENT_DYNAMIC(CLocDbRsIRVehCat, CRecordset)

CLocDbRsIRVehCat::CLocDbRsIRVehCat(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRVehCat)
	m_OBJECTID = 0;
	m_VEH_CAT_ID = 0;
	m_VEH_CAT_DESC = _T("");
	m_TOW_FLAG = 0;
	m_DISP_SEQ = 0;
	m_nFields = 5;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRVehCat::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRVehCat::GetDefaultSQL()
{
	return _T("[IR_VEH_CAT]");
}

void CLocDbRsIRVehCat::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRVehCat)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[VEH_CAT_ID]"), m_VEH_CAT_ID);
	RFX_Text(pFX, _T("[VEH_CAT_DESC]"), m_VEH_CAT_DESC);
	RFX_Int(pFX, _T("[TOW_FLAG]"), m_TOW_FLAG);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRVehCat diagnostics

#ifdef _DEBUG
void CLocDbRsIRVehCat::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRVehCat::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
