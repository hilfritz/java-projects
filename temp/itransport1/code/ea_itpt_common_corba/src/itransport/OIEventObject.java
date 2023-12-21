package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OIEventObject
 * <li> <b>Repository Id</b> IDL:itransport/OIEventObject:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct OIEventObject {
  ...
};
 * </pre>
 */
public final class OIEventObject implements org.omg.CORBA.portable.IDLEntity {
  
  public int EventNo;
  
  public org.omg.CORBA.Any Detail;

  public OIEventObject () {
  }

  public OIEventObject (final int EventNo, 
                        final org.omg.CORBA.Any Detail) {
    this.EventNo = EventNo;
    this.Detail = Detail;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.OIEventObject {");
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
    _ret.append("int EventNo=");
    _ret.append(EventNo);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any Detail=");
    _ret.append(Detail);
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
    if (o instanceof itransport.OIEventObject) {
      _cmpMap.put(_currentThread, o);
      final itransport.OIEventObject obj = (itransport.OIEventObject)o;
      boolean res = true;
      do {
        res = this.EventNo == obj.EventNo;
        if (!res) break;
        res = this.Detail == obj.Detail ||
         (this.Detail != null && obj.Detail != null && this.Detail.equals(obj.Detail));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
