package dirupload;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import java.net.*;
//import org.apache.*;
//import javax.servlet.http.HttpSession;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.Cookie;
//import java.util.ArrayList;
//import itransport.stm.MFUResultObject;
//MultipleFileUploading Result Object Class

/*
 Message and code (coming from servlet)
 SUCC---successful
 FAIL---failed
 FEIS---file exists in the server
 FEID---file exists in the database
 VIRU---Virus is found in the file
 FFIW---File format is wrong
*/

public class FileChooser extends JApplet implements ActionListener 
{
    private boolean DEBUG = false;

    private static final String newline = "\n";

    public static JTextArea log;
    public static JTable table;
    public static ListTableModel model;
    public static JButton openButton, uploadButton, clearButton;
    JFileChooser fc;
    JComboBox comboBox = new JComboBox();

    public FileChooser() 
    {
        model=new ListTableModel();
        table= new JTable(model);//new MyTableModel(MAX_UPLOADING_FILES,3));
        //Create the log first, because the action listeners
        //need to refer to it.
        log = new JTextArea(5,20);
        log.setMargin(new Insets(5,5,5,5));
        log.setEditable(false);
        log.setBackground(Color.black);
        log.setForeground(Color.white);

        JScrollPane tableScrollPane = new JScrollPane(table);

        table.setRowSelectionAllowed(true);

        /*
        table.setPreferredScrollableViewportSize(new Dimension(800, 300));
        table.setAutoResizeMode(1);
        TableColumn column = null;
            for (int i = 0; i == 2; i++) {
                column = table.getColumnModel().getColumn(i);
                if (i == 0) {
                    column.setPreferredWidth(500);
                }
                else
                    column.setPreferredWidth(150);
            }
        */
        //JScrollPane logScrollPane = new JScrollPane(log);
        //JScrollPane logScrollPane = new JScrollPane(list);
        JScrollPane logScrollPane1 = new JScrollPane(log);
        logScrollPane1.setPreferredSize(new Dimension(800,300));

        comboBox.addItem("Auto Count Files Uploading");
        comboBox.addItem("Manual Count Files Uploading");
        comboBox.addItem("Travel Time Files Uploading");
        comboBox.addItem("Route Detail Files Uploading");
        comboBox.addItem("GIS Files Uploading");

        comboBox.addActionListener(this);

        //Create a file chooser
        fc = new JFileChooser();
        fc.setMultiSelectionEnabled(true);
        DirFileFilter filter = new DirFileFilter();
        filter.addExtension("txt");
        filter.setDescription("Text Files");
        fc.resetChoosableFileFilters();
        fc.setFileFilter(filter);

        openButton = new JButton("Choose Files...",
                                 createImageIcon("images/Open.gif"));
        openButton.addActionListener(this);

        //Create the save button.  We use the image from the JLF
        //Graphics Repository (but we extracted it from the jar).
        uploadButton = new JButton("UpLoad Files...",
                                 createImageIcon("images/UpLoad.gif"));
        uploadButton.addActionListener(this);
        uploadButton.setEnabled(false);

        clearButton=new JButton("Clear Rows...",
                                 createImageIcon("images/Cut16.gif"));
        clearButton.addActionListener(this);
        clearButton.setEnabled(false);

        //For layout purposes, put the buttons in a separate panel
        JPanel buttonPanel = new JPanel(); //use FlowLayout
        buttonPanel.add(comboBox);
        buttonPanel.add(openButton);
        buttonPanel.add(uploadButton);
        buttonPanel.add(clearButton);

        //Add the buttons and the log to this panel.
        getContentPane().add(buttonPanel, BorderLayout.PAGE_START);
        getContentPane().add(tableScrollPane, BorderLayout.CENTER);
        getContentPane().add(logScrollPane1, BorderLayout.PAGE_END);

    }

    public void actionPerformed(ActionEvent e)
    {
      URL url=null;
      String fileName,fileNameOnServer;
      String fileExt;
      String upLoadType=null;
      boolean replace=false;
      boolean isExist=false;
      int sInd,eInd;

      //Handle comboBox button action.
      if (e.getSource() == comboBox) { //List file types

        DirFileFilter filter = new DirFileFilter();

        if(((String)comboBox.getSelectedItem()).equals("Auto Count Files Uploading"))
        {
          filter.addExtension("txt");
          filter.setDescription("Text Files");
        }
        else if (((String)comboBox.getSelectedItem()).equals("Manual Count Files Uploading"))
        {
          filter.addExtension("jpg");
          filter.addExtension("gif");
          filter.addExtension("xls");
          filter.addExtension("xlsx");

          filter.setDescription("JPG/GIF Images; Excel Files");
        }

        else if(((String)comboBox.getSelectedItem()).equals("Travel Time Files Uploading"))
        {
          filter.addExtension("csv");
          filter.setDescription("csv Files");
        }

        else if(((String)comboBox.getSelectedItem()).equals("Route Detail Files Uploading"))
        {
          filter.addExtension("csv");
          filter.setDescription("csv Files");
        }

        else if(((String)comboBox.getSelectedItem()).equals("GIS Files Uploading"))
        {
          filter.addExtension("dbf");
          filter.addExtension("shp");
          filter.addExtension("shx");

          filter.setDescription("GIS Data Files");
        }

        fc.resetChoosableFileFilters();
        fc.setFileFilter(filter);
      }

      //Handle open button action.
      else if (e.getSource() == openButton) 
      {
       /* test Acrobat
       Runtime rt=Runtime.getRuntime();
       try{
         Process pc=rt.exec("E:\\Program Files\\Adobe\\Acrobat 4.0\\Acrobat\\Acrobat.exe E:\\lds\\document\\bestappfordb.pdf ");
         pc.waitFor();
       }
       catch(Exception ee)
       {
         ee.getMessage();
       }
       return;
       */

       /*
       //test SimpleDateFormat

       SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String st=null;
       Date dt;

       try{
         //st=sdf.parse("67-12-29 00:00:00").toString();
         if (st.length()==0)
           st="OK";
       }
       catch(Exception ex)
       {
         JOptionPane.showMessageDialog(null, st+" exception");
         return;
       }
       JOptionPane.showMessageDialog(null, st);
       return;
        */

        int returnVal = fc.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
          java.io.File[] file = fc.getSelectedFiles();

          if(file.length>0)
          {
            clearButton.setEnabled(true);
            uploadButton.setEnabled(true);
          }
          else
          {
            clearButton.setEnabled(false);
            uploadButton.setEnabled(false);
          }

          log.setText("");
          //model.removeAll();
		  if (model.getRowCount() < 3)
		  {
            for (int i = 0; i < file.length; i++) {
              model.insertRow(file[i].toString(),Boolean.FALSE,"","",String.valueOf(model.getRowCount() + 1));
            }
		  }
        }
        else {
          //log.append("Open command cancelled by user." + newline);
        }

        //Handle Open button action.
      }
      else if (e.getSource() == clearButton)
      {

        while(table.getSelectedRow()>=0)
          model.deleteRow(table.getSelectedRow());
        if(model.getRowCount()==0)
          {
            clearButton.setEnabled(false);
            uploadButton.setEnabled(false);
          }

      }
      else if (e.getSource() == uploadButton) {

        String surveydate="";

        if(((String)comboBox.getSelectedItem()).equals("Auto Count Files Uploading"))
          upLoadType="AUTO";
        else if(((String)comboBox.getSelectedItem()).equals("Manual Count Files Uploading"))
          upLoadType="MANUAL";
        else if(((String)comboBox.getSelectedItem()).equals("Travel Time Files Uploading"))
          upLoadType="TRAVEL";
        else if(((String)comboBox.getSelectedItem()).equals("Route Detail Files Uploading"))
          upLoadType="ROUTE";
        else if(((String)comboBox.getSelectedItem()).equals("GIS Files Uploading"))
          upLoadType="GIS";

        //Files Checking for Manul and GIS uploading
        if (!checkFiles(upLoadType))
        {
          if(upLoadType.equals("MANUAL"))
          {  JOptionPane.showMessageDialog(null, "Each xls file must match a jpg or gif file, and vice verse.");
              return;
          }
          else if(upLoadType.equals("GIS"))
          {
            JOptionPane.showMessageDialog(null, "Each group GIS files are cobmined by shp,dbf,shx files,please check.");
            return;
          }
        }

        //uploading_files:
        UpLoadProcess uploading=new UpLoadProcess(model,upLoadType);
        uploading.start();
     }
    }
    /** Returns an ImageIcon, or null if the path was invalid. */
    protected static ImageIcon createImageIcon(String path) {
        java.net.URL imgURL = FileChooser.class.getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    /**
     * Create the GUI and show it.  For thread safety,
     * this method should be invoked from the
     * event-dispatching thread.
     */
    private static void createAndShowGUI() {

      FileChooser applet = new FileChooser();
      //applet.isStandalone = true;
      //Make sure we have nice window decorations.
      JFrame.setDefaultLookAndFeelDecorated(true);
      JDialog.setDefaultLookAndFeelDecorated(true);

      //Create and set up the window.
      JFrame frame = new JFrame("Multiple Files UpLoading");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      frame.getContentPane().add(applet, BorderLayout.CENTER);
      frame.pack();

      applet.init();
      applet.start();

      frame.setSize(800,600);
      frame.setVisible(true);

    }

    public String getFileName(String file)
    {
      if(file==null)
        return(null);
      int sind,eind;
      sind=file.lastIndexOf("\\")+1;
      eind=file.lastIndexOf(".");
      return(file.substring(sind,eind));
    }

    public String getFileExt(String file)
    {
      if(file==null)
        return(null);
      int sind,eind;
      sind=file.lastIndexOf(".")+1;
      eind=file.length();
      return(file.substring(sind,eind));
    }

    public boolean checkFiles(String upLoadType)
    {
      String fileName,fileName1,fileName2;

      String ext1="";
      String ext2="";

      int match1=0,match2=0;

      List MatchFiles =new List();

      int matchList=0;

      if(upLoadType.equals("MANUAL"))
      {
        if (model.getRowCount() % 2 >0)
        {
          //commented by lds on 16-Dec-04 for data uploading
          //return (false);
        }
        else {
          for (int i = 0; i <= model.getRowCount() - 1; i++) {
            fileName = (String) model.getValueAt(i, 0);
            fileName1 = getFileName(fileName);
            matchList = 0;
            for (int k = 0; k <= MatchFiles.getItemCount() - 1; k++) {
              if (fileName1.equals(MatchFiles.getItem(k)))
                matchList = 1;
            }
            if (matchList == 0)
              MatchFiles.add(fileName1);
            else
              continue;

            ext1 = getFileExt(fileName);

            match1 = 0;


            //added on 16-Dec-2004 for data uploading (only excel file)
            match1=1;

            /*
            for (int j = i + 1; j <= model.getRowCount() - 1; j++) {
              fileName = (String) model.getValueAt(j, 0);
              fileName2 = getFileName(fileName);
              ext2 = getFileExt(fileName);

              if (fileName1.equals(fileName2)) {
                if (ext1.equalsIgnoreCase("JPG") && ext2.equalsIgnoreCase("XLS") ||
                    ext1.equalsIgnoreCase("XLS") && ext2.equalsIgnoreCase("JPG") ||
                    ext1.equalsIgnoreCase("GIF") && ext2.equalsIgnoreCase("XLS") ||
                    ext1.equalsIgnoreCase("XLS") && ext2.equalsIgnoreCase("GIF")) {
                  match1 = 1;
                  break;
                }
              }
            }
            */


            if (match1 == 0)
              return (false);
          }
        }
      }
     else if(upLoadType.equals("GIS"))
     {
        for (int i = 0; i <= model.getRowCount() - 1; i++) {
          fileName = (String)model.getValueAt(i,0);
          fileName1=getFileName(fileName);

          matchList=0;

          for(int k=0;k<=MatchFiles.getItemCount()-1;k++) {
            if(fileName1.equals(MatchFiles.getItem(k)))
              matchList=1;
          }
          if(matchList==0)
            MatchFiles.add(fileName1);
          else
            continue;

          ext1 = getFileExt(fileName);

          match1=0;
          match2=0;

          for (int j = i+1; j <= model.getRowCount() - 1; j++) {
            fileName = (String)model.getValueAt(j,0);
            fileName2 = getFileName(fileName);
            ext2 = getFileExt(fileName);

            if (fileName1.equals(fileName2))
            {
              if((ext1.equalsIgnoreCase("SHX") || ext1.equalsIgnoreCase("SHP")||ext1.equalsIgnoreCase("DBF")) &&
                 (ext2.equalsIgnoreCase("SHX") || ext2.equalsIgnoreCase("SHP") ||ext2.equalsIgnoreCase("DBF")))
              {
                if(match1==1)
                  match2=1;
                else
                  match1=1;
              }
             }
           }
           if(match1==0 || match2==0)
            return(false);
          }
     }
     return(true);
    }

    /*
    public void getMsgfrmServlet(String fileName,int row,HttpURLConnection con){

      log.append("_________________________________________________________________\n");

      try{
      BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
      String temp=in.readLine();
      String status="";
      while(temp!=null){
        if (!temp.equals(""))
        {


      // SUCC---successful
      // FAIL---failed
      // FEOS---file exists on the server
      // FEOD---file exists on the database
      // VIRU---Virus is found in the file
      // FFIW---File format is wrong
      // REMV---File is removed from the server


          if (temp.equals("SUCC"))
          {
            if(status.equals("E1"))
               model.setValueAt("Found in the server", row, 3);
            else if(status.equals("E2"))
              model.setValueAt("Found in the database", row, 3);
            else
             {
               model.setValueAt("Successful", row, 3);
               log.append("Uploading "+fileName+" is successful"+newline);
             }
          }
          else if (temp.equals("FAIL"))
          {
            if(status.equals("V1"))
              model.setValueAt("Virus Found", row, 3);
            else
             { model.setValueAt("Failed", row, 3);
               log.append("Uploading "+fileName+" is failed"+newline);
               log.append("Please check the file "+newline);
             }
          }
          else if (temp.equals("FEIS"))
          {
            log.append("File "+fileName+" exists in the server"+ newline);
            status="E1";
          }
          else if (temp.equals("FEID"))
          {
            log.append("File "+fileName+" exists in the database"+ newline);
            status="E2";
          }

          else if (temp.equals("FFIW"))
            log.append("File "+fileName+" format is wrong"+ newline);

          else if (temp.equals("VIRU"))
          {
            log.append("Virus is found in file "+fileName+ newline);
            status="V1";
          }
          else if (temp.equals("FUPS"))
            log.append("File "+fileName+" has been uploaded to the server "+ newline);
          else if (temp.equals("FUPD"))
            log.append("File "+fileName+" has been uploaded to the database "+ newline);
          else if (temp.equals("REMV"))
            log.append("File "+fileName+" has been removed from the server "+ newline);
          else
            log.append(temp + newline);
        }
        temp = in.readLine();
      }
      in.close();
      }
      catch(Exception e)
      {
        log.append(e.getMessage()+newline);
      }
      log.paint(log.getGraphics());
      table.paint(table.getGraphics());
   }

   public int checkFileExist(String fileName,String UpLoadType)
   {
     //Check whether the file exists in the server
     URL url=null;

     try{
       url = new URL("http://136.10.1.162/j2ee/servlet/dirupload.Servlet1?"+
                     "filename="+fileName+"&uploadtype="+UpLoadType);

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
       log.append("URL Exception: " + e.getMessage());
       return(2);
     }
   }
   */
   public static void main(String[] args) {
        //Schedule a job for the event-dispatching thread:
        //creating and showing this application's GUI.
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
        public void run() {

               createAndShowGUI();

           }
        });
    }

}
