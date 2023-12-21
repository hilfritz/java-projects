package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::System_Status
 * <li> <b>Repository Id</b> IDL:itransport/System_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct System_Status {
  ...
};
 * </pre>
 */
public final class System_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.Interface_Status[] status;
  
  public short bad_sys_cnt;
  
  public itransport.FireProcessStruct fire_progress;

  public System_Status () {
  }

  public System_Status (final itransport.Interface_Status[] status, 
                        final short bad_sys_cnt, 
                        final itransport.FireProcessStruct fire_progress) {
    this.status = status;
    this.bad_sys_cnt = bad_sys_cnt;
    this.fire_progress = fire_progress;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.System_Status {");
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
    _ret.append("itransport.Interface_Status[] status=");
    _ret.append("{");
    if (status == null) {
      _ret.append(status);
    } else {
      for (int $counter277 = 0; $counter277 < status.length; $counter277++) {
        _ret.append(status[$counter277]);
        if ($counter277 < status.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("short bad_sys_cnt=");
    _ret.append(bad_sys_cnt);
    _ret.append(",\n");
    _ret.append("itransport.FireProcessStruct fire_progress=");
    _ret.append(fire_progress);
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
    if (o instanceof itransport.System_Status) {
      _cmpMap.put(_currentThread, o);
      final itransport.System_Status obj = (itransport.System_Status)o;
      boolean res = true;
      do {
          if (res = (this.status.length == obj.status.length)) {
            for (int $counter278 = 0; res && $counter278 < this.status.length; $counter278++) {
              res = this.status[$counter278] == obj.status[$counter278] ||
               (this.status[$counter278] != null && obj.status[$counter278] != null && this.status[$counter278].equals(obj.status[$counter278]));
            }
          }
        if (!res) break;
        res = this.bad_sys_cnt == obj.bad_sys_cnt;
        if (!res) break;
        res = this.fire_progress == obj.fire_progress ||
         (this.fire_progress != null && obj.fire_progress != null && this.fire_progress.equals(obj.fire_progress));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
