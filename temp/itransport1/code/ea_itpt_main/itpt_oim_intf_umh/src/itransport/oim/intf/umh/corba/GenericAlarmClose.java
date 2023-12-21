package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmClose {
  ...
};
 * </pre>
 */
public final class GenericAlarmClose implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String[] WOIDs;
  
  public long AlarmCloseTime;

  public GenericAlarmClose () {
  }

  public GenericAlarmClose (final java.lang.String[] WOIDs, 
                            final long AlarmCloseTime) {
    this.WOIDs = WOIDs;
    this.AlarmCloseTime = AlarmCloseTime;
  }

  private transient java.util.Hashtable _printMap = null;
  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.GenericAlarmClose {");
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
    _ret.append("java.lang.String[] WOIDs=");
    _ret.append("{");
    if (WOIDs == null) {
      _ret.append(WOIDs);
    } else {
      for (int $counter3 = 0; $counter3 < WOIDs.length; $counter3++) {
        _ret.append(WOIDs[$counter3] != null?'\"' + WOIDs[$counter3] + '\"':null);
        if ($counter3 < WOIDs.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("long AlarmCloseTime=");
    _ret.append(AlarmCloseTime);
    _ret.append("\n");
    _printMap.remove(_currentThread);
    _ret.append("}");
    return _ret.toString();
  }

  private transient java.util.Hashtable _cmpMap = null;
  @Override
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
    if (o instanceof itransport.oim.intf.umh.corba.GenericAlarmClose) {
      _cmpMap.put(_currentThread, o);
      final itransport.oim.intf.umh.corba.GenericAlarmClose obj = (itransport.oim.intf.umh.corba.GenericAlarmClose)o;
      boolean res = true;
      do {
          if (res = (this.WOIDs.length == obj.WOIDs.length)) {
            for (int $counter4 = 0; res && $counter4 < this.WOIDs.length; $counter4++) {
              res = this.WOIDs[$counter4] == obj.WOIDs[$counter4] ||
               (this.WOIDs[$counter4] != null && obj.WOIDs[$counter4] != null && this.WOIDs[$counter4].equals(obj.WOIDs[$counter4]));
            }
          }
        if (!res) break;
        res = this.AlarmCloseTime == obj.AlarmCloseTime;
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
