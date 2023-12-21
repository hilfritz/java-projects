// LocDbRsIROpinion.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsIROpinion.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIROpinion

IMPLEMENT_DYNAMIC(CLocDbRsIROpinion, CRecordset)

CLocDbRsIROpinion::CLocDbRsIROpinion(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsIROpinion)
	m_OBJECTID = 0;
	m_OPINION_ID = 0;
	m_OPINION_DESC = _T("");
	m_DISP_SEQ = 0;
	m_nFields = 4;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsIROpinion::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsIROpinion::GetDefaultSQL()
{
	return _T("[IR_OPINION]");
}

void CLocDbRsIROpinion::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsIROpinion)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Int(pFX, _T("[OPINION_ID]"), m_OPINION_ID);
	RFX_Text(pFX, _T("[OPINION_DESC]"), m_OPINION_DESC);
	RFX_Int(pFX, _T("[DISP_SEQ]"), m_DISP_SEQ);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsIROpinion diagnostics

#ifdef _DEBUG
void CLocDbRsIROpinion::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsIROpinion::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
