// LocDbRsIRObstacleType.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIRObstacleType.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRObstacleType

IMPLEMENT_DYNAMIC(CLocDbRsIRObstacleType, CRecordset)

CLocDbRsIRObstacleType::CLocDbRsIRObstacleType(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIRObstacleType)
	m_OBJECTID = 0;
	m_OBSTACLE_TYPE_ID = 0;
	m_OBSTACLE_TYPE_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIRObstacleType::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIRObstacleType::GetDefaultSQL()
{
	return _T("[IR_OBSTACLE_TYPE]");
}

void CLocDbRsIRObstacleType::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIRObstacleType)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[OBSTACLE_TYPE_ID]"), m_OBSTACLE_TYPE_ID);
	RFX_Text(pFX, _T("[OBSTACLE_TYPE_DESC]"), m_OBSTACLE_TYPE_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIRObstacleType diagnostics

#ifdef _DEBUG
void CLocDbRsIRObstacleType::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIRObstacleType::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
