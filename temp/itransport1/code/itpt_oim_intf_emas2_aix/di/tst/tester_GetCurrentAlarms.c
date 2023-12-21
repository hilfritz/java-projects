#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void PrintCurrentAlarms(T_CurrentAlarms * p);



void TestMtGetCurrentAlarms( void * arg )
{
    int i;
    int	    vl_ret;
    T_CurrentAlarms * pl_traf=NULL;

    int	    vl_tid = (int) arg;

    printf( "%4d: GetCurrentAlarms: in\n", vl_tid );

    printf( "%4d: Retrieving Current Alarms\n", vl_tid);

    vl_ret = GetCurrentAlarms(&pl_traf);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

//    printf("\nCurrent Alarms RESULTS:\n");

//    PrintCurrentAlarms(pl_traf);

    FreeCurrentAlarms(pl_traf);

    printf( "%4d: GetCurrentAlarms: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintCurrentAlarms(T_CurrentAlarms * p)
{
    while (p)
    {
	XPRNSTR(p->Instance);
	XPRNSTR(p->Attribute);
	XPRNSTR(p->TriggerDT);
	XPRNSTR(p->AckDT);
	XPRNSTR(p->DisappearDT);
	XPRNSTR(p->Description);
	XPRNINT(p->Priority);

	printf("\n");
	p = p->Next;
    }
}

