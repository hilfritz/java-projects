package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_WithGlideCmd
 * <li> <b>Repository Id</b> IDL:itransport/IP_WithGlideCmd:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IP_WithGlideCmd {
  ...
};
 * </pre>
 */
public final class IP_WithGlideCmd implements org.omg.CORBA.portable.IDLEntity {
  
  public int ir_id;
  
  public int ip_id;
  
  public int glideRelatedIPFlag;

  public IP_WithGlideCmd () {
  }

  public IP_WithGlideCmd (final int ir_id, 
                          final int ip_id, 
                          final int glideRelatedIPFlag) {
    this.ir_id = ir_id;
    this.ip_id = ip_id;
    this.glideRelatedIPFlag = glideRelatedIPFlag;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IP_WithGlideCmd {");
    _ret.append("\n");
    _ret.append("int ir_id=");
    _ret.append(ir_id);
    _ret.append(",\n");
    _ret.append("int ip_id=");
    _ret.append(ip_id);
    _ret.append(",\n");
    _ret.append("int glideRelatedIPFlag=");
    _ret.append(glideRelatedIPFlag);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IP_WithGlideCmd) {
      final itransport.IP_WithGlideCmd obj = (itransport.IP_WithGlideCmd)o;
      boolean res = true;
      do {
        res = this.ir_id == obj.ir_id;
        if (!res) break;
        res = this.ip_id == obj.ip_id;
        if (!res) break;
        res = this.glideRelatedIPFlag == obj.glideRelatedIPFlag;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
