// EquipIdParser.h: interface for the EquipIdParser class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_EQUIPIDPARSER_H__ABB08607_CF1E_44F8_AEC4_CBF593FAB9A2__INCLUDED_)
#define AFX_EQUIPIDPARSER_H__ABB08607_CF1E_44F8_AEC4_CBF593FAB9A2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class EquipIdParser  
{
public:
	EquipIdParser();
	virtual ~EquipIdParser();

	static CString GetEaEquipType(CString equipId);
	static CString GetEmasEquipType(CString equipId);
	static CString GetPgsEquipType(CString equipId);
	static CString GetItptEquipType(CString equipId);
	static CString GetStEquipType(CString equipId);
	static CString GetStEquipLocation(CString equipId);
	static CString GetSystem(CString equipId);
	static bool IsEAVms(CString equipId);

};

#endif // !defined(AFX_EQUIPIDPARSER_H__ABB08607_CF1E_44F8_AEC4_CBF593FAB9A2__INCLUDED_)
