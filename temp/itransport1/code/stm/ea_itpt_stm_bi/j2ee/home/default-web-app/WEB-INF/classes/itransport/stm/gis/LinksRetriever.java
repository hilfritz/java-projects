package itransport.stm.gis;
import com.esri.sde.sdk.client.*;
import java.io.*;
import java.util.*;

public class LinksRetriever{

	public void getLinks(String[] closestStartLink, String[] closestEndLink, SeQuery query, SeConnection conn, Vector linksList, String linkIds, int dir) throws Exception{

		if(closestStartLink[1].equals(closestEndLink[1]) && closestStartLink[2].equals(closestEndLink[2])){
			//linksList.add(linkIds + "," + closestStartLink[0]);
			if(dir == 1)
				linksList.add(linkIds + "," + closestStartLink[0]); // append to back
			else
				linksList.add(closestStartLink[0] + "," + linkIds); // append to front
			return;
		}

		SeRow row;
		boolean getNextLink = true;
		String[] tmpLink = closestStartLink;
		////String linkIds;
		if (!linkIds.equals("") && linkIds != null){
			if(dir == 1)
				linkIds += ","; // append to back
			else
				linkIds = "," + linkIds; // append to front
		}

		if(dir == 1)
			linkIds += closestStartLink[0]; // append to back
		else
			linkIds = closestStartLink[0] + linkIds; // append to front

		//out.println(closestStartLink[0]);
		String sql;
		int cnt;
		while(getNextLink){
			query = new SeQuery( conn );
			sql = "Select link_id, fnode, tnode, roadcode from GISDBO.GIS_Carriageway where " +
				"Roadcode = '" + tmpLink[3] + "' and link_id not in (" + linkIds + ")";
			if(dir == 1)
				sql += " and ((Fnode = " + tmpLink[2] + " and Tnode <> " + tmpLink[1] + " and (Mod(link_id,4) = 0 or Mod(link_id,4) = 2)) or " +
					"(Tnode = " + tmpLink[2] + " and Fnode <> " + tmpLink[1] + "  and (Mod(link_id,4) = 1 or Mod(link_id,4) = 3)))";
			else
				sql += " and ((Fnode = " + tmpLink[1] + " and Tnode <> " + tmpLink[2] + " and (Mod(link_id,4) = 1 or Mod(link_id,4) = 3)) or " +
					"(Tnode = " + tmpLink[1] + " and Fnode <> " + tmpLink[2] + "  and (Mod(link_id,4) = 0 or Mod(link_id,4) = 2)))";
			
			query.prepareSql(sql);
      		query.execute();
			row = query.fetch();
			if(row == null){
				getNextLink = false;
			}
			cnt = 0;
			while(row != null){
				tmpLink = new String[4];
				tmpLink[0] = (row.getInteger(0)).toString();
				if(Integer.parseInt(tmpLink[0])%4 == 1 || Integer.parseInt(tmpLink[0])%4 == 3){
					tmpLink[1] = (row.getInteger(2)).toString();
					tmpLink[2] = (row.getInteger(1)).toString();
				}
				else{
					tmpLink[1] = (row.getInteger(1)).toString();
					tmpLink[2] = (row.getInteger(2)).toString();
				}
				tmpLink[3] = row.getString(3);
				if(tmpLink[1].equals(closestEndLink[1]) && tmpLink[2].equals(closestEndLink[2])){
					//end link reached
					getNextLink = false;
				}

				row = query.fetch();
				if ((row == null && cnt == 0)){
					//only one connected links
					//linkIds += "," + tmpLink[0];
					if(dir == 1)
						linkIds += "," + tmpLink[0]; // append to back
					else
						linkIds = tmpLink[0] + "," + linkIds; // append to front
				}
				else if (row == null && cnt > 0){
					//no more connected links
					getLinks(tmpLink, closestEndLink, query, conn, linksList, linkIds, dir);
					linkIds = null;
					getNextLink = false;
				}
				else{
					//has more connected links
					cnt ++;
					//linksList.add(linkIds);
					//linkIds = tmpLink[0];
					////linksList.add(linkIds);
					getLinks(tmpLink, closestEndLink, query, conn, linksList, linkIds, dir);
					getNextLink = false;
				}
			}
			query.close();
		}
		if(linkIds != null){
			linksList.add(linkIds);
			//linkIds = null;
		}
		return;
	}
}