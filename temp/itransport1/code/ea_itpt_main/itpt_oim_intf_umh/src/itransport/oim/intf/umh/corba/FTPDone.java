package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPDone {
  ...
};
 * </pre>
 */
public final class FTPDone implements org.omg.CORBA.portable.IDLEntity {
  
  public long MsgSentDateTime;
  
  public java.lang.String[] Filenames;

  public FTPDone () {
  }

  public FTPDone (final long MsgSentDateTime, 
                  final java.lang.String[] Filenames) {
    this.MsgSentDateTime = MsgSentDateTime;
    this.Filenames = Filenames;
  }

  private transient java.util.Hashtable _printMap = null;
  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.FTPDone {");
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
    _ret.append("long MsgSentDateTime=");
    _ret.append(MsgSentDateTime);
    _ret.append(",\n");
    _ret.append("java.lang.String[] Filenames=");
    _ret.append("{");
    if (Filenames == null) {
      _ret.append(Filenames);
    } else {
      for (int $counter5 = 0; $counter5 < Filenames.length; $counter5++) {
        _ret.append(Filenames[$counter5] != null?'\"' + Filenames[$counter5] + '\"':null);
        if ($counter5 < Filenames.length - 1) {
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
    if (o instanceof itransport.oim.intf.umh.corba.FTPDone) {
      _cmpMap.put(_currentThread, o);
      final itransport.oim.intf.umh.corba.FTPDone obj = (itransport.oim.intf.umh.corba.FTPDone)o;
      boolean res = true;
      do {
        res = this.MsgSentDateTime == obj.MsgSentDateTime;
        if (!res) break;
          if (res = (this.Filenames.length == obj.Filenames.length)) {
            for (int $counter6 = 0; res && $counter6 < this.Filenames.length; $counter6++) {
              res = this.Filenames[$counter6] == obj.Filenames[$counter6] ||
               (this.Filenames[$counter6] != null && obj.Filenames[$counter6] != null && this.Filenames[$counter6].equals(obj.Filenames[$counter6]));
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
