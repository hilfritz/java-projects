// LocDbRsFireareaPlanCfg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsFireareaPlanCfg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsFireareaPlanCfg

IMPLEMENT_DYNAMIC(CLocDbRsFireareaPlanCfg, CRecordset)

CLocDbRsFireareaPlanCfg::CLocDbRsFireareaPlanCfg(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsFireareaPlanCfg)
	m_OBJECTID = 0;
	m_FIREAREA_ID = 0;
	m_FIRE_PLANT_PLAN = _T("");
	m_TRAFFIC_FIRE_PLAN = _T("");
	m_DEACT_VD_PLAN = _T("");
	m_DEACT_PD_PLAN = _T("");
	m_DEACT_EMD_PLAN = _T("");
	m_DEACT_VENT_PLAN = _T("");
	m_nFields = 8;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsFireareaPlanCfg::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsFireareaPlanCfg::GetDefaultSQL()
{
	return _T("[FIREAREA_PLAN_CONFIG]");
}

void CLocDbRsFireareaPlanCfg::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsFireareaPlanCfg)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[FIREAREA_ID]"), m_FIREAREA_ID);
	RFX_Text(pFX, _T("[FIRE_PLANT_PLAN]"), m_FIRE_PLANT_PLAN);
	RFX_Text(pFX, _T("[TRAFFIC_FIRE_PLAN]"), m_TRAFFIC_FIRE_PLAN);
	RFX_Text(pFX, _T("[DEACT_VD_PLAN]"), m_DEACT_VD_PLAN);
	RFX_Text(pFX, _T("[DEACT_PD_PLAN]"), m_DEACT_PD_PLAN);
	RFX_Text(pFX, _T("[DEACT_EMD_PLAN]"), m_DEACT_EMD_PLAN);
	RFX_Text(pFX, _T("[DEACT_VENT_PLAN]"), m_DEACT_VENT_PLAN);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsFireareaPlanCfg diagnostics

#ifdef _DEBUG
void CLocDbRsFireareaPlanCfg::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsFireareaPlanCfg::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
