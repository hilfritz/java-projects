// LocDbRsIRRoadworkType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRRoadworkType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRRoadworkType

IMPLEMENT_DYNAMIC(CLocDbRsIRRoadworkType, CRecordset)

CLocDbRsIRRoadworkType::CLocDbRsIRRoadworkType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRRoadworkType)
	m_OBJECTID = 0;
	m_RDWK_TYPE_ID = 0;
	m_RDWK_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRRoadworkType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRRoadworkType::GetDefaultSQL()
{
	return _T("[IR_RDWK_TYPE]");
}

void CLocDbRsIRRoadworkType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRRoadworkType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[RDWK_TYPE_ID]"), m_RDWK_TYPE_ID);
	RFX_Text(pFX, _T("[RDWK_TYPE_DESC]"), m_RDWK_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRRoadworkType diagnostics

#ifdef _DEBUG
void CLocDbRsIRRoadworkType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRRoadworkType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
