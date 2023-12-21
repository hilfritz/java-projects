package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_RoadWork
 * <li> <b>Repository Id</b> IDL:itransport/IR_RoadWork:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_RoadWork {
  ...
};
 * </pre>
 */
public final class IR_RoadWork implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public java.lang.String WK_PERMIT_NO;
  
  public java.lang.String CONTRACT_COMPANY;
  
  public java.lang.String SITE_SUPER_NAME;
  
  public java.lang.String SITE_SUPER_NO;
  
  public byte RD_WK_TYPE;
  
  public java.lang.String RD_WK_TYPE_DESC;
  
  public itransport.IR_Tow[] irtow;

  public IR_RoadWork () {
    WK_PERMIT_NO = "";
    CONTRACT_COMPANY = "";
    SITE_SUPER_NAME = "";
    SITE_SUPER_NO = "";
    RD_WK_TYPE_DESC = "";
  }

  public IR_RoadWork (final int IR_ID, 
                      final long START_TIME, 
                      final java.lang.String WK_PERMIT_NO, 
                      final java.lang.String CONTRACT_COMPANY, 
                      final java.lang.String SITE_SUPER_NAME, 
                      final java.lang.String SITE_SUPER_NO, 
                      final byte RD_WK_TYPE, 
                      final java.lang.String RD_WK_TYPE_DESC, 
                      final itransport.IR_Tow[] irtow) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.WK_PERMIT_NO = WK_PERMIT_NO;
    this.CONTRACT_COMPANY = CONTRACT_COMPANY;
    this.SITE_SUPER_NAME = SITE_SUPER_NAME;
    this.SITE_SUPER_NO = SITE_SUPER_NO;
    this.RD_WK_TYPE = RD_WK_TYPE;
    this.RD_WK_TYPE_DESC = RD_WK_TYPE_DESC;
    this.irtow = irtow;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_RoadWork {");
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
    _ret.append("long START_TIME=");
    _ret.append(START_TIME);
    _ret.append(",\n");
    _ret.append("java.lang.String WK_PERMIT_NO=");
    _ret.append(WK_PERMIT_NO != null?'\"' + WK_PERMIT_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CONTRACT_COMPANY=");
    _ret.append(CONTRACT_COMPANY != null?'\"' + CONTRACT_COMPANY + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String SITE_SUPER_NAME=");
    _ret.append(SITE_SUPER_NAME != null?'\"' + SITE_SUPER_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String SITE_SUPER_NO=");
    _ret.append(SITE_SUPER_NO != null?'\"' + SITE_SUPER_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("byte RD_WK_TYPE=");
    _ret.append(RD_WK_TYPE);
    _ret.append(",\n");
    _ret.append("java.lang.String RD_WK_TYPE_DESC=");
    _ret.append(RD_WK_TYPE_DESC != null?'\"' + RD_WK_TYPE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.IR_Tow[] irtow=");
    _ret.append("{");
    if (irtow == null) {
      _ret.append(irtow);
    } else {
      for (int $counter11 = 0; $counter11 < irtow.length; $counter11++) {
        _ret.append(irtow[$counter11]);
        if ($counter11 < irtow.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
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
    if (o instanceof itransport.IR_RoadWork) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR_RoadWork obj = (itransport.IR_RoadWork)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.WK_PERMIT_NO == obj.WK_PERMIT_NO ||
         (this.WK_PERMIT_NO != null && obj.WK_PERMIT_NO != null && this.WK_PERMIT_NO.equals(obj.WK_PERMIT_NO));
        if (!res) break;
        res = this.CONTRACT_COMPANY == obj.CONTRACT_COMPANY ||
         (this.CONTRACT_COMPANY != null && obj.CONTRACT_COMPANY != null && this.CONTRACT_COMPANY.equals(obj.CONTRACT_COMPANY));
        if (!res) break;
        res = this.SITE_SUPER_NAME == obj.SITE_SUPER_NAME ||
         (this.SITE_SUPER_NAME != null && obj.SITE_SUPER_NAME != null && this.SITE_SUPER_NAME.equals(obj.SITE_SUPER_NAME));
        if (!res) break;
        res = this.SITE_SUPER_NO == obj.SITE_SUPER_NO ||
         (this.SITE_SUPER_NO != null && obj.SITE_SUPER_NO != null && this.SITE_SUPER_NO.equals(obj.SITE_SUPER_NO));
        if (!res) break;
        res = this.RD_WK_TYPE == obj.RD_WK_TYPE;
        if (!res) break;
        res = this.RD_WK_TYPE_DESC == obj.RD_WK_TYPE_DESC ||
         (this.RD_WK_TYPE_DESC != null && obj.RD_WK_TYPE_DESC != null && this.RD_WK_TYPE_DESC.equals(obj.RD_WK_TYPE_DESC));
        if (!res) break;
          if (res = (this.irtow.length == obj.irtow.length)) {
            for (int $counter12 = 0; res && $counter12 < this.irtow.length; $counter12++) {
              res = this.irtow[$counter12] == obj.irtow[$counter12] ||
               (this.irtow[$counter12] != null && obj.irtow[$counter12] != null && this.irtow[$counter12].equals(obj.irtow[$counter12]));
            }
          }
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
