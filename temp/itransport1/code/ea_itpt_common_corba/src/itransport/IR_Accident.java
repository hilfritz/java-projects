package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Accident
 * <li> <b>Repository Id</b> IDL:itransport/IR_Accident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Accident {
  ...
};
 * </pre>
 */
public final class IR_Accident implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public long TIME_OF_REMOVAL;
  
  public byte ACC_TYPE;
  
  public java.lang.String ACC_TYPE_OTH;
  
  public byte ROAD_STATE;
  
  public short FATAL_NO;
  
  public short SERIOUS_NO;
  
  public short SLIGHT_NO;
  
  public java.lang.String DAMAGE;
  
  public byte DANGER_TYPE;
  
  public java.lang.String DANGER_TYPE_OTH;
  
  public itransport.IR_Tow[] irtow;

  public IR_Accident () {
    ACC_TYPE_OTH = "";
    DAMAGE = "";
    DANGER_TYPE_OTH = "";
  }

  public IR_Accident (final int IR_ID, 
                      final long START_TIME, 
                      final long TIME_OF_REMOVAL, 
                      final byte ACC_TYPE, 
                      final java.lang.String ACC_TYPE_OTH, 
                      final byte ROAD_STATE, 
                      final short FATAL_NO, 
                      final short SERIOUS_NO, 
                      final short SLIGHT_NO, 
                      final java.lang.String DAMAGE, 
                      final byte DANGER_TYPE, 
                      final java.lang.String DANGER_TYPE_OTH, 
                      final itransport.IR_Tow[] irtow) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.TIME_OF_REMOVAL = TIME_OF_REMOVAL;
    this.ACC_TYPE = ACC_TYPE;
    this.ACC_TYPE_OTH = ACC_TYPE_OTH;
    this.ROAD_STATE = ROAD_STATE;
    this.FATAL_NO = FATAL_NO;
    this.SERIOUS_NO = SERIOUS_NO;
    this.SLIGHT_NO = SLIGHT_NO;
    this.DAMAGE = DAMAGE;
    this.DANGER_TYPE = DANGER_TYPE;
    this.DANGER_TYPE_OTH = DANGER_TYPE_OTH;
    this.irtow = irtow;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Accident {");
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
    _ret.append("byte ACC_TYPE=");
    _ret.append(ACC_TYPE);
    _ret.append(",\n");
    _ret.append("java.lang.String ACC_TYPE_OTH=");
    _ret.append(ACC_TYPE_OTH != null?'\"' + ACC_TYPE_OTH + '\"':null);
    _ret.append(",\n");
    _ret.append("byte ROAD_STATE=");
    _ret.append(ROAD_STATE);
    _ret.append(",\n");
    _ret.append("short FATAL_NO=");
    _ret.append(FATAL_NO);
    _ret.append(",\n");
    _ret.append("short SERIOUS_NO=");
    _ret.append(SERIOUS_NO);
    _ret.append(",\n");
    _ret.append("short SLIGHT_NO=");
    _ret.append(SLIGHT_NO);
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
    _ret.append("itransport.IR_Tow[] irtow=");
    _ret.append("{");
    if (irtow == null) {
      _ret.append(irtow);
    } else {
      for (int $counter9 = 0; $counter9 < irtow.length; $counter9++) {
        _ret.append(irtow[$counter9]);
        if ($counter9 < irtow.length - 1) {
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
    if (o instanceof itransport.IR_Accident) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR_Accident obj = (itransport.IR_Accident)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.TIME_OF_REMOVAL == obj.TIME_OF_REMOVAL;
        if (!res) break;
        res = this.ACC_TYPE == obj.ACC_TYPE;
        if (!res) break;
        res = this.ACC_TYPE_OTH == obj.ACC_TYPE_OTH ||
         (this.ACC_TYPE_OTH != null && obj.ACC_TYPE_OTH != null && this.ACC_TYPE_OTH.equals(obj.ACC_TYPE_OTH));
        if (!res) break;
        res = this.ROAD_STATE == obj.ROAD_STATE;
        if (!res) break;
        res = this.FATAL_NO == obj.FATAL_NO;
        if (!res) break;
        res = this.SERIOUS_NO == obj.SERIOUS_NO;
        if (!res) break;
        res = this.SLIGHT_NO == obj.SLIGHT_NO;
        if (!res) break;
        res = this.DAMAGE == obj.DAMAGE ||
         (this.DAMAGE != null && obj.DAMAGE != null && this.DAMAGE.equals(obj.DAMAGE));
        if (!res) break;
        res = this.DANGER_TYPE == obj.DANGER_TYPE;
        if (!res) break;
        res = this.DANGER_TYPE_OTH == obj.DANGER_TYPE_OTH ||
         (this.DANGER_TYPE_OTH != null && obj.DANGER_TYPE_OTH != null && this.DANGER_TYPE_OTH.equals(obj.DANGER_TYPE_OTH));
        if (!res) break;
          if (res = (this.irtow.length == obj.irtow.length)) {
            for (int $counter10 = 0; res && $counter10 < this.irtow.length; $counter10++) {
              res = this.irtow[$counter10] == obj.irtow[$counter10] ||
               (this.irtow[$counter10] != null && obj.irtow[$counter10] != null && this.irtow[$counter10].equals(obj.irtow[$counter10]));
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
