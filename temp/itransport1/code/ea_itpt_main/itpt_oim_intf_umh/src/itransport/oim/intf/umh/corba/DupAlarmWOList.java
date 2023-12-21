package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::DupAlarmWOList
 * <li> <b>Repository Id</b> IDL:UMH/DupAlarmWOList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DupAlarmWOList {
  ...
};
 * </pre>
 */
public final class DupAlarmWOList implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.oim.intf.umh.corba.GenericAlarmOpen AlarmObj;
  
  public java.lang.String[] WOIDs;

  public DupAlarmWOList () {
  }

  public DupAlarmWOList (final itransport.oim.intf.umh.corba.GenericAlarmOpen AlarmObj, 
                         final java.lang.String[] WOIDs) {
    this.AlarmObj = AlarmObj;
    this.WOIDs = WOIDs;
  }

  private transient java.util.Hashtable _printMap = null;
  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.DupAlarmWOList {");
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
    _ret.append("UMH.GenericAlarmOpen AlarmObj=");
    _ret.append(AlarmObj);
    _ret.append(",\n");
    _ret.append("java.lang.String[] WOIDs=");
    _ret.append("{");
    if (WOIDs == null) {
      _ret.append(WOIDs);
    } else {
      for (int $counter7 = 0; $counter7 < WOIDs.length; $counter7++) {
        _ret.append(WOIDs[$counter7] != null?'\"' + WOIDs[$counter7] + '\"':null);
        if ($counter7 < WOIDs.length - 1) {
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
    if (o instanceof itransport.oim.intf.umh.corba.DupAlarmWOList) {
      _cmpMap.put(_currentThread, o);
      final itransport.oim.intf.umh.corba.DupAlarmWOList obj = (itransport.oim.intf.umh.corba.DupAlarmWOList)o;
      boolean res = true;
      do {
          res = this.AlarmObj == obj.AlarmObj ||
           (this.AlarmObj != null && obj.AlarmObj != null && this.AlarmObj.equals(obj.AlarmObj));
        if (!res) break;
          if (res = (this.WOIDs.length == obj.WOIDs.length)) {
            for (int $counter8 = 0; res && $counter8 < this.WOIDs.length; $counter8++) {
              res = this.WOIDs[$counter8] == obj.WOIDs[$counter8] ||
               (this.WOIDs[$counter8] != null && obj.WOIDs[$counter8] != null && this.WOIDs[$counter8].equals(obj.WOIDs[$counter8]));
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
