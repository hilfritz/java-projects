package itransport.stm.gis;
import java.io.*;
import java.util.*;
import uk.ac.leeds.ccg.shapefile.*;
import com.linuxense.javadbf.*;
import com.esri.sde.sdk.client.*;

public class ShpLoader{

	private String fileName;

	public ShpLoader(String fileName){
		this.fileName = fileName;
	}

	public void readData() throws Exception{
		Shapefile shp;
		DBFReader dbf;
		try{
			shp = new Shapefile(fileName + ".shp");
			dbf = new DBFReader(new FileInputStream(fileName + ".dbf"));
		}
		catch(Exception e){
			throw new Exception("Cannot read " + fileName);
		}

		if(shp.getShapeType()!=shp.POINT){
			throw new Exception("Shapefile is not of POINT type.");
		}

		SeConnection conn=null;
      	String server = "136.10.1.112";
      	int instance = 5151;
      	String database = "GISDBO";
      	String user = "gisdbo";
      	String password = "gisdbo";

 		try {
			conn = new SeConnection(server, instance, database, user, password); 
		}catch (SeException e) {
			if(!conn.isClosed()) conn.close();
			throw new Exception("Cannot initialise connection.");
		}

		//Create a new table object
		String tableName = null;
		SeTable table = null;
		try {
            	tableName = ("GISDBO.GIS_TM_COUNTING_STN");
			table = new SeTable( conn, tableName );
     		}catch( SeException e ) {
			if(!conn.isClosed()) conn.close();
            	throw new Exception("Cannot initialise sde table.");
      	}  

      	//Define the column type, size, scale, etc for the base table.
		SeColumnDefinition[] colDefs;
		colDefs = new SeColumnDefinition[dbf.getFieldCount()];
		DBFField field;
		int type;
		int precision;
		int scale;
		for(int i=0;i<dbf.getFieldCount();i++)
		{
			field = dbf.getField(i);
			//System.out.println(field.getName() + "|" + field.getDataType());

			if(field.getDataType() == DBFField.FIELD_TYPE_N || field.getDataType() == DBFField.FIELD_TYPE_F){
				//all number type columns will be treated as double
				//and assign a fix precision(18)
				//to avoid sde exception
				type = SeColumnDefinition.TYPE_DOUBLE;
				precision = 18;
				scale = field.getDecimalCount();
			}
			else if(field.getDataType() == DBFField.FIELD_TYPE_C){
				type = SeColumnDefinition.TYPE_STRING;
				precision = field.getFieldLength();
				scale = field.getDecimalCount();
			}
			else if(field.getDataType() == DBFField.FIELD_TYPE_D){
				type = SeColumnDefinition.TYPE_DATE;
				precision = field.getFieldLength();
				scale = field.getDecimalCount();
			}
			else{
				if(!conn.isClosed()) conn.close();
				throw new Exception("Unrecognised column type.");
			}
			colDefs[i] = new SeColumnDefinition(new String(field.getName()), type, precision, scale, true);
		}
      	
		SeLayer islandLayer = new SeLayer(conn, "GISDBO.GIS_ISLAND", "SHAPE");

      	//Create the base table
		SeRegistration registration = null;
      	try {
      		table.create(colDefs, "DEFAULTS");
			SeLayer layer = new SeLayer(conn);
     		 	//Define the attributes of the spatial column
     	 		layer.setSpatialColumnName("SHAPE");
			layer.setTableName(tableName);
			//This table accept point shape only
			layer.setShapeTypes(SeLayer.SE_POINT_TYPE_MASK);
			double[] gridSize = islandLayer.getGridSizes();
			//System.out.println(gridSize[0] + " " + gridSize[1] + " " + gridSize[2] + "<br>");
      		layer.setGridSizes(gridSize[0], gridSize[1], gridSize[2]);
	      	//layer.setDescription("TM Counting Stn");
			double[] extent = shp.getBounds();
			//the extent we got is minx, miny, maxx, maxy
	      	layer.setExtent(new SeExtent(extent[0],extent[1],extent[2],extent[3]));
			//System.out.println(extent[0] + " " + extent[1] + " " + extent[2] + " " + extent[3]);
      		layer.setCoordRef(islandLayer.getCoordRef());
	      	layer.create(3,0);

			//Retrieve the table's registration.
			//Update the table's registration to give it an ArcSDE maintainedrow id.

	      	registration = new SeRegistration( conn, tableName);
			registration.setRowIdColumnName("OBJECTID");
			registration.setRowIdColumnType(SeRegistration.SE_REGISTRATION_ROW_ID_COLUMN_TYPE_SDE);
			//registration.setMultiVersion(true); // make version
			registration.alter();
		
			//grant select access to gisopr
			table.grantAccess(1000,false,"gisopr");

      	} catch ( SeException e ) {
      		if( SeError.SE_TABLE_EXISTS !=  e.getSeError().getSdeError() ){
				if(!conn.isClosed()) conn.close();
            		throw new Exception("Cannot create sde table" + e);
			}
      	}

		/*
		try{	
      		registration = new SeRegistration( conn, tableName);
			registration.setMultiVersion(false); // unregister as versioned
			registration.alter();
	      } catch ( SeException e ) {
			if(!conn.isClosed()) conn.close();
      		throw new Exception("Unable to unregister sde table." + e);
      	}*/
		
		SeInsert insert = null;
		Vector insertedSeObjectId = new Vector();
		try{
			Vector columnsV = new Vector();
			SeColumnDefinition[] tblColumns = table.describe();
			String dbfName;
			for(int i=0;i<dbf.getFieldCount();i++){
				dbfName= new String(dbf.getField(i).getName());
				for(int j=0;j<tblColumns.length;j++){
					if(dbfName.equals(tblColumns[j].getName())){
						columnsV.add(dbfName);
						break;
					}
				}
			}
			String[] columns = new String[columnsV.size() + 1];// add 1 for shape field
			for(int i=0;i<columnsV.size();i++){
				columns[i] = (String)columnsV.elementAt(i);
			}
			columns[columns.length-1] = "SHAPE";
          		insert = new SeInsert(conn);
			insert.intoTable(tableName,columns);
      	    	insert.setWriteMode(true);
            	SeRow row = insert.getRowToSet();
	          	SeShape sePt = null;
			ShapePoint pt;
			int tblColIdx = -1, dbfColIdx = -1, shpColIdx = columns.length-1;
      		Object[] rowObjects;
			int i = 0;
      		while((rowObjects = dbf.nextRecord()) != null) {

				tblColIdx = -1;
				dbfColIdx = -1;			
			
				pt = (ShapePoint)shp.getShape(i);
				//System.out.println(pt.x + " " + pt.y + "<br>");
				sePt = new SeShape(islandLayer.getCoordRef());
				SDEPoint[] ptArray = new SDEPoint[1];
				ptArray[0] = new SDEPoint(pt.x,pt.y);
				sePt.generatePoint(1, ptArray);

				//find the right col idx in sdeTable to insert into
				for(int k=0;k<dbf.getFieldCount();k++)
				{	
					for(int j=0;j<columns.length;j++){
						if(columns[j].equals(new String(dbf.getField(k).getName()))){
							dbfColIdx = k;
							tblColIdx = j;	
							break;
						}
					}

					if(tblColIdx>-1 && dbfColIdx>-1){
						if(colDefs[tblColIdx].getType()==SeColumnDefinition.TYPE_INTEGER){
							row.setInteger(tblColIdx, (Integer)rowObjects[dbfColIdx]);
						}	
						else if(colDefs[tblColIdx].getType()==SeColumnDefinition.TYPE_DOUBLE){
							row.setDouble(tblColIdx, (Double)rowObjects[dbfColIdx]);
						}
						else if(colDefs[tblColIdx].getType()==SeColumnDefinition.TYPE_STRING){
							row.setString(tblColIdx, (String)rowObjects[dbfColIdx]);
						}
						else if(colDefs[tblColIdx].getType()==SeColumnDefinition.TYPE_DATE){
							row.setTime(tblColIdx, (Calendar)rowObjects[dbfColIdx]);
						}
						else{
							throw new Exception("Unrecognised column type.");
						}
					}
				}
				row.setShape(shpColIdx, sePt);
				insert.execute();
				insertedSeObjectId.add(insert.lastInsertedRowId());
				i++;
				//System.out.println("inserted row : " + i);
			}
			if(i==0){
				throw new Exception("No records in shapefile.");
			}
     		}
		catch(SeException e){
			throw new Exception("Error while inserting data.");
		}
		finally {
          		
	          try {
				//Making sure the insert stream is closed.
				insert.flushBufferedWrites();
          			insert.close();
				insert = null;

				//construct a inserted IDs string to be used for delete operation's where clause
				String ObjIDs = "";
				for(int i=0; i<insertedSeObjectId.size(); i++){
					if(i>0)
						ObjIDs += ",";
					ObjIDs += ((SeObjectId)insertedSeObjectId.elementAt(i)).longValue();
				}
				if(!ObjIDs.equals("")){
					SeDelete delete = null;
					delete = new SeDelete(conn);
					delete.fromTable(tableName, "OBJECTID NOT IN (" + ObjIDs + ")");
				}

				table = null;
				registration = null;
				//Close connection
				conn.close();
				/*
				conn = null;
				conn = new SeConnection(server, instance, database, user, password);
      			registration = new SeRegistration( conn, tableName);
				registration.setMultiVersion(true); // make version
				registration.alter();
				conn.close();*/
				conn = null;
			}
			catch(SeException e){
				if( SeError.SE_NO_ROWS_DELETED !=  e.getSeError().getSdeError() ){
					if(!conn.isClosed()) conn.close();
					// throw new Exception(e);
                                        e.printStackTrace();
				}
			}
 		}
	}
}
