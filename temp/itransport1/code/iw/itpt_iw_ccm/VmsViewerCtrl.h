// VmsViewerCtrl.h : header file
// Author: Dinh Khac Thanh
// Copyright Steria Asia Pte Ltd 2010

#if !defined(AFX_VMSVIEWERCTRL_H__EF0DD4D4_7268_4F12_80AF_FB00A85B6C74__INCLUDED_)
#define AFX_VMSVIEWERCTRL_H__EF0DD4D4_7268_4F12_80AF_FB00A85B6C74__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#define VMS_CHANGED 0x0123

#include "ColorEditBox.h"
#include "ColorEditBoxPalette.h"
#include "GlobeVar.h"
/////////////////////////////////////////////////////////////////////////////
// VmsViewerCtrl window
namespace vms
{
	enum VmsViewMode {  
		//Edit behavior at VmsPage::setWireFrame
		VMS_BLANK, //Initially blank
		VMS_HARD_READ_ONLY, //Show contents, without green wireframes,
	   						//left click has no effect
		VMS_SOFT_READ_ONLY, //Show contents, without green wireframes,
							//left click toggles mode to VMS_READY
		VMS_WIRE_READ_ONLY, //Show contents, with white wireframe
	   						//left click has no effect
		VMS_NORMAL_EDITABLE, //Normal (non custom) fields are editable, 
		VMS_CUSTOM_EDITABLE, //Only custom fields are editable
		VMS_ALL_EDITABLE, //All fields are editable
	}; 
	class VmsPage;
	class VmsContainer;
	class VmsViewerCtrl : public CWnd
	{
		public:
			VmsViewerCtrl();
			virtual ~VmsViewerCtrl();
			virtual BOOL RegisterWindowClass();
			virtual BOOL Create(CWnd* pParentWnd, const RECT& rect, UINT nID, DWORD dwStyle);
			void exportToFile(CString fileName, int size = 3, float down_scale = 1, float test_mode = 1);

			//Setters
			void setPalette(const CColorEditBoxPalette& palette);
			void setOffset(int, int);

			void setModeCurrentPage(int);
			void setMode(int pageNo, int mode);
			void setModeAll(int);

			void setFocus(BOOL focus);
			bool setCurrentPage(int page);
			void setContentFromString(const CString& encodedStr, bool padPage = true);
			void setContentFromStringEmas(const CString& encodedStr, CString defaultPage, bool padPage = true, bool export = false);
			void setContentFromStringSGT(const CString& encodedStr, bool export = false);
			void setPageFromString(int pageNo, CString encodedStr);
			void setPageFromStringEmas(int pageNo, CString encodedStr);
			void setPageFromStringSGT(int pageNo, CString encodedStr);
			void addPageFromString(CString encodedStr);
			void setCurrentPageEnable(BOOL enable);
			void setEnable(int pageNo, BOOL enable); 
			void setEnableAll(BOOL enable);
			void reset(); 
			void setTemplateIdCurrentPage(CString id);
			void setTemplateId(int pageNo, CString id);
			void setITS(CString its);
			void setEqtType(CString eqtType);

			//Getters
			int getCurrentPageNo() const;
			int getNoOfPage() const;
			int getCurrentMode() const; 
			int getModeByPage(int pageNo) const; 
			int getLastMode() const; 
			CString getCurrentTemplateId() const; 
			CString getTemplateId(int pageNo) const;
			BOOL isCurrentPageEnabled() const; 
			BOOL isPageEnabled(int pageNo) const; 
			CString exportToString() const;
			CString getPicCodeString() const;
			CString exportToString(short toggleDuration) const;
			void exportCurrentPage(CGlobeVar::ST_T_COLORVMS_PAGE&) const;
			void exportCurrentPage(CGlobeVar::ST_T_VMS_BASE&) const;
			void exportCurrentPage(CGlobeVar::ST_T_VMS_EMAS_BASE&) const;
			void exportCurrentPage(CGlobeVar::ST_T_VMS1&) const;
			void exportCurrentPage(CGlobeVar::ST_T_VMS2&) const;
			ShapeColor getColorFromPalette(int i) const;
			int getPaletteSize();
			CString getITS() const;
			CString getEqtType() const;

			VmsContainer* m_vmsContainer;
		private:
			void OnLClickEdit(CPoint point, int mode);
			void NotifyParent();
			void EditTextLine(VmsPage* vmsPage, CPoint point);
			void SelectPictogram(VmsPage* vmsPage, CPoint point);
			bool IsTextValid(CString text, CString type);

			CString m_its;
			CString m_eqtType;
			static const int EDIT_BOX; 
			static const int BUTTON; 
			int m_mouse_posx;
			int m_mouse_posy;
			int m_ctx_x;
			int m_ctx_y;
			CFont m_font;
			BOOL m_focus;
			BOOL m_enable;
			CButton m_button;
			CColorEditBoxPalette m_palette;
			CColorEditBox m_editBox;

			//{{AFX_VIRTUAL(VmsViewerCtrl)
		public:
			virtual BOOL PreTranslateMessage(MSG* pMsg);
		protected:
			virtual void PreSubclassWindow();
			//}}AFX_VIRTUAL

		protected:
			//{{AFX_MSG(VmsViewerCtrl)
			afx_msg void OnPaint();
			afx_msg void OnLButtonDown(UINT nFlags, CPoint point);
			afx_msg void OnColorAmber();
			afx_msg void OnRButtonDown(UINT nFlags, CPoint point);
			afx_msg void OnColorBlue();
			afx_msg void OnColorGreen();
			afx_msg void OnColorRed();
			afx_msg void OnColorWhite();
			afx_msg LRESULT OnCreateEditBox(WPARAM wParam, LPARAM lParam);
			afx_msg void OnButtonOk();
			afx_msg void OnEnable(BOOL bEnable);
			afx_msg void OnEditBoxEnterBtn(NMHDR* pNMHDR, LRESULT* pResult);
			//}}AFX_MSG
			DECLARE_MESSAGE_MAP()
	};
}
/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VMSVIEWERCTRL_H__EF0DD4D4_7268_4F12_80AF_FB00A85B6C74__INCLUDED_)
