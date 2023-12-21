// PrntReport.cpp: implementation of the CPrntReport class.
//
//					by Ye Lei, 22/08/2004
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "PrntReport.h"
#include "iw.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif


#define HEADER_HEIGHT	200
#define FOOTER_HEIGHT	200
#define COLUMN_HEIGHT	150
#define HEADER_FONT		30
#define FOOTER_FONT		30
#define COLUMN_FONT		22
#define DATA_FONT		24
#define ERRMSG_FONT		300
#define LINE_SPACE		85


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CPrntReport::CPrntReport()
{
	sHeader = "";
	sFooter = "";
	iLineInPage = 60;
	bSetListColumn = FALSE;
	SetPrintOrientation(PORTRAIT);

	mColumn_Font = 22;
	mData_Font = 24;
	mHeader_Font = 30;
	mFooter_Font = 30;
	mLine_Page = 50;
}

CPrntReport::~CPrntReport()
{
	SetPrintOrientation(PORTRAIT);
}


void CPrntReport::SetPrintOrientation(short rOrientation) // 1 = Portrait "|" ; 2 = Landscape "-"
{
	PRINTDLG pd;
	LPDEVMODE lpDevMode;

	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	BOOL bRet = pIWApp->GetPrinterDeviceDefaults(&pd); 

	lpDevMode = (LPDEVMODE)::GlobalLock(pd.hDevMode);
    if(lpDevMode != NULL) {
		lpDevMode->dmOrientation = rOrientation;
        ::GlobalUnlock(pd.hDevMode);
    }
}


void CPrntReport::PrintPageHeader(CDC* pDC, CPrintInfo* pInfo)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CFont font;
	VERIFY(font.CreateFont(
	   mHeader_Font,				  // nHeight
	   0,                         // nWidth
	   0,                         // nEscapement
	   0,                         // nOrientation
	   FW_NORMAL,                 // nWeight
	   FALSE,                     // bItalic
	   FALSE,                     // bUnderline
	   0,                         // cStrikeOut
	   ANSI_CHARSET,              // nCharSet
	   OUT_DEFAULT_PRECIS,        // nOutPrecision
	   CLIP_DEFAULT_PRECIS,       // nClipPrecision
	   DEFAULT_QUALITY,           // nQuality
	   DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	   "Times New Roman"));       // lpszFacename

	// Title Font
	CFont TitleFont;
	LOGFONT lfheader;
	memset(&lfheader, 0, sizeof(LOGFONT));
	lfheader.lfHeight = mHeader_Font;
	lfheader.lfWeight = FW_BOLD;
	strcpy(lfheader.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lfheader));
	
	CFont* def_font = pDC->SelectObject(&TitleFont);

	CSize sz = pDC->GetTextExtent(sHeader);
	pDC->TextOut((sizePrn.cx - sz.cx) / 2, (HEADER_HEIGHT - sz.cy) / 2, sHeader);

	// put font back
	pDC->SelectObject(def_font);

	// Done with the font.  Delete the font object.
	font.DeleteObject(); 

	// draw a line
	pDC->MoveTo(0, HEADER_HEIGHT);
	pDC->LineTo(sizePrn.cx, HEADER_HEIGHT);
}


void CPrntReport::PrintPageFooter(CDC* pDC, CPrintInfo* pInfo)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CFont font;
	VERIFY(font.CreateFont(
	   mFooter_Font,				  // nHeight
	   0,                         // nWidth
	   0,                         // nEscapement
	   0,                         // nOrientation
	   FW_NORMAL,                 // nWeight
	   FALSE,                     // bItalic
	   FALSE,                     // bUnderline
	   0,                         // cStrikeOut
	   ANSI_CHARSET,              // nCharSet
	   OUT_DEFAULT_PRECIS,        // nOutPrecision
	   CLIP_DEFAULT_PRECIS,       // nClipPrecision
	   DEFAULT_QUALITY,           // nQuality
	   DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	   "Times New Roman"));       // lpszFacename

	// Title Font
	CFont TitleFont;
	LOGFONT lffooter;
	memset(&lffooter, 0, sizeof(LOGFONT));
	lffooter.lfHeight = mFooter_Font;
	lffooter.lfWeight = FW_NORMAL;
	strcpy(lffooter.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lffooter));
	
	CFont* def_font = pDC->SelectObject(&TitleFont);

	sFooter.Format("Page : %d of %d", pInfo->m_nCurPage, iTotalPage);
	CSize sz = pDC->GetTextExtent(sFooter);
	pDC->TextOut((sizePrn.cx - sz.cx) / 2, sizePrn.cy - FOOTER_HEIGHT + (FOOTER_HEIGHT - sz.cy) / 2, sFooter);

	// put font back
	pDC->SelectObject(def_font);

	// Done with the font.  Delete the font object.
	font.DeleteObject(); 

	// draw a line
	pDC->MoveTo(0, sizePrn.cy - FOOTER_HEIGHT);
	pDC->LineTo(sizePrn.cx, sizePrn.cy - FOOTER_HEIGHT);
}


void CPrntReport::SetListColumn(CDC* pDC, CPrintInfo* pInfo, LPVOID pColumnList)
{
	int i;

	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CArray <ST_COLUMN, ST_COLUMN> *aColumnList;
	aColumnList = (CArray <ST_COLUMN, ST_COLUMN> *)pColumnList;

	iColumnNumber = aColumnList->GetSize();
	
	if ((iColumnNumber != 0) && (iColumnNumber <= 255)) {

		int iTotalCharactor = 0;
		ST_COLUMN stColumnList, stColumn;

		for (i = 0; i < iColumnNumber; i++) {
			stColumn = aColumnList->ElementAt(i);
			iTotalCharactor += stColumn.iTab;
		}

		aColumn.RemoveAll();

		float iTemp = 0;
		float iEle = (float)sizePrn.cx / iTotalCharactor;
		for (i = 0; i < iColumnNumber; i++) {
			stColumnList = aColumnList->ElementAt(i);
			stColumn.sColumn = stColumnList.sColumn;
			stColumn.iTab = iTemp;
			iTemp += stColumnList.iTab * iEle;

			aColumn.Add(stColumn);
		}

		bSetListColumn = TRUE;
	}
	else {
		bSetListColumn = FALSE;
	}
}


void CPrntReport::PrintListColumn(CDC* pDC, CPrintInfo* pInfo)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CFont font;
	VERIFY(font.CreateFont(
	   mColumn_Font,				  // nHeight
	   0,                         // nWidth
	   0,                         // nEscapement
	   0,                         // nOrientation
	   FW_BOLD,		              // nWeight
	   FALSE,                     // bItalic
	   FALSE,                     // bUnderline
	   0,                         // cStrikeOut
	   ANSI_CHARSET,              // nCharSet
	   OUT_DEFAULT_PRECIS,        // nOutPrecision
	   CLIP_DEFAULT_PRECIS,       // nClipPrecision
	   DEFAULT_QUALITY,           // nQuality
	   DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	   "Times New Roman"));       // lpszFacename

	// Column Font
	CFont ColumnFont;
	LOGFONT lfcolumn;
	memset(&lfcolumn, 0, sizeof(LOGFONT));
	lfcolumn.lfHeight = mColumn_Font;
	lfcolumn.lfWeight = FW_BOLD;
	strcpy(lfcolumn.lfFaceName, "Arial");
	VERIFY(ColumnFont.CreateFontIndirect(&lfcolumn));
	
	CFont* def_font = pDC->SelectObject(&font);

	CSize sz = pDC->GetTextExtent("THIS FONT");
	int y_offset = (COLUMN_HEIGHT - sz.cy) / 2;

	for (int i = 0; i < iColumnNumber; i++) {
		//pDC->TabbedTextOut(0, HEADER_HEIGHT + y_offset, sColumn, iColumnNumber, iPos, 0);

		// if string contains '|', then split
		CStringArray sColumnStrArray;
		StringUtil::Split(aColumn.ElementAt(i).sColumn,'|',sColumnStrArray, false);

		int temSize = sColumnStrArray.GetSize();

		if (temSize > 1)
		{
			for (int j = 0; j< temSize; j++)
			{
				if (j ==0)
				{
					pDC->TextOut(aColumn.ElementAt(i).iTab, HEADER_HEIGHT + y_offset, sColumnStrArray.ElementAt(j));
				} else
					pDC->TextOut(aColumn.ElementAt(i).iTab, HEADER_HEIGHT + (LINE_SPACE * j), sColumnStrArray.ElementAt(j));
			}
		} else
			pDC->TextOut(aColumn.ElementAt(i).iTab, HEADER_HEIGHT + y_offset, aColumn.ElementAt(i).sColumn);
	}

	// put font back
	pDC->SelectObject(def_font);

	// Done with the font.  Delete the font object.
	font.DeleteObject(); 
}


void CPrntReport::PrintErrMsg(CDC* pDC, CPrintInfo* pInfo, CString str)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CFont font;
	VERIFY(font.CreateFont(
	   ERRMSG_FONT,				  // nHeight
	   0,                         // nWidth
	   0,                         // nEscapement
	   0,                         // nOrientation
	   FW_BOLD,		              // nWeight
	   FALSE,                     // bItalic
	   FALSE,                     // bUnderline
	   0,                         // cStrikeOut
	   ANSI_CHARSET,              // nCharSet
	   OUT_DEFAULT_PRECIS,        // nOutPrecision
	   CLIP_DEFAULT_PRECIS,       // nClipPrecision
	   DEFAULT_QUALITY,           // nQuality
	   DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	   "Times New Roman"));       // lpszFacename
	
	CFont* def_font = pDC->SelectObject(&font);

	CSize sz = pDC->GetTextExtent(str);
	pDC->TextOut((sizePrn.cx - sz.cx) / 2, (sizePrn.cy - sz.cy) / 2, str);

	// put font back
	pDC->SelectObject(def_font);

	// Done with the font.  Delete the font object.
	font.DeleteObject(); 
}


int CPrntReport::GetTotalPage(CDC* pDC, CPrintInfo* pInfo, int iTotalDataLine)
{
	iTotalPage = 0;
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CFont font;
	VERIFY(font.CreateFont(
	   mData_Font,				  // nHeight
	   0,                         // nWidth
	   0,                         // nEscapement
	   0,                         // nOrientation
	   FW_NORMAL,		          // nWeight
	   FALSE,                     // bItalic
	   FALSE,                     // bUnderline
	   0,                         // cStrikeOut
	   ANSI_CHARSET,              // nCharSet
	   OUT_DEFAULT_PRECIS,        // nOutPrecision
	   CLIP_DEFAULT_PRECIS,       // nClipPrecision
	   DEFAULT_QUALITY,           // nQuality
	   DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	   "Times New Roman"));       // lpszFacename
	
	CFont* def_font = pDC->SelectObject(&font);

	CSize sz = pDC->GetTextExtent("THIS FONT");

	int iDataSpace = sizePrn.cy - (HEADER_HEIGHT + COLUMN_HEIGHT + FOOTER_HEIGHT);
	//iLineInPage = (int)(iDataSpace / (DATA_FONT * 1.16));
	//iLineInPage = (int)(iDataSpace / (sz.cy * 1.16));
	iLineInPage = (int)(iDataSpace / (mData_Font * 1.16));

	iTotalPage = iTotalDataLine / iLineInPage;
	if (iTotalDataLine % iLineInPage != 0) iTotalPage++;
	if (iTotalPage == 0) iTotalPage = 1;

	// put font back
	pDC->SelectObject(def_font);

	// Done with the font.  Delete the font object.
	font.DeleteObject();

	return iTotalPage;
}


void CPrntReport::PrintListData(CDC* pDC, CPrintInfo* pInfo, int iLine, LPVOID pDataList)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	CArray <CString, CString> *aDataList;
	aDataList = (CArray <CString, CString> *)pDataList;

	int iDataColumn = aDataList->GetSize();
	if (iDataColumn > iColumnNumber) {
		iDataColumn = iColumnNumber;
	}

	CFont font;
	VERIFY(font.CreateFont(
	   mData_Font,				  // nHeight
	   0,                         // nWidth
	   0,                         // nEscapement
	   0,                         // nOrientation
	   FW_NORMAL,		          // nWeight
	   FALSE,                     // bItalic
	   FALSE,                     // bUnderline
	   0,                         // cStrikeOut
	   ANSI_CHARSET,              // nCharSet
	   OUT_DEFAULT_PRECIS,        // nOutPrecision
	   CLIP_DEFAULT_PRECIS,       // nClipPrecision
	   DEFAULT_QUALITY,           // nQuality
	   DEFAULT_PITCH | FF_SWISS,  // nPitchAndFamily
	   "Times New Roman"));       // lpszFacename


	CFont NormalFont;
	LOGFONT lfdata;
	memset(&lfdata, 0, sizeof(LOGFONT));
	lfdata.lfHeight = mData_Font;
	lfdata.lfWeight = FW_NORMAL;
	strcpy(lfdata.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lfdata));
	
	CFont* def_font = pDC->SelectObject(&NormalFont);

	//CSize sz = pDC->GetTextExtent("THIS FONT");

	int iDataSpace = sizePrn.cy - (HEADER_HEIGHT + COLUMN_HEIGHT + FOOTER_HEIGHT);

	int y = iDataSpace / iLineInPage * iLine + HEADER_HEIGHT + COLUMN_HEIGHT;
	
	for (int i = 0; i < iDataColumn; i++) {
		//pDC->TabbedTextOut(x, y, sData, iColumnNumber, iPos, 0);
		pDC->TextOut(aColumn.ElementAt(i).iTab, y, aDataList->ElementAt(i));
	}

	// put font back
	pDC->SelectObject(def_font);

	// Done with the font.  Delete the font object.
	font.DeleteObject(); 
}

void CPrntReport::SetColumnFont(int size)
{
	mColumn_Font = size;
}

void CPrntReport::SetDataFont(int size)
{
	mData_Font = size;
}

void CPrntReport::SetHeaderFont(int size)
{
	mHeader_Font = size;
}

void CPrntReport::SetFooterFont(int size)
{
	mFooter_Font = size;
}

