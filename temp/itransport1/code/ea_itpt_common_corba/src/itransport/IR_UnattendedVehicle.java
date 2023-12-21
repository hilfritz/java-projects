package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_UnattendedVehicle
 * <li> <b>Repository Id</b> IDL:itransport/IR_UnattendedVehicle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_UnattendedVehicle {
  ...
};
 * </pre>
 */
public final class IR_UnattendedVehicle implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public long TIME_OF_REMOVAL;
  
  public java.lang.String DAMAGE;
  
  public byte DANGER_TYPE;
  
  public java.lang.String DANGER_TYPE_OTH;
  
  public java.lang.String VALUABLE;
  
  public byte CL_BY_TP;
  
  public java.lang.String CL_TP_OFFICER;
  
  public java.lang.String OTH;
  
  public itransport.IR_Tow[] irtow;

  public IR_UnattendedVehicle () {
    DAMAGE = "";
    DANGER_TYPE_OTH = "";
    VALUABLE = "";
    CL_TP_OFFICER = "";
    OTH = "";
  }

  public IR_UnattendedVehicle (final int IR_ID, 
                               final long START_TIME, 
                               final long TIME_OF_REMOVAL, 
                               final java.lang.String DAMAGE, 
                               final byte DANGER_TYPE, 
                               final java.lang.String DANGER_TYPE_OTH, 
                               final java.lang.String VALUABLE, 
                               final byte CL_BY_TP, 
                               final java.lang.String CL_TP_OFFICER, 
                               final java.lang.String OTH, 
                               final itransport.IR_Tow[] irtow) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.TIME_OF_REMOVAL = TIME_OF_REMOVAL;
    this.DAMAGE = DAMAGE;
    this.DANGER_TYPE = DANGER_TYPE;
    this.DANGER_TYPE_OTH = DANGER_TYPE_OTH;
    this.VALUABLE = VALUABLE;
    this.CL_BY_TP = CL_BY_TP;
    this.CL_TP_OFFICER = CL_TP_OFFICER;
    this.OTH = OTH;
    this.irtow = irtow;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_UnattendedVehicle {");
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
    _ret.append("long TIME_OF_REMOVAL=");
    _ret.append(TIME_OF_REMOVAL);
    _ret.append(",\n");
    _ret.append("java.lang.String DAMAGE=");
    _ret.append(DAMAGE != null?'\"' + DAMAGE + '\"':null);
    _ret.append(",\n");
    _ret.append("byte DANGER_TYPE=");
    _ret.append(DANGER_TYPE);
    _ret.append(",\n");
    _ret.append("java.lang.String DANGER_TYPE_OTH=");
    _ret.append(DANGER_TYPE_OTH != null?'\"' + DANGER_TYPE_OTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String VALUABLE=");
    _ret.append(VALUABLE != null?'\"' + VALUABLE + '\"':null);
    _ret.append(",\n");
    _ret.append("byte CL_BY_TP=");
    _ret.append(CL_BY_TP);
    _ret.append(",\n");
    _ret.append("java.lang.String CL_TP_OFFICER=");
    _ret.append(CL_TP_OFFICER != null?'\"' + CL_TP_OFFICER + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String OTH=");
    _ret.append(OTH != null?'\"' + OTH + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.IR_Tow[] irtow=");
    _ret.append("{");
    if (irtow == null) {
      _ret.append(irtow);
    } else {
      for (int $counter13 = 0; $counter13 < irtow.length; $counter13++) {
        _ret.append(irtow[$counter13]);
        if ($counter13 < irtow.length - 1) {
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
    if (o instanceof itransport.IR_UnattendedVehicle) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR_UnattendedVehicle obj = (itransport.IR_UnattendedVehicle)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.TIME_OF_REMOVAL == obj.TIME_OF_REMOVAL;
        if (!res) break;
        res = this.DAMAGE == obj.DAMAGE ||
         (this.DAMAGE != null && obj.DAMAGE != null && this.DAMAGE.equals(obj.DAMAGE));
        if (!res) break;
        res = this.DANGER_TYPE == obj.DANGER_TYPE;
        if (!res) break;
        res = this.DANGER_TYPE_OTH == obj.DANGER_TYPE_OTH ||
         (this.DANGER_TYPE_OTH != null && obj.DANGER_TYPE_OTH != null && this.DANGER_TYPE_OTH.equals(obj.DANGER_TYPE_OTH));
        if (!res) break;
        res = this.VALUABLE == obj.VALUABLE ||
         (this.VALUABLE != null && obj.VALUABLE != null && this.VALUABLE.equals(obj.VALUABLE));
        if (!res) break;
        res = this.CL_BY_TP == obj.CL_BY_TP;
        if (!res) break;
        res = this.CL_TP_OFFICER == obj.CL_TP_OFFICER ||
         (this.CL_TP_OFFICER != null && obj.CL_TP_OFFICER != null && this.CL_TP_OFFICER.equals(obj.CL_TP_OFFICER));
        if (!res) break;
        res = this.OTH == obj.OTH ||
         (this.OTH != null && obj.OTH != null && this.OTH.equals(obj.OTH));
        if (!res) break;
          if (res = (this.irtow.length == obj.irtow.length)) {
            for (int $counter14 = 0; res && $counter14 < this.irtow.length; $counter14++) {
              res = this.irtow[$counter14] == obj.irtow[$counter14] ||
               (this.irtow[$counter14] != null && obj.irtow[$counter14] != null && this.irtow[$counter14].equals(obj.irtow[$counter14]));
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
