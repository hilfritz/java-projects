// EVMSTest.h: interface for the EVMSTest class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EVMSTEST_H__7507B015_C920_4355_99FF_2AA155686E78__INCLUDED_)
#define AFX_EVMSTEST_H__7507B015_C920_4355_99FF_2AA155686E78__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <cppunit/TestFixture.h>
#include <cppunit/extensions/HelperMacros.h>

namespace WSV
{
class EVMS;
class EVMSTest : public CppUnit::TestFixture  
{
	CPPUNIT_TEST_SUITE(EVMSTest);
      CPPUNIT_TEST(testReset);
      CPPUNIT_TEST(testFromString);
      CPPUNIT_TEST(testToSring);
	CPPUNIT_TEST_SUITE_END();

public:
	EVMSTest();
	virtual ~EVMSTest();
	void setUp();
	void tearDown();

protected:
	void testReset();
	void testFromString();
	void testToSring();

private:
	EVMS* evms;
};
}

#endif // !defined(AFX_EVMSTEST_H__7507B015_C920_4355_99FF_2AA155686E78__INCLUDED_)
