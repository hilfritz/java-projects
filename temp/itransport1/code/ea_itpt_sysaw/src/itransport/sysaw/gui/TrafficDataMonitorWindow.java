package itransport.sysaw.gui;

import itransport.sysaw.db.SYSAWDBConn;
import itransport.sysaw.utils.SYSAWPpty;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import oracle.jdbc.OracleResultSet;
import org.apache.log4j.Logger;

public class TrafficDataMonitorWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(TrafficDataMonitorWindow.class);
    private static final ImageIcon iconHealthy = new ImageIcon(SYSAWPpty.trafficDataHealthyImage);
    private static final ImageIcon iconUnHealthy = new ImageIcon(SYSAWPpty.trafficDataUnHealthyImage);
    private static TrafficDataMonitorWindow instance;
    private String windowTitle = "Traffic Data Status";
    private static short locationX = 500;
    private static short locationY = 100;
    public boolean checkStatus = false;
    private  TrafficDataStatusCheckThread checkThread = null;

    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);

    private final TrafficDataStatus emasStatus = new TrafficDataStatus("EMAS");
    private final TrafficDataStatus eaStatus = new TrafficDataStatus("EMAS Arterial");
    private final TrafficDataStatus kpeStatus = new TrafficDataStatus("KPE/MCE");
    private final TrafficDataStatus glideStatus = new TrafficDataStatus("GLIDE");
    private final TrafficDataStatus fctStatus = new TrafficDataStatus("FCT/WVT");
    private final TrafficDataStatus tsStatus = new TrafficDataStatus("TrafficScan");
    private final TrafficDataStatus jeyeStatus = new TrafficDataStatus("J-eyes");

    private  final String emasTrafficMeasureTableName = "dbo.HIST_EMAS_TRAFFIC_MEASURE";
    private  final String eaTrafficMeasureTableName = "dbo.HIST_EAC_TRAFFIC_MEASURE";
    private  final String kpeTrafficMeasureTableName = "dbo.HIST_KPE_MCE_TRAFFIC_MEASURE";
    private  final String glideTrafficMeasureTableName = "dbo.HIST_GLIDE_DET_DATA";
    private  final String fctTrafficMeasureTableName = "dbo.HIST_ST_TRAFFIC_MEASURE";
    private  final String tsTrafficMeasureTableName = "dbo.HIST_TS_TRAFFIC_MEASURE";
    private  final String jeyesTrafficMeasureTableName = "dbo.HIST_JEYE_TRAFFIC_MEASURE";

    public TrafficDataMonitorWindow() {
        initComponents();
        init();
    }

    public static TrafficDataMonitorWindow getInstance() {
        if (instance == null) {
            instance = new TrafficDataMonitorWindow();
        } else if (instance.isClosed) {
            instance = new TrafficDataMonitorWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        updateDisplay();
        checkStatus = true;
        checkThread = new TrafficDataStatusCheckThread();
        checkThread.start();
        setVisible(true);
        repaint();
    }

    private void init() {
        setLocation(locationX, locationY);
        setTitle(windowTitle);
        setClosable(true);
        setIconifiable(false);
    }

    private void setStatus(JLabel labelTime, JLabel labelIcon, String timeReceived, boolean health) {
        try {
            if (health) {
                labelIcon.setIcon(iconHealthy);
            } else {
                labelIcon.setIcon(iconUnHealthy);
            }
            if(timeReceived==null){
                labelTime.setText("---");
            }else{
                labelTime.setText(timeReceived);
            }
        } catch (Exception e) {
            LOG.debug("Exception while update traffic data status. " +e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabelDT_EMAS = new javax.swing.JLabel();
        jLabelStatus_EMAS = new javax.swing.JLabel();
        jLabelStatus_EA = new javax.swing.JLabel();
        jLabelDT_EA = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabelStatus_KPE = new javax.swing.JLabel();
        jLabelDT_KPE = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabelStatus_GLIDE = new javax.swing.JLabel();
        jLabelDT_GLIDE = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabelDT_FCT = new javax.swing.JLabel();
        jLabelStatus_FCT = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabelDT_TS = new javax.swing.JLabel();
        jLabelStatus_TS = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabelDT_Jeyes = new javax.swing.JLabel();
        jLabelStatus_Jeyes = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameClosed(evt);
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
            }
        });

        jLabel1.setText("EMAS");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 11));
        jLabel2.setText("ITS");

        jLabelDT_EMAS.setText("--");

        jLabelStatus_EMAS.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabelStatus_EA.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabelDT_EA.setText("--");

        jLabel3.setText("EMAS Arterial");

        jLabelStatus_KPE.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabelDT_KPE.setText("--");

        jLabel4.setText("KPE/MCE");

        jLabelStatus_GLIDE.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabelDT_GLIDE.setText("--");

        jLabel5.setText("GLIDE");

        jLabel6.setText("FCT/WVT");

        jLabelDT_FCT.setText("--");

        jLabelStatus_FCT.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel7.setText("TrafficScan");

        jLabelDT_TS.setText("--");

        jLabelStatus_TS.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel8.setText("J-Eyes");

        jLabelDT_Jeyes.setText("--");

        jLabelStatus_Jeyes.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 11));
        jLabel10.setText("Data Last Received At");

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 11));
        jLabel11.setText("Status");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 190, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 66, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelDT_EMAS, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jLabel10)
                            .addComponent(jLabelDT_EA, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jLabelDT_KPE, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jLabelDT_GLIDE, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jLabelDT_FCT, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jLabelDT_TS, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                            .addComponent(jLabelDT_Jeyes, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelStatus_Jeyes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelStatus_TS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelStatus_FCT, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelStatus_GLIDE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelStatus_KPE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelStatus_EA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelStatus_EMAS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabelDT_EMAS)
                    .addComponent(jLabelStatus_EMAS, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabelDT_EA)
                    .addComponent(jLabelStatus_EA, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabelDT_KPE)
                    .addComponent(jLabelStatus_KPE, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabelDT_GLIDE)
                    .addComponent(jLabelStatus_GLIDE, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabelDT_FCT)
                    .addComponent(jLabelStatus_FCT, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabelDT_TS)
                    .addComponent(jLabelStatus_TS, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabelDT_Jeyes)
                    .addComponent(jLabelStatus_Jeyes, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formInternalFrameClosed(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosed
        checkStatus = false;
    }//GEN-LAST:event_formInternalFrameClosed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabelDT_EA;
    private javax.swing.JLabel jLabelDT_EMAS;
    private javax.swing.JLabel jLabelDT_FCT;
    private javax.swing.JLabel jLabelDT_GLIDE;
    private javax.swing.JLabel jLabelDT_Jeyes;
    private javax.swing.JLabel jLabelDT_KPE;
    private javax.swing.JLabel jLabelDT_TS;
    private javax.swing.JLabel jLabelStatus_EA;
    private javax.swing.JLabel jLabelStatus_EMAS;
    private javax.swing.JLabel jLabelStatus_FCT;
    private javax.swing.JLabel jLabelStatus_GLIDE;
    private javax.swing.JLabel jLabelStatus_Jeyes;
    private javax.swing.JLabel jLabelStatus_KPE;
    private javax.swing.JLabel jLabelStatus_TS;
    // End of variables declaration//GEN-END:variables

    //TODO to add MCE traffic meausre status here
    private void doCheckTrafficDataStatus(){
        SYSAWDBConn conn = null;
        try{
            conn = SYSAWDBConn.getHistConnection();
            assignValueToTrafficDataStatus(conn, emasStatus, emasTrafficMeasureTableName);
            assignValueToTrafficDataStatus(conn, eaStatus, eaTrafficMeasureTableName);
            assignValueToTrafficDataStatus(conn, kpeStatus, kpeTrafficMeasureTableName);
            assignValueToTrafficDataStatus(conn, glideStatus, glideTrafficMeasureTableName);
            assignValueToTrafficDataStatus(conn, fctStatus, fctTrafficMeasureTableName);
            assignValueToTrafficDataStatus(conn, tsStatus, tsTrafficMeasureTableName);
            assignValueToTrafficDataStatus(conn, jeyeStatus, jeyesTrafficMeasureTableName);
        }catch (SQLException e) {
            LOG.error("SQL Error executing SQL query in doCheckTrafficDataStatus()."
                    + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in doCheckTrafficDataStatus()."
                            + e.getMessage(), e);
                }
            }
        }
    }

    private void assignValueToTrafficDataStatus(SYSAWDBConn conn, TrafficDataStatus status, String tableName) {
        OracleResultSet rs = null;
        String sqlSrt = "select max(DATE_TIME) from " + tableName;

        try {
            rs = conn.executeQuery(sqlSrt);
            if (rs.next()) {
                long timeReceived = 0;
                if (rs.getTimestamp(1) != null) {
                    timeReceived = rs.getTimestamp(1).getTime();
                    status.dtReceived = convertDateToString(new Date(timeReceived));
                }
                if (getTimeNow() - timeReceived < SYSAWPpty.trafficDataStatusUnhealthyAfter * 1000) {
                    status.health = true;
                } else {
                    status.health = false;
                }
            } else {
                status.health = false;
                LOG.debug("No record found in " + tableName + ". Set health status to false.");
            }
        } catch (Exception ex) {
            LOG.error("Error in assignValueToTrafficDataStatus", ex);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                }
            }
        }
    }

   private void updateDisplay(){
       LOG.info("!!!updateDisplay!!!");
       setStatus(jLabelDT_EMAS, jLabelStatus_EMAS, emasStatus.dtReceived, emasStatus.health);
       setStatus(jLabelDT_EA, jLabelStatus_EA, eaStatus.dtReceived, eaStatus.health);
       setStatus(jLabelDT_KPE, jLabelStatus_KPE, kpeStatus.dtReceived, kpeStatus.health);
       setStatus(jLabelDT_GLIDE, jLabelStatus_GLIDE, glideStatus.dtReceived, glideStatus.health);
       setStatus(jLabelDT_FCT, jLabelStatus_FCT, fctStatus.dtReceived, fctStatus.health);
       setStatus(jLabelDT_TS, jLabelStatus_TS, tsStatus.dtReceived, tsStatus.health);
       setStatus(jLabelDT_Jeyes, jLabelStatus_Jeyes, jeyeStatus.dtReceived, jeyeStatus.health);
   }

    private static long getTimeNow(){
        Date now = new Date();
        return now.getTime();
    }

    private static String convertDateToString(Date date) {
        return sdf.format(date);
    }

    class TrafficDataStatus {

        public String source;
        public String dtReceived;
        public boolean health;

        public TrafficDataStatus(String sourceName) {
            source = sourceName;
            health = false;
        }
    }

    class TrafficDataStatusCheckThread extends Thread {

        @Override
        public void run() {
            LOG.info("TrafficDataStatusCheckThread started...");
            while (checkStatus) {
                instance.doCheckTrafficDataStatus();
                instance.updateDisplay();

                try {
                    TrafficDataStatusCheckThread.sleep(SYSAWPpty.trafficDataStatusRetrievalInterval * 1000);
                } catch (InterruptedException ex) {
                    LOG.warn("Exception while trying to put this thread into sleep mode:" + ex.getMessage());
                }

            }
            LOG.info("TrafficDataStatusCheckThread ended...");
        }
    }
}
