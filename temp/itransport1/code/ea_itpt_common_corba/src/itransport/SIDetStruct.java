package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SIDetStruct
 * <li> <b>Repository Id</b> IDL:itransport/SIDetStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SIDetStruct {
  ...
};
 * </pre>
 */
public final class SIDetStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siNo;
  
  public short siteId;
  
  public int detMask;

  public SIDetStruct () {
  }

  public SIDetStruct (final short siNo, 
                      final short siteId, 
                      final int detMask) {
    this.siNo = siNo;
    this.siteId = siteId;
    this.detMask = detMask;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SIDetStruct {");
    _ret.append("\n");
    _ret.append("short siNo=");
    _ret.append(siNo);
    _ret.append(",\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("int detMask=");
    _ret.append(detMask);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SIDetStruct) {
      final itransport.SIDetStruct obj = (itransport.SIDetStruct)o;
      boolean res = true;
      do {
        res = this.siNo == obj.siNo;
        if (!res) break;
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.detMask == obj.detMask;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
