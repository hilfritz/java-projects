// LocDbRsPtzCameraLock.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "LocDbRsPtzCameraLock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsPtzCameraLock

IMPLEMENT_DYNAMIC(CLocDbRsPtzCameraLock, CRecordset)

CLocDbRsPtzCameraLock::CLocDbRsPtzCameraLock(CDatabase* pdb)
	: CRecordset(pdb)
{
	//{{AFX_FIELD_INIT(CLocDbRsPtzCameraLock)
	m_OBJECTID = 0;
	m_EQUIP_ID = _T("");
	m_nFields = 2;
	//}}AFX_FIELD_INIT
	m_nDefaultType = dynaset;
}


CString CLocDbRsPtzCameraLock::GetDefaultConnect()
{
	return _T(LOC_DB_CCM_NAME);
}

CString CLocDbRsPtzCameraLock::GetDefaultSQL()
{
	return _T("[PTZ_CAMERA_LOCKING]");
}

void CLocDbRsPtzCameraLock::DoFieldExchange(CFieldExchange* pFX)
{
	//{{AFX_FIELD_MAP(CLocDbRsPtzCameraLock)
	pFX->SetFieldType(CFieldExchange::outputColumn);
	RFX_Long(pFX, _T("[OBJECTID]"), m_OBJECTID);
	RFX_Text(pFX, _T("[EQUIP_ID]"), m_EQUIP_ID);
	//}}AFX_FIELD_MAP
}

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsPtzCameraLock diagnostics

#ifdef _DEBUG
void CLocDbRsPtzCameraLock::AssertValid() const
{
	CRecordset::AssertValid();
}

void CLocDbRsPtzCameraLock::Dump(CDumpContext& dc) const
{
	CRecordset::Dump(dc);
}
#endif //_DEBUG
