package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSSStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSSStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSSStruct {
  ...
};
 * </pre>
 */
public final class SiteSSStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public short ssNo;

  public SiteSSStruct () {
  }

  public SiteSSStruct (final short siteId, 
                       final short ssNo) {
    this.siteId = siteId;
    this.ssNo = ssNo;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteSSStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("short ssNo=");
    _ret.append(ssNo);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteSSStruct) {
      final itransport.SiteSSStruct obj = (itransport.SiteSSStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.ssNo == obj.ssNo;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
