// VmsPage.cpp: implementation of the VmsPage class.
//
//////////////////////////////////////////////////////////////////////
#pragma warning(disable: 4786)

#include "stdafx.h"
#include "IW.h"
#include "MainFrm.h"
#include "VmsShape.h"
#include "VmsContainer.h"
#include "VmsPage.h"
#include "VMSTextLine.h"
#include "VMSBitmap.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsViewerCtrl.h"
#include "StringUtil.h"
#include "VmsTemplateLoader.h"
#include "pugixml.hpp"
#include "atlbase.h"
#include "atlconv.h"
#include <string>
#include <list>
#include "IWErrorLog.h"
using namespace std;
using namespace pugi;
using namespace vms;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VmsPage::VmsPage(VmsContainer* parent): m_templateId("0"), m_scale(1), m_height(0), m_width(0),
	m_backgroundID(0), m_offsetx(0), m_offsety(0), m_pageNo(1),
	m_bTemplateLoaded(FALSE), m_currentMode(0), m_lastMode(0),
	m_parentContainer(parent)
{
	setOffset(0, 0);
}

VmsPage::VmsPage(CString path) : m_pageNo(1)
{
	xml_document doc;
	loadXml(doc, path);

	xml_node templt;
	loadCommonTemplateAttribute(doc, templt);
	loadScaleAttribute(templt);
	loadTextlineAttribute(templt);
	loadPictureAttribute(templt);

	setOffset(0, 0);
	m_bTemplateLoaded = TRUE;
}

VmsPage::~VmsPage()
{
	deleteAllShapes();
	deleteAllList();
}

/**
 * @brief Load template based on m_templateId
 * @pre m_templateId must be set
 */
void VmsPage::LoadTemplate()
{
	ASSERT(m_templateId != "");
	if (m_templateId != "")
	{
		CString content = vms::getTemplateContent(m_templateId);
		LoadTemplateFromBuffer(content);
	}
	else
		throw(VmsException("VmsPage::LoadTemplate() No template ID specified"));
}

void VmsPage::LoadTemplate(CString path)
{
	deleteAllShapes();
	deleteAllList();

	xml_document doc;
	//TODO: Add exception handling here for loadXml()
	loadXml(doc, path);

	xml_node templt;
	loadCommonTemplateAttribute(doc, templt);
	loadScaleAttribute(templt);
	loadTextlineAttribute(templt);
	loadPictureAttribute(templt);

	setOffset(m_offsetx, m_offsety);
	m_bTemplateLoaded = TRUE;
}

void VmsPage::LoadTemplateFromBuffer(CString buffer)
{
	deleteAllShapes();
	deleteAllList();

	xml_document doc;
	//TODO: Add exception handling here for loadXml()
	loadXmlFromBuffer(doc, buffer);

	xml_node templt;
	loadCommonTemplateAttribute(doc, templt);
	loadScaleAttribute(templt);
	loadTextlineAttribute(templt);
	loadPictureAttribute(templt);

	setOffset(m_offsetx, m_offsety);
	m_bTemplateLoaded = TRUE;
}

void VmsPage::loadXml(xml_document& doc, CString path)
{
	const char* cpath = (char*)(LPCTSTR)(path);
	//TODO: Add exception handling
	doc.load_file(cpath);
}

void VmsPage::loadXmlFromBuffer(xml_document& doc, CString buffer)
{
	//TODO: Add exception handling
	doc.load((const char*)buffer);
}

void VmsPage::loadCommonTemplateAttribute(xml_document& doc, xml_node& templt)
{
	//TODO: Add exception handling
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	templt = doc.child("template");
	m_type = templt.attribute("type").value();
	m_templateId = templt.attribute("id").value();
	m_name = getTemplateName(m_templateId);
	m_height = atoi(templt.child("size").attribute("height").value());
	m_width = atoi(templt.child("size").attribute("width").value());
	m_backgroundID = atoi(templt.child("background").attribute("id").value());
}

void VmsPage::loadScaleAttribute(xml_node& templt)
{
	CString vmsType = templt.attribute("type").value();
	m_scale = getPaintScale(vmsType);
}

void VmsPage::loadTextlineAttribute(xml_node& templt)
{
	// CIWErrorLog log;
	// log.Trace("VmsPage::loadTextlineAttribute", "Type - [%s], Scale - [%f]", templt.attribute("type").value(), m_scale);

	xml_node txtlns = templt.child("textlines");

	/*			WangDa modified for mixed-font templates for EA
	
	  
	int fontHeight = atoi(txtlns.child("fontsize").attribute("height").value());
	int fontWidth = atoi(txtlns.child("fontsize").attribute("width").value());
	int linespace = atoi(txtlns.child("linespace").first_child().value());
	int characterspace = atoi(txtlns.child("characterspace").first_child().value());*/

	int count = 0;
	for (xml_node textline = txtlns.child("textline");textline;
			textline = textline.next_sibling("textline")) {
		CString id = textline.attribute("id").value();
		CString sEditable = textline.attribute("editable").value();
		bool editable = (sEditable == "true");
		/*----------------------WangDa added for mixed-font templates for EA-------------------*/
		int fontHeight = atoi(textline.child("fontsize").attribute("height").value());
		int fontWidth = atoi(textline.child("fontsize").attribute("width").value());
		int linespace = atoi(textline.child("linespace").first_child().value());
		int characterspace = atoi(textline.child("characterspace").first_child().value());
		/*-------------------------------------------------------------------------------------*/
		int posx = atoi(textline.child("position").attribute("x").value());
		int posy = atoi(textline.child("position").attribute("y").value());
		int characters = atoi(textline.child("characters").first_child().value());
		CString sAlign = textline.attribute("align").value();
		int align = (sAlign == "right")?ALIGN_RIGHT:ALIGN_LEFT;
		VMSTextLine* tline = new VMSTextLine(id, editable, "", posx, posy,
				fontHeight, fontWidth,
				linespace, characterspace, characters, m_scale, align);
		m_shapeList.push_back(tline);
		m_textLineLengthList.push_back(characters);
		addTextLine(StringUtil::DuplicateChar(' ', characters), WHITE, characters);
		
		if(sEditable != "false")
			m_textLineEditableList.push_back(true);
		else
			m_textLineEditableList.push_back(false);

		count++;
	}
	m_noOfTextLine = count;
}

void VmsPage::loadPictureAttribute(xml_node& templt)
{
	// CIWErrorLog log;
	// log.Trace("VmsPage::loadPictureAttribute", "Type - [%s], Scale - [%f]", templt.attribute("type").value(), m_scale);

	xml_node pictures = templt.child("pictures");
	int count = 0;
	for (xml_node picture = pictures.child("picture"); picture;
			picture = picture.next_sibling("picture")) {
		CString id = picture.attribute("id").value();
		CString sEditable = picture.attribute("editable").value();
		bool editable = (sEditable == "true");

		if(sEditable != "false")
			m_picCodeEditableList.push_back(true);
		else
			m_picCodeEditableList.push_back(false);

		int pictHeight = atoi(picture.child("size").attribute("height").value());
		int pictWidth = atoi(picture.child("size").attribute("width").value());
		int posx = atoi(picture.child("position").attribute("x").value());
		int posy = atoi(picture.child("position").attribute("y").value());
		CString picCode = picture.child("code").first_child().value();
		picCode.TrimLeft();
		picCode.TrimRight();
		if (picCode == "")
		{
			picCode = getBlankPictoId(pictWidth, pictHeight);
			addPic(picCode);
			VMSBitmap* pict = new VMSBitmap(id, editable, pictHeight, pictWidth, posx, posy, getPicFileName(picCode, m_type), m_scale);
			m_shapeList.push_back(pict);
		}
		else
		{
			//if the <code> child node is not empty,
			//this is a fixed pictogram, only for show
			addFixedPic(picCode);
			VMSBitmap* pict = new VMSBitmap(id, editable, pictHeight, pictWidth, posx, posy, getPicFileName(picCode, m_type), m_scale, true);
			m_shapeList.push_back(pict);
		}

		count++;
	}
	m_noOfPic = count;
}

float VmsPage::getPaintScale(CString vmsType)
{
	float scale;
	if (vmsType.CompareNoCase("TIP") == 0)
	{
		scale = 1.35;
	}
	else if (vmsType.CompareNoCase("TEP") == 0)
	{
		scale = 1.25;
	}
	else if (vmsType.CompareNoCase("TTP") == 0)
	{
		scale = 2;
	}
	else if (vmsType.CompareNoCase("TSP") == 0
		|| vmsType.CompareNoCase("TIC") == 0)
	{
		scale = 1;
	}
	else // RVMS, CVMS, VMS1, VMS2
	{
		scale = 2;
	}

	return scale;
}

float VmsPage::getExportScale(CString vmsType)
{
	float scale;
	if (vmsType.CompareNoCase("TIP") == 0)
	{
		scale = 0.8;
	}
	else if (vmsType.CompareNoCase("TEP") == 0)
	{
		scale = 0.8;
	}
	else if (vmsType.CompareNoCase("TTP") == 0)
	{
		scale = 1.6;
	}
	else if (vmsType.CompareNoCase("TSP") == 0
		|| vmsType.CompareNoCase("TIC") == 0)
	{
		scale = 1.6;
	}
	else // RVMS, CVMS, VMS1, VMS2
	{
		scale = 2;
	}

	return scale;

}

void VmsPage::setPaintScale()
{
	m_scale = getPaintScale(m_type);
}

void VmsPage::Draw(Graphics& graphics, float down_scale, int x, int y, int width, int height)
{
	m_scale = getPaintScale(m_type);
	DrawBackground(graphics, down_scale, x, y, width, height);

	if (getCurrentMode() != VMS_BLANK)
	{
		DrawShapes(graphics, m_scale, down_scale, x, y);
	}
}

void VmsPage::setExportScale()
{
	m_scale = getExportScale(m_type);
}

void VmsPage::DrawExport(Graphics& graphics, float down_scale, int x, int y, int width, int height)
{
	m_scale = getExportScale(m_type);
	DrawBackground(graphics, down_scale, x, y, width, height);

	if (getCurrentMode() != VMS_BLANK)
	{
		DrawShapes(graphics, m_scale, down_scale, x, y);
	}
}

void VmsPage::DrawActual(Graphics& graphics, int x, int y)
{
	DrawActualBackground(graphics, x, y);

	if (getCurrentMode() != VMS_BLANK)
	{
		DrawActualShapes(graphics, x, y);
	}
}

void VmsPage::DrawBackground(Graphics& graphics, float down_scale, int x, int y, int width, int height) const
{
	SolidBrush blackSolid(Color(255, 0, 0, 0));
	Pen blackPen(&blackSolid, 1);
	Rect rect(m_offsetx + x, m_offsety + y,
			width/down_scale+1, height/down_scale+1);
	graphics.DrawRectangle(&blackPen, rect);
	graphics.FillRectangle(&blackSolid, rect);
}

void VmsPage::DrawActualBackground(Graphics& graphics, int x, int y) const
{
	SolidBrush blackSolid(Color(255, 0, 0, 0));
	Pen blackPen(&blackSolid, 1);
	Rect rect(m_offsetx + x, m_offsety + y,
		m_width-1, m_height-1);
	graphics.DrawRectangle(&blackPen, rect);
	graphics.FillRectangle(&blackSolid, rect);
}

void VmsPage::DrawShapes(Graphics& graphics, float scale, float down_scale, int x, int y) const
{
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
	{
		(*it)->setScale(scale);
		(*it)->Draw(graphics, down_scale, x, y);
	}
}

void VmsPage::DrawActualShapes(Graphics& graphics, int x, int y) const
{
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
	{
		(*it)->DrawActual(graphics, x, y);
	}
}

int VmsPage::getHeight() const
{
	return m_height;
}

int VmsPage::getWidth() const
{
	return m_width;
}

int VmsPage::getScaledHeight() const
{
	return m_height*m_scale;
}

int VmsPage::getScaledWidth() const
{
	return m_width*m_scale;
}

int VmsPage::getTypeAt(int x, int y) const
{
	int result = VMS_NONE;
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y))
			return (*it)->getType();
	return result;
}

CString VmsPage::getTextAt(int x, int y) const
{
	CString result = _T("");
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y))
			return (*it)->getText();
	return result;
}

int VmsPage::getTextAlignAt(int x, int y)
{
	list<VMSShape*>::iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y))
			return ((VMSTextLine*)(*it))->getAlign();
	return ALIGN_LEFT;
}

int VmsPage::getLimitTextAt(int x, int y) const
{
	int result = 0;
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y))
			return (*it)->getLimitText();
	return result;
}

int VmsPage::getColorTextAt(int x, int y) const
{
	int result = WHITE;
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y))
			return (*it)->getColor();
	return result;
}

void VmsPage::setTextAt(int x, int y, CString text)
{
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y)) {
			(*it)->setText(text);
			int id = strtol((*it)->getId(), NULL, 10);
			setTextLine(id-1, (*it)->getText());
		}
}

/**
 * @brief Set offset (x, y) for the template and all of its shape
 *
 * @param x
 * @param y
 * @see Draw()
 */
void VmsPage::setOffset(int x, int y)
{
	// CIWErrorLog log;
	// log.Trace("VmsPage::setOffset", "start. X - [%d], Y - [%d]", x, y);

	m_offsetx = x;
	m_offsety = y;

	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it) {
		(*it)->setOffsetX(x);
		(*it)->setOffsetY(y);
	}

	// log.Trace("VmsPage::setOffset", "end.");
}

CRect VmsPage::getShapeSize(CPoint point)
{
	CRect rect(0,0,0,0);
	if (m_shapeList.empty())
		return rect;

	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
	{
		if ((*it)->IsInShape(point.x, point.y))
		{
			rect.SetRect(
					m_offsetx + (*it)->getX(),
					m_offsety + (*it)->getY(),
					m_offsetx + (*it)->getX() + (*it)->getWidth(),
					m_offsety + (*it)->getY() + (*it)->getHeight());
		}
	}

	return rect;
}

CRect VmsPage::getScaledShapeSize(CPoint point)
{
	CRect rect(0,0,0,0);
	if (m_shapeList.empty())
		return rect;

	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
	{
		if ((*it)->IsInShape(point.x, point.y))
		{
			rect.SetRect(
			m_scaledOffsetX + (*it)->getScaledX(),
			m_scaledOffsetY + (*it)->getScaledY(),
			m_scaledOffsetX + (*it)->getScaledX() + (*it)->getScaledWidth(),
			m_scaledOffsetY + (*it)->getScaledY() + (*it)->getScaledHeight());
		}
	}

	return rect;
}

void VmsPage::setColorAt(int x, int y, int color)
{
	ASSERT(!m_shapeList.empty());
	if (!m_shapeList.empty()) {
		list<VMSShape*>::const_iterator it;
		for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
			if ((*it)->IsInShape(x, y)) {
				(*it)->setColor(color);
				int id = strtol((*it)->getId(), NULL, 10);
				setColorCode(id-1, color);
			}
	}
	else
		throw(VmsException("Shape list is empty"));
}

void VmsPage::setColorAt(int x, int y, int sindex, int length, int color)
{
	ASSERT(!m_shapeList.empty());
	if (!m_shapeList.empty()) {
		list<VMSShape*>::const_iterator it;
		for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
			if ((*it)->IsInShape(x, y)) {
				(*it)->setCharacterColor(color, sindex, length);
				int id = strtol((*it)->getId(), NULL, 10);
				setColorCode(id-1, color, sindex, length);
			}
	}
	else
		throw(VmsException("Shape list is empty"));
}

ShapeColor VmsPage::getColorFromPalette(int index)
{
	if (m_parentContainer != NULL)
		return m_parentContainer->getColorFromPalette(index);
	else {
		// CIWErrorLog log;
		// log.InsertLog("VmsPage::getColorFromPalette(int index)", "null parent container", "");
		return WHITE;
	}
}

int VmsPage::getPaletteSize()
{
	if (m_parentContainer != NULL)
		return m_parentContainer->getPaletteSize();
	else {
		// CIWErrorLog log;
		// log.InsertLog("VmsPage::getColorFromPalette(int index)", "null parent container", "");
		return 0;
	}
}

void VmsPage::deleteAllShapes()
{
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		delete (*it);
	m_shapeList.clear();
}

void VmsPage::deleteAllList()
{
	m_colorCodeList.clear();
	m_picCodeList.clear();
	m_textLineList.clear();
	m_textLineEditableList.clear();
	m_picCodeEditableList.clear();
	m_textLineLengthList.clear();
	m_textColorList.clear();
}

/**
 * @brief Initialize shape list based on template id and set shape content
 * (path for VmsBitmap and text for VmsTextLine).
 * Visitor pattern applied.
 *
 * @pre Template must be loaded
 * @see http://en.wikipedia.org/wiki/Visitor_pattern
 */
void VmsPage::setContent() {
	ASSERT(m_templateId != "");
	ASSERT(m_bTemplateLoaded);
	if (m_bTemplateLoaded)
	{
		list<VMSShape*>::const_iterator it;
		for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it) {
			(*it)->setScale(m_scale);
			(*it)->setContent(*this);
			setWireFrame(it);
		}
	}
	else
	{
		throw(VmsException("Template must be loaded before VmsPage's contents are set"));
	}
}

void VmsPage::setWireFrame(list<VMSShape*>::const_iterator it)
{
	if ((getCurrentMode() == VMS_HARD_READ_ONLY)
			|| (getCurrentMode() == VMS_SOFT_READ_ONLY)) {
			(*it)->setWireFrame(WIRE_NONE);
	}
	else if (getCurrentMode() == VMS_WIRE_READ_ONLY) {
			(*it)->setWireFrame(WIRE_WHITE);
	}
	else if (getCurrentMode() == VMS_CUSTOM_EDITABLE) {
		if ((*it)->isEditable())
			(*it)->setWireFrame(WIRE_GREEN);
		else
			(*it)->setWireFrame(WIRE_WHITE);
	}
	else if (getCurrentMode() == VMS_NORMAL_EDITABLE){
		if ((*it)->isEditable())
			(*it)->setWireFrame(WIRE_WHITE);
		else
			(*it)->setWireFrame(WIRE_GREEN);
	}
	else {
		(*it)->setWireFrame(WIRE_GREEN);
	}
}

void VmsPage::setContent(VMSBitmap& bitmap) {
	int id = strtol(bitmap.getId(), NULL, 10);
	CString picCode = getPicCode(id-1);
	int iPicCode = strtol(picCode, NULL, 10);
	bitmap.setPic(iPicCode, m_type);
	setPicCode(id-1, iPicCode);
}

void VmsPage::setContent(VMSTextLine& textline) {
	int id = strtol(textline.getId(), NULL, 10);
	CString text = "";
	int colorCode = WHITE;
	CString colorString = "";
	try {
		text = getTextLine(id-1);
		colorCode = getColorCode(id-1);
		colorString = getColorString(id-1);
		text = text.Left(textline.getLimitText());
		textline.setText(text);
		if (colorString != "")
			textline.setColorString(colorString);
		else
			textline.setColor(colorCode);

		setTextLine(id-1, text); // Truncate text
	}
	catch (VmsException& e) {
		// CIWErrorLog log;
		// log.Error("VmsPage::setContent()", e.getMessage());
	}
}

void VmsPage::resetContent()
{
	//Fixed pictograms are not affected by this method
	std::vector<CString>::iterator it;
	for (it = m_picCodeList.begin(); it != m_picCodeList.end(); ++it)
		(*it) = "";
	for (it = m_textLineList.begin(); it != m_textLineList.end(); ++it)
		(*it) = "";
	for (it = m_textColorList.begin(); it != m_textColorList.end(); ++it)
		(*it) = "";

	std::vector<bool>::iterator it1;
	for (it1 = m_textLineEditableList.begin(); it1 != m_textLineEditableList.end(); ++it1)
		(*it1) = true;

	std::vector<int>::iterator it2;
	for (it2 = m_colorCodeList.begin(); it2 != m_colorCodeList.end(); ++it2)
		(*it2) = WHITE;

	std::vector<bool>::iterator it3;
	for (it3 = m_picCodeEditableList.begin(); it3 != m_picCodeEditableList.end(); ++it3)
		(*it3) = true;

	setContent();
}

/**
 * @brief Add pic to this page
 *
 * @param picCode
 */
void VmsPage::addPic(CString picCode)
{
	m_picCodeList.push_back(picCode);
}

/**
 * @brief Add fixed pic to this page
 *
 * @param picCode
 */
void VmsPage::addFixedPic(CString picCode)
{
	m_fixedPicCodeList.push_back(picCode);
}

/**
 * @brief Add a new text line with color to this page
 *
 * @param textline
 * @param color
 */
void VmsPage::addTextLine(CString textline, int color, int length)
{
	m_textLineList.push_back(textline);
	m_colorCodeList.push_back(color);
	m_textColorList.push_back(fillColorStr(color, length));
}

CString VmsPage::fillColorStr(int colorCode, int size)
{
	int iColor = 0;
	CString out ="";
	int i;
	for (i = 0; i < size; ++i)
		out += "0";

	for (i = 0; i < getPaletteSize(); ++i)
	{
		if (getColorFromPalette(i) == colorCode)
		{
			CString sColor;
			sColor.Format("%d", i);
			out = "";
			for (int j = 0; j < size; ++j)
				out += sColor;
			break;
		}
	}

	return out;
}

CString VmsPage::fillColorStr(int colorCode, int textlineindex, int sindex, int length, int size)
{
	int iColor = 0;
	CString out ="";
	CString init = "";
	int i;
// 	for (i = 0; i < size; ++i)
// 		out += "0";

	init = getColorString(textlineindex);

	//if init is null
	if (init == "")
	{
		for (i = 0; i < size; ++i)
		{
			init += "7";
		}
	}
	
	for (i = 0; i < getPaletteSize(); ++i)
	{
		if (getColorFromPalette(i) == colorCode)
		{
			CString sColor;
			sColor.Format("%d", i);
			out = "";
			for (int j = 0; j < size; ++j)
			{
				if((length != 0)&&((j<sindex)||(j>(sindex+length-1))))
					out += init[j];
				else
					out += sColor;
			}
			break;
		}
	}
	

	return out;
}

CString VmsPage::getPicCode(int index) const
{
// 	CString list;
// 	CIWErrorLog log;
// 	StringUtil::Join(list, '\n', m_picCodeList);
// 	log.Trace("VmsPage::getPicCode", "Index - [%d], PicCode list:\n%s", index, list);

	if (index < 0)
		return "";
	else if (index > m_picCodeList.size()-1)
		return "";
	else if (m_picCodeList.size() == 0)
		return "";

	return m_picCodeList[index];
}

//VMSShape* VmsPage::getTextLineShape(int index)
//{
	//ASSERT(!m_shapeList.empty());
	//if (!m_shapeList.empty()) {
		//list<VMSShape*>::iterator it;
		//for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
			//if (((*it)->getType() == VMS_TEXT) && ((*it)->getId() == (index + 1))) {
				//return *it;
			//}
	//}
	//else
		//throw(VmsException("Shape list is empty"));
	//return NULL;
//}

CString VmsPage::getTextLine(int index) const
{
	if ((index >=0)
			&& (index < m_textLineList.size())
			&& (m_textLineList.size() != 0))
		return m_textLineList[index];
	else {
		CString out;
		out.Format("Invalid index for textLineList: %d/%d", index, m_textLineList.size());
		VmsException except(out);
		throw(except);
	}
}

int VmsPage::getColorCode(int index) const
{
	ASSERT(index >= 0);
	ASSERT(index < m_colorCodeList.size());
	ASSERT(m_colorCodeList.size() != 0);
	if ((index >= 0)
			&& (index < m_colorCodeList.size())
			&& (m_colorCodeList.size() != 0))
		return m_colorCodeList[index];
	else
		return WHITE;
}

CString VmsPage::getColorString(int index) const
{
	ASSERT(index >= 0);
	ASSERT(index < m_textColorList.size());
	ASSERT(m_textColorList.size() != 0);
	if ((index >= 0)
			&& (index < m_textColorList.size())
			&& (m_textColorList.size() != 0))
		return m_textColorList[index];
	else
		return "";
}

void VmsPage::setTextLine(int index, CString text)
{
	if ((index >= 0)
			&& (index < m_textLineList.size())
			&& (m_textLineList.size() > 0)	)
	{
		m_textLineList[index] = text;
	}
}

void VmsPage::setColorCode(int index, int colorCode)
{
	if ((index >= 0)
			&& (index < m_colorCodeList.size())
			&& (m_colorCodeList.size() > 0)	)
	{
		m_colorCodeList[index] = colorCode;
		//m_textColorList[index] = fillColorStr(colorCode, m_textLineLengthList[index]);
		CString sTemp = fillColorStr(colorCode, m_textLineList[index].GetLength());
		m_textColorList[index] = fillColorStr(colorCode, m_textLineList[index].GetLength());
	}
}

void VmsPage::setColorCode(int index, int colorCode, int sindex, int length)
{
	if ((index >= 0)
		&& (index < m_colorCodeList.size())
		&& (m_colorCodeList.size() > 0)	)
	{
		m_colorCodeList[index] = colorCode;
		//m_textColorList[index] = fillColorStr(colorCode, m_textLineLengthList[index]);
		CString sTemp = fillColorStr(colorCode, index, sindex, length, m_textLineList[index].GetLength());
		m_textColorList[index] = fillColorStr(colorCode, index, sindex, length, m_textLineList[index].GetLength());
	}
}

void VmsPage::setColorString(int index, CString colorStr)
{
	if ((index >= 0)
			&& (index < m_textColorList.size())
			&& (m_textColorList.size() > 0)	)
	{
		//StringUtil::PadRight(colorStr, '0', m_textLineLengthList[index]);
		m_textColorList[index] = colorStr;
		m_colorCodeList[index] = atoi(CString(colorStr[0]));
	}
}

void VmsPage::setPicCode(int index, int picCode)
{
// 	CIWErrorLog log;
// 	CString sList;
// 	StringUtil::Join(sList, '\n', m_picCodeList);
// 	log.Trace("VmsPage::setPicCode", "Index - [%d], PicCode - [%d], List size - [%d], list:\n%s", index, picCode, m_picCodeList.size(), sList);

	if ((index >= 0) 
		&& (index < m_picCodeList.size())
		&& (m_picCodeList.size() > 0)) {
		m_picCodeList[index] = StringUtil::toString(picCode);
	}
}

CString VmsPage::exportTextlinesToString() const
{
	CString result = "";
	std::vector <CString> tempTextLineList;
	
	for(int index=0;index<m_textLineList.size();index++)
	{
		if(m_textLineEditableList[index])
			tempTextLineList.push_back(m_textLineList[index]);
	}


	StringUtil::Join(result, getLineDelimiter(), tempTextLineList);
	return result;
}

CString VmsPage::exportColorCodesToString() const
{
	std::vector <CString> colorCodesList;
	std::vector <int>::const_iterator it;
	for (it=m_colorCodeList.begin(); it!=m_colorCodeList.end(); ++it) {
		CString colorCode;
		colorCode.Format("%d", (*it));
		colorCodesList.push_back(colorCode);
	}
	CString result = "";
	StringUtil::Join(result, getLineDelimiter(), colorCodesList);
	return result;
}

CString VmsPage::exportColorStrToString() const
{
	std::vector <CString> colorStrList;
	std::vector <CString>::const_iterator it;
	for (it=m_textColorList.begin(); it!=m_textColorList.end(); ++it) {
		colorStrList.push_back(*it);
	}
	CString result = "";

	std::vector <CString> tempColorStrList;
	
	for(int index=0;index<colorStrList.size();index++)
	{
		if(m_textLineEditableList[index])
			tempColorStrList.push_back(colorStrList[index]);
	}

	StringUtil::Join(result, getLineDelimiter(), tempColorStrList);
	return result;
}

CString VmsPage::exportPicCodesToString() const
{
	CString result = "";

	std::vector <CString> tempPicCodeList;
	
	for(int index=0;index<m_picCodeList.size();index++)
	{
		if(m_picCodeEditableList[index])
			tempPicCodeList.push_back(m_picCodeList[index]);
	}

	StringUtil::Join(result, getLineDelimiter(), tempPicCodeList);
	return result;
}

void VmsPage::exportContent(CGlobeVar::ST_T_COLORVMS_PAGE& vmsStruct) const
{
	//Template Id
	vmsStruct.lTemplateId = strtol(m_templateId, NULL, 10);
	
	//Text lines
	int noOfTextLine = getNoOfTextLine();
	CStringArray strArray;
	strArray.SetSize(6);
	for (int i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (int j = 0; j < noOfTextLine; ++j)
		if (j < 3)
			strArray[j] = getTextLine(j);
		
	vmsStruct.sLine1 = strArray[0];
	vmsStruct.sLine2 = strArray[1];
	vmsStruct.sLine3 = strArray[2];
		
	//Text line colors
	int noOfTextColorList = getNoOfTextColorList();
	for (i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (j = 0; j < noOfTextColorList; ++j)
		if (j < 6)
			strArray[j] = getColorString(j);
			
	vmsStruct.sLineColor1 = strArray[0];
	vmsStruct.sLineColor2 = strArray[1];
	vmsStruct.sLineColor3 = strArray[2];
			
	//Pic code
	int noOfPicCode = getNoOfPics();
	unsigned short picCodeList[5];
	for (i = 0; i < 5; ++i)
		picCodeList[i] = 0;
	for (j = 0; j < noOfPicCode; ++j)
		if (j < 5)
			picCodeList[j] = strtol(getPicCode(j), NULL, 10);
				
	vmsStruct.rPicCode1 = picCodeList[0];

	CString picCode;
	picCode.Format("%ld", vmsStruct.rPicCode1);

	if (vmsStruct.rPicCode1 == 0 || vmsStruct.rPicCode1 == -1)
	{
		vmsStruct.sPage_Msg = vmsStruct.sLine1 + _T("|") + vmsStruct.sLine2 + _T("|") + vmsStruct.sLine3;
	} else {
		vmsStruct.sPage_Msg = picCode + _T("|") + vmsStruct.sLine1 + _T("|") + vmsStruct.sLine2 + _T("|") + vmsStruct.sLine3;
	}
	
}

void VmsPage::exportContent(CGlobeVar::ST_T_VMS_BASE& vmsStruct) const
{
	//Template Id
	vmsStruct.lTemplateId = strtol(m_templateId, NULL, 10);

	//Text lines
	int noOfTextLine = getNoOfTextLine();
	CStringArray strArray;
	strArray.SetSize(6);
	for (int i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (int j = 0; j < noOfTextLine; ++j)
		if (j < 6)
			strArray[j] = getTextLine(j);

	vmsStruct.sLine1 = strArray[0];
	vmsStruct.sLine2 = strArray[1];
	vmsStruct.sLine3 = strArray[2];
	vmsStruct.sLine4 = strArray[3];
	vmsStruct.sLine5 = strArray[4];
	vmsStruct.sLine6 = strArray[5];

	//Text line colors
	int noOfTextColorList = getNoOfTextColorList();
	for (i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (j = 0; j < noOfTextColorList; ++j)
		if (j < 6)
			strArray[j] = getColorString(j);

	vmsStruct.sLineColor1 = strArray[0];
	vmsStruct.sLineColor2 = strArray[1];
	vmsStruct.sLineColor3 = strArray[2];
	vmsStruct.sLineColor4 = strArray[3];
	vmsStruct.sLineColor5 = strArray[4];
	vmsStruct.sLineColor6 = strArray[5];

	//Pic code
	int noOfPicCode = getNoOfPics();
	unsigned short picCodeList[5];
	for (i = 0; i < 5; ++i)
		picCodeList[i] = 0;
	for (j = 0; j < noOfPicCode; ++j)
		if (j < 5)
			picCodeList[j] = strtol(getPicCode(j), NULL, 10);

	vmsStruct.rPicCode1 = picCodeList[0];
	vmsStruct.rPicCode2 = picCodeList[1];
	vmsStruct.rPicCode3 = picCodeList[2];
	vmsStruct.rPicCode4 = picCodeList[3];
	vmsStruct.rPicCode5 = picCodeList[4];
}

void VmsPage::exportContent(CGlobeVar::ST_T_VMS_EMAS_BASE& vmsStruct) const
{
	//Template Id
	vmsStruct.lTemplateId = strtol(m_templateId, NULL, 10);

	//Toggle duration
	vmsStruct.sToggleDuration = 2;

	//Text lines
	int noOfTextLine = getNoOfTextLine();
	CStringArray strArray;
	strArray.SetSize(6);
	for (int i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (int j = 0; j < noOfTextLine; ++j)
		if (j < 6)
			strArray[j] = getTextLine(j);

	vmsStruct.sLine1 = strArray[0];
	vmsStruct.sLine2 = strArray[1];
	vmsStruct.sLine3 = strArray[2];
	vmsStruct.sLine4 = strArray[3];
	vmsStruct.sLine5 = strArray[4];
	vmsStruct.sLine6 = strArray[5];

	//Text line colors
	int noOfTextColorList = getNoOfTextColorList();
	for (i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (j = 0; j < noOfTextColorList; ++j)
		if (j < 6)
			strArray[j] = getColorString(j);

	vmsStruct.sLineColor1 = strArray[0];
	vmsStruct.sLineColor2 = strArray[1];
	vmsStruct.sLineColor3 = strArray[2];
	vmsStruct.sLineColor4 = strArray[3];
	vmsStruct.sLineColor5 = strArray[4];
	vmsStruct.sLineColor6 = strArray[5];

	//Pic code
	int noOfPicCode = getNoOfPics();
	unsigned short picCodeList[5];
	for (i = 0; i < 5; ++i)
		picCodeList[i] = 0;
	for (j = 0; j < noOfPicCode; ++j)
		if (j < 5)
			picCodeList[j] = strtol(getPicCode(j), NULL, 10);

	vmsStruct.rPicCode1 = picCodeList[0];
	vmsStruct.rPicCode2 = picCodeList[1];
	vmsStruct.rPicCode3 = picCodeList[2];
	vmsStruct.rPicCode4 = picCodeList[3];
	vmsStruct.rPicCode5 = picCodeList[4];
}

/**
 * @brief export current page to VMS1 struct
 * @brief text format = "^Cxccccc^yddd" (x,y are colors; ccc,ddd are text)
 *
 * @param vmsStruct
 *
 * @example "10001^^111`2222^ABC`DEFG" -> {"^C1ABC", "^C2DEFG"}
 */
void VmsPage::exportContent(CGlobeVar::ST_T_VMS1& vmsStruct) const
{
	//Template Id
	vmsStruct.lTemplateId = strtol(m_templateId, NULL, 10);

	//Text lines
	int noOfTextLine = getNoOfTextLine();
	CStringArray strArray;
	strArray.SetSize(6);
	for (int i = 0; i < 6; ++i)
		strArray[i] = _T("");
	for (int j = 0; j < noOfTextLine; ++j)
		if (j < 6)
			strArray[j] = getTextLine(j);

	//Text line colors
	char colorArray[6];
	int noOfTextColorList = getNoOfTextColorList();
	for (i = 0; i < 6; ++i)
		colorArray[i] = '0';
	for (j = 0; j < noOfTextColorList; ++j)
		if (j < 6)
			if (getColorString(j)[0] != '\0')
				colorArray[j] = getColorString(j)[0]; //First character

	vmsStruct.sLine1.Format("^C%c%s", colorArray[0], strArray[0]);
	vmsStruct.sLine2.Format("^C%c%s", colorArray[1], strArray[1]);
	vmsStruct.sLine3.Format("^C%c%s", colorArray[2], strArray[2]);
	vmsStruct.sLine4.Format("^C%c%s", colorArray[3], strArray[3]);
	vmsStruct.sLine5.Format("^C%c%s", colorArray[4], strArray[4]);
	vmsStruct.sLine6.Format("^C%c%s", colorArray[5], strArray[5]);
}

void VmsPage::exportContent(CGlobeVar::ST_T_VMS2& vmsStruct) const
{
	//Template Id
	vmsStruct.lTemplateId = strtol(m_templateId, NULL, 10);

	//Text lines
	int noOfTextLine = getNoOfTextLine();
	CStringArray strArray;
	strArray.SetSize(3);
	for (int i = 0; i < 3; ++i)
		strArray[i] = _T("");
	for (int j = 0; j < noOfTextLine; ++j)
		if (j < 3)
			strArray[j] = getTextLine(j);

	//Text line colors
	char colorArray[3];
	int noOfTextColorList = getNoOfTextColorList();
	for (i = 0; i < 3; ++i)
		colorArray[i] = '0';
	for (j = 0; j < noOfTextColorList; ++j)
		if (j < 3)
			if (getColorString(j)[0] != '\0')
			colorArray[j] = getColorString(j)[0]; //First character

	vmsStruct.sLine1.Format("^C%c%s", colorArray[0], strArray[0]);
	vmsStruct.sLine2.Format("^C%c%s", colorArray[1], strArray[1]);
	vmsStruct.sLine3.Format("^C%c%s", colorArray[2], strArray[2]);
}

void VmsPage::setPicCodeAt(int x, int y, int picCode)
{
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
	{
		if ((*it)->IsInShape(x, y)) {
			(*it)->setPic(picCode, m_type);
			int id = strtol((*it)->getId(), NULL, 10);
			setPicCode(id-1, picCode);
		}
	}
}

bool VmsPage::isEditableAt(int x, int y) const
{
	list<VMSShape*>::const_iterator it;
	for (it=m_shapeList.begin(); it!=m_shapeList.end(); ++it)
		if ((*it)->IsInShape(x, y)) {
			return (*it)->isEditable();
		}
	return false;
}

