#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

void PrintScenario(T_SCN * p);
void PrintCmds(T_CMD * p);

void TestMtGetScenario( void * arg )
{

    int	    vl_ret;
    T_SCN   *pl_SCN=NULL;

    int	    vl_tid = (int) arg;

    printf( "%4d: TestGetScenario: in\n", vl_tid );

    printf( "%4d: Get Scenario...\n", vl_tid );

    vl_ret = GetScenario(-1,0,&pl_SCN);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    //PrintScenario(pl_SCN);
    //
    FreeScenario(pl_SCN);

    printf( "%4d: TestGetScenario: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}

void PrintScenario(T_SCN * p)
{
    while (p)
    {
	XPRNINT(p->SCNID);
	XPRNSTR(p->Description);
	XPRNINT(p->Inhibition);
	XPRNINT(p->Fire);
	XPRNINT(p->Deactivation);

	PrintCmds(p->Cmds);

	printf("\n");
	p = p->Next;
    }
}

void PrintCmds(T_CMD * p)
{
    while (p)
    {
	printf("\t"); XPRNINT(p->SCNID);
	printf("\t"); XPRNSTR(p->Instance);
	printf("\t"); XPRNSTR(p->AttrCode);
	printf("\t"); XPRNSTR(p->AttrValue);
	printf("\t"); XPRNINT(p->Delay);
	printf("\t"); XPRNINT(p->Confirm);

	printf("\n");
	p = p->Next;
    }
}

