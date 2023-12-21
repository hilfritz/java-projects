package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusData
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EquipStatusData {
  ...
};
 * </pre>
 */
public final class EquipStatusData implements org.omg.CORBA.portable.IDLEntity {
  
  public long detTime;
  
  public java.lang.String equipType;
  
  public java.lang.String equipID;
  
  public itransport.EquipStatusCodeValueData[] codeValueSeq;

  public EquipStatusData () {
    equipType = "";
    equipID = "";
  }

  public EquipStatusData (final long detTime, 
                          final java.lang.String equipType, 
                          final java.lang.String equipID, 
                          final itransport.EquipStatusCodeValueData[] codeValueSeq) {
    this.detTime = detTime;
    this.equipType = equipType;
    this.equipID = equipID;
    this.codeValueSeq = codeValueSeq;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EquipStatusData {");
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
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append(",\n");
    _ret.append("java.lang.String equipType=");
    _ret.append(equipType != null?'\"' + equipType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.EquipStatusCodeValueData[] codeValueSeq=");
    _ret.append("{");
    if (codeValueSeq == null) {
      _ret.append(codeValueSeq);
    } else {
      for (int $counter67 = 0; $counter67 < codeValueSeq.length; $counter67++) {
        _ret.append(codeValueSeq[$counter67]);
        if ($counter67 < codeValueSeq.length - 1) {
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
    if (o instanceof itransport.EquipStatusData) {
      _cmpMap.put(_currentThread, o);
      final itransport.EquipStatusData obj = (itransport.EquipStatusData)o;
      boolean res = true;
      do {
        res = this.detTime == obj.detTime;
        if (!res) break;
        res = this.equipType == obj.equipType ||
         (this.equipType != null && obj.equipType != null && this.equipType.equals(obj.equipType));
        if (!res) break;
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
          if (res = (this.codeValueSeq.length == obj.codeValueSeq.length)) {
            for (int $counter68 = 0; res && $counter68 < this.codeValueSeq.length; $counter68++) {
              res = this.codeValueSeq[$counter68] == obj.codeValueSeq[$counter68] ||
               (this.codeValueSeq[$counter68] != null && obj.codeValueSeq[$counter68] != null && this.codeValueSeq[$counter68].equals(obj.codeValueSeq[$counter68]));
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
