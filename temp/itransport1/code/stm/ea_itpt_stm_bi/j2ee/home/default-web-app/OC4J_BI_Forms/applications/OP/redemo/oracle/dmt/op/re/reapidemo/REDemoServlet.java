// Copyright (c) 2001, 2005, Oracle. All rights reserved.  
package oracle.dmt.op.re.reapidemo;

//JDK libraries
import java.io.*;
import java.util.*;
import java.math.BigDecimal;
import java.lang.reflect.Array;
//JSDK libraries
import javax.servlet.*;
import javax.servlet.http.*;
//Oracle Personalization REAPI libraries
import oracle.dmt.op.re.base.*;
import oracle.dmt.op.re.reapi.rt.*;
import oracle.dmt.op.re.reexception.*;
//Oracle Personalization REAPI Demo classes
import oracle.dmt.op.re.reapidemo.resource.REDemoBundleKeys;

public class REDemoServlet extends HttpServlet implements REDemoConstants {

  // Private Variable declaration
  private PrintWriter     m_out;
  private HttpSession     m_httpSes;
  private StringBuffer    m_errMessage;
  private StringBuffer    m_successMessage;
  private REUtil          m_reu;
  private ResourceBundle  m_resourceBundle;
  private String          m_currentUserID;

  //Default RE Proxy Details
  private String m_defaultREProxyName       = null;
  private String m_defaultREDBURL           = null;
  private String m_defaultREUser            = null;
  private String m_defaultREPassword        = null;
  private String m_defaultRECacheSize       = null;
  private String m_defaultREArchiveInterval = null;

  //For debugging
  static boolean debug = true;

  //Initialize
  public void init(ServletConfig config) throws ServletException {
    super.init(config);

    //Version check
    if (!isCompatibleToREAPI()) {
      throw new ServletException( ERR_NOT_COMPATIBLE_REAPI_VERSION );
    }
  }

  private void createDefProxy(ServletConfig config)
  throws StringTooLargeException, REProxyInitException
  {
    //Get the defualt RE details from the initialization arguments
    m_defaultREProxyName       = config.getInitParameter(DEFAULT_RE_NAME);
    m_defaultREDBURL           = config.getInitParameter(DEFAULT_RE_DB_URL);
    m_defaultREUser            = config.getInitParameter(DEFAULT_RE_USER);
    m_defaultREPassword        = config.getInitParameter(DEFAULT_RE_PASSWORD);
    m_defaultRECacheSize       = config.getInitParameter(DEFAULT_RE_CACHE_SIZE);
    m_defaultREArchiveInterval = config.getInitParameter(DEFAULT_RE_ARCHIVE_INTERVAL);
    REProxyRT currentREProxy = REProxyManager.getProxy(m_defaultREProxyName);
    if (currentREProxy == null) {
      currentREProxy = REProxyManager.createProxy(m_defaultREProxyName,
                                                  m_defaultREDBURL,
                                                  m_defaultREUser,
                                                  m_defaultREPassword,
                                                  Integer.parseInt(m_defaultRECacheSize),
                                                  Integer.parseInt(m_defaultREArchiveInterval));
    }
  }

  //Perform Get operation
  public void doGet(HttpServletRequest request, HttpServletResponse response)
  throws ServletException, IOException {
    handleAction(request, response);
  }

  //Perform post operation
  public void doPost(HttpServletRequest request, HttpServletResponse response)
  throws ServletException, IOException {
    handleAction(request, response);
  }

  //handle action
  private void handleAction(HttpServletRequest request, HttpServletResponse response)
  throws ServletException, IOException {
    //Current RE Proxy Details
    REProxyRT currentREProxy  = null;
    String currentREProxyName = null;

    try {
      response.setContentType("text/html");
      response.setHeader("pragma", "no-cache");
      m_httpSes = getHttpSession(request);
      m_out = response.getWriter();
      m_errMessage = new StringBuffer();
      m_successMessage = new StringBuffer();
      m_reu = new REUtil(request, response);
      m_resourceBundle = m_reu.getMessageBundle();
      // m_resourceBundle = m_reu.getMessageBundle(request);

      String currentAction = m_reu.getAction();
      if (debug) {
        int interval = m_httpSes.getMaxInactiveInterval();
        boolean ne = m_httpSes.isNew();
        System.err.println("REDemoServlet-handleAction: session inact interval=" +
                            String.valueOf(interval) +
                            " IsNew=" + String.valueOf(ne));
        System.err.println("REDemoServlet-handleAction: get HttpSesion[" +
                            m_httpSes.getId() + "]");
        System.err.flush();
      }
      //Get the current proxy name
      //currentREProxyName = (String)m_httpSes.getValue(SES_CURRENT_RE_NAME);
      // for Java Servlet API 2.2
      currentREProxyName = (String)m_httpSes.getAttribute(SES_CURRENT_RE_NAME);
      if (debug) {
        System.err.println("REDemoServlet-handleAction: get proxy name from HttpSession=" +
                            currentREProxyName);
        System.err.flush();
      }
      /*
      response.setContentType("text/html");
      response.setHeader("pragma", "no-cache");
      PrintWriter out = response.getWriter();
      out.print("<HTML><HEAD><TITLE></TITLE></HEAD><BODY>");
      out.print(msg);
      out.print("<HR><A HREF=\"");
      out.print(response.encodeURL(request.getRequestURI()));
      out.print("\"></A>");
      out.print("\"></A></BODY></HTML>");
      */
      //If the Current actions is not null
      if (currentAction != null) {
        //proxy operactions
        if (currentAction.equalsIgnoreCase(CREATE_PROXY)) {
          //Create proxy
          createProxy();
        } else if (currentAction.equalsIgnoreCase(DESTROY_PROXY)) {
          //Destroy proxy
          destroyProxy();
        } else {
          if (currentREProxyName == null || currentREProxyName.equals("")) {
            m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_NO_PROXY_AVAILABLE));
            renderFailureMessage();
            return;
          }
          //check proxy
          currentREProxy = REProxyManager.getProxy(currentREProxyName);
          if (currentREProxy == null) {
            m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_NO_PROXY_AVAILABLE));
            renderFailureMessage();
            return;
          }
          //do something
          if (currentAction.equalsIgnoreCase(CREATE_SESSION)) {
            //Create Customer Session
            createSession(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(RECOMMEND_TOP_N)) {
            //Recommend Top N Items
            recommendTopNItems(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(RECOMMEND_BOTTOM_N)) {
            //Recommend Bottom N Items
            recommendBottomNItems(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(RECOMMEND_HOT_PICKS)) {
            //Recommend Hot Picks
            recommendFromHotPicks(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(RECOMMEND_XSELL_ITEM)) {
            //Recommend Cross Sell
            recommendXSellForItems(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(XSELL_ITEM_FROM_HP)) {
            //Recommend Cross Sell from hot picks
            xSellForItemsFromHPicks(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(SELECT_FROM_HOTPICKS)) {
            //Select From Hotpicks
            selectFromHotpicks(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(RATE_ITEMS)) {
            //Rate Items
            rateItems(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(ADD_ITEMS)) {
            //Add Items
            addItems(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(REMOVE_ITEMS)) {
            //Remove Items
            removeItems(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(SET_VISITOR_TO_CUSTOMER)) {
            //Set Visitor to customer
            setVisitorToCustomer(currentREProxy);
          } else if (currentAction.equalsIgnoreCase(CLOSE_SESSION)) {
            //Close the Session
            closeSession(currentREProxy);
          } else {
            //Unknown action
            throw new Exception("Unknown REAPI_RT action - " + currentAction);
          }
        }
      }//End of if(currentAction != null)
    } catch (Exception exp) {
      m_errMessage.append(exp.toString());
      renderFailureMessage();
    }
  }

  //Create proxy
  //private void createProxy(HttpServletRequest request, HttpServletResponse response)
  private void createProxy()
  throws ServletException, IOException {
    try {
      //Get the proxy details from the html
      String proxyName       = m_reu.getParam(FLD_RE_NAME);
      String dbURL           = m_reu.getParam(FLD_RE_DB_URL);
      String user            = m_reu.getParam(FLD_RE_USER);
      String password        = m_reu.getParam(FLD_RE_PASSWD);
      String cacheSize       = m_reu.getParam(FLD_RE_CACHE_SIZE);
      String archiveInterval = m_reu.getParam(FLD_RE_ARCH_INTVL);

      //Create the proxy
      if (debug) {
        System.err.println("REDemoServlet-createProxy: before createProxy " +
                          "name=" + proxyName +
                          " user=" + user +
                          " psrd=" + password +
                          " cSize=" + String.valueOf(cacheSize) +
                          " interval=" + String.valueOf(archiveInterval));
      }
      REProxyManager.createProxy(proxyName,
                                  dbURL,
                                  user,
                                  password,
                                  Integer.parseInt(cacheSize ),
                                  Integer.parseInt(archiveInterval));
      //Set the proxy details in the session
      //m_httpSes.putValue(SES_CURRENT_RE_NAME, proxyName);
      // for Java Servlet API 2.2
      m_httpSes.setAttribute( SES_CURRENT_RE_NAME, proxyName);
      if (debug) {
        System.err.println("REDemoServlet-createProxy: proxy " +
                            proxyName +
                            " created and name stored in HttpSession[" +
                            m_httpSes.getId() +
                            "]");
        System.err.flush();
      }

      //Show the success message
      m_successMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.MSG_CREATE_PROXY_SUCCESS));
      renderSuccessMessage();
    } catch(Exception exp) {
      //Render failure message
      m_errMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.ERR_CREATE_PROXY_FAILURE));
      m_errMessage.append( REUtil.getStackTraceAsString( exp ));
      m_errMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.MSG_CHECK_INPUT_PARAM));      
      renderFailureMessage();
    }
  }

  //Destroy proxy
  private void destroyProxy()
  throws ServletException, IOException {
    String proxyName = null;
    try {
      //Get the proxy name from the html
      proxyName = m_reu.getParam(FLD_RE_NAME);
    } catch (Exception e) {}
    try {
      //Destroy named REProxyRT object
      if (proxyName == null || proxyName.length() < 1) {
        REProxyManager.destroyAllProxies();
        //m_httpSes.removeValue(SES_CURRENT_RE_NAME);
        // for Java Servlet API 2.2
        m_httpSes.removeAttribute(SES_CURRENT_RE_NAME);
      } else {
        if (null == REProxyManager.getProxy(proxyName))
          throw new Exception("Named proxy [" + proxyName + "] does NOT exist.");
        REProxyManager.destroyProxy(proxyName);
        //String curProxyName = (String)m_httpSes.getValue(SES_CURRENT_RE_NAME);
        String curProxyName = (String)m_httpSes.getAttribute(SES_CURRENT_RE_NAME);
        if (proxyName.equals(curProxyName))
          //m_httpSes.removeValue(SES_CURRENT_RE_NAME);
          // for Java Servlet API 2.2
          m_httpSes.removeAttribute(SES_CURRENT_RE_NAME);
      }

      //Render the sucess message
      m_successMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.MSG_DESTROY_PROXY_SUCCESS));
      renderSuccessMessage();
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(REDemoBundleKeys.ERR_DESTROY_PROXY_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  //Create Session
  private void createSession(REProxyRT proxy)
  throws ServletException, IOException {
    String userType;
    String appSessionID;
    IdentificationData idData = null;

    //Get the input parameters from the request object
    try {
      userType= m_reu.getUserType();
      m_currentUserID = m_reu.getUserID();
      appSessionID = m_reu.getAppSessionID();

      if (userType.equalsIgnoreCase(CUSTOMER)) {
        // create a customer session
        proxy.createCustomerSession(m_currentUserID, appSessionID);
        idData = IdentificationData.createSessionful(appSessionID, Enum.User.CUSTOMER);
        if (debug) {
          System.err.println("REDemoServlet-createSession: customer session created, appSessionID=" +
                              appSessionID + " userID=" + m_currentUserID);
          System.err.flush();
        }
      } else if (userType.equalsIgnoreCase(VISITOR)) {
        // create a Visitor session
        proxy.createVisitorSession(m_currentUserID, appSessionID);
        idData = IdentificationData.createSessionful(appSessionID, Enum.User.VISITOR);
        if (debug) {
          System.err.println("REDemoServlet-createSession: visitor session created, appSessionID=" +
                              appSessionID + " userID=" + m_currentUserID);
          System.err.flush();
        }
      }

      //Store Identification data & user id in the http Session
      //m_httpSes.putValue(SES_CURRENT_ID_DATA, idData);
      //m_httpSes.putValue(SES_CURRENT_USER_ID, m_currentUserID);
      // for Java Servlet API 2.2
      m_httpSes.setAttribute(SES_CURRENT_ID_DATA, idData);
      m_httpSes.setAttribute(SES_CURRENT_USER_ID, m_currentUserID);
      if (debug) {
        System.err.println("REDemoServlet-createSession: ID_DATA[" +
                            idData.toString() + "]" +
                            " and USER_ID[" +
                            m_currentUserID + "]" +
                            " stored in HttpSession[" +
                            m_httpSes.getId() + "]");
        System.err.flush();
      }

      //Render the sucess message
      m_successMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.MSG_CREATE_SESSION_SUCCESS));
      renderSuccessMessage();
    } catch(Exception exp) {
      //Render failure message
      m_errMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.ERR_CREATE_SESSION_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  //Recommend Top N items
  //private void recommendTopNItems(HttpServletRequest request,
  //                                HttpServletResponse response,
  //                                REProxyRT proxy)
  private void recommendTopNItems(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        // Get the following input settings objects built from the user html inputs
        TuningSettings        tunings    = m_reu.getTuningSettings();
        FilteringSettings     filters    = m_reu.getFilterSettings();
        RecommendationContent recContent = m_reu.getRecommendationContent();
        int noOfRecommendations = m_reu.getNumRecommendation();
        //REAPI call
        RecommendationList recList = proxy.recommendTopItems(idData,
                                                             noOfRecommendations,
                                                             tunings,
                                                             filters,
                                                             recContent);

        //Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                    REDemoBundleKeys.PG_REC_TOP_N_ITEMS_TITLE);
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RECOMMEND);
      }
    } catch (Exception exp) {
      // Render failure message
      m_errMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.ERR_RECOMMEND_TOP_N_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  //Recommend Bottom N items
  private void recommendBottomNItems(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if(idData != null) {
        //Get the following input settings objects built from the user html inputs
        TuningSettings          tunings     = m_reu.getTuningSettings();
        FilteringSettings       filters     = m_reu.getFilterSettings();
        RecommendationContent   recContent  = m_reu.getRecommendationContent();
        int noOfRecommendations = m_reu.getNumRecommendation();
        //REAPI call
        RecommendationList recList = proxy.recommendBottomItems(idData,
                                                                noOfRecommendations,
                                                                tunings,
                                                                filters,
                                                                recContent);

        //Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                  REDemoBundleKeys.PG_REC_BOTTOM_N_ITEMS_TITLE );
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RECOMMEND);
      }
    } catch (Exception exp) {
      // Render failure message
      m_errMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.ERR_RECOMMEND_BOTTOM_N_FAILURE));
      m_errMessage.append( REUtil.getStackTraceAsString( exp ));
      renderFailureMessage();
    }
  }

  //Recommend Hot Picks
  private void recommendFromHotPicks(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      //Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      //idData should not be null
      if (idData != null) {
        //Get the following input settings objects built from the user html inputs
        TuningSettings          tunings     = m_reu.getTuningSettings();
        FilteringSettings       filters     = m_reu.getFilterSettings();
        RecommendationContent   recContent  = m_reu.getRecommendationContent();
        long[]  hotPickGroups               = m_reu.getHotpickGroup();
        int noOfRecommendations = m_reu.getNumRecommendation();
        // REAPI call
        RecommendationList recList = proxy.recommendFromHotPicks(idData,
                                                                 noOfRecommendations,
                                                                 hotPickGroups,
                                                                 tunings,
                                                                 filters,
                                                                 recContent);

        // Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                    REDemoBundleKeys.PG_REC_HOT_PICKS_TITLE );
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RECOMMEND);
      }
    } catch (Exception exp) {
      // Render failure message
      m_errMessage.append(
          m_resourceBundle.getString(REDemoBundleKeys.ERR_RECOMMEND_FROM_HP_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  // Recommend Cross Sell for Items
  private void recommendXSellForItems(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        // Get the following input settings objects built from the user html inputs
        TuningSettings          tunings     = m_reu.getTuningSettings();
        FilteringSettings       filters     = m_reu.getFilterSettings();
        RecommendationContent   recContent  = m_reu.getRecommendationContent();
        Item[]                  items       = m_reu.getItems();
        int noOfRecommendations = m_reu.getNumRecommendation();
        // REAPI call
        RecommendationList recList = proxy.recommendCrossSellForItems(idData,
                                                                      items,
                                                                      noOfRecommendations,
                                                                      tunings,
                                                                      filters,
                                                                      recContent);
        // Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                  REDemoBundleKeys.PG_REC_XSELL_FOR_ITEMS_TITLE);
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RECOMMEND);
      }
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                        REDemoBundleKeys.ERR_RECOMMEND_XSELL_FOR_ITEMS_FAILURE));
      m_errMessage.append( REUtil.getStackTraceAsString( exp ));
      renderFailureMessage();
    }
  }

  //CrossSell for Items from Hotpicks
  private void xSellForItemsFromHPicks(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      //Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      //Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      //idData should not be null
      if (idData != null) {
        //Get the following input settings objects built from the user html inputs
        TuningSettings        tunings    = m_reu.getTuningSettings();
        FilteringSettings     filters    = m_reu.getFilterSettings();
        RecommendationContent recContent = m_reu.getRecommendationContent();
        Item[]                items      = m_reu.getItems();
        long[] hotPickGroups = m_reu.getHotpickGroup();
        int noOfRecommendations = m_reu.getNumRecommendation();
        //REAPI call
        RecommendationList recList =
                              proxy.crossSellForItemsFromHotPicks(idData,
                                                                  items,
                                                                  noOfRecommendations,
                                                                  hotPickGroups,
                                                                  tunings,
                                                                  filters,
                                                                  recContent);
        //Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                    REDemoBundleKeys.PG_XSELL_FROM_HPICKS_TITLE);
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RECOMMEND);
      }
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_RECOMMEND_XSELL_FROM_HP_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  // select from hotpicks
  private void selectFromHotpicks(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        // Get the following input settings objects built from the user html inputs
        TuningSettings          tunings     = m_reu.getTuningSettings();
        FilteringSettings       filters     = m_reu.getFilterSettings();
        RecommendationContent   recContent  = m_reu.getRecommendationContent();
        long[] hotPickGroups = m_reu.getHotpickGroup();
        int noOfRecommendations = m_reu.getNumRecommendation();
        //REAPI call
        RecommendationList recList = proxy.selectFromHotPicks(idData,
                                                              noOfRecommendations,
                                                              hotPickGroups,
                                                              tunings,
                                                              filters,
                                                              recContent);
        // Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                REDemoBundleKeys.PG_SELECT_FROM_HOTPICKS_TITLE);
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RECOMMEND);
      }
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_SELECT_FROM_HP_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  //Set Visitor to customer
  private void setVisitorToCustomer(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        //REAPI call
        proxy.setVisitorToCustomer(idData, m_currentUserID);

        // Render the sucess message
        m_successMessage.append(m_resourceBundle.getString(
                                REDemoBundleKeys.MSG_VISTOR_TO_CUSTOMER_SUCCESS));
        String[] args = new String[1];
        args[0]= m_currentUserID;
        renderSuccessMessage(args);
      }
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_VISITOR_TO_CUSTOMER_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  //Add Items
  private void addItems(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        //Get list of data item objects which are build using the html input
        DataItem [] dataItems = m_reu.getItemData();

        //REAPI Call
        proxy.addItems(idData, dataItems);

        //Render the sucess message
        int noOfItemsAdded = dataItems.length;
        m_successMessage.append(m_resourceBundle.getString(
                                      REDemoBundleKeys.MSG_ADD_ITEMS_SUCCESS));
        String[] args = new String[1];
        args[0]= "" + String.valueOf(noOfItemsAdded);
        renderSuccessMessage(args);
      }
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                                        REDemoBundleKeys.ERR_ADD_ITEMS_FAILURE));
      m_errMessage.append( REUtil.getStackTraceAsString( exp ));
      renderFailureMessage();
    }
  }

  //Rate Items
  private void rateItems(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        // Get the following input settings objects built from the user html inputs
        TuningSettings          tunings     = m_reu.getTuningSettings();
        RecommendationContent   recContent  = m_reu.getRecommendationContent();
        int  taxonomyID = m_reu.getTaxonomyID();
        Item[] items = m_reu.getItems();

        //REAPI Call
        RecommendationList recList =
                    proxy.rateItems(idData, items, taxonomyID, tunings, recContent);

        //Render the recommendations
        String pageTitle = m_resourceBundle.getString(
                                            REDemoBundleKeys.PG_RATE_ITEMS_TITLE);
        m_reu.renderRecommedations(m_out, pageTitle, m_currentUserID,
                                    recList, REDemoConstants.RATING);
      }
    } catch (Exception exp) {
      //Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                                      REDemoBundleKeys.ERR_RATE_ITEMS_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  //Remove Items
  private void removeItems(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        // Get list of data item objects which are build using the html input
        DataItem [] dataItems = m_reu.getItemData();
        // REAPI Call
        proxy.removeItems(idData, dataItems);

        //Render the sucess message
        int noOfItemsRemoved = dataItems.length;
        m_successMessage.append(m_resourceBundle.getString(
                                    REDemoBundleKeys.MSG_REMOVE_ITEMS_SUCCESS));
        String[] args = new String[1];
        args[0]= "" + String.valueOf(noOfItemsRemoved);
        renderSuccessMessage(args);
      }
    } catch (Exception exp) {
      // Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_REMOVE_ITEMS_FAILURE));
      m_errMessage.append(REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  // Close session
  private void closeSession(REProxyRT proxy)
  throws ServletException, IOException {
    try {
      // Is sessionful request
      boolean isSessionful      = m_reu.isSessionful();
      // Get the identification data according to the session type (i.e., sessionful/sessionless)
      IdentificationData idData = this.getIdentificationData(isSessionful);
      // idData should not be null
      if (idData != null) {
        // REAPI Call
        proxy.closeSession(idData);
        // Remove the idData from the HttpSession
        //m_httpSes.removeValue(SES_CURRENT_ID_DATA);
        //m_httpSes.removeValue(SES_CURRENT_USER_ID);
        // for Java Servlet API 2.2
        m_httpSes.removeAttribute(SES_CURRENT_ID_DATA);
        m_httpSes.removeAttribute(SES_CURRENT_USER_ID);

        //Render the sucess message
        m_successMessage.append(m_resourceBundle.getString(
                                  REDemoBundleKeys.MSG_CLOSE_SESSION_SUCCESS));
        String[] args = new String[1];
        //args[0]= m_currentUserID;
        args[0] = idData.getUserID();
        renderSuccessMessage(args);
      }
    } catch (Exception exp) {
      // Render failure message
      m_errMessage.append(m_resourceBundle.getString(
                          REDemoBundleKeys.ERR_CLOSE_SESSION_FAILURE ) + "<BR>");
      m_errMessage.append( REUtil.getStackTraceAsString(exp));
      renderFailureMessage();
    }
  }

  private IdentificationData getIdentificationData(boolean isSessionful) {
    IdentificationData idData = null;
    try {
      if (isSessionful) {
        // Get the identification data from the http session
        //idData = (IdentificationData)m_httpSes.getValue(SES_CURRENT_ID_DATA);
        // for Java Servlet API 2.2
        idData = (IdentificationData)m_httpSes.getAttribute(SES_CURRENT_ID_DATA);
        if (debug) {
          System.err.println("REDemoServlet-getIdData: Got idData[" +
                            idData.toString() + "]" +
                            " from HttpSession[" +
                            m_httpSes.getId() + "]");
          System.err.flush();
        }
        if (idData == null) {
          m_errMessage.append(m_resourceBundle.getString(
                                  REDemoBundleKeys.ERR_ID_DATA_NO_SES_CREATED));
          renderFailureMessage();
        }
      } else {
        m_currentUserID = m_reu.getUserID();
        String userType = m_reu.getUserType().toUpperCase();
        idData = IdentificationData.createSessionless(m_currentUserID,
                                                      Enum.UserType.getType(userType));
      }
    } catch(Exception exp) {
       m_errMessage.append(m_resourceBundle.getString(
                                  REDemoBundleKeys.ERR_ID_DATA_INVALID_USED_ID));
       renderFailureMessage();
    }
      return idData;
  }

  private void renderSuccessMessage() {
    // Render the sucess message
    String pageTitle = m_resourceBundle.getString(REDemoBundleKeys.PG_SUCCESS_TITLE);
    m_reu.renderMessage(m_out, pageTitle, m_successMessage.toString());
  }

  private void renderFailureMessage() {
    //Render the sucess message
    String pageTitle = m_resourceBundle.getString(REDemoBundleKeys.PG_ERROR_TITLE);
    m_reu.renderMessage(m_out, pageTitle, m_errMessage.toString());
  }

  private void renderSuccessMessage(String[] args) {
    //Render the sucess message
    String pageTitle = m_resourceBundle.getString(REDemoBundleKeys.PG_SUCCESS_TITLE);
    m_reu.renderMessage(m_out, pageTitle,
                        REUtil.formatMsg(m_successMessage.toString(), args));
  }

  private void renderFailureMessage(String[] args) {
    //Render the sucess message
    String pageTitle = m_resourceBundle.getString(REDemoBundleKeys.PG_ERROR_TITLE);
    m_reu.renderMessage(m_out, pageTitle,
                        REUtil.formatMsg(m_errMessage.toString(), args));
  }

  //This method returns the existing http session, if there is no
  //session exists, it will create a new session and returns it
  private static HttpSession getHttpSession(HttpServletRequest request) {
    HttpSession httpSes = request.getSession(false);
    if (httpSes == null) {
      httpSes = request.getSession(true);
    }
    return httpSes;
  }

  private boolean isCompatibleToREAPI() {
    //Instantiate the REAPIDemo Version
    oracle.dmt.op.re.reapidemo.version.Version reapiDemoVersion
                              = new oracle.dmt.op.re.reapidemo.version.Version();
    //Instantiate the REAPI Version
    oracle.dmt.op.re.reapi.rt.version.Version reapiVersion = new oracle.dmt.op.re.reapi.rt.version.Version();
    //Execute and do the needful according to the type
    int result = reapiDemoVersion.areVersionsCompatible(reapiDemoVersion.getFullVersion(),
                                                        reapiVersion.getFullVersion());
    if (result == 0)
      return true;
    else
      return false;
  }
}
