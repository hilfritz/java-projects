// ColorEditBox1.h: interface for the CColorEditBox class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_COLOREDITBOX1_H__B1AA8121_C4F1_455E_9B2E_2ABB7817FF92__INCLUDED_)
#define AFX_COLOREDITBOX1_H__B1AA8121_C4F1_455E_9B2E_2ABB7817FF92__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "OXDropEdit.h"
#include "ColorPopupMenu.h"
#include "ColorEditBoxPalette.h"

#define COLOR_EDIT_BOX_RETURN 0x124
class CColorEditBoxPalette;
class CColorEditBox : public COXDropEdit <CEdit>
{
	public:
		CColorEditBox();
		virtual ~CColorEditBox();
		virtual void SetButtonColor(int color);
		virtual int GetButtonColor() const { return m_buttonColor; };
		void SetMenu(const CColorEditBoxPalette& palette);
	private:
		CColorPopupMenu m_menu;
		CColorEditBoxPalette m_palette;
		int m_buttonColor;
		static int colorBmpTable[MAX_NUMBER_COLOR];
		int m_colorTable[MAX_NUMBER_COLOR];
		CBitmap m_bmpMenuList[MAX_NUMBER_COLOR];

	protected:
		virtual void OnDropButton();
		virtual BOOL InitializeDropEdit();
		virtual void DrawButtonImage(CDC* pDC, CRect rect, BOOL bPressed);

		afx_msg void OnMenuSelect();
		afx_msg void OnColorAmber();
		afx_msg void OnColorBlue();
		afx_msg void OnColorGreen();
		afx_msg void OnColorRed();
		afx_msg void OnColorWhite();
		afx_msg void OnColorYellow();
		afx_msg void OnColorCyan();
		afx_msg void OnColorPurple();
		afx_msg void OnColorBlack();
		afx_msg UINT OnGetDlgCode();
		afx_msg void OnChar(UINT nChar, UINT nRepCnt, UINT nFlags);

		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_COLOREDITBOX1_H__B1AA8121_C4F1_455E_9B2E_2ABB7817FF92__INCLUDED_)
