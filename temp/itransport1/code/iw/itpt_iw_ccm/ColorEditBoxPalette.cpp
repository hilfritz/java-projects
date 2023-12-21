// ColorEditBoxPalette.cpp: implementation of the CColorEditBoxPalette class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "ColorEditBoxPalette.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

using namespace vms;
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CColorEditBoxPalette::CColorEditBoxPalette():noOfColor(0)
{
	Reset();
}

CColorEditBoxPalette::~CColorEditBoxPalette()
{

}

CColorEditBoxPalette::CColorEditBoxPalette(const CColorEditBoxPalette& palette)
{
	if (this != &palette)
	{
		Reset();
		for (int i = 0; i < palette.GetSize(); ++i) 
		{
			AddColor(palette.GetColor(i), palette.IsShown(i));
		}
	}
}

CColorEditBoxPalette& CColorEditBoxPalette::operator=(const CColorEditBoxPalette& palette)
{
	if (this != &palette) {
		Reset();
		for (int i = 0; i < palette.GetSize(); ++i) 
		{
			AddColor(palette.GetColor(i), palette.IsShown(i));
		}
	}
	return *this;
}

void CColorEditBoxPalette::Reset()
{
	for (int i = 0; i < MAX_NUMBER_COLOR; ++i) {
		m_colorTable[i] = WHITE;
		m_showColorTable[i] = false;
	}
	noOfColor = 0;
}

void CColorEditBoxPalette::AddColor(ShapeColor color, bool show)
{
	if (noOfColor == MAX_NUMBER_COLOR)
		return;
	else {
		m_colorTable[noOfColor] = color;
		m_showColorTable[noOfColor] = show;
		noOfColor++;
	}
}

int CColorEditBoxPalette::GetSize() const
{
	return noOfColor;
}

ShapeColor CColorEditBoxPalette::GetColor(int i) const
{
	if (i>=0 && i < MAX_NUMBER_COLOR)
		return m_colorTable[i];
	else
		return WHITE;
}

bool CColorEditBoxPalette::IsShown(int i) const
{
	if (i >= 0 && i < MAX_NUMBER_COLOR)
		return m_showColorTable[i];
	else
		return false;
}

bool CColorEditBoxPalette::IsColorShown(int color) const
{
	for (int i = 0; i < MAX_NUMBER_COLOR; ++i)
	{
		if ((color == m_colorTable[i]) && (m_showColorTable[i]))
			return true;
	}
	return false;
}

CString CColorEditBoxPalette::toString() const 
{
	CString out;
	for (int i = 0; i < MAX_NUMBER_COLOR; ++i)
	{
		CString number;
		number.Format("%d", GetColor(i));
		out+=number;
	}
	return out;
}

int CColorEditBoxPalette::GetFirstShownColor() const
{
	for (int i = 0; i < MAX_NUMBER_COLOR; ++i)
	{
		if (m_showColorTable[i])
		{
			return m_colorTable[i];
		}
	}

	return WHITE;
}
