package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIDStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/AIDStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AIDStatusStruct {
  ...
};
 * </pre>
 */
public final class AIDStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public boolean ewayFlag;
  
  public short status;

  public AIDStatusStruct () {
  }

  public AIDStatusStruct (final boolean ewayFlag, 
                          final short status) {
    this.ewayFlag = ewayFlag;
    this.status = status;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.AIDStatusStruct {");
    _ret.append("\n");
    _ret.append("boolean ewayFlag=");
    _ret.append(ewayFlag);
    _ret.append(",\n");
    _ret.append("short status=");
    _ret.append(status);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.AIDStatusStruct) {
      final itransport.AIDStatusStruct obj = (itransport.AIDStatusStruct)o;
      boolean res = true;
      do {
        res = this.ewayFlag == obj.ewayFlag;
        if (!res) break;
        res = this.status == obj.status;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
