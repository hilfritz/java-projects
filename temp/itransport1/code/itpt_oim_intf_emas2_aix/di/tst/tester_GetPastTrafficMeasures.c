#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void PrintPMCS(T_PMCS * p);



void TestMtGetPastTrafficMeasures( void * arg )
{
    int	    vl_ret;
    T_TrafficMeasures * pl_traf=NULL;
    char    * StartDateTime = "01/01/2002 00:01";
    char    * EndDateTime = "01/01/2005 23:59";

    int	    vl_tid = (int) arg;

    printf( "%4d: GetPastTrafficMeasures: in\n", vl_tid );
    printf( "%4d: Retrieving Traffic measures between (%s, %s)...\n",
		    vl_tid,
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastTrafficMeasures(
		StartDateTime, 
		EndDateTime,
		&pl_traf);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    /*
    printf("\nTraffic Measure RESULTS:\n");

    PrintTraffic(pl_traf);
    */

    FreeTrafficMeasures(pl_traf);

    printf( "%4d: GetPastTrafficMeasures: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintTraffic(T_TrafficMeasures * p)
{
    while (p)
    {
		XPRNSTR(p->Instance);
		XPRNSTR(p->MeasureDT);
		XPRNINT(p->Flow);
		XPRNINT(p->Rate);
		XPRNINT(p->Speed);
		XPRNINT(p->Head);
		XPRNINT(p->Delay);
		XPRNINT(p->Length);
		XPRNINT(p->Flow1);
		XPRNINT(p->Flow2);
		XPRNINT(p->Flow3);
		XPRNINT(p->Flow4);
		XPRNINT(p->Flow5);

		printf("\n");
		p = p->Next;
    }
}

