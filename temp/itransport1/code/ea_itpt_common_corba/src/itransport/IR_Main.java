package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Main
 * <li> <b>Repository Id</b> IDL:itransport/IR_Main:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Main {
  ...
};
 * </pre>
 */
public final class IR_Main implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public int ELS_ID1;
  
  public int ELS_ID2;
  
  public double tunnel_x;
  
  public double tunnel_y;
  
  public byte TEM_AP_STATUS;
  
  public byte ZONE_ID;
  
  public byte TYPE;
  
  public long START_TIME;
  
  public java.lang.String ROAD_NAME;
  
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
  
  public java.lang.String LANE_BLOCKAGE;
  
  public java.lang.String CAM_ID;
  
  public byte SOURCE;
  
  public java.lang.String SOURCE_OTH;
  
  public java.lang.String COMMENTS;
  
  public long END_TIME;
  
  public byte DIR;
  
  public int CAUSE;
  
  public java.lang.String LOC_DETAIL;
  
  public int UP_NODE_ID;
  
  public int DN_NODE_ID;
  
  public java.lang.String UP_NODE_DESC;
  
  public java.lang.String DN_NODE_DESC;
  
  public int UP_NODE_SITE_ID;
  
  public int DN_NODE_SITE_ID;
  
  public int DIST_TO_UPNODE;
  
  public byte CONGT_STATUS;
  
  public long CONGT_START_TIME;
  
  public long CONGT_END_TIME;
  
  public float Q_END_POINT;
  
  public double Q_END_X_COOR;
  
  public double Q_END_Y_COOR;
  
  public boolean simulated;
  
  public itransport.IR_Partner[] Partner;
  
  public boolean manual;
  
  public boolean waiting_els;
  
  public java.lang.String FAX_COMMENTS;
  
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
                  final byte TEM_AP_STATUS, 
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
                  final itransport.IR_Partner[] Partner, 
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
    this.TEM_AP_STATUS = TEM_AP_STATUS;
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
    this.UP_NODE_SITE_ID = UP_NODE_SITE_ID;
    this.DN_NODE_SITE_ID = DN_NODE_SITE_ID;
    this.DIST_TO_UPNODE = DIST_TO_UPNODE;
    this.CONGT_STATUS = CONGT_STATUS;
    this.CONGT_START_TIME = CONGT_START_TIME;
    this.CONGT_END_TIME = CONGT_END_TIME;
    this.Q_END_POINT = Q_END_POINT;
    this.Q_END_X_COOR = Q_END_X_COOR;
    this.Q_END_Y_COOR = Q_END_Y_COOR;
    this.simulated = simulated;
    this.Partner = Partner;
    this.manual = manual;
    this.waiting_els = waiting_els;
    this.FAX_COMMENTS = FAX_COMMENTS;
    this.DISPATCHED_VRS = DISPATCHED_VRS;
    this.DISPATCHED_LTM = DISPATCHED_LTM;
    this.DISPATCH_VRS_TIME = DISPATCH_VRS_TIME;
    this.DISPATCH_LTM_TIME = DISPATCH_LTM_TIME;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Main {");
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
    _ret.append("byte TEM_AP_STATUS=");
    _ret.append(TEM_AP_STATUS);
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
    _ret.append("int UP_NODE_SITE_ID=");
    _ret.append(UP_NODE_SITE_ID);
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
    _ret.append("itransport.IR_Partner[] Partner=");
    _ret.append("{");
    if (Partner == null) {
      _ret.append(Partner);
    } else {
      for (int $counter21 = 0; $counter21 < Partner.length; $counter21++) {
        _ret.append(Partner[$counter21]);
        if ($counter21 < Partner.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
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

  private transient java.util.Hashtable _cmpMap = null;
  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    final java.lang.Thread _currentThread = java.lang.Thread.currentThread();
    boolean justCreated = false;
    if (_cmpMap == null) {
      synchronized (this) {
        if (_cmpMap == null) {
          justCreated = true;
          _cmpMap = new java.util.Hashtable();
        }
      }
    }
    if (!justCreated) {
      final java.lang.Object _cmpObj;
      _cmpObj= _cmpMap.get(_currentThread);
      if (_cmpObj != null) return o == _cmpObj;
    }
    if (o instanceof itransport.IR_Main) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR_Main obj = (itransport.IR_Main)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.ELS_ID1 == obj.ELS_ID1;
        if (!res) break;
        res = this.ELS_ID2 == obj.ELS_ID2;
        if (!res) break;
        res = this.tunnel_x == obj.tunnel_x;
        if (!res) break;
        res = this.tunnel_y == obj.tunnel_y;
        if (!res) break;
        res = this.TEM_AP_STATUS == obj.TEM_AP_STATUS;
        if (!res) break;
        res = this.ZONE_ID == obj.ZONE_ID;
        if (!res) break;
        res = this.TYPE == obj.TYPE;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.ROAD_NAME == obj.ROAD_NAME ||
         (this.ROAD_NAME != null && obj.ROAD_NAME != null && this.ROAD_NAME.equals(obj.ROAD_NAME));
        if (!res) break;
        res = this.UP_POINT == obj.UP_POINT;
        if (!res) break;
        res = this.DN_POINT == obj.DN_POINT;
        if (!res) break;
        res = this.UP_LINK_ID == obj.UP_LINK_ID;
        if (!res) break;
        res = this.DN_LINK_ID == obj.DN_LINK_ID;
        if (!res) break;
        res = this.DIST_TO_LINK_UPNODE == obj.DIST_TO_LINK_UPNODE;
        if (!res) break;
        res = this.START_X_COOR == obj.START_X_COOR;
        if (!res) break;
        res = this.START_Y_COOR == obj.START_Y_COOR;
        if (!res) break;
        res = this.END_X_COOR == obj.END_X_COOR;
        if (!res) break;
        res = this.END_Y_COOR == obj.END_Y_COOR;
        if (!res) break;
        res = this.LOC_TYPE == obj.LOC_TYPE;
        if (!res) break;
        res = this.LOC_CODE == obj.LOC_CODE;
        if (!res) break;
        res = this.VERI_STATE == obj.VERI_STATE;
        if (!res) break;
        res = this.LANE_BLOCKAGE == obj.LANE_BLOCKAGE ||
         (this.LANE_BLOCKAGE != null && obj.LANE_BLOCKAGE != null && this.LANE_BLOCKAGE.equals(obj.LANE_BLOCKAGE));
        if (!res) break;
        res = this.CAM_ID == obj.CAM_ID ||
         (this.CAM_ID != null && obj.CAM_ID != null && this.CAM_ID.equals(obj.CAM_ID));
        if (!res) break;
        res = this.SOURCE == obj.SOURCE;
        if (!res) break;
        res = this.SOURCE_OTH == obj.SOURCE_OTH ||
         (this.SOURCE_OTH != null && obj.SOURCE_OTH != null && this.SOURCE_OTH.equals(obj.SOURCE_OTH));
        if (!res) break;
        res = this.COMMENTS == obj.COMMENTS ||
         (this.COMMENTS != null && obj.COMMENTS != null && this.COMMENTS.equals(obj.COMMENTS));
        if (!res) break;
        res = this.END_TIME == obj.END_TIME;
        if (!res) break;
        res = this.DIR == obj.DIR;
        if (!res) break;
        res = this.CAUSE == obj.CAUSE;
        if (!res) break;
        res = this.LOC_DETAIL == obj.LOC_DETAIL ||
         (this.LOC_DETAIL != null && obj.LOC_DETAIL != null && this.LOC_DETAIL.equals(obj.LOC_DETAIL));
        if (!res) break;
        res = this.UP_NODE_ID == obj.UP_NODE_ID;
        if (!res) break;
        res = this.DN_NODE_ID == obj.DN_NODE_ID;
        if (!res) break;
        res = this.UP_NODE_DESC == obj.UP_NODE_DESC ||
         (this.UP_NODE_DESC != null && obj.UP_NODE_DESC != null && this.UP_NODE_DESC.equals(obj.UP_NODE_DESC));
        if (!res) break;
        res = this.DN_NODE_DESC == obj.DN_NODE_DESC ||
         (this.DN_NODE_DESC != null && obj.DN_NODE_DESC != null && this.DN_NODE_DESC.equals(obj.DN_NODE_DESC));
        if (!res) break;
        res = this.UP_NODE_SITE_ID == obj.UP_NODE_SITE_ID;
        if (!res) break;
        res = this.DN_NODE_SITE_ID == obj.DN_NODE_SITE_ID;
        if (!res) break;
        res = this.DIST_TO_UPNODE == obj.DIST_TO_UPNODE;
        if (!res) break;
        res = this.CONGT_STATUS == obj.CONGT_STATUS;
        if (!res) break;
        res = this.CONGT_START_TIME == obj.CONGT_START_TIME;
        if (!res) break;
        res = this.CONGT_END_TIME == obj.CONGT_END_TIME;
        if (!res) break;
        res = this.Q_END_POINT == obj.Q_END_POINT;
        if (!res) break;
        res = this.Q_END_X_COOR == obj.Q_END_X_COOR;
        if (!res) break;
        res = this.Q_END_Y_COOR == obj.Q_END_Y_COOR;
        if (!res) break;
        res = this.simulated == obj.simulated;
        if (!res) break;
          if (res = (this.Partner.length == obj.Partner.length)) {
            for (int $counter22 = 0; res && $counter22 < this.Partner.length; $counter22++) {
              res = this.Partner[$counter22] == obj.Partner[$counter22] ||
               (this.Partner[$counter22] != null && obj.Partner[$counter22] != null && this.Partner[$counter22].equals(obj.Partner[$counter22]));
            }
          }
        if (!res) break;
        res = this.manual == obj.manual;
        if (!res) break;
        res = this.waiting_els == obj.waiting_els;
        if (!res) break;
        res = this.FAX_COMMENTS == obj.FAX_COMMENTS ||
         (this.FAX_COMMENTS != null && obj.FAX_COMMENTS != null && this.FAX_COMMENTS.equals(obj.FAX_COMMENTS));
        if (!res) break;
        res = this.DISPATCHED_VRS == obj.DISPATCHED_VRS;
        if (!res) break;
        res = this.DISPATCHED_LTM == obj.DISPATCHED_LTM;
        if (!res) break;
        res = this.DISPATCH_VRS_TIME == obj.DISPATCH_VRS_TIME;
        if (!res) break;
        res = this.DISPATCH_LTM_TIME == obj.DISPATCH_LTM_TIME;
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
