#ifndef __VMS_CONTAINER_H_
#define __VMS_CONTAINER_H_
#pragma warning(disable: 4786)

#include <vector>
#include "VmsPage.h"
#include "VmsException.h"

namespace vms
{
	class VmsViewerCtrl;
	class VmsContainer
	{
		public:
			VmsContainer(VmsViewerCtrl* parent);
			virtual ~VmsContainer();
			static VmsContainer* createFromString(VmsViewerCtrl* parent, const CString& encodedStr, bool padPage = true);
			static VmsContainer* createFromStringEmas(VmsViewerCtrl* parent, const CString& encodedStr, CString defaultPage, bool padPage = true, bool export = false);
			static VmsContainer* createFromStringSGT(VmsViewerCtrl* parent, const CString& encodedStr, bool export = false);
			void addPageFromString(CString encodedStr, BOOL enable);
			void addPageFromStringEmas(CString encodedStr, BOOL enable, bool export);
			void addPageFromStringSGT(CString encodedStr, BOOL enable, bool export);
			int setPageFromString(VmsPage* page, CString encodedStr);
			int setPageFromStringEmas(VmsPage* page, CString encodedStr, bool export = false);
			int setPageFromStringSGT(VmsPage* page, CString encodedStr, bool export = false);

			void DrawCurrentPage(Graphics& graphics, float down_scale = 1, int x = 0, int y = 0) const;
			void DrawExportCurrentPage(Graphics& graphics, float down_scale = 1, int x = 0, int y = 0, int width = 0, int height = 0) const;

			//Getters
			VmsPage* getCurrentPage() const; 
			int getCurrentPageNo() const;
			VmsPage* getPage(int pageNo) const ;
			int getSize() const;
			int getHeight() const; 
			int getWidth() const;
			int getScaledHeight() const; 
			int getScaledWidth() const;
			ShapeColor getColorFromPalette(int i) const;
			int getPaletteSize();
			CString getTemplateId(int pageNo);
			BOOL isPageEnabled(int pageNo);
			CString getStringContent();
			CString getStringContent(short toggleDuration);
			CString getPicCodeContent();

			//Setters
			void setOffset(int x, int y);
			void setCurrentPage(int pageNo);
			void setModeAll(int mode);
			void setModeCurrentPage(int mode);
			void setEnable(int pageNo, BOOL enable);
			void setEnableAll(BOOL enable);
			void resetAll();

		private:
			void addPage(VmsPage* page);

			std::vector <VmsPage*> m_vmsPageList;
			int m_currentPageNo;
			int m_offsetx, m_offsety;
			VmsViewerCtrl* m_parent;
	};
}
#endif
