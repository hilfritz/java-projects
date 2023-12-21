/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package itransport.sysaw.app;

public final class IR_Main{

  public int IR_ID;

  public int ELS_ID1;

  public int ELS_ID2;

  public double tunnel_x;

  public double tunnel_y;

  public byte ZONE_ID;

  public byte TYPE;

  public long START_TIME;

  public String ROAD_NAME;

  public float UP_POINT;

  public float DN_POINT;

  public int UP_LINK_ID;

  public int DN_LINK_ID;

  public float DIST_TO_LINK_UPNODE;

  public double START_X_COOR;

  public double START_Y_COOR;

  public double END_X_COOR;

  public double END_Y_COOR;

  public byte LOC_TYPE;

  public byte LOC_CODE;

  public byte VERI_STATE;

  public String LANE_BLOCKAGE;

  public String CAM_ID;

  public byte SOURCE;

  public String SOURCE_OTH;

  public String COMMENTS;

  public long END_TIME;

  public byte DIR;

  public int CAUSE;

  public String LOC_DETAIL;

  public int UP_NODE_ID;

  public int DN_NODE_ID;

  public java.lang.String UP_NODE_DESC;

  public java.lang.String DN_NODE_DESC;

  public int DN_NODE_SITE_ID;

  public int DIST_TO_UPNODE;

  public byte CONGT_STATUS;

  public long CONGT_START_TIME;

  public long CONGT_END_TIME;

  public float Q_END_POINT;

  public double Q_END_X_COOR;

  public double Q_END_Y_COOR;

  public boolean simulated;

  public boolean manual;

  public boolean waiting_els;

  public String FAX_COMMENTS;

  public boolean DISPATCHED_VRS;

  public boolean DISPATCHED_LTM;

  public long DISPATCH_VRS_TIME;

  public long DISPATCH_LTM_TIME;

  public IR_Main () {
    ROAD_NAME = "";
    LANE_BLOCKAGE = "";
    CAM_ID = "";
    SOURCE_OTH = "";
    COMMENTS = "";
    LOC_DETAIL = "";
    UP_NODE_DESC = "";
    DN_NODE_DESC = "";
    FAX_COMMENTS = "";
  }

  public IR_Main (final int IR_ID,
                  final int ELS_ID1,
                  final int ELS_ID2,
                  final double tunnel_x,
                  final double tunnel_y,
                  final byte IFM_AP_STATUS,
                  final byte ZONE_ID,
                  final byte TYPE,
                  final long START_TIME,
                  final java.lang.String ROAD_NAME,
                  final float UP_POINT,
                  final float DN_POINT,
                  final int UP_LINK_ID,
                  final int DN_LINK_ID,
                  final float DIST_TO_LINK_UPNODE,
                  final double START_X_COOR,
                  final double START_Y_COOR,
                  final double END_X_COOR,
                  final double END_Y_COOR,
                  final byte LOC_TYPE,
                  final byte LOC_CODE,
                  final byte VERI_STATE,
                  final java.lang.String LANE_BLOCKAGE,
                  final java.lang.String CAM_ID,
                  final byte SOURCE,
                  final java.lang.String SOURCE_OTH,
                  final java.lang.String COMMENTS,
                  final long END_TIME,
                  final byte DIR,
                  final int CAUSE,
                  final java.lang.String LOC_DETAIL,
                  final int UP_NODE_ID,
                  final int DN_NODE_ID,
                  final java.lang.String UP_NODE_DESC,
                  final java.lang.String DN_NODE_DESC,
                  final int UP_NODE_SITE_ID,
                  final int DN_NODE_SITE_ID,
                  final int DIST_TO_UPNODE,
                  final byte CONGT_STATUS,
                  final long CONGT_START_TIME,
                  final long CONGT_END_TIME,
                  final float Q_END_POINT,
                  final double Q_END_X_COOR,
                  final double Q_END_Y_COOR,
                  final boolean simulated,
                  final boolean manual,
                  final boolean waiting_els,
                  final java.lang.String FAX_COMMENTS,
                  final boolean DISPATCHED_VRS,
                  final boolean DISPATCHED_LTM,
                  final long DISPATCH_VRS_TIME,
                  final long DISPATCH_LTM_TIME) {
    this.IR_ID = IR_ID;
    this.ELS_ID1 = ELS_ID1;
    this.ELS_ID2 = ELS_ID2;
    this.tunnel_x = tunnel_x;
    this.tunnel_y = tunnel_y;
    this.ZONE_ID = ZONE_ID;
    this.TYPE = TYPE;
    this.START_TIME = START_TIME;
    this.ROAD_NAME = ROAD_NAME;
    this.UP_POINT = UP_POINT;
    this.DN_POINT = DN_POINT;
    this.UP_LINK_ID = UP_LINK_ID;
    this.DN_LINK_ID = DN_LINK_ID;
    this.DIST_TO_LINK_UPNODE = DIST_TO_LINK_UPNODE;
    this.START_X_COOR = START_X_COOR;
    this.START_Y_COOR = START_Y_COOR;
    this.END_X_COOR = END_X_COOR;
    this.END_Y_COOR = END_Y_COOR;
    this.LOC_TYPE = LOC_TYPE;
    this.LOC_CODE = LOC_CODE;
    this.VERI_STATE = VERI_STATE;
    this.LANE_BLOCKAGE = LANE_BLOCKAGE;
    this.CAM_ID = CAM_ID;
    this.SOURCE = SOURCE;
    this.SOURCE_OTH = SOURCE_OTH;
    this.COMMENTS = COMMENTS;
    this.END_TIME = END_TIME;
    this.DIR = DIR;
    this.CAUSE = CAUSE;
    this.LOC_DETAIL = LOC_DETAIL;
    this.UP_NODE_ID = UP_NODE_ID;
    this.DN_NODE_ID = DN_NODE_ID;
    this.UP_NODE_DESC = UP_NODE_DESC;
    this.DN_NODE_DESC = DN_NODE_DESC;
    this.DN_NODE_SITE_ID = DN_NODE_SITE_ID;
    this.DIST_TO_UPNODE = DIST_TO_UPNODE;
    this.CONGT_STATUS = CONGT_STATUS;
    this.CONGT_START_TIME = CONGT_START_TIME;
    this.CONGT_END_TIME = CONGT_END_TIME;
    this.Q_END_POINT = Q_END_POINT;
    this.Q_END_X_COOR = Q_END_X_COOR;
    this.Q_END_Y_COOR = Q_END_Y_COOR;
    this.simulated = simulated;
    this.manual = manual;
    this.waiting_els = waiting_els;
    this.FAX_COMMENTS = FAX_COMMENTS;
    this.DISPATCHED_VRS = DISPATCHED_VRS;
    this.DISPATCHED_LTM = DISPATCHED_LTM;
    this.DISPATCH_VRS_TIME = DISPATCH_VRS_TIME;
    this.DISPATCH_LTM_TIME = DISPATCH_LTM_TIME;
  }

  private transient java.util.Hashtable _printMap = null;
    @Override
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("IR_Main {");
    final java.lang.Thread _currentThread = java.lang.Thread.currentThread();
    boolean justCreated = false;
    if (_printMap == null) {
      synchronized (this) {
        if (_printMap == null) {
          justCreated = true;
          _printMap = new java.util.Hashtable();
        }
      }
    }
    if (!justCreated) {
      if (_printMap.get(_currentThread) != null) {
        _ret.append("...}");
        return _ret.toString();
      }
    }
    _printMap.put(_currentThread, this);
    _ret.append("\n");
    _ret.append("int IR_ID=");
    _ret.append(IR_ID);
    _ret.append(",\n");
    _ret.append("int ELS_ID1=");
    _ret.append(ELS_ID1);
    _ret.append(",\n");
    _ret.append("int ELS_ID2=");
    _ret.append(ELS_ID2);
    _ret.append(",\n");
    _ret.append("double tunnel_x=");
    _ret.append(tunnel_x);
    _ret.append(",\n");
    _ret.append("double tunnel_y=");
    _ret.append(tunnel_y);
    _ret.append(",\n");
    _ret.append("byte ZONE_ID=");
    _ret.append(ZONE_ID);
    _ret.append(",\n");
    _ret.append("byte TYPE=");
    _ret.append(TYPE);
    _ret.append(",\n");
    _ret.append("long START_TIME=");
    _ret.append(START_TIME);
    _ret.append(",\n");
    _ret.append("java.lang.String ROAD_NAME=");
    _ret.append(ROAD_NAME != null?'\"' + ROAD_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("float UP_POINT=");
    _ret.append(UP_POINT);
    _ret.append(",\n");
    _ret.append("float DN_POINT=");
    _ret.append(DN_POINT);
    _ret.append(",\n");
    _ret.append("int UP_LINK_ID=");
    _ret.append(UP_LINK_ID);
    _ret.append(",\n");
    _ret.append("int DN_LINK_ID=");
    _ret.append(DN_LINK_ID);
    _ret.append(",\n");
    _ret.append("float DIST_TO_LINK_UPNODE=");
    _ret.append(DIST_TO_LINK_UPNODE);
    _ret.append(",\n");
    _ret.append("double START_X_COOR=");
    _ret.append(START_X_COOR);
    _ret.append(",\n");
    _ret.append("double START_Y_COOR=");
    _ret.append(START_Y_COOR);
    _ret.append(",\n");
    _ret.append("double END_X_COOR=");
    _ret.append(END_X_COOR);
    _ret.append(",\n");
    _ret.append("double END_Y_COOR=");
    _ret.append(END_Y_COOR);
    _ret.append(",\n");
    _ret.append("byte LOC_TYPE=");
    _ret.append(LOC_TYPE);
    _ret.append(",\n");
    _ret.append("byte LOC_CODE=");
    _ret.append(LOC_CODE);
    _ret.append(",\n");
    _ret.append("byte VERI_STATE=");
    _ret.append(VERI_STATE);
    _ret.append(",\n");
    _ret.append("java.lang.String LANE_BLOCKAGE=");
    _ret.append(LANE_BLOCKAGE != null?'\"' + LANE_BLOCKAGE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CAM_ID=");
    _ret.append(CAM_ID != null?'\"' + CAM_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("byte SOURCE=");
    _ret.append(SOURCE);
    _ret.append(",\n");
    _ret.append("java.lang.String SOURCE_OTH=");
    _ret.append(SOURCE_OTH != null?'\"' + SOURCE_OTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String COMMENTS=");
    _ret.append(COMMENTS != null?'\"' + COMMENTS + '\"':null);
    _ret.append(",\n");
    _ret.append("long END_TIME=");
    _ret.append(END_TIME);
    _ret.append(",\n");
    _ret.append("byte DIR=");
    _ret.append(DIR);
    _ret.append(",\n");
    _ret.append("int CAUSE=");
    _ret.append(CAUSE);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_DETAIL=");
    _ret.append(LOC_DETAIL != null?'\"' + LOC_DETAIL + '\"':null);
    _ret.append(",\n");
    _ret.append("int UP_NODE_ID=");
    _ret.append(UP_NODE_ID);
    _ret.append(",\n");
    _ret.append("int DN_NODE_ID=");
    _ret.append(DN_NODE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String UP_NODE_DESC=");
    _ret.append(UP_NODE_DESC != null?'\"' + UP_NODE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DN_NODE_DESC=");
    _ret.append(DN_NODE_DESC != null?'\"' + DN_NODE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("int DN_NODE_SITE_ID=");
    _ret.append(DN_NODE_SITE_ID);
    _ret.append(",\n");
    _ret.append("int DIST_TO_UPNODE=");
    _ret.append(DIST_TO_UPNODE);
    _ret.append(",\n");
    _ret.append("byte CONGT_STATUS=");
    _ret.append(CONGT_STATUS);
    _ret.append(",\n");
    _ret.append("long CONGT_START_TIME=");
    _ret.append(CONGT_START_TIME);
    _ret.append(",\n");
    _ret.append("long CONGT_END_TIME=");
    _ret.append(CONGT_END_TIME);
    _ret.append(",\n");
    _ret.append("float Q_END_POINT=");
    _ret.append(Q_END_POINT);
    _ret.append(",\n");
    _ret.append("double Q_END_X_COOR=");
    _ret.append(Q_END_X_COOR);
    _ret.append(",\n");
    _ret.append("double Q_END_Y_COOR=");
    _ret.append(Q_END_Y_COOR);
    _ret.append(",\n");
    _ret.append("boolean simulated=");
    _ret.append(simulated);
    _ret.append(",\n");
    _ret.append(",\n");
    _ret.append("boolean manual=");
    _ret.append(manual);
    _ret.append(",\n");
    _ret.append("boolean waiting_els=");
    _ret.append(waiting_els);
    _ret.append(",\n");
    _ret.append("java.lang.String FAX_COMMENTS=");
    _ret.append(FAX_COMMENTS != null?'\"' + FAX_COMMENTS + '\"':null);
    _ret.append(",\n");
    _ret.append("boolean DISPATCHED_VRS=");
    _ret.append(DISPATCHED_VRS);
    _ret.append(",\n");
    _ret.append("boolean DISPATCHED_LTM=");
    _ret.append(DISPATCHED_LTM);
    _ret.append(",\n");
    _ret.append("long DISPATCH_VRS_TIME=");
    _ret.append(DISPATCH_VRS_TIME);
    _ret.append(",\n");
    _ret.append("long DISPATCH_LTM_TIME=");
    _ret.append(DISPATCH_LTM_TIME);
    _ret.append("\n");
    _printMap.remove(_currentThread);
    _ret.append("}");
    return _ret.toString();
  }
}
