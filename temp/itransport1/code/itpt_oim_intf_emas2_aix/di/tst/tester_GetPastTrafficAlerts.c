#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void PrintPastAlerts(T_PastAlerts * p);



void TestMtGetPastTrafficAlerts( void * arg )
{
    int	    vl_ret;
    T_PastAlerts * pl_traf=NULL;
    char    * StartDateTime = "01/01/2002 00:01";
    char    * EndDateTime = "01/01/2005 23:59";

    int	    vl_tid = (int) arg;

    printf( "%4d: GetPastTrafficAlerts: in\n", vl_tid );

    printf( "%4d: Retrieving Past Traffic Alerts between (%s, %s)...\n",
		    vl_tid,
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastTrafficAlerts(
		StartDateTime, 
		EndDateTime,
		&pl_traf);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    /*
    printf("\nPast Traffic Alerts RESULTS:\n");

    PrintPastAlerts(pl_traf);
    */

    FreePastAlerts(pl_traf);

    printf( "%4d: GetPastTrafficAlerts: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintPastAlerts(T_PastAlerts * p)
{
  int vl_i=1;
    while (p)
    {
	XPRNSTR(p->Instance);
	XPRNSTR(p->Attribute);
	XPRNSTR(p->TriggerDT);
	XPRNSTR(p->AckDT);
	XPRNSTR(p->Description);
	XPRNINT(p->ELSID);

	printf("\n");
	printf("Line no:%d\n",vl_i++);
	p = p->Next;
    }
}

