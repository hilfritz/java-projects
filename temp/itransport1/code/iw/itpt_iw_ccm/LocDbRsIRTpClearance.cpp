// LocDbRsIRTpClearance.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRTpClearance.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTpClearance

IMPLEMENT_DYNAMIC(CLocDbRsIRTpClearance, CRecordset)

CLocDbRsIRTpClearance::CLocDbRsIRTpClearance(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRTpClearance)
	m_OBJECTID = 0;
	m_TP_CLEARANCE_ID = 0;
	m_TP_CLEARANCE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRTpClearance::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRTpClearance::GetDefaultSQL()
{
	return _T("[IR_TP_CLEARANCE]");
}

void CLocDbRsIRTpClearance::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRTpClearance)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[TP_CLEARANCE_ID]"), m_TP_CLEARANCE_ID);
	RFX_Text(pFX, _T("[TP_CLEARANCE_DESC]"), m_TP_CLEARANCE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRTpClearance diagnostics

#ifdef _DEBUG
void CLocDbRsIRTpClearance::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRTpClearance::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
