/***************************************************************************
 * STERIA ASIA PTE LTD
 * COPYRIGHT (C) 2011 
 * 
 * DESCRIPTION: Orb Interface
 * DEVELOPER:   Harvy Torres
 * CREATED:	24 August 2012
 * 
 * DEVELOPER       DATE          DESCRIPTION
 * HLT           8/24/2012       Initialization for the RP147 simulator
 * HLT           9/4/2013        Enhanced structure
 *
 ***************************************************************************/
package com.simulator.base;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContext;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextPackage.CannotProceed;
import org.omg.CosNaming.NamingContextPackage.InvalidName;
import org.omg.CosNaming.NamingContextPackage.NotFound;
import org.omg.PortableServer.POA;

/**
 * @author Harvy Torres
 *
 */
public interface OrbInterface {

    public ORB createOrb();

    public ORB createSpecificOrb();

    public void orbRun(ORB orb);

    public void shutdownOrb(ORB orb);

    public POA getRootPOA(ORB orb, POA root);

    public NamingContextExt getNamingContext(ORB orb);

    public POA getMyPOA(
            String poa_name, 
            ORB orb, 
            POA child, 
            POA root);

    public void createContextPath(
            NamingContext nc, 
            NameComponent[] name)
                throws NotFound, CannotProceed, InvalidName ;

    public NamingContext bindContext(
            NamingContext parentContext, 
            String contextName);

    public NamingContext resolveContext(
            NamingContext parentContext,
            String contextName) 
                throws NotFound, CannotProceed, InvalidName ;

    public void bindObject(
            NamingContext nc, 
            NameComponent[] name,
            org.omg.CORBA.Object obj) 
                throws Exception;

}
