package itransport.sim;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::structSIMIRIP
 * <li> <b>Repository Id</b> IDL:itransport/sim/structSIMIRIP:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSIMIRIP {
  ...
};
 * </pre>
 */
public final class structSIMIRIP implements org.omg.CORBA.portable.IDLEntity {
  
  public int ir_id;
  
  public itransport.structIPCmd[] tem_ip;

  public structSIMIRIP () {
  }

  public structSIMIRIP (final int ir_id, 
                        final itransport.structIPCmd[] tem_ip) {
    this.ir_id = ir_id;
    this.tem_ip = tem_ip;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.sim.structSIMIRIP {");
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
    _ret.append("int ir_id=");
    _ret.append(ir_id);
    _ret.append(",\n");
    _ret.append("itransport.structIPCmd[] tem_ip=");
    _ret.append("{");
    if (tem_ip == null) {
      _ret.append(tem_ip);
    } else {
      for (int $counter3 = 0; $counter3 < tem_ip.length; $counter3++) {
        _ret.append(tem_ip[$counter3]);
        if ($counter3 < tem_ip.length - 1) {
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
    if (o instanceof itransport.sim.structSIMIRIP) {
      _cmpMap.put(_currentThread, o);
      final itransport.sim.structSIMIRIP obj = (itransport.sim.structSIMIRIP)o;
      boolean res = true;
      do {
        res = this.ir_id == obj.ir_id;
        if (!res) break;
          if (res = (this.tem_ip.length == obj.tem_ip.length)) {
            for (int $counter4 = 0; res && $counter4 < this.tem_ip.length; $counter4++) {
              res = this.tem_ip[$counter4] == obj.tem_ip[$counter4] ||
               (this.tem_ip[$counter4] != null && obj.tem_ip[$counter4] != null && this.tem_ip[$counter4].equals(obj.tem_ip[$counter4]));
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
