package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SCN {
  ...
};
 * </pre>
 */
public final class T_SCN implements org.omg.CORBA.portable.IDLEntity {
  
  public int SCNID;
  
  public java.lang.String Description;
  
  public int Inhibition;
  
  public int Fire;
  
  public int Deactivation;
  
  public itransport.T_CMD[] CmdList;

  public T_SCN () {
    Description = "";
  }

  public T_SCN (final int SCNID, 
                final java.lang.String Description, 
                final int Inhibition, 
                final int Fire, 
                final int Deactivation, 
                final itransport.T_CMD[] CmdList) {
    this.SCNID = SCNID;
    this.Description = Description;
    this.Inhibition = Inhibition;
    this.Fire = Fire;
    this.Deactivation = Deactivation;
    this.CmdList = CmdList;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_SCN {");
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
    _ret.append("int SCNID=");
    _ret.append(SCNID);
    _ret.append(",\n");
    _ret.append("java.lang.String Description=");
    _ret.append(Description != null?'\"' + Description + '\"':null);
    _ret.append(",\n");
    _ret.append("int Inhibition=");
    _ret.append(Inhibition);
    _ret.append(",\n");
    _ret.append("int Fire=");
    _ret.append(Fire);
    _ret.append(",\n");
    _ret.append("int Deactivation=");
    _ret.append(Deactivation);
    _ret.append(",\n");
    _ret.append("itransport.T_CMD[] CmdList=");
    _ret.append("{");
    if (CmdList == null) {
      _ret.append(CmdList);
    } else {
      for (int $counter45 = 0; $counter45 < CmdList.length; $counter45++) {
        _ret.append(CmdList[$counter45]);
        if ($counter45 < CmdList.length - 1) {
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
    if (o instanceof itransport.T_SCN) {
      _cmpMap.put(_currentThread, o);
      final itransport.T_SCN obj = (itransport.T_SCN)o;
      boolean res = true;
      do {
        res = this.SCNID == obj.SCNID;
        if (!res) break;
        res = this.Description == obj.Description ||
         (this.Description != null && obj.Description != null && this.Description.equals(obj.Description));
        if (!res) break;
        res = this.Inhibition == obj.Inhibition;
        if (!res) break;
        res = this.Fire == obj.Fire;
        if (!res) break;
        res = this.Deactivation == obj.Deactivation;
        if (!res) break;
          if (res = (this.CmdList.length == obj.CmdList.length)) {
            for (int $counter46 = 0; res && $counter46 < this.CmdList.length; $counter46++) {
              res = this.CmdList[$counter46] == obj.CmdList[$counter46] ||
               (this.CmdList[$counter46] != null && obj.CmdList[$counter46] != null && this.CmdList[$counter46].equals(obj.CmdList[$counter46]));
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
