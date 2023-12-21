package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneIwUserInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/ZoneIwUserInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ZoneIwUserInfoStruct {
  ...
};
 * </pre>
 */
public final class ZoneIwUserInfoStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte[] ZONE_ID;
  
  public java.lang.String IW_ID;
  
  public java.lang.String USER_ID;

  public ZoneIwUserInfoStruct () {
    IW_ID = "";
    USER_ID = "";
  }

  public ZoneIwUserInfoStruct (final byte[] ZONE_ID, 
                               final java.lang.String IW_ID, 
                               final java.lang.String USER_ID) {
    this.ZONE_ID = ZONE_ID;
    this.IW_ID = IW_ID;
    this.USER_ID = USER_ID;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ZoneIwUserInfoStruct {");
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
    _ret.append("byte[] ZONE_ID=");
    _ret.append("{");
    if (ZONE_ID == null) {
      _ret.append(ZONE_ID);
    } else {
      for (int $counter256 = 0; $counter256 < ZONE_ID.length; $counter256++) {
        _ret.append(ZONE_ID[$counter256]);
        if ($counter256 < ZONE_ID.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("java.lang.String IW_ID=");
    _ret.append(IW_ID != null?'\"' + IW_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String USER_ID=");
    _ret.append(USER_ID != null?'\"' + USER_ID + '\"':null);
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
    if (o instanceof itransport.ZoneIwUserInfoStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.ZoneIwUserInfoStruct obj = (itransport.ZoneIwUserInfoStruct)o;
      boolean res = true;
      do {
        if (res = (this.ZONE_ID.length == obj.ZONE_ID.length)) {
          for (int $counter257 = 0; res && $counter257 < this.ZONE_ID.length; $counter257++) {
            res = this.ZONE_ID[$counter257] == obj.ZONE_ID[$counter257];
          }
        }
        if (!res) break;
        res = this.IW_ID == obj.IW_ID ||
         (this.IW_ID != null && obj.IW_ID != null && this.IW_ID.equals(obj.IW_ID));
        if (!res) break;
        res = this.USER_ID == obj.USER_ID ||
         (this.USER_ID != null && obj.USER_ID != null && this.USER_ID.equals(obj.USER_ID));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
