package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SADSStruct
 * <li> <b>Repository Id</b> IDL:itransport/SADSStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SADSStruct {
  ...
};
 * </pre>
 */
public final class SADSStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte saNo;
  
  public byte saDs;

  public SADSStruct () {
  }

  public SADSStruct (final byte saNo, 
                     final byte saDs) {
    this.saNo = saNo;
    this.saDs = saDs;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SADSStruct {");
    _ret.append("\n");
    _ret.append("byte saNo=");
    _ret.append(saNo);
    _ret.append(",\n");
    _ret.append("byte saDs=");
    _ret.append(saDs);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SADSStruct) {
      final itransport.SADSStruct obj = (itransport.SADSStruct)o;
      boolean res = true;
      do {
        res = this.saNo == obj.saNo;
        if (!res) break;
        res = this.saDs == obj.saDs;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
