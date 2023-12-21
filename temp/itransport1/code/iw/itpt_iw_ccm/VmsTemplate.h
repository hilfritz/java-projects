// VmsTemplate.h: interface for the VmsTemplate class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMSTEMPLATE_H__B3D9AF7B_FC92_469F_B143_813C3446CC1C__INCLUDED_)
#define AFX_VMSTEMPLATE_H__B3D9AF7B_FC92_469F_B143_813C3446CC1C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class VmsTemplate  
{
public:
	VmsTemplate(CString, CString, CString, int, int, CString, CString);
	virtual ~VmsTemplate();
	CString type;
	CString id;
	CString name;
	CString show;
	int main_picto_width;
	int main_picto_height;
	CString content;

	CString toString();
};

#endif // !defined(AFX_VMSTEMPLATE_H__B3D9AF7B_FC92_469F_B143_813C3446CC1C__INCLUDED_)
