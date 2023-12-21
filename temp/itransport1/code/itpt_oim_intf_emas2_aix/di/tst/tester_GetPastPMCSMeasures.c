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



void TestMtGetPastPMCSMeasures( void * arg )
{
    int	    vl_ret;
    T_PMCS  *pl_pmcs=NULL;
    char    *StartDateTime = "01/01/2002 00:01";
    char    *EndDateTime = "01/01/2005 23:59";

    int	    vl_tid = (int) arg;

    printf( "%4d: GetPastPMCSMeasures: in\n", vl_tid );

    printf( "%4d: Retrieving PMCS measures between (%s, %s)...\n",
		    vl_tid,
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastPMCSMeasures(StartDateTime, EndDateTime, &pl_pmcs);

#ifndef WIN32
    sleep( 5 );
#else
    Sleep( 5000 );
#endif

    printf("%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

//    printf("\nPMCS RESULTS:\n");

//    PrintPMCS(pl_pmcs);

    FreePMCS(pl_pmcs);

    printf( "%4d: GetPastPMCSMeasures: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintPMCS(T_PMCS * p)
{
    while (p)
    {
	XPRNSTR(p->Instance);
	XPRNSTR(p->PMCSDT);
	XPRNINT(p->PMCSType);
	XPRNFLT(p->PMCSValue);

	printf("\n");
	p = p->Next;
    }
}

