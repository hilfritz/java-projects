package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PrdPlanStruct {
  ...
};
 * </pre>
 */
public final class PrdPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public itransport.PrdPlanHeaderStruct PP_HEADER;
  
  public itransport.PPCmdStruct[] PP_CMD_LIST;

  public PrdPlanStruct () {
  }

  public PrdPlanStruct (final itransport.PrdPlanHeaderStruct PP_HEADER, 
                        final itransport.PPCmdStruct[] PP_CMD_LIST) {
    this.PP_HEADER = PP_HEADER;
    this.PP_CMD_LIST = PP_CMD_LIST;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PrdPlanStruct {");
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
    _ret.append("itransport.PrdPlanHeaderStruct PP_HEADER=");
    _ret.append(PP_HEADER);
    _ret.append(",\n");
    _ret.append("itransport.PPCmdStruct[] PP_CMD_LIST=");
    _ret.append("{");
    if (PP_CMD_LIST == null) {
      _ret.append(PP_CMD_LIST);
    } else {
      for (int $counter43 = 0; $counter43 < PP_CMD_LIST.length; $counter43++) {
        _ret.append(PP_CMD_LIST[$counter43]);
        if ($counter43 < PP_CMD_LIST.length - 1) {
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
    if (o instanceof itransport.PrdPlanStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.PrdPlanStruct obj = (itransport.PrdPlanStruct)o;
      boolean res = true;
      do {
        res = this.PP_HEADER == obj.PP_HEADER ||
         (this.PP_HEADER != null && obj.PP_HEADER != null && this.PP_HEADER.equals(obj.PP_HEADER));
        if (!res) break;
        if (res = (this.PP_CMD_LIST.length == obj.PP_CMD_LIST.length)) {
          for (int $counter44 = 0; res && $counter44 < this.PP_CMD_LIST.length; $counter44++) {
            res = this.PP_CMD_LIST[$counter44] == obj.PP_CMD_LIST[$counter44] ||
             (this.PP_CMD_LIST[$counter44] != null && obj.PP_CMD_LIST[$counter44] != null && this.PP_CMD_LIST[$counter44].equals(obj.PP_CMD_LIST[$counter44]));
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
