// PrntReport.h: interface for the CPrntReport class.
//
//					by Ye Lei, 22/08/2004
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_PRNTREPORT_H__792D9742_02AF_451F_9F62_BE3D41F440DC__INCLUDED_)
#define AFX_PRNTREPORT_H__792D9742_02AF_451F_9F62_BE3D41F440DC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "afxtempl.h"

#define  PORTRAIT	1	// "|"
#define  LANDSCAPE	2	// "-"

class CPrntReport  
{
public:
	CPrntReport();
	virtual ~CPrntReport();

	struct ST_COLUMN
	{
		CString sColumn;
		long iTab;
	};

	void SetPrintOrientation(short rOrientation); // 1 = Portrait "|" ; 2 = Landscape "-"
	void PrintPageHeader(CDC* pDC, CPrintInfo* pInfo);
	void PrintPageFooter(CDC* pDC, CPrintInfo* pInfo);
	void SetListColumn(CDC* pDC, CPrintInfo* pInfo, LPVOID pColumnList);
	void PrintListColumn(CDC* pDC, CPrintInfo* pInfo);
	void PrintListData(CDC* pDC, CPrintInfo* pInfo, int iLine, LPVOID pDataList);
	void PrintErrMsg(CDC* pDC, CPrintInfo* pInfo, CString str);
	int GetTotalPage(CDC* pDC, CPrintInfo* pInfo, int iTotalDataLine);

	void SetDataFont(int size);
	void SetColumnFont(int size);
	void SetHeaderFont(int size);
	void SetFooterFont(int size);

	CString sHeader;
	CString sFooter;
	int iLineInPage;
	int iTotalPage;
	BOOL bSetListColumn;

	int mColumn_Font;
	int mData_Font;
	int mHeader_Font;
	int mFooter_Font;
	int mLine_Page;

private:
	int iColumnNumber;
	//int iPos[255];
	CArray <ST_COLUMN, ST_COLUMN> aColumn;
	CArray <CString, CString> aData;
};

#endif // !defined(AFX_PRNTREPORT_H__792D9742_02AF_451F_9F62_BE3D41F440DC__INCLUDED_)
