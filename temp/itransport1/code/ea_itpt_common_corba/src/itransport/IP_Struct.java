package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_Struct
 * <li> <b>Repository Id</b> IDL:itransport/IP_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IP_Struct {
  ...
};
 * </pre>
 */
public final class IP_Struct implements org.omg.CORBA.portable.IDLEntity {
  
  public int ir_id;
  
  public int ip_id;
  
  public int glideRelatedIPFlag;
  
  public long issue_date;
  
  public itransport.structIPCmd[] cmd_list;

  public IP_Struct () {
  }

  public IP_Struct (final int ir_id, 
                    final int ip_id, 
                    final int glideRelatedIPFlag, 
                    final long issue_date, 
                    final itransport.structIPCmd[] cmd_list) {
    this.ir_id = ir_id;
    this.ip_id = ip_id;
    this.glideRelatedIPFlag = glideRelatedIPFlag;
    this.issue_date = issue_date;
    this.cmd_list = cmd_list;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IP_Struct {");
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
    _ret.append("int ir_id=");
    _ret.append(ir_id);
    _ret.append(",\n");
    _ret.append("int ip_id=");
    _ret.append(ip_id);
    _ret.append(",\n");
    _ret.append("int glideRelatedIPFlag=");
    _ret.append(glideRelatedIPFlag);
    _ret.append(",\n");
    _ret.append("long issue_date=");
    _ret.append(issue_date);
    _ret.append(",\n");
    _ret.append("itransport.structIPCmd[] cmd_list=");
    _ret.append("{");
    if (cmd_list == null) {
      _ret.append(cmd_list);
    } else {
      for (int $counter225 = 0; $counter225 < cmd_list.length; $counter225++) {
        _ret.append(cmd_list[$counter225]);
        if ($counter225 < cmd_list.length - 1) {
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
    if (o instanceof itransport.IP_Struct) {
      _cmpMap.put(_currentThread, o);
      final itransport.IP_Struct obj = (itransport.IP_Struct)o;
      boolean res = true;
      do {
        res = this.ir_id == obj.ir_id;
        if (!res) break;
        res = this.ip_id == obj.ip_id;
        if (!res) break;
        res = this.glideRelatedIPFlag == obj.glideRelatedIPFlag;
        if (!res) break;
        res = this.issue_date == obj.issue_date;
        if (!res) break;
          if (res = (this.cmd_list.length == obj.cmd_list.length)) {
            for (int $counter226 = 0; res && $counter226 < this.cmd_list.length; $counter226++) {
              res = this.cmd_list[$counter226] == obj.cmd_list[$counter226] ||
               (this.cmd_list[$counter226] != null && obj.cmd_list[$counter226] != null && this.cmd_list[$counter226].equals(obj.cmd_list[$counter226]));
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
