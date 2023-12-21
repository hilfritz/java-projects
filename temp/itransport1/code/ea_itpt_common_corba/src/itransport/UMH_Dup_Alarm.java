package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Dup_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Dup_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_Dup_Alarm {
  ...
};
 * </pre>
 */
public final class UMH_Dup_Alarm implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.ITPT_UMH_ITSAlarmOpen alarm;
  
  public java.lang.String[] wo_list;

  public UMH_Dup_Alarm () {
  }

  public UMH_Dup_Alarm (final itransport.ITPT_UMH_ITSAlarmOpen alarm, 
                        final java.lang.String[] wo_list) {
    this.alarm = alarm;
    this.wo_list = wo_list;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_Dup_Alarm {");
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
    _ret.append("itransport.ITPT_UMH_ITSAlarmOpen alarm=");
    _ret.append(alarm);
    _ret.append(",\n");
    _ret.append("java.lang.String[] wo_list=");
    _ret.append("{");
    if (wo_list == null) {
      _ret.append(wo_list);
    } else {
      for (int $counter19 = 0; $counter19 < wo_list.length; $counter19++) {
        _ret.append(wo_list[$counter19] != null?'\"' + wo_list[$counter19] + '\"':null);
        if ($counter19 < wo_list.length - 1) {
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
    if (o instanceof itransport.UMH_Dup_Alarm) {
      _cmpMap.put(_currentThread, o);
      final itransport.UMH_Dup_Alarm obj = (itransport.UMH_Dup_Alarm)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
          if (res = (this.wo_list.length == obj.wo_list.length)) {
            for (int $counter20 = 0; res && $counter20 < this.wo_list.length; $counter20++) {
              res = this.wo_list[$counter20] == obj.wo_list[$counter20] ||
               (this.wo_list[$counter20] != null && obj.wo_list[$counter20] != null && this.wo_list[$counter20].equals(obj.wo_list[$counter20]));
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
