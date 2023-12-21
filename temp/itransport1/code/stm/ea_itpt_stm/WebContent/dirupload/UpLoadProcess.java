package dirupload;

import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.File;
import java.io.FileInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectInputStream;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class UpLoadProcess extends Thread 
{
	//public static String UPLOAD_URL = "http://136.10.1.162/j2ee/servlet/";
	public static String UPLOAD_URL = "http://localhost:8080/stm/itransport/";
	//public static String UPLOAD_URL = "http://stm.itransport/j2ee/itransport/";
	ListTableModel model;
	String newline="\n";
	String upLoadType;
	
	public UpLoadProcess(ListTableModel p_model,String p_uploadtype) 
	{
		model=p_model;
		upLoadType=p_uploadtype;
	}

	public void run() 
	{
	    URL url=null;
	    String fileName,fileNameOnServer;
	    String fileExt;
	    boolean replace=false;
	    boolean isExist=false;
	    int sInd,eInd;
	    String surveydate;
	
	    //begin uploading
	    FileChooser.openButton.setEnabled(false);
	    FileChooser.uploadButton.setEnabled(false);
	    FileChooser.clearButton.setEnabled(false);
	
	    //remove current log and uploading status
	    FileChooser.log.setText("");
	    for (int i = 0; i <= model.getRowCount() - 1; i++) 
	    {
	    	model.setValueAt("",i,3);
	        model.setValueAt(String.valueOf(i+1),i,4);
	    }
	
	    //FileChooser.log.paint(FileChooser.log.getGraphics());
	    //FileChooser.table.paint(FileChooser.table.getGraphics());

	    for (int i = 0; i <= model.getRowCount() - 1; i++) 
	    {
        	fileName = (String)model.getValueAt(i,0);

        	sInd=fileName.lastIndexOf("\\")+1;
        	eInd=fileName.length();

        	fileName=fileName.substring(sInd,eInd);

        	//Change file name for use in server (Unix)

        	fileNameOnServer=fileName.replace(' ','_');

        	int ret=checkFileExist(fileNameOnServer,upLoadType);
        	if(ret==0)
            	isExist=true;
        	else if (ret==1)
            	isExist=false;
        	else
        		return;  //error in connection with servlet

        	if(model.getValueAt(i,1).toString().equals("true"))
            	replace=true;
        	else
        		replace=false;

        	try 
        	{
               if(upLoadType.equals("TRAVEL"))
               {
                 //synchronized{

                     surveydate="";

                     surveydate=model.getValueAt(i,2).toString();
                     if(surveydate=="")
                     {
                       JOptionPane.showMessageDialog(null,"Please input survey date for "+fileName);
                       break;
                     }

                     try
                     {
                       SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yy");
                       Date dt=sd.parse(surveydate);
                     }
                     catch(Exception eDate)
                     {
                       JOptionPane.showMessageDialog(null,eDate.getMessage());
                       break;
                     }

                     url = new URL(UPLOAD_URL + "Servlet1?"+
                             "filename="+fileNameOnServer+"&uploadtype="+upLoadType+
                             "&replace="+String.valueOf(replace)+"&surveydate="+surveydate+
                             "&isexist="+String.valueOf(isExist));
               }
               else
               {
            	   url = new URL(UPLOAD_URL + "Servlet1?"+
                             "filename="+fileNameOnServer+"&uploadtype="+upLoadType+
                             "&replace="+String.valueOf(replace)+
                             "&isexist="+String.valueOf(isExist));
               }
        	}
            catch (Exception eURL) 
            {
               FileChooser.log.append("URL Exception 111:" + eURL.getMessage()+"\n");
               FileChooser.uploadButton.setEnabled(true);
               return;
            }
            
            try 
            {
               //Send request to Servlet
               //URLConnection con = url.openConnection();
               //con.setRequestMethod("POST");
               HttpURLConnection con = (HttpURLConnection) url.openConnection();
               con.setRequestProperty("Content-Type", "application/octet-stream");
               //con.setRequestProperty ("Content-Type", "text/plain");
               //con.setRequestProperty ("Content-Type", "text/html");
               con.setRequestMethod("POST");
               con.setDoOutput(true);
               con.setDoInput(true);
               con.setUseCaches(false);
               con.setDefaultUseCaches(false);

               //prompt File No
               FileChooser.log.append("--------------------------------------------Processing Seq No. "+String.valueOf(i+1)+"--------------------------------------------\n");

               //send data to server
               if(!isExist||replace)
               {
            	   double COMPLETE_PERECENTAGE = 100d;
            	   FileInputStream inf = new FileInputStream( (String) FileChooser.table.getValueAt(i, 0));
            	   File f = new File((String) FileChooser.table.getValueAt(i, 0));
            	   long length = f.length();
            	   FileChooser.log.append("File size = " + length + "bytes \n");

            	   DataInputStream inby = new DataInputStream(inf);
            	   DataOutputStream outby = new DataOutputStream(con.getOutputStream());

            	   byte[] buffer = new byte[1024];
            	   int len=0;
            	   double totalLen = 0;
            	   while ((len=inby.read(buffer)) > 0) 
            	   {
            		   totalLen = totalLen + len;
            		   int percentage = (int) Math.floor(((double) totalLen / (double) length) * COMPLETE_PERECENTAGE);
            		   FileChooser.log.append("Uploading " + percentage + " %\n");

            		   outby.write(buffer,0,len);
            	   }
            	   inby.close();
            	   outby.flush();
            	   outby.close();
               }

               //getMessage from servlet
               getMsgfrmServlet(fileName,i,con);

             }
             catch(Exception ef)
             {
               FileChooser.log.append("URL Exception :" + ef.getMessage()+"\n");
             }

	    }

	  //finish uploading
	  FileChooser.openButton.setEnabled(true);
	  FileChooser.uploadButton.setEnabled(true);
	  FileChooser.clearButton.setEnabled(true);

	}

	public void getMsgfrmServlet(String fileName, int row, HttpURLConnection con)
	{
		try
		{
	      BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
	      String temp=in.readLine();
	      String status="";
	      while(temp!=null)
	      {
	    	  if (!temp.equals(""))
	    	  {
			      /*
			       SUCC---successful
			       FAIL---failed
			       FEOS---file exists on the server
			       FEOD---file exists on the database
			       VIRU---Virus is found in the file
			       FFIW---File format is wrong
			       REMV---File is removed from the server
			      */

		          if (temp.equals("SUCC"))
		          {
		        	  if(status.equals("E1"))
		        		  model.setValueAt("Found in the server", row, 3);
		        	  else if(status.equals("E2"))
		        		  model.setValueAt("Found in the database", row, 3);
		        	  else
		        	  {
		        		  model.setValueAt("Successful", row, 3);
		        		  FileChooser.log.append("Uploading "+fileName+" is successful"+newline);
		        	  }
		          }
		          else if (temp.equals("FAIL"))
		          {
		        	  if(status.equals("V1"))
		        		  model.setValueAt("Virus Found", row, 3);
		        	  else
		        	  { 
		        		  model.setValueAt("Failed", row, 3);
		        		  FileChooser.log.append("Uploading "+fileName+" is failed"+newline);
		        		  FileChooser.log.append("Please check the file "+newline);
		        	  }
		          }
		          else if (temp.equals("FEIS"))
		          {
		        	  FileChooser.log.append("File "+fileName+" exists in the server"+ newline);
		        	  status="E1";
		          }
		          else if (temp.equals("FEID"))
		          {
		        	  FileChooser.log.append("File "+fileName+" exists in the database"+ newline);
		        	  status="E2";
		          }
		          else if (temp.equals("FFIW"))
		          {
		        	  FileChooser.log.append("File "+fileName+" format is wrong"+ newline);
		          }
		          else if (temp.equals("VIRU"))
		          {
		        	  FileChooser.log.append("Virus is found in file "+fileName+ newline);
		        	  status="V1";
		          }
		          else if (temp.equals("FUPS"))
		        	  FileChooser.log.append("File "+fileName+" has been uploaded to the server "+ newline);
		          else if (temp.equals("FUPD"))
		        	  FileChooser.log.append("File "+fileName+" has been uploaded to the database "+ newline);
		          else if (temp.equals("REMV"))
		        	  FileChooser.log.append("File "+fileName+" has been removed from the server "+ newline);
		          else
		        	  FileChooser.log.append(temp + newline);
	    	  }
	    	  temp = in.readLine();
	      }
	      in.close();
      }
      catch(Exception e)
      {
        FileChooser.log.append(e.getMessage()+newline);
      }
      //FileChooser.log.paint(FileChooser.log.getGraphics());
      //FileChooser.table.paint(FileChooser.table.getGraphics());
   }

   public int checkFileExist(String fileName,String UpLoadType)
   {
   		//Check whether the file exists in the server
	   URL url;

	   try
	   {
		   url = new URL(UPLOAD_URL + "Servlet1?filename="+fileName+"&uploadtype="+UpLoadType);

		   HttpURLConnection con = (HttpURLConnection) url.openConnection();

	       //URLConnection con = url.openConnection();
	       con.setRequestProperty ("Content-Type","application/octet-stream");
	       con.setRequestMethod("GET");
	       con.setDoOutput(true);
	       con.setDoInput(true);
	       con.setUseCaches(false);
	       con.setDefaultUseCaches(false);

	       //get data from servlet
	       ObjectInputStream inObj = new ObjectInputStream(con.getInputStream());
	       String str=(String)inObj.readObject();
	       if(str.equals("true"))
	       {
	         inObj.close();
	         return(0);
	       }
	       else
	       {
	         inObj.close();
	         return(1);
	       }
	   }
	   catch(Exception e)
	   {
		   FileChooser.log.append("URL Exception: " + e.getMessage());
		   return(2);
	   }
   }
}
