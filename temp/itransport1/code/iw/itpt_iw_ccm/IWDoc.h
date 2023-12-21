// IWDoc.h : interface of the CIWDoc class
//
/////////////////////////////////////////////////////////////////////////////

#if !defined(AFX_IWDOC_H__4E1196E3_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#define AFX_IWDOC_H__4E1196E3_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


class CIWSrvrItem;
class CMainFrame;

class CIWDoc : public COleServerDoc
{
protected: // create from serialization only
	CIWDoc();
	DECLARE_DYNCREATE(CIWDoc)

// Attributes
public:
	CIWSrvrItem* GetEmbeddedItem()
		{ return (CIWSrvrItem*)COleServerDoc::GetEmbeddedItem(); }

// Operations
public:
	//BOOLEAN SvrConnectedSockSendTestData(CSvrConnectedSock* oSvrConnectedSocket);
	//BOOLEAN SvrConnectedSockSendTestData();

//	RecGisIrEcr stGisIrEcr;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIWDoc)
	public:
	virtual BOOL OnNewDocument();
	virtual void Serialize(CArchive& ar);
	protected:
	virtual COleServerItem* OnGetEmbeddedItem();
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CIWDoc();
#ifdef _DEBUG
	virtual void AssertValid() const;
	virtual void Dump(CDumpContext& dc) const;
#endif

protected:

// Generated message map functions
protected:
	//{{AFX_MSG(CIWDoc)
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IWDOC_H__4E1196E3_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
