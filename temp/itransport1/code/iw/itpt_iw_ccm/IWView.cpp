// IWView.cpp : implementation of the CIWSrvrItem class
//
// IWView.cpp : 
//
// ------------------------------------------------------------------------- //
// File: SrvrItem.cpp
//
// Objective: Visual C++ View  class implementation 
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
#include "IWView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CIWView

IMPLEMENT_DYNCREATE(CIWView, CView)

BEGIN_MESSAGE_MAP(CIWView, CView)
	//{{AFX_MSG_MAP(CIWView)
	ON_WM_DESTROY()
	ON_WM_SETFOCUS()
	ON_WM_SIZE()
	ON_COMMAND(ID_OLE_INSERT_NEW, OnInsertObject)
	ON_COMMAND(ID_CANCEL_EDIT_CNTR, OnCancelEditCntr)
	ON_COMMAND(ID_CANCEL_EDIT_SRVR, OnCancelEditSrvr)
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT_SCREEN, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CIWView construction/destruction

CIWView::CIWView()
{
	m_pSelection = NULL;
	// TODO: add construction code here

}

CIWView::~CIWView()
{
}

BOOL CIWView::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs
	
	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CIWView drawing

void CIWView::OnDraw(CDC* pDC)
{
	CIWDoc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	// TODO: add draw code for native data here
	// TODO: also draw all OLE items in the document

	// Draw the selection at an arbitrary position.  This code should be
	//  removed once your real drawing code is implemented.  This position
	//  corresponds exactly to the rectangle returned by CIWCntrItem,
	//  to give the effect of in-place editing.

	// TODO: remove this code when final draw code is complete.

	if (m_pSelection == NULL)
	{
		POSITION pos = pDoc->GetStartPosition();
		m_pSelection = (CIWCntrItem*)pDoc->GetNextClientItem(pos);
	}
	if (m_pSelection != NULL)
		m_pSelection->Draw(pDC, CRect(10, 10, 210, 210));
}

void CIWView::OnInitialUpdate()
{
	CView::OnInitialUpdate();

	RECT rc;
//	this->GetClientRect(&rc);
//	GetWindowRect(&rc);
	
	rc.left=6;
	rc.top=87;
	rc.right=716;
	rc.bottom=752;

	//rc.right=(716+6)/2;
	//rc.bottom=(752+87)/2;
	this->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_NOACTIVATE | SWP_NOMOVE | SWP_NOZORDER|SWP_SHOWWINDOW);


	// TODO: remove this code when final selection model code is written
	m_pSelection = NULL;    // initialize selection

}

/////////////////////////////////////////////////////////////////////////////
// CIWView printing

BOOL CIWView::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CIWView::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CIWView::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

void CIWView::OnDestroy()
{
	// Deactivate the item on destruction; this is important
	// when a splitter view is being used.
   CView::OnDestroy();
   COleClientItem* pActiveItem = GetDocument()->GetInPlaceActiveItem(this);
   if (pActiveItem != NULL && pActiveItem->GetActiveView() == this)
   {
      pActiveItem->Deactivate();
      ASSERT(GetDocument()->GetInPlaceActiveItem(this) == NULL);
   }
}


/////////////////////////////////////////////////////////////////////////////
// OLE Client support and commands

BOOL CIWView::IsSelected(const CObject* pDocItem) const
{
	// The implementation below is adequate if your selection consists of
	//  only CIWCntrItem objects.  To handle different selection
	//  mechanisms, the implementation here should be replaced.

	// TODO: implement this function that tests for a selected OLE client item

	return pDocItem == m_pSelection;
}

void CIWView::OnInsertObject()
{
	// Invoke the standard Insert Object dialog box to obtain information
	//  for new CIWCntrItem object.
	COleInsertDialog dlg;
	if (dlg.DoModal() != IDOK)
		return;

	BeginWaitCursor();

	CIWCntrItem* pItem = NULL;
	try
	{
		// Create new item connected to this document.
		CIWDoc* pDoc = GetDocument();
		ASSERT_VALID(pDoc);
		pItem = new CIWCntrItem(pDoc);
		ASSERT_VALID(pItem);

		// Initialize the item from the dialog data.
		if (!dlg.CreateItem(pItem))
			AfxThrowMemoryException();  // any exception will do
		ASSERT_VALID(pItem);
		
        if (dlg.GetSelectionType() == COleInsertDialog::createNewItem)
			pItem->DoVerb(OLEIVERB_SHOW, this);

		ASSERT_VALID(pItem);

		// As an arbitrary user interface design, this sets the selection
		//  to the last item inserted.

		// TODO: reimplement selection as appropriate for your application

		m_pSelection = pItem;   // set selection to last inserted item
		pDoc->UpdateAllViews(NULL);
	}
	catch(CException * e)
	{
		if (pItem != NULL)
		{
			ASSERT_VALID(pItem);
			pItem->Delete();
		}
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = IDP_FAILED_TO_CREATE;
		Dlg.DoModal();
	}
	
	EndWaitCursor();
}


/*************************************************************************
 *
 * OnCancelEditCntr()
 *
 * Parameter :
 *  
 *  
 * Return Value:
 *
 *  void        
 *
 * Description: 
 *   The following command handler provides the standard keyboard
 *  user interface to cancel an in-place editing session.  Here,
 *  the container (not the server) causes the deactivation.
 *
 ************************************************************************/
void CIWView::OnCancelEditCntr()
{
	// Close any in-place active item on this view.
	COleClientItem* pActiveItem = GetDocument()->GetInPlaceActiveItem(this);
	if (pActiveItem != NULL)
	{
		pActiveItem->Close();
	}
	ASSERT(GetDocument()->GetInPlaceActiveItem(this) == NULL);
}


/*************************************************************************
 *
 * OnSetFocus()
 *
 * Parameter :
 *   
 * Return Value:
 *
 *  void        
 *
 * Description: 
 *   Special handling of OnSetFocus and OnSize are required for a container
 *  when an object is being edited in-place.
 *
 ************************************************************************/
void CIWView::OnSetFocus(CWnd* pOldWnd)
{
	COleClientItem* pActiveItem = GetDocument()->GetInPlaceActiveItem(this);
	if (pActiveItem != NULL &&
		pActiveItem->GetItemState() == COleClientItem::activeUIState)
	{
		// need to set focus to this item if it is in the same view
		CWnd* pWnd = pActiveItem->GetInPlaceWindow();
		if (pWnd != NULL)
		{
			pWnd->SetFocus();   // don't call the base class
			return;
		}
	}

	CView::OnSetFocus(pOldWnd);
}

void CIWView::OnSize(UINT nType, int cx, int cy)
{
	CView::OnSize(nType, cx, cy);
	COleClientItem* pActiveItem = GetDocument()->GetInPlaceActiveItem(this);
	if (pActiveItem != NULL)
		pActiveItem->SetItemRects();
}

/////////////////////////////////////////////////////////////////////////////
// OLE Server support

// The following command handler provides the standard keyboard
//  user interface to cancel an in-place editing session.  Here,
//  the server (not the container) causes the deactivation.
void CIWView::OnCancelEditSrvr()
{
	GetDocument()->OnDeactivateUI(FALSE);
}

/////////////////////////////////////////////////////////////////////////////
// CIWView diagnostics

#ifdef _DEBUG
void CIWView::AssertValid() const
{
	CView::AssertValid();
}

void CIWView::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CIWDoc* CIWView::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CIWDoc)));
	return (CIWDoc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CIWView message handlers



