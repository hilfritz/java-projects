package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMASEqtStatusStruct {
  ...
};
 * </pre>
 */
public final class EMASEqtStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public org.omg.CORBA.Any EQT_STATUS;

  public EMASEqtStatusStruct () {
    EQT_ID = "";
  }

  public EMASEqtStatusStruct (final java.lang.String EQT_ID, 
                              final org.omg.CORBA.Any EQT_STATUS) {
    this.EQT_ID = EQT_ID;
    this.EQT_STATUS = EQT_STATUS;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EMASEqtStatusStruct {");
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
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any EQT_STATUS=");
    _ret.append(EQT_STATUS);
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
    if (o instanceof itransport.EMASEqtStatusStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.EMASEqtStatusStruct obj = (itransport.EMASEqtStatusStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.EQT_STATUS == obj.EQT_STATUS ||
         (this.EQT_STATUS != null && obj.EQT_STATUS != null && this.EQT_STATUS.equals(obj.EQT_STATUS));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
