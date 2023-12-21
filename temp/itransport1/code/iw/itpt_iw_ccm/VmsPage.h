// VmsPage.h: interface for the VmsPage class.
// Copyright 2010 Steria Asia Pte Ltd
// Author Dinh Khac Thanh
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSTEMPLATE_H__BBC6D58E_C1B5_45C0_A434_15E9E0B0AB1A__INCLUDED_)
#define AFX_VMSTEMPLATE_H__BBC6D58E_C1B5_45C0_A434_15E9E0B0AB1A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#pragma warning(disable: 4786)

#include <afxtempl.h>
#include <map>
#include <vector>
#include <list>
#include "VMSShape.h"
#include "VMSBitmap.h"
#include "VMSTextLine.h"
#include "pugixml.hpp"
using namespace pugi;

namespace vms
{
	class VMSShape;
	class VmsContainer; 
	class VmsPage  
	{
		public:
			VmsPage(VmsContainer* parent);
			VmsPage(CString path);
			virtual ~VmsPage();

			void LoadTemplate();
			void LoadTemplate(CString path);
			void LoadTemplateFromBuffer(CString buffer);

			void Draw(Graphics&, float down_scale = 1, int x = 0, int y = 0, int width = 0, int height = 0);
			void DrawExport(Graphics&, float down_scale = 1, int x = 0, int y = 0, int width = 0, int height = 0);
			void DrawActual(Graphics&, int x = 0, int y = 0);

			//Getters
			int getHeight() const;
			int getWidth() const;
			int getScaledHeight() const;
			int getScaledWidth() const;
			int getScaledOffsetX() const {return m_offsetx * m_scale;}
			int getScaledOffsetY() const {return m_offsety * m_scale;}
			CString getName() const { return m_name; }
			CRect getShapeSize(CPoint);
			CRect getScaledShapeSize(CPoint);
			int getPageNo() const { return m_pageNo; }
			CString getTemplateId() const { return m_templateId; }
			CString getTemplateType() const { return m_type; }
			CString getPicCode(int index) const;
			CString getTextLine(int index) const;
			//VMSShape* getTextLineShape(int index);
			int getColorCode(int index) const;
			CString getColorString(int index) const;
			int getNoOfPics() const { return m_picCodeList.size(); }
			int getNoOfTextLine() const { return m_textLineList.size(); }
			int getNoOfColorCode() const { return m_colorCodeList.size(); }
			int getNoOfTextColorList() const { return m_textColorList.size(); }
			int getTemplateNoOfPic() const { return m_noOfPic; }
			int getTemplateNoOfTextLine() const { return m_noOfTextLine; }
			int getTypeAt(int, int) const;
			CString getTextAt(int, int) const;
			int getTextAlignAt(int, int);
			int getLimitTextAt(int, int) const;
			int getColorTextAt(int, int) const;
			int getCurrentMode() const { return m_currentMode; }
			int getLastMode() const { return m_lastMode; }
			BOOL isEnabled() const { return m_enable; }
			bool isEditableAt(int, int) const;
			ShapeColor getColorFromPalette(int index);
			int getPaletteSize();
			int getScale() { return m_scale; }

			CString exportTextlinesToString() const; 
			CString exportColorCodesToString() const;
			CString exportColorStrToString() const;
			CString exportPicCodesToString() const;
			void exportContent(CGlobeVar::ST_T_COLORVMS_PAGE&) const;
			void exportContent(CGlobeVar::ST_T_VMS_BASE&) const;
			void exportContent(CGlobeVar::ST_T_VMS_EMAS_BASE&) const;
			void exportContent(CGlobeVar::ST_T_VMS1&) const;
			void exportContent(CGlobeVar::ST_T_VMS2&) const;

			//Setters
			void setParent(VmsContainer* container) { m_parentContainer = container; };
			void setTemplateId(CString id) { m_templateId = id; }
			void setTextAt(int x, int y, CString text);
			void setColorAt(int x, int y, int color);
			void setColorAt(int x, int y, int sindex, int length, int color);
			void setOffset(int x, int y);
			void setPageNo(int pageNo) { m_pageNo = pageNo; }
			void setTextLine(int index, CString text);
			void setColorCode(int index, int colorCode);
			void setColorCode(int index, int colorCode, int sindex, int length);
			void setColorString(int index, CString colorStr);
			void setPicCode(int index, int picCode);
			void setPicCodeAt(int x, int y, int picCode);
			//void setPicPathAt(int x, int y, CString picPath);
			void setMode(int mode) { m_lastMode = m_currentMode; m_currentMode = mode; setContent(); }

			void setContent();
			void setContent(VMSBitmap&);
			void setContent(VMSTextLine&);

			void resetContent();

			void addPic(CString picCode);
			void addFixedPic(CString picCode);
			void addTextLine(CString textline, int color, int length);
			void addTextLine(CString textline, CString color);

			void setEnable(BOOL enable) { m_enable = enable; }
			void setPaintScale();
			void setExportScale();

		private:
			//Drawing routines
			void DrawBackground(Graphics&, float down_scale = 1, int x = 0, int y = 0, int width = 0, int height = 0) const;
			void DrawActualBackground(Graphics&, int x = 0, int y = 0) const;
			void DrawShapes(Graphics&, float scale,	float down_scale = 1, int x = 0, int y = 0) const;
			void DrawActualShapes(Graphics&, int x = 0, int y = 0) const;
			void setWireFrame(std::list<VMSShape*>::const_iterator it);

			//XML routines
			void loadXml(xml_document& doc,CString path);
			void loadXmlFromBuffer(xml_document& doc,CString buffer);
			void loadCommonTemplateAttribute(xml_document& doc, xml_node& templt);
			void loadScaleAttribute(xml_node& templt);
			void loadTextlineAttribute(xml_node& templt);
			void loadPictureAttribute(xml_node& templt);
			float getPaintScale(CString vmsType);
			float getExportScale(CString vmsType);

			//Clean up routines
			void deleteAllShapes();
			void deleteAllList();

			//Miscellaneous
			CString fillColorStr(int colorCode, int size);
			CString fillColorStr(int colorCode, int textlineindex, int sindex, int length, int size);

			//Data members

			//Store the extra pictogram to be drawn only
			//Not to be included in remote control or vms lib
			std::vector <CString> m_fixedPicCodeList; 

			std::vector <CString> m_picCodeList;
			std::vector <int> m_textLineLengthList;
			std::vector <CString> m_textLineList;
			std::vector <CString> m_textColorList;
			std::vector <int> m_colorCodeList;
			std::vector <bool> m_textLineEditableList;
			std::vector <bool> m_picCodeEditableList;

			std::list<VMSShape*> m_shapeList;
			CString m_type;
			CString m_templateId;
			CString m_name;
			int m_pageNo;
			float m_scale;
			int m_height, m_width;
			int m_offsetx, m_offsety;
			int m_backgroundID;
			int m_noOfTextLine;
			int m_noOfPic;
			int m_currentMode;
			int m_lastMode;
			BOOL m_bTemplateLoaded;
			BOOL m_enable;
			VmsContainer* m_parentContainer;

			__declspec(property(get = getScaledHeight)) int m_scaledHeight;
			__declspec(property(get = getScaledWidth)) int m_scaledWidth;
			__declspec(property(get = getScaledOffsetX)) int m_scaledOffsetX;
			__declspec(property(get = getScaledOffsetY)) int m_scaledOffsetY;
	};
}
#endif // !defined(AFX_VMSTEMPLATE_H__BBC6D58E_C1B5_45C0_A434_15E9E0B0AB1A__INCLUDED_)
