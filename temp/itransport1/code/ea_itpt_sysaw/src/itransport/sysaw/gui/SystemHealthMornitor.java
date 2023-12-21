package itransport.sysaw.gui;

import itransport.sysaw.app.TimCorbaClient;
import itransport.SysInfo;
import itransport.sysaw.utils.SYSAWPpty;
import java.text.DecimalFormat;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.InternalFrameListener;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - SystemHealthMornitor</p>
 * <p>Description: GUI for user to login SYSAW</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100902  HG     Initial creation
 */
//TODO add TIM, TEM, Dissem, SIM and STM in IFAT testing
public class SystemHealthMornitor extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(SystemHealthMornitor.class);
    
    private static SystemHealthMornitor instance;
    private static final short locationX = 80;
    private static final short locationY = 80;
    private SysInfoClientThread thread = null;
    public  boolean runSysInfoThread = false;
    private  SysInfo sysInfoOIM;
    private  SysInfo sysInfoTIM;
    private  SysInfo sysInfoTEM;
    private  SysInfo sysInfoDissem;
    private  SysInfo sysInfoSIM;

    private SysInfoPanel oimPanel;
    private SysInfoPanel timPanel;
    private SysInfoPanel temPanel;
    private SysInfoPanel dissemPanel;
    private SysInfoPanel simPanel;

    private SystemHealthMornitor() {
        init();
    }

    @Override
    public void showWindow() {
        //runSysInfoThread = true;
        //thread = new SysInfoClientThread();
        //thread.start();
        SystemHealthMornitor.getInstance().setVisible(true);
        SystemHealthMornitor.getInstance().repaint();
        
    }

    public static SystemHealthMornitor getInstance() {
        if (instance == null) {
            instance = new SystemHealthMornitor();
        } else if (instance.isClosed) {
            instance = new SystemHealthMornitor();
        }
        return instance;
    }

    private void init() {
        setTitle("System Health Status");
        setLocation(locationX, locationY);
        setClosable(true);
        setIconifiable(false);
        addInternalFrameListener(new SysInfoFrameListener());
        oimPanel = new SysInfoPanel(SYSAWPpty.moduleNameOIM);
        timPanel = new SysInfoPanel(SYSAWPpty.moduleNameTIM);
        temPanel = new SysInfoPanel(SYSAWPpty.moduleNameTEM);
        dissemPanel = new SysInfoPanel(SYSAWPpty.moduleNameDISSEM);
        simPanel = new SysInfoPanel(SYSAWPpty.moduleNameSIM);
         javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(oimPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(timPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(temPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dissemPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(simPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(oimPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)
                        .addComponent(timPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(temPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)
                        .addComponent(dissemPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(simPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pack();
    }

    class SysInfoPanel extends JPanel {

        private String name;
        private JLabel jLabel1;
        private JLabel jLabel2;
        private JLabel jLabel3;
        private JLabel jLabel4;
        private JLabel jLabel5;
        private JLabel jLabel6;
        private JLabel jLabel7;
        private JLabel jLabel8;
        private JLabel jLabel9;
        private JLabel jLabel10;
        private JLabel jLabel11;
        private JLabel jLabelHostName;
        private JLabel jLabelIPAddress;
        private JLabel jLabelCPUUsage;
        private JLabel jLabelPhysicalMTotal;
        private JLabel jLabelPhysicalMUsed;
        private JLabel jLabelVirtualMTotal;
        private JLabel jLabelVirtualMUsed;
        private JLabel jLabelLocalDiskTotal;
        private JLabel jLabelLocalDiskUsed;
        private JLabel jLabelSanDiskTotal;
        private JLabel jLabelSanDiskUsed;

        public SysInfoPanel(String name) {
            this.name = name;
            init();
        }

        public void setSysInfo(SysInfo sysInfo) {
            jLabelHostName.setText(sysInfo.serverName.toUpperCase());
            jLabelIPAddress.setText(sysInfo.serverIP);
            jLabelCPUUsage.setText(new DecimalFormat("0.##").format(sysInfo.cpuUsage) + "%");
            jLabelLocalDiskTotal.setText(format(sysInfo.localDiskSpaceTotal) + " KB");
            jLabelLocalDiskUsed.setText(format(sysInfo.localDiskSpaceInUse) + " KB");
            jLabelPhysicalMTotal.setText(format(sysInfo.physicalMemoryTotal) + " KB");
            jLabelPhysicalMUsed.setText(format(sysInfo.physicalMemoryInUse) + " KB");
            jLabelVirtualMTotal.setText(format(sysInfo.virtualMemoryTotal) + " KB");
            jLabelVirtualMUsed.setText(format(sysInfo.virtualMemoryInUse) + " KB");
            if (sysInfo.sanDiskSpaceTotal < 0) {
                jLabelSanDiskTotal.setText("---");
                jLabelSanDiskUsed.setText("---");
            } else {
                jLabelSanDiskTotal.setText(format(sysInfo.sanDiskSpaceTotal) + " KB");
                jLabelSanDiskUsed.setText(format(sysInfo.sanDiskSpaceInUse) + " KB");
            }
        }
        private DecimalFormat df1 = new DecimalFormat("###,###,###,###");

        private String format(long number) {
            return df1.format(number);
        }

        private void init() {
            initLabels();
            setDisplayTextDefaultColor();
            initLayOut();
            setBorder(BorderFactory.createTitledBorder(name));
        }

        private void initLabels() {
            jLabel1 = new JLabel();
            jLabel2 = new JLabel();
            jLabel3 = new JLabel();
            jLabel4 = new JLabel();
            jLabel5 = new JLabel();
            jLabel6 = new JLabel();
            jLabel7 = new JLabel();
            jLabel8 = new JLabel();
            jLabel9 = new JLabel();
            jLabel10 = new JLabel();
            jLabel11 = new JLabel();

            jLabelHostName = new JLabel();
            jLabelIPAddress = new JLabel();
            jLabelCPUUsage = new JLabel();
            jLabelPhysicalMTotal = new JLabel();
            jLabelPhysicalMUsed = new JLabel();
            jLabelVirtualMTotal = new JLabel();
            jLabelVirtualMUsed = new JLabel();
            jLabelLocalDiskTotal = new JLabel();
            jLabelLocalDiskUsed = new JLabel();
            jLabelSanDiskTotal = new JLabel();
            jLabelSanDiskUsed = new JLabel();

            jLabel1.setText("Host Name");
            jLabel2.setText("IP Address");
            jLabel3.setText("CPU Usage");
            jLabel4.setText("Physical Memory(Total)");
            jLabel5.setText("Physical Memory(Used)");
            jLabel6.setText("Virtual Memory(Total)");
            jLabel7.setText("Virtual Memory(Used)");
            jLabel8.setText("Local Disk(Total)");
            jLabel9.setText("Local Disk(Used)");
            jLabel10.setText("SAN Storage(Total)");
            jLabel11.setText("SAN Sorage(Used)");

            jLabelHostName.setText("---");
            jLabelIPAddress.setText("---");
            jLabelCPUUsage.setText("---");
            jLabelPhysicalMTotal.setText("---");
            jLabelPhysicalMUsed.setText("---");
            jLabelVirtualMTotal.setText("---");
            jLabelVirtualMUsed.setText("---");
            jLabelLocalDiskTotal.setText("---");
            jLabelLocalDiskUsed.setText("---");
            jLabelSanDiskTotal.setText("---");
            jLabelSanDiskUsed.setText("---");

        }

        private void setDisplayTextDefaultColor() {
            jLabelHostName.setForeground(new java.awt.Color(0, 0, 255));
            jLabelIPAddress.setForeground(new java.awt.Color(0, 0, 255));
            jLabelCPUUsage.setForeground(new java.awt.Color(0, 0, 255));
            jLabelLocalDiskTotal.setForeground(new java.awt.Color(0, 0, 255));
            jLabelLocalDiskUsed.setForeground(new java.awt.Color(0, 0, 255));
            jLabelPhysicalMTotal.setForeground(new java.awt.Color(0, 0, 255));
            jLabelPhysicalMUsed.setForeground(new java.awt.Color(0, 0, 255));
            jLabelVirtualMTotal.setForeground(new java.awt.Color(0, 0, 255));
            jLabelVirtualMUsed.setForeground(new java.awt.Color(0, 0, 255));
            jLabelSanDiskTotal.setForeground(new java.awt.Color(0, 0, 255));
            jLabelSanDiskUsed.setForeground(new java.awt.Color(0, 0, 255));
        }

        private void initLayOut() {
            javax.swing.GroupLayout jPanelLayout = new javax.swing.GroupLayout(this);
            setLayout(jPanelLayout);
            jPanelLayout.setHorizontalGroup(
                    jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addGap(18, 18, 18).addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jLabelPhysicalMUsed, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelPhysicalMTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelCPUUsage, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelIPAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelHostName, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelVirtualMTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelVirtualMUsed, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelLocalDiskTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelLocalDiskUsed, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelSanDiskTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelSanDiskUsed, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))));
            jPanelLayout.setVerticalGroup(
                    jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelLayout.createSequentialGroup().addContainerGap()
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1).addComponent(jLabelHostName))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2).addComponent(jLabelIPAddress))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3).addComponent(jLabelCPUUsage))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4).addComponent(jLabelPhysicalMTotal))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5).addComponent(jLabelPhysicalMUsed))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6).addComponent(jLabelVirtualMTotal))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7).addComponent(jLabelVirtualMUsed))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8).addComponent(jLabelLocalDiskTotal))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9).addComponent(jLabelLocalDiskUsed))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10).addComponent(jLabelSanDiskTotal))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11).addComponent(jLabelSanDiskUsed)).addContainerGap()));
        }
    }

    class SysInfoClientThread extends Thread {

        @Override
        public void run() {
            LOG.info("SysInfoClientThread started.");
            while (runSysInfoThread) {
                if ( TimCorbaClient.getInstance().ready) {
                    instance.sysInfoOIM = TimCorbaClient.getInstance().getSysStateInfo(SYSAWPpty.moduleNameOIM);
                    //sysInfoTIM = CorbaClient.getSysStateInfo(SYSAWPpty.moduleNameTIM);
                    //sysInfoTEM = CorbaClient.getSysStateInfo(SYSAWPpty.moduleNameTEM);
                    instance.oimPanel.setSysInfo(sysInfoOIM);
                    //TODO display sysInfo for TEM, TIM, Dissem, SIM, STM
                    try {
                        SysInfoClientThread.sleep(SYSAWPpty.sysInfoRetrievalInterval * 1000);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                } else {
                    try {
                        SysInfoClientThread.sleep(SYSAWPpty.sysInfoRetrievalInterval * 1500);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
            }
            LOG.info("SysInfoClientThread ended.");
        }
    }

    class SysInfoFrameListener implements InternalFrameListener {

        public void internalFrameOpened(InternalFrameEvent e) {
            runSysInfoThread = true;
        }

        public void internalFrameClosing(InternalFrameEvent e) {
            runSysInfoThread = false;
        }

        public void internalFrameClosed(InternalFrameEvent e) {
            runSysInfoThread = false;
        }

        public void internalFrameIconified(InternalFrameEvent e) {
            runSysInfoThread = false;
        }

        public void internalFrameDeiconified(InternalFrameEvent e) {
            runSysInfoThread = true;
        }

        public void internalFrameActivated(InternalFrameEvent e) {
            runSysInfoThread = true;
        }

        public void internalFrameDeactivated(InternalFrameEvent e) {
            runSysInfoThread = false;
        }
    }
}
