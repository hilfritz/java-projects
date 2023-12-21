// Centroid.cpp: implementation of the CCentroid class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "Centroid.h"
#include <map>


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif
//////////////////////////////////////////////////////////////////////
// Global
//////////////////////////////////////////////////////////////////////

using std::map;
using std::less;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CCentroid::CCentroid()
{
	try{
		setCentroidID(0);
		setXCoord(0.0);
		setYCoord(0.0);
		map_NumTrips.clear(); //clear
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","constructor",e.what());
		throw; //rethrow exception
	}
}

CCentroid::~CCentroid()
{

}

CCentroid::CCentroid(int centroidID, float xcoord, float ycoord){
	try{
		setCentroidID(centroidID);
		setXCoord(xcoord);
		setYCoord(ycoord);

		map_NumTrips.clear(); //clear
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","constructor",e.what());
		throw; //rethrow exception
	}
}

void CCentroid::setCentroidID(int centroidID){
	if(centroidID<CSimPty::DEF_ACT_CENTROID){
		CString msg;
		msg.Format("CENTROIDID=%d out of range",centroidID);
		throw exception(msg);
	}
	else CENTROIDID=centroidID;
}

void CCentroid::setXCoord(float coord){
	if(coord<0.0){
		CString msg;
		msg.Format("XCOORD=%g out of range",coord);
		throw exception(msg);
	}
	else XCOORD=coord;
}

void CCentroid::setYCoord(float coord){
	if(coord<0.0){
		CString msg;
		msg.Format("YCOORD=%g out of range",coord);
		throw exception(msg);
	}
	else YCOORD=coord;
}


void CCentroid::setTripIntoMap(int centroidID,float numTrips){
	int lookup=0;
	float temp=0.0;
	CString msg;

	try{

		myMap::const_iterator i;
		i=map_NumTrips.find(centroidID);
		if(i==map_NumTrips.end()){ //new key
			map_NumTrips.insert(myMap::value_type(centroidID,numTrips));
//			msg.Format("  Insert Origin=%d, centroidID=%d, numTrips=%g",CENTROIDID,centroidID,numTrips);
//			CLogger::writeLog(CLogger::DBG,"CCentroid","setTripIntoMap",msg);
		}
		else{
			map_NumTrips[centroidID]=numTrips; //override
//			msg.Format("  Override Origin=%d, centroidID=%d, numTrips=%g",CENTROIDID,centroidID,numTrips);
//			CLogger::writeLog(CLogger::DBG,"CCentroid","setTripIntoMap",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","setTripIntoMap",e.what());
		throw; //rethrow exception
	}
}//setTripIntoMap

void CCentroid::addTripIntoMap(int centroidID,float numTrips){
	int lookup=0;
	float temp=0.0;
	CString msg;
	float tottrips=0.0;

	try{

		myMap::const_iterator i;
		i=map_NumTrips.find(centroidID);
		if(i==map_NumTrips.end()){ //new key
			map_NumTrips.insert(myMap::value_type(centroidID,numTrips));
//			msg.Format("  Insert Origin=%d, centroidID=%d, numTrips=%g",CENTROIDID,centroidID,numTrips);
//			CLogger::writeLog(CLogger::DBG,"CCentroid","addTripIntoMap",msg);
		}
		else{
			tottrips=map_NumTrips[centroidID];
			tottrips=tottrips+numTrips;
			map_NumTrips[centroidID]=tottrips; //override
//			msg.Format("  ADD Origin=%d, centroidID=%d, numTrips=%g",CENTROIDID,centroidID,numTrips);
//			CLogger::writeLog(CLogger::DBG,"CCentroid","addTripIntoMap",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","addTripIntoMap",e.what());
		throw; //rethrow exception
	}
}//addTripIntoMap

void CCentroid::deleteCentroidInMap(int centroidID){
	int lookup=0;
	float temp=0.0;
	CString msg;

	try{

//		myMap::const_iterator i;  //xinhao
		myMap::iterator i;
		i=map_NumTrips.find(centroidID);
		if(i==map_NumTrips.end()){ //new key
		}
		else{
			map_NumTrips.erase(i);
//			msg.Format("  CENTROIDID=%d, Delete centroidID=%d",CENTROIDID,centroidID);
//			CLogger::writeLog(CLogger::DBG,"CCentroid","deleteCentroidInMap",msg);
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","deleteCentroidInMap",e.what());
		throw; //rethrow exception
	}
}//deleteCentroidInMap


float CCentroid::getTripFromMap(int centroidID){
	float numTrips=0.0;
	int lookup=0;
	CString msg;
	try{
		myMap::const_iterator i;
		i=map_NumTrips.find(centroidID);
		if(i==map_NumTrips.end()){
//			msg.Format("Centroid ID=%d not found in map",centroidID);
//			CLogger::writeLog(CLogger::WARN,"CCentroid","getTripFromMap",msg);
			numTrips=0.0; //not found
		}
		else
			numTrips=map_NumTrips[centroidID];
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","getTripFromMap",e.what());
	}
	return numTrips;
}//getTripFromMap


void CCentroid::copyCentroid(CCentroid* originalObj){
	int centroidID=0;
	float trips=0.0;

	try{
		setCentroidID(originalObj->getCentroidID());
		setXCoord(originalObj->getXCoord());
		setYCoord(originalObj->getXCoord());

		myMap::const_iterator i;
		for (i = originalObj->map_NumTrips.begin(); i != originalObj->map_NumTrips.end();++i)
		{ 
			centroidID=i->first;
			trips=i->second;  //get object
			map_NumTrips[centroidID]=trips;  //override the original value
		}

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","copyCentroid",e.what());
		throw; //rethrow exception
	}
}//copyCentroid

float CCentroid::computeTotalTrips(){
	float tottrips=0.0;
	float trips=0.0;
	int centroidID=0;
	CString msg;
	try{
		myMap::const_iterator i;
		for (i = map_NumTrips.begin(); i != map_NumTrips.end();++i)
		{ 
			centroidID=i->first;
			trips=i->second;  //get object
			tottrips+=trips;
//			msg.Format("  CENTROIDID=%d, Key=%d, trips=%g, tot=%g",CENTROIDID,centroidID,trips,tottrips);
//			CLogger::writeLog(CLogger::DBG,"CCentroid","computeTotalTrips",msg);
		}

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","computeTotalTrips",e.what());
	}
	return tottrips;
}//end computeTotalTrips

void CCentroid::addTripsFrom(CCentroid* otherCentroid){
	float tripsFromOther=0.0;
	CString msg;
	int centroidID=0;
	float trips;
	try{

		myMap::const_iterator i;
		for (i = map_NumTrips.begin(); i != map_NumTrips.end();++i)
		{ 
			centroidID=i->first;
			trips=i->second;  //get object
			tripsFromOther=otherCentroid->getTripFromMap(centroidID);
			trips=trips+tripsFromOther;
			map_NumTrips[centroidID]=trips; //override the original value
		}

	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CCentroid","addTripsFrom",e.what());
	}
}//end computeTotalTrips

int CCentroid::getCentroidID(){
	return CENTROIDID;
}

float CCentroid::getXCoord(){
	return XCOORD;
}

float CCentroid::getYCoord(){
	return YCOORD;
}

void CCentroid::setEmmeMatrixID(CString name){
	EMMEMATRIXID=name;
}

CString CCentroid::getEmmeMatrixID(){
	return EMMEMATRIXID;
}

int CCentroid::getMapSize(){
	return map_NumTrips.size();
}
