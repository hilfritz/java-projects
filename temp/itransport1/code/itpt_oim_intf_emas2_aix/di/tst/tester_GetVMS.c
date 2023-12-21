#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

#define TEST_TID 1
#define TEST_TMD 0
#define TEST_TED 0
#define TEST_TTD 0

void PrintTID(T_TID * p);
void PrintTMD(T_TMD * p);
void PrintTED(T_TED * p);
void PrintTTD(T_TTD * p);

void TestMtGetVMS( void * arg )
{

    int	    vl_ret;

    void* pl_TID=NULL;
    void* pl_TMD=NULL;
    void* pl_TED=NULL;
    void* pl_TTD=NULL;


    int	    vl_tid = (int) arg;
    
    printf( "%4d: GetVMS: in\n", vl_tid );

#if(TEST_TID==1)
    printf( "%4d: Get TID...\n", vl_tid );

    vl_ret = GetVMSLibrary(
		"TID",
		1,
		6,
		&pl_TID);

    printf("%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

//    PrintTID(pl_TID);

    FreeVMS("TID", pl_TID);
 
#ifndef WIN32
	sleep(5);
#else
	Sleep(5000);
#endif
#endif

#if(TEST_TMD==1)
    printf( "%4d: Get TMD...\n", vl_tid );

    vl_ret = GetVMSLibrary(
		"TMD",
		0,
		2,
		&pl_TMD);
    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

//	PrintTMD(pl_TMD);

    FreeVMS("TMD", pl_TMD);

#ifndef WIN32
	sleep(5);
#else
	Sleep(5000);
#endif
#endif

#if(TEST_TED==1)
    printf( "%4d: Get TED...\n", vl_tid );

    vl_ret = GetVMSLibrary(
		"TED",
		0,
		2,
		&pl_TED);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

//	PrintTED(pl_TED);

    FreeVMS("TED", pl_TED);

#ifndef WIN32
	sleep(5);
#else
	Sleep(5000);
#endif
#endif

#if(TEST_TTD==1)
    printf( "%4d: Get TTD...\n", vl_tid );

    vl_ret = GetVMSLibrary(
		"TTD",
		5,
		4,
		&pl_TTD);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

//	PrintTTD(pl_TTD);

    FreeVMS("TTD", pl_TTD);
#endif

    printf( "%4d: GetVMS: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}



void PrintTID(T_TID * p)
{
    while (p)
    {
	XPRNSTR(p->VMSType);
	XPRNINT(p->Inhibition);
	XPRNSTR(p->Line1);
	XPRNSTR(p->Line2);
	XPRNSTR(p->Line1A);
	XPRNSTR(p->Line2A);
	XPRNINT(p->GraphicCode);
	XPRNINT(p->Flashing);

	printf("\n");
	p = p->Next;
    }
}

void PrintTMD(T_TMD * p)
{
    while (p)
    {
	XPRNSTR(p->VMSType);
	XPRNINT(p->Inhibition);
	XPRNSTR(p->Line1);
	XPRNSTR(p->Line2);
	XPRNSTR(p->Line1A);
	XPRNSTR(p->Line2A);
	XPRNINT(p->GraphicCode);
	XPRNINT(p->Flashing);

	printf("\n");
	p = p->Next;
    }
}

void PrintTED(T_TED * p)
{
    while (p)
    {
	XPRNSTR(p->VMSType);
	XPRNINT(p->Inhibition);
	XPRNSTR(p->Line1);
	XPRNSTR(p->Line2);
	XPRNSTR(p->Line3);
	XPRNSTR(p->Line1A);
	XPRNSTR(p->Line2A);
	XPRNSTR(p->Line3A);

	printf("\n");
	p = p->Next;
    }
}

void PrintTTD(T_TTD * p)
{
    while (p)
    {
	XPRNSTR(p->VMSType);
	XPRNINT(p->Inhibition);
	XPRNSTR(p->Line1);
	XPRNSTR(p->Line1A);
	XPRNSTR(p->Line1B);

	printf("\n");
	p = p->Next;
    }
}

