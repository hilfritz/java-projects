package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSummaryStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSummaryStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSummaryStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteSummaryStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public short siteSts;

  public SiteSummaryStatusStruct () {
  }

  public SiteSummaryStatusStruct (final short siteId, 
                                  final short siteSts) {
    this.siteId = siteId;
    this.siteSts = siteSts;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteSummaryStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("short siteSts=");
    _ret.append(siteSts);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteSummaryStatusStruct) {
      final itransport.SiteSummaryStatusStruct obj = (itransport.SiteSummaryStatusStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.siteSts == obj.siteSts;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
