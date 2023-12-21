// MappingBuffer.h: interface for the CMappingBuffer class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_MAPPINGBUFFER_H__47C1624F_7DFB_4D43_9E2A_8EA5E519FF4B__INCLUDED_)
#define AFX_MAPPINGBUFFER_H__47C1624F_7DFB_4D43_9E2A_8EA5E519FF4B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

struct CCM_Tech_Alarm_TTDThreshold;
class CMappingBuffer  
{
public:
	static CString ConvertIRTimeToString(long nTime);
	static CString ConvertTimeToString(long nTime);
	static CString GetZoneDesc(int nZoneID);
	static CString TTD_Desc(CCM_Tech_Alarm_TTDThreshold ttd_alarm);
	CMappingBuffer();
	virtual ~CMappingBuffer();

};

#endif // !defined(AFX_MAPPINGBUFFER_H__47C1624F_7DFB_4D43_9E2A_8EA5E519FF4B__INCLUDED_)
