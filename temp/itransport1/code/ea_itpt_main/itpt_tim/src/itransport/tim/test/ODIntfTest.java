package itransport.tim.test;

import itransport.ea.CMSInfo;
import itransport.ea.EAAdjustedSpeedData;
import itransport.ea.EATrafficMeasure;
import itransport.tim.TiHubDISSEaTrafficSupplier;
import itransport.tim.common.TiHubCommon;
import itransport.tim.dem.corba.OIE_DEMImpl;
import itransport.tim.utils.TiHubConstant;
import itransport.tim.utils.TiHubUtility;

import java.util.Calendar;

import org.apache.log4j.Logger;

public class ODIntfTest {
	private static final Logger log = Logger.getLogger(ODIntfTest.class);
	
	public static void main(final String[] args) {

		try {
			TiHubCommon.setPropertyFile(args[0]);
			TiHubConstant.readProperties();
			TiHubUtility.setTimeZone();
			int delay = TiHubConstant.getDelay(TiHubConstant.getEaDataDisseminateInterval());
			new TiHubDISSEaTrafficSupplier(delay).start();

			// Test VOLUME and OCC fusion
			Calendar cal = Calendar.getInstance();

			EATrafficMeasure[] traffic = new EATrafficMeasure[8];
			traffic[0] = new EATrafficMeasure("eqt_1", 103109500, System.currentTimeMillis(), (short) 1, (short) 1,
					(short) 1, (short) 30, (short) 50, (short) 10, (short) 40, (short) 0, (short) 0, (short) 0,
					(short) 0, (short) 0);

			traffic[1] = new EATrafficMeasure("eqt_2", 103019886, System.currentTimeMillis(), (short) 1, (short) 1,
					(short) 1, (short) 10, (short) 90, (short) 30, (short) 70, (short) 0, (short) 0, (short) 0,
					(short) 0, (short) 0);

			traffic[2] = new EATrafficMeasure("eqt_3", 103103087, System.currentTimeMillis(), (short) 1, (short) 1,
					(short) 1, (short) 75, (short) 10, (short) 30, (short) 50, (short) 0, (short) 0, (short) 0,
					(short) 0, (short) 0);

			traffic[3] = new EATrafficMeasure("eqt_4", 103103099, System.currentTimeMillis(), (short) 1, (short) 1,
					(short) 1, (short) 60, (short) 10, (short) 30, (short) 50, (short) 0, (short) 0, (short) 0,
					(short) 0, (short) 0);
			traffic[4] = new EATrafficMeasure("eqt_1", 103064935, System.currentTimeMillis() + 100, (short) 1,
					(short) 1, (short) 1, (short) 25, (short) 40, (short) 20, (short) 40, (short) 0, (short) 0,
					(short) 0, (short) 0, (short) 0);

			traffic[5] = new EATrafficMeasure("eqt_2", 103019886, System.currentTimeMillis() + 100, (short) 1,
					(short) 1, (short) 1, (short) 12, (short) 80, (short) 40, (short) 80, (short) 0, (short) 0,
					(short) 0, (short) 0, (short) 0);

			traffic[6] = new EATrafficMeasure("eqt_3", 103103087, System.currentTimeMillis() + 100, (short) 1,
					(short) 1, (short) 1, (short) 60, (short) 25, (short) 25, (short) 50, (short) 0, (short) 0,
					(short) 0, (short) 0, (short) 0);

			traffic[7] = new EATrafficMeasure("eqt_4", 103103099, System.currentTimeMillis() + 100, (short) 1,
					(short) 1, (short) 1, (short) 60, (short) 10, (short) 30, (short) 50, (short) 0, (short) 0,
					(short) 0, (short) 0, (short) 0);

			OIE_DEMImpl odImpl = new OIE_DEMImpl();
			odImpl.OD_EA_Traffic_Measure(traffic);

			// Test SPEED fusion
			EAAdjustedSpeedData[] speed = new EAAdjustedSpeedData[8];
			speed[0] = new EAAdjustedSpeedData("equip_1", 103064935, (short) 1, 20, System.currentTimeMillis());
			speed[1] = new EAAdjustedSpeedData("equip_2", 103019886, (short) 1, 30, System.currentTimeMillis());
			speed[2] = new EAAdjustedSpeedData("equip_3", 103103087, (short) 1, 80, System.currentTimeMillis());
			speed[3] = new EAAdjustedSpeedData("equip_4", 103103099, (short) 1, 60, System.currentTimeMillis());
			speed[4] = new EAAdjustedSpeedData("equip_1", 103064935, (short) 1, 25, System.currentTimeMillis() + 1000);
			speed[5] = new EAAdjustedSpeedData("equip_2", 103019886, (short) 1, 40, System.currentTimeMillis() + 1000);
			speed[6] = new EAAdjustedSpeedData("equip_3", 103103087, (short) 1, 60, System.currentTimeMillis() + 1000);
			speed[7] = new EAAdjustedSpeedData("equip_4", 103103099, (short) 1, 50, System.currentTimeMillis() + 1000);

			odImpl.OD_EA_Adjusted_Speed(speed);

			// Test VMS message
			odImpl.OD_EA_VMS_Message("rvms_001", "This is a test message");

			// Test CMS message
			CMSInfo[] cmsInfo = { new CMSInfo("CMS_001", 500, 100, System.currentTimeMillis()),
					new CMSInfo("CMS_002", 500, 100, System.currentTimeMillis()) };
			odImpl.OD_CMS(cmsInfo);

			// try
			// {
			// Thread.sleep(30000);
			// }
			// catch(Exception e) {}

			// Vector vec = new Vector();
			// Connection conn = null;
			// PreparedStatement ps = null;
			// ResultSet rs = null;
			// DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			// conn=DriverManager.getConnection("jdbc:oracle:thin:@10.66.66.12:1521:tt0103", "dbo",
			// "dbo12345");
			//
			// ps = conn.prepareStatement("select distinct link_id from gisdbo.GIS_CARRIAGEWAY");
			// rs = ps.executeQuery();
			// while (rs.next())
			// {
			// Integer temp = new Integer(rs.getInt(1));
			// if (temp!=null)
			// {
			// vec.add(temp);
			// }
			// }
			// ps.close();
			// conn.close();
			// log.info("number of total link ID is: "+(vec.size()-1));
			// TSTrafficMeasure[] ts_list = new TSTrafficMeasure[50000];
			// TSTrafficMeasure[] ts_list = new TSTrafficMeasure[5];
			// long temp = 30*24*60*60*1000l;
			// for (int i=0;i<5000;i++)
			// {
			// ts_list[i*10+0] = new
			// TSTrafficMeasure(103000001,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+1] = new
			// TSTrafficMeasure(103000006,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+2] = new
			// TSTrafficMeasure(103000007,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+3] = new
			// TSTrafficMeasure(103000010,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+4] = new
			// TSTrafficMeasure(103000011,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+5] = new
			// TSTrafficMeasure(103000014,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+6] = new
			// TSTrafficMeasure(103000015,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+7] = new
			// TSTrafficMeasure(103000018,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+8] = new
			// TSTrafficMeasure(103000019,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[i*10+9] = new
			// TSTrafficMeasure(103000022,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// }

			// ts_list[0] = new
			// TSTrafficMeasure(103103899,System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[1] = new
			// TSTrafficMeasure(103103895,System.currentTimeMillis(),70.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[2] = new
			// TSTrafficMeasure(103061823,System.currentTimeMillis(),50.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[3] = new
			// TSTrafficMeasure(103061819,System.currentTimeMillis(),45.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// ts_list[4] = new
			// TSTrafficMeasure(103068015,System.currentTimeMillis(),60.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// Vector vec = new Vector();
			// BufferedReader br = new BufferedReader(new FileReader("f:/temp/dev_link_id.txt"));
			// String input= br.readLine();
			// while (input!=null)
			// {
			// vec.add(input);
			// input= br.readLine();
			// }
			// br.close();
			// log.info("number of total link ID is: "+vec.size());
			// TSTrafficMeasure[] ts_list = new TSTrafficMeasure[vec.size()];
			// for (int i=0;i<vec.size();i++)
			// {
			// ts_list[i] = new
			// TSTrafficMeasure(Integer.parseInt((String)vec.elementAt(i)),System.currentTimeMillis(),40.0f,20.0f,20.0f,20.0f,1,0.3f,0.8f,(short)1);
			// }
			// log.info("before sending at: "+new java.util.Date(System.currentTimeMillis()).toString());
			// sa.OD_TrafficScan_Traffic_Measure(ts_list);
			// log.info("after sending at: "+new java.util.Date(System.currentTimeMillis()).toString());
			// try
			// {
			// Thread.sleep(30000);
			// }
			// catch(Exception e) {}
			// ERPTrafficMeasure[] erp_list = new ERPTrafficMeasure[1];
			// erp_list[0] = new ERPTrafficMeasure(System.currentTimeMillis(),103019886,45,875,56.3f);
			// sa.OD_ERP_Traffic_Measure(erp_list);

			// test estimate traffic calculation or test life span
			// ERPTrafficMeasure[] erp_list = new ERPTrafficMeasure[1];
			// erp_list[0] = new ERPTrafficMeasure(System.currentTimeMillis(),103019886,18,875,56.3f);
			// sa.OD_ERP_Traffic_Measure(erp_list);

			// KPE traffic meaure
			// log.info("Getting KPE traffic measure");
			// KPETrafficMeasure[] kpe_list = new KPETrafficMeasure[1];
			// kpe_list[0] = new KPETrafficMeasure(System.currentTimeMillis(),103048174,80,50,0,90,1,2,3,4,5);
			// sa.OD_KPE_Traffic_Measure(kpe_list);

			// //EMAS Traffic Measure
			// Calendar cal = Calendar.getInstance();
			// cal.set(Calendar.MINUTE,20);
			// cal.set(Calendar.SECOND,0);
			// EMASTrafficMeasure[] emas_list = new EMASTrafficMeasure[1];
			// emas_list[0] = new
			// EMASTrafficMeasure(103048174,System.currentTimeMillis(),"",(short)88,22.5f,(short)10,(short)10,(short)44,(short)44,(short)10,(short)0,(short)0,(short)0,(short)0);
			// sa.OD_EMAS_Traffic_Measure(emas_list);
			// emas_list[0] = new
			// EMASTrafficMeasure(103103087,System.currentTimeMillis(),"",(short)88,22.5f,(short)88,(short)10,(short)44,(short)44,(short)10,(short)0,(short)0,(short)0,(short)0);
			// emas_list[1] = new
			// EMASTrafficMeasure(103103099,System.currentTimeMillis(),"",(short)88,22.5f,(short)88,(short)10,(short)44,(short)44,(short)10,(short)0,(short)0,(short)0,(short)0);
			// sa.OD_EMAS_Traffic_Measure(emas_list);
			// ST Traffic Measure
			// STTrafficMeasure[] emas_list = new STTrafficMeasure[1];
			// emas_list[0] = new
			// STTrafficMeasure(103103087,System.currentTimeMillis(),"",(short)88,22.5f,(short)88,(short)10,(short)44,(short)44,(short)10,(short)0,(short)0,(short)0,(short)0);
			// emas_list[1] = new
			// EMASTrafficMeasure(103103099,System.currentTimeMillis(),"",(short)88,22.5f,(short)88,(short)10,(short)44,(short)44,(short)10,(short)0,(short)0,(short)0,(short)0);
			// sa.OD_EMAS_Traffic_Measure(emas_list);

			// EMAS VMS Message
			// sa.OD_EMAS_VMS_Message("aattd_v4309","ssl","freeflow->AMK2/dense->AMK5/congested->AMK11");
			// KPE VMS message
			// sa.OD_KPE_VMS_Message("aattd_v4309","ssl","freeflow->AMK2/dense->AMK5/congested->AMK11");
			// //TrafficScan Traffic Measure
			// TSTrafficMeasure[] ts_list = new TSTrafficMeasure[1];
			// ts_list[0] = new TSTrafficMeasure(103019886,System.currentTimeMillis(),20.0f,77.7f,55.5f,0.5f);
			// sa.OD_TrafficScan_Traffic_Measure(ts_list);
			// ERP Traffic Measure
			// ERPTrafficMeasure[] erp_list = new ERPTrafficMeasure[1];
			// erp_list[0] = new ERPTrafficMeasure(System.currentTimeMillis(),103019886,40,50,56.3f);
			// sa.OD_ERP_Traffic_Measure(erp_list);
			// ERP Traffic Measure (invalid data)
			// ERPTrafficMeasure[] erp_list = new ERPTrafficMeasure[1];
			// erp_list[0] = new ERPTrafficMeasure(System.currentTimeMillis(),103019886,30,10,56.3f);
			// sa.OD_ERP_Traffic_Measure(erp_list);
			// JEyes I Traffic Measure
			// JE1TrafficMeasure[] je_list = new JE1TrafficMeasure[1];
			// je_list[0] = new JE1TrafficMeasure(System.currentTimeMillis(),103071263,45.6f,238,41.2f);
			// sa.OD_JE1_Traffic_Measure(je_list);
			// GLIDE detector count

			// GLIDE DS data
			// SADSStruct[] ds_info= new SADSStruct[200];
			// for (int i=1;i<4;i++)
			// {
			// for (int j = 0; j < 200; j++)
			// {
			// ds_info[j] = new SADSStruct((byte) j, (byte) (1 + j));
			// }
			// RegionSADSStruct rinfo = new RegionSADSStruct("RC" + i, ds_info);
			// sa.OD_GLIDE_DS(rinfo);
			// try
			// {
			// Thread.sleep(1000);
			// }
			// catch(Exception timeout)
			// {}
			// }
			// DetectorVolStruct[] det_vol1 = new DetectorVolStruct[2];
			// DetectorVolStruct[] det_vol2 = new DetectorVolStruct[2];
			// SiteVolStruct[] site_info = new SiteVolStruct[2];
			// det_vol1[0] = new DetectorVolStruct((byte) 12, 0);
			// det_vol1[1] = new DetectorVolStruct((byte) 13, 0);
			// site_info[0] = new SiteVolStruct(103019886, 100, det_vol1);
			// det_vol2[0] = new DetectorVolStruct((byte) 14, 0);
			// det_vol2[1] = new DetectorVolStruct((byte) 15, 0);
			// site_info[1] = new SiteVolStruct(103019887, 200, det_vol2);
			// sa.OD_GLIDE_DETECTOR_COUNT(System.currentTimeMillis(), 401, site_info);
			// DetectorCountStruct[] det_vol = new DetectorCountStruct[2];
			// SiteVolStruct[] site_info = new SiteVolStruct[2];
			// det_vol[0] = new DetectorCountStruct((byte)1, (byte)10);
			// det_vol[1] = new DetectorCountStruct((byte)2, (byte)8);
			// site_info[0]=new SiteVolStruct(103110542,100);
			// site_info[1]=new SiteVolStruct(103019887,200);
			// for (int i=0;i<200;i++)
			// {
			// sa.OD_GLIDE_DETECTOR_COUNT(System.currentTimeMillis(), 401, site_info,
			// det_vol);
			// }
			// GLIDE Technical Alarm
			// itransport.TSMFault_Detail d1=new itransport.TSMFault_Detail();
			// TSMFault_Detail[] d= {d1};
			// itransport.TSMFault fault=new itransport.TSMFault();
			// fault.detail=d;
			// Tech_Alarm_GLIDE al = new
			// Tech_Alarm_GLIDE("1",522,703033267,2,"",fault,(byte)0,"",0l,System.currentTimeMillis(),0l,(short)0,"",(byte)0,(short)0,"","");
			// sa.OD_GLIDE_Tech_Alarm(al);
			// Tech_Alarm_GLIDE al= new
			// Tech_Alarm_GLIDE("1",523,703033258,13,"",fault,(byte)0,"closed",0l,System.currentTimeMillis()-360000,0l,(short)0,"",(byte)0,(short)0,"","");
			// sa.OD_GLIDE_Tech_Alarm(al);
			// TSM fault
			// flashing yellow
			// itransport.TSMFault_Detail d1=new itransport.TSMFault_Detail("t","FY","e",0l,"w","f",0l,0l,"a",(byte)1);
			// TSMFault_Detail[] d = {d1};
			// itransport.TSMFault fault=new
			// itransport.TSMFault("a","f",(byte)0,(short)0,"t","r","r",0l,System.currentTimeMillis(),"s","s","u",(byte)0,d);
			// sa.OD_TSM_Fault(fault,523,703033267);
			// black out
			// itransport.TSMFault_Detail d1=new itransport.TSMFault_Detail("t","BO","e",0l,"w","f",0l,0l,"a",(byte)1);
			// TSMFault_Detail[] d = {d1};
			// itransport.TSMFault fault=new
			// itransport.TSMFault("a","f",(byte)0,(short)0,"t","r","r",0l,System.currentTimeMillis(),"s","s","u",(byte)0,d);
			// sa.OD_TSM_Fault(fault,522,703033267);
			// over
			// itransport.TSMFault_Detail d1=new itransport.TSMFault_Detail("t","FY","e",0l,"w","f",0l,0l,"a",(byte)1);
			// TSMFault_Detail[] d = {d1};
			// itransport.TSMFault fault=new
			// itransport.TSMFault("a","f",(byte)0,(short)0,"t","r","r",System.currentTimeMillis(),System.currentTimeMillis()-360000,"s","s","u",(byte)0,d);
			// sa.OD_TSM_Fault(fault,522,703033267);
			// false alarm
			// itransport.TSMFault_Detail d1=new itransport.TSMFault_Detail("t","FY","e",0l,"w","f",0l,0l,"a",(byte)1);
			// TSMFault_Detail[] d = {d1};
			// itransport.TSMFault fault=new
			// itransport.TSMFault("a","f",(byte)0,(short)0,"t","r","r",0l,System.currentTimeMillis()-3600000,"closed","s","u",(byte)0,d);
			// sa.OD_TSM_Fault(fault,522,703033267);

			// incident 1
			// congt_status=0 & end_time=0
			// carriage way
			// final structPartialIR ir = new structPartialIR(8, (byte) 0, (byte) 3, System.currentTimeMillis(), 0l, //
			// ID,zone_id,type,start_time,end_time
			// (byte) 1, "KPE", 5.28f, 5.28f, 108003019, 108003019,//
			// dir,road_name,up_point,dn_point,up_link_id,dn_link_id
			// 4.2, 4.2, 12.2, 12.2, // start_X_coor, start_Y_coor, end_X_coor, end_Y_coor
			// -1, -1, "", "", -1, -1, 0,//
			// up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte) 0, (byte) 0, "",// loc_type,loc_code,loc_detail
			// (byte) 0, "99999999944", (byte) 0, 0, 2.3f,//
			// verification_state,lane_blockage,source,cuase,distance_to_link_upnode;
			// false, System.currentTimeMillis(), System.currentTimeMillis(), 0.0f, // congt_status,
			// // congt_start_time,
			// // congt_end_time,
			// // congt_end_point;
			// 11.1, 11.1, 0l, (byte) 0, 0, 0, 0, (byte) 0, true, false, "<Te\"<s'ti&ng>", System
			// .currentTimeMillis(), 0l);
			// sa.OD_Partial_IR_New(ir);
			// sa.OD_Delete_IR(1);
			// exit
			// structPartialIR ir = new structPartialIR(2,(byte)0,(byte)0,System.currentTimeMillis(),0,
			// //ID,zone_id,type,start_time,end_time
			// (byte)2,"ECP",2.68f,2.68f,108003011,108003011,//dir,road_name,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2, //start_X_coor, start_Y_coor, end_X_coor, end_Y_coor
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_kpessimsave",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"Testing",System.currentTimeMillis(),System.currentTimeMillis());
			// sa.OD_Partial_IR_New(ir);
			// entrance
			// structPartialIR ir = new structPartialIR(7,(byte)0,(byte)0,System.currentTimeMillis(),0,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"KPE",3.14f,3.14f,108002955,108002955,//dir,road_name,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2, //start_X_coor, start_Y_coor, end_X_coor, end_Y_coor
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_kpenpiee_simsav",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);

			// sa.OD_Partial_IR_Finish(ir);
			// entrance
			// structPartialIR ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),0,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"KPE",18.83f,18.83f,107000058,0,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_piemtpleasant",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// //exit
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),0,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// structPartialIR ir = new structPartialIR(3,(byte)0,(byte)0,System.currentTimeMillis(),0,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)0,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"",System.currentTimeMillis(),System.currentTimeMillis());
			// sa.OD_Partial_IR_New(ir);
			// yellow box
			// structPartialIR ir = new structPartialIR(4,(byte)0,(byte)0,System.currentTimeMillis(),0,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"Testing",0l,System.currentTimeMillis());
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=0 & end_time<=curr_time
			// carriage way
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis()-36000000,System.currentTimeMillis()-100,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// ir = new
			// structPartialIR(1,(byte)0,(byte)1,System.currentTimeMillis()-36000000,System.currentTimeMillis()-100,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new
			// structPartialIR(1,(byte)0,(byte)4,System.currentTimeMillis()-36000000,System.currentTimeMillis()-100,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis()-36000000,System.currentTimeMillis()-100,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis()-36000000,System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=0 & end_time>curr_time
			// carriage way
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// ir = new structPartialIR(1,(byte)0,(byte)4,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new structPartialIR(1,(byte)0,(byte)1,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// false,0l,0l,0.0f, //congt_status, congt_start_time, congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=1 & end_time=0 & congt_time=0
			// //carriage way
			// structPartialIR ir = new structPartialIR(11,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// structPartialIR ir = new structPartialIR(12,(byte)0,(byte)4,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"Testing");
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new structPartialIR(13,(byte)0,(byte)1,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// structPartialIR ir = new structPartialIR(4,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,0.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new structPartialIR(5,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,0.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"Testing");
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=1 & end_time=0 & congt_time>0
			// //carriage way
			// structPartialIR ir = new structPartialIR(25,(byte)0,(byte)1,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f, //verification state,lane blockage,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"Testing");
			// log.info("congestion end time:"+new java.util.Date(ir.congt_end_date).toString());
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// structPartialIR ir = new structPartialIR(24,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new structPartialIR(23,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// structPartialIR ir = new structPartialIR(22,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),0.0f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"Testing");
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new structPartialIR(21,(byte)0,(byte)1,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),0.0f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false,"");
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=1 & end_time<=curr_time & congt_time=0
			// //carriage way
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"KPE",5.7f,5.7f,103103287,103103287,//dir,road name,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"ECP","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ecpwkpes",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,0.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,0.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=1 & end_time>curr_time & congt_time=0
			// //carriage way
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+36000000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// ir = new
			// structPartialIR(1,(byte)0,(byte)1,System.currentTimeMillis(),System.currentTimeMillis()+36000000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+36000000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,2.3f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+36000000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,0.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new
			// structPartialIR(1,(byte)0,(byte)1,System.currentTimeMillis(),System.currentTimeMillis()+36000000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),0l,0.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// //congt_status=1 & end_time<=curr_time & congt_time>0
			// //carriage way
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),0.0f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),0.0f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// congt_status=1 & end_time>curr_time & congt_time>0
			// carriage way
			// structPartialIR ir = new
			// structPartialIR(1,(byte)0,(byte)1,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //entrance
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)2,"ccent_ctenamk5",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //exit
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"CTE",5.7f,5.7f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),2.3f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //road link
			// ir = new structPartialIR(1,(byte)0,(byte)1,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032634,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","TANGLIN ROAD/SETON WALK/TANGLIN ROAD/TOMLINSON ROAD",401,402,30,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)0,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),0.0f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// //yellow box
			// ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis()+3600000,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"Orchard",0.0f,0.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// 703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)2,(byte)1,"ccexi_ctesoutram",//loc_type,loc_code,loc_detail
			// (byte)1,"99999999944",(byte)0,0,2.3f,
			// true,System.currentTimeMillis(),System.currentTimeMillis(),0.0f, //congt_status, congt_start_time,
			// congt_end_time, congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

			// log.info("BBBB");
			// incident 2
			// structPartialIR ir = new structPartialIR(2,(byte)0,(byte)3,System.currentTimeMillis(),0,(byte)2,
			// "PIE",22.3f,19.5f,103103402,103116231,(double)23.5,(double)12.2,(double)12.2,(double)12.2,0,0,"","",0,0,0,(byte)0,
			// (byte)0,"",(byte)1,"99999999944",(byte)0,0,2.3f,true,System.currentTimeMillis(),0l,23.7f,(double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// incident 3
			// structPartialIR ir = new structPartialIR(3,(byte)0,(byte)1,System.currentTimeMillis(),0l,(byte)0,
			// "Tanglin Road",0.0f,0.0f,123456789,123456789,(double)0.0,(double)0.0,(double)0.0,(double)0.0,703032554,703032554,"GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD","GRANGE ROAD/TANGLIN ROAD/TANGLIN ROAD/TANGLIN ROAD",401,401,100,
			// (byte)2,(byte)1,"",(byte)1,"99999999944",(byte)0,0,11.2f,false,0l,0l,0.0f,0.0,0.0,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// incident 4, end date in future
			// Calendar cal = Calendar.getInstance();
			// cal.add(Calendar.DAY_OF_MONTH,1);
			// structPartialIR ir = new
			// structPartialIR(8,(byte)0,(byte)0,System.currentTimeMillis(),cal.getTime().getTime(),(byte)1,
			// "ECP",5.7f,5.7f,103103287,103103287,(double)4.2,(double)4.2,(double)12.2,(double)12.2,-1,-1,"","",-1,-1,0,(byte)0,
			// (byte)0,"",(byte)1,"99999999944",(byte)0,0,2.3f,false,0l,0l,0.0f,(double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// incident 5, over
			// structPartialIR ir = new
			// structPartialIR(8,(byte)0,(byte)0,System.currentTimeMillis()-360000,System.currentTimeMillis(),(byte)1,
			// "ECP",5.7f,5.7f,103103287,103103287,(double)4.2,(double)4.2,(double)12.2,(double)12.2,-1,-1,"","",-1,-1,0,(byte)0,
			// (byte)0,"",(byte)1,"99999999944",(byte)0,0,2.3f,false,0l,0l,0.0f,(double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// incident 6, exit
			// structPartialIR ir = new structPartialIR(2,(byte)0,(byte)3,System.currentTimeMillis(),0,(byte)1,
			// "CTE",6.45f,6.45f,103103402,103116231,(double)23.5,(double)12.2,(double)12.2,(double)12.2,0,0,"","",0,0,0,(byte)0,
			// (byte)1,"ccexi_ctenmoulmein",(byte)1,"99999999944",(byte)0,0,2.3f,true,System.currentTimeMillis(),0l,5.2f,(double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// structPartialIR ir = new
			// structPartialIR(8,(byte)0,(byte)0,System.currentTimeMillis(),System.currentTimeMillis(),(byte)1,
			// "ECP",5.7f,5.7f,103103287,103103287,(double)4.2,(double)4.2,(double)12.2,(double)12.2,-1,-1,"","",-1,-1,0,(byte)0,
			// (byte)0,"",(byte)1,"99999999944",(byte)0,0,2.3f,false,0l,0l,0.0f,(double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);
			// activated IP
			// structIPCmd[] cmd_list = new structIPCmd[1];
			// cmd_list[0] = new
			// structIPCmd(1,"sys_id","eqt_ctrl_type","eqt_site_id","cmd_parameter_list","eat_ope_status","eqt_tagging_status","cmd_status",0);
			// sa.OD_Activated_IP(5,1,System.currentTimeMillis(),cmd_list);
			// RIMS road openging
			// structincident[] inc_list = new structincident[1];
			// inc_list[0] = new
			// structincident("1","Road Work",20031008,0,20050101,0,"test","1","Jurong",0,0,0,0,"","","","","test",0,"testing");
			// sa.OD_RIMS_RO(inc_list);
			// OD_RIMS_Map_Ready
			// structPoint[] points = new structPoint[1];
			// points[0] = new structPoint(1.1,2.2);
			// String[] layerNames = new String[1];
			// layerNames[0] = "test";
			// sa.OD_RIMS_Map_Ready(points,layerNames,"25/09/2003");
			// ad hoc request ack
			// sa.OD_RIMS_Map_Upload_Adhoc_Req_Ack((byte)0);
			// log.info("OIE client finished");
			// socket ad hoc req ack
			// sa.OD_RIMS_Map_Upload_Adhoc_Req_Ack(1);
			// socket map ready
			// structPoint[] points = new structPoint[1];
			// String[] layer_name = new String[1];
			// points[0] = new structPoint(111.222,333.444);
			// layer_name[0] = "testing";
			// sa.OD_RIMS_Map_Ready(points,layer_name,"09/10/2003");
			// system status
			// sa.OD_SystemStatus("KPE",false);
			// sa.OD_SystemStatus("EM",false);
			// request IP
			// sa.OD_Need_IP(false);
			// sa.OD_Need_IP(true);
			// this incident dont need IP
			// structPartialIR ir = new structPartialIR(1,(byte)0,(byte)0,System.currentTimeMillis(),0,(byte)1,
			// "CTE",5.7f,5.7f,103103287,103103287,(double)4.2,(double)4.2,(double)12.2,(double)12.2,-1,-1,"","",-1,-1,0,(byte)0,
			// (byte)0,"",(byte)1,"99999999944",(byte)0,0,2.3f,false,0l,0l,0.0f,(double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,false,false);
			// sa.OD_Partial_IR_New(ir);
			// test for TEM
			// structPartialIR ir = new structPartialIR(11,(byte)0,(byte)0,System.currentTimeMillis(),0l,
			// //ID,zone_id,type,start_time,end_time
			// (byte)1,"KPE",2.0f,2.0f,103103287,103103287,//dir,up_point,dn_point,up_link_id,dn_link_id
			// (double)4.2,(double)4.2,(double)12.2,(double)12.2,
			// -1,-1,"","",-1,-1,0,//up_node_id,dn_node_id,up_node_desc,dn_node_desc,up_site_id,dn_site_id,dist_to_upnode
			// (byte)0,(byte)0,"",//loc_type,loc_code,loc_detail
			// (byte)1,"19999992111",(byte)0,-1,0.0f,
			// true,System.currentTimeMillis(),0l,1.0f, //congt_status, congt_start_time, congt_end_time,
			// congt_end_point;
			// (double)11.1,(double)11.1,0l,(byte)0,0,0,0,(byte)0,true,false);
			// sa.OD_Partial_IR_New(ir);

		} catch (final Exception e) {
			log.error(e);
		}
	}
}