package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LinkSAVStruct
 * <li> <b>Repository Id</b> IDL:itransport/LinkSAVStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LinkSAVStruct {
  ...
};
 * </pre>
 */
public final class LinkSAVStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int linkId;
  
  public byte saNo;
  
  public int saLevelV;

  public LinkSAVStruct () {
  }

  public LinkSAVStruct (final int linkId, 
                        final byte saNo, 
                        final int saLevelV) {
    this.linkId = linkId;
    this.saNo = saNo;
    this.saLevelV = saLevelV;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LinkSAVStruct {");
    _ret.append("\n");
    _ret.append("int linkId=");
    _ret.append(linkId);
    _ret.append(",\n");
    _ret.append("byte saNo=");
    _ret.append(saNo);
    _ret.append(",\n");
    _ret.append("int saLevelV=");
    _ret.append(saLevelV);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LinkSAVStruct) {
      final itransport.LinkSAVStruct obj = (itransport.LinkSAVStruct)o;
      boolean res = true;
      do {
        res = this.linkId == obj.linkId;
        if (!res) break;
        res = this.saNo == obj.saNo;
        if (!res) break;
        res = this.saLevelV == obj.saLevelV;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
