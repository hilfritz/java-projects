// Copyright (c) 2001 Oracle
package oracle.dmt.op.re.reapidemo;

//JDK libraries
import java.io.*;
import java.util.*;
import java.math.BigDecimal;
import java.text.MessageFormat;
//JSDK libraries
import javax.servlet.*;
import javax.servlet.http.*;
//Oracle internal libraries
//import oracle.cabo.share.util.*;
//REAPI Libraries
import oracle.dmt.op.re.base.*;
import oracle.dmt.op.re.reapi.rt.*;
import oracle.dmt.op.re.reexception.*;
//REAPI Demo classes
//REAPI Libraries
import oracle.dmt.op.re.reapidemo.resource.REDemoBundleKeys;

/**
 *  REUtil class provides the following utility classes for both RESessionful &
 *  RESessionless servlets
 *      - Html Rendering utilities for all  the pages in the demo
 *      - Utility methods to retrive the common user inputs from the html
 *      - HttpSession handling methods
 */
public class REUtil {
  private HttpServletRequest m_req;
  private HttpServletResponse m_res;
  private String m_currentUserID = null;

  /**
   * Constructor
   */
  public REUtil(HttpServletRequest req, HttpServletResponse res) {
    m_req = req;
    m_res = res;
    //m_currentUserID = null;
  }

  public REUtil(HttpServletRequest req, HttpServletResponse res, String userID) {
    m_req = req;
    m_res = res;
    m_currentUserID = userID;
  }

  /////////////////////////////////////////////////////////////
  /// UTILITY METHODS FOR FETCHING USER INPUT FROM HTML     ///
  ///                                                       ///
  /////////////////////////////////////////////////////////////
  /**
   * Get input parameter. Throws REDemoException if fail
   */
  public String getParam(String parName) throws REDemoException {
    if ((m_req.getParameter(parName) == null) ||
        (m_req.getParameter(parName).equals(""))) {
      ResourceBundle bundle = getMessageBundle();
      ////ResourceBundle bundle = getMessageBundle(m_req);
      String errorMessage = bundle.getString(REDemoBundleKeys.ERR_PARAMETER_REQUIRED);
      String[] args = new String[1];
      args[0] = parName;  
      throw new REDemoException(formatMsg(errorMessage, args));
    }
    return (m_req.getParameter(parName));
  }

  /**
   * Get input parameter, take a default value if unspecified.  This
   * method will never fail, better be used for fetching non-critical
   * input parameters
   */
  public String getParam(String parName, String defValue) {
    if ((m_req.getParameter(parName) == null) ||
        (m_req.getParameter(parName).equals(""))) {
      return defValue;
    } else
      return (m_req.getParameter(parName));
  }

  /**
   * Get Recommendation action
   */
  public String getAction() throws REDemoException {
    return (getParam(REDemoConstants.ACTION));
  }

  /**
   * Get the User type
   */
  public String getUserType() {
    return (getParam(REDemoConstants.FLD_USER_TYPE, REDemoConstants.DEF_USER_TYPE));
  }

  /**
   * Get the User ID
   */
  public String getUserID() throws REDemoException {

    if (m_currentUserID == null) {
      return (getParam(REDemoConstants.FLD_USER_ID));
    } else {
      return getParam(REDemoConstants.FLD_USER_ID, m_currentUserID);
    }
  }

  /**
   * Get the Application Session ID
   */
  public String getAppSessionID() throws REDemoException {
    return (getParam(REDemoConstants.FLD_APP_SESSION_ID));
  }

  //Get the list of items 
  private String getItemList() {
    return (getParam(REDemoConstants.FLD_ITEM_LIST, ""));
  }

  //Is sessionful
  public boolean isSessionful() {
    try {
      String isSessionful = getParam(REDemoConstants.FLD_HIDDEN_IS_SESSIONFUL);
      if ((isSessionful != null) &&
          (isSessionful.equalsIgnoreCase(REDemoConstants.TRUE)))
        return true;
      else
        return false;
    } catch(REDemoException exp) {
      return false;
    }
  }

  /**
   * Get the user inputed data from the items list. This method retrives
   * the item list and parses it, builds and returns the array of data items.
   * This method is used for adding items.
   */
  public DataItem [] getItemData()
  throws StringTooLargeException, NullParameterException, InvalidIDException {
    Vector vTmp = new Vector();
    String str = getItemList();
    StringTokenizer st = new StringTokenizer(str);
    int nI = 0;
    try {
      while (st.hasMoreTokens()) {
        Enum.DataSourceType dSType = Enum.DataSourceType.getType(st.nextToken());
        String itmType = st.nextToken();
        long itmID = Long.parseLong(st.nextToken());
        String sVal = st.nextToken();
        DataItem di = new DataItem(itmType, itmID, dSType, sVal);
        vTmp.addElement(di);
        nI++;
      }
    } catch (NoSuchElementException nsee) {
      throw new NullParameterException("Null value in DataItem object");
    }
    DataItem [] itmArray = new DataItem [nI];
    Enumeration e = vTmp.elements();
    int i = 0;
    while (e.hasMoreElements()) {
      itmArray[i++] = (DataItem)e.nextElement();
    }
    return (itmArray);
  }

  /**
   * Get the user inputed data from the items list. This method retrives
   * the item list and parses it, builds and returns the array of items.
   * This method is used for rate items.
   */
  public Item [] getItems()
  throws StringTooLargeException, NullParameterException, InvalidIDException {
    Vector vTmp = new Vector();
    String str = getItemList();
    StringTokenizer st = new StringTokenizer(str);
    int nI = 0;

    try {
      while (st.hasMoreTokens()) {
        String itmType = st.nextToken();
        long itmID = Long.parseLong(st.nextToken());
        Item itm = new Item(itmType, itmID);
        vTmp.addElement(itm);
        nI++;
      }
    } catch (NoSuchElementException nsee) {
      throw new NullParameterException("Null value in Item object");
    }
    Item [] itmArray = new Item [nI];
    Enumeration e = vTmp.elements();
    int i = 0;
    while (e.hasMoreElements()) {
      itmArray[i++] = (Item)e.nextElement();
    }
    return (itmArray);
  }

  /**
   * Get the number of recommendations
   */
  public int getNumRecommendation() {
    String sVal = getParam(REDemoConstants.FLD_NUMB_REC, REDemoConstants.DEF_NUM_RECOMMENDATION);
    return (Integer.parseInt(sVal));
  }

  /**
   * Get sort order
   */
  public Enum.SortingType getPredictionSortOrder() {
    String sVal = getParam(REDemoConstants.FLD_PREDICTION_SORT_ORDER, REDemoConstants.DEF_TYPE_SORT_ORDER);
    return (Enum.SortingType.getType(sVal));
  }

  /**
   * Get sort order
   */
  public Enum.SortingType getTypeSortOrder() {
    String sVal = getParam(REDemoConstants.FLD_TYPE_SORT_ORDER, REDemoConstants.DEF_TYPE_SORT_ORDER);
    return (Enum.SortingType.getType(sVal));
  }

  /**
   * Get sort order
   */
  public Enum.SortingType getIDSortOrder() {
    String sVal = getParam(REDemoConstants.FLD_ID_SORT_ORDER, REDemoConstants.DEF_ID_SORT_ORDER);
    return (Enum.SortingType.getType(sVal));
  }

  /**
   * Get profile usage
   */
  public Enum.ProfileUsageType getProfileUsage() {
    String sVal = getParam(REDemoConstants.FLD_PROFILE_USAGE, REDemoConstants.DEF_PROFILE_USE);
    return (Enum.ProfileUsageType.getType(sVal));
  }

  /**
   * Get profile data balance
   */
  public Enum.ProfileDataBalanceType getPDBalance() {
    String sVal = getParam(REDemoConstants.FLD_P_D_BALANCE, REDemoConstants.DEF_P_D_BALANCE);
    return (Enum.ProfileDataBalanceType.getType(sVal));
  }

  /**
   * Get PersonalizationIndex
   */
  public Enum.PersonalizationIndexType getPersonalizationIndex() {
    String sVal = getParam(REDemoConstants.FLD_SERENDIPITY, REDemoConstants.DEF_SERENDIPITY);
    return (Enum.PersonalizationIndexType.getType(sVal));
  }

  /**
   * Get interest dimension
   */
  public Enum.InterestDimensionType getInterestDimension() {
    String sVal = getParam(REDemoConstants.FLD_INT_DIMENSION, REDemoConstants.DEF_INTEREST_DIMENSION);
    return (Enum.InterestDimensionType.getType(sVal));
  }

  /**
   * Get datasource
   */
  public Enum.DataSourceType getDataSource() {
    String sVal = getParam(REDemoConstants.FLD_DATA_SOURCE, REDemoConstants.DEF_DATASOURCE);
    return (Enum.DataSourceType.getType(sVal));
  }

  /**
   * Get Item ID
   */
  public long getItemID() throws REDemoException {
    String sVal = getParam(REDemoConstants.FLD_ITEM_ID);
    return (Long.parseLong(sVal));
  }

  /**
   * Get Item Type
   */
  public String getItemType() {
    return (getParam(REDemoConstants.FLD_ITEM_TYPE, REDemoConstants.DEF_ITEM_TYPE));
  }

  /**
   * Get Item Value
   */
  public String getItemValue() {
    return (getParam(REDemoConstants.FLD_ITEM_VALUE, ""));
  }

  /**
   * Get taxonomy id
   */
  public int getTaxonomyID() {
    return Integer.parseInt( getParam( REDemoConstants.FLD_TAXONOMY_ID, "1" ) );
  }

  /**
   * Get filtering type
   */
  public Enum.CategoryMembershipType getCategoryMembershipType() throws REDemoException {
    return  Enum.CategoryMembershipType.getType(
      getParam( REDemoConstants.FLD_CATEGORY_MEMBERSHIP_TYPE ) );
  }

  /**
   * Get the selected categories
   */
  public long[] getSelectedCategories() throws REDemoException {
    String[] selectedCategories = m_req.getParameterValues(REDemoConstants.FLD_CATEGORIES );
    if(selectedCategories == null) {
      return null;
    } else {
      int size = selectedCategories.length;
      long[] longVals = new long[size];
      for(int i=0; i < size; i++) {
        longVals[i] = Long.parseLong(selectedCategories[i]);
      }
      return longVals;
    }
  }

  /**
   * Get Hotpick Group
   */
  public long[] getHotpickGroup() {
    long hotPickGrp = Long.parseLong(
        getParam( REDemoConstants.FLD_HOTPICK_GROUP,
            REDemoConstants.DEF_HOTPICK_GROUP) );
    long[] selectedHotPickGroups = new long[1];
    selectedHotPickGroups[0] = hotPickGrp;
    return selectedHotPickGroups;
  }

  /**
   *
   *
   */
  public TuningSettings getTuningSettings()
  throws NullParameterException {
    TuningSettings tunings = new TuningSettings(this.getDataSource(),
                                                this.getInterestDimension(),
                                                this.getPersonalizationIndex(),
                                                this.getPDBalance(),
                                                this.getProfileUsage());
    return tunings;
  }

  /**
   *Build filter settings
   *
   */
  public FilteringSettings getFilterSettings()
  throws REDemoException, Exception {
    //Get TaxonomyID
    int taxonomyID = getTaxonomyID();
    //Get selected categories
    long[] selectedCategories = getSelectedCategories();
    //Get the selected category membership type
    Enum.CategoryMembershipType categoryMembership = getCategoryMembershipType();
    // Making a FilteringSettings object
    FilteringSettings filterSettings =
                              FilteringSettings.setFilteringSettings(taxonomyID,
                                                              selectedCategories,
                                                              categoryMembership);
    return filterSettings;
  }

  public RecommendationContent getRecommendationContent()
  throws NullParameterException {
    RecommendationContent recContent =
                          new RecommendationContent(this.getPredictionSortOrder());
    //recContent.RecommendationContent(this.getTypeSortOrder(),
    //                                  this.getIDSortOrder(),
    //                                  this.getPredictionSortOrder());
    return recContent;
  }

  /////////////////////////////////////////////////////////////
  /// HTML rendering utility methods                        ///
  ///                                                       ///
  /////////////////////////////////////////////////////////////

  //Used to render the html header
	void headerHtml(PrintWriter out, String pgTitle) {
    out.println("<HTML>");
		out.println("<HEAD>");
		out.println("<TITLE>" + pgTitle + "</TITLE>");
    out.println("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\">");
    out.println ("</HEAD>");
		out.println ("<BODY bgcolor=\"#FFFFFF\">");
    //added for session tracking by rewriting URL
    //out.print("<HR><A HREF=\"");
    //out.print(m_res.encodeURL(m_req.getRequestURI()));
    //out.print("\"></A>");
  }

  //Used to render the html footer
	void footerHtml(PrintWriter out) {
    out.println("<BR><FORM><input type=button name=back value=back onclick=self.history.back()></FORM>");
    out.println ("</BODY>");
    out.println ("</HTML>");
    out.close();
	}

  //Used to render a message
  void renderMessage(PrintWriter out, String msgTitle, String message) {
    headerHtml(out, msgTitle);
    out.println("<H2>" + msgTitle + "!" + "</H2><P>" + message + "</P>");
    footerHtml(out);
  }

  //Used to render the recommendations in a tabular format
  void renderRecommedations(PrintWriter out,
                            String pgTitle,
                            String strIDType,
                            String strID,
                            RecommendationList iList)
  {
    int nRecs = iList.getNumberOfRecommendations();
    int iRow = 0;
    headerHtml(out, pgTitle);
    out.println("<table width=\"90%\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\">");
    out.println("<CAPTION><FONT SIZE=+1>" +
                  pgTitle +
                  strIDType +
                  "<FONT COLOR=\"#FF0000\">" +
                  strID +
                  "</FONT></FONT></CAPTION>");
    out.println("<TR bgcolor=\"#DFDFFF\">");
    out.println("<TH ALIGN=left>Type</TH>");
    out.println("<TH ALIGN=left>Item ID</TH>");
    out.println("<TH ALIGN=left>Rating</TH>");
    out.println("</TR>");

    if (nRecs > 0) {
      for (int recInd=0; recInd < nRecs; recInd++)  {
        Recommendation rec = iList.getRecommendation(recInd);
        ItemDetailData[] attributes = rec.getAttributes();
        if (iRow%2 == 0)
          out.println("<tr bgcolor=\"#FFFFFF\">");
        else
          out.println("<tr bgcolor=\"#FFFF80\">");

        out.println("<td width=\"50%\">" + attributes[0].getValue() + "</td>"); //type
        out.println("<td width=\"25%\">" + attributes[1].getValue() + "</td>"); //ID
        //Truncate the attribute value
        String attrVal = attributes[2].getValue();
        try {
          if (attrVal != null) {
            BigDecimal prediction = new BigDecimal( attrVal );
            prediction = prediction.setScale(4, BigDecimal.ROUND_HALF_UP);
            out.println("<td width=\"25%\">" + prediction.toString() + "</td>");
          } else {
            out.println("<td width=\"25%\">" + attrVal + "</td>");
          }
        } catch(Exception numExp) {
          out.println("<td width=\"25%\">" + attrVal + "</td>");  //prediction
        }
        //out.println("<td width=\"25%\">" + attributes[2].getValue() + "</td>");  //prediction
        //out.println("<td width=\"20%\">" + dataSource + "</td>");
        out.println("</tr>");
        iRow++;
      }
      out.println("</table>");
    } else {
      out.println("</table>");
      out.println("Sorry, no recommendations can be made.  Please adjust settings and try again!");
    }
    footerHtml(out);
  }

  //Used to render the recommendations in a tabular format
  void renderRecommedations(PrintWriter out,
                            String pgTitle,
                            String userID,
                            RecommendationList iList,
                            boolean bRating)
  {
    int nRecs = iList.getNumberOfRecommendations();
    int iRow = 0;
    String sNoRes = null;

    headerHtml(out, pgTitle);
    out.println("<table width=\"90%\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\">");
    out.println("<CAPTION><FONT SIZE=+1>" +
                  pgTitle +
                  " For User ID=" +
                  "<FONT COLOR=\"#FF0000\">" +
                  userID +
                  "</FONT></FONT></CAPTION>");
    out.println("<TR bgcolor=\"#DFDFFF\">");
    out.println("<TH ALIGN=left>Type</TH>");
    out.println("<TH ALIGN=left>Item ID</TH>");
    out.println("<TH ALIGN=left>Rating</TH>");
    out.println("</TR>");

    if (nRecs > 0) {
      for (int recInd=0; recInd < nRecs; recInd++)  {
        Recommendation rec = iList.getRecommendation(recInd);
        ItemDetailData[] attributes = rec.getAttributes();
        if (iRow%2 == 0)
          out.println("<tr bgcolor=\"#FFFFFF\">");
        else
          out.println("<tr bgcolor=\"#FFFF80\">");

        out.println("<td width=\"40%\">" + attributes[0].getValue() + "</td>"); //type
        out.println("<td width=\"20%\">" + attributes[1].getValue() + "</td>"); //ID
        //Truncate the attribute value
        String attrVal = attributes[2].getValue();
        try {
          if (attrVal != null) {
            BigDecimal prediction = new BigDecimal( attrVal );
            prediction = prediction.setScale(4, BigDecimal.ROUND_HALF_UP);
            out.println("<td width=\"25%\">" + prediction.toString() + "</td>");
          } else {
            out.println("<td width=\"25%\">" + attrVal + "</td>");
          }
        } catch(Exception numExp) {
          out.println("<td width=\"25%\">" + attrVal + "</td>");  //prediction
        }
        //out.println("<td width=\"20%\">" + dataSource + "</td>");
        out.println("</tr>");
        iRow++;
      }
      out.println("</table>");
    } else {
      out.println("</table>");
      ResourceBundle bundle = getMessageBundle();
      if (bRating)
        sNoRes = bundle.getString(REDemoBundleKeys.MSG_NO_RATING_RESULT);
      else
        sNoRes = bundle.getString(REDemoBundleKeys.MSG_NO_RECOMMENDATION);

      out.println(sNoRes);
    }
    footerHtml(out);
  }

  void renderItems(PrintWriter out,
                    String pgTitle,
                    String userID,
                    String itemID,
                    RecommendationList iList) {
    int nRecs = iList.getNumberOfRecommendations();
    int iRow = 0;
    headerHtml(out, pgTitle);
    out.println("<table width=\"90%\" border=\"0\" cellspacing=\"0\" cellpadding=\"0\">");
    out.println("<CAPTION><FONT SIZE=+1>" +
                  pgTitle +
                  " For User ID=" +
                  "<FONT COLOR=\"#FF0000\">" + userID + "</FONT>" +
                  " Item ID =" +
                  "<FONT COLOR=\"#FF0000\">" + itemID + "</FONT>" +
                  "</FONT></CAPTION>");
    out.println("<TR bgcolor=\"#DFDFFF\">");
    out.println("<TH ALIGN=left>Type</TH>");
    out.println("<TH ALIGN=left>Item ID</TH>");
    out.println("<TH ALIGN=left>Rating</TH>");
    out.println("</TR>");

    //String dataSource = (iList.interestDimension).getName();
    for (int recInd=0; recInd < nRecs; recInd++)  {
      Recommendation rec = iList.getRecommendation(recInd);
      ItemDetailData[] attributes = rec.getAttributes();
      if (iRow%2 == 0)
        out.println("<tr bgcolor=\"#FFFFFF\">");
      else
        out.println("<tr bgcolor=\"#FFFF80\">");

      out.println("<td width=\"40%\">" + attributes[0].getValue() + "</td>"); //type
      out.println("<td width=\"20%\">" + attributes[1].getValue() + "</td>"); //ID
      //Truncate the attribute value
      String attrVal = attributes[2].getValue();
      try {
        if (attrVal != null) {
          BigDecimal prediction = new BigDecimal( attrVal );
          prediction = prediction.setScale(4, BigDecimal.ROUND_HALF_UP);
          out.println("<td width=\"25%\">" + prediction.toString() + "</td>");
        } else {
          out.println("<td width=\"25%\">" + attrVal + "</td>");
        }
      } catch(Exception numExp) {
        out.println("<td width=\"25%\">" + attrVal + "</td>");  //prediction
      }
      //out.println("<td width=\"20%\">" + dataSource + "</td>");
      out.println("</tr>");
      iRow++;
    }
    out.println("</table>");
    footerHtml(out);
  }

  // non-i18n complied version
  public static ResourceBundle getMessageBundle() {
    //Get the bundle
    return ResourceBundle.getBundle(REDemoConstants.REAPIDEMO_RESOURCE_BUNDLE);
  }

/* i18n complied version
  public static ResourceBundle getMessageBundle(ServletRequest request) {
    //Get the bundle
    return ResourceBundle.getBundle(REDemoConstants.REAPIDEMO_RESOURCE_BUNDLE,
                                    determineLocale(request));
  }

  public static Locale determineLocale(ServletRequest request) {
    return CaboHttpUtils.determineLocale(request);
  }
*/

  public static String getStackTraceAsString(Throwable t) {
    //Retutns the localized message of the exception
    if (t.getLocalizedMessage() != null)
      return t.getLocalizedMessage();
    else
      return null;
      //return DebugUtils.getStackTraceAsString(t);
  }

  /**
   * Helper method to format the bundle string with the passed-in arguments.
   * <p>
   * @param msg the bundle string.
   * @param args the arguments.
   * @return the formated string.
   */
  public static String formatMsg(String msg, String[] args) {
    String formatMsg = null;
    if (args != null)
      formatMsg = MessageFormat.format(msg, args);
    else
      formatMsg = msg;
    return formatMsg;
  }
}
