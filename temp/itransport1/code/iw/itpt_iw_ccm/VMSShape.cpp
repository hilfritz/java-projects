// VMSShape.cpp: implementation of the VMSShape class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "VMSShape.h"
using namespace vms;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif



//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VMSShape::VMSShape() : m_scale(1), m_posx(0), m_posy(0), m_height(0), m_width(0), m_offsetx(0), m_offsety(0), m_type(VMS_NONE), m_showWireFrame(true), m_parentPage(NULL)
{

}

VMSShape::~VMSShape()
{

}


/** 
 * @brief Check if the point (x, y) is in this shape
 * 
 * @param x
 * @param y
 * 
 * @return TRUE if (x,y) is in this shape, FALSE otherwise
 */
BOOL VMSShape::IsInShape(int x, int y) {
	return ((x >= m_scaledOffsetX + m_scaledPosx) 
			&& (y >= m_scaledOffsetY + m_scaledPosy) 
			&& (x <= m_scaledOffsetX + m_scaledPosx + m_scaledWidth-1) 
			&& (y <= m_scaledOffsetY + m_scaledPosy + m_scaledHeight-1)); 
} 
/** 
 * @brief Draw the wire frame for this shape
 * 
 * @param graphics GDI+ Graphics used to draw
 */
void VMSShape::DrawWireFrame(Graphics& graphics, float down_scale, int x, int y) const
{
	Rect rect((m_scaledPosx+m_scaledOffsetX)/down_scale + x, (m_scaledPosy+m_scaledOffsetY)/down_scale + y, m_scaledWidth/down_scale-1, m_scaledHeight/down_scale-1);
	if (m_showWireFrame == WIRE_GREEN)
	{
		SolidBrush greenSolid(Color(255,0,255,0));
		Pen greenPen(&greenSolid, 1);
		graphics.DrawRectangle(&greenPen,rect);
	}
	else if (m_showWireFrame == WIRE_WHITE)
	{
		SolidBrush whiteSolid(Color(255, 255, 255, 255));
		Pen whitePen(&whiteSolid, 1);
		graphics.DrawRectangle(&whitePen,rect);
	}
}

void VMSShape::DrawActualWireFrame(Graphics& graphics, int x, int y) const
{
	Rect rect((m_posx+m_offsetx) + x, (m_posy+m_offsety) + y, m_width-1, m_height-1);
	if (m_showWireFrame == WIRE_GREEN)
	{
		SolidBrush greenSolid(Color(255,0,255,0));
		Pen greenPen(&greenSolid, 1);
		graphics.DrawRectangle(&greenPen,rect);
	}
	else if (m_showWireFrame == WIRE_WHITE)
	{
		SolidBrush whiteSolid(Color(255, 255, 255, 255));
		Pen whitePen(&whiteSolid, 1);
		graphics.DrawRectangle(&whitePen,rect);
	}
}
