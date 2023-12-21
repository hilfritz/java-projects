// VMSTextLine.h: interface for the VMSTextLine class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TEXTLINE_H__2CC319AB_CFD0_4025_BACD_15933145B8B8__INCLUDED_)
#define AFX_TEXTLINE_H__2CC319AB_CFD0_4025_BACD_15933145B8B8__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VMSShape.h"
namespace vms
{

	enum { ALIGN_LEFT, ALIGN_RIGHT };
	class VmsPage;
	class VMSTextLine : public VMSShape  
	{
		public:
			VMSTextLine(CString _id);
			VMSTextLine(CString id, bool editable, const CString content, int posx, int posy, int height, int width, int linespace, int characterspace, int characters, float scale, int align=ALIGN_LEFT);
			virtual ~VMSTextLine();

			void init(CString id, bool editable, const CString content, int posx, int posy, int height, int width, int linespace, int characterspace, int characters, float scale, int align);
			CString getText() const;
			void Draw(Graphics& graphics, float down_scale = 1, int x =0, int y =0) const;
			void DrawActual(Graphics& graphics, int x =0, int y =0) const;
			int getAlign() const { return m_align; }
			void setText(CString);
			int getLimitText() const { return m_characters; }
			int getColor() const;
			void setColor(int);
			void setCharacterColor(int, int, int);
			void setColorString(CString);
			void setContent(VmsPage&);

		private:
			void setColor(int, int, int);
			Color getColorFromString(int index) const;
			void fillColorString(int colorCode);
			void fillColorString(int colorCode, int sindex, int length);

			int getScaledX() const;
			int getScaledY() const;
			int getScaledHeight() const;
			int getScaledWidth() const;
			int getScaledOffsetX() const;
			int getScaledOffsetY() const;

			int getScaledLineSpace () const;
			int getScaledCharSpace () const;
			int getScaledFontHeight () const;
			int getScaledFontWidth () const;

			// Actual size of TextLine measures
			int m_line_space, m_character_space;
			int m_fontHeight, m_fontWidth;

			// Scaled TextLine measures for display
			__declspec(property(get = getScaledLineSpace)) int m_scaled_line_space;
			__declspec(property(get = getScaledCharSpace)) int m_scaled_character_space;
			__declspec(property(get = getScaledFontHeight)) int m_scaledFontHeight;
			__declspec(property(get = getScaledFontWidth)) int m_scaledFontWidth;

			int m_characters;
			int m_align;
			Color m_color;
			CString m_colorStr;
			CString m_content;
	};
}
#endif // !defined(AFX_TEXTLINE_H__2CC319AB_CFD0_4025_BACD_15933145B8B8__INCLUDED_)
