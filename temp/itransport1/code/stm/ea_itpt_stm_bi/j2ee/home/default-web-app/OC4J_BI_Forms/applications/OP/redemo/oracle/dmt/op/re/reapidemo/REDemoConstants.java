// Copyright (c) 2001, 2005, Oracle. All rights reserved.  
package oracle.dmt.op.re.reapidemo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

/**
 * Provides a commen platform for a HttpServlet implementing REAPI.
 */
public interface REDemoConstants {
  //DEMO RE details
  public final static String DEFAULT_RE_NAME       = "default_re_name";
  public final static String DEFAULT_RE_DB_URL     = "default_re_jdbc_url";
  public final static String DEFAULT_RE_USER       = "default_re_user";
  public final static String DEFAULT_RE_PASSWORD   = "default_re_password";
  public final static String DEFAULT_RE_CACHE_SIZE = "default_re_cacheSize";
  public final static String DEFAULT_RE_ARCHIVE_INTERVAL   = "default_re_archiveInterval";

  //RE Demo Version
  public final static String REAPI_DEMO_VERSION     = "10.1.2.0.2";


  //RESession Keys
  public final static String SES_CURRENT_USER_ID                = "ses_cur_user_id";
  public final static String SES_CURRENT_RE_NAME                = "ses_cur_reName";
  public final static String SES_CURRENT_RE_DB_URL              = "ses_cur__re_jdbc_url";
  public final static String SES_CURRENT_RE_USER                = "ses_cur__re_user";
  public final static String SES_CURRENT_RE_PASSWORD            = "ses_cur__re_password";
  public final static String SES_CURRENT_RE_CACHE_SIZE          = "ses_cur__re_cacheSize";
  public final static String SES_CURRENT_RE_ARCHIVE_INTERVAL    = "ses_cur__re_archiveInterval";
  public final static String SES_CURRENT_ID_DATA                = "ses_cur__id_data";

  //Constants for the input field names of all the pages handled by this servlet
  public final static String FLD_RE_NAME = "reName";
  public final static String FLD_RE_DB_URL = "reJdbcUrl";
  public final static String FLD_RE_USER = "reUserName";
  public final static String FLD_RE_PASSWD = "rePassword";
  public final static String FLD_RE_CACHE_SIZE = "reCacheSize";
  public final static String FLD_RE_ARCH_INTVL = "reArchiveIntvl";

  public final static String FLD_HIDDEN_IS_SESSIONFUL = "isSessionful";
  public final static String FLD_SESSION_TYPE     = "sesType";
  public final static String FLD_USER_TYPE        = "userType";
  public final static String FLD_USER_ID          = "userID";
  public final static String FLD_APP_SESSION_ID   = "appSesID";
  public final static String FLD_ITEM_ID          = "itemID";
  public final static String FLD_ITEM_TYPE        = "itemType";
  public final static String FLD_ITEM_VALUE       = "itemValue";
  public final static String FLD_ITEM_LIST        = "itemList";
  public final static String FLD_DATA_SOURCE      = "dsType";
  public final static String FLD_INT_DIMENSION    = "interestDimension";
  public final static String FLD_PROFILE_USAGE    = "profileUsage";
  public final static String FLD_P_D_BALANCE      = "pdBalance";
  public final static String FLD_SERENDIPITY      = "serenDipity";
  public final static String FLD_HOTPICK_GROUP    = "hotpickGroup";
  public final static String FLD_NUMB_REC         = "numRec";
  public final static String FLD_PREDICTION_SORT_ORDER = "sortOrderPrediction";
  public final static String FLD_TYPE_SORT_ORDER  = "sortOrderType";
  public final static String FLD_ID_SORT_ORDER    = "sortOrderID";
  public final static String FLD_CATEGORY_MEMBERSHIP_TYPE   ="fltType";
  public final static String FLD_TAXONOMY_ID      ="taxonomy";
  public final static String FLD_CATEGORIES       ="categories";

  //Constants for the defined actions for this servlet
  public final static String CREATE_PROXY             = "createREProxy";
  public final static String CREATE_SESSION           = "createSession";
  public final static String XSELL_ITEM_FROM_HP       = "xSellForItemsFromHP";
  public final static String RECOMMEND_TOP_N          = "recommendTopN";
  public final static String RECOMMEND_BOTTOM_N       = "recommendBottomN";
  public final static String RECOMMEND_HOT_PICKS      = "recommendHotPicks";
  public final static String RECOMMEND_XSELL_ITEM     = "recommendCrossSellForItems";
  public final static String ADD_ITEMS                = "addItems";
  public final static String RATE_ITEMS               = "rateItems";
  public final static String REMOVE_ITEMS             = "removeItems";
  public final static String SET_VISITOR_TO_CUSTOMER  = "setVisitorToCustomer";
  public final static String SELECT_FROM_HOTPICKS     = "selectFromHotPicks";
  public final static String DESTROY_PROXY            = "destroyProxy";
  public final static String DESTROY_ALLPROXIES       = "destroyAllProxies";
  public final static String CLOSE_SESSION            = "closeSession";

  // Default values
  public final static String DEF_USER_TYPE = "CUSTOMER";
  public final static String DEF_NUM_RECOMMENDATION = "10";
  public final static String DEF_PREDICTION_SORT_ORDER = "DESCEND";
  public final static String DEF_TYPE_SORT_ORDER = "NONE";
  public final static String DEF_ID_SORT_ORDER = "NONE";
  public final static String DEF_PROFILE_USE = "INCLUDE";
  public final static String DEF_P_D_BALANCE = "BALANCED";
  public final static String DEF_SERENDIPITY = "MEDIUM";
  public final static String DEF_INTEREST_DIMENSION = "INTEREST";
  public final static String DEF_DATASOURCE = "RATING";
  public final static String DEF_ITEM_TYPE = "MOVIE";
  public final static String DEF_HOTPICK_GROUP = "ACTION";

  //Constant used for the action
  final static String ACTION  = "pageAction";
  //Constants used for HttpSession keys
  final static String ID_DATA = "idData";
  final static String ID_USER = "idUser";
  //Constants used for user types
  final static String CUSTOMER = "CUSTOMER";
  final static String VISITOR  = "VISITOR";
  final static String SUCCESS_MSG = "Success Message";
  //Page Titles
  final static String PG_ERROR_TITLE              = "Error - REAPI demo servlets";
  final static String PG_SUCCESS_TITLE            = "Success - REAPI demo servlets";
  final static String PG_CUSTOMER_SESSION_TITLE   = "Create Customer Session";
  final static String PG_VISITOR_SESSION_TITLE    = "Create Visitor Session";
  final static String PG_XSELL_FROM_HPICKS_TITLE  = "CrossSell for Item from Hotpicks";
  final static String PG_XSELLS_FROM_HPICKS_TITLE = "CrossSell for Items from Hotpicks";
  final static String PG_FIND_SIMILAR_ITEMS_TITLE = "Find Similar Items";
  final static String PG_REC_TOP_N_ITEMS_TITLE    = "Recommended Top N Items";
  final static String PG_REC_BOTTOM_N_ITEMS_TITLE = "Recommended Bottom N Items";
  final static String PG_REC_HOT_PICKS_TITLE      = "Recommended Hotpick Items";
  final static String PG_REC_XSELL_FOR_ITEM_TITLE = "Recommended Cross Sell For Item";
  final static String PG_REC_XSELL_FOR_ITEMS_TITLE= "Recommended Cross Sell For Items";
  final static String PG_SELECT_FROM_HOTPICKS_TITLE = "Select From Hotpicks";
  final static String PG_ADD_ITEM_TITLE           = "Add Item";
  final static String PG_ADD_ITEMS_TITLE          = "Add Items";
  final static String PG_RATE_ITEM_TITLE          = "Rate Item";
  final static String PG_RATE_ITEMS_TITLE         = "Rate Items";
  final static String PG_CLOSE_SESSION_TITLE      = "Closed Session";
  final static String PG_USER_ID      = "User ID";
  final static String PG_ITEM_ID      = "Item ID";

  //REAPI Demo specific programming constants
  public final static String REAPIDEMO_RESOURCE_BUNDLE = "oracle.dmt.op.re.reapidemo.resource.REDemoBundle";
  public final static String TRUE = "true"; 

  //RE Proxy variables
  public static final boolean RECOMMEND = false;
  public static final boolean RATING = true;
  //Cache Size
  public final static int DEMO_RE_CACHE_SIZE = 3242;      // ~3 mb
  //Cache archive interval (in milli seconds)
  public final static int DEMO_RE_CACHE_INTERVAL = 10000; //10 seconds
  public final static String ERR_NOT_COMPATIBLE_REAPI_VERSION
    = "REAPI version is not comptible with the REAPI demo";

}
