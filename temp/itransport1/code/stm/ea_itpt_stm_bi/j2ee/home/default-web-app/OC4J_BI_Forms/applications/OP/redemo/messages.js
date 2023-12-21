function log(msg)
{
  top.msgFrame.document.clear();
  top.msgFrame.document.write(msg+"<BR>");
}


function logCreateSess()
{
  cmtCreatSessn = 'To create a session, select a User Type, enter User ID and App Session ID, then click Create Session.';
  log(cmtCreatSessn);
}

function logRecommTopN()
{
  cmtRecommTopN = 'To make top N recommendations, enter # of items, select all options, and click Recommend Top N.';
  log(cmtRecommTopN);
}

function logRecommBottomN()
{
  cmtRecommTopN = 'To make bottom N recommendations, enter # of items, select all options, and click Recommend Bottom N.';
  log(cmtRecommTopN);
}

function logRecommHP()
{
  cmtRecommHP = 'To make recommendations from hot picks, enter # of items, select all options, and click Recommend Hot Picks.';
  log(cmtRecommHP);
}

function logRecommXSell4Item()
{
  cmtRecommHP = 'To recommend Cross-Sell for an item, enter # of items, select all options, and click Recommend Cross-Sell for Items.';
  log(cmtRecommHP);
}

function logAddItem()
{
  cmtAddItem = 'To add an item, select options, enter item ID and value, then click Add Item.';
  log(cmtAddItem);
}

function logAddItems()
{
  cmtAddItem = 'To add items, select options, enter item details, and put them in the list one by one. When finished, click Add Items.';
  log(cmtAddItem);
}

function logRateItem()
{
  cmtRateItem = 'To rate an item, select options, enter item ID, then click Rate Item.';
  log(cmtRateItem);
}

function logRateItems()
{
  cmtRateItem = 'To rate items, select options, enter item info, and put them in the list one by one. When finished, click Rate Items.';
  log(cmtRateItem);
}

function logRemoveItems()
{
  cmtRemoveItems = 'To remove items, select options, enter item info, and put them in the list one by one. When finished, click Remove Items.';
  log(cmtRemoveItems);
}

function logFindSimilarItems()
{
  cmtFindSimilarItems = 'To find similar items, select options, specify the item, then click Find Similar Items.';
  log(cmtFindSimilarItems);
}

function logSelectFromHotPicks()
{
  cmtSelectFromHotPicks = 'To select from hot picks, enter # of items, select all options, and click Select from Hot Picks.';
  log(cmtSelectFromHotPicks);
}

function logSetVisitorToCustomer()
{
  cmtSetVisitorToCustomer = 'To set visitor to customer, click Set Visitor to Customer.';
  log(cmtSetVisitorToCustomer);
}

function logCloseSess()
{
  cmtCloseSessn = 'To close the session, click Close Session.';
  log(cmtCloseSessn);
}

function logRecommTopN_sl()
{
  cmtRecommTopN_sl = 'To make top N recommendations for sessionless, User Type and ID must be specified before clicking Recommend Top N.';
  log(cmtRecommTopN_sl);
}

function logRecommBottomN_sl()
{
  cmtRecommTopN = 'To make bottom N recommendations for sessionless, User Type and ID must be specified before clicking Recommend Bottom N.';
  log(cmtRecommTopN);
}

function logRecommHP_sl()
{
  cmtRecommHotpick_sl = 'To make recommendations from hot picks for sessionless, User Type and ID must be specified before clicking Recommend Hot Picks.';
  log(cmtRecommHotpick_sl);
}

function logRecommXSell4Item_sl()
{
  cmtRecommHP = 'To recommend Cross-Sell for an item in sessionless, User Type and ID must be specified before clicking Recommend Cross-Sell for Items.';
  log(cmtRecommHP);
}

function logAddItem_sl()
{
  cmtAddItem_sl  = 'To add an item for sessionless, enter User Type and ID, Item ID and value, then click Add Item.';
  log(cmtAddItem_sl);
}

function logAddItems_sl()
{
  cmtAddItem = 'To add items for sessionless, enter items one by one, specify User Type and ID, then click Add Items.';
  log(cmtAddItem);
}

function logRateItem_sl()
{
  cmtRateItem_sl = 'To rate an item for sessionless, enter User Type, ID, and Item ID, select options, then click Rate Item.';
  log(cmtRateItem_sl);
}

function logRateItems_sl()
{
  cmtRateItem = 'To rate items for sessionless, enter items one by one, specify User Type and ID, then click Rate Items.';
  log(cmtRateItem);
}

function logRemoveItems_sl()
{
  cmtRemoveItems = 'To remove items for sessionless, enter items one by one, specify User type and ID, then click Remove Items.';
  log(cmtRemoveItems);
}

function logFindSimilarItems_sl()
{
  cmtFindSimilarItems_sl = 'To find similar items, select options, specify the item, specify User Type and ID, then click Find Similar Items.';
  log(cmtFindSimilarItems_sl);
}

function logSelectFromHotPicks_sl()
{
  cmtSelectFromHotPicks = 'To select from hot picks, specify User Type and ID, enter # of items, select all options, and click Select from Hot Picks.';
  log(cmtSelectFromHotPicks);
}

function logRecommXSell()
{
  cmtRecommXSell = 'To recommend cross-sell for items, set the parameters, enter one or more items, then click Recommend Cross-Sell for Items.';
  log(cmtRecommXSell);
}

function logXSellFromHP()
{
  cmtXSellFromHP = 'To find cross-sell from hot picks, set the parameters, enter one or more items, then click Cross-Sell for Items from Hot Picks.';
  log(cmtXSellFromHP);
}

function logSetVisitorToCustomer_sl()
{
  cmtSetVisitorToCustomer = 'To set visitor to customer, enter visitor ID and then click Set Visitor to Customer.';
  log(cmtSetVisitorToCustomer);
}
