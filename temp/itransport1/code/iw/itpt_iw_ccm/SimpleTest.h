// SimpleTest.h: interface for the CSimpleTest class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_SIMPLETEST_H__F766B7CD_FFCA_4FA2_8C2D_CC3A9375499C__INCLUDED_)
#define AFX_SIMPLETEST_H__F766B7CD_FFCA_4FA2_8C2D_CC3A9375499C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <cppunit/TestCase.h>
#include <cppunit/extensions/HelperMacros.h>

class CCongestionEndPtDlg;
class CSimpleTest : public CppUnit::TestCase 
{
	CPPUNIT_TEST_SUITE(CSimpleTest);
      CPPUNIT_TEST(test);
	CPPUNIT_TEST_SUITE_END();
	
public:
	CSimpleTest();
	virtual ~CSimpleTest();
	void setUp();
	void tearDown();

protected:
	void test();

private:
	CCongestionEndPtDlg* dlg;

};

#endif // !defined(AFX_SIMPLETEST_H__F766B7CD_FFCA_4FA2_8C2D_CC3A9375499C__INCLUDED_)
