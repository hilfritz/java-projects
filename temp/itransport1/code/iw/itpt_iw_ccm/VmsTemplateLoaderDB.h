// VmsTemplateLoaderDB.h: interface for the VmsTemplateLoaderDB class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSTEMPLATELOADERDB_H__07693C08_D449_400A_AB84_F579DC2B4680__INCLUDED_)
#define AFX_VMSTEMPLATELOADERDB_H__07693C08_D449_400A_AB84_F579DC2B4680__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "VmsTemplateLoader.h"

class VmsTemplateLoaderDB : public VmsTemplateLoader  
{
public:
	VmsTemplateLoaderDB();
	virtual ~VmsTemplateLoaderDB();
	bool LoadTemplates();
};

#endif // !defined(AFX_VMSTEMPLATELOADERDB_H__07693C08_D449_400A_AB84_F579DC2B4680__INCLUDED_)
