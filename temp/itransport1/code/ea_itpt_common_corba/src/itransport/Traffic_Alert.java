package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert {
  ...
};
 * </pre>
 */
public final class Traffic_Alert implements org.omg.CORBA.portable.IDLEntity {
  
  public int class_id;
  
  public org.omg.CORBA.Any traffic_alert_value;

  public Traffic_Alert () {
  }

  public Traffic_Alert (final int class_id, 
                        final org.omg.CORBA.Any traffic_alert_value) {
    this.class_id = class_id;
    this.traffic_alert_value = traffic_alert_value;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Traffic_Alert {");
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
    _ret.append("int class_id=");
    _ret.append(class_id);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any traffic_alert_value=");
    _ret.append(traffic_alert_value);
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
    if (o instanceof itransport.Traffic_Alert) {
      _cmpMap.put(_currentThread, o);
      final itransport.Traffic_Alert obj = (itransport.Traffic_Alert)o;
      boolean res = true;
      do {
        res = this.class_id == obj.class_id;
        if (!res) break;
        res = this.traffic_alert_value == obj.traffic_alert_value ||
         (this.traffic_alert_value != null && obj.traffic_alert_value != null && this.traffic_alert_value.equals(obj.traffic_alert_value));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
