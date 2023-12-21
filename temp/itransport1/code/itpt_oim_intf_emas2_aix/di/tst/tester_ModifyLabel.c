#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif



void TestMtModifyLabel( void * arg )
{
    int	    vl_ret, vl_i;
    int	    LabelTypeCode, LabelID, Position;
    char    Label[65];

    int	    vl_tid = (int) arg;

    printf( "%4d: TestInsertLabel: in\n", vl_tid );

    for ( vl_i = 9990; vl_i < 9995; vl_i++ )
    {
	LabelTypeCode = 99;
	LabelID = vl_i;
	Position = vl_i;
	sprintf( Label, "Update %d", vl_i );

	printf( "%4d: Updating label (%d, %d, %s, %d)...\n", 
		    vl_tid,
		    LabelTypeCode,
		    LabelID,
		    Label,
		    Position);

	vl_ret = ModifyLabel(LabelTypeCode, LabelID, Label, Position);

	printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

    }

    printf( "%4d: TestModifyLabel: out\n", vl_tid );


#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}
