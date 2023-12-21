/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Corba Structure
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           1/21/2013       Updated the structure for more info on the
 *                               source code
 * HLT           9/4/2013        Enhanced structure
 *
 ***************************************************************************/

package com.simulator.base;

import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;

/**
 * @author Harvy Torres
 *
 */
public class CorbaStruct {

    private ORB orbName;
    
    private POA childPoa;
    
    private POA rootPoa;
    
    private String sysID;
    
    private String sysPort;
    
    private String sysAddress;
    
    private String sysExtContextName;
    
    private String sysIntContextName;
    
    private String sysLicensePath;
    
    private String sysOrbDefaultRef;
    
    private String sysExtAddress;
    
    private String sysExtPort;

    private boolean sysExtFixPort;

    private long sysClientSessionId;
    
    private long sysServerSessionId;

    public long getClientSessionId(){
        return this.sysClientSessionId;
    }

    public long getServerSessionId(){
        return this.sysServerSessionId;
    }

    public String getSystemId(){
        return this.sysID;
    }

    public String getSystemAddress(){
        return this.sysAddress;
    }

    public String getSystemPort(){
        return this.sysPort;
    }

    public String getSystemExtAddress(){
        return this.sysExtAddress;
    }

    public String getSystemExtPort(){
        return this.sysExtPort;
    }

    public boolean getSystemExtFixPort(){
        return this.sysExtFixPort;
    }

    public String getSystemExtContextName(){
        return this.sysExtContextName;
    }

    public String getSystemIntContextName(){
        return this.sysIntContextName;
    }

    public String getSystemOrbDefault(){
        return this.sysOrbDefaultRef;
    }

    public String getSystemLicensePath(){
        return this.sysLicensePath;
    }

    public ORB getOrb(){
        return this.orbName;
    }

    public POA getChildPoa(POA getChildPoa){
            return childPoa;
    }

    public POA getRootPoa(POA getRootPoa){
        return this.rootPoa;
    }

    public void setClientSessionId(long session){
        this.sysClientSessionId = session;
    }

    public void setServerSessionId(long session){
        this.sysServerSessionId = session;
    }

    public void setSystemId(String getSysId){
        this.sysID = getSysId;
    }

    public void setExtSystemAddress(String getExtSysAdress){
        this.sysExtAddress = getExtSysAdress;
    }

    public void setExtSystemPort(String getExtSysPort){
        this.sysExtPort = getExtSysPort;
    }

    public void setExtSystemFixPort(boolean getExtSysFixPort){
        this.sysExtFixPort = getExtSysFixPort;
    }

    public void setSystemAddress(String getSysAdress){
        this.sysAddress = getSysAdress;
    }

    public void setSystemPort(String getSysPort){
        this.sysPort = getSysPort;
    }

    public void setSystemExtContextName(String getSysContextName){
        this.sysExtContextName = getSysContextName;
    }

    public void setSystemIntContextName(String getSysContextName){
        this.sysIntContextName = getSysContextName;
    }

    public void setSystemOrbDefault(String getSysOrbDefaultRef){
        this.sysOrbDefaultRef = getSysOrbDefaultRef;
    }

    public void setSystemLicensePath(String getSysLicensePath){
        this.sysLicensePath = getSysLicensePath;
    }

    public void setOrb(ORB getOrb){
        this.orbName = getOrb;
    }

    public void setChildPoa(POA getChildPoa){
        this.childPoa = getChildPoa;
    }

    public void setRootPoa(POA getRootPoa){
        this.rootPoa = getRootPoa;
    }
}
