package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AP_Struct
 * <li> <b>Repository Id</b> IDL:itransport/AP_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AP_Struct {
  ...
};
 * </pre>
 */
public final class AP_Struct implements org.omg.CORBA.portable.IDLEntity {
  
  public int els_id;
  
  public int ap_id;
  
  public itransport.structAPCmd[] cmd_list;

  public AP_Struct () {
  }

  public AP_Struct (final int els_id, 
                    final int ap_id, 
                    final itransport.structAPCmd[] cmd_list) {
    this.els_id = els_id;
    this.ap_id = ap_id;
    this.cmd_list = cmd_list;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.AP_Struct {");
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
    _ret.append("int els_id=");
    _ret.append(els_id);
    _ret.append(",\n");
    _ret.append("int ap_id=");
    _ret.append(ap_id);
    _ret.append(",\n");
    _ret.append("itransport.structAPCmd[] cmd_list=");
    _ret.append("{");
    if (cmd_list == null) {
      _ret.append(cmd_list);
    } else {
      for (int $counter233 = 0; $counter233 < cmd_list.length; $counter233++) {
        _ret.append(cmd_list[$counter233]);
        if ($counter233 < cmd_list.length - 1) {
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
    if (o instanceof itransport.AP_Struct) {
      _cmpMap.put(_currentThread, o);
      final itransport.AP_Struct obj = (itransport.AP_Struct)o;
      boolean res = true;
      do {
        res = this.els_id == obj.els_id;
        if (!res) break;
        res = this.ap_id == obj.ap_id;
        if (!res) break;
          if (res = (this.cmd_list.length == obj.cmd_list.length)) {
            for (int $counter234 = 0; res && $counter234 < this.cmd_list.length; $counter234++) {
              res = this.cmd_list[$counter234] == obj.cmd_list[$counter234] ||
               (this.cmd_list[$counter234] != null && obj.cmd_list[$counter234] != null && this.cmd_list[$counter234].equals(obj.cmd_list[$counter234]));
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
