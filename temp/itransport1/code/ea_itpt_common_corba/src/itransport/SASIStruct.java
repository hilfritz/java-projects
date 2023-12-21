package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SASIStruct
 * <li> <b>Repository Id</b> IDL:itransport/SASIStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SASIStruct {
  ...
};
 * </pre>
 */
public final class SASIStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short saNo;
  
  public short siNo;

  public SASIStruct () {
  }

  public SASIStruct (final short saNo, 
                     final short siNo) {
    this.saNo = saNo;
    this.siNo = siNo;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SASIStruct {");
    _ret.append("\n");
    _ret.append("short saNo=");
    _ret.append(saNo);
    _ret.append(",\n");
    _ret.append("short siNo=");
    _ret.append(siNo);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SASIStruct) {
      final itransport.SASIStruct obj = (itransport.SASIStruct)o;
      boolean res = true;
      do {
        res = this.saNo == obj.saNo;
        if (!res) break;
        res = this.siNo == obj.siNo;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
