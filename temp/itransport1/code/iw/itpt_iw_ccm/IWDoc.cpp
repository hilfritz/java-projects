// IWDoc.cpp : implementation of the CIWDoc class
//
// ------------------------------------------------------------------------- //
// File: IWDoc.cpp
//
// Objective: Visual C++ Document class implementation
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //




#include "stdafx.h"
#include "IW.h"

#include "IWDoc.h"
#include "CntrItem.h"
#include "SrvrItem.h"
#include "MainFrm.h"

//#define GIS_PROTOCOL_HEAD
//#include "GisProtocol.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIWDoc

IMPLEMENT_DYNCREATE(CIWDoc, COleServerDoc)

BEGIN_MESSAGE_MAP(CIWDoc, COleServerDoc)
	//{{AFX_MSG_MAP(CIWDoc)
	//}}AFX_MSG_MAP
	// Enable default OLE container implementation
	ON_UPDATE_COMMAND_UI(ID_EDIT_PASTE, COleServerDoc::OnUpdatePasteMenu)
	ON_UPDATE_COMMAND_UI(ID_EDIT_PASTE_LINK, COleServerDoc::OnUpdatePasteLinkMenu)
	ON_UPDATE_COMMAND_UI(ID_OLE_EDIT_CONVERT, COleServerDoc::OnUpdateObjectVerbMenu)
	ON_COMMAND(ID_OLE_EDIT_CONVERT, COleServerDoc::OnEditConvert)
	ON_UPDATE_COMMAND_UI(ID_OLE_EDIT_LINKS, COleServerDoc::OnUpdateEditLinksMenu)
	ON_COMMAND(ID_OLE_EDIT_LINKS, COleServerDoc::OnEditLinks)
	ON_UPDATE_COMMAND_UI_RANGE(ID_OLE_VERB_FIRST, ID_OLE_VERB_LAST, COleServerDoc::OnUpdateObjectVerbMenu)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIWDoc construction/destruction

CIWDoc::CIWDoc()
{
	// Use OLE compound files
	EnableCompoundFile();

	// TODO: add one-time construction code here

}

CIWDoc::~CIWDoc()
{
}

BOOL CIWDoc::OnNewDocument()
{


	if (!COleServerDoc::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)

	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CIWDoc server implementation

COleServerItem* CIWDoc::OnGetEmbeddedItem()
{
	// OnGetEmbeddedItem is called by the framework to get the COleServerItem
	//  that is associated with the document.  It is only called when necessary.

	CIWSrvrItem* pItem = new CIWSrvrItem(this);
	ASSERT_VALID(pItem);
	return pItem;
}



/////////////////////////////////////////////////////////////////////////////
// CIWDoc serialization

void CIWDoc::Serialize(CArchive& ar)
{
	if (ar.IsStoring())
	{
		// TODO: add storing code here
	}
	else
	{
		// TODO: add loading code here
	}

	// Calling the base class COleServerDoc enables serialization
	//  of the container document's COleClientItem objects.
	COleServerDoc::Serialize(ar);
}

/////////////////////////////////////////////////////////////////////////////
// CIWDoc diagnostics

#ifdef _DEBUG
void CIWDoc::AssertValid() const
{
	COleServerDoc::AssertValid();
}

void CIWDoc::Dump(CDumpContext& dc) const
{
	COleServerDoc::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CIWDoc commands

