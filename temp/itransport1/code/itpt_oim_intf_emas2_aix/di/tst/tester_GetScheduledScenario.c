#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void MyFreeSchedule2(T_SCN_PROG * pa_prog);
void PrintSchedule(T_SCN_PROG * p);

void TestMtGetScheduledScenario( void * arg )
{

    int		vl_ret,vl_i;
    T_SCN_PROG	*pl_SCN=NULL;

    int	    vl_tid = (int) arg;

    printf( "%4d: TestGetScheduledScenario: in\n", vl_tid );

    printf( "%4d: Get Scheduled Scenario ...\n", vl_tid );

    vl_ret = GetScheduledScenario(&pl_SCN);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

//    PrintSchedule(pl_SCN);

    MyFreeSchedule2(pl_SCN);

    printf( "%4d: TestGetScheduledScenario: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void MyFreeSchedule2(T_SCN_PROG * pa_prog)
{
    T_SCN_PROG * pl_p;

    while (pa_prog)
    {
	pl_p = pa_prog;
	pa_prog= pa_prog->Next;
	free(pl_p);
    }
}


void PrintSchedule(T_SCN_PROG * p)
{
    while (p)
    {
	XPRNINT(p->PROGID);
	XPRNINT(p->SCNID);
	XPRNSTR(p->ScheduledDT);
	XPRNINT(p->FreqType);
	XPRNINT(p->Freq);

	printf("\n");
	p = p->Next;
    }
}
