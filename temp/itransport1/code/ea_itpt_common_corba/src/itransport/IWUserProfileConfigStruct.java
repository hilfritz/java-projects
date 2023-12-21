package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserProfileConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWUserProfileConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWUserProfileConfigStruct {
  ...
};
 * </pre>
 */
public final class IWUserProfileConfigStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String PROFILE_ID;
  
  public java.lang.String PROFILE_DESC;
  
  public short TRAINING_FLAG;
  
  public java.lang.String CONTROL_MODE;
  
  public short ZONE_BASED;
  
  public itransport.IWFuncConfigStruct[] FUNC_LIST;

  public IWUserProfileConfigStruct () {
    PROFILE_ID = "";
    PROFILE_DESC = "";
    CONTROL_MODE = "";
  }

  public IWUserProfileConfigStruct (final java.lang.String PROFILE_ID, 
                                    final java.lang.String PROFILE_DESC, 
                                    final short TRAINING_FLAG, 
                                    final java.lang.String CONTROL_MODE, 
                                    final short ZONE_BASED, 
                                    final itransport.IWFuncConfigStruct[] FUNC_LIST) {
    this.PROFILE_ID = PROFILE_ID;
    this.PROFILE_DESC = PROFILE_DESC;
    this.TRAINING_FLAG = TRAINING_FLAG;
    this.CONTROL_MODE = CONTROL_MODE;
    this.ZONE_BASED = ZONE_BASED;
    this.FUNC_LIST = FUNC_LIST;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IWUserProfileConfigStruct {");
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
    _ret.append("java.lang.String PROFILE_ID=");
    _ret.append(PROFILE_ID != null?'\"' + PROFILE_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PROFILE_DESC=");
    _ret.append(PROFILE_DESC != null?'\"' + PROFILE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("short TRAINING_FLAG=");
    _ret.append(TRAINING_FLAG);
    _ret.append(",\n");
    _ret.append("java.lang.String CONTROL_MODE=");
    _ret.append(CONTROL_MODE != null?'\"' + CONTROL_MODE + '\"':null);
    _ret.append(",\n");
    _ret.append("short ZONE_BASED=");
    _ret.append(ZONE_BASED);
    _ret.append(",\n");
    _ret.append("itransport.IWFuncConfigStruct[] FUNC_LIST=");
    _ret.append("{");
    if (FUNC_LIST == null) {
      _ret.append(FUNC_LIST);
    } else {
      for (int $counter9 = 0; $counter9 < FUNC_LIST.length; $counter9++) {
        _ret.append(FUNC_LIST[$counter9]);
        if ($counter9 < FUNC_LIST.length - 1) {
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
    if (o instanceof itransport.IWUserProfileConfigStruct) {
      _cmpMap.put(_currentThread, o);
      final itransport.IWUserProfileConfigStruct obj = (itransport.IWUserProfileConfigStruct)o;
      boolean res = true;
      do {
        res = this.PROFILE_ID == obj.PROFILE_ID ||
         (this.PROFILE_ID != null && obj.PROFILE_ID != null && this.PROFILE_ID.equals(obj.PROFILE_ID));
        if (!res) break;
        res = this.PROFILE_DESC == obj.PROFILE_DESC ||
         (this.PROFILE_DESC != null && obj.PROFILE_DESC != null && this.PROFILE_DESC.equals(obj.PROFILE_DESC));
        if (!res) break;
        res = this.TRAINING_FLAG == obj.TRAINING_FLAG;
        if (!res) break;
        res = this.CONTROL_MODE == obj.CONTROL_MODE ||
         (this.CONTROL_MODE != null && obj.CONTROL_MODE != null && this.CONTROL_MODE.equals(obj.CONTROL_MODE));
        if (!res) break;
        res = this.ZONE_BASED == obj.ZONE_BASED;
        if (!res) break;
        if (res = (this.FUNC_LIST.length == obj.FUNC_LIST.length)) {
          for (int $counter10 = 0; res && $counter10 < this.FUNC_LIST.length; $counter10++) {
            res = this.FUNC_LIST[$counter10] == obj.FUNC_LIST[$counter10] ||
             (this.FUNC_LIST[$counter10] != null && obj.FUNC_LIST[$counter10] != null && this.FUNC_LIST[$counter10].equals(obj.FUNC_LIST[$counter10]));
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
