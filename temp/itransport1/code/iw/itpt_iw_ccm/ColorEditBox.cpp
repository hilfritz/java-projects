// ColorEditBox1.cpp: implementation of the CColorEditBox class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "resource.h"
#include "ColorEditBox.h"
#include "VmsUtil.h"
using namespace vms;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

int CColorEditBox::colorBmpTable[] = {0};

//////////////////////////////////////////////////////////////////////
// Construction/Destruction //////////////////////////////////////////////////////////////////////

CColorEditBox::CColorEditBox()
{
	CColorEditBox::colorBmpTable[AMBER] = ID_COLOR_AMBER;
	CColorEditBox::colorBmpTable[GREEN] = ID_COLOR_GREEN;
	CColorEditBox::colorBmpTable[RED] = ID_COLOR_RED;
	CColorEditBox::colorBmpTable[BLUE] = ID_COLOR_BLUE;
	CColorEditBox::colorBmpTable[WHITE] = ID_COLOR_WHITE;
	CColorEditBox::colorBmpTable[CYAN] = ID_COLOR_CYAN;
	CColorEditBox::colorBmpTable[YELLOW] = ID_COLOR_YELLOW;
	CColorEditBox::colorBmpTable[PURPLE] = ID_COLOR_PURPLE;
	CColorEditBox::colorBmpTable[BLACK] = ID_COLOR_BLACK;

	m_palette.Reset();
}

CColorEditBox::~CColorEditBox()
{
//	m_menu.DestroyMenu();
}

void CColorEditBox::SetMenu(const CColorEditBoxPalette& palette)
{
	m_palette = palette;
	m_menu.DestroyMenu();
	if (!m_menu.CreatePopupMenu())
			return;
	for (int i = 0; i < m_palette.GetSize(); ++i) {
		ShapeColor color = m_palette.GetColor(i);
		if (m_palette.IsShown(i))
			m_menu.AppendMenu(MF_OWNERDRAW, colorBmpTable[color], (const char*)color);
	}
	AssociateMenu(&m_menu);
}

void CColorEditBox::OnDropButton()
{
	CRect rect;
	GetWindowRect(rect);
	CPoint ptOrigin=rect.BottomRight();
	m_menu.TrackPopupMenu(TPM_RIGHTALIGN | TPM_RIGHTBUTTON, ptOrigin.x, ptOrigin.y+2,this);
}

BOOL CColorEditBox::InitializeDropEdit()
{
	if (!COXDropEdit<CEdit>::InitializeDropEdit())
		return FALSE;
	if (!m_menu.CreatePopupMenu())
		return FALSE;
	for (int i = 0; i < m_palette.GetSize(); ++i) {
		ShapeColor color = m_palette.GetColor(i);
		if (m_palette.IsShown(i))
			m_menu.AppendMenu(MF_OWNERDRAW, colorBmpTable[color], (const char*)color);
	}
	AssociateMenu(&m_menu);

	return TRUE;
}

void CColorEditBox::DrawButtonImage(CDC* pDC, CRect rect, BOOL bPressed)
{
	int R, G, B;
	vms::setRGB(m_buttonColor, R, G, B);

	Graphics graphics(pDC->m_hDC);
	SolidBrush blackSolid(Color(0, 0, 0, 0));
	SolidBrush whiteSolid(Color(255, 255, 255, 255));
	SolidBrush blueSolid(Color(255, 0, 0, 255));
	SolidBrush colorSolid(Color(255, R, G, B));

	Pen blackPen(&blackSolid, 1);
	if(bPressed)
		rect.DeflateRect(1, 1, 0, 0);
	Rect gdiRect(rect.left, rect.top, rect.right, rect.bottom);
	graphics.DrawRectangle(&blackPen, gdiRect);
	graphics.FillRectangle(&colorSolid, gdiRect.X + 1, gdiRect.Y + 1,
			gdiRect.Width -1, gdiRect.Height-1);
}

void CColorEditBox::SetButtonColor(int color)
{
	if ((color == AMBER) || (color == GREEN) || (color == RED)
				|| (color == BLUE) || (color == YELLOW) || (color == WHITE)
				|| (color == CYAN) || (color == PURPLE) || (color == BLACK))
	{
		if (m_palette.IsColorShown(color))
		{
			m_buttonColor = color;
		}
		else if (m_palette.IsColorShown(WHITE))
		{
			m_buttonColor = WHITE;
		}
		else
		{
			m_buttonColor = m_palette.GetFirstShownColor(); 
		}
	}
	else
	{
		m_buttonColor = WHITE;
	}
}

BEGIN_MESSAGE_MAP(CColorEditBox, CEdit)
	ON_COMMAND(ID_COLOR_AMBER, OnColorAmber)
	ON_COMMAND(ID_COLOR_BLUE, OnColorBlue)
	ON_COMMAND(ID_COLOR_GREEN, OnColorGreen)
	ON_COMMAND(ID_COLOR_RED, OnColorRed)
	ON_COMMAND(ID_COLOR_WHITE, OnColorWhite)
	ON_COMMAND(ID_COLOR_YELLOW, OnColorYellow)
	ON_COMMAND(ID_COLOR_CYAN, OnColorCyan)
	ON_COMMAND(ID_COLOR_PURPLE, OnColorPurple)
	ON_COMMAND(ID_COLOR_BLACK, OnColorBlack)
	ON_WM_GETDLGCODE()
	ON_WM_CHAR()
END_MESSAGE_MAP()

void CColorEditBox::OnColorAmber()
{
	SetButtonColor(AMBER);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorBlue()
{
	SetButtonColor(BLUE);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorGreen()
{
	SetButtonColor(GREEN);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorRed()
{
	SetButtonColor(RED);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorWhite()
{
	SetButtonColor(WHITE);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorYellow()
{
	SetButtonColor(YELLOW);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorCyan()
{
	SetButtonColor(CYAN);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorPurple()
{
	SetButtonColor(PURPLE);
	Invalidate();
	UpdateWindow();
}

void CColorEditBox::OnColorBlack()
{
	SetButtonColor(BLACK);
	Invalidate();
	UpdateWindow();
}

UINT CColorEditBox::OnGetDlgCode()
{
	//Include enter and esc keys
	return CWnd::OnGetDlgCode() | DLGC_WANTMESSAGE;
}

void CColorEditBox::OnChar(UINT nChar, UINT nRepCnt, UINT nFlags)
{
	//Process Enter key
	if (nChar == '\r')
	{
		NMHDR nmhdr;
		nmhdr.code 		= NM_RETURN;
		nmhdr.idFrom 	= GetDlgCtrlID();
		nmhdr.hwndFrom 	= GetSafeHwnd();
		GetParent()->SendMessage(WM_NOTIFY, (WPARAM)GetDlgCtrlID(), (LPARAM)&nmhdr);
	}

	CWnd::OnChar(nChar, nRepCnt, nFlags);
}
