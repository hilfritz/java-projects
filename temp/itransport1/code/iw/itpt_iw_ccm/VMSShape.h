// VMSShape.h: interface for the VMSShape class.
// Author: Dinh Khac Thanh
// Copyright Steria Asia Pte Ltd 2010
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSSHAPE_H__3D6638CA_A092_4DF8_A68B_83F99CBC91B0__INCLUDED_)
#define AFX_VMSSHAPE_H__3D6638CA_A092_4DF8_A68B_83F99CBC91B0__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

namespace vms
{
	enum ShapeType { VMS_NONE, VMS_TEXT, VMS_BITMAP };
	enum { WIRE_NONE, WIRE_GREEN, WIRE_WHITE };
	class VmsPage;
	class VMSShape  //Abstract base class
	{
		public:
			VMSShape();
			virtual ~VMSShape();

			virtual void Draw(Graphics&, float down_scale = 1, int x = 0, int y = 0) const = 0;
			virtual void DrawActual(Graphics&, int x = 0, int y = 0) const = 0;
			void DrawWireFrame(Graphics& graphics, float down_scale = 1, int x = 0, int y = 0) const;
			void DrawActualWireFrame(Graphics& graphics, int x = 0, int y = 0) const;
			virtual BOOL IsInShape(int, int);

			int getType() const { return m_type; }
			virtual int getScaledX() const = 0;
			virtual int getScaledY() const = 0;
			virtual int getScaledHeight() const = 0;
			virtual int getScaledWidth() const = 0;
			virtual int getScaledOffsetX() const = 0;
			virtual int getScaledOffsetY() const = 0;

			int getX() const {return m_posx;}
			int getY() const {return m_posy;}
			int getHeight() const {return m_height;}
			int getWidth() const {return m_width;}

			virtual CString getId() const {return m_id;}
			virtual CString getText() const {return _T("");}
			virtual int getLimitText() const {return 0;}
			virtual int getColor() const { return WHITE; }
			virtual bool isEditable() const { return m_editable; }

			virtual void setPic(int&, CString) {};
			virtual void setText(CString)  = 0 ;
			virtual void setColor(int)  = 0;
			virtual void setCharacterColor(int colorCode, int sindex, int length) = 0;
			void setScale(float scale) { m_scale = scale; }
			void setOffsetX(int x) {m_offsetx = x;}
			void setOffsetY(int y) {m_offsety = y;}
			void setWireFrame(int enable) { m_showWireFrame = enable; }

			virtual void setContent(VmsPage& page) { m_parentPage = &page; }; 
		protected:
			// Actual size of VMS measures
			float m_scale;
			int m_posx, m_posy;
			int m_height, m_width;
			int m_offsetx, m_offsety;

			// Scaled VMS measures for display
			__declspec(property(get = getScaledX)) int m_scaledPosx;
			__declspec(property(get = getScaledY)) int m_scaledPosy;
			__declspec(property(get = getScaledHeight)) int m_scaledHeight;
			__declspec(property(get = getScaledWidth)) int m_scaledWidth;
			__declspec(property(get = getScaledOffsetX)) int m_scaledOffsetX;
			__declspec(property(get = getScaledOffsetY)) int m_scaledOffsetY;

			CString m_id;
			bool m_editable;
			int m_showWireFrame;
			int m_type;
			VmsPage* m_parentPage;
	};

}
#endif // !defined(AFX_VMSSHAPE_H__3D6638CA_A092_4DF8_A68B_83F99CBC91B0__INCLUDED_)
