package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IRELSIDStruct
 * <li> <b>Repository Id</b> IDL:itransport/IRELSIDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IRELSIDStruct {
  ...
};
 * </pre>
 */
public final class IRELSIDStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int ir_id;
  
  public int els_id1;
  
  public int els_id2;

  public IRELSIDStruct () {
  }

  public IRELSIDStruct (final int ir_id, 
                        final int els_id1, 
                        final int els_id2) {
    this.ir_id = ir_id;
    this.els_id1 = els_id1;
    this.els_id2 = els_id2;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IRELSIDStruct {");
    _ret.append("\n");
    _ret.append("int ir_id=");
    _ret.append(ir_id);
    _ret.append(",\n");
    _ret.append("int els_id1=");
    _ret.append(els_id1);
    _ret.append(",\n");
    _ret.append("int els_id2=");
    _ret.append(els_id2);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IRELSIDStruct) {
      final itransport.IRELSIDStruct obj = (itransport.IRELSIDStruct)o;
      boolean res = true;
      do {
        res = this.ir_id == obj.ir_id;
        if (!res) break;
        res = this.els_id1 == obj.els_id1;
        if (!res) break;
        res = this.els_id2 == obj.els_id2;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
