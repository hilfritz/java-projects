#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void MyFreeSchedule(T_SCN_PROG * pa_prog);

void TestMtSetScheduledScn( void * arg )
{

    int	    vl_ret,vl_i;
    T_SCN_PROG* pl_SCN=NULL;
    T_SCN_PROG* pl_SCN1=NULL;

    int	    vl_tid = (int) arg;

    for (vl_i=99990;vl_i<99995;vl_i++) {

	pl_SCN1=(T_SCN_PROG*)malloc(sizeof(T_SCN_PROG));

	pl_SCN1->PROGID=vl_i;
	pl_SCN1->SCNID=vl_i;
	strcpy(pl_SCN1->ScheduledDT,"11/03/2004 12:00");
	pl_SCN1->FreqType=0;
	pl_SCN1->Freq=0;

	pl_SCN1->Next = pl_SCN;
	pl_SCN = pl_SCN1;
    }

    printf( "%4d: TestSetScheduledScn: in\n", vl_tid );

    printf( "%4d: Set Scheduled Scenario %d...\n", vl_tid, vl_i );

    vl_ret = SetScheduledScn(pl_SCN);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    MyFreeSchedule(pl_SCN);

    printf( "%4d: TestSetScheduledScn: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void MyFreeSchedule(T_SCN_PROG * pa_prog)
{
    T_SCN_PROG * pl_p;

    while (pa_prog)
    {
	pl_p = pa_prog;
	pa_prog= pa_prog->Next;
	free(pl_p);
    }
}
