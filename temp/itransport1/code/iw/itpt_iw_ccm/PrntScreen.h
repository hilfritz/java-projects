/////////////////////////////////////////////////////////////////////////////
//
// CPrntScreen Class : A Print Screen Class
// ----------------------------------------
//
/////////////////////////////////////////////////////////////////////////////
//
// PrntScreen.h : header file
//
// Version 1.2
//
// Changelog:
//   Bugfix in stretching function, which caused empty pages in some printers
/////////////////////////////////////////////////////////////////////////////

#define CCM_DEFAULT_X	1280	//*YL*
#define CCM_DEFAULT_Y	1024	//*YL*

#pragma once
class CPrntScreen
{
    public:
       CPrntScreen(char* sErrTxt=NULL, char* sCaption=NULL);
       virtual ~CPrntScreen();
       void DoPrntScreen(int fArea=0, int iWndType=2, bool bDialog=false, CWnd* hWnd=NULL);	//*YL*

    protected:
       HANDLE DDBToDIB( CBitmap& bitmap, DWORD dwCompression, CPalette* pPal );
       char * sErrortext;
       char * sMsgCaption;
};

