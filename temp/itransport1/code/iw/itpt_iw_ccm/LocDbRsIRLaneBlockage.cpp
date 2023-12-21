// LocDbRsIRLaneBlockage.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRLaneBlockage.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLaneBlockage

IMPLEMENT_DYNAMIC(CLocDbRsIRLaneBlockage, CRecordset)

CLocDbRsIRLaneBlockage::CLocDbRsIRLaneBlockage(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRLaneBlockage)
	m_OBJECTID = 0;
	m_LANE_BLOCKAGE_ID = _T("");
	m_LANE_BLOCKAGE_DESC = _T("");
	m_nFields = 3;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRLaneBlockage::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRLaneBlockage::GetDefaultSQL()
{
	return _T("[IR_LANE_BLOCKAGE]");
}

void CLocDbRsIRLaneBlockage::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRLaneBlockage)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[LANE_BLOCKAGE_ID]"), m_LANE_BLOCKAGE_ID);
	RFX_Text(pFX, _T("[LANE_BLOCKAGE_DESC]"), m_LANE_BLOCKAGE_DESC);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRLaneBlockage diagnostics

#ifdef _DEBUG
void CLocDbRsIRLaneBlockage::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRLaneBlockage::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
