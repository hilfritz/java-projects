package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSplitPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSplitPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSplitPlanStruct {
  ...
};
 * </pre>
 */
public final class SiteSplitPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteNo;
  
  public short dcl;
  
  public short allowLateDemands;
  
  public short lateDemandThreshold;
  
  public itransport.SplitPlanStruct[] planSeq;

  public SiteSplitPlanStruct () {
  }

  public SiteSplitPlanStruct (final short siteNo, 
                              final short dcl, 
                              final short allowLateDemands, 
                              final short lateDemandThreshold, 
                              final itransport.SplitPlanStruct[] planSeq) {
    this.siteNo = siteNo;
    this.dcl = dcl;
    this.allowLateDemands = allowLateDemands;
    this.lateDemandThreshold = lateDemandThreshold;
    this.planSeq = planSeq;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteSplitPlanStruct {");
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
    _ret.append("short siteNo=");
    _ret.append(siteNo);
    _ret.append(",\n");
    _ret.append("short dcl=");
    _ret.append(dcl);
    _ret.append(",\n");
    _ret.append("short allowLateDemands=");
    _ret.append(allowLateDemands);
    _ret.append(",\n");
    _ret.append("short lateDemandThreshold=");
    _ret.append(lateDemandThreshold);
    _ret.append(",\n");
    _ret.append("itransport.SplitPlanStruct[] planSeq=");
    _ret.append("{");
    if (planSeq == null) {
      _ret.append(planSeq);
    } else {
      for (int $counter85 = 0; $counter85 < planSeq.length; $counter85++) {
        _ret.append(planSeq[$counter85]);
        if ($counter85 < planSeq.length - 1) {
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
    if (o instanceof itransport.SiteSplitPlanStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SiteSplitPlanStruct obj = (itransport.SiteSplitPlanStruct)o;
      boolean res = true;
      do {
        res = this.siteNo == obj.siteNo;
        if (!res) break;
        res = this.dcl == obj.dcl;
        if (!res) break;
        res = this.allowLateDemands == obj.allowLateDemands;
        if (!res) break;
        res = this.lateDemandThreshold == obj.lateDemandThreshold;
        if (!res) break;
          if (res = (this.planSeq.length == obj.planSeq.length)) {
            for (int $counter86 = 0; res && $counter86 < this.planSeq.length; $counter86++) {
              res = this.planSeq[$counter86] == obj.planSeq[$counter86] ||
               (this.planSeq[$counter86] != null && obj.planSeq[$counter86] != null && this.planSeq[$counter86].equals(obj.planSeq[$counter86]));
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
