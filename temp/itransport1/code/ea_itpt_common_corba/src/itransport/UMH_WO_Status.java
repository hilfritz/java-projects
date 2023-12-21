package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Status
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_WO_Status {
  ...
};
 * </pre>
 */
public final class UMH_WO_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String Status_Code;
  
  public java.lang.String desc;

  public UMH_WO_Status () {
    Status_Code = "";
    desc = "";
  }

  public UMH_WO_Status (final java.lang.String Status_Code, 
                        final java.lang.String desc) {
    this.Status_Code = Status_Code;
    this.desc = desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_WO_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String Status_Code=");
    _ret.append(Status_Code != null?'\"' + Status_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String desc=");
    _ret.append(desc != null?'\"' + desc + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_WO_Status) {
      final itransport.UMH_WO_Status obj = (itransport.UMH_WO_Status)o;
      boolean res = true;
      do {
        res = this.Status_Code == obj.Status_Code ||
         (this.Status_Code != null && obj.Status_Code != null && this.Status_Code.equals(obj.Status_Code));
        if (!res) break;
        res = this.desc == obj.desc ||
         (this.desc != null && obj.desc != null && this.desc.equals(obj.desc));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
