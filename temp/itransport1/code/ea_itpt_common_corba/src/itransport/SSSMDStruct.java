package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSSMDStruct
 * <li> <b>Repository Id</b> IDL:itransport/SSSMDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SSSMDStruct {
  ...
};
 * </pre>
 */
public final class SSSMDStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte ssNo;
  
  public byte spNo;
  
  public byte lpNo;
  
  public short cycleTime;
  
  public itransport.SADSStruct[] sadsInfo;
  
  public itransport.LinkSAVStruct[] linksaInfo;

  public SSSMDStruct () {
  }

  public SSSMDStruct (final byte ssNo, 
                      final byte spNo, 
                      final byte lpNo, 
                      final short cycleTime, 
                      final itransport.SADSStruct[] sadsInfo, 
                      final itransport.LinkSAVStruct[] linksaInfo) {
    this.ssNo = ssNo;
    this.spNo = spNo;
    this.lpNo = lpNo;
    this.cycleTime = cycleTime;
    this.sadsInfo = sadsInfo;
    this.linksaInfo = linksaInfo;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SSSMDStruct {");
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
    _ret.append("byte ssNo=");
    _ret.append(ssNo);
    _ret.append(",\n");
    _ret.append("byte spNo=");
    _ret.append(spNo);
    _ret.append(",\n");
    _ret.append("byte lpNo=");
    _ret.append(lpNo);
    _ret.append(",\n");
    _ret.append("short cycleTime=");
    _ret.append(cycleTime);
    _ret.append(",\n");
    _ret.append("itransport.SADSStruct[] sadsInfo=");
    _ret.append("{");
    if (sadsInfo == null) {
      _ret.append(sadsInfo);
    } else {
      for (int $counter29 = 0; $counter29 < sadsInfo.length; $counter29++) {
        _ret.append(sadsInfo[$counter29]);
        if ($counter29 < sadsInfo.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("itransport.LinkSAVStruct[] linksaInfo=");
    _ret.append("{");
    if (linksaInfo == null) {
      _ret.append(linksaInfo);
    } else {
      for (int $counter30 = 0; $counter30 < linksaInfo.length; $counter30++) {
        _ret.append(linksaInfo[$counter30]);
        if ($counter30 < linksaInfo.length - 1) {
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
    if (o instanceof itransport.SSSMDStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SSSMDStruct obj = (itransport.SSSMDStruct)o;
      boolean res = true;
      do {
        res = this.ssNo == obj.ssNo;
        if (!res) break;
        res = this.spNo == obj.spNo;
        if (!res) break;
        res = this.lpNo == obj.lpNo;
        if (!res) break;
        res = this.cycleTime == obj.cycleTime;
        if (!res) break;
          if (res = (this.sadsInfo.length == obj.sadsInfo.length)) {
            for (int $counter31 = 0; res && $counter31 < this.sadsInfo.length; $counter31++) {
              res = this.sadsInfo[$counter31] == obj.sadsInfo[$counter31] ||
               (this.sadsInfo[$counter31] != null && obj.sadsInfo[$counter31] != null && this.sadsInfo[$counter31].equals(obj.sadsInfo[$counter31]));
            }
          }
        if (!res) break;
          if (res = (this.linksaInfo.length == obj.linksaInfo.length)) {
            for (int $counter32 = 0; res && $counter32 < this.linksaInfo.length; $counter32++) {
              res = this.linksaInfo[$counter32] == obj.linksaInfo[$counter32] ||
               (this.linksaInfo[$counter32] != null && obj.linksaInfo[$counter32] != null && this.linksaInfo[$counter32].equals(obj.linksaInfo[$counter32]));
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
