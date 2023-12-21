
// Copyright (c) 2001 Oracle
package oracle.dmt.op.re.reapidemo.resource;

import java.util.ListResourceBundle;

public class REDemoBundle extends ListResourceBundle implements REDemoBundleKeys {

	public Object[][] getContents() {
    	return contents;
	}
	static final Object[][] contents = {
    // LOCALIZE THIS
    //Informative messages
    { MSG_CREATE_SESSION_SUCCESS, "REAPI Session created successfully. Now you can continue with various Personalization actions on the left. To end this session, select closeSession" },
    { MSG_CREATE_PROXY_SUCCESS, "REProxyRT object created successfully" },
    { MSG_DESTROY_PROXY_SUCCESS, "REProxyRT object destroyed successfully" },
    { MSG_DESTROY_ALLPROXY_SUCCESS, "All REProxyRT objects destroyed successfully" },
    { MSG_ADD_ITEMS_SUCCESS, "{0} item(s) added successfully to the user profile" },
    { MSG_REMOVE_ITEMS_SUCCESS, "{0} item(s) removed successfully  from the user profile" },
    { MSG_VISTOR_TO_CUSTOMER_SUCCESS, "Visitor {0} changed to customer successfully" },
    { MSG_CLOSE_SESSION_SUCCESS, "REAPI Session of the user {0} closed successfully" },
    { MSG_NO_RATING_RESULT, "No rating(s) available for the specified item(s)" },
    { MSG_CHECK_INPUT_PARAM, "Check your input parameters and try again!" },
    { MSG_NO_RECOMMENDATION, "No recommendations available.  Please adjust the settings and try again" },

    //Error or exception messages
    { ERR_NO_PROXY_AVAILABLE, "No REProxyRT objects available, please create a REProxyRT instance: " },
    { ERR_CREATE_PROXY_FAILURE, "Following execption occured while create proxy: " },
    { ERR_DESTROY_PROXY_FAILURE, "Following execption occured while destroy proxy: " },
    { ERR_CREATE_SESSION_FAILURE, "Following execption occured while create Session: " },
    { ERR_ID_DATA_NO_SES_CREATED, "Please create a session before executing the sessionful methods: " },
    { ERR_ID_DATA_INVALID_USED_ID, "Invalid Used Id, please enter a valid user id: " },
    { ERR_RECOMMEND_TOP_N_FAILURE, "Following exeception occured while recommend top items: " },
    { ERR_RECOMMEND_BOTTOM_N_FAILURE, "Following exeception occured while recommend bottom items: " },
    { ERR_RECOMMEND_FROM_HP_FAILURE, "Following exeception occured while recommend from hotpicks: " },
    { ERR_RECOMMEND_XSELL_FOR_ITEMS_FAILURE, "Following exeception occured while recommend crosssell for items: " },
    { ERR_RECOMMEND_XSELL_FROM_HP_FAILURE, "Following exeception occured while recommend crosssell from hotpicks: " },
    { ERR_FIND_SIMILAR_ITEMS_FAILURE, "Following exeception occured while find similar items: " },
    { ERR_SELECT_FROM_HP_FAILURE, "Following exeception occured while select from hotpicks: " },
    { ERR_ADD_ITEMS_FAILURE, "Following exeception occured while add items: " },
    { ERR_RATE_ITEMS_FAILURE, "Following exeception occured while rate items: " },
    { ERR_REMOVE_ITEMS_FAILURE, "Following exeception occured while remove items: " },
    { ERR_VISITOR_TO_CUSTOMER_FAILURE, "Following exeception occured while set visitor to customer: " },
    { ERR_CLOSE_SESSION_FAILURE, "Following exeception occured while close session: " },
    { ERR_ENTER_CATEGORIES, "Please enter at least one category for the filtering types: Include categories, exclude categories, subtree categories, level, include items, exclude items, subtree items" },
    { ERR_PARAMETER_REQUIRED, "{0} is a required field, please enter a valid value" },
    //Page titles
    { PG_ERROR_TITLE, "Error - REAPI demo servlets" },
    { PG_SUCCESS_TITLE, "Success - REAPI demo servlets" },
    { PG_CUSTOMER_SESSION_TITLE, "Create Customer Session" },
    { PG_VISITOR_SESSION_TITLE, "Create Visitor Session" },
    { PG_XSELL_FROM_HPICKS_TITLE, "CrossSell for Items from Hotpicks" },
    { PG_FIND_SIMILAR_ITEMS_TITLE, "Find Similar Items" },
    { PG_REC_TOP_N_ITEMS_TITLE, "Recommended Top N Items" },
    { PG_REC_BOTTOM_N_ITEMS_TITLE, "Recommended Bottom N Items" },
    { PG_REC_HOT_PICKS_TITLE, "Recommended Hotpick Items" },
    { PG_REC_XSELL_FOR_ITEMS_TITLE, "Recommended Cross Sell For Items" },
    { PG_SELECT_FROM_HOTPICKS_TITLE, "Select From Hotpicks" },
    { PG_ADD_ITEMS_TITLE, "Add Items" },
    { PG_RATE_ITEMS_TITLE, "Rate Items" },
    { PG_REMOVE_ITEMS_TITLE, "Remove Items" },
    { PG_VISITOR_TO_CUSTOMER_TITLE, "Set Visitor to customer" },
    { PG_CLOSE_SESSION_TITLE, "Closed Session" },
    { PG_USER_ID, "User ID" },
    { PG_ITEM_ID, "Item ID" },
	};
}

