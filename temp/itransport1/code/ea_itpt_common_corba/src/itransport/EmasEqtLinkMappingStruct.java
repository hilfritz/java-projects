package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasEqtLinkMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasEqtLinkMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasEqtLinkMappingStruct {
  ...
};
 * </pre>
 */
public final class EmasEqtLinkMappingStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public int LINK_ID;

  public EmasEqtLinkMappingStruct () {
    EQT_ID = "";
  }

  public EmasEqtLinkMappingStruct (final java.lang.String EQT_ID, 
                                   final int LINK_ID) {
    this.EQT_ID = EQT_ID;
    this.LINK_ID = LINK_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EmasEqtLinkMappingStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("int LINK_ID=");
    _ret.append(LINK_ID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.EmasEqtLinkMappingStruct) {
      final itransport.EmasEqtLinkMappingStruct obj = (itransport.EmasEqtLinkMappingStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.LINK_ID == obj.LINK_ID;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
