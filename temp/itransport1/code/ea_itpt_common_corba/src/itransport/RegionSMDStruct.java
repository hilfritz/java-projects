package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionSMDStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionSMDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionSMDStruct {
  ...
};
 * </pre>
 */
public final class RegionSMDStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String RegionName;
  
  public long SMDDate;
  
  public itransport.SSSMDStruct[] SS_SMD_List;

  public RegionSMDStruct () {
    RegionName = "";
  }

  public RegionSMDStruct (final java.lang.String RegionName, 
                          final long SMDDate, 
                          final itransport.SSSMDStruct[] SS_SMD_List) {
    this.RegionName = RegionName;
    this.SMDDate = SMDDate;
    this.SS_SMD_List = SS_SMD_List;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RegionSMDStruct {");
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
    _ret.append("long SMDDate=");
    _ret.append(SMDDate);
    _ret.append(",\n");
    _ret.append("itransport.SSSMDStruct[] SS_SMD_List=");
    _ret.append("{");
    if (SS_SMD_List == null) {
      _ret.append(SS_SMD_List);
    } else {
      for (int $counter36 = 0; $counter36 < SS_SMD_List.length; $counter36++) {
        _ret.append(SS_SMD_List[$counter36]);
        if ($counter36 < SS_SMD_List.length - 1) {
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
    if (o instanceof itransport.RegionSMDStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.RegionSMDStruct obj = (itransport.RegionSMDStruct)o;
      boolean res = true;
      do {
        res = this.RegionName == obj.RegionName ||
         (this.RegionName != null && obj.RegionName != null && this.RegionName.equals(obj.RegionName));
        if (!res) break;
        res = this.SMDDate == obj.SMDDate;
        if (!res) break;
          if (res = (this.SS_SMD_List.length == obj.SS_SMD_List.length)) {
            for (int $counter37 = 0; res && $counter37 < this.SS_SMD_List.length; $counter37++) {
              res = this.SS_SMD_List[$counter37] == obj.SS_SMD_List[$counter37] ||
               (this.SS_SMD_List[$counter37] != null && obj.SS_SMD_List[$counter37] != null && this.SS_SMD_List[$counter37].equals(obj.SS_SMD_List[$counter37]));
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
