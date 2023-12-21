package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusCodeValueData
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusCodeValueData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EquipStatusCodeValueData {
  ...
};
 * </pre>
 */
public final class EquipStatusCodeValueData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String statusCode;
  
  public org.omg.CORBA.Any statusValue;

  public EquipStatusCodeValueData () {
    statusCode = "";
  }

  public EquipStatusCodeValueData (final java.lang.String statusCode, 
                                   final org.omg.CORBA.Any statusValue) {
    this.statusCode = statusCode;
    this.statusValue = statusValue;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EquipStatusCodeValueData {");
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
    _ret.append("java.lang.String statusCode=");
    _ret.append(statusCode != null?'\"' + statusCode + '\"':null);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any statusValue=");
    _ret.append(statusValue);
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
    if (o instanceof itransport.EquipStatusCodeValueData) {
      _cmpMap.put(_currentThread, o);
      final itransport.EquipStatusCodeValueData obj = (itransport.EquipStatusCodeValueData)o;
      boolean res = true;
      do {
        res = this.statusCode == obj.statusCode ||
         (this.statusCode != null && obj.statusCode != null && this.statusCode.equals(obj.statusCode));
        if (!res) break;
        res = this.statusValue == obj.statusValue ||
         (this.statusValue != null && obj.statusValue != null && this.statusValue.equals(obj.statusValue));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
