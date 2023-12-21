#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

void MyFreeCmds2(T_CMD * pa_cmd);

void TestMtUpdateScenario( void * arg )
{

    int	    vl_ret,vl_i;
	T_CMD* pl_CMD=NULL;
	T_CMD* pl_CMD1=NULL;

    int	    vl_tid = (int) arg;

	for (vl_i=0;vl_i<4;vl_i++) {


		pl_CMD1=(T_CMD*)malloc(sizeof(T_CMD));
		pl_CMD1->SCNID=99990;
		sprintf(pl_CMD1->Instance,"t0%d",21+vl_i);
		strcpy(pl_CMD1->AttrCode,"cdd");
		strcpy(pl_CMD1->AttrValue,"2");
		pl_CMD1->Delay=1;
		pl_CMD1->Confirm=1;

		pl_CMD1->Next = pl_CMD;
		pl_CMD = pl_CMD1;
	}




    printf( "%4d: TestUpdateScenario: in\n", vl_tid );

    printf( "%4d: Update Scenario...\n", vl_tid);

    vl_ret = UpdateScenario(
		99990,
		1,
		1,
		1,
		"test Update scenario",
		pl_CMD);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

	/* free memory */
    MyFreeCmds2(pl_CMD);

    printf( "%4d: TestUpdateScenario: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}


void MyFreeCmds2(T_CMD * pa_cmd)
{
    T_CMD * pl_p;

    while (pa_cmd)
    {
	pl_p = pa_cmd;
	pa_cmd= pa_cmd->Next;
	free(pl_p);
    }
}
