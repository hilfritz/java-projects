// PictoUtil.h: interface for the PictoUtil class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PICTOUTIL_H__69A7D8A0_01B2_4D64_A273_58049CE72D57__INCLUDED_)
#define AFX_PICTOUTIL_H__69A7D8A0_01B2_4D64_A273_58049CE72D57__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "GlobeVar.h"
#include "ImageArea.h"

typedef CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> PictoList;
class PictoUtil  
{
public:
	PictoUtil();
	virtual ~PictoUtil();
	static void FilterImageHeaderList(PictoList& pictoList, int width, int height);
	static void LoadImageList(CImageList* imgList, PictoList& pictoList, int width, int height);
private:
	static bool IsCorrectSize(CString strPath, int width, int height);

	static CImageArea m_ImageArea;
};

#endif // !defined(AFX_PICTOUTIL_H__69A7D8A0_01B2_4D64_A273_58049CE72D57__INCLUDED_)
