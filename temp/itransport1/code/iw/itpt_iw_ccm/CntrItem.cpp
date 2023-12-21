// CntrItem.cpp : implementation of the CIWCntrItem class
//
// ------------------------------------------------------------------------- //
// File: CntrItem.cpp
//
// Objective: to implement commondialog functions
// Author	: ST Electronics(Info-Comm)
// Created	: September 2003
// Modified : Zhouliang,Yinghe 8/8/2003
//            Yang xiaobo 01/10/2005
//
// Remarks	: 
// ------------------------------------------------------------------------- //



#include "stdafx.h"
#include "IW.h"

#include "IWDoc.h"
#include "IWView.h"
#include "CntrItem.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIWCntrItem implementation

IMPLEMENT_SERIAL(CIWCntrItem, COleClientItem, 0)

/******************************************************************************************/
/* 										Constructor									      */
/******************************************************************************************/

CIWCntrItem::CIWCntrItem(CIWDoc* pContainer)
	: COleClientItem(pContainer)
{
	// TODO: add one-time construction code here
	
}

/******************************************************************************************/
/* 										Destructor									      */
/******************************************************************************************/

CIWCntrItem::~CIWCntrItem()
{
	// TODO: add cleanup code here
	
}


/*************************************************************************
 *
 * OnChange()
 *
 * Parameter :
 *   OLE_NOTIFICATION nCode   - OLE notification code
 *   DWORD dwParam            - a value passed as a parameter to callback function
 * 
 * Return Value:
 *
 * void           
 *
 * Description: 
 *   When an item is being edited (either in-place or fully open)
 *   it sends OnChange notifications for changes in the state of the
 *   item or visual appearance of its content.
 *
 ************************************************************************/
void CIWCntrItem::OnChange(OLE_NOTIFICATION nCode, DWORD dwParam)
{
	ASSERT_VALID(this);

	COleClientItem::OnChange(nCode, dwParam);



	// TODO: invalidate the item by calling UpdateAllViews
	//  (with hints appropriate to your application)

	GetDocument()->UpdateAllViews(NULL);
		// for now just update ALL views/no hints
}

/*************************************************************************
 *
 * OnChangeItemPosition()
 *
 * Parameter :
 *   const CRect& rectPos  - Crect object to manipulate the windows RECT structure
 *  
 * Return Value:
 *
 * BOOL           -  True if successful ,false otherwise         
 *
 * Description: 
 * During in-place activation CIWCntrItem::OnChangeItemPosition
 *  is called by the server to change the position of the in-place
 *  window.  Usually, this is a result of the data in the server
 *  document changing such that the extent has changed or as a result
 *  of in-place resizing.
 *
 ************************************************************************/
BOOL CIWCntrItem::OnChangeItemPosition(const CRect& rectPos)
{
	ASSERT_VALID(this);


	//
	// The default here is to call the base class, which will call
	//  COleClientItem::SetItemRects to move the item
	//  to the new position.

	if (!COleClientItem::OnChangeItemPosition(rectPos))
		return FALSE;

	// TODO: update any cache you may have of the item's rectangle/extent

	return TRUE;
}


/*************************************************************************
 *
 * OnGetItemPosition()
 *
 * Parameter :
 *
 *  CRect& rPosition   - CRect object to manipulate RECT structure.
 *
 * Return Value:
 *
 * void           
 *
 * Description:  
 *   During in-place activation, CIWCntrItem::OnGetItemPosition
 *  will be called to determine the location of this item.  The default
 *  implementation created from AppWizard simply returns a hard-coded
 *  rectangle.  Usually, this rectangle would reflect the current 
 * 	position of the item relative to the view used for activation.
 *  You can obtain the view by calling CIWCntrItem::GetActiveView.
 *
 ************************************************************************/
void CIWCntrItem::OnGetItemPosition(CRect& rPosition)
{
	ASSERT_VALID(this);



	// TODO: return correct rectangle (in pixels) in rPosition

	rPosition.SetRect(10, 10, 210, 210);
}


/*************************************************************************
 *
 * OnActivate()
 *
 * Parameter :
 *
 * Return Value:
 *
 * void           
 *
 * Description: Allow only one inplace activate item per frame
 *
 ************************************************************************/
void CIWCntrItem::OnActivate()
{
    
    CIWView* pView = GetActiveView();
    ASSERT_VALID(pView);
    COleClientItem* pItem = GetDocument()->GetInPlaceActiveItem(pView);
    if (pItem != NULL && pItem != this)
        pItem->Close();
    
    COleClientItem::OnActivate();
}


/*************************************************************************
 *
 * OnDeactivateUI()
 *
 * Parameter :
 *
 *  BOOL bUndoable   - undo able indicator
 *
 * Return Value:
 *
 * void           
 *
 * Description:  Hide the object if it is not an outside-in object
 *
 ************************************************************************/
void CIWCntrItem::OnDeactivateUI(BOOL bUndoable)
{
	COleClientItem::OnDeactivateUI(bUndoable);

    
    DWORD dwMisc = 0;
    m_lpObject->GetMiscStatus(GetDrawAspect(), &dwMisc);
    if (dwMisc & OLEMISC_INSIDEOUT)
        DoVerb(OLEIVERB_HIDE, NULL);
}


/*************************************************************************
 *
 * Serialize()
 *
 * Parameter :
 *
 *  CArchive& ar    -- Archiver data 
 *
 * Return Value:
 *
 * void           
 *
 * Description:  
 * Call base class first to read in COleClientItem data.
 * Since this sets up the m_pDocument pointer returned from
 * CIWCntrItem::GetDocument, it is a good idea to call
 * the base class Serialize first.
 ************************************************************************/
void CIWCntrItem::Serialize(CArchive& ar)
{
	ASSERT_VALID(this);

	
	COleClientItem::Serialize(ar);

	// now store/retrieve data specific to CIWCntrItem
	if (ar.IsStoring())
	{
		// TODO: add storing code here
	}
	else
	{
		// TODO: add loading code here
	}
}

/*************************************************************************
 *
 * CanActivate()
 *
 * Parameter :
 *
 * Return Value:
 *
 * BOOL           - Ture if success,false otherwise 
 *
 * Description:
 *
 * 	 Editing in-place while the server itself is being edited in-place
 *   does not work and is not supported.  So, disable in-place
 *   activation in this case.
 * 
 *
 ************************************************************************/
BOOL CIWCntrItem::CanActivate()
{

	CIWDoc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	ASSERT(pDoc->IsKindOf(RUNTIME_CLASS(COleServerDoc)));
	if (pDoc->IsInPlaceActive())
		return FALSE;

	// otherwise, rely on default behavior
	return COleClientItem::CanActivate();
}

/////////////////////////////////////////////////////////////////////////////
// CIWCntrItem diagnostics

#ifdef _DEBUG
void CIWCntrItem::AssertValid() const
{
	COleClientItem::AssertValid();
}

void CIWCntrItem::Dump(CDumpContext& dc) const
{
	COleClientItem::Dump(dc);
}
#endif

/////////////////////////////////////////////////////////////////////////////
