package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PTZLockStruct
 * <li> <b>Repository Id</b> IDL:itransport/PTZLockStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PTZLockStruct {
  ...
};
 * </pre>
 */
public final class PTZLockStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public short LOCK_FLAG;

  public PTZLockStruct () {
    EQT_ID = "";
  }

  public PTZLockStruct (final java.lang.String EQT_ID, 
                        final short LOCK_FLAG) {
    this.EQT_ID = EQT_ID;
    this.LOCK_FLAG = LOCK_FLAG;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PTZLockStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("short LOCK_FLAG=");
    _ret.append(LOCK_FLAG);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PTZLockStruct) {
      final itransport.PTZLockStruct obj = (itransport.PTZLockStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.LOCK_FLAG == obj.LOCK_FLAG;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
