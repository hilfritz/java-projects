// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   DemClient.java

package itransport.tim.diss.test;

import itransport.*;
import itransport.tim.diss.DEM_DISSImpl;
import itransport.tim.diss.corba.DEM_DISS;
import itransport.tim.diss.corba.DEM_DISSHelper;
import itransport.tim.diss.sysaw.DissemFiles;

import java.io.*;
import java.util.*;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

public class DemClient
{
    public DemClient(String prop)
    {
    	DissemFiles.setPropertiesFileLocation(prop);
    	if(!DissemFiles.reloadProperties()) {
    		System.out.println("DemClient: exception for properties file");
            System.exit(1);
    	}
    }

    public static void main(String args[])
    {
        DEM_DISS corbaSvr = null;
        DEM_DISSImpl localSvc = null;
        SimpleTimeZone stz = new SimpleTimeZone(0x1b77400, "SGT");
        TimeZone.setDefault(stz);
        Calendar currentTime = Calendar.getInstance();
        int link[] = {
            0x624a456, 0x6253b2e, 0x624802a, 0x6252ed2, 0x625008c
        };
        int spd[] = {
            23, -34, 35, 56, 67
        };
        int vol[] = {
            203, 304, 305, -506, 607
        };
        int linkType[] = {
                     0, 0, 0, 3, 3
        };
        structGlideAlarmDissem alarm[] = new structGlideAlarmDissem[2];
        String msg[] = new String[2];
        alarm[0] = new structGlideAlarmDissem("GL11223344", 0x3b89a9e1, currentTime.getTime().getTime(), 0L, 4, 1.1, 1.2, "Bukit Timah");
        msg[0] = "Flashing Yellow at junc BBB";
        currentTime.set(11, currentTime.get(11) - 1);
        alarm[1] = new structGlideAlarmDissem("GL11002344", 0x3b887ac1, currentTime.getTime().getTime(), 0L, 32, 2.1, 2.2, "Red Hill");
        msg[1] = "Black Out at junc AAAA";
        structincident sinc[] = new structincident[2];
        String msg1[] = new String[2];
        sinc[0] = new structincident("RM2343241", "Roadwork", 0x131a3d1, 1415, 0, 0, "PowerSupply", "", "Tangl'in Road", 0, 0, 0, 0, "", "", "CE-CE-N-N", "", "", 0, "Cable work for HDB");
        sinc[1] = new structincident("RM23438820", "Roadwork", 0x131a3ce, 1215, 0x131a309, 1610, "Starhub", "", "Orchar'd & Road", 0, 0, 0, 0, "", "", "CE-N-N-N", "", "", 0, "Cable work for SCV");
        msg1[0] = "Roadwork at CTE";
        msg1[1] = "Roadwork at ECP";
        structincident sinc1[] = new structincident[1];
        String msg11[] = new String[1];
        sinc1[0] = new structincident("RM2343241", "Roadwork", 0x131a3d1, 1617, 0, 0, "PowerSupply", "", "Tangl'in Road", 0, 0, 0, 0, "", "", "CE-CE-N-N", "", "", 0, "Cable work for HDB");
        msg11[0] = "Planned Roadwork at CTE";
        structDisseIncident dinc[] = new structDisseIncident[2];
        String msg2[] = new String[2];
        currentTime = Calendar.getInstance();
        dinc[0] = new structDisseIncident(0x75bcd15, (new Byte("5")).byteValue(), (new Byte("1")).byteValue(), currentTime.getTime().getTime(), 0L, (new Byte("1")).byteValue(), "Bishan rd", 5468.56F, 8975.2F, 0x2f0e24fb, 0x8838dd3, 21354678.546D, 45631287.311999999D, 78931264.456D, 45612378.369000003D, 0x397339c5, 0x2f0e24fb, "Bishan Junc", "AMK Ave 5", 200, (new Byte("2")).byteValue(), (new Byte("4")).byteValue(), "no idea", "Blockchk", (new Byte("3")).byteValue(), true, currentTime.getTime().getTime(), 0L, 6458.56F, 63925841.545999996D, 47182536.850000001D, currentTime.getTime().getTime(), (new Byte("6")).byteValue(), 456, 789, 213, "testing", (new Byte("2")).byteValue(), 0L, 0L, 0, 0, 0, 0, 0, 0, 0f, "", "", "", 0d, 0d, 0d, "");
        currentTime.set(11, currentTime.get(11) - 2);
        dinc[1] = new structDisseIncident(0x3ade68b1, (new Byte("3")).byteValue(), (new Byte("2")).byteValue(), currentTime.getTime().getTime(), 0L, (new Byte("4")).byteValue(), "Thomson rd", 5468.56F, 8975.2F, 0x2f0e24fb, 0x8838dd3, 21354678.546D, 45631287.311999999D, 78931264.456D, 45612378.369000003D, 0x397339c5, 0x2f0e24fb, "Thomson Junc", "Newton Ave", 200, (new Byte("2")).byteValue(), (new Byte("4")).byteValue(), "no idea", "Blockchk", (new Byte("5")).byteValue(), true, 0L, currentTime.getTime().getTime(), 6458.56F, 63925841.545999996D, 47182536.850000001D, 0L, (new Byte("2")).byteValue(), 456, 789, 213, "testing", (new Byte("0")).byteValue(), currentTime.getTime().getTime(), 0L, 0, 0, 0, 0, 0, 0, 0f, "", "", "", 0d, 0d, 0d, "");
        msg2[0] = "IR Fatal Accident at AYP. Death is only the' begining";
        msg2[1] = "IR Tunnel vanished at CTE. The decision had already been made.";
        long timevm[] = new long[2];
        currentTime = Calendar.getInstance();
        timevm[0] = currentTime.getTime().getTime();
        currentTime.set(11, currentTime.get(11) - 1);
        timevm[1] = currentTime.getTime().getTime();
        String attr1[] = new String[2];
        attr1[0] = "No idea";
        attr1[1] = "no idea, so";
        String eqt[] = new String[2];
        eqt[0] = "atte_123";
        eqt[1] = "atte_321";
        String msg3[] = new String[2];
        msg3[0] = "Death is only the begining";
        msg3[1] = "";
        FgVmsBitmap[] images = null;								//WangDa
        String linkId[] = {"123456", "54321"};
        DemClient clnt = new DemClient(args[0]);
        String corbaRegType = DissemFiles.getProperties().getProperty("REGISTER_SERVICE");
        String temp = "tt0103$05";
        System.out.println();
        try
        {
            if(args[1].compareTo("corba") == 0)
            {
                System.out.println("Using CORBA service");
                ORB orb = ORB.init(args, ((Properties) (null)));
                org.omg.CORBA.Object initObj;
                if(corbaRegType.equals("NameService"))
                {
                    System.out.println("Get NameService");
                    org.omg.CORBA.Object Obj = orb.resolve_initial_references("NameService");
                    NamingContextExt context = NamingContextExtHelper.narrow(Obj);
                    System.out.println("resolving Name:".concat(String.valueOf(String.valueOf(args[2]))));
                    initObj = context.resolve_str(args[2]);
                } else
                {
                    System.out.println("Reading an IOR from the file...");
                    String ior = null;
                    BufferedReader in = new BufferedReader(new FileReader(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String.valueOf(DissemFiles.getProperties().getProperty("DATA_DIR"))))).append("/").append(DissemFiles.getProperties().getProperty("DISSEMSVR_IOR_FILE"))))));
                    ior = in.readLine();
                    in.close();
                    System.out.println("Destringifying IOR...");
                    initObj = orb.string_to_object(ior);
                }
                System.out.println("before narrow");
                corbaSvr = DEM_DISSHelper.narrow(initObj);
            } else
            {
                System.out.println("Using local service");
                localSvc = new DEM_DISSImpl();
            }
            if(args[1].compareTo("corba") == 0)
                do
                {
                    corbaSvr.DD_IncidentList(dinc, msg2);
                    corbaSvr.DD_RIMSRoadOpeningList(sinc, msg1);
                    corbaSvr.DD_RIMSRoadOpeningPlannedList(sinc1, msg11);
                    corbaSvr.DD_CurrentTrafficInfo(link, spd, vol, linkType);
                    corbaSvr.DD_GlideAlarmList(alarm, msg);
                    corbaSvr.DD_VMS_MSG(timevm, eqt, attr1, msg3, linkId);
					corbaSvr.DD_FG_VMS_BITMAP(images);								//WangDa
                } while(true);
            localSvc.DD_CurrentTrafficInfo(link, spd, vol, linkType);
            localSvc.DD_VMS_MSG(timevm, eqt, attr1, msg3, linkId);
            localSvc.DD_GlideAlarmList(alarm, msg);
            localSvc.DD_RIMSRoadOpeningList(sinc, msg1);
            localSvc.DD_IncidentList(dinc, msg2);
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }
}