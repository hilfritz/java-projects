package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSSend {
  ...
};
 * </pre>
 */
public final class SMSSend implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String Msg;
  
  public java.lang.String[] PhoneNos;

  public SMSSend () {
    Msg = "";
  }

  public SMSSend (final java.lang.String Msg, 
                  final java.lang.String[] PhoneNos) {
    this.Msg = Msg;
    this.PhoneNos = PhoneNos;
  }

  private transient java.util.Hashtable _printMap = null;
  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.SMSSend {");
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
    _ret.append("java.lang.String Msg=");
    _ret.append(Msg != null?'\"' + Msg + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String[] PhoneNos=");
    _ret.append("{");
    if (PhoneNos == null) {
      _ret.append(PhoneNos);
    } else {
      for (int $counter11 = 0; $counter11 < PhoneNos.length; $counter11++) {
        _ret.append(PhoneNos[$counter11] != null?'\"' + PhoneNos[$counter11] + '\"':null);
        if ($counter11 < PhoneNos.length - 1) {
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
  @Override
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
    if (o instanceof itransport.oim.intf.umh.corba.SMSSend) {
      _cmpMap.put(_currentThread, o);
      final itransport.oim.intf.umh.corba.SMSSend obj = (itransport.oim.intf.umh.corba.SMSSend)o;
      boolean res = true;
      do {
        res = this.Msg == obj.Msg ||
         (this.Msg != null && obj.Msg != null && this.Msg.equals(obj.Msg));
        if (!res) break;
          if (res = (this.PhoneNos.length == obj.PhoneNos.length)) {
            for (int $counter12 = 0; res && $counter12 < this.PhoneNos.length; $counter12++) {
              res = this.PhoneNos[$counter12] == obj.PhoneNos[$counter12] ||
               (this.PhoneNos[$counter12] != null && obj.PhoneNos[$counter12] != null && this.PhoneNos[$counter12].equals(obj.PhoneNos[$counter12]));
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
