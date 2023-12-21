/******************************************************************************************/
/* 								FaxTemplateDoc.cpp										  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement IW Fax template doc/view. (Default)		 				  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/

#if !defined(AFX_FAXTEMPLATEDOC_H__0BB19551_C186_44BF_8908_EFA085158D3E__INCLUDED_)
#define AFX_FAXTEMPLATEDOC_H__0BB19551_C186_44BF_8908_EFA085158D3E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FaxTemplateDoc.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDoc document

class CFaxTemplateDoc : public CDocument
{
protected:
	CFaxTemplateDoc();           // protected constructor used by dynamic creation
	DECLARE_DYNCREATE(CFaxTemplateDoc)

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFaxTemplateDoc)
	public:
	virtual void Serialize(CArchive& ar);   // overridden for document i/o
	protected:
	virtual BOOL OnNewDocument();
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CFaxTemplateDoc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

	// Generated message map functions
protected:
	//{{AFX_MSG(CFaxTemplateDoc)
		// NOTE - the ClassWizard will add and remove member functions here.
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FAXTEMPLATEDOC_H__0BB19551_C186_44BF_8908_EFA085158D3E__INCLUDED_)
