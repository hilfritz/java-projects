package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLocTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLocTypeStruct {
  ...
};
 * </pre>
 */
public final class IrLocTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short LOC_TYPE_ID;
  
  public java.lang.String LOC_TYPE_DESC;

  public IrLocTypeStruct () {
    LOC_TYPE_DESC = "";
  }

  public IrLocTypeStruct (final short LOC_TYPE_ID, 
                          final java.lang.String LOC_TYPE_DESC) {
    this.LOC_TYPE_ID = LOC_TYPE_ID;
    this.LOC_TYPE_DESC = LOC_TYPE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrLocTypeStruct {");
    _ret.append("\n");
    _ret.append("short LOC_TYPE_ID=");
    _ret.append(LOC_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_TYPE_DESC=");
    _ret.append(LOC_TYPE_DESC != null?'\"' + LOC_TYPE_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrLocTypeStruct) {
      final itransport.IrLocTypeStruct obj = (itransport.IrLocTypeStruct)o;
      boolean res = true;
      do {
        res = this.LOC_TYPE_ID == obj.LOC_TYPE_ID;
        if (!res) break;
        res = this.LOC_TYPE_DESC == obj.LOC_TYPE_DESC ||
         (this.LOC_TYPE_DESC != null && obj.LOC_TYPE_DESC != null && this.LOC_TYPE_DESC.equals(obj.LOC_TYPE_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
