package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_GLAlarmClose
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_GLAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITPT_UMH_GLAlarmClose {
  ...
};
 * </pre>
 */
public final class ITPT_UMH_GLAlarmClose implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String[] Work_Order_ID;
  
  public long Alarm_Cose_Time;
  
  public int unique_id;

  public ITPT_UMH_GLAlarmClose () {
  }

  public ITPT_UMH_GLAlarmClose (final java.lang.String[] Work_Order_ID, 
                                final long Alarm_Cose_Time, 
                                final int unique_id) {
    this.Work_Order_ID = Work_Order_ID;
    this.Alarm_Cose_Time = Alarm_Cose_Time;
    this.unique_id = unique_id;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ITPT_UMH_GLAlarmClose {");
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
    _ret.append("java.lang.String[] Work_Order_ID=");
    _ret.append("{");
    if (Work_Order_ID == null) {
      _ret.append(Work_Order_ID);
    } else {
      for (int $counter7 = 0; $counter7 < Work_Order_ID.length; $counter7++) {
        _ret.append(Work_Order_ID[$counter7] != null?'\"' + Work_Order_ID[$counter7] + '\"':null);
        if ($counter7 < Work_Order_ID.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("long Alarm_Cose_Time=");
    _ret.append(Alarm_Cose_Time);
    _ret.append(",\n");
    _ret.append("int unique_id=");
    _ret.append(unique_id);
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
    if (o instanceof itransport.ITPT_UMH_GLAlarmClose) {
      _cmpMap.put(_currentThread, o);
      final itransport.ITPT_UMH_GLAlarmClose obj = (itransport.ITPT_UMH_GLAlarmClose)o;
      boolean res = true;
      do {
          if (res = (this.Work_Order_ID.length == obj.Work_Order_ID.length)) {
            for (int $counter8 = 0; res && $counter8 < this.Work_Order_ID.length; $counter8++) {
              res = this.Work_Order_ID[$counter8] == obj.Work_Order_ID[$counter8] ||
               (this.Work_Order_ID[$counter8] != null && obj.Work_Order_ID[$counter8] != null && this.Work_Order_ID[$counter8].equals(obj.Work_Order_ID[$counter8]));
            }
          }
        if (!res) break;
        res = this.Alarm_Cose_Time == obj.Alarm_Cose_Time;
        if (!res) break;
        res = this.unique_id == obj.unique_id;
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
