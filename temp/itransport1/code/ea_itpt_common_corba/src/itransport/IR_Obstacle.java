package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Obstacle
 * <li> <b>Repository Id</b> IDL:itransport/IR_Obstacle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Obstacle {
  ...
};
 * </pre>
 */
public final class IR_Obstacle implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public long TIME_OF_REMOVAL;
  
  public short OBSTACLE_TYPE;
  
  public java.lang.String OBSTACLE_TYPE_OTH;
  
  public itransport.IR_Tow[] irtow;

  public IR_Obstacle () {
    OBSTACLE_TYPE_OTH = "";
  }

  public IR_Obstacle (final int IR_ID, 
                      final long START_TIME, 
                      final long TIME_OF_REMOVAL, 
                      final short OBSTACLE_TYPE, 
                      final java.lang.String OBSTACLE_TYPE_OTH, 
                      final itransport.IR_Tow[] irtow) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.TIME_OF_REMOVAL = TIME_OF_REMOVAL;
    this.OBSTACLE_TYPE = OBSTACLE_TYPE;
    this.OBSTACLE_TYPE_OTH = OBSTACLE_TYPE_OTH;
    this.irtow = irtow;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Obstacle {");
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
    _ret.append("short OBSTACLE_TYPE=");
    _ret.append(OBSTACLE_TYPE);
    _ret.append(",\n");
    _ret.append("java.lang.String OBSTACLE_TYPE_OTH=");
    _ret.append(OBSTACLE_TYPE_OTH != null?'\"' + OBSTACLE_TYPE_OTH + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.IR_Tow[] irtow=");
    _ret.append("{");
    if (irtow == null) {
      _ret.append(irtow);
    } else {
      for (int $counter17 = 0; $counter17 < irtow.length; $counter17++) {
        _ret.append(irtow[$counter17]);
        if ($counter17 < irtow.length - 1) {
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
    if (o instanceof itransport.IR_Obstacle) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR_Obstacle obj = (itransport.IR_Obstacle)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.TIME_OF_REMOVAL == obj.TIME_OF_REMOVAL;
        if (!res) break;
        res = this.OBSTACLE_TYPE == obj.OBSTACLE_TYPE;
        if (!res) break;
        res = this.OBSTACLE_TYPE_OTH == obj.OBSTACLE_TYPE_OTH ||
         (this.OBSTACLE_TYPE_OTH != null && obj.OBSTACLE_TYPE_OTH != null && this.OBSTACLE_TYPE_OTH.equals(obj.OBSTACLE_TYPE_OTH));
        if (!res) break;
          if (res = (this.irtow.length == obj.irtow.length)) {
            for (int $counter18 = 0; res && $counter18 < this.irtow.length; $counter18++) {
              res = this.irtow[$counter18] == obj.irtow[$counter18] ||
               (this.irtow[$counter18] != null && obj.irtow[$counter18] != null && this.irtow[$counter18].equals(obj.irtow[$counter18]));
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
