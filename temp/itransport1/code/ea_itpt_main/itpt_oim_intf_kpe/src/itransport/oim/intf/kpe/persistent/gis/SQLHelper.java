package itransport.oim.intf.kpe.persistent.gis;

import itransport.oim.intf.kpe.util.Constant;
/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 *
 * Modified by Yang xiaobo
 * November - December 2005
 */

class SQLHelper {
  private final static String GRAPHIC_CODE = "GRAPHIC_CODE";
  private final static String MESSAGE_CODE = "MSG";
  final static String LUS_MESSAGE = "UPDATE GISDBO.GIS_KPE_LUS SET ";

  final static String TID_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_TID SET ";
  final static String TUN_TID_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_TID SET ";

  final static String AVMS_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_AVMS SET ";
  final static String TUN_AVMS_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_AVMS SET ";

  final static String EVMS_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_EVMS SET ";
  final static String TUN_EVMS_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_EVMS SET ";

  final static String TVMS_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_TVMS SET ";
  final static String TUN_TVMS_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_TVMS SET ";

  final static String TLED_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_TLED SET ";
  final static String TUN_TLED_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_TLED SET ";  //new

  final static String VSL_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_VSL SET ";
  final static String TUN_VSL_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_VSL SET ";  //new

  final static String BARRIER_MESSGE = "UPDATE GISDBO.GIS_KPE_OPEN_BARRIER SET ";
  final static String TUN_BARRIER_MESSGE = "UPDATE GISDBO.GIS_KPE_TUN_BARRIER SET "; //new

  final static String CCTC_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_CCTC SET ";
  final static String TUN_CCTC_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_CCTC SET "; //new

  final static String SQL_SURFIX = " WHERE EQT_ID = ?";
  final static String STATUS_SQL_SURFIX = " STATUS = ? WHERE EQT_ID = ?";

  final static String LUS_UPDATE_DISPLAY = LUS_MESSAGE + " GRAPHIC_CODE = ? WHERE EQT_ID = ?";
  final static String LUS_UPDATE_STATUS = LUS_MESSAGE + " STATUS = ? WHERE EQT_ID = ?";

  final static String TFS_MESSAGE = "UPDATE GISDBO.GIS_KPE_OPEN_TFS SET ";
  final static String TUN_TFS_MESSAGE = "UPDATE GISDBO.GIS_KPE_TUN_TFS SET ";

  final static String TFS_UPDATE_DISPLAY = "UPDATE GISDBO.GIS_KPE_OPEN_TFS SET GRAPHIC_CODE = ? WHERE EQT_ID = ? ";
  final static String TUN_TFS_UPDATE_DISPLAY = "UPDATE GISDBO.GIS_KPE_TUN_TFS SET GRAPHIC_CODE = ? WHERE EQT_ID = ?";   //new

  final static String TLED_UPDATE_DISPLAY = "UPDATE GISDBO.GIS_KPE_OPEN_TLED SET EQT_ON =? WHERE EQT_ID = ? ";
  final static String TUN_TLED_UPDATE_DISPLAY = "UPDATE GISDBO.GIS_KPE_TUN_TLED SET EQT_ON =? WHERE EQT_ID = ? ";

  final static String UPDATE_IMAGE_STATUS = "UPDATE GISDBO.GIS_MCE_TDS_DATA SET STATUS = ? WHERE EQT_ID = ? ";


  private SQLHelper() {
  }

  static String getLUSUpdateDisplaySQL(){ return LUS_UPDATE_DISPLAY; }
  static String getLUSUpdateStatusSQL(){ return LUS_UPDATE_STATUS; }

  static String getTFSUpdateDisplaySQL(){ return TFS_UPDATE_DISPLAY; }
  static String getTFSTUNUpdateDisplaySQL(){return TUN_TFS_UPDATE_DISPLAY;}

    static String getTFSUpdateStatusSQL(){
       return TFS_MESSAGE + STATUS_SQL_SURFIX;
     }

    static String getTFSTUNUpdateStatusSQL(){
     return TUN_TFS_MESSAGE + STATUS_SQL_SURFIX;
    }

  static String getTIDUpdateDisplaySQL(int bitmap, int text){
    return TID_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }

  static String getTIDUpdateStatusSQL(){
    return TID_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getTIDTUNUpdateDisplaySQL(int bitmap, int text){
    return TUN_TID_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }

  static String getTIDTUNUpdateStatusSQL(){
    return TUN_TID_MESSAGE + STATUS_SQL_SURFIX;
  }

  /*static String getAVMSUpdateDisplaySQL(int bitmap, int text){
    return AVMS_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }*/
  static String getAVMSUpdateDisplaySQL(int text){
    return AVMS_MESSAGE + getMessage(text) + SQL_SURFIX;
  }

  static String getAVMSUpdateStatusSQL(){
    return AVMS_MESSAGE + STATUS_SQL_SURFIX;
  }

  /*static String getAVMSTUNUpdateDisplaySQL(int bitmap, int text){
    return TUN_AVMS_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }*/

  static String getAVMSTUNUpdateDisplaySQL(int text){
    return TUN_AVMS_MESSAGE + getMessage(text) + SQL_SURFIX;
  }

  static String getAVMSTUNUpdateStatusSQL(){
    return TUN_AVMS_MESSAGE + STATUS_SQL_SURFIX;
  }

  /*static String getEVMSUpateDisplaySQL(int bitmap, int text){
    return EVMS_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }*/
  static String getEVMSUpateDisplaySQL(int text){
    return EVMS_MESSAGE + getMessage(text) + SQL_SURFIX;
  }

  static String getEVMSUpdateStatusSQL(){
    return EVMS_MESSAGE + STATUS_SQL_SURFIX;
  }

  /*static String getEVMSTUNUpdateDisplaySQL(int bitmap, int text){
    return TUN_EVMS_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }*/

  static String getEVMSTUNUpdateDisplaySQL(int text){
    return TUN_EVMS_MESSAGE + getMessage(text) + SQL_SURFIX;
  }

  static String getEVMSTUNUpdateStatusSQL(){
    return TUN_EVMS_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getTVMSUpdateDisplaySQL(int bitmap, int text){
    return TVMS_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }

  static String getTVMSUpdateStatusSQL(){
    return TVMS_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getTVMSTUNUpdateDisplaySQL(int bitmap, int text){
    return TUN_TVMS_MESSAGE + getMixedGraphicMessage(bitmap, text) + SQL_SURFIX;
  }

  static String getTVMSTUNUpdateStatusSQL(){
    return TUN_TVMS_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getTLEDUpdateStatusSQL(){
    return TLED_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getTLEDTUNUpdateStatusSQL(){
    return TUN_TLED_MESSAGE + STATUS_SQL_SURFIX;
  }


  static String getTLEDUpdateDisplaySQL(int bitmap){
    return TLED_UPDATE_DISPLAY ;
  }


  static String getTLEDTUNUpdateDisplaySQL(int bitmap){
   return TUN_TLED_UPDATE_DISPLAY;
 }

  static String getVSLUpdateDisplaySQL(int bitmap){
    return VSL_MESSAGE + getGraphic(bitmap) + SQL_SURFIX;
  }

  static String getVSLUpdateStatusSQL(){
    return VSL_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getVSLTUNUpdateDisplaySQL(int bitmap){
   return TUN_VSL_MESSAGE + getGraphic(bitmap) + SQL_SURFIX;
 }

 static String getVSLTUNUpdateStatusSQL(){
   return TUN_VSL_MESSAGE + STATUS_SQL_SURFIX;
 }

  static String getBarrierUpdateStatusSQL(){
    return BARRIER_MESSGE + STATUS_SQL_SURFIX;
  }

  static String getBarrierTUNUpdateStatusSQL(){
   return TUN_BARRIER_MESSGE + STATUS_SQL_SURFIX;
 }

  static String getCCTCUpdateStatusSQL(){
    return CCTC_MESSAGE + STATUS_SQL_SURFIX;
  }

  static String getCCTCTUNUpdateStatusSQL(){
      return TUN_CCTC_MESSAGE + STATUS_SQL_SURFIX;
    }
  
  static String getImageUpdateStatusSQL(){
	   return UPDATE_IMAGE_STATUS;
	 }

  static String getGraphic(int bitmap){
    String temp = "";

    if(bitmap > Constant.GraphicMaxPages) bitmap= Constant.GraphicMaxPages;

    for(int i = 0; i < bitmap; i ++){
      if(i == (bitmap - 1))
        temp += GRAPHIC_CODE + (i + 1) + "=? ";
      else
        temp += GRAPHIC_CODE + (i + 1) + " =?, ";
    }

    if (bitmap < Constant.GraphicMaxPages) temp = temp + ", " ;
    ///// In I-Transport 39 means Blank,But default can be 0 for GIS display..........Yang xiaobo Feb 2006
    for(int j = bitmap; j < Constant.GraphicMaxPages; j ++){
      if(j == (Constant.GraphicMaxPages - 1))
       temp += GRAPHIC_CODE + (j + 1) + " =0 ";
      else
       temp += GRAPHIC_CODE + (j + 1) + " =0, ";

    }

    return temp;
  }

  static String getMessage(int text){
    String temp = "";
    if (text > Constant.TextMaxPages)  text=Constant.TextMaxPages;

    for(int i = 0; i < text; i ++){
      if(i >= 9 && i < (text - 1))
        temp += MESSAGE_CODE + (i + 1) + "=?, ";

      if(i >= 9 && i ==(text - 1))
        temp += MESSAGE_CODE + (i + 1) + "=? ";

      if(i < 9 && i  < (text - 1))
        temp += MESSAGE_CODE + "0" + (i + 1) + "=?, ";

      if(i < 9 && i ==(text - 1))
        temp += MESSAGE_CODE + "0" + (i + 1) + "=? ";
    }


    if (text < Constant.TextMaxPages) temp=temp + ", " ;
    ///////////////////////////////////////////
    for(int j = text; j <= Constant.TextMaxPages; j ++){

      if(j >= 9 && j < (Constant.TextMaxPages - 1))
        temp += MESSAGE_CODE + (j + 1) + "=' ', ";

      if(j >= 9 && j ==(Constant.TextMaxPages - 1))
        temp += MESSAGE_CODE + (j + 1) + "=' ' ";

      if(j < 9 && j  < (Constant.TextMaxPages - 1))
        temp += MESSAGE_CODE + "0" + (j + 1) + "=' ', ";

      if(j < 9 && j ==(Constant.TextMaxPages - 1))
        temp += MESSAGE_CODE + "0" + (j + 1) + "=' ' ";
    }
   ////////////////////////////////////////////////////////

    return temp;
  }

  static String getMixedGraphicMessage(int bitmap, int text){
    if(bitmap <= 0)
      return getMessage(text);

    StringBuffer buffer = new StringBuffer(getGraphic(bitmap));
    buffer.append(", ");
    buffer.append(getMessage(text));
    return buffer.toString();
  }

  static String[] getESignBoardUpdateDisplaySQL(int bitmap, int text, int which){
    String[] result = null;
    switch (which) {
      case Constant.KPE_AVMS:
        result = new String[2];
        //result[0] = getAVMSUpdateDisplaySQL(bitmap, text);
        //result[1] = getAVMSTUNUpdateDisplaySQL(bitmap, text);
        result[0] = getAVMSUpdateDisplaySQL(text);
        result[1] = getAVMSTUNUpdateDisplaySQL(text);
        return result;
      case Constant.KPE_EVMS:
        result = new String[2];
        //result[0] = getEVMSUpateDisplaySQL(bitmap, text);
        //result[1] = getEVMSTUNUpdateDisplaySQL(bitmap, text);
        result[0] = getEVMSUpateDisplaySQL(text);
        result[1] = getEVMSTUNUpdateDisplaySQL(text);
        return result;
      case Constant.KPE_LUS:
      case Constant.MCE_LUSA:
      case Constant.MCE_LUSM:
        result = new String[1];
        result[0] = getLUSUpdateDisplaySQL();
        return result;
      case Constant.KPE_TFS:
      case Constant.MCE_TFSM:
        result = new String[2];
        result[0] = getTFSUpdateDisplaySQL();
        result[1] = getTFSTUNUpdateDisplaySQL();
        return result;
      case Constant.KPE_TID:
        result = new String[2];
        result[0] = getTIDUpdateDisplaySQL(bitmap, text);
        result[1] = getTIDTUNUpdateDisplaySQL(bitmap, text);
        return result;
      case Constant.KPE_TVMS:
        result = new String[2];
        result[0] = getTVMSUpdateDisplaySQL(bitmap, text);
        result[1] = getTVMSTUNUpdateDisplaySQL(bitmap, text);
        return result;
      case Constant.KPE_VSL:
      case Constant.MCE_VSLM:
      case Constant.MCE_VSLR:
        result = new String[2];
        result[0] = getVSLUpdateDisplaySQL(bitmap);
        result[1] = getVSLTUNUpdateDisplaySQL(bitmap);
        return result;
      // TLED shall update the special column for Equipment turn on/off.
      case Constant.KPE_TLED:
      case Constant.KPE_TCLS:
      case Constant.MCE_TCLM:
        result = new String[2];
        result[0] = getTLEDUpdateDisplaySQL(bitmap);
        result[1] = getTLEDTUNUpdateDisplaySQL(bitmap);
     return result;

      default:
        return null;
    }
  }

  static String[] getESignBoardUpdateStatusSQL(int which){
    String[] result = null;
    switch(which){
      case Constant.KPE_AVMS :
        result = new String[2];
        result[0] = getAVMSUpdateStatusSQL();
        result[1] = getAVMSTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_BARRIER :
      case Constant.MCE_BARRIER :
        result = new String[2];
        result[0] = getBarrierUpdateStatusSQL();
        result[1] = getBarrierTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_CCTC :
        result = new String[2];
        result[0] = getCCTCUpdateStatusSQL();
        result[1] = getCCTCTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_EVMS :
        result = new String[2];
        result[0] = getEVMSUpdateStatusSQL();
        result[1] = getEVMSTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_LUS :
      case Constant.MCE_LUSA :
      case Constant.MCE_LUSM :
        result = new String[1];
        result[0] = getLUSUpdateStatusSQL();
        return result;
      case Constant.KPE_TFS :
      case Constant.MCE_TFSM :
        result = new String[2];
        result[0] = getTFSUpdateStatusSQL();
        result[1] = getTFSTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_TID :
        result = new String[2];
        result[0] = getTIDUpdateStatusSQL();
        result[1] = getTIDTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_TLED :
      case Constant.KPE_TCLS :
      case Constant.MCE_TCLM :
        result = new String[2];
        result[0] = getTLEDUpdateStatusSQL();
        result[1] = getTLEDTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_TVMS :
        result = new String[2];
        result[0] = getTVMSUpdateStatusSQL();
        result[1] = getTVMSTUNUpdateStatusSQL();
        return result;
      case Constant.KPE_VSL :
      case Constant.MCE_VSLM :
      case Constant.MCE_VSLR :
        result = new String[2];
        result[0] = getVSLUpdateStatusSQL();
        result[1] = getVSLTUNUpdateStatusSQL();
        return result;
      case Constant.MCE_TIDM :
      case Constant.MCE_EVMM :
      case Constant.MCE_MVMS :
      case Constant.MCE_AVMM :
    	  result = new String[1];
    	  result[0] = getImageUpdateStatusSQL();
    	  return result;
      default:
        return null;
    }
  }

}
