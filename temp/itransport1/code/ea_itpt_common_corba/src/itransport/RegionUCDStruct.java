package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionUCDStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionUCDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionUCDStruct {
  ...
};
 * </pre>
 */
public final class RegionUCDStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String regionName;
  
  public itransport.UCDStruct[] ucdData;

  public RegionUCDStruct () {
    regionName = "";
  }

  public RegionUCDStruct (final java.lang.String regionName, 
                          final itransport.UCDStruct[] ucdData) {
    this.regionName = regionName;
    this.ucdData = ucdData;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RegionUCDStruct {");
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
    _ret.append("java.lang.String regionName=");
    _ret.append(regionName != null?'\"' + regionName + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.UCDStruct[] ucdData=");
    _ret.append("{");
    if (ucdData == null) {
      _ret.append(ucdData);
    } else {
      for (int $counter111 = 0; $counter111 < ucdData.length; $counter111++) {
        _ret.append(ucdData[$counter111]);
        if ($counter111 < ucdData.length - 1) {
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
    if (o instanceof itransport.RegionUCDStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.RegionUCDStruct obj = (itransport.RegionUCDStruct)o;
      boolean res = true;
      do {
        res = this.regionName == obj.regionName ||
         (this.regionName != null && obj.regionName != null && this.regionName.equals(obj.regionName));
        if (!res) break;
        if (res = (this.ucdData.length == obj.ucdData.length)) {
          for (int $counter112 = 0; res && $counter112 < this.ucdData.length; $counter112++) {
            res = this.ucdData[$counter112] == obj.ucdData[$counter112] ||
             (this.ucdData[$counter112] != null && obj.ucdData[$counter112] != null && this.ucdData[$counter112].equals(obj.ucdData[$counter112]));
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
