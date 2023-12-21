// SimulationView.cpp : implementation of the CSimulationView class
//

#include "stdafx.h"
#include "Simulation.h"

#include "SimulationDoc.h"
#include "SimulationView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSimulationView

IMPLEMENT_DYNCREATE(CSimulationView, CView)

BEGIN_MESSAGE_MAP(CSimulationView, CView)
	//{{AFX_MSG_MAP(CSimulationView)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
	// Standard printing commands
	ON_COMMAND(ID_FILE_PRINT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_PREVIEW, CView::OnFilePrintPreview)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSimulationView construction/destruction

CSimulationView::CSimulationView()
{
	// TODO: add construction code here
}


CSimulationView::~CSimulationView()
{
}


BOOL CSimulationView::PreCreateWindow(CREATESTRUCT& cs)
{
	// TODO: Modify the Window class or styles here by modifying
	//  the CREATESTRUCT cs

	return CView::PreCreateWindow(cs);
}

/////////////////////////////////////////////////////////////////////////////
// CSimulationView drawing

void CSimulationView::OnDraw(CDC* pDC)
{
	CSimulationDoc* pDoc = GetDocument();
	ASSERT_VALID(pDoc);
	//pDC->TextOut(0,0,"This is CSimulationView");

	CFont font;

	VERIFY(font.CreateFont(
	50,                        // nHeight
	10,                         // nWidth
	0,                         // nEscapement
	0,                         // nOrientation
	FW_NORMAL,                 // nWeight
	FALSE,                     // bItalic
	FALSE,                     // bUnderline
	0,                         // cStrikeOut
	ANSI_CHARSET,              // nCharSet
	OUT_DEFAULT_PRECIS,        // nOutPrecision
	CLIP_DEFAULT_PRECIS,       // nClipPrecision
	DEFAULT_QUALITY,           // nQuality
	DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	"Arial"));                 // lpszFacename

	
	// Do something with the font just created...
	CClientDC dc(this);  
	
	CFont* def_font = dc.SelectObject(&font);
	
	RECT rect;

	GetClientRect(&rect);

	CBrush brush(RGB(0,100,255));

	pDC->FillRect(&rect,&brush);

	dc.SetBkColor(RGB(0,255,255));

	dc.SetTextColor(RGB(255,255,255));

//	dc.SetBkMode(TRANSPARENT);	
	
	dc.TextOut((rect.right-rect.left)/2.8, (rect.bottom-rect.top)/3, " ITransport Simulation");
	
	dc.TextOut((rect.right-rect.left)/3, (rect.bottom-rect.top)/2, "(CET Technologies Pte Ltd)");
	
	dc.SelectObject(def_font);
	
	



	// TODO: add draw code for native data here
}

/////////////////////////////////////////////////////////////////////////////
// CSimulationView printing

BOOL CSimulationView::OnPreparePrinting(CPrintInfo* pInfo)
{
	// default preparation
	return DoPreparePrinting(pInfo);
}

void CSimulationView::OnBeginPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add extra initialization before printing
}

void CSimulationView::OnEndPrinting(CDC* /*pDC*/, CPrintInfo* /*pInfo*/)
{
	// TODO: add cleanup after printing
}

/////////////////////////////////////////////////////////////////////////////
// CSimulationView diagnostics

#ifdef _DEBUG
void CSimulationView::AssertValid() const
{
	CView::AssertValid();
}

void CSimulationView::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

CSimulationDoc* CSimulationView::GetDocument() // non-debug version is inline
{
	ASSERT(m_pDocument->IsKindOf(RUNTIME_CLASS(CSimulationDoc)));
	return (CSimulationDoc*)m_pDocument;
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
