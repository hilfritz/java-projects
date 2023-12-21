package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR
 * <li> <b>Repository Id</b> IDL:itransport/IR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR {
  ...
};
 * </pre>
 */
public final class IR implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.IR_Main irmain;
  
  public org.omg.CORBA.Any irtype;

  public IR () {
  }

  public IR (final itransport.IR_Main irmain, 
             final org.omg.CORBA.Any irtype) {
    this.irmain = irmain;
    this.irtype = irtype;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR {");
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
    _ret.append("itransport.IR_Main irmain=");
    _ret.append(irmain);
    _ret.append(",\n");
    _ret.append("org.omg.CORBA.Any irtype=");
    _ret.append(irtype);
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
    if (o instanceof itransport.IR) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR obj = (itransport.IR)o;
      boolean res = true;
      do {
        res = this.irmain == obj.irmain ||
         (this.irmain != null && obj.irmain != null && this.irmain.equals(obj.irmain));
        if (!res) break;
        res = this.irtype == obj.irtype ||
         (this.irtype != null && obj.irtype != null && this.irtype.equals(obj.irtype));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
