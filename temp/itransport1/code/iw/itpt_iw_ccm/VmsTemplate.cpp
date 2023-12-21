// VmsTemplate.cpp: implementation of the VmsTemplate class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VmsTemplate.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

VmsTemplate::VmsTemplate(CString _type, CString _id, CString _name, int _main_picto_width, int _main_picto_height, CString _show, CString _content)
	:type(_type), id(_id), name(_name),
	main_picto_width(_main_picto_width), main_picto_height(_main_picto_height), show(_show), content(_content)
{
}

VmsTemplate::~VmsTemplate()
{

}

CString VmsTemplate::toString()
{
	return "VMS type = " + type + 
		"\r\nTemplate ID = " + id +
		"\r\nTemplate desc = " + name +
		"\r\nMain picto width = " + StringUtil::toString(main_picto_width) +
		"\r\nMain picto height = " + StringUtil::toString(main_picto_height) +
		"\r\nDisplay flag = " + show +
		"\r\nContent = " + content;
}
