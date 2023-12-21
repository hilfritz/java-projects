#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void PrintCurrentAlerts(T_CurrentAlerts * p);



void TestMtGetCurrentAlerts( void * arg )
{
    int		    vl_ret;
    T_CurrentAlerts *pl_traf=NULL;

    int vl_tid = (int) arg;

    printf( "%4d: GetCurrentAlerts: in\n", vl_tid );

    printf( "%4d: Retrieving Current Alerts\n", vl_tid );

    vl_ret = GetCurrentAlerts(&pl_traf);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

//    printf( "%4d: Current Alerts RESULTS:\n", vl_tid );

//    PrintCurrentAlerts(pl_traf);

    FreeCurrentAlerts(pl_traf);

    printf( "%4d: GetCurrentAlerts: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintCurrentAlerts(T_CurrentAlerts * p)
{
    while (p)
    {
	XPRNSTR(p->Instance);
	XPRNSTR(p->Attribute);
	XPRNSTR(p->AlertDT);
	XPRNSTR(p->Description);
	XPRNINT(p->Priority);

	printf("\n");
	p = p->Next;
    }
}

