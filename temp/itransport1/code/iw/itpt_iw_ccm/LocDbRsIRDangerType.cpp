// LocDbRsIRDangerType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRDangerType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRDangerType

IMPLEMENT_DYNAMIC(CLocDbRsIRDangerType, CRecordset)

CLocDbRsIRDangerType::CLocDbRsIRDangerType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRDangerType)
	m_OBJECTID = 0;
	m_DANGER_TYPE_ID = 0;
	m_DANGER_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRDangerType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRDangerType::GetDefaultSQL()
{
	return _T("[IR_DANGER_TYPE]");
}

void CLocDbRsIRDangerType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRDangerType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[DANGER_TYPE_ID]"), m_DANGER_TYPE_ID);
	RFX_Text(pFX, _T("[DANGER_TYPE_DESC]"), m_DANGER_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRDangerType diagnostics

#ifdef _DEBUG
void CLocDbRsIRDangerType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRDangerType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
