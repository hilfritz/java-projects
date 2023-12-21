/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.simulator.geoinfo;

import itransport.IR_Main;
import com.simulator.geoinfo.GeoInfo;

import org.apache.log4j.Logger;

/**
 *
 * @author harvy
 */
public class GeoInfoTest {
    private final static Logger log = Logger.getLogger(GeoInfoTest.class);

    public static String server;

    public static void geoTest() {
        new TestThread().start();
        new TestThread().start();

    }

    public static class TestThread extends Thread {

        @Override
        public void run() {
            GeoInfo geoinfo = new GeoInfo("10.66.1.200", 5151, "gisdbo", "gisdbo");
//            while (true) {
                IR_Main irMain = new IR_Main();


                irMain.ROAD_NAME = "AYE";
                irMain.LOC_DETAIL = "";
                irMain.DIR = 2;
                irMain.UP_POINT = 0.06f;
                irMain.DN_POINT = 0.06f;
                irMain.CONGT_STATUS = 0;
                irMain.Q_END_POINT = 0.0f;

                geoinfo.calculateGeoInfo(irMain);

                log.info(irMain);

                irMain.ROAD_NAME = "ECP";
                irMain.LOC_DETAIL = "ccent_ecpefort";
                irMain.DIR = 2;
                irMain.UP_POINT = 12.8f;
                irMain.DN_POINT = 12.8f;
                irMain.CONGT_STATUS = 0;
                irMain.Q_END_POINT = 0.0f;

                geoinfo.calculateGeoInfo(irMain);

                log.info(irMain);

                irMain.ROAD_NAME = "UPPER BUKIT TIMAH ROAD";
                irMain.LOC_DETAIL = "cn_upbttimah";
                irMain.DIR = 1;
                irMain.UP_POINT = 0.35f;
                irMain.DN_POINT = 0.35f;
                irMain.CONGT_STATUS = 0;
                irMain.Q_END_POINT = 0.0f;

                geoinfo.calculateGeoInfo(irMain);

                log.info(irMain);

                irMain.ROAD_NAME = "FORT ROAD";
                irMain.LOC_DETAIL = "cn_fortrd";
                irMain.DIR = 2;
                irMain.UP_POINT = 0.06f;
                irMain.DN_POINT = 0.06f;
                irMain.CONGT_STATUS = 0;
                irMain.Q_END_POINT = 0.0f;

                geoinfo.calculateGeoInfo(irMain);

                log.info(irMain);

//            }
        }

    }
}
