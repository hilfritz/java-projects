#if !defined(AFX_LOCDBRSPICTOGRAM_H__DDC40805_CB2E_4D3C_82E2_93B678B15533__INCLUDED_)
#define AFX_LOCDBRSPICTOGRAM_H__DDC40805_CB2E_4D3C_82E2_93B678B15533__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// LocDbRsPictogram.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CLocDbRsPictogram recordset

class CLocDbRsPictogram : public CRecordset
{
public:
	CLocDbRsPictogram(CDatabase* pDatabase = NULL);
	DECLARE_DYNAMIC(CLocDbRsPictogram)

// Field/Param Data
	//{{AFX_FIELD(CLocDbRsPictogram, CRecordset)
	long	m_OBJECTID;
	int		m_CODE_ID;
	CString	m_CODE_DESC;
	CString	m_PIC_FILE_NAME;
	//}}AFX_FIELD


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CLocDbRsPictogram)
	public:
	virtual CString GetDefaultConnect();    // Default connection string
	virtual CString GetDefaultSQL();    // Default SQL for Recordset
	virtual void DoFieldExchange(CFieldExchange* pFX);  // RFX support
	//}}AFX_VIRTUAL

// Implementation
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_LOCDBRSPICTOGRAM_H__DDC40805_CB2E_4D3C_82E2_93B678B15533__INCLUDED_)
