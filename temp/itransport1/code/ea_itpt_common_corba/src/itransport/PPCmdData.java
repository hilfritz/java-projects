package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdData
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PPCmdData {
  ...
};
 * </pre>
 */
public final class PPCmdData implements org.omg.CORBA.portable.IDLEntity {
  
  public int cmdID;
  
  public java.lang.String sysID;
  
  public itransport.RemoteCtrlData ctrl;

  public PPCmdData () {
    sysID = "";
  }

  public PPCmdData (final int cmdID, 
                    final java.lang.String sysID, 
                    final itransport.RemoteCtrlData ctrl) {
    this.cmdID = cmdID;
    this.sysID = sysID;
    this.ctrl = ctrl;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PPCmdData {");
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
    _ret.append("int cmdID=");
    _ret.append(cmdID);
    _ret.append(",\n");
    _ret.append("java.lang.String sysID=");
    _ret.append(sysID != null?'\"' + sysID + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.RemoteCtrlData ctrl=");
    _ret.append(ctrl);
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
    if (o instanceof itransport.PPCmdData) {
      _cmpMap.put(_currentThread, o);
      final itransport.PPCmdData obj = (itransport.PPCmdData)o;
      boolean res = true;
      do {
        res = this.cmdID == obj.cmdID;
        if (!res) break;
        res = this.sysID == obj.sysID ||
         (this.sysID != null && obj.sysID != null && this.sysID.equals(obj.sysID));
        if (!res) break;
        res = this.ctrl == obj.ctrl ||
         (this.ctrl != null && obj.ctrl != null && this.ctrl.equals(obj.ctrl));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
