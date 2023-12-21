package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPRetry
 * <li> <b>Repository Id</b> IDL:UMH/FTPRetry:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPRetry {
  ...
};
 * </pre>
 */
public final class FTPRetry implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String[] Filenames;

  public FTPRetry () {
  }

  public FTPRetry (final java.lang.String[] Filenames) {
    this.Filenames = Filenames;
  }

  private transient java.util.Hashtable _printMap = null;
  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.FTPRetry {");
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
    _ret.append("java.lang.String[] Filenames=");
    _ret.append("{");
    if (Filenames == null) {
      _ret.append(Filenames);
    } else {
      for (int $counter9 = 0; $counter9 < Filenames.length; $counter9++) {
        _ret.append(Filenames[$counter9] != null?'\"' + Filenames[$counter9] + '\"':null);
        if ($counter9 < Filenames.length - 1) {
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
    if (o instanceof itransport.oim.intf.umh.corba.FTPRetry) {
      _cmpMap.put(_currentThread, o);
      final itransport.oim.intf.umh.corba.FTPRetry obj = (itransport.oim.intf.umh.corba.FTPRetry)o;
      boolean res = true;
      do {
          if (res = (this.Filenames.length == obj.Filenames.length)) {
            for (int $counter10 = 0; res && $counter10 < this.Filenames.length; $counter10++) {
              res = this.Filenames[$counter10] == obj.Filenames[$counter10] ||
               (this.Filenames[$counter10] != null && obj.Filenames[$counter10] != null && this.Filenames[$counter10].equals(obj.Filenames[$counter10]));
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
