// SimulationDoc.h : interface of the CSimulationDoc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_SIMULATIONDOC_H__382C66DA_0AD2_42FB_A3CD_982E91D9819C__INCLUDED_)
#define AFX_SIMULATIONDOC_H__382C66DA_0AD2_42FB_A3CD_982E91D9819C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


/**
 * <p>Title: CSimulationDoc/p>
 * <p>Description: CDocument associated with Main window</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Dongshan		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimulationDoc : public CDocument
{
protected: // create from serialization only
	CSimulationDoc();
	DECLARE_DYNCREATE(CSimulationDoc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSimulationDoc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CSimulationDoc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CSimulationDoc)
		// NOTE - the ClassWizard will add and remove member functions here.
		//    DO NOT EDIT what you see in these blocks of generated code !
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SIMULATIONDOC_H__382C66DA_0AD2_42FB_A3CD_982E91D9819C__INCLUDED_)
