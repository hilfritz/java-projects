package irThroughSocket;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import javax.swing.*;
import javax.swing.DefaultComboBoxModel;
import java.util.Calendar;
import java.text.*;
import javax.swing.border.LineBorder;
import javax.swing.text.DefaultCaret;

public class IRSimulation {
	private Socket clientsocket = null;
	private BufferedReader in = null;
    //PrintWriter out = null;		//used for sending string - String.valueOf(paramInt)
	private DataOutputStream outToServer; 	//used for sending binary data
	private String serverFeedback;
	private String currenttime;
	private String hostname;
	private int port;
    private String MessType, IRType, RoadName, Direction, LinkID, LocCode, LocDetail, ZoneID, TotalLanes, StartX, StartY, StartKM, TunnelX, TunnelY, EndX, EndY, EndKM;
    private String UNID, UNDes, UNSiteID, DNID, DNDes, DNSiteID;
    private String DisToUN, DisToLUN;
        
    private JFrame guiFrame = new JFrame();
    private JPanel guiPanel = new JPanel();
    private JLabel connectionstatus = null;
    private JButton irbuttonBuild, irbuttonSend;
    private JTextArea textArea;
    private JTextField textField_host;
    private JTextField textField_port;
    private JTextField textField_RN;
    private JTextField textField_LocDetail;
    private JTextField textField_ZoneID;
    private JTextField textField_TLanes;
    private JTextField textField_StartX;
    private JTextField textField_StartY;
    private JTextField textField_StartKM;
    private JComboBox comboBox_IRType, comboBox_MessSubType, comboBox_Dir;
    private JLabel lblStartY;
    private JLabel lblStartKM;
    private JLabel lblMessageSubType;
    private JTextField textField_LinkID;
    private JComboBox comboBox_LCC;
    private JLabel lblLocationCode;
    private JLabel lblUnId;
    private JTextField textField_UNID;
    private JLabel lblUnDescription;
    private JTextField textField_UNDes;
    private JLabel lblDnId;
    private JTextField textField_DNID;
    private JLabel lblDnDescription;
    private JTextField textField_DNDes;
    private JLabel lblUpSiteId;
    private JTextField textField_UpSiteID;
    private JTextField textField_DownSiteID;
    private JLabel lblDownSiteId;
    private JLabel lblDisToUn;
    private JTextField textField_DisUN;
    private JLabel lblDisToLink;
    private JTextField textField_DisLUN;
    private JSeparator separator_1;
    private JSeparator separator_2;
    private JLabel lblIrType, lblRoadName, lblDirection, lblLocdetail, lblZoneid, lblTotalLanes, lblStartX, lblLinkId;
    private JLabel lblTunnelx;
    private JTextField textField_TX;
    private JLabel lblTunnely;
    private JTextField textField_TY;
    private JLabel lblEndx;
    private JTextField textField_EndX;
    private JLabel lblEndy;
    private JTextField textField_EndY;
    private JLabel lblEndkm;
    private JTextField textField_EndKM;
	
	public IRSimulation(){
		guiFrame.getContentPane().setLayout(null);
        guiPanel.setLayout(null);
        
        irbuttonSend = new JButton("Send IR");
        irbuttonSend.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		//if(clientsocket!=null){
	        		try{
	        			SendIRToIWSever();
	        		}
	        		catch(IOException ie){
	        			System.out.println("IOException: " + ie);
	        		}
/*        		}else
        			System.out.println("Socket connection is not running!");*/
        	}
        });
        irbuttonSend.setBackground(new Color(255, 218, 185));
        irbuttonSend.setBounds(79,52,120,30);
        irbuttonSend.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        
        irbuttonBuild = new JButton("Connect Server");
        irbuttonBuild.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try{
        			BuildClientSocket();
        		}
        		catch(UnknownHostException ue){
        			System.out.println("Trying to connect to unknown host: " + ue);
        		}
        		catch(IOException ie){
        			System.out.println("IOException: " + ie);
        		}
        	}
        });
        irbuttonBuild.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        irbuttonBuild.setBounds(79,11,120,30);

        guiPanel.add(irbuttonBuild);
        guiPanel.add(irbuttonSend);
        guiPanel.setBackground(Color.LIGHT_GRAY);
        guiPanel.setBounds(0,0,695,669);


        
        textArea = new JTextArea(15, 80);
        textArea.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        textArea.setBounds(10, 497, 675, 161);
        textArea.setEditable(false);
        DefaultCaret caret = (DefaultCaret)textArea.getCaret(); //For Auto-scrolling
        caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
        //guiPanel.add(textArea);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds(10, 497, 675, 161);
        guiPanel.add(scrollPane);
        
        textField_host = new JTextField();
        textField_host.setBounds(407, 11, 162, 30);
        guiPanel.add(textField_host);
        textField_host.setColumns(10);
        
        JLabel lblHostName = new JLabel("Host Name");
        lblHostName.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblHostName.setHorizontalAlignment(SwingConstants.RIGHT);
        lblHostName.setBounds(323, 19, 74, 14);
        guiPanel.add(lblHostName);
        
        textField_port = new JTextField();
        textField_port.setBounds(407, 52, 162, 30);
        guiPanel.add(textField_port);
        textField_port.setColumns(10);
        
        JLabel lblPort = new JLabel("Port");
        lblPort.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblPort.setHorizontalAlignment(SwingConstants.RIGHT);
        lblPort.setBounds(351, 60, 46, 14);
        guiPanel.add(lblPort);
        
        lblRoadName = new JLabel("Road Name");
        lblRoadName.setHorizontalAlignment(SwingConstants.RIGHT);
        lblRoadName.setBounds(252, 181, 85, 14);
        lblRoadName.setVisible(false);
        textField_RN = new JTextField();
        textField_RN.setBounds(348, 178, 337, 20);
        textField_RN.setColumns(10);
        textField_RN.setVisible(false);
        guiPanel.add(lblRoadName);
        guiPanel.add(textField_RN);
        
        lblLocdetail = new JLabel("Location Detail");
        lblLocdetail.setDisplayedMnemonic(KeyEvent.VK_ENTER);
        lblLocdetail.setHorizontalAlignment(SwingConstants.RIGHT);
        lblLocdetail.setBounds(245, 241, 93, 14);
        lblLocdetail.setVisible(false);
        guiPanel.add(lblLocdetail);
        textField_LocDetail = new JTextField();
        textField_LocDetail.setBounds(348, 238, 337, 20);
        guiPanel.add(textField_LocDetail);
        textField_LocDetail.setColumns(10);
        textField_LocDetail.setVisible(false);
        
        lblIrType = new JLabel("IR Type");
        lblIrType.setHorizontalAlignment(SwingConstants.RIGHT);
        lblIrType.setBounds(274, 151, 65, 14);
        lblIrType.setVisible(false);
        comboBox_IRType = new JComboBox();
        comboBox_IRType.setMaximumRowCount(12);
        comboBox_IRType.setModel(new DefaultComboBoxModel(new String[] {"", "Accident", "Roadworks", "Unattended Vehicle", "Vehicle Breakdown", "Obstacle", "Road Block", "Diversion", "Miscellaneous", "Slow Traffic", "Weather"}));
        comboBox_IRType.setBounds(348, 148, 195, 20);
        comboBox_IRType.setVisible(false);
        guiPanel.add(comboBox_IRType);
        guiPanel.add(lblIrType);
        
        lblDirection = new JLabel("Direction");
        lblDirection.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDirection.setBounds(44, 211, 59, 14);
        lblDirection.setVisible(false);
        guiPanel.add(lblDirection);
        comboBox_Dir = new JComboBox();
        comboBox_Dir.setModel(new DefaultComboBoxModel(new String[] {"", "1", "2"}));
        comboBox_Dir.setBounds(113, 208, 86, 20);
        comboBox_Dir.setVisible(false);
        guiPanel.add(comboBox_Dir);
        
        textField_ZoneID = new JTextField();
        textField_ZoneID.setBounds(113, 238, 86, 20);
        guiPanel.add(textField_ZoneID);
        textField_ZoneID.setColumns(10);
        textField_ZoneID.setVisible(false);
        lblZoneid = new JLabel("ZoneID");
        lblZoneid.setHorizontalAlignment(SwingConstants.RIGHT);
        lblZoneid.setBounds(57, 241, 46, 14);
        lblZoneid.setVisible(false);
        guiPanel.add(lblZoneid);
        
        textField_TLanes = new JTextField();
        textField_TLanes.setBounds(348, 418, 86, 20);
        guiPanel.add(textField_TLanes);
        textField_TLanes.setColumns(10);
        textField_TLanes.setVisible(false);
        lblTotalLanes = new JLabel("Total Lanes");
        lblTotalLanes.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTotalLanes.setBounds(265, 421, 74, 14);
        lblTotalLanes.setVisible(false);
        guiPanel.add(lblTotalLanes);
        
        textField_StartX = new JTextField();
        textField_StartX.setBounds(113, 388, 86, 20);
        guiPanel.add(textField_StartX);
        textField_StartX.setColumns(10);
        textField_StartX.setVisible(false);
        lblStartX = new JLabel("StartX");
        lblStartX.setHorizontalAlignment(SwingConstants.RIGHT);
        lblStartX.setBounds(39, 391, 64, 14);
        lblStartX.setVisible(false);
        guiPanel.add(lblStartX);
        
        textField_StartY = new JTextField();
        textField_StartY.setBounds(348, 388, 86, 20);
        guiPanel.add(textField_StartY);
        textField_StartY.setColumns(10);
        textField_StartY.setVisible(false);
        lblStartY = new JLabel("StartY");
        lblStartY.setHorizontalAlignment(SwingConstants.RIGHT);
        lblStartY.setBounds(293, 391, 46, 14);
        lblStartY.setVisible(false);
        guiPanel.add(lblStartY);
        
        lblStartKM = new JLabel("StartKM");
        lblStartKM.setHorizontalAlignment(SwingConstants.RIGHT);
        lblStartKM.setBounds(57, 421, 46, 14);
        lblStartKM.setVisible(false);
        guiPanel.add(lblStartKM);
        textField_StartKM = new JTextField();
        textField_StartKM.setBounds(113, 418, 86, 20);
        guiPanel.add(textField_StartKM);
        textField_StartKM.setColumns(10);
        textField_StartKM.setVisible(false);
        
        comboBox_MessSubType = new JComboBox();
        comboBox_MessSubType.setForeground(Color.DARK_GRAY);
        comboBox_MessSubType.setFont(new Font("Tahoma", Font.PLAIN, 14));
        comboBox_MessSubType.setMaximumRowCount(9);
        comboBox_MessSubType.setToolTipText("");
        comboBox_MessSubType.setModel(new DefaultComboBoxModel(new String[] {"", "ECR\t- Expressway IR", "ACR\t- Arterial Road IR", "TCR \t- Tunnel IR", "CCR \t- EAC IR", "JCR \t- EAC Juntion IR", "CSP \t- EAC IR Start Point", "CEP \t- EAC IR End Point", "CCE \t- EAC/Junction IR Congestion End Point"}));
        comboBox_MessSubType.setSelectedIndex(0);
        comboBox_MessSubType.setBounds(205, 100, 305, 28);
        comboBox_MessSubType.addActionListener (new ActionListener () {
            public void actionPerformed(ActionEvent e) {
                //Display different input option for different message type
            	DisableAllInput();
                CheckMessageType(comboBox_MessSubType.getSelectedIndex()-1);
                ChangeLocationCode(comboBox_MessSubType.getSelectedIndex()-1);
            }
        });
        guiPanel.add(comboBox_MessSubType);
        
        lblMessageSubType = new JLabel("Type");
        lblMessageSubType.setForeground(Color.DARK_GRAY);
        lblMessageSubType.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMessageSubType.setHorizontalAlignment(SwingConstants.RIGHT);
        lblMessageSubType.setBounds(110, 102, 85, 20);
        guiPanel.add(lblMessageSubType);
        
        lblLinkId = new JLabel("Link ID");
        lblLinkId.setHorizontalAlignment(SwingConstants.RIGHT);
        lblLinkId.setBounds(57, 181, 46, 14);
        guiPanel.add(lblLinkId);
        lblLinkId.setVisible(false);
        textField_LinkID = new JTextField();
        textField_LinkID.setBounds(113, 178, 86, 20);
        guiPanel.add(textField_LinkID);
        textField_LinkID.setColumns(10);
        textField_LinkID.setVisible(false);

        comboBox_LCC = new JComboBox();
        comboBox_LCC.setMaximumRowCount(9);
        comboBox_LCC.setModel(new DefaultComboBoxModel(new String[] {"", "Expressway", "Tunnel", "Arterial Road", "EMAS Arterial"}));
        comboBox_LCC.setBounds(348, 208, 195, 20);
        guiPanel.add(comboBox_LCC);
        comboBox_LCC.setVisible(false);
        lblLocationCode = new JLabel("Location Code");
        lblLocationCode.setHorizontalAlignment(SwingConstants.RIGHT);
        lblLocationCode.setBounds(253, 211, 86, 14);
        lblLocationCode.setVisible(false);
        guiPanel.add(lblLocationCode);
        
        lblUnId = new JLabel("UN ID");
        lblUnId.setHorizontalAlignment(SwingConstants.RIGHT);
        lblUnId.setBounds(57, 271, 46, 14);
        guiPanel.add(lblUnId);
        lblUnId.setVisible(false);
        textField_UNID = new JTextField();
        textField_UNID.setBounds(113, 268, 86, 20);
        guiPanel.add(textField_UNID);
        textField_UNID.setColumns(10);
        textField_UNID.setVisible(false);
        
        lblUnDescription = new JLabel("UN Description");
        lblUnDescription.setHorizontalAlignment(SwingConstants.RIGHT);
        lblUnDescription.setBounds(245, 271, 94, 14);
        guiPanel.add(lblUnDescription);
        lblUnDescription.setVisible(false);
        textField_UNDes = new JTextField();
        textField_UNDes.setBounds(348, 268, 337, 20);
        guiPanel.add(textField_UNDes);
        textField_UNDes.setColumns(10);
        textField_UNDes.setVisible(false);
        
        lblDnId = new JLabel("DN ID");
        lblDnId.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDnId.setBounds(57, 301, 46, 14);
        guiPanel.add(lblDnId);
        lblDnId.setVisible(false);
        textField_DNID = new JTextField();
        textField_DNID.setBounds(113, 298, 86, 20);
        guiPanel.add(textField_DNID);
        textField_DNID.setColumns(10);
        textField_DNID.setVisible(false);
        
        lblDnDescription = new JLabel("DN Description");
        lblDnDescription.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDnDescription.setBounds(252, 301, 86, 14);
        guiPanel.add(lblDnDescription);
        lblDnDescription.setVisible(false);
        textField_DNDes = new JTextField();
        textField_DNDes.setBounds(348, 298, 337, 20);
        guiPanel.add(textField_DNDes);
        textField_DNDes.setColumns(10);
        textField_DNDes.setVisible(false);
        
        lblUpSiteId = new JLabel("Up Site ID");
        lblUpSiteId.setHorizontalAlignment(SwingConstants.RIGHT);
        lblUpSiteId.setBounds(44, 331, 59, 14);
        guiPanel.add(lblUpSiteId);
        lblUpSiteId.setVisible(false);
        textField_UpSiteID = new JTextField();
        textField_UpSiteID.setBounds(113, 328, 86, 20);
        guiPanel.add(textField_UpSiteID);
        textField_UpSiteID.setColumns(10);
        textField_UpSiteID.setVisible(false);
        
        textField_DownSiteID = new JTextField();
        textField_DownSiteID.setBounds(348, 328, 86, 20);
        guiPanel.add(textField_DownSiteID);
        textField_DownSiteID.setColumns(10);
        textField_DownSiteID.setVisible(false);
        lblDownSiteId = new JLabel("Down Site ID");
        lblDownSiteId.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDownSiteId.setBounds(252, 331, 86, 14);
        lblDownSiteId.setVisible(false);
        guiPanel.add(lblDownSiteId);
        
        lblDisToUn = new JLabel("Dis to UN");
        lblDisToUn.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDisToUn.setBounds(44, 361, 59, 14);
        guiPanel.add(lblDisToUn);
        lblDisToUn.setVisible(false);
        textField_DisUN = new JTextField();
        textField_DisUN.setBounds(113, 358, 86, 20);
        guiPanel.add(textField_DisUN);
        textField_DisUN.setColumns(10);
        textField_DisUN.setVisible(false);
        
        lblDisToLink = new JLabel("Dis to Link UN");
        lblDisToLink.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDisToLink.setBounds(252, 361, 86, 14);
        guiPanel.add(lblDisToLink);
        lblDisToLink.setVisible(false);
        textField_DisLUN = new JTextField();
        textField_DisLUN.setBounds(348, 358, 86, 20);
        guiPanel.add(textField_DisLUN);
        textField_DisLUN.setColumns(10);
        textField_DisLUN.setVisible(false);
        
        JSeparator separator = new JSeparator();
        separator.setForeground(Color.ORANGE);
        separator.setBackground(Color.ORANGE);
        separator.setBounds(10, 88, 675, 8);
        guiPanel.add(separator);
        
        separator_1 = new JSeparator();
        separator_1.setForeground(Color.ORANGE);
        separator_1.setBackground(Color.ORANGE);
        separator_1.setBounds(10, 484, 675, 8);
        guiPanel.add(separator_1);
        
        separator_2 = new JSeparator();
        separator_2.setForeground(Color.ORANGE);
        separator_2.setBackground(Color.ORANGE);
        separator_2.setBounds(10, 135, 675, 8);
        guiPanel.add(separator_2);
        
        lblTunnelx = new JLabel("TunnelX");
        lblTunnelx.setVisible(false);
        lblTunnelx.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTunnelx.setBounds(57, 451, 46, 14);
        guiPanel.add(lblTunnelx);
        textField_TX = new JTextField();
        textField_TX.setVisible(false);
        textField_TX.setBounds(113, 448, 86, 20);
        guiPanel.add(textField_TX);
        textField_TX.setColumns(10);
        
        lblTunnely = new JLabel("TunnelY");
        lblTunnely.setVisible(false);
        lblTunnely.setBounds(291, 451, 46, 14);
        guiPanel.add(lblTunnely);
        textField_TY = new JTextField();
        textField_TY.setVisible(false);
        textField_TY.setBounds(348, 448, 86, 20);
        guiPanel.add(textField_TY);
        textField_TY.setColumns(10);
        
        lblEndx = new JLabel("EndX");
        lblEndx.setHorizontalAlignment(SwingConstants.RIGHT);
        lblEndx.setBounds(495, 331, 65, 14);
        lblEndx.setVisible(false);
        guiPanel.add(lblEndx);
        
        textField_EndX = new JTextField();
        textField_EndX.setBounds(570, 328, 86, 20);
        guiPanel.add(textField_EndX);
        textField_EndX.setColumns(10);
        textField_EndX.setVisible(false);
        
        lblEndy = new JLabel("EndY");
        lblEndy.setHorizontalAlignment(SwingConstants.RIGHT);
        lblEndy.setBounds(495, 361, 65, 14);
        lblEndy.setVisible(false);
        guiPanel.add(lblEndy);
        
        textField_EndY = new JTextField();
        textField_EndY.setBounds(570, 358, 86, 20);
        guiPanel.add(textField_EndY);
        textField_EndY.setColumns(10);
        textField_EndY.setVisible(false);
        
        lblEndkm = new JLabel("EndKM");
        lblEndkm.setHorizontalAlignment(SwingConstants.RIGHT);
        lblEndkm.setBounds(495, 391, 65, 14);
        lblEndkm.setVisible(false);
        guiPanel.add(lblEndkm);
        
        textField_EndKM = new JTextField();
        textField_EndKM.setBounds(570, 388, 86, 20);
        guiPanel.add(textField_EndKM);
        textField_EndKM.setColumns(10);
        textField_EndKM.setVisible(false);
        
        guiFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        guiFrame.setTitle("IR Simulation");
        guiFrame.setSize(701,701);
        guiFrame.getContentPane().add(guiPanel, BorderLayout.NORTH);
        guiFrame.setResizable(false);
        guiFrame.setVisible(true);
        
        //Get Timestamp
        DateFormat dateformat = new SimpleDateFormat("ddMMyyHHmmss");
        currenttime = dateformat.format(Calendar.getInstance().getTime());
        
        textArea.append("WELCOME" + "\n" + "Leave \"Host Name\" and \"Port\" empty if you are runing IW and this simulator on same PC" + "\n"+ "\n");
  	}
	
	private void ChangeLocationCode(int selectindex){
		ComboBoxModel[] models = new ComboBoxModel[4];
		models[0] = new DefaultComboBoxModel(new String[]{"", "Main Carriageway", "Exit", "Entrance"});
		models[1] = new DefaultComboBoxModel(new String[]{"", "Tunnel Main Carriageway", "Tunnel Exit", "Tunnel Entrance"});
		models[2] = new DefaultComboBoxModel(new String[]{"", "Road Link", "Intersection Yellow Box"});
		models[3] = new DefaultComboBoxModel(new String[]{"", "EA Main Corridor", "EA Connecting Road", "EA Leading Road", "EA Junction", "EA Slip Road Entrance to EAC", "EA Slip Road Exit from EAC", "EA Fly Over", "EA Underpass"});
		
		switch(selectindex){
			case 0://Expressway
				comboBox_LCC.setModel(models[0]);
				break;
			case 1://Arterial Road
				comboBox_LCC.setModel(models[2]);
				break;
			case 2://Tunnel
				comboBox_LCC.setModel(models[1]);
				break;
			case 3://EAC
			case 4://EAC
			case 5://EAC
			case 6://EAC
			case 7://EAC
				comboBox_LCC.setModel(models[3]);
				break;
			default:
				break;
	}
	}
	
	private void CheckMessageType(int selectindex){
		switch(selectindex){
			case 0: //ECR - 12
				lblIrType.setVisible(true);
				comboBox_IRType.setVisible(true);				
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);				
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);				
				lblDirection.setVisible(true);
				comboBox_Dir.setVisible(true);				
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);				
				lblLocdetail.setVisible(true);
				textField_LocDetail.setVisible(true);				
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);				
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);				
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);				
				lblStartX.setVisible(true);
				textField_StartX.setVisible(true);				
				lblStartY.setVisible(true);
				textField_StartY.setVisible(true);				
				lblStartKM.setVisible(true);
				textField_StartKM.setVisible(true);
				break;
			case 1: //ACR - 18
				lblIrType.setVisible(true);
				comboBox_IRType.setVisible(true);				
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);				
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);				
				lblUnId.setVisible(true);
				textField_UNID.setVisible(true);				
				lblUnDescription.setVisible(true);
				textField_UNDes.setVisible(true);				
				lblUpSiteId.setVisible(true);
				textField_UpSiteID.setVisible(true);				
				lblDnId.setVisible(true);
				textField_DNID.setVisible(true);				
				lblDnDescription.setVisible(true);
				textField_DNDes.setVisible(true);				
				lblDownSiteId.setVisible(true);
				textField_DownSiteID.setVisible(true);				
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);				
				lblDisToLink.setVisible(true);
				textField_DisLUN.setVisible(true);				
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);				
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);				
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);				
				lblStartX.setVisible(true);
				textField_StartX.setVisible(true);				
				lblStartY.setVisible(true);
				textField_StartY.setVisible(true);				
				lblTunnelx.setVisible(true);
				textField_TX.setVisible(true);				
				lblTunnely.setVisible(true);
				textField_TY.setVisible(true);
				break;
			case 2: //TCR - 14
				lblIrType.setVisible(true);
				comboBox_IRType.setVisible(true);				
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);				
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);				
				lblDirection.setVisible(true);
				comboBox_Dir.setVisible(true);				
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);				
				lblLocdetail.setVisible(true);
				textField_LocDetail.setVisible(true);				
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);				
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);				
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);				
				lblStartX.setVisible(true);
				textField_StartX.setVisible(true);				
				lblStartY.setVisible(true);
				textField_StartY.setVisible(true);				
				lblStartKM.setVisible(true);
				textField_StartKM.setVisible(true);				
				lblTunnelx.setVisible(true);
				textField_TX.setVisible(true);				
				lblTunnely.setVisible(true);
				textField_TY.setVisible(true);
				break;
			case 3: //CCR - 19
			case 4: //JCR - 19
				lblIrType.setVisible(true);
				comboBox_IRType.setVisible(true);				
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);				
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);				
				lblDirection.setVisible(true);
				comboBox_Dir.setVisible(true);				
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);				
				lblLocdetail.setVisible(true);
				textField_LocDetail.setVisible(true);				
				lblUnId.setVisible(true);
				textField_UNID.setVisible(true);				
				lblUnDescription.setVisible(true);
				textField_UNDes.setVisible(true);				
				lblUpSiteId.setVisible(true);
				textField_UpSiteID.setVisible(true);				
				lblDnId.setVisible(true);
				textField_DNID.setVisible(true);				
				lblDnDescription.setVisible(true);
				textField_DNDes.setVisible(true);				
				lblDownSiteId.setVisible(true);
				textField_DownSiteID.setVisible(true);				
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);				
				lblDisToLink.setVisible(true);
				textField_DisLUN.setVisible(true);				
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);				
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);				
				lblStartX.setVisible(true);
				textField_StartX.setVisible(true);				
				lblStartY.setVisible(true);
				textField_StartY.setVisible(true);				
				lblStartKM.setVisible(true);
				textField_StartKM.setVisible(true);
				break;
			case 5: //CSP - 18
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);
				lblDirection.setVisible(true);
				comboBox_Dir.setVisible(true);
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);
				lblLocdetail.setVisible(true);
				textField_LocDetail.setVisible(true);
				lblUnId.setVisible(true);
				textField_UNID.setVisible(true);
				lblUnDescription.setVisible(true);
				textField_UNDes.setVisible(true);
				lblUpSiteId.setVisible(true);
				textField_UpSiteID.setVisible(true);
				lblDnId.setVisible(true);
				textField_DNID.setVisible(true);
				lblDnDescription.setVisible(true);
				textField_DNDes.setVisible(true);
				lblDownSiteId.setVisible(true);
				textField_DownSiteID.setVisible(true);
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);
				lblDisToLink.setVisible(true);
				textField_DisLUN.setVisible(true);
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);
				lblStartX.setVisible(true);
				textField_StartX.setVisible(true);
				lblStartY.setVisible(true);
				textField_StartY.setVisible(true);
				lblStartKM.setVisible(true);
				textField_StartKM.setVisible(true);
				break;
			case 6: //CEP - 18
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);
				lblDirection.setVisible(true);
				comboBox_Dir.setVisible(true);
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);
				lblLocdetail.setVisible(true);
				textField_LocDetail.setVisible(true);
				lblUnId.setVisible(true);
				textField_UNID.setVisible(true);
				lblUnDescription.setVisible(true);
				textField_UNDes.setVisible(true);
				lblUpSiteId.setVisible(true);
				textField_UpSiteID.setVisible(true);
				lblDnId.setVisible(true);
				textField_DNID.setVisible(true);
				lblDnDescription.setVisible(true);
				textField_DNDes.setVisible(true);
				lblDownSiteId.setVisible(true);
				textField_DownSiteID.setVisible(true);
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);
				lblDisToLink.setVisible(true);
				textField_DisLUN.setVisible(true);
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);
				lblEndx.setVisible(true);
				lblEndx.setText("EndX");
				lblEndy.setVisible(true);
				lblEndy.setText("EndY");
				textField_EndX.setVisible(true);
				textField_EndY.setVisible(true);
				lblEndkm.setVisible(true);
				lblEndkm.setText("EndKM");
				textField_EndKM.setVisible(true);
				break;
			case 7: //CCE - 18
				lblLinkId.setVisible(true);
				textField_LinkID.setVisible(true);
				lblRoadName.setVisible(true);
				textField_RN.setVisible(true);
				lblDirection.setVisible(true);
				comboBox_Dir.setVisible(true);
				lblLocationCode.setVisible(true);
				comboBox_LCC.setVisible(true);
				lblLocdetail.setVisible(true);
				textField_LocDetail.setVisible(true);
				lblUnId.setVisible(true);
				textField_UNID.setVisible(true);
				lblUnDescription.setVisible(true);
				textField_UNDes.setVisible(true);
				lblUpSiteId.setVisible(true);
				textField_UpSiteID.setVisible(true);
				lblDnId.setVisible(true);
				textField_DNID.setVisible(true);
				lblDnDescription.setVisible(true);
				textField_DNDes.setVisible(true);
				lblDownSiteId.setVisible(true);
				textField_DownSiteID.setVisible(true);
				lblDisToUn.setVisible(true);
				textField_DisUN.setVisible(true);
				lblDisToLink.setVisible(true);
				textField_DisLUN.setVisible(true);
				lblZoneid.setVisible(true);
				textField_ZoneID.setVisible(true);
				lblTotalLanes.setVisible(true);	
				textField_TLanes.setVisible(true);
				lblEndx.setText("ConEndX");
				lblEndx.setVisible(true);
				lblEndy.setText("ConEndY");
				lblEndy.setVisible(true);
				textField_EndX.setVisible(true);
				textField_EndY.setVisible(true);
				lblEndkm.setText("ConEndKm");
				lblEndkm.setVisible(true);
				textField_EndKM.setVisible(true);
				break;
			default:
				break;
		}
	}
	
	private void DisableAllInput(){
		lblIrType.setVisible(false);
		comboBox_IRType.setVisible(false);		
		lblLinkId.setVisible(false);
		textField_LinkID.setVisible(false);		
		lblRoadName.setVisible(false);
		textField_RN.setVisible(false);		
		lblDirection.setVisible(false);
		comboBox_Dir.setVisible(false);		
		lblLocationCode.setVisible(false);
		comboBox_LCC.setVisible(false);		
		lblZoneid.setVisible(false);
		textField_ZoneID.setVisible(false);
		lblLocdetail.setVisible(false);
		textField_LocDetail.setVisible(false);		
		lblUnId.setVisible(false);
		textField_UNID.setVisible(false);		
		lblUnDescription.setVisible(false);
		textField_UNDes.setVisible(false);		
		lblUpSiteId.setVisible(false);
		textField_UpSiteID.setVisible(false);		
		lblDnId.setVisible(false);
		textField_DNID.setVisible(false);		
		lblDnDescription.setVisible(false);
		textField_DNDes.setVisible(false);		
		lblDownSiteId.setVisible(false);
		textField_DownSiteID.setVisible(false);		
		lblDisToUn.setVisible(false);
		textField_DisUN.setVisible(false);		
		lblDisToLink.setVisible(false);
		textField_DisLUN.setVisible(false);
		lblTotalLanes.setVisible(false);	
		textField_TLanes.setVisible(false);		
		lblStartX.setVisible(false);
		textField_StartX.setVisible(false);		
		lblStartY.setVisible(false);
		textField_StartY.setVisible(false);		
		lblStartKM.setVisible(false);
		textField_StartKM.setVisible(false);		
		lblTunnelx.setVisible(false);
		textField_TX.setVisible(false);		
		lblTunnely.setVisible(false);
		textField_TY.setVisible(false);		
		lblEndx.setVisible(false);
		lblEndy.setVisible(false);
		textField_EndX.setVisible(false);
		textField_EndY.setVisible(false);		
		lblEndkm.setVisible(false);
		textField_EndKM.setVisible(false);
	}

	private void BuildClientSocket()throws UnknownHostException, IOException{
        //Get hostname
        hostname = textField_host.getText();
        if(!textField_port.getText().equals(""))
        	port = Integer.parseInt(textField_port.getText());
	    
	    String currenthost;
	    int currentport;
	    if((hostname.equals(""))&&(port==0)){
	    	currenthost = InetAddress.getLocalHost().getHostName();
	    	currentport = 5555;//nGisPort = 5555 in CCM codes
		}
	    else{
	    	currenthost = hostname;
	    	currentport = port;
	    }
	    
	    System.out.println("IR-Simulation-" + "\t" + "Connecting CCM sever-" + currenthost);
    	textArea.append("IR-Simulation-" + "\t" + "Connecting CCM sever-" + currenthost +  "\n");
    	
    	try{
	    	clientsocket = new Socket(currenthost, currentport);
	    	outToServer = new DataOutputStream(clientsocket.getOutputStream());
	    	in = new BufferedReader(new InputStreamReader(clientsocket.getInputStream()));
    	}
    	catch (UnknownHostException ue){
    		System.out.println(ue);
    		//textArea.append("Exception-" + "\t" + ue + "\n");
    	}
    	catch (IOException ie){
    		System.out.println(ie);
    		//textArea.append("Exception-" + "\t" + ie + "\n");
    	}

    	if(clientsocket==null){
	    	System.out.println("IR-Simulation-" + "\t" + "Failed to connect server-" + currenthost);
	    	textArea.append("WARNING-" + "\t" + "Failed to connect server-" + currenthost + "\n");
	    	textArea.append("\t" + "Make sure your host name is correct (Like SGD00009) and your port is 5555" + "\n");
	    	textArea.append("\t" + "Make sure your IW is running" + "\n");
	    	textArea.append("\t" + "Try Again"+ "\n");
    	}
	    
 
        Thread getmessagefromsever = new Thread(){
	        @Override
	        public void run(){
	        	int EXexit=0;
	        	if(clientsocket.isConnected()){
		        	try{
				        while((serverFeedback = in.readLine())!=null){
				        	System.out.println("CCM Sever-" + "\t" + serverFeedback);
				        	textArea.append("CCM Sever-" + "\t" + serverFeedback + "\n");
				        	if(serverFeedback.substring(1, 3).equals("EX"))
				        			EXexit++;
				        	if(EXexit == 2){
				        		outToServer.close();
				    			in.close();
				    			clientsocket.close();
				    			clientsocket = null;
				    			irbuttonBuild.setText("Connect Server");
				    			textArea.append("WARNING-" + "\t" + "Connection is lost as CCM server is closed" + "\n");
				        	}	
				        }
		        	}catch(IOException e){
		        		System.out.println(e);
		        	}        	
		        	
		        	try{
	        		sleep(10);	        	
		        	}
		        	catch(InterruptedException ex){}
		        	}
	        	else
	        		connectionstatus.setText("No Connection");
	        }
        };
        if(clientsocket != null){
        	irbuttonBuild.setText("Server Connected");
        	//irbuttonBuild.setBackground(new Color(0, 128, 255));
        	textArea.append("IR-Simulation-" + "\t"  + currenthost + "-CONNECTED"+ "\n");
        	getmessagefromsever.start();
        }
	}
	
	private void SendIRToIWSever()throws UnknownHostException, IOException{
		String outmessage_tem = "";
		String outmessage_final = "";
		MessType	= (String)comboBox_MessSubType.getSelectedItem();
		IRType 		= String.valueOf(comboBox_IRType.getSelectedIndex()-1);
		LinkID		= textField_LinkID.getText();
		RoadName 	= textField_RN.getText();
		Direction	= String.valueOf(comboBox_Dir.getSelectedIndex());
		LocDetail	= textField_LocDetail.getText();
		LocCode		= String.valueOf(comboBox_LCC.getSelectedIndex()-1);
		UNID		= textField_UNID.getText();
		UNDes		= textField_UNDes.getText();
		UNSiteID	= textField_UpSiteID.getText();
		DNID		= textField_DNID.getText();
		DNDes		= textField_DNDes.getText();
		DNSiteID	= textField_DownSiteID.getText();
		DisToUN		= textField_DisUN.getText();
		DisToLUN	= textField_DisLUN.getText();
		ZoneID 		= textField_ZoneID.getText();
		TotalLanes 	= textField_TLanes.getText();
		StartX 		= textField_StartX.getText();
		StartY 		= textField_StartY.getText();
		TunnelX		= textField_TX.getText();
		TunnelY		= textField_TY.getText();
		StartKM 	= textField_StartKM.getText();
		EndX 		= textField_EndX.getText();
		EndY 		= textField_EndY.getText();
		EndKM 		= textField_EndKM.getText();

		switch(comboBox_MessSubType.getSelectedIndex()-1){
			case 0: //ECR
				outmessage_tem = MessType.substring(0, 3) + "|" + IRType + "|" + LinkID + "|" + RoadName + "|" + Direction + "|" + LocCode + "|" + LocDetail + "|" + DisToUN + "|" + ZoneID + "|" + TotalLanes + "|" + StartX + "|" + StartY + "|" + StartKM + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			case 1: //ACR
				outmessage_tem = MessType.substring(0, 3) + "|" + IRType + "|" + LinkID + "|" + RoadName + "|" + UNID + "|" + UNDes + "|" + UNSiteID + "|"+ DNID + "|" + DNDes + "|" + DNSiteID + "|" + DisToUN + "|" + DisToLUN + "|" + LocCode + "|" + StartX + "|" + StartY + "|" + ZoneID + "|" + TotalLanes + "|" + TunnelX + "|" + TunnelY + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			case 2: //TCR
				outmessage_tem = MessType.substring(0, 3) + "|" + IRType + "|" + LinkID + "|" + RoadName + "|" + Direction + "|" + LocCode + "|" + LocDetail + "|" + DisToUN + "|" + ZoneID + "|" + TotalLanes + "|" + StartX + "|" + StartY + "|" + StartKM + "|" + TunnelX + "|" + TunnelY + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			case 3: //CCR
				outmessage_tem = MessType.substring(0, 3) + "|" + IRType + "|" + LinkID + "|" + RoadName + "|" + Direction + "|" + LocCode + "|" + LocDetail + "|" + UNID + "|" + UNDes + "|" + UNSiteID + "|"+ DNID + "|" + DNDes + "|" + DNSiteID + "|" + DisToUN + "|" + DisToLUN + "|" + ZoneID + "|" + TotalLanes + "|" + StartX + "|" + StartY + "|" + StartKM + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			case 4: //JCR
				outmessage_tem = MessType.substring(0, 3) + "|" + IRType + "|" + ZoneID + "|" + StartX + "|" + StartY + "|" + LinkID + "|" + StartKM + "|" + TotalLanes + "|" + RoadName + "|" + Direction + "|"+ LocCode + "|" + LocDetail + "|" + UNID + "|" + UNDes + "|" + UNSiteID + "|"+ DNID + "|" + DNDes + "|" + DNSiteID + "|" + DisToUN + "|" + DisToLUN + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			case 5: //CSP
				outmessage_tem = MessType.substring(0, 3) + "|" + LinkID + "|" + RoadName + "|" + Direction + "|" + LocCode + "|" + LocDetail + "|" + UNID + "|" + UNDes + "|" + UNSiteID + "|"+ DNID + "|" + DNDes + "|" + DNSiteID + "|" + DisToUN + "|" + DisToLUN + "|" + ZoneID + "|" + TotalLanes + "|" + StartX + "|" + StartY + "|" + StartKM + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			case 6: //CEP
			case 7: //CCE
				outmessage_tem = MessType.substring(0, 3) + "|" + LinkID + "|" + RoadName + "|" + Direction + "|" + LocCode + "|" + LocDetail + "|" + UNID + "|" + UNDes + "|" + UNSiteID + "|"+ DNID + "|" + DNDes + "|" + DNSiteID + "|" + DisToUN + "|" + DisToLUN + "|" + ZoneID + "|" + TotalLanes + "|" + EndX + "|" + EndY + "|" + EndKM + " ";
				if(outmessage_tem.length()+22<100)
					outmessage_final = "IR:" + currenttime + ":00" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				else
					outmessage_final = "IR:" + currenttime + ":0" + String.valueOf(outmessage_tem.length()+22) + ":" + outmessage_tem;
				break;
			default:
				break;
		}
		
		
		if(clientsocket!=null && outToServer !=null){
			outToServer.writeBytes(outmessage_final);
			System.out.println(outmessage_final);
			textArea.append("IR-Simulation-" + "\t"  + outmessage_final + "\n");
		}
		else
			textArea.append("WARNING-" + "\t" + "Connect to a CCM server first" + "\n");
	}
	
	public static void main(String[] args)throws ClassNotFoundException, InterruptedException{
        new IRSimulation();
	}
}