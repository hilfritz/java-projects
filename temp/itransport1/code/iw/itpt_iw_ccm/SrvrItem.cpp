// SrvrItem.cpp : implementation of the CIWSrvrItem class
//
// SrvrItem.cpp : 
//
// ------------------------------------------------------------------------- //
// File: SrvrItem.cpp
//
// Objective: CIWSrvrItem OLE class implementation 
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //


#include "stdafx.h"
#include "IW.h"

#include "IWDoc.h"
#include "SrvrItem.h"
#include "CntrItem.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIWSrvrItem implementation

IMPLEMENT_DYNAMIC(CIWSrvrItem, COleServerItem)

CIWSrvrItem::CIWSrvrItem(CIWDoc* pContainerDoc)
	: COleServerItem(pContainerDoc, TRUE)
{
	// TODO: add one-time construction code here
	//  (eg, adding additional clipboard formats to the item's data source)
}

CIWSrvrItem::~CIWSrvrItem()
{
	// TODO: add cleanup code here
}

/*************************************************************************
 *
 * Serialize()
 *
 * Parameter :
 *  CArchive& ar   - Archive data 
 *  
 * Return Value:
 *
 *  void        
 *
 * Description: 
 *   CIWSrvrItem::Serialize will be called by the framework if
 *  the item is copied to the clipboard.  This can happen automatically
 *  through the OLE callback OnGetClipboardData.  A good default for
 *  the embedded item is simply to delegate to the document's Serialize
 *  function.  If you support links, then you will want to serialize
 *  just a portion of the document.
 *
 ************************************************************************/
void CIWSrvrItem::Serialize(CArchive& ar)
{


	if (!IsLinkedItem())
	{
		CIWDoc* pDoc = GetDocument();
		ASSERT_VALID(pDoc);
		pDoc->Serialize(ar);
	}
}


/*************************************************************************
 *
 * Serialize()
 *
 * Parameter :
 *  DVASPECT dwDrawAspect, CSize& rSize
 *  
 * Return Value:
 *
 *  BOOL        True if successful , false otherwise       
 *
 * Description: 
 *   Most applications, like this one, only handle drawing the content
 * aspect of the item.  If you wish to support other aspects, such
 * as DVASPECT_THUMBNAIL (by overriding OnDrawEx), then this
 * implementation of OnGetExtent should be modified to handle the
 * additional aspect(s).
 *
 ************************************************************************/
BOOL CIWSrvrItem::OnGetExtent(DVASPECT dwDrawAspect, CSize& rSize)
{
	

	if (dwDrawAspect != DVASPECT_CONTENT)
		return COleServerItem::OnGetExtent(dwDrawAspect, rSize);

	// CIWSrvrItem::OnGetExtent is called to get the extent in
	//  HIMETRIC units of the entire item.  The default implementation
	//  here simply returns a hard-coded number of units.

	CIWDoc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);

	// TODO: replace this arbitrary size

	rSize = CSize(3000, 3000);   // 3000 x 3000 HIMETRIC units

	return TRUE;
}

BOOL CIWSrvrItem::OnDraw(CDC* pDC, CSize& rSize)
{
	// Remove this if you use rSize
	UNREFERENCED_PARAMETER(rSize);

	CIWDoc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);

	// TODO: set mapping mode and extent
	//  (The extent is usually the same as the size returned from OnGetExtent)
	pDC->SetMapMode(MM_ANISOTROPIC);
	pDC->SetWindowOrg(0,0);
	pDC->SetWindowExt(3000, 3000);

	// TODO: add drawing code here.  Optionally, fill in the HIMETRIC extent.
	//  All drawing takes place in the metafile device context (pDC).

	// TODO: also draw embedded CIWCntrItem objects.

	// The following code draws the first item at an arbitrary position.

	// TODO: remove this code when your real drawing code is complete

	POSITION pos = pDoc->GetStartPosition();
	CIWCntrItem* pItem = (CIWCntrItem*)pDoc->GetNextClientItem(pos);
	if (pItem != NULL)
		pItem->Draw(pDC, CRect(10, 10, 1010, 1010));
	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CIWSrvrItem diagnostics

#ifdef _DEBUG
void CIWSrvrItem::AssertValid() const
{
	COleServerItem::AssertValid();
}

void CIWSrvrItem::Dump(CDumpContext& dc) const
{
	COleServerItem::Dump(dc);
}
#endif

/////////////////////////////////////////////////////////////////////////////
