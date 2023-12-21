// TestMain.cpp: implementation of the CTestMain class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "TestMain.h"
#include "TestMainWnd.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#ifdef _TESTING
CTestMain testApp;
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTestMain::CTestMain()
{
	pIRHandling = new IRHandling;
	nCurrentWorkMode = 0; //PLATFORM_MODE
}

CTestMain::~CTestMain()
{
	delete pIRHandling;
}

BOOL CTestMain::InitInstance ()
{
	m_pMainWnd = new CTestMainWnd;

	m_pMainWnd->ShowWindow(m_nCmdShow);;
	m_pMainWnd->UpdateWindow();
    return TRUE;
}
