package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Reading_Alarm {
  ...
};
 * </pre>
 */
public final class Reading_Alarm implements org.omg.CORBA.portable.IDLEntity {
  
  public int class_id;
  
  public org.omg.CORBA.Any reading_alarm_value;

  public Reading_Alarm () {
  }

  public Reading_Alarm (final int class_id, 
                        final org.omg.CORBA.Any reading_alarm_value) {
    this.class_id = class_id;
    this.reading_alarm_value = reading_alarm_value;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Reading_Alarm {");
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
    _ret.append("org.omg.CORBA.Any reading_alarm_value=");
    _ret.append(reading_alarm_value);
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
    if (o instanceof itransport.Reading_Alarm) {
      _cmpMap.put(_currentThread, o);
      final itransport.Reading_Alarm obj = (itransport.Reading_Alarm)o;
      boolean res = true;
      do {
        res = this.class_id == obj.class_id;
        if (!res) break;
        res = this.reading_alarm_value == obj.reading_alarm_value ||
         (this.reading_alarm_value != null && obj.reading_alarm_value != null && this.reading_alarm_value.equals(obj.reading_alarm_value));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
