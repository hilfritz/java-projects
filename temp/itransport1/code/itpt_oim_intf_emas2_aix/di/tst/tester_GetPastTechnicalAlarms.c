#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void PrintPastAlarms(T_PastAlarms * p);


void TestMtGetPastTechnicalAlarms( void * arg )
{
    int	    vl_ret;
    T_PastAlarms * pl_traf=NULL;
    char    * StartDateTime = "01/01/2002 00:01";
    char    * EndDateTime = "01/01/2005 23:59";

    int	    vl_tid = (int) arg;

    printf( "%4d: GetPastTechnicalAlarms: in\n", vl_tid );

    printf( "%4d: Retrieving Past Technical Alarms between (%s, %s)...\n",
		    vl_tid,
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastTechnicalAlarms(
		StartDateTime, 
		EndDateTime,
		&pl_traf);

#ifndef WIN32
    sleep( 10 );
#else
    Sleep( 10000 );
#endif

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    /*
    printf("\nPast Technical Alarms RESULTS:\n");

    PrintPastAlarms(pl_traf);
    */

    FreePastAlarms(pl_traf);

    printf( "%4d: GetPastTechnicalAlarms: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintPastAlarms(T_PastAlarms * p)
{
    while (p)
    {
	XPRNSTR(p->Instance);
	XPRNSTR(p->Attribute);
	XPRNSTR(p->TriggerDT);
	XPRNSTR(p->AckDT);
	XPRNSTR(p->DisappearDT);
	XPRNSTR(p->Description);

	printf("\n");
	p = p->Next;
    }
}

