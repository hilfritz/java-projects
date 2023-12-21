package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutPhaseStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutPhaseStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutPhaseStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutPhaseStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String phaseName;
  
  public short[] sigGrpNos;

  public SiteLayoutPhaseStruct () {
    phaseName = "";
  }

  public SiteLayoutPhaseStruct (final java.lang.String phaseName, 
                                final short[] sigGrpNos) {
    this.phaseName = phaseName;
    this.sigGrpNos = sigGrpNos;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutPhaseStruct {");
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
    _ret.append("java.lang.String phaseName=");
    _ret.append(phaseName != null?'\"' + phaseName + '\"':null);
    _ret.append(",\n");
    _ret.append("short[] sigGrpNos=");
    _ret.append("{");
    if (sigGrpNos == null) {
      _ret.append(sigGrpNos);
    } else {
      for (int $counter120 = 0; $counter120 < sigGrpNos.length; $counter120++) {
        _ret.append(sigGrpNos[$counter120]);
        if ($counter120 < sigGrpNos.length - 1) {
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
    if (o instanceof itransport.SiteLayoutPhaseStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SiteLayoutPhaseStruct obj = (itransport.SiteLayoutPhaseStruct)o;
      boolean res = true;
      do {
        res = this.phaseName == obj.phaseName ||
         (this.phaseName != null && obj.phaseName != null && this.phaseName.equals(obj.phaseName));
        if (!res) break;
        if (res = (this.sigGrpNos.length == obj.sigGrpNos.length)) {
          for (int $counter121 = 0; res && $counter121 < this.sigGrpNos.length; $counter121++) {
            res = this.sigGrpNos[$counter121] == obj.sigGrpNos[$counter121];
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
