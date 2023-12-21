// EVMSTest.cpp: implementation of the EVMSTest class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EVMSTest.h"
#include "WSVConstant.h"
#include <vector>

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

namespace WSV 
{
CPPUNIT_TEST_SUITE_REGISTRATION(EVMSTest);

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
EVMSTest::EVMSTest()
{

}

EVMSTest::~EVMSTest()
{

}

void EVMSTest::setUp()
{
	evms = new EVMS();
}

void EVMSTest::tearDown()
{
	delete evms;
	evms = NULL;
}

void EVMSTest::testReset()
{
	evms->dimMode = 2;
	evms->dimLvl = 3;
	EVMSPage page("T", 0, "a", "b", "c", 0, 3);
	evms->pages.push_back(page);

	evms->Reset();

	CPPUNIT_ASSERT(evms->dimMode == 0);
	CPPUNIT_ASSERT(evms->dimLvl == 0);
	CPPUNIT_ASSERT(evms->pages.empty());
}

void EVMSTest::testFromString()
{
	evms->fromString("20002~20002^~^0`0`0~0`0`0^a`b`c~a`b`c"); //partial info
	CPPUNIT_ASSERT(evms->pages.size() == 2);
	CPPUNIT_ASSERT(evms->pages[0].msgType == "T");
	CPPUNIT_ASSERT(evms->pages[0].line1 == "a");
	CPPUNIT_ASSERT(evms->pages[0].line2 == "b");
	CPPUNIT_ASSERT(evms->pages[0].line3 == "c");
	
	CPPUNIT_ASSERT(evms->pages[1].msgType == "T");
	CPPUNIT_ASSERT(evms->pages[1].line1 == "a");
	CPPUNIT_ASSERT(evms->pages[1].line2 == "b");
	CPPUNIT_ASSERT(evms->pages[1].line3 == "c");
}


void EVMSTest::testToSring()
{
	evms->dimMode = 2;
	evms->dimLvl = 3;
	EVMSPage page("T", 0, "a", "b", "c", 0, 3);
	evms->pages.push_back(page);
	CPPUNIT_ASSERT_EQUAL(evms->toString(), CString("20002^^0`0`0^a`b`c"));

	EVMSPage page2("T", 0, "a", "b", "c", 0, 3);
	evms->pages.push_back(page2);
	CPPUNIT_ASSERT_EQUAL(evms->toString(), CString("20002~20002^~^0`0`0~0`0`0^a`b`c~a`b`c"));
}

} //namespace
