package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionSADSStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionSADSStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionSADSStruct {
  ...
};
 * </pre>
 */
public final class RegionSADSStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String RegionName;
  
  public itransport.SADSStruct[] sadsInfo;

  public RegionSADSStruct () {
    RegionName = "";
  }

  public RegionSADSStruct (final java.lang.String RegionName, 
                           final itransport.SADSStruct[] sadsInfo) {
    this.RegionName = RegionName;
    this.sadsInfo = sadsInfo;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RegionSADSStruct {");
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
    _ret.append("java.lang.String RegionName=");
    _ret.append(RegionName != null?'\"' + RegionName + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.SADSStruct[] sadsInfo=");
    _ret.append("{");
    if (sadsInfo == null) {
      _ret.append(sadsInfo);
    } else {
      for (int $counter38 = 0; $counter38 < sadsInfo.length; $counter38++) {
        _ret.append(sadsInfo[$counter38]);
        if ($counter38 < sadsInfo.length - 1) {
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
    if (o instanceof itransport.RegionSADSStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.RegionSADSStruct obj = (itransport.RegionSADSStruct)o;
      boolean res = true;
      do {
        res = this.RegionName == obj.RegionName ||
         (this.RegionName != null && obj.RegionName != null && this.RegionName.equals(obj.RegionName));
        if (!res) break;
          if (res = (this.sadsInfo.length == obj.sadsInfo.length)) {
            for (int $counter39 = 0; res && $counter39 < this.sadsInfo.length; $counter39++) {
              res = this.sadsInfo[$counter39] == obj.sadsInfo[$counter39] ||
               (this.sadsInfo[$counter39] != null && obj.sadsInfo[$counter39] != null && this.sadsInfo[$counter39].equals(obj.sadsInfo[$counter39]));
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
