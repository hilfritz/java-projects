package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteDetectorCountStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteDetectorCountStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteDetectorCountStruct {
  ...
};
 * </pre>
 */
public final class SiteDetectorCountStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public itransport.DetectorCountStruct[] detCounts;

  public SiteDetectorCountStruct () {
  }

  public SiteDetectorCountStruct (final short siteId, 
                                  final itransport.DetectorCountStruct[] detCounts) {
    this.siteId = siteId;
    this.detCounts = detCounts;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteDetectorCountStruct {");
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
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("itransport.DetectorCountStruct[] detCounts=");
    _ret.append("{");
    if (detCounts == null) {
      _ret.append(detCounts);
    } else {
      for (int $counter18 = 0; $counter18 < detCounts.length; $counter18++) {
        _ret.append(detCounts[$counter18]);
        if ($counter18 < detCounts.length - 1) {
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
    if (o instanceof itransport.SiteDetectorCountStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SiteDetectorCountStruct obj = (itransport.SiteDetectorCountStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
          if (res = (this.detCounts.length == obj.detCounts.length)) {
            for (int $counter19 = 0; res && $counter19 < this.detCounts.length; $counter19++) {
              res = this.detCounts[$counter19] == obj.detCounts[$counter19] ||
               (this.detCounts[$counter19] != null && obj.detCounts[$counter19] != null && this.detCounts[$counter19].equals(obj.detCounts[$counter19]));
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
