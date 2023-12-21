//DO NOT MODIFIE THIS FILE
#ifndef _GetExt_h_
#define _GetExt_h_

#define DLLE __declspec(dllexport)

extern "C" {
	DLLE int GetExtLoad();
	DLLE int GetExtInit();
	DLLE int GetExtManage(float time, float timeSta, float timTrans, float acicle);
	DLLE int GetExtPostManage(float time, float timeSta, float timTrans, float acicle);
	DLLE int GetExtFinish();
	DLLE int GetExtUnLoad();
	DLLE int test(int x,int y);
}

#endif
