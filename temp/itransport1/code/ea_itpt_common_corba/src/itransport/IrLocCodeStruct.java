package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocCodeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLocCodeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLocCodeStruct {
  ...
};
 * </pre>
 */
public final class IrLocCodeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short LOC_CODE_ID;
  
  public short LOC_TYPE_ID;
  
  public java.lang.String LOC_CODE_DESC;

  public IrLocCodeStruct () {
    LOC_CODE_DESC = "";
  }

  public IrLocCodeStruct (final short LOC_CODE_ID, 
                          final short LOC_TYPE_ID, 
                          final java.lang.String LOC_CODE_DESC) {
    this.LOC_CODE_ID = LOC_CODE_ID;
    this.LOC_TYPE_ID = LOC_TYPE_ID;
    this.LOC_CODE_DESC = LOC_CODE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrLocCodeStruct {");
    _ret.append("\n");
    _ret.append("short LOC_CODE_ID=");
    _ret.append(LOC_CODE_ID);
    _ret.append(",\n");
    _ret.append("short LOC_TYPE_ID=");
    _ret.append(LOC_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_CODE_DESC=");
    _ret.append(LOC_CODE_DESC != null?'\"' + LOC_CODE_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrLocCodeStruct) {
      final itransport.IrLocCodeStruct obj = (itransport.IrLocCodeStruct)o;
      boolean res = true;
      do {
        res = this.LOC_CODE_ID == obj.LOC_CODE_ID;
        if (!res) break;
        res = this.LOC_TYPE_ID == obj.LOC_TYPE_ID;
        if (!res) break;
        res = this.LOC_CODE_DESC == obj.LOC_CODE_DESC ||
         (this.LOC_CODE_DESC != null && obj.LOC_CODE_DESC != null && this.LOC_CODE_DESC.equals(obj.LOC_CODE_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
