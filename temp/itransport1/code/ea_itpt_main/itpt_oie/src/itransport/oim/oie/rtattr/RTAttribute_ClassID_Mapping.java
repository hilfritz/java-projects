package itransport.oim.oie.rtattr;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class RTAttribute_ClassID_Mapping {
	private static Map<String, Integer> _map;

	static {
		_map = new HashMap<String, Integer>();
		_map.put("com", new Integer(0));
		_map.put("fls", new Integer(1));
		_map.put("mat", new Integer(1));
		_map.put("mac", new Integer(2));
		_map.put("tac", new Integer(2));
		_map.put("hor", new Integer(2));
		_map.put("ims", new Integer(2));
		_map.put("efw", new Integer(2));

		_map.put("vtr", new Integer(3)); // gisdbo.GIS_FELS_TRAFFIC_ATTR
		_map.put("det", new Integer(4)); // gisdbo.GIS_FELS_TRAFFIC_ATTR
		_map.put("wcs", new Integer(5)); // gisdbo.GIS_FELS_TRAFFIC_ATTR

		_map.put("mon", new Integer(6)); // gisdbo.GIS_MON_ATTR
		_map.put("air", new Integer(7)); // gisdbo.GIS_PMCS_AIRCON_FAN
		_map.put("rtp", new Integer(8)); // gisdbo.GIS_PMCS_AIRCON_TEMP

		_map.put("tmp", new Integer(9)); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
		_map.put("dwp", new Integer(10)); // gisdbo.GIS_PMCS_DRAINAGE_PUMP
		_map.put("clp", new Integer(11)); // gisdbo.GIS_PMCS_DRAINAGE_PUMP

		_map.put("tms", new Integer(12)); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
		_map.put("dws", new Integer(13)); // gisdbo.GIS_PMCS_DRAINAGE_SUMP
		_map.put("cls", new Integer(14)); // gisdbo.GIS_PMCS_DRAINAGE_SUMP

		_map.put("fir", new Integer(15)); // gisdbo.GIS_PMCS_FIRE_AREA
		_map.put("vdo", new Integer(16)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
		_map.put("pdo", new Integer(17)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
		_map.put("bre", new Integer(18)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE
		_map.put("sta", new Integer(19)); // gisdbo.GIS_PMCS_FIRE_DOOR_STAIRCASE

		_map.put("pfa", new Integer(20)); // gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN
		_map.put("nfa", new Integer(21)); // gisdbo.GIS_PMCS_FIRE_STAIRCASE_FAN

		_map.put("pho", new Integer(22)); // gisdbo.GIS_PMCS_LIGHTING_CONTROL
		_map.put("lln", new Integer(23)); // gisdbo.GIS_PMCS_LIGHTING_LINEBAR
		_map.put("lls", new Integer(24)); // gisdbo.GIS_PMCS_LIGHTING_LINEBAR

		_map.put("lsw", new Integer(25)); // gisdbo.GIS_PMCS_LIGHTING_LINEDIMLVL
		_map.put("lpa", new Integer(26)); // gisdbo.GIS_PMCS_LIGHTING_PANEL
		_map.put("bsw", new Integer(27)); // gisdbo.GIS_PMCS_LIGHTING_SWITCHING
		_map.put("blg", new Integer(28)); // gisdbo.GIS_PMCS_LIGHTING_SWITCHUNIT

		_map.put("hiv", new Integer(29)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hic", new Integer(30)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ann", new Integer(31)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("hip", new Integer(32)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hvo", new Integer(33)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hio", new Integer(34)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hvf", new Integer(35)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("lmi", new Integer(36)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("hvb", new Integer(37)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("bcp", new Integer(38)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("hvm", new Integer(39)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hvp", new Integer(40)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("lmo", new Integer(41)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("uvr", new Integer(42)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("dcp", new Integer(43)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("upv", new Integer(44)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("epu", new Integer(45)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("gen", new Integer(46)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("ats", new Integer(47)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("mts", new Integer(48)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("unb", new Integer(49)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("umb", new Integer(50)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("epo", new Integer(51)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ups", new Integer(52)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ane", new Integer(53)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY

		_map.put("cot", new Integer(54)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
		_map.put("coe", new Integer(55)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY
		_map.put("vis", new Integer(56)); // gisdbo.GIS_PMCS_VENT_AIRQUALITY

		_map.put("jfa", new Integer(57)); // gisdbo.GIS_PMCS_VENT_FAN
		_map.put("fpe", new Integer(58)); // gisdbo.GIS_PMCS_VENT_FANPANELEMGCY
		_map.put("fpp", new Integer(59)); // gisdbo.GIS_PMCS_VENT_FANPANELPOWER
		_map.put("tsf", new Integer(60)); // gisdbo.GIS_PMCS_VENT_SECTION//LEVEL
		_map.put("tbf", new Integer(61)); // gisdbo.GIS_PMCS_VENT_LEVEL

		_map.put("ptz", new Integer(62)); // gisdbo.GIS_PTZ_ATTR
		_map.put("sos", new Integer(63)); // gisdbo.GIS_SOS_ATTR
		_map.put("lus", new Integer(64)); // gisdbo.GIS_TUN_LUS_ATTR
		_map.put("vms", new Integer(65)); // gisdbo.GIS_VMS_ATTR (also called TID)

		_map.put("asi", new Integer(66)); // gisdbo.GIS_VMS_ATTR (also called TSD)
		_map.put("ted", new Integer(67)); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
		_map.put("tmd", new Integer(68)); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
		_map.put("ttd", new Integer(69)); // gisdbo.GIS_VMS_ATTR,gisdbo.GIS_TUN_VMS_ATTR
		_map.put("stg", new Integer(70)); // dbo.strategy_class_attr, added by
											// Chen Gang, Sep.13, 2003

		_map.put("app", new Integer(71));
		_map.put("web", new Integer(72)); // version 6.14 //gisdbo.GIS_PTZ_ATTR

		// TT172
		_map.put("cup", new Integer(73)); // gisdbo.GIS_NMS_EQUIP
		_map.put("lsc", new Integer(74)); // gisdbo.GIS_NMS_EQUIP
		_map.put("pav", new Integer(75)); // gisdbo.GIS_NMS_EQUIP
		_map.put("pet", new Integer(76)); // gisdbo.GIS_NMS_EQUIP
		_map.put("la2", new Integer(77)); // gisdbo.GIS_NMS_EQUIP
		_map.put("la3", new Integer(78)); // gisdbo.GIS_NMS_EQUIP
		_map.put("nav", new Integer(79)); // gisdbo.GIS_NMS_EQUIP
		_map.put("nes", new Integer(80)); // gisdbo.GIS_NMS_EQUIP
		_map.put("new", new Integer(81)); // gisdbo.GIS_NMS_EQUIP
		_map.put("nws", new Integer(82)); // gisdbo.GIS_NMS_EQUIP
		_map.put("gsm", new Integer(83)); // gisdbo.GIS_PMCS_DRAINAGE_GSM
		_map.put("fct", new Integer(84)); // gisdbo.GIS_PMCS_FCT
		_map.put("pcc", new Integer(85)); // gisdbo.GIS_PMCS_PCC
		_map.put("map", new Integer(86)); // gisdbo.GIS_PMCS_FIRE_PANEL
		_map.put("sap", new Integer(87)); // gisdbo.GIS_PMCS_FIRE_PANEL
		_map.put("epi", new Integer(88)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("ilf", new Integer(89)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("tio", new Integer(90)); // gisdbo.GIS_PMCS_TIO
		_map.put("esp", new Integer(91)); // gisdbo.GIS_SOS_ATTR
		_map.put("pew", new Integer(92)); // gisdbo.GIS_NMS_EQUIP
		_map.put("pnw", new Integer(93)); // gisdbo.GIS_NMS_EQUIP
		_map.put("bio", new Integer(94)); // gisdbo.GIS_NMS_EQUIP
		_map.put("nio", new Integer(95)); // gisdbo.GIS_NMS_EQUIP
		_map.put("cas", new Integer(96)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("nma", new Integer(97)); // gisdbo.GIS_NMS_EQUIP
		_map.put("nmn", new Integer(98)); // gisdbo.GIS_NMS_EQUIP

		_map.put("ltc", new Integer(99)); // gisdbo.GIS_LUS_CTRL
		_map.put("llk", new Integer(100)); // gisdbo.GIS_LUS_LINK

		_map.put("hbb", new Integer(101)); // gisdbo.GIS_PMCS_POWER_EQUIP

		_map.put("itm", new Integer(102));

		// TT187
		_map.put("dtt", new Integer(103)); // gisdbo.GIS_FELS_TRAFFIC_ATTR
		_map.put("psc", new Integer(104)); // gisdbo.GIS_PTZ_ATTR
		_map.put("wec", new Integer(105)); // gisdbo.GIS_PTZ_ATTR
		_map.put("tip", new Integer(106)); // gisdbo.GIS_VMS_ATTR
		_map.put("tep", new Integer(107)); // gisdbo.GIS_VMS_ATTR
		_map.put("ttp", new Integer(108)); // gisdbo.GIS_VMS_ATTR
		_map.put("tsp", new Integer(109)); // gisdbo.GIS_VMS_ATTR
		_map.put("tic", new Integer(110)); // gisdbo.GIS_VMS_ATTR
		_map.put("ces", new Integer(111)); // gisdbo.GIS_FELS_185_EQT
		_map.put("mes", new Integer(112)); // gisdbo.GIS_FELS_185_EQT
		_map.put("dbs", new Integer(113)); // gisdbo.GIS_FELS_185_EQT
		_map.put("cmh", new Integer(114)); // gisdbo.GIS_FELS_185_EQT
		_map.put("dci", new Integer(115)); // gisdbo.GIS_FELS_185_EQT
		_map.put("sci", new Integer(116)); // gisdbo.GIS_FELS_185_EQT
		_map.put("tci", new Integer(117)); // gisdbo.GIS_FELS_185_EQT
		_map.put("wci", new Integer(118)); // gisdbo.GIS_FELS_185_EQT
		_map.put("eci", new Integer(119)); // gisdbo.GIS_FELS_185_EQT
		_map.put("up2", new Integer(120)); // gisdbo.GIS_FELS_185_EQT
		_map.put("sym", new Integer(121)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("nsm", new Integer(122)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("ras", new Integer(123)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("udi", new Integer(124)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("deu", new Integer(125)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("tsc", new Integer(126)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("thc", new Integer(127)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("pvm", new Integer(128)); // gisdbo.GIS_SCSS_WCSS_EQT
		_map.put("frr", new Integer(129)); // gisdbo.GIS_CTE_TUN_FO_EQT
		_map.put("frs", new Integer(130)); // gisdbo.GIS_CTE_TUN_FO_EQT
		_map.put("fou", new Integer(131)); // gisdbo.GIS_CTE_TUN_FO_EQT
		_map.put("tsw", new Integer(132)); // gisdbo.GIS_CTE_TUN_FO_EQT

		_map.put("mtt", new Integer(133)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("att", new Integer(134)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hbc", new Integer(135)); // gisdbo.GIS_PMCS_POWER_EQUIP
		_map.put("hbd", new Integer(136)); // gisdbo.GIS_PMCS_POWER_EQUIP

	}

	public static Integer getClassNumber(String class_id) {
		return _map.get(class_id);
	}

}
