/******************************************************************************************/
/* 								FaxTemplateDoc.cpp										  */
/*----------------------------------------------------------------------------------------*/ 
/* This class is to implement IW Fax template doc/view. (Default)		 				  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "FaxTemplateDoc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDoc

IMPLEMENT_DYNCREATE(CFaxTemplateDoc, CDocument)

/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/
CFaxTemplateDoc::CFaxTemplateDoc()
{
}

/******************************************************************************************/
/* 										Destructor									      */
/******************************************************************************************/
CFaxTemplateDoc::~CFaxTemplateDoc()
{
}

/******************************************************************************************/
/* 											OnNewDocument							      */
/******************************************************************************************/
BOOL CFaxTemplateDoc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;
	return TRUE;
}



BEGIN_MESSAGE_MAP(CFaxTemplateDoc, CDocument)
	//{{AFX_MSG_MAP(CFaxTemplateDoc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDoc diagnostics

#ifdef _DEBUG
/******************************************************************************************/
/* 											AssertValid								      */
/******************************************************************************************/
void CFaxTemplateDoc::AssertValid() const
{
	CDocument::AssertValid();
}

/******************************************************************************************/
/* 											Dump									      */
/******************************************************************************************/
void CFaxTemplateDoc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDoc serialization

/******************************************************************************************/
/* 											Serialize								      */
/******************************************************************************************/
void CFaxTemplateDoc::Serialize(CArchive& ar)
{
	if (ar.IsStoring())
	{
		// TODO: add storing code here
	}
	else
	{
		// TODO: add loading code here
	}
}

/////////////////////////////////////////////////////////////////////////////
// CFaxTemplateDoc commands
