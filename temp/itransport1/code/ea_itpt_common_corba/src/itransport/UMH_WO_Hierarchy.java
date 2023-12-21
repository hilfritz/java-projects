package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Hierarchy
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Hierarchy:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_WO_Hierarchy {
  ...
};
 * </pre>
 */
public final class UMH_WO_Hierarchy implements org.omg.CORBA.portable.IDLEntity {
  
  public int hierarchy_id;
  
  public java.lang.String work_order_type;

  public UMH_WO_Hierarchy () {
    work_order_type = "";
  }

  public UMH_WO_Hierarchy (final int hierarchy_id, 
                           final java.lang.String work_order_type) {
    this.hierarchy_id = hierarchy_id;
    this.work_order_type = work_order_type;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_WO_Hierarchy {");
    _ret.append("\n");
    _ret.append("int hierarchy_id=");
    _ret.append(hierarchy_id);
    _ret.append(",\n");
    _ret.append("java.lang.String work_order_type=");
    _ret.append(work_order_type != null?'\"' + work_order_type + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_WO_Hierarchy) {
      final itransport.UMH_WO_Hierarchy obj = (itransport.UMH_WO_Hierarchy)o;
      boolean res = true;
      do {
        res = this.hierarchy_id == obj.hierarchy_id;
        if (!res) break;
        res = this.work_order_type == obj.work_order_type ||
         (this.work_order_type != null && obj.work_order_type != null && this.work_order_type.equals(obj.work_order_type));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
