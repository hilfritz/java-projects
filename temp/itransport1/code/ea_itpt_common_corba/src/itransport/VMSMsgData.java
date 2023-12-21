package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgData
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSMsgData {
  ...
};
 * </pre>
 */
public final class VMSMsgData implements org.omg.CORBA.portable.IDLEntity {
  
  public short categoryID;
  
  public java.lang.String equipType;
  
  public java.lang.String corridorCode;
  
  public byte inhibition;
  
  public long lastUpdateTime;
  
  public org.omg.CORBA.Any page;

  public VMSMsgData () {
    equipType = "";
    corridorCode = "";
  }

  public VMSMsgData (final short categoryID, 
                     final java.lang.String equipType, 
                     final java.lang.String corridorCode, 
                     final byte inhibition, 
                     final long lastUpdateTime, 
                     final org.omg.CORBA.Any page) {
    this.categoryID = categoryID;
    this.equipType = equipType;
    this.corridorCode = corridorCode;
    this.inhibition = inhibition;
    this.lastUpdateTime = lastUpdateTime;
    this.page = page;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.VMSMsgData {");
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
    _ret.append("short categoryID=");
    _ret.append(categoryID);
    _ret.append(",\n");
    _ret.append("java.lang.String equipType=");
    _ret.append(equipType != null?'\"' + equipType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String corridorCode=");
    _ret.append(corridorCode != null?'\"' + corridorCode + '\"':null);
    _ret.append(",\n");
    _ret.append("byte inhibition=");
    _ret.append(inhibition);
    _ret.append(",\n");
    _ret.append("long lastUpdateTime=");
    _ret.append(lastUpdateTime);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any page=");
    _ret.append(page);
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
    if (o instanceof itransport.VMSMsgData) {
      _cmpMap.put(_currentThread, o);
      final itransport.VMSMsgData obj = (itransport.VMSMsgData)o;
      boolean res = true;
      do {
        res = this.categoryID == obj.categoryID;
        if (!res) break;
        res = this.equipType == obj.equipType ||
         (this.equipType != null && obj.equipType != null && this.equipType.equals(obj.equipType));
        if (!res) break;
        res = this.corridorCode == obj.corridorCode ||
         (this.corridorCode != null && obj.corridorCode != null && this.corridorCode.equals(obj.corridorCode));
        if (!res) break;
        res = this.inhibition == obj.inhibition;
        if (!res) break;
        res = this.lastUpdateTime == obj.lastUpdateTime;
        if (!res) break;
        res = this.page == obj.page ||
         (this.page != null && obj.page != null && this.page.equals(obj.page));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
