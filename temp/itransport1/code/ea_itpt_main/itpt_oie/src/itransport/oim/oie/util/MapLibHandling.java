package itransport.oim.oie.util;

import org.apache.log4j.Logger;

import itransport.EWayConfigStruct;
import itransport.EmasEqtLinkMappingStruct;
import itransport.GlideSaDetMappingStruct;
import itransport.GlideSiteStruct;
import itransport.RegionStruct;
import itransport.ZoneStruct;
import itransport.oim.oie.db.ope.DB_Equipment;

/**
 * <p>
 * Title: MapLibhandling
 * </p>
 * <p>
 * Description: handles all requests for Map related
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class MapLibHandling {
	private static Logger log = Logger.getLogger(MapLibHandling.class);

	/**
	 * Obtains the zone based on node ID
	 * 
	 * @param nodeID Node ID
	 * @return Zone ID. -1 on error
	 */
	public static int getZoneFromNode(int nodeID) {
		log.debug("MapLibHandling.getZoneFromNode() START");
		int returnVal = -1;
		try {
			returnVal = DB_Equipment.getZoneFromNode(nodeID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getZoneFromNode() END");
		return returnVal;
	} // end getZoneFromNode()

	/**
	 * Obtains the zone of the Equipment
	 * 
	 * @param equipID Equipment ID
	 * @return Zone ID. -1 on error
	 */
	public static int getZoneFromEquip(String equipID) {
		log.debug("MapLibHandling.getZoneFromEquip() START");
		int returnVal = -1;
		try {
			returnVal = DB_Equipment.getZoneFromEquip(equipID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getZoneFromEquip() END");
		return returnVal;
	} // end getZoneFromEquip

	/**
	 * Gets the zone configurations
	 * 
	 * @return Array of ZoneStruct.
	 */
	public static ZoneStruct[] getConfigZone() {
		log.debug("MapLibHandling.getConfigZone() START");
		ZoneStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getConfigZone();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigZone() END");
		return returnStruct;
	} // end getConfigZone()

	/**
	 * Gets SA Det mapping
	 * 
	 * @return Array of GlideSaDetMappingStruct
	 */
	public static GlideSaDetMappingStruct[] getConfigSaDetmapping() {
		log.debug("MapLibHandling.getConfigSaDetmapping() START");
		GlideSaDetMappingStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getConfigSaDetMapping();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigSaDetmapping() END");
		return returnStruct;
	} // end getConfigSaDetmapping()

	/**
	 * Gets the Det Link mapping based on siteID and detID
	 * 
	 * @param siteID Site ID
	 * @param detID  DET ID
	 * @return Link ID
	 */
	public static int getConfigGlideDetLinkMapping(int siteID, short detID) {
		log.debug("MapLibHandling.getConfigGlideDetLinkMapping() START");
		int returnVal = -1;
		try {
			returnVal = DB_Equipment.getConfigGlideDetLinkMapping(siteID, detID);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigGlideDetLinkMapping() END");
		return returnVal;
	} // end getConfigGlideDetLinkMapping

	/**
	 * Gets EMAS Eqt mapping
	 * 
	 * @return Array of EmasEqtLinkMappingStruct
	 */
	public static EmasEqtLinkMappingStruct[] getConfigEMASEqtMapping() {
		log.debug("MapLibHandling.getConfigEMASEqtMapping() START");
		EmasEqtLinkMappingStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getConfigEMASEqtMap();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigEMASEqtMapping() END");
		return returnStruct;
	} // end getConfigEMASEqtMapping()

	/**
	 * Gets All Glide site onfigurations
	 * 
	 * @return Array of GlideSiteStruct
	 */
	public static GlideSiteStruct[] getConfigGlideSite() {
		log.debug("MapLibHandling.getConfigGlideSite() START");
		GlideSiteStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getConfigGlideSite();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigGlideSite() END");
		return returnStruct;
	} // end getConfigGlideSite()

	/**
	 * Get All Glide Region
	 * 
	 * @return Array of RegionStruct
	 */
	public static RegionStruct[] getConfigGlideRegion() {
		log.debug("MapLibHandling.getConfigGlideRegion() START");
		RegionStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getConfigGlideRegion();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigGlideRegion() END");
		return returnStruct;
	} // end getConfigGlideRegion()

	/**
	 * Get all expressway configurations
	 * 
	 * @return Array of EWayConfigStruct
	 */
	public static EWayConfigStruct[] getConfigEway() {
		log.debug("MapLibHandling.getConfigEway() START");
		EWayConfigStruct[] returnStruct = null;
		try {
			returnStruct = DB_Equipment.getConfigEway();
		} catch (Exception e) {
			ErrorHandling.DBError(e);
		}
		log.debug("MapLibHandling.getConfigEway() END");
		return returnStruct;
	} // end getConfigEway()

	public MapLibHandling() {
	}

}