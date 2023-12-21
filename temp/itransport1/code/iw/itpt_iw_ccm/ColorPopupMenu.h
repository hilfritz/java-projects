// ColorPopupMenu.h: interface for the CColorPopupMenu class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_COLORPOPUPMENU_H__6690E1ED_843A_415F_8975_00FFA83C1D35__INCLUDED_)
#define AFX_COLORPOPUPMENU_H__6690E1ED_843A_415F_8975_00FFA83C1D35__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "stdafx.h"
using namespace vms;

class CColorPopupMenu : public CMenu 
{
public:
	CColorPopupMenu();
	virtual ~CColorPopupMenu();
	virtual void MeasureItem(LPMEASUREITEMSTRUCT lpMIS);
	virtual void DrawItem(LPDRAWITEMSTRUCT lpDIS);
};

#endif // !defined(AFX_COLORPOPUPMENU_H__6690E1ED_843A_415F_8975_00FFA83C1D35__INCLUDED_)
