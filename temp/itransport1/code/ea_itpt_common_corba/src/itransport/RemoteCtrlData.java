package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RemoteCtrlData {
  ...
};
 * </pre>
 */
public final class RemoteCtrlData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipType;
  
  public java.lang.String equipID;
  
  public java.lang.String cmdCode;
  
  public org.omg.CORBA.Any cmdvalue;

  public RemoteCtrlData () {
    equipType = "";
    equipID = "";
    cmdCode = "";
  }

  public RemoteCtrlData (final java.lang.String equipType, 
                         final java.lang.String equipID, 
                         final java.lang.String cmdCode, 
                         final org.omg.CORBA.Any cmdvalue) {
    this.equipType = equipType;
    this.equipID = equipID;
    this.cmdCode = cmdCode;
    this.cmdvalue = cmdvalue;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RemoteCtrlData {");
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
    _ret.append("java.lang.String equipType=");
    _ret.append(equipType != null?'\"' + equipType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cmdCode=");
    _ret.append(cmdCode != null?'\"' + cmdCode + '\"':null);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any cmdvalue=");
    _ret.append(cmdvalue);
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
    if (o instanceof itransport.RemoteCtrlData) {
      _cmpMap.put(_currentThread, o);
      final itransport.RemoteCtrlData obj = (itransport.RemoteCtrlData)o;
      boolean res = true;
      do {
        res = this.equipType == obj.equipType ||
         (this.equipType != null && obj.equipType != null && this.equipType.equals(obj.equipType));
        if (!res) break;
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.cmdCode == obj.cmdCode ||
         (this.cmdCode != null && obj.cmdCode != null && this.cmdCode.equals(obj.cmdCode));
        if (!res) break;
        res = this.cmdvalue == obj.cmdvalue ||
         (this.cmdvalue != null && obj.cmdvalue != null && this.cmdvalue.equals(obj.cmdvalue));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
