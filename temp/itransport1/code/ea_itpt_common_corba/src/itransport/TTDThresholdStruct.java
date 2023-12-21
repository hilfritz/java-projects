package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTDThresholdStruct
 * <li> <b>Repository Id</b> IDL:itransport/TTDThresholdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTDThresholdStruct {
  ...
};
 * </pre>
 */
public final class TTDThresholdStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public java.lang.String LOC_DESC;
  
  public itransport.TTThresholdStruct[] TTT_LIST;

  public TTDThresholdStruct () {
    EQT_ID = "";
    LOC_DESC = "";
  }

  public TTDThresholdStruct (final java.lang.String EQT_ID, 
                             final java.lang.String LOC_DESC, 
                             final itransport.TTThresholdStruct[] TTT_LIST) {
    this.EQT_ID = EQT_ID;
    this.LOC_DESC = LOC_DESC;
    this.TTT_LIST = TTT_LIST;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TTDThresholdStruct {");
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
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_DESC=");
    _ret.append(LOC_DESC != null?'\"' + LOC_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.TTThresholdStruct[] TTT_LIST=");
    _ret.append("{");
    if (TTT_LIST == null) {
      _ret.append(TTT_LIST);
    } else {
      for (int $counter17 = 0; $counter17 < TTT_LIST.length; $counter17++) {
        _ret.append(TTT_LIST[$counter17]);
        if ($counter17 < TTT_LIST.length - 1) {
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
    if (o instanceof itransport.TTDThresholdStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.TTDThresholdStruct obj = (itransport.TTDThresholdStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.LOC_DESC == obj.LOC_DESC ||
         (this.LOC_DESC != null && obj.LOC_DESC != null && this.LOC_DESC.equals(obj.LOC_DESC));
        if (!res) break;
        if (res = (this.TTT_LIST.length == obj.TTT_LIST.length)) {
          for (int $counter18 = 0; res && $counter18 < this.TTT_LIST.length; $counter18++) {
            res = this.TTT_LIST[$counter18] == obj.TTT_LIST[$counter18] ||
             (this.TTT_LIST[$counter18] != null && obj.TTT_LIST[$counter18] != null && this.TTT_LIST[$counter18].equals(obj.TTT_LIST[$counter18]));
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
