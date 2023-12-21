package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SplitPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SplitPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SplitPlanStruct {
  ...
};
 * </pre>
 */
public final class SplitPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short planNo;
  
  public byte flags;
  
  public itransport.PhaseSplitDetailStruct[] phaseSeq;

  public SplitPlanStruct () {
  }

  public SplitPlanStruct (final short planNo, 
                          final byte flags, 
                          final itransport.PhaseSplitDetailStruct[] phaseSeq) {
    this.planNo = planNo;
    this.flags = flags;
    this.phaseSeq = phaseSeq;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SplitPlanStruct {");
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
    _ret.append("short planNo=");
    _ret.append(planNo);
    _ret.append(",\n");
    _ret.append("byte flags=");
    _ret.append(flags);
    _ret.append(",\n");
    _ret.append("itransport.PhaseSplitDetailStruct[] phaseSeq=");
    _ret.append("{");
    if (phaseSeq == null) {
      _ret.append(phaseSeq);
    } else {
      for (int $counter80 = 0; $counter80 < phaseSeq.length; $counter80++) {
        _ret.append(phaseSeq[$counter80]);
        if ($counter80 < phaseSeq.length - 1) {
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
    if (o instanceof itransport.SplitPlanStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SplitPlanStruct obj = (itransport.SplitPlanStruct)o;
      boolean res = true;
      do {
        res = this.planNo == obj.planNo;
        if (!res) break;
        res = this.flags == obj.flags;
        if (!res) break;
        if (res = (this.phaseSeq.length == obj.phaseSeq.length)) {
          for (int $counter81 = 0; res && $counter81 < this.phaseSeq.length; $counter81++) {
            res = this.phaseSeq[$counter81] == obj.phaseSeq[$counter81] ||
             (this.phaseSeq[$counter81] != null && obj.phaseSeq[$counter81] != null && this.phaseSeq[$counter81].equals(obj.phaseSeq[$counter81]));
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
