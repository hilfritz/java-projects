// CntrItem.h : interface of the CIWCntrItem class
//

#if !defined(AFX_CNTRITEM_H__4E1196EC_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_CNTRITEM_H__4E1196EC_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CIWDoc;
class CIWView;

class CIWCntrItem : public COleClientItem
{
	DECLARE_SERIAL(CIWCntrItem)

// Constructors
public:
	CIWCntrItem(CIWDoc* pContainer = NULL);
		// Note: pContainer is allowed to be NULL to enable IMPLEMENT_SERIALIZE.
		//  IMPLEMENT_SERIALIZE requires the class have a constructor with
		//  zero arguments.  Normally, OLE items are constructed with a
		//  non-NULL document pointer.

// Attributes
public:
	CIWDoc* GetDocument()
		{ return (CIWDoc*)COleClientItem::GetDocument(); }
	CIWView* GetActiveView()
		{ return (CIWView*)COleClientItem::GetActiveView(); }

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWCntrItem)
	public:
	virtual void OnChange(OLE_NOTIFICATION wNotification, DWORD dwParam);
	virtual void OnActivate();
	protected:
	virtual void OnGetItemPosition(CRect& rPosition);
	virtual void OnDeactivateUI(BOOL bUndoable);
	virtual BOOL OnChangeItemPosition(const CRect& rectPos);
	virtual BOOL CanActivate();
	//}}AFX_VIRTUAL

// Implementation
public:
	~CIWCntrItem();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif
	virtual void Serialize(CArchive& ar);
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_CNTRITEM_H__4E1196EC_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
