package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Miscellaneous
 * <li> <b>Repository Id</b> IDL:itransport/IR_Miscellaneous:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Miscellaneous {
  ...
};
 * </pre>
 */
public final class IR_Miscellaneous implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.IR_Tow[] irtow;

  public IR_Miscellaneous () {
  }

  public IR_Miscellaneous (final itransport.IR_Tow[] irtow) {
    this.irtow = irtow;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Miscellaneous {");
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
    _ret.append("itransport.IR_Tow[] irtow=");
    _ret.append("{");
    if (irtow == null) {
      _ret.append(irtow);
    } else {
      for (int $counter19 = 0; $counter19 < irtow.length; $counter19++) {
        _ret.append(irtow[$counter19]);
        if ($counter19 < irtow.length - 1) {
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
    if (o instanceof itransport.IR_Miscellaneous) {
      _cmpMap.put(_currentThread, o);
      final itransport.IR_Miscellaneous obj = (itransport.IR_Miscellaneous)o;
      boolean res = true;
      do {
          if (res = (this.irtow.length == obj.irtow.length)) {
            for (int $counter20 = 0; res && $counter20 < this.irtow.length; $counter20++) {
              res = this.irtow[$counter20] == obj.irtow[$counter20] ||
               (this.irtow[$counter20] != null && obj.irtow[$counter20] != null && this.irtow[$counter20].equals(obj.irtow[$counter20]));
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
