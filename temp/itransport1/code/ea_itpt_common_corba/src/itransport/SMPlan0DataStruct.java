package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMPlan0DataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMPlan0DataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMPlan0DataStruct {
  ...
};
 * </pre>
 */
public final class SMPlan0DataStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte[] phaseTimes;

  public SMPlan0DataStruct () {
  }

  public SMPlan0DataStruct (final byte[] phaseTimes) {
    this.phaseTimes = phaseTimes;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SMPlan0DataStruct {");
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
    _ret.append("byte[] phaseTimes=");
    _ret.append("{");
    if (phaseTimes == null) {
      _ret.append(phaseTimes);
    } else {
      for (int $counter123 = 0; $counter123 < phaseTimes.length; $counter123++) {
        _ret.append(phaseTimes[$counter123]);
        if ($counter123 < phaseTimes.length - 1) {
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
    if (o instanceof itransport.SMPlan0DataStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.SMPlan0DataStruct obj = (itransport.SMPlan0DataStruct)o;
      boolean res = true;
      do {
        if (res = (this.phaseTimes.length == obj.phaseTimes.length)) {
          for (int $counter124 = 0; res && $counter124 < this.phaseTimes.length; $counter124++) {
            res = this.phaseTimes[$counter124] == obj.phaseTimes[$counter124];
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
