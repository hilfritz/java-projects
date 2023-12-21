package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Interface_Status
 * <li> <b>Repository Id</b> IDL:itransport/Interface_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Interface_Status {
  ...
};
 * </pre>
 */
public final class Interface_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String system_id;
  
  public short status;

  public Interface_Status () {
    system_id = "";
  }

  public Interface_Status (final java.lang.String system_id, 
                           final short status) {
    this.system_id = system_id;
    this.status = status;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Interface_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String system_id=");
    _ret.append(system_id != null?'\"' + system_id + '\"':null);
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

    if (o instanceof itransport.Interface_Status) {
      final itransport.Interface_Status obj = (itransport.Interface_Status)o;
      boolean res = true;
      do {
        res = this.system_id == obj.system_id ||
         (this.system_id != null && obj.system_id != null && this.system_id.equals(obj.system_id));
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
