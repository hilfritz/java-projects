// ColorEditBoxPalette.h: interface for the CColorEditBoxPalette class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_COLOREDITBOXPALETTE_H__CEAD19E5_3CFB_4466_814F_39CC7D908026__INCLUDED_)
#define AFX_COLOREDITBOXPALETTE_H__CEAD19E5_3CFB_4466_814F_39CC7D908026__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "stdafx.h"

#define MAX_NUMBER_COLOR 9
using namespace vms;

class CColorEditBoxPalette  
{
public:
	CColorEditBoxPalette();
	CColorEditBoxPalette(const CColorEditBoxPalette& palette);
	CColorEditBoxPalette& operator=(const CColorEditBoxPalette& palette);
	virtual ~CColorEditBoxPalette();
	void Reset();
	void AddColor(ShapeColor color, bool show = true);
	int GetSize() const;
	ShapeColor GetColor(int i) const; 
	bool IsShown(int i) const;
	bool IsColorShown(int color) const;
	CString toString() const;
	int GetFirstShownColor() const;
private:
	ShapeColor m_colorTable[MAX_NUMBER_COLOR];
	bool m_showColorTable[MAX_NUMBER_COLOR];
	int noOfColor;
};

#endif // !defined(AFX_COLOREDITBOXPALETTE_H__CEAD19E5_3CFB_4466_814F_39CC7D908026__INCLUDED_)
