// ColorPopupMenu.cpp: implementation of the CColorPopupMenu class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "ColorPopupMenu.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CColorPopupMenu::CColorPopupMenu()
{

}

CColorPopupMenu::~CColorPopupMenu()
{

}

void CColorPopupMenu::MeasureItem(LPMEASUREITEMSTRUCT lpMIS)
{
	lpMIS->itemWidth = SM_CYMENU;
	lpMIS->itemHeight = SM_CYMENU;
}

void CColorPopupMenu::DrawItem(LPDRAWITEMSTRUCT lpDIS)
{
	CDC* pDC = CDC::FromHandle(lpDIS->hDC);
	Graphics graphics(pDC->m_hDC);

	int color = (int)lpDIS->itemData;
	int R, G, B;
	vms::setRGB(color, R, G, B);

	SolidBrush blackSolid(Color(0, 0, 0, 0));
	SolidBrush whiteSolid(Color(255, 255, 255, 255));
	SolidBrush blueSolid(Color(255, 0, 0, 255));
	SolidBrush colorSolid(Color(255, R, G, B));
	Pen whitePen(&whiteSolid, 2);
	Pen bluePen(&blueSolid, 2);
	Pen blackPen(&blackSolid, 2);

	CRect rect = lpDIS->rcItem;
	Rect gdiplusRect(rect.left, rect.top, rect.Width(), rect.Height());

	if (lpDIS->itemAction & ODA_DRAWENTIRE)
	{
		graphics.FillRectangle(&whiteSolid, gdiplusRect.X, gdiplusRect.Y,
				gdiplusRect.Width, gdiplusRect.Height);
		graphics.FillRectangle(&colorSolid, gdiplusRect.X + 1, gdiplusRect.Y + 1, 
				gdiplusRect.Width -1, gdiplusRect.Height -1);

	}

	if ((lpDIS->itemState & ODS_SELECTED) &&
			(lpDIS->itemAction & (ODA_SELECT | ODA_DRAWENTIRE)))
	{
		// Item selected - Highlight item
		graphics.DrawRectangle(&bluePen, gdiplusRect);

	}

	if (!(lpDIS->itemState & ODS_SELECTED) &&
			(lpDIS->itemAction & ODA_SELECT))
	{
		// Item unselected - Revert 
		graphics.DrawRectangle(&whitePen, gdiplusRect);
	}
}
