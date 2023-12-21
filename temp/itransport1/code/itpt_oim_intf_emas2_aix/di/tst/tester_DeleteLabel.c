#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif



void TestMtDeleteLabel( void * arg )
{
    int	    vl_ret, vl_i;
    int	    LabelTypeCode, LabelID;

    int	    vl_tid = (int) arg;

    printf( "%4d: DeleteLabel: in\n", vl_tid );

    for ( vl_i = 9990; vl_i < 9995; vl_i++ )
    {
	LabelTypeCode = 99;
	LabelID = vl_i;

	printf( "%4d: Deleting label (%d, %d)...\n", 
		    vl_tid,
		    LabelTypeCode,
		    LabelID);

	vl_ret = DeleteLabel(LabelTypeCode, LabelID);

	printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);
    }

    printf( "%4d: DeleteLabel: out\n", vl_tid );


#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}
