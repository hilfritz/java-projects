package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutSigGrpStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutSigGrpStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutSigGrpStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutSigGrpStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String sigGrpNo;
  
  public short grpDirnType;

  public SiteLayoutSigGrpStruct () {
    sigGrpNo = "";
  }

  public SiteLayoutSigGrpStruct (final java.lang.String sigGrpNo, 
                                 final short grpDirnType) {
    this.sigGrpNo = sigGrpNo;
    this.grpDirnType = grpDirnType;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutSigGrpStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String sigGrpNo=");
    _ret.append(sigGrpNo != null?'\"' + sigGrpNo + '\"':null);
    _ret.append(",\n");
    _ret.append("short grpDirnType=");
    _ret.append(grpDirnType);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteLayoutSigGrpStruct) {
      final itransport.SiteLayoutSigGrpStruct obj = (itransport.SiteLayoutSigGrpStruct)o;
      boolean res = true;
      do {
        res = this.sigGrpNo == obj.sigGrpNo ||
         (this.sigGrpNo != null && obj.sigGrpNo != null && this.sigGrpNo.equals(obj.sigGrpNo));
        if (!res) break;
        res = this.grpDirnType == obj.grpDirnType;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
