package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteVolStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteVolStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteVolStruct {
  ...
};
 * </pre>
 */
public final class SiteVolStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int linkId;
  
  public int linkVol;

  public SiteVolStruct () {
  }

  public SiteVolStruct (final int linkId, 
                        final int linkVol) {
    this.linkId = linkId;
    this.linkVol = linkVol;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteVolStruct {");
    _ret.append("\n");
    _ret.append("int linkId=");
    _ret.append(linkId);
    _ret.append(",\n");
    _ret.append("int linkVol=");
    _ret.append(linkVol);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteVolStruct) {
      final itransport.SiteVolStruct obj = (itransport.SiteVolStruct)o;
      boolean res = true;
      do {
        res = this.linkId == obj.linkId;
        if (!res) break;
        res = this.linkVol == obj.linkVol;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
