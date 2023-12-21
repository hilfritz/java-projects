// SimpleTest.cpp: implementation of the CSimpleTest class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "SimpleTest.h"
#include "CongestionEndPtDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

CPPUNIT_TEST_SUITE_REGISTRATION(CSimpleTest);
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CSimpleTest::CSimpleTest()
{

}

CSimpleTest::~CSimpleTest()
{

}
	
void CSimpleTest::setUp()
{
	dlg = new CCongestionEndPtDlg();
}

void CSimpleTest::tearDown()
{
	delete dlg;
	dlg = NULL;
}

void CSimpleTest::test()
{
	CPPUNIT_ASSERT(dlg != NULL);
}
