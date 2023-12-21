// VMSTextLine.cpp: implementation of the VMSTextLine VMSTextLine.cpp
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "VMSTextLine.h"
#include "VmsShape.h"
#include "VmsPage.h"
#include "VmsUtil.h"
#include "StringUtil.h"
#include "IWErrorLog.h"
using namespace vms;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VMSTextLine::VMSTextLine(CString id)
{
	if (id=="1") {
		m_scale = 2;
		m_id ="1";
		m_content = _T("HELLO, WORLD");
		m_posx = 100;
		m_posy = 100;
		m_height = 7;
		m_width = 10;
		m_line_space = 4;
		m_character_space = 2;
	}
	if (id=="2") {
		m_scale = 2;
		m_id="2";
		m_content = _T("HELLO, WORLD");
		m_posx = 100;
		m_posy = 111;
		m_height = 7;
		m_width = 5;
		m_line_space = 4;
		m_character_space = 2;
	}
	m_offsetx = 0;
	m_offsety = 0;
	m_type = VMS_TEXT;
}

VMSTextLine::VMSTextLine(CString id, bool editable, const CString content, int posx,
						 int posy, int height, int width, int line_space, int character_space,
						 int characters, float scale, int align)
{
	init(id, editable, content, posx, posy, height, width, line_space, character_space, characters, scale, align);
}

void VMSTextLine::init(CString id, bool editable, const CString content, int posx,
					   int posy, int height, int width, int line_space, int character_space,
					   int characters, float scale, int align)
{
	m_id = id;
	m_editable = editable;
	m_content = content;
	m_scale = scale;
	m_posx = posx;
	m_posy = posy;
	m_fontHeight = height;
	m_fontWidth = width;
	m_line_space = line_space;
	m_character_space = character_space;
	m_characters = characters;
	m_content = m_content.Left(m_characters);
	//m_height = m_fontHeight + m_line_space;
	m_height = m_fontHeight;
	m_width = (m_fontWidth + m_character_space) * m_characters - m_character_space;
	m_color = 0xFFFFFFFF;
	m_colorStr = "00000000";
	m_offsetx = 0;
	m_offsety = 0;
	m_type = VMS_TEXT;
	m_align = align;
}

VMSTextLine::~VMSTextLine()
{

}

CString VMSTextLine::getText() const
{
	return m_content;
}

/** 
 * @brief Draw the text line. Draw wire frame if the text string is empty.
 * 
 * @param graphics GDI+ Graphics object used to draw
 */
void VMSTextLine::Draw(Graphics& graphics, float down_scale, int x, int y) const
{
	//if (m_content == _T("") && m_showWireFrame) 
	if (m_showWireFrame != 0) 
		DrawWireFrame(graphics, down_scale);
	if (m_content != "") {
		FontFamily fontFamily(L"Arial");
		Font font(&fontFamily, m_scaledFontHeight/down_scale, FontStyleRegular, UnitPixel);
		SolidBrush solidBrush(m_color);
		LPWSTR wc_content = new WCHAR[m_content.GetLength()+1];
		StringUtil::S2W(m_content, wc_content);
		for (int i=0; i<m_content.GetLength(); i++) {
			RectF rectF(x + (m_scaledOffsetX+m_scaledPosx-m_scaled_character_space/2)/down_scale+i*
					(m_scaledFontWidth+m_scaled_character_space)/down_scale, 
					y + (m_scaledOffsetY+m_scaledPosy)/down_scale, 
					(m_scaledFontWidth+m_scaled_character_space)/down_scale, 
					(m_scaledFontHeight)/down_scale + 2);
			SolidBrush blackSolid(Color(255, 0, 0, 0));
			Pen blackPen(&blackSolid, 1);
			WCHAR aCharStr[2];
			aCharStr[0] = (WCHAR)(wc_content[i]);
			aCharStr[1] = '\0';
			StringFormat stringFormat;
			stringFormat.SetAlignment(StringAlignmentCenter);
			solidBrush.SetColor(getColorFromString(i));
			graphics.DrawString(aCharStr, -1, &font, rectF, &stringFormat, &solidBrush);
		}

		delete[] wc_content;
	}
}

void VMSTextLine::DrawActual(Graphics& graphics, int x, int y) const
{
	if (m_showWireFrame != 0) 
		DrawActualWireFrame(graphics);
	if (m_content != "") {
		FontFamily fontFamily(L"Arial");
		Font font(&fontFamily, m_fontHeight, FontStyleRegular, UnitPixel);
		SolidBrush solidBrush(m_color);
		LPWSTR wc_content = new WCHAR[m_content.GetLength()+1];
		StringUtil::S2W(m_content, wc_content);
		for (int i=0; i<m_content.GetLength(); i++) {
			RectF rectF(x + m_offsetx+m_posx-m_character_space/2 + i*(m_fontWidth+m_character_space), 
				y + m_offsety+m_posy, 
				m_fontWidth+m_character_space, 
				m_fontHeight + 2);
			SolidBrush blackSolid(Color(255, 0, 0, 0));
			Pen blackPen(&blackSolid, 1);
			WCHAR aCharStr[2];
			aCharStr[0] = (WCHAR)(wc_content[i]);
			aCharStr[1] = '\0';
			StringFormat stringFormat;
			stringFormat.SetAlignment(StringAlignmentCenter);
			solidBrush.SetColor(getColorFromString(i));
			graphics.DrawString(aCharStr, -1, &font, rectF, &stringFormat, &solidBrush);
		}

		delete[] wc_content;
	}
}

void VMSTextLine::setText(CString text)
{	
	//m_content = text;		WangDa modified to fix bug
	if (m_align == ALIGN_RIGHT)
		StringUtil::PadLeft(text, ' ', m_characters);
	m_content = text;

}

void VMSTextLine::setColor(int R, int G, int B)
{
	ARGB argb = Color::MakeARGB(255, R, G, B);
	m_color.SetValue(argb);
}

/** 
 * @brief the whole text line is set to colorCode
 * 
 * @param colorCode
 *
 * @note colorCode is a number from ShapeColor enum
 * @note m_colorStr, however has color code from its parent's palette
 * @note thus, it is required to convert between the two
 */
void VMSTextLine::setColor(int colorCode)
{
	int R=0, G=0, B=0;
	setRGB(colorCode, R, G, B);
	setColor(R, G, B);

	fillColorString(0);
	for (int i = 0; i < m_parentPage->getPaletteSize(); ++i)
		if (m_parentPage->getColorFromPalette(i) == colorCode)
		{
			fillColorString(i);
			break;
		}
}

void VMSTextLine::setCharacterColor(int colorCode, int sindex, int length)
{
	int R=0, G=0, B=0;
	setRGB(colorCode, R, G, B);
	setColor(R, G, B);
	
	//fillColorString(0);
	for (int i = 0; i < m_parentPage->getPaletteSize(); ++i)
		if (m_parentPage->getColorFromPalette(i) == colorCode)
		{
			//fillColorString(i);
			fillColorString(i, sindex, length);
			break;
		}
}

void VMSTextLine::setColorString(CString colorStr)
{
	if (m_align == ALIGN_RIGHT)
		StringUtil::PadLeft(colorStr, '7', m_characters);

	CString result = "";
	for (int i = 0; i < colorStr.GetLength(); ++i)
	{
		if (colorStr.GetAt(i) == '0')
		{
			result += '7';
		} else
			result += colorStr.GetAt(i);
	}
	
	m_colorStr = result;

	//Set m_color to the first color of the string
	int R=0, G=0, B=0;
	setRGB(m_parentPage->getColorFromPalette((int)m_colorStr[0] - (int)'0')
			, R, G, B);
	setColor(R, G, B);
}

int VMSTextLine::getColor() const
{
	int R = m_color.GetR();
	int B = m_color.GetB();
	int G = m_color.GetG();
	return vms::getColor(R, G, B);
}

Color VMSTextLine::getColorFromString(int index) const
{
	Color result;
	int R=0, G=0, B=0;

	if ((index >= 0) && (index < m_colorStr.GetLength()))
	{
		char cColorCode = m_colorStr[index];
		int iColorCode = (int)cColorCode - (int)'0';
		setRGB(m_parentPage->getColorFromPalette(iColorCode), R, G, B);
	}
	else
	{
		setRGB(WHITE, R, G, B);
	}

	ARGB argb = Color::MakeARGB(255, R, G, B);
	result.SetValue(argb);
	return result;
}

void VMSTextLine::fillColorString(int colorCode)
{
	CString sColor;
	sColor.Format("%d", colorCode);

	CString out = "";
	for (int i = 0; i < m_characters; ++i)
		out += sColor;

	setColorString(out);
}

void VMSTextLine::fillColorString(int colorCode, int sindex, int length)
{
	CString sColor;
	sColor.Format("%d", colorCode);
	Color cTemp;
	
	CString out = "";
	for (int i = 0; i < m_characters; ++i)
	{
		if((length != 0)&&((i<sindex)||(i>(sindex+length-1))))
			out += m_colorStr[i];
		else
			out += sColor;
	}
	
	setColorString(out);
}

void VMSTextLine::setContent(VmsPage& page) {
	VMSShape::setContent(page);
	page.setContent(*this);
}

int VMSTextLine::getScaledX() const
{
	return m_posx * m_scale;
}

int VMSTextLine::getScaledY() const
{
	return m_posy * m_scale;
}

int VMSTextLine::getScaledHeight() const
{
	return m_height * m_scale;
}

int VMSTextLine::getScaledWidth() const
{
	return m_width * m_scale;
}

int VMSTextLine::getScaledOffsetX() const
{
	return m_offsetx * m_scale;
}

int VMSTextLine::getScaledOffsetY() const
{
	return m_offsety * m_scale;
}

int VMSTextLine::getScaledLineSpace () const
{
	return m_line_space * m_scale;
}

int VMSTextLine::getScaledCharSpace () const
{
	return m_character_space * m_scale;
}

int VMSTextLine::getScaledFontHeight () const
{
	return m_fontHeight * m_scale;
}

int VMSTextLine::getScaledFontWidth () const
{
	return m_fontWidth * m_scale;
}
