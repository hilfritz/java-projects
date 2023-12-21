// VMSBitmap.h: interface for the VMSBitmap class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSBITMAP_H__7A324A8A_1B02_4E00_9797_10FED9CE1CDA__INCLUDED_)
#define AFX_VMSBITMAP_H__7A324A8A_1B02_4E00_9797_10FED9CE1CDA__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "VMSShape.h"

namespace vms {
	class VmsPage;
	class VMSBitmap : public VMSShape 
	{
		public:
			VMSBitmap();
			VMSBitmap(CString, bool, int, int, int, int, CString, float, bool fixed = false);
			virtual ~VMSBitmap();
			void init(CString, bool, int, int, int, int, CString, float, bool);
			void setPic(int& picCode, CString eqtType);
			void setPic(CString picPath);
			void setText(CString) {}
			void setColor(int) {}
			void setCharacterColor(int, int, int){}
			void Draw(Graphics&, float down_scale = 1, int x = 0, int y = 0) const;
			void DrawActual(Graphics&, int x = 0, int y = 0) const;
			virtual bool isEditable() const { return m_editable && (!m_fixed); }
			void setContent(VmsPage& page);

		private:
			int getScaledX() const;
			int getScaledY() const;
			int getScaledHeight() const;
			int getScaledWidth() const;
			int getScaledOffsetX() const;
			int getScaledOffsetY() const;

			CString m_path;
			Bitmap* m_pImage;
			bool m_fixed;
	};
}

#endif // !defined(AFX_VMSBITMAP_H__7A324A8A_1B02_4E00_9797_10FED9CE1CDA__INCLUDED_)
