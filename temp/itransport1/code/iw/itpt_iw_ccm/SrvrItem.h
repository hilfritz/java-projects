// SrvrItem.h : interface of the CIWSrvrItem class
//

#if !defined(AFX_SRVRITEM_H__4E1196E8_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_SRVRITEM_H__4E1196E8_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CIWSrvrItem : public COleServerItem
{
	DECLARE_DYNAMIC(CIWSrvrItem)

// Constructors
public:
	CIWSrvrItem(CIWDoc* pContainerDoc);

// Attributes
	CIWDoc* GetDocument() const
		{ return (CIWDoc*)COleServerItem::GetDocument(); }

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWSrvrItem)
	public:
	virtual BOOL OnDraw(CDC* pDC, CSize& rSize);
	virtual BOOL OnGetExtent(DVASPECT dwDrawAspect, CSize& rSize);
	//}}AFX_VIRTUAL

// Implementation
public:
	~CIWSrvrItem();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:
	virtual void Serialize(CArchive& ar);   // overridden for document i/o
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_SRVRITEM_H__4E1196E8_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
