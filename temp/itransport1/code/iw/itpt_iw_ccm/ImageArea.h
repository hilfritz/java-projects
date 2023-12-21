#if !defined(AFX_IMAGEAREA_H__CF819F6E_D799_424C_B2D4_714E5BFBE0E6__INCLUDED_)
#define AFX_IMAGEAREA_H__CF819F6E_D799_424C_B2D4_714E5BFBE0E6__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// ImageArea.h : header file
//

#define		ItemHeight		60		//pixel
#define		ItemWidth		60		//pixel


#define		ItemHeightSVMS		32		//pixel
#define		ItemWidthSVMS		72		//pixel
#define		ItemHeightSVMS_G	64		//pixel
#define		ItemWidthSVMS_G		144		//pixel
#define		ItemHeightEVMS_C	40		//pixel   WangDa added for WVT version
#define		ItemWidthEVMS_C		40		//pixel   WangDa added for WVT version
#define		ItemHeightEVMS_G	64		//pixel	  WangDa added for WVT version
#define     ItemWidthEVMS_G		144		//pixel	  WangDa added for WVT version
#define		ItemHeightBVMS_G	64		//pixel
#define		ItemWidthBVMS_G		144		//pixel

#define		ItemHeightBVMS_C	32		//pixel
#define		ItemWidthBVMS_C		32		//pixel


#define		ColorBitDepth	4		//bit

#define		GOOD_PIC		0
#define		DRAW_ONLY		1
#define		SIZE_ERROR		2
#define		COLOR_ERROR		3	
#define		FILE_NOT_EXIST	4
#define		NOT_BMP_FILE	5
#define		BAD_FILE		6
#define		QUIT			7

/////////////////////////////////////////////////////////////////////////////
// CImageArea window

class CImageArea : public CStatic
{
// Construction
public:
	CImageArea();

	CString strBmpFileName;
	int GetWidth() const { return m_width; }
	int GetHeight() const { return m_height; }
	void SetWidth(int width) { m_width = width; }
	void SetHeight(int height) { m_height = height; }
	void SetWindowText(CString sTitle);
	int  IsBmpFile(CString strFileName);
	int  DrawBmpImage(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);
	int  Draw16ColorBmpImage(CString sITS, CString sPIC_TYPE, CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);
	int  Draw16ColorBmpImage(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw, int width, int height);
	void Redraw();

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CImageArea)
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CImageArea();

	// Generated message map functions
protected:
	int  Draw16ColorBmpImage(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);
    int  Draw16ColorBmpImageSVMS(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);
	int  Draw16ColorBmpImageBVMS(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);
	int  Draw16ColorBmpImageEVMS(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);//WangDa added for WVT version
	int  Draw16ColorBmpImageEA(CString strFileName, BOOL flgCheckAttribute, BOOL flgDraw);
	int m_width, m_height;
	//{{AFX_MSG(CImageArea)
	afx_msg void OnPaint();
	//}}AFX_MSG

	DECLARE_MESSAGE_MAP()
};

/////////////////////////////////////////////////////////////////////////////

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IMAGEAREA_H__CF819F6E_D799_424C_B2D4_714E5BFBE0E6__INCLUDED_)
