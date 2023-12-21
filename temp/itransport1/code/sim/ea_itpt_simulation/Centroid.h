// Centroid.h: interface for the CCentroid class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_CENTROID_H__F23266B2_9473_4862_A8E7_ADF2FB0470A7__INCLUDED_)
#define AFX_CENTROID_H__F23266B2_9473_4862_A8E7_ADF2FB0470A7__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <map>

using std::map;
using std::less;
typedef map<int, float,less<int> > myMap;  //key=StartTime or EndTIme

/**
 * <p>Title: CCentroid</p>
 * <p>Description: Object to store Centroid information</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CCentroid  
{
public:
	CCentroid();
	virtual ~CCentroid();
	CCentroid(int centroidID, float xcoord, float ycoord);
	void setCentroidID(int centroidID);
	void setXCoord(float coord);
	void setYCoord(float coord);
	void setTripIntoMap(int centroidID,float numTrips);
	float getTripFromMap(int centroidID);
	void copyCentroid(CCentroid* originalObj);
	float computeTotalTrips();
	int getCentroidID();
	float getXCoord();
	float getYCoord();
	void addTripsFrom(CCentroid* otherCentroid);
	void setEmmeMatrixID(CString name);
	CString getEmmeMatrixID();
	int getMapSize();
	myMap map_NumTrips; //key = centroidID, obj= trips
	void addTripIntoMap(int centroidID,float numTrips);
	void deleteCentroidInMap(int centroidID);

private:
	int CENTROIDID;
	float XCOORD;
	float YCOORD;
	CString EMMEMATRIXID;

};

#endif // !defined(AFX_CENTROID_H__F23266B2_9473_4862_A8E7_ADF2FB0470A7__INCLUDED_)
