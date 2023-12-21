		
/*
* FailureClassExcelReader
*/



//~--- non-JDK imports --------------------------------------------------------

import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

import psdi.app.failure.FailureCodeRemote;
import psdi.app.failure.FailureCodeSetRemote;
import psdi.app.failure.FailureListRemote;
import psdi.app.failure.FailureListSetRemote;
import psdi.mbo.MboConstants;
import psdi.util.MXSession;

//~--- JDK imports ------------------------------------------------------------

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
* This java program is used to read the data from a Excel file and insert into FailureCode and FailureList tables.
* Compatible with JDK 1.3
*
* The start row always from 7
* 
* @author Suharman
* @version 1.0
*/
public class FailureClassExcelReader
{

	/** Creates a new instance of POIExcelReader */
	public FailureClassExcelReader () {}

	/**
	* This method is used to display the Excel content to command line.
	*
	* @param xlsPath
	*/
	public void displayFromExcel (String xlsPath, int startRow, int endRow, String siteid)
	{
		InputStream inputStream = null;
	
		try
		{
			inputStream = new FileInputStream (xlsPath);
		}
		catch (FileNotFoundException e)
		{
			System.out.println ("File not found in the specified path.");
			e.printStackTrace ();
		}
	
		POIFSFileSystem fileSystem = null;

		List failureList = new ArrayList();
		List problemList = new ArrayList();
		List causeList = new ArrayList();
		List remedyList = new ArrayList();

		LinkedNodeList linkedNodeList = new LinkedNodeList("root");
		
		try
		{
			fileSystem = new POIFSFileSystem (inputStream);
			
			HSSFWorkbook      workBook = new HSSFWorkbook (fileSystem);
			HSSFSheet         sheet    = workBook.getSheetAt(0);

			int index = startRow;
			while(index < endRow && sheet != null && sheet.getRow(index) != null)
			{
				HSSFRow row = sheet.getRow(index++);

				if (row == null || row.getRowNum() < startRow || row.getRowNum() > endRow)
					continue;

				//display row number in the console.
				System.out.println ("Row No.: " + row.getRowNum());

				//we limited the cells num to 10
				for(int cellIndex = 0; cellIndex < 10; cellIndex++)
				{
					HSSFCell cell = row.getCell(cellIndex);
					
					if (cell == null)
					{
						continue;
					}

					String cellNoText = "Cell No [" + cell.getCellNum()+"] - ";

					/*
					 * Now we will get the cell type and display the values
					 * accordingly.
					 */
					switch (cell.getCellType())
					{
						/*case HSSFCell.CELL_TYPE_NUMERIC :
						{
							if(DateUtil.isCellDateFormatted(cell)) 
							{
						          System.out.println(cellNoText + "Date value: " + cell.getDateCellValue());
						    } 
							else 
							{
								// cell type numeric.
								System.out.println (cellNoText + "Numeric value: " + cell.getNumericCellValue());
						    }
							
							break;
						}*/
						
						case HSSFCell.CELL_TYPE_STRING :
						{
							// cell type string.
							HSSFRichTextString richTextString = cell.getRichStringCellValue();
							String textString = richTextString.getString();
							System.out.println (cellNoText + "String value: " + textString);

							if (!StringUtils.isEmpty(textString))
							{
								//1st Level
								//Failure class code
								if (cell.getCellNum() == 0)
								{
									failureList.clear();
									problemList.clear();
									causeList.clear();
									remedyList.clear();

									failureList.add(textString);

									linkedNodeList.addNode( new FailureNodeList(textString) );
								}
								//Failure class description
								else if (cell.getCellNum() == 1)
								{
									((FailureNodeList) linkedNodeList.getLastNode()).setDescription(textString);
								}
								//2nd Level
								//Problem Code
								else if (cell.getCellNum() == 2)
								{
									problemList.add(textString);

									linkedNodeList.getLastNode().addNode( new ProblemNodeList(textString) );
								}
								//Problem description
								else if (cell.getCellNum() == 3)
								{
									((ProblemNodeList)linkedNodeList.getLastNode().getLastNode()).setDescription(textString);
								}
								//3rd Level
								//Cause code
								else if (cell.getCellNum() == 4)
								{
									causeList.add(textString);
									
									linkedNodeList.getLastNode().getLastNode().addNode( new CauseNodeList(textString) );
								}
								//Cause description
								else if (cell.getCellNum() == 5)
								{
									((CauseNodeList)linkedNodeList.getLastNode().getLastNode().getLastNode()).setDescription(textString);
								}
								//4rd Level
								//Remedy code
								else if (cell.getCellNum() == 6)
								{
									remedyList.add(textString);
									
									linkedNodeList.getLastNode().getLastNode().getLastNode().addNode( new RemedyNodeList(textString) );
								}
								//Remedy description
								else if (cell.getCellNum() == 7)
								{
									((RemedyNodeList)linkedNodeList.getLastNode().getLastNode().getLastNode().getLastNode()).setDescription(textString);
								}
							}
							break;
						}
				        
						case HSSFCell.CELL_TYPE_BOOLEAN:
						{
					        System.out.println(cellNoText + "Boolean value : " + cell.getBooleanCellValue());
					        break;
						}

						case HSSFCell.CELL_TYPE_FORMULA:
						{
					        System.out.println(cellNoText + "Formula value : " + cell.getCellFormula());
					        break;
						}

						default :
						{
							
							// types other than String and Numeric.
							//System.out.println (cellNoText + "Type not supported.");
							
							break;
						}
					}
				}
			}
		}
		catch (IOException e)
		{
			e.printStackTrace ();
		}
		
		//System.out.println("FailureMap = "+ failureMap);
		//System.out.println("problemMap = "+ problemMap);
		//System.out.println("causeMap = "+ causeMap);

		try
		{
			MXSession mxsession = MXSession.getSession();

	        mxsession.setHost("192.168.30.10");
	        mxsession.setUserName("umh_steria");
	        mxsession.setPassword("steria");
	        mxsession.setSite(siteid);
	        mxsession.connect();
	        
	        /*FailureListSetRemote failureListSetRemote = (FailureListSetRemote)mxsession.getMboSet("FAILURELIST");
	        FailureListRemote failureListRemote = null;
	        failureListRemote = (FailureListRemote) failureListSetRemote.addAtEnd();
	        
	        FailureListRemote.setValue("FAILURECODE", value);*/

	        
			System.out.println("==============================================================================================");
			for(Iterator itr = linkedNodeList.getNodes().iterator(); itr.hasNext(); )
			{
				FailureNodeList failureNodeList = (FailureNodeList) itr.next();
				System.out.println("Failure Node [Key, Description] = [" + failureNodeList.getKey() +", "+ failureNodeList.getDescription()+"] ");
				
				FailureCodeSetRemote failureCodeSetRemote = (FailureCodeSetRemote)mxsession.getMboSet("FAILURECODE");
		        FailureCodeRemote failureCodeRemote = null;
		        failureCodeRemote = (FailureCodeRemote) failureCodeSetRemote.addAtEnd();

		        failureCodeRemote.setValue("FAILURECODE", failureNodeList.getKey().trim());
		        failureCodeRemote.setValue("DESCRIPTION", failureNodeList.getDescription().trim());
		        failureCodeRemote.setValue("ORGID", "LTA");
		        failureCodeRemote.setValue("SITEID", siteid);
		        failureCodeRemote.setValue("EQPT_FAULT", "N");
		        failureCodeSetRemote.save();

		        FailureListSetRemote failureListSetRemote = (FailureListSetRemote)mxsession.getMboSet("FAILURELIST");
		        FailureListRemote failureListRemote = null;
		        failureListRemote = (FailureListRemote) failureListSetRemote.addAtEnd();

		        //failureListRemote.generateAutoKey();
		        //failureListRemote.setFieldFlag("FAILURELIST", MboConstants.READONLY, false);
		        //failureListRemote.setValue("FAILURELIST", "0");

		        failureListRemote.setFieldFlag("FAILURECODE", MboConstants.READONLY, false);
		        failureListRemote.setValue("FAILURECODE", failureNodeList.getKey().trim());

		        failureListRemote.setFieldFlag("TYPE", MboConstants.READONLY, false);
		        failureListRemote.setValue("TYPE", "");

		        failureListRemote.setFieldFlag("PARENT", MboConstants.READONLY, false);
		        failureListRemote.setValue("PARENT", "");

		        failureListRemote.setFieldFlag("ORGID", MboConstants.READONLY, false);
		        failureListRemote.setValue("ORGID", "LTA");
		        
		        failureListRemote.setFieldFlag("SITEID", MboConstants.READONLY, false);
		        failureListRemote.setValue("SITEID", siteid);
		        
		        failureListRemote.setFieldFlag("EQPT_FAULT", MboConstants.READONLY, false);
		        failureListRemote.setValue("EQPT_FAULT", "N");
		        failureListSetRemote.save();

				//2nd level
				if (failureNodeList.getNodes() != null)
				{
					String failureParent = failureListRemote.getString("FAILURELIST");
					System.out.println("    Failure Code Parent = "+ failureParent);

					for(Iterator itr1 = failureNodeList.getNodes().iterator(); itr1.hasNext(); )
					{
						ProblemNodeList problemNodeList = (ProblemNodeList) itr1.next();
						System.out.println("    Problem Node [Key, Description] = [" + problemNodeList.getKey() +", "+ problemNodeList.getDescription()+"] ");

						failureListSetRemote = (FailureListSetRemote)mxsession.getMboSet("FAILURELIST");
				        failureListRemote = null;
				        failureListRemote = (FailureListRemote) failureListSetRemote.addAtEnd();

				        failureListRemote.setFieldFlag("FAILURECODE", MboConstants.READONLY, false);
				        failureListRemote.setValue("FAILURECODE", problemNodeList.getKey().trim());

				        failureListRemote.setFieldFlag("TYPE", MboConstants.READONLY, false);
				        failureListRemote.setValue("TYPE", "PROBLEM");

				        failureListRemote.setFieldFlag("PARENT", MboConstants.READONLY, false);
				        failureListRemote.setValue("PARENT", failureParent);
				        
				        failureListRemote.setFieldFlag("ORGID", MboConstants.READONLY, false);
				        failureListRemote.setValue("ORGID", "LTA");
				        
				        failureListRemote.setFieldFlag("SITEID", MboConstants.READONLY, false);
				        failureListRemote.setValue("SITEID", siteid);
				        
				        failureListRemote.setFieldFlag("EQPT_FAULT", MboConstants.READONLY, false);
				        failureListRemote.setValue("EQPT_FAULT", "N");
				        failureListSetRemote.save();

				        //set description
				        FailureCodeSetRemote failureCode1 = (FailureCodeSetRemote)mxsession.getMboSet("FAILURECODE");
				        failureCode1.setWhere("SITEID = '" + siteid +"' AND FAILURECODE = '"+ problemNodeList.getKey().trim().toUpperCase() +"' ");
				        FailureCodeRemote failureCodeRemote1 = null;
				        for(int i = 0; (failureCodeRemote1 = (FailureCodeRemote)failureCode1.getMbo(i)) != null; i++)          
		                {
				        	failureCodeRemote1.setValue("DESCRIPTION", problemNodeList.getDescription().trim(), 11L);
		                }
				        failureCode1.save();

						if (problemNodeList.getNodes() != null)
						{
							String problemParent = failureListRemote.getString("FAILURELIST");
							System.out.println("       Problem Code Parent = "+ problemParent);

							for(Iterator itr2 = problemNodeList.getNodes().iterator(); itr2.hasNext(); )
							{
								CauseNodeList causeNodeList = (CauseNodeList) itr2.next();
								System.out.println("       Cause Node [Key, Description] = [" + causeNodeList.getKey() +", "+ causeNodeList.getDescription()+"] ");

								failureListSetRemote = (FailureListSetRemote)mxsession.getMboSet("FAILURELIST");
						        failureListRemote = null;
						        failureListRemote = (FailureListRemote) failureListSetRemote.addAtEnd();

						        failureListRemote.setFieldFlag("FAILURECODE", MboConstants.READONLY, false);
						        failureListRemote.setValue("FAILURECODE", causeNodeList.getKey().trim());

						        failureListRemote.setFieldFlag("TYPE", MboConstants.READONLY, false);
						        failureListRemote.setValue("TYPE", "CAUSE");
						        
						        failureListRemote.setFieldFlag("PARENT", MboConstants.READONLY, false);
						        failureListRemote.setValue("PARENT", problemParent);

						        failureListRemote.setFieldFlag("ORGID", MboConstants.READONLY, false);
						        failureListRemote.setValue("ORGID", "LTA");

						        failureListRemote.setFieldFlag("SITEID", MboConstants.READONLY, false);
						        failureListRemote.setValue("SITEID", siteid);

						        failureListRemote.setFieldFlag("EQPT_FAULT", MboConstants.READONLY, false);
						        failureListRemote.setValue("EQPT_FAULT", "N");
						        failureListSetRemote.save();

						        //set description
						        FailureCodeSetRemote failureCode2 = (FailureCodeSetRemote)mxsession.getMboSet("FAILURECODE");
						        failureCode2.setWhere("SITEID = '" + siteid +"' AND FAILURECODE = '"+ causeNodeList.getKey().trim().toUpperCase() +"' ");
						        FailureCodeRemote failureCodeRemote2 = null;
						        for(int i = 0; (failureCodeRemote2 = (FailureCodeRemote)failureCode2.getMbo(i)) != null; i++)          
				                {
						        	failureCodeRemote2.setValue("DESCRIPTION", causeNodeList.getDescription().trim(), 11L);
				                }
						        failureCode2.save();

								if (causeNodeList.getNodes() != null)
								{
									String causeParent = failureListRemote.getString("FAILURELIST");
									System.out.println("          Cause Code Parent = "+ causeParent);

									for(Iterator itr3 = causeNodeList.getNodes().iterator(); itr3.hasNext(); )
									{
										RemedyNodeList remedyNodeList = (RemedyNodeList) itr3.next();
										System.out.println("          Remedy Node [Key, Description] = [" + remedyNodeList.getKey() +", "+ remedyNodeList.getDescription()+"] ");

										failureListSetRemote = (FailureListSetRemote)mxsession.getMboSet("FAILURELIST");
								        failureListRemote = null;
								        failureListRemote = (FailureListRemote) failureListSetRemote.addAtEnd();

								        failureListRemote.setFieldFlag("FAILURECODE", MboConstants.READONLY, false);
								        failureListRemote.setValue("FAILURECODE", remedyNodeList.getKey());

								        failureListRemote.setFieldFlag("TYPE", MboConstants.READONLY, false);
								        failureListRemote.setValue("TYPE", "REMEDY");

								        failureListRemote.setFieldFlag("PARENT", MboConstants.READONLY, false);
								        failureListRemote.setValue("PARENT", causeParent);

								        failureListRemote.setFieldFlag("ORGID", MboConstants.READONLY, false);
								        failureListRemote.setValue("ORGID", "LTA");

								        failureListRemote.setFieldFlag("SITEID", MboConstants.READONLY, false);
								        failureListRemote.setValue("SITEID", siteid);

								        failureListRemote.setFieldFlag("EQPT_FAULT", MboConstants.READONLY, false);
								        failureListRemote.setValue("EQPT_FAULT", "N");
								        failureListSetRemote.save();

								        //set description
								        FailureCodeSetRemote failureCode3 = (FailureCodeSetRemote)mxsession.getMboSet("FAILURECODE");
								        failureCode3.setWhere("SITEID = '" + siteid +"' AND FAILURECODE = '"+ remedyNodeList.getKey().trim().toUpperCase() +"' ");
								        FailureCodeRemote failureCodeRemote3 = null;
								        for(int i = 0; (failureCodeRemote3 = (FailureCodeRemote)failureCode3.getMbo(i)) != null; i++)          
						                {
								        	failureCodeRemote3.setValue("DESCRIPTION", remedyNodeList.getDescription().trim(), 11L);
						                }
								        failureCode3.save();
									}
								}
							}
						}
					}
				}
			}

			mxsession.disconnect();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

	/**
	* The main executable method to test displayFromExcel method.
	*
	* @param args
	*/
	public static void main (String[] args)
	{
		if (args == null || args.length < 3 || !StringUtils.isNumeric(args[1]) || !StringUtils.isNumeric(args[2]))
		{
			System.out.println("FailureClassExcelReader [excel filename] [start row] [end row]");
			System.out.println("Example: POIExcelReader file.xls 1 7");
			System.exit(0);
		}
		
		FailureClassExcelReader poiExample = new FailureClassExcelReader();
		String         xlsPath = args[0];

		//hardcoded
		xlsPath    = "c://workspace2/java-poi/EMAS-Arterial_Template.xls";
		int startRow = !StringUtils.isEmpty(args[1]) ? Integer.parseInt(args[1]) : 0;  
		int endRow = !StringUtils.isEmpty(args[2]) ? Integer.parseInt(args[2]) : 0;
		String siteid = "EA";

		poiExample.displayFromExcel (xlsPath, startRow, endRow, siteid);
	}
}	